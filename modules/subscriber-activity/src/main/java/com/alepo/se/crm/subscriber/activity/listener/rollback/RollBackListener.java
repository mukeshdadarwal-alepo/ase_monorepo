/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import com.alepo.se.crm.subscriber.model.Subscriber;


/**
 * The class RollBackListener receives roll back events. The class that is interested in
 * processing a roll back event implements this interface and the object created with that
 * class is registered with a component using the component's
 * <code>addRollBackListener<code> method. When the roll back event occurs, that object's
 * appropriate method is invoked.
 * 
 * @see RollBackEvent
 */
public class RollBackListener implements DelegatePostOperationListener
{

    /** The _log. */
    private static Log logger = LogFactoryUtil.getLog(RollBackListener.class);


    /**
     * Processes the response.
     * 
     * @param ctx the ctx
     * @param response the response
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        if (response != null && response.getStatusCode() != null && response.getStatusCode() != 0)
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
     * Registers the listeners.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPostListener(this);
    }
}
