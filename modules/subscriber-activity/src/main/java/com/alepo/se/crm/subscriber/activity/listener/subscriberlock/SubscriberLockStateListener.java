package com.alepo.se.crm.subscriber.activity.listener.subscriberlock;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.listener.DelegatePreOperationListener;
import com.alepo.product.ase.model.OperationsEvent;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class SubscriberLockStateListener implements DelegatePreOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(SubscriberLockStateListener.class);

    public void processContext(DelegateContext ctx) throws AlepoCustomException
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        if ((operationsEvent != null) && (operationsEvent.isOperationHistorySupported())
                && !("addSubscriber".equalsIgnoreCase(ctx.getOperationCode()) || "addSubscriberMigration".equalsIgnoreCase(ctx.getOperationCode())))
        {
            try
            {
                SubscriberUtil.addSubscriberInContext(ctx);
            }
            catch (NullPointerException e)
            {
                logger.trace("Error occurred : " + e.getMessage());
            }
            logger.debug("Subscriber Context : " + ctx);
        }
    }


    public void registerListeners()
    {
        logger.debug("SubscriberLockStateListener registered");
        DelegateHandler.getInstance().registerPreListener(this);
    }
}