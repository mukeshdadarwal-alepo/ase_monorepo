package com.alepo.se.crm.subscriber.activity.listener.subscriberoperations;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.log4j.MDC;


/**
 * @author hussain.rana
 *
 * All the subscriber related asynch operations is being invoked here
 */
public class SubscriberPostOperationsListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(SubscriberPostOperationsListener.class);
    private final static AtomicInteger integer = new AtomicInteger(1);
    private static ExecutorService executor = Executors.newFixedThreadPool(5,
            thread -> new Thread(thread, Thread.currentThread().getName() + "-SubscriberPostOperationsListener-Thread-" + integer.getAndIncrement()));


    /* (non-Javadoc)
     * @see com.alepo.delegate.handler.listener.DelegatePostOperationListener#processResponse(com.alepo.delegate.handler.DelegateContext, com.alepo.delegate.handler.DelegateResponse)
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        logger.debug("SubscriberPostOperationsListener called");
        if (response != null && response.getStatusCode() != null && response.getStatusCode() == 0)
        {
            String requestId = UIHelper.getNonNullStringValue(MDC.get("RequestId"));
            SubscriberPostOperationsUtil util = new SubscriberPostOperationsUtil(ctx, requestId);
            CompletableFuture.runAsync(util, executor);
        }
    }


    /**
     * Registers the listeners.
     */
    public void registerListeners() throws Exception
    {
        logger.debug("registerListeners called");
        DelegateHandler.getInstance().registerPostListener(this);
    }
}
