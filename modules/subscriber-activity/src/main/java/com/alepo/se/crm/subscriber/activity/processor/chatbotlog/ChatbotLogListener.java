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


@Component(immediate = true, service = DelegatePostOperationListener.class)
public class ChatbotLogListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(ChatbotLogListener.class);
    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
    @Reference
    private DelegateHandlerService _delegateHandlerService;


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
                    ChatbotLogProcessor chatbotLogProcessor = new ChatbotLogProcessor(ctx, response);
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
            return new Thread(runnable, Thread.currentThread().getName() + "-ChatbotLogListener-Thread-" + integer.getAndIncrement());
        }
    }
}
