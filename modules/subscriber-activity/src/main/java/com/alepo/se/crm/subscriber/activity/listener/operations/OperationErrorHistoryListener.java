/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.operations;

import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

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


// TODO: Auto-generated Javadoc
/**
 * The class OperationErrorHistoryListener receives operation error history events. The
 * class that is interested in processing a operation error history event implements this
 * interface and the object created with that class is registered with a component using
 * the component's <code>addOperationErrorHistoryListener<code> method. When the operation
 * error history event occurs, that object's appropriate method is invoked.
 *
 * @see OperationErrorHistoryEvent
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class OperationErrorHistoryListener implements DelegatePostOperationListener
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(OperationErrorHistoryListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("OperationErrorHistoryListener.activate()");
        _delegateHandlerService.registerPostListener(this);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.handler.listener.DelegatePostOperationListener#processResponse(
     * com.alepo.delegate.handler.DelegateContext,
     * com.alepo.delegate.handler.DelegateResponse)
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        if (response != null && response.getStatusCode() != null && response.getStatusCode() != 0)
        {
            String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            SubscriberOperationsErrorHistoryUtil errorHistoryThread = new SubscriberOperationsErrorHistoryUtil(ctx, response, requestId,
                    UserObjectThreadLocal.getObject());
            executor.execute(errorHistoryThread);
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

        /** The integer. */
        private final AtomicInteger integer = new AtomicInteger(1);


        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-OperationsErrorHistory-Thread-" + integer.getAndIncrement());
        }
    }
}
