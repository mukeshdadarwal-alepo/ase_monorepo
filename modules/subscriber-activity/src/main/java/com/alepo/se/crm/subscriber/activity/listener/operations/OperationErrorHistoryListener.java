package com.alepo.se.crm.subscriber.activity.listener.operations;

import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


/**
 * Listens for error events in operations and records them for historical purposes. This
 * class implements the DelegatePostOperationListener interface to react to post-operation
 * events, specifically to handle and log errors that occur during delegate operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class OperationErrorHistoryListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(OperationErrorHistoryListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /**
     * Activates the component in the OSGi bundle context. This method is typically called
     * when the component is starting up and is responsible for any initialization logic.
     *
     * @param bundleContext The OSGi bundle context in which the component is being
     *            activated.
     *
     * @AIGeneratedComment.
     */
    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("OperationErrorHistoryListener.activate()");
        _delegateHandlerService.registerPostListener(this);
    }


    /**
     * Processes the response received from a delegate operation. This method takes the
     * context and the response object, and applies the necessary logic to handle the
     * outcome of the delegate operation.
     *
     * @param ctx The context in which the delegate operation was executed.
     * @param response The response from the delegate operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        if (response != null && response.getStatusCode() != null && response.getStatusCode() != 0)
        {
            String requestId = UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
            SubscriberOperationsErrorHistoryUtil errorHistoryThread = new SubscriberOperationsErrorHistoryUtil(ctx, response, requestId,
                    UserObjectThreadLocal.getObject(), CompanyThreadLocal.getCompanyId());
            executor.execute(errorHistoryThread);
        }
    }


    /**
     * Registers event listeners for handling various operations. This method should be
     * called to initialize all required listeners that the application depends on.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPostListener(this);
    }

    /**
     * A static nested class that implements the ThreadFactory interface. It provides a
     * mechanism for creating new threads on demand with a specific naming pattern and
     * other configurations.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class AsyncThreadFactory implements ThreadFactory
    {

        /**
         * An atomic integer used to generate unique identifiers for threads created by
         * the thread factory. It is initialized to 1 and is incremented each time a new
         * thread is created.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Creates a new thread using the provided Runnable object. The method increments
         * an atomic integer to ensure unique thread names.
         *
         * @param runnable The Runnable object to be executed by the new thread.
         * @return A new thread created with the specified runnable and a unique name.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-OperationsErrorHistory-Thread-" + integer.getAndIncrement());
        }
    }
}
