package com.alepo.se.hooks.startup;

import com.alepo.se.extension.util.TemplateFilesHandler;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


@Component(property = {"key=application.startup.events", "service.ranking:Integer=-100"}, service = LifecycleAction.class)
public class TemplateFilesProcessingAction implements LifecycleAction
{

    private static final Log logger = LogFactoryUtil.getLog(TemplateFilesProcessingAction.class);
    private ExecutorService executorService;


    @Activate
    public void activate()
    {
        logger.info("Activating Template Processing Action");
        executorService = Executors.newCachedThreadPool();
        processTemplateFiles();
    }


    @Deactivate
    protected void deactivate()
    {
        shutdownExecutorService();
        logger.info("Template Processing Action deactivated");
    }


    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        logger.trace("Processing lifecycle event in TemplateProcessingAction");
    }


    public void processTemplateFiles()
    {
        try
        {
            for (Company company : CompanyLocalServiceUtil.getCompanies())
            {
                final Company currentCompany = company;
                executorService.submit(() -> {
                    try
                    {
                        logger.info("Processing template files for Company: " + currentCompany.getWebId());
                        TemplateFilesHandler templateFilesHandler = new TemplateFilesHandler();
                        templateFilesHandler.processTemplateFiles(currentCompany);
                    }
                    catch (Exception e)
                    {
                        logger.error("Error processing template files for company " + currentCompany.getWebId(), e);
                    }
                });
            }
        }
        catch (Exception e)
        {
            logger.error("Error retrieving companies for template processing", e);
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