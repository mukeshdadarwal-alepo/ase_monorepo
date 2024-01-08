package com.alepo.se.crm.subscriber.activity.porcessor.chatbotlog;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.service.ChatbotLogsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.ChatbotLogs;
import com.alepo.se.crm.subscriber.model.Subscriber;


public class ChatbotLogProcessor implements Runnable
{

    private final static Log logger = LogFactoryUtil.getLog(ChatbotLogProcessor.class);
    private DelegateContext context;
    private DelegateResponse response;


    public ChatbotLogProcessor(DelegateContext context, DelegateResponse response)
    {
        this.context = context;
        this.response = response;
    }


    @Override
    public void run()
    {
        try
        {
            logger.info("Invoked ChatbotLogProcessor");
            createAndSaveChatbotLogs(context);
            logger.info("Done ChatbotLog Processing");
        }
        catch (SystemException | NoSuchSubscriberException e)
        {
            logger.error("Error while saving chatbot logs into database", e);
        }
    }


    private void createAndSaveChatbotLogs(DelegateContext context) throws SystemException, NoSuchSubscriberException
    {
        Subscriber subscriber = (Subscriber) context.getValue(Subscriber.class.getName());
        if (subscriber == null && context.containsKey("subscriberId"))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(context.getStringValue("subscriberId"));
        }
        if (subscriber != null)
        {
            long counter = CounterLocalServiceUtil.increment(ChatbotLogs.class.getName());
            ChatbotLogs model = ChatbotLogsLocalServiceUtil.createChatbotLogs(counter);
            model.setSubscriberId(subscriber.getSubscriberId());
            model.setSubscriberIndex(subscriber.getSubscriberIndex());
            model.setOperationName(context.getOperationCode());
            model.setTimestamp(new Date());
            model.setStatus(response.getStatusCode() == 0 ? 0 : 1);
            if (context.containsKey("transactionid") && !StringUtils.isEmpty(context.getStringValue("transactionid")))
            {
                model.setTransactionId(context.getStringValue("transactionid"));
            }
            else
            {
                model.setTransactionId(UUID.randomUUID().toString());
            }
            ChatbotLogsLocalServiceUtil.addChatbotLogs(model);
        }
        else
        {
            logger.error("Subscriber not found, cannot log operation into chatbot logs");
        }
    }
}
