package com.alepo.se.crm.subscriber.activity.processor.promotionoffer;

import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.alepo.se.crm.subscriber.activity.processor.promotionoffer.InitiatePromotionalOfferProcessor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.log4j.MDC;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = DelegatePostOperationListener.class)
public class InitiatePromotionalOfferListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(InitiatePromotionalOfferListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("InitiatePromotionalOfferListener.activate()");
        try
        {
            _delegateHandlerService.registerPostListener(this);
        }
        catch (Exception ex)
        {
            logger.error("Error in executing post response: " + ex.getMessage());
        }
    }


    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        String operation = ctx.getOperationCode();
        if (response.getStatusCode() == 0
                && ("addSubscriber".equals(operation) || "SwitchProduct".equals(operation) || "purchaseService".equals(operation)))
        {
            logger.info("Calling InitiatePromotionalOfferListener");
            String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            InitiatePromotionalOfferProcessor initPromoOffer = new InitiatePromotionalOfferProcessor(ctx, response, requestId,
                    UserObjectThreadLocal.getObject());
            executor.execute(initPromoOffer);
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

    private static class AsyncThreadFactory implements ThreadFactory
    {

        private final AtomicInteger integer = new AtomicInteger(1);


        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-InitiatePromotionalOffer-Thread-" + integer.getAndIncrement());
        }
    }
}
