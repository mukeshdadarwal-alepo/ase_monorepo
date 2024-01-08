/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.operations;

import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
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


// TODO: Auto-generated Javadoc
/**
 * The class OperationHistoryListener receives operation history events. The class that is
 * interested in processing a operation history event implements this interface and the
 * object created with that class is registered with a component using the component's
 * <code>addOperationHistoryListener<code> method. When the operation history event
 * occurs, that object's appropriate method is invoked.
 *
 * @see OperationHistoryEvent
 */
public class OperationHistoryListener implements DelegatePostOperationListener
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(OperationHistoryListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(5,new AsyncThreadFactory());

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
        if (response.getStatusCode() == 0)
        {
            String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            SubscriberOperationsHistoryUtil historyThread = new SubscriberOperationsHistoryUtil(ctx, response, requestId);
            executor.execute(historyThread);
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
            return new Thread(runnable, Thread.currentThread().getName() + "-OperationsHistory-Thread-" + integer.getAndIncrement());
        }
    }
}
