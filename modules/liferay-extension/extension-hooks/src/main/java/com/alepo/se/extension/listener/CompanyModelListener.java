package com.alepo.se.extension.listener;

import com.alepo.se.extension.larimport.LarImportAction;
import com.alepo.se.extension.util.CompanyDataInitializerUtil;
import com.alepo.se.extension.utils.SystemUserImportHelper;
import com.alepo.se.workflow.helper.PipelineImportHelper;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = ModelListener.class)
public class CompanyModelListener extends BaseModelListener<Company>
{

    private static final Log LOGGER = LogFactoryUtil.getLog(CompanyModelListener.class);
    @Reference
    private LarImportAction larImportAction;


    @Override
    public void onAfterCreate(Company company) throws ModelListenerException
    {
        String webId = company.getWebId();
        LOGGER.info("Starting company initialization process for WebId: " + webId);
        try
        {
            CompanyDataInitializerUtil.initializeCompanyData(company);
            // Start pipeline import asynchronously
            startAsyncPipelineImport(company);
            // Start async LAR import
            startAsyncLarImport(company);
            processSystemUserImport(company);
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to initialize company data for WebId: " + webId, e);
            throw new ModelListenerException(e);
        }
    }


    public void processSystemUserImport(Company company)
    {
        LOGGER.info("Importing the System User for Company : " + company.getWebId());
        SystemUserImportHelper systemUserImportHelper = new SystemUserImportHelper();
        systemUserImportHelper.processSystemUserImport(company);
    }


    private void startAsyncPipelineImport(Company company)
    {
        Thread pipelineThread = new Thread(() -> {
            try
            {
                // Wait for 2 minutes to allow internal dependencies to be created
                Thread.sleep(120000);
                LOGGER.info("Starting async pipeline import for company: " + company.getWebId());
                CompanyThreadLocal.setCompanyId(company.getCompanyId());
                PipelineImportHelper pipelineImportHelper = new PipelineImportHelper();
                pipelineImportHelper.importPipeline();
                LOGGER.info("Completed async pipeline import for company: " + company.getWebId());
            }
            catch (Exception e)
            {
                LOGGER.error("Error during pipeline import for company: " + company.getWebId(), e);
            }
        });
        pipelineThread.setName("Pipeline-Import-Thread-" + company.getCompanyId());
        pipelineThread.start();
    }


    private void startAsyncLarImport(Company company)
    {
        Thread larThread = new Thread(() -> {
            try
            {
                // Wait for 2 minutes to allow internal dependencies to be created
                Thread.sleep(120000);
                LOGGER.info("Starting async LAR import for company: " + company.getWebId());
                larImportAction.processLarImport(company);
                LOGGER.info("Completed async LAR import for company: " + company.getWebId());
            }
            catch (Exception e)
            {
                LOGGER.error("Error during LAR import for company: " + company.getWebId(), e);
            }
        });
        larThread.setName("LAR-Import-Thread-" + company.getCompanyId());
        larThread.start();
    }
}