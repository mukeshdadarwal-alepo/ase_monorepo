package com.alepo.se.crm.subscriber.activity.listener.subscriberoperations;

import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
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
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


/**
 * @author ratnesh.sachan
 *
 *         All the subscriber related asynch operations is being invoked here
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class SubscriberPostOperationsListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(SubscriberPostOperationsListener.class);
    private final static AtomicInteger integer = new AtomicInteger(1);
    private static ExecutorService executor = Executors.newFixedThreadPool(5,
            thread -> new Thread(thread, Thread.currentThread().getName() + "-SubscriberPostOperationsListener-Thread-" + integer.getAndIncrement()));
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("SubscriberPostOperationsListener.activate()");
        try
        {
            _delegateHandlerService.registerPostListener(this);
        }
        catch (Exception ex)
        {
            logger.error("Error in executing post response: " + ex.getMessage());
        }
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
