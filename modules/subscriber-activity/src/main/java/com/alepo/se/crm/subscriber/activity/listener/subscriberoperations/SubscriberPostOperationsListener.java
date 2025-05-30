package com.alepo.se.crm.subscriber.activity.listener.subscriberoperations;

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

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


/**
 * The SubscriberPostOperationsListener class listens for post-operation events related to
 * subscribers and performs actions based on those events.
 *
 * It implements the DelegatePostOperationListener interface to ensure that it can respond
 * to post-operation events as expected by the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class SubscriberPostOperationsListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(SubscriberPostOperationsListener.class);
    /**
     * A thread-safe counter used to generate unique integers across multiple threads. The
     * counter is initialized with a starting value of 1.
     *
     * @AIGeneratedComment.
     */
    private final static AtomicInteger integer = new AtomicInteger(1);
    private static ExecutorService executor = Executors.newFixedThreadPool(5,
            thread -> new Thread(thread, Thread.currentThread().getName() + "-SubscriberPostOperationsListener-Thread-" + integer.getAndIncrement()));
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /**
     * Activates the component within the OSGi bundle context. This method is called when
     * the OSGi framework starts the component. It is responsible for any initialization
     * or setup required to prepare the component for operation.
     *
     * @param bundleContext The execution context of the OSGi bundle containing this
     *            component.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the response received from a delegate operation. This method takes the
     * context and response objects, performs necessary post-processing tasks such as
     * logging, auditing, or additional business logic that needs to be executed after the
     * delegate operation has completed.
     *
     * @param ctx The context in which the delegate operation was executed.
     * @param response The response from the delegate operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        logger.debug("SubscriberPostOperationsListener called");
        if (response != null && response.getStatusCode() != null && response.getStatusCode() == 0)
        {
            String requestId = UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
            SubscriberPostOperationsUtil util = new SubscriberPostOperationsUtil(ctx, requestId, CompanyThreadLocal.getCompanyId());
            CompletableFuture.runAsync(util, executor);
        }
    }


    /**
     * Registers all necessary listeners for handling post-operations. This method should
     * be called to ensure that the system is monitoring and responding to the relevant
     * events.
     *
     * @throws Exception if any error occurs during the registration process.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners() throws Exception
    {
        logger.debug("registerListeners called");
        DelegateHandler.getInstance().registerPostListener(this);
    }
}
