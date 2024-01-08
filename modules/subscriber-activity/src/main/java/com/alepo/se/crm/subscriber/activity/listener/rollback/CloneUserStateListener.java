/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandler;
import com.alepo.delegate.handler.listener.DelegatePreOperationListener;
import com.alepo.product.ase.model.OperationsEvent;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


// TODO: Auto-generated Javadoc
/**
 * The class CloneUserStateListener receives clone user state events.
 * The class that is interested in processing a clone user state
 * event implements this interface and the object created
 * with that class is registered with a component using the
 * component's <code>addCloneUserStateListener<code> method. When
 * the clone user state event occurs, that object's appropriate
 * method is invoked.
 *
 * @see CloneUserStateEvent
 */
public class CloneUserStateListener implements DelegatePreOperationListener
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CloneUserStateListener.class);


    /* (non-Javadoc)
     * @see com.alepo.delegate.handler.listener.DelegatePreOperationListener#processContext(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    public void processContext(DelegateContext ctx) throws AlepoCustomException
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        if (operationsEvent != null && operationsEvent.isRollBackSupported())
        {
            SubscriberUtil.addSubscriberInContext(ctx);
            CloneUserStateUtil cloneUserStateUtil = new CloneUserStateUtil();
            cloneUserStateUtil.closeUserState(ctx);
        }
    }


    /**
     * Registers the listeners.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPreListener(this);
    }
}
