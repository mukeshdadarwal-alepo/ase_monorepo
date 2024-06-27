package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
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
 * The RollBackListener class listens for post-operation events and handles rollback
 * operations when certain conditions are met.
 *
 * This class implements the DelegatePostOperationListener interface and is designed to
 * react to specific events that may require a rollback action to maintain data integrity
 * and consistency.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class RollBackListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(RollBackListener.class);
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    /**
     * Activates the component within the OSGi BundleContext. This method is typically
     * called when the OSGi framework starts the bundle containing this component. It can
     * be used to set up necessary state or register services.
     *
     * @param bundleContext The execution context of the OSGi runtime.
     *
     * @AIGeneratedComment.
     */
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("RollBackListener.activate()");
        try
        {
            _delegateHandlerService.registerPostListener(this);
        }
        catch (Exception ex)
        {
            logger.error("Error in executing post response: " + ex.getMessage());
        }
    }


    /**
     * Processes the response from a delegate operation. It evaluates the response content
     * and performs necessary actions, such as triggering rollbacks or logging, based on
     * the response status.
     *
     * @param ctx The context of the delegate operation.
     * @param response The response from the delegate operation to be processed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        if (!response.isSucceeded())
        {
            try
            {
                RollBackUtil rollBackUtil = new RollBackUtil();
                rollBackUtil.rollbackInventoryTransfer(ctx);
                OperationsEvent operationsEvent = ctx.getOperationEvent();
                if (operationsEvent != null)
                {
                    if (operationsEvent.isRollBackSupported() && ctx.containsKey(Subscriber.class.getName()))
                    {
                        rollBackUtil.rollBack(ctx, response);
                        logger.debug("Rollback called");
                        //
                        if ("addSubscriber".equalsIgnoreCase(operationsEvent.getCommandName()))
                        {
                            long subscriberIndex = (long) ctx.getValue("subscriberIndex");
                            // Removed index removal from lucene search index
                        }
                    }
                }
            }
            catch (Exception ex)
            {
                logger.error("Failed to rollback operation :" + ex.getMessage());
                logger.error(ex);
            }
        }
    }


    /**
     * Registers event listeners that handle various post-operation events. This method
     * should be called to ensure that the RollBackListener is actively listening to
     * relevant events and can perform rollbacks when necessary.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPostListener(this);
    }
}
