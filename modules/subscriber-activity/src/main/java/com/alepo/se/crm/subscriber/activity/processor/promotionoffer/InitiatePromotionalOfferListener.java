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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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


/**
 * The InitiatePromotionalOfferListener class listens for post-operation events related to
 * promotional offers. It implements the DelegatePostOperationListener interface to handle
 * specific business logic after certain operations are performed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class InitiatePromotionalOfferListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(InitiatePromotionalOfferListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    /**
     * Activates the component within the OSGi bundle context. This method is called when
     * the OSGi framework starts the bundle containing this component.
     *
     * @param bundleContext The execution context of the bundle being activated.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the response received from a delegate operation. The method takes the
     * context and response objects, performs necessary processing, and updates the system
     * state accordingly.
     *
     * @param ctx The context in which the delegate operation was executed.
     * @param response The response from the delegate operation.
     *
     * @AIGeneratedComment.
     */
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
                    UserObjectThreadLocal.getObject(), CompanyThreadLocal.getCompanyId());
            executor.execute(initPromoOffer);
        }
    }


    /**
     * Registers event listeners to handle various system events. This method should be
     * called during the initialization process to ensure that the system is able to
     * respond to events.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPostListener(this);
    }

    /**
     * The AsyncThreadFactory class is a static nested class that implements the
     * ThreadFactory interface. It is responsible for creating new threads on demand for
     * asynchronous operations.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class AsyncThreadFactory implements ThreadFactory
    {

        /**
         * An AtomicInteger to keep track of the next thread number. It is used to assign
         * a unique number to each thread created by the thread factory.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Creates a new thread using the provided Runnable object. This method is
         * typically used by an Executor to create a new thread.
         *
         * @param runnable The Runnable object that the new thread will execute.
         * @return The newly created thread.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-InitiatePromotionalOffer-Thread-" + integer.getAndIncrement());
        }
    }
}
