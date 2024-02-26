package com.alepo.se.crm.subscriber.activity.listener.subscriberlock;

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


@Component(immediate = true, service = DelegatePreOperationListener.class)
public class SubscriberLockStateListener implements DelegatePreOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(SubscriberLockStateListener.class);


    @Activate
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("SubscriberLockStateListener.activate()");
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