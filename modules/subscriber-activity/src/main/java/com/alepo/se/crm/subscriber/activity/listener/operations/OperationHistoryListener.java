package com.alepo.se.crm.subscriber.activity.listener.operations;

import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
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
import com.liferay.portal.kernel.util.GetterUtil;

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
 * The OperationHistoryListener class listens for post-operation events and handles them
 * accordingly.
 *
 * This class implements the DelegatePostOperationListener interface and is designed to
 * record or react to the completion of operations within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class OperationHistoryListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(OperationHistoryListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(50, new AsyncThreadFactory());
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /**
     * Activates the component within an OSGi bundle context.
     *
     * This method is called when the OSGi framework starts the bundle containing this
     * component. It is responsible for any initialization and configuration needed to set
     * up the component in the given bundle context.
     *
     * @param bundleContext The execution context of the bundle being activated.
     *
     * @AIGeneratedComment.
     */
    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("OperationHistoryListener.activate()");
        _delegateHandlerService.registerPostListener(this);
    }


    /**
     * Processes the response received from a delegate operation.
     *
     * This method takes the context of the delegate operation and the response object,
     * applying necessary logic and handling to interpret and act upon the response.
     *
     * @param ctx The context of the delegate operation.
     * @param response The response from the delegate operation to be processed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        if (response.getStatusCode() == 0)
        {
            String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            long companyId = GetterUtil.getLong(UIHelper.getNonNullStringValue(MDC.get("companyId")), CompanyThreadLocal.getCompanyId());
            SubscriberOperationsHistoryUtil historyThread = new SubscriberOperationsHistoryUtil(ctx, response, requestId,
                    UserObjectThreadLocal.getObject(), companyId);
            executor.execute(historyThread);
            historyThread = null;
        }
    }


    /**
     * Registers event listeners that are notified after certain operations are performed.
     * This method should be called to initialize and bind the listeners to the desired
     * events.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPostListener(this);
    }

    /**
     * The AsyncThreadFactory class is a custom implementation of the ThreadFactory
     * interface that generates new threads for asynchronous operations.
     *
     * This factory ensures that each created thread is properly named and configured
     * before being returned to the caller.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class AsyncThreadFactory implements ThreadFactory
    {

        /**
         * An atomic integer counter initialized to 1, used for thread naming to ensure
         * thread names are unique.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Creates a new thread using the provided Runnable object.
         *
         * @param runnable The Runnable object that the new thread will execute.
         * @return A new thread ready to be started that will execute the given Runnable.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-OperationsHistory-Thread-" + integer.getAndIncrement());
        }
    }
}
