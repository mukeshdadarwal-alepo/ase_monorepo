package com.alepo.se.hooks.startup;

import com.alepo.se.workflow.helper.PipelineImportHelper;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.module.framework.ModuleServiceLifecycle;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Represents an action that is triggered as part of a pipeline workflow import process.
 *
 * This class implements the LifecycleAction interface and is designed to handle specific
 * actions during the import of a pipeline workflow. It is typically used in scenarios
 * where workflows are being imported from external sources and need to be integrated into
 * the system's existing lifecycle management.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=application.startup.events"}, service = LifecycleAction.class)
public class PipelineWorkflowImportAction implements LifecycleAction
{

    private static final Log _logger = LogFactoryUtil.getLog(PipelineWorkflowImportAction.class);
    //
    @Reference(target = ModuleServiceLifecycle.PORTAL_INITIALIZED)
    private ModuleServiceLifecycle _portalInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.PORTLETS_INITIALIZED)
    private ModuleServiceLifecycle _portletsInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.SYSTEM_CHECK)
    private ModuleServiceLifecycle _systmeCheckInitialized;


    /**
     * Activates the component or service that this class represents. This method is
     * typically called to transition the component from an inactive or initial state to
     * an active state, ready to process requests or perform its primary functions.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _logger.info("PipelineWorkflowImportAction activated");
        PipelineImportHelper helper = new PipelineImportHelper();
        helper.processStartUpPipelineImport();
    }


    /**
     * Processes the given lifecycle event by executing the corresponding action. This
     * method is a part of the lifecycle management system and is responsible for handling
     * the various stages of a lifecycle event, such as initiation, execution, and
     * completion. It ensures that the necessary actions are taken at each stage of the
     * event.
     *
     * @param lifecycleEvent The lifecycle event to be processed.
     * @throws ActionException If there is an error in processing the lifecycle event.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException
    {
        _logger.info("PipelineWorkflowImportAction LifecycleEvent called successfully !");
    }
}