package com.alepo.se.crm.subscriber.activity.processor.chatbotlog;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Arrays;
import java.util.List;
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
 * The ChatbotLogListener class listens for post-operation events in a chatbot system.
 *
 * This class implements the DelegatePostOperationListener interface and is responsible
 * for logging or handling events that occur after certain operations within the chatbot
 * system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = DelegatePostOperationListener.class)
public class ChatbotLogListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(ChatbotLogListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    /**
     * Activates the component within the OSGi bundle context. This method is called when
     * the OSGi framework starts the component. It can be used to perform initialization
     * tasks.
     *
     * @param bundleContext The bundle context provided by the OSGi framework.
     *
     * @AIGeneratedComment.
     */
    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.debug("ChatbotLogListener.activate()");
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
     * Processes the response from a delegate operation. This method takes the context and
     * the response from a delegate call and applies the necessary logic to handle the
     * result.
     *
     * @param ctx The context in which the delegate operation was executed.
     * @param response The response from the delegate operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            String chatbotUser = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Chatbot", "chatbotUser");
            if (ctx.getUser() != null && chatbotUser.equals(ctx.getUser().getScreenName()))
            {
                String operation = ctx.getOperationCode();
                String chatbotOperations = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Chatbot",
                        "chatbotLoggedOperations");
                List<String> chatbotOperationsList = Arrays.asList(chatbotOperations.split(","));
                if (chatbotOperationsList.contains(operation))
                {
                    logger.info("Called ChatbotLogListener");
                    ChatbotLogProcessor chatbotLogProcessor = new ChatbotLogProcessor(ctx, response, CompanyThreadLocal.getCompanyId());
                    executor.execute(chatbotLogProcessor);
                }
            }
        }
        catch (SystemException e)
        {
            logger.error("Error while getting system config for  chatbotLoggedOperations", e);
        }
    }


    /**
     * Registers event listeners to handle various events. This method is responsible for
     * setting up listeners that will respond to specific events during the application
     * runtime.
     *
     * @AIGeneratedComment.
     */
    public void registerListeners()
    {
        logger.debug("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPostListener(this);
    }

    /**
     * The AsyncThreadFactory is a static inner class that implements the ThreadFactory
     * interface. It provides a mechanism for creating new threads on-demand for
     * asynchronous task execution.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private static class AsyncThreadFactory implements ThreadFactory
    {

        /**
         * An atomic integer used to generate thread-safe, incrementing sequence numbers
         * for threads. This variable ensures unique thread identifiers can be generated
         * in a multi-threaded environment.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Creates a new thread using the provided Runnable object. This method is
         * typically used by an Executor to create a new thread for task execution.
         *
         * @param runnable The Runnable object that the new thread will execute.
         * @return A new Thread object that is ready to be started.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "-ChatbotLogListener-Thread-" + integer.getAndIncrement());
        }
    }
}
