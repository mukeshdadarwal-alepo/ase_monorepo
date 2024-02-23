/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


// TODO: Auto-generated Javadoc
/**
 * The class CloneUserStateListener receives clone user state events. The class that is
 * interested in processing a clone user state event implements this interface and the
 * object created with that class is registered with a component using the component's
 * <code>addCloneUserStateListener<code> method. When the clone user state event occurs,
 * that object's appropriate method is invoked.
 *
 * @see CloneUserStateEvent
 */
@Component(immediate = true, service = DelegatePreOperationListener.class)
public class CloneUserStateListener implements DelegatePreOperationListener
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CloneUserStateListener.class);


    @Activate
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("CloneUserStateListener.activate()");
        try
        {
            _delegateHandlerService.registerPreListener(this);
        }
        catch (Exception e)
        {
            logger.error("AdministratorBundleActivator.activate()" + e.getMessage());
        }
    }

    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.handler.listener.DelegatePreOperationListener#processContext(com
     * .alepo.delegate.handler.DelegateContext)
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
