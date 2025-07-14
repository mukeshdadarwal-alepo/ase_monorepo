package com.alepo.se.extension.listener;

import com.alepo.se.extension.larimport.LarImportAction;
import com.alepo.se.extension.util.CompanyDataInitializerUtil;
import com.alepo.se.extension.util.TenantArtifactHandler;
import com.alepo.se.extension.utils.DependencyUtil;
import com.alepo.se.extension.utils.SystemUserImportHelper;
import com.alepo.se.hooks.startup.ServiceAccessPolicyService;
import com.alepo.se.workflow.helper.PipelineImportHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.cache.CacheRegistryUtil;
import com.liferay.portal.kernel.dao.orm.EntityCacheUtil;
import com.liferay.portal.kernel.dao.orm.FinderCacheUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.webcache.WebCachePoolUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = ModelListener.class)
public class CompanyModelListener extends BaseModelListener<Company>
{

    private static final Log LOGGER = LogFactoryUtil.getLog(CompanyModelListener.class);
    @Reference
    private LarImportAction larImportAction;
    @Reference
    private ServiceAccessPolicyService _serviceAccessPolicyService;


    @Activate
    protected void activate()
    {
        LOGGER.info("CompanyModelListener activated");
    }


    @Override
    public void onAfterCreate(Company company) throws ModelListenerException
    {
        String webId = company.getWebId();
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        LOGGER.info("Starting company initialization process for WebId: " + webId);
        try
        {
            CompanyDataInitializerUtil.initializeCompanyData(company);
            if (!company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID)))
            {
                clearCache();
                Thread thread = new Thread(() -> {
                	ServiceContextThreadLocal.pushServiceContext(serviceContext);
                    processDataImport(company);
                });
                thread.start();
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


    private void processDataImport(Company company)
    {
        try
        {
            long companyId = DependencyUtil.waitForDependencies(company);
            if (companyId > 0)
            {
                LOGGER.info("Company creation validated for WebId: " + company.getWebId());
                CompanyThreadLocal.setCompanyId(companyId);
                performAllImports(company);
            }
            else
            {
                LOGGER.error("Failed to validate company dependencies for WebId: " + company.getWebId());
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error in company validation for WebId: " + company.getWebId(), e);
        }
    }


    private void performAllImports(Company company)
    {
        copyTenantArtifacts(company);
        processSystemUserImport(company);
        startPipelineImport(company);
        startLarImport(company);
        _serviceAccessPolicyService.updateSAPEntry(company.getCompanyId());
    }


    private void copyTenantArtifacts(Company company)
    {
        try
        {
            LOGGER.info("Starting template files processing for WebId: " + company.getWebId());
            new TenantArtifactHandler().copyTenantArtifacts(company);
            LOGGER.info("Completed template files processing for WebId: " + company.getWebId());
        }
        catch (Exception e)
        {
            LOGGER.error("Error during template files processing for WebId: " + company.getWebId(), e);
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
}