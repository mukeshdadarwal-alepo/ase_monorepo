/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class ProvisioningExecutorListener provides information on provisioning executor
 * events. This class processes the provisioning executor event and implements this
 * interface. The object created with this class is registered with a component using the
 * component's <code>addProvisioningExecutorListener<code> method and when the
 * provisioning executor event occurs, that object's appropriate method is invoked.
 * 
 * @see ProvisioningExecutorEvent
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class ProvisioningExecutorListener implements DelegatePostOperationListener
{

    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(ProvisioningExecutorListener.class);
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.handler.listener.DelegatePostOperationListener#
     * processResponse( com.alepo.delegate.handler.DelegateContext,
     * com.alepo.delegate.handler.DelegateResponse)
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
