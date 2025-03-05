package com.alepo.se.extension.listener;

import com.alepo.se.extension.larimport.LarImportAction;
import com.alepo.se.extension.util.CompanyDataInitializerUtil;
import com.alepo.se.extension.util.TemplateFilesHandler;
import com.alepo.se.extension.utils.SystemUserImportHelper;
import com.alepo.se.workflow.helper.PipelineImportHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.cache.CacheRegistryUtil;
import com.liferay.portal.kernel.dao.orm.EntityCacheUtil;
import com.liferay.portal.kernel.dao.orm.FinderCacheUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.webcache.WebCachePoolUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = ModelListener.class)
public class CompanyModelListener extends BaseModelListener<Company>
{

    private static final Log LOGGER = LogFactoryUtil.getLog(CompanyModelListener.class);
    private static final int RETRY_INTERVAL = 10000;
    private static final int MAX_RETRIES = 60;
    private ExecutorService executorService;
    @Reference
    private LarImportAction larImportAction;


    @Activate
    protected void activate()
    {
        executorService = Executors.newCachedThreadPool();
        LOGGER.info("CompanyModelListener activated");
    }


    @Deactivate
    protected void deactivate()
    {
        shutdownExecutorService();
        LOGGER.info("CompanyModelListener deactivated");
    }


    @Override
    public void onAfterCreate(Company company) throws ModelListenerException
    {
        String webId = company.getWebId();
        LOGGER.info("Starting company initialization process for WebId: " + webId);
        try
        {
            CompanyDataInitializerUtil.initializeCompanyData(company);
            if (!company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID)))
            {
                clearCache();
                startDataImportProcess(company);
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to initialize company data for WebId: " + webId, e);
            throw new ModelListenerException(e);
        }
    }


    private void clearCache()
    {
        CacheRegistryUtil.clear();
        WebCachePoolUtil.clear();
        EntityCacheUtil.clearCache();
        FinderCacheUtil.clearCache();
        String[] customCacheEntities = PropsUtil.getArray("alepo.custom.cache.impl");
        for (String entityName : customCacheEntities)
        {
            clearCustomMapCache(entityName);
        }
    }


    private void clearCustomMapCache(String entityName)
    {
        try
        {
            Class entityClass = Class.forName(entityName);
            EntityCacheUtil.clearCache(entityClass);
            FinderCacheUtil.clearCache(entityClass);
            LOGGER.debug(" Processing request for entity..." + entityName);
            Class entityLocalServiceUtil = UIHelper.returnEntityUTIL(entityClass);
            Method method = entityLocalServiceUtil.getMethod("clearCache");
            method.invoke(null);
            LOGGER.debug(" Processed request to clear cache " + entityName);
        }
        catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | InvocationTargetException e)
        {
            LOGGER.error("EntityLocalServiceUtil not found with name, " + entityName + "LocalServiceImpl");
        }
    }


    private void startDataImportProcess(Company company)
    {
        executorService.submit(() -> {
            try
            {
                long companyId = waitForDependencies(company);
                if (companyId > 0)
                {
                    LOGGER.info("Company creation validated for WebId: " + company.getWebId());
                    CompanyThreadLocal.setCompanyId(companyId);
                    startImportProcesses(company);
                }
            }
            catch (Exception e)
            {
                LOGGER.error("Error in company validation for WebId: " + company.getWebId(), e);
            }
        });
    }


    private long waitForDependencies(Company company)
    {
        AtomicBoolean isInterrupted = new AtomicBoolean(false);
        int retryCount = 0;
        long companyId = 0;
        while (!isInterrupted.get() && retryCount < MAX_RETRIES)
        {
            try
            {
                companyId = getCompanyId(company.getWebId());
                if (companyId > 0)
                {
                    long userId = getUserId(companyId);
                    if (userId > 0)
                    {
                        return companyId;
                    }
                    LOGGER.debug("Waiting for admin group creation for companyId: " + companyId);
                }
                Thread.sleep(RETRY_INTERVAL);
                retryCount++;
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                isInterrupted.set(true);
                LOGGER.error("Thread interrupted while waiting for dependencies", e);
            }
        }
        if (retryCount >= MAX_RETRIES)
        {
            LOGGER.error("Timeout waiting for dependencies after " + MAX_RETRIES + " retries for WebId: " + company.getWebId());
        }
        return 0;
    }


    private void startImportProcesses(Company company)
    {
        executorService.submit(() -> processSystemUserImport(company));
        executorService.submit(() -> {
            new TemplateFilesHandler().processTemplateFiles(company);
        });
        executorService.submit(() -> startPipelineImport(company));
        executorService.submit(() -> startLarImport(company));
    }


    private long getCompanyId(String webId)
    {
        try
        {
            return CompanyLocalServiceUtil.getCompanyByWebId(webId).getCompanyId();
        }
        catch (PortalException e)
        {
            LOGGER.debug("Company not found for webId: " + webId);
            return 0;
        }
    }


    private long getUserId(long companyId)
    {
        User user = UserLocalServiceUtil.fetchUserByScreenName(companyId, PropsUtil.get(PropsKeys.DEFAULT_ADMIN_SCREEN_NAME));
        if (user != null)
        {
            return user.getUserId();
        }
        else
        {
            return 0L;
        }
    }


    private void processSystemUserImport(Company company)
    {
        try
        {
            LOGGER.info("Starting system user import for WebId: " + company.getWebId());
            new SystemUserImportHelper().processSystemUserImport(company);
            LOGGER.info("Completed system user import for WebId: " + company.getWebId());
        }
        catch (Exception e)
        {
            LOGGER.error("Error during system user import for WebId: " + company.getWebId(), e);
        }
    }


    private void startPipelineImport(Company company)
    {
        try
        {
            LOGGER.info("Starting pipeline import for WebId: " + company.getWebId());
            CompanyThreadLocal.setCompanyId(company.getCompanyId());
            new PipelineImportHelper().processImportPipeline(company.getCompanyId());
            LOGGER.info("Completed pipeline import for WebId: " + company.getWebId());
        }
        catch (Exception e)
        {
            LOGGER.error("Error during pipeline import for WebId: " + company.getWebId(), e);
        }
    }


    private void startLarImport(Company company)
    {
        try
        {
            LOGGER.info("Starting LAR import for WebId: " + company.getWebId());
            larImportAction.processLarImport(company);
            LOGGER.info("Completed LAR import for WebId: " + company.getWebId());
        }
        catch (Exception e)
        {
            LOGGER.error("Error during LAR import for WebId: " + company.getWebId(), e);
        }
    }


    private void shutdownExecutorService()
    {
        if (executorService != null)
        {
            executorService.shutdown();
            try
            {
                if (!executorService.awaitTermination(60, TimeUnit.SECONDS))
                {
                    executorService.shutdownNow();
                }
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                executorService.shutdownNow();
            }
        }
    }
}