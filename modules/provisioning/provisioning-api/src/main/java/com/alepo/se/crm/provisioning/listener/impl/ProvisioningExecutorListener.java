package com.alepo.se.crm.provisioning.listener.impl;

import com.alepo.se.crm.provisioning.executor.ProvisioningCommandExecutor;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


/**
 * Listens for post-operation events in the provisioning process and handles them.
 *
 * This class is designed to react to the completion of delegate operations within a
 * provisioning workflow. It implements the DelegatePostOperationListener to receive
 * notifications and process them accordingly. The listener is responsible for executing
 * any follow-up actions that are required after a delegate operation has been performed,
 * such as updating the provisioning state or initiating compensating transactions in case
 * of failures.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class ProvisioningExecutorListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(ProvisioningExecutorListener.class);
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    /**
     * Activates the provisioning executor listener within the OSGi bundle context.
     *
     * This method is called when the OSGi framework starts the bundle containing this
     * listener. It is responsible for initializing any resources and registering the
     * listener with the appropriate service to start listening to provisioning events.
     *
     * @param bundleContext The execution context of the OSGi bundle being activated.
     *
     * @AIGeneratedComment.
     */
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("AuditTrailPostListener.activate()");
        try
        {
            _delegateHandlerService.registerPostListener(this);
            //
        }
        catch (Exception ex)
        {
            logger.error("Error in executing post response: " + ex.getMessage());
        }
    }


    /**
     * Processes the response received from a delegate operation.
     *
     * This method is invoked after a delegate operation has completed, allowing for
     * post-processing of the response. It is responsible for handling success or error
     * scenarios, updating the context accordingly, and triggering any subsequent actions
     * required as part of the provisioning workflow.
     *
     * @param ctx The DelegateContext containing information about the current
     *            provisioning operation and state.
     * @param response The DelegateResponse returned by the delegate operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            ProvisioningCommandExecutor executor = new ProvisioningCommandExecutor();
            executor.processCommand(response.getStatusCode());
        }
        catch (RuntimeException ex)
        {
            logger.error("Failed to execute provisioning queue ::" + ex.getMessage());
            logger.debug(ex);
        }
    }
}
