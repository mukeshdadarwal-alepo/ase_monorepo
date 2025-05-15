package com.alepo.se.crm.subscriber.activity.processor.chatbotlog;

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.ChatbotLogs;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ChatbotLogsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Date;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;


/**
 * The ChatbotLogProcessor class is responsible for processing chatbot interaction logs.
 *
 * This class implements the Runnable interface, allowing it to be executed on a separate
 * thread. It provides functionality to create and save logs based on interactions with a
 * chatbot. The logs are useful for monitoring and analyzing chatbot performance and user
 * interactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ChatbotLogProcessor implements Runnable
{

    private final static Log logger = LogFactoryUtil.getLog(ChatbotLogProcessor.class);
    private DelegateContext context;
    private DelegateResponse response;
    private long companyId;


    /**
     * Constructs a ChatbotLogProcessor with the specified delegate context and response.
     * This constructor initializes the processor with the data required to create chatbot
     * logs during its execution.
     *
     * @param context The delegate context that provides information necessary for log
     *            creation.
     * @param response The delegate response that may contain additional data for the
     *            logs.
     *
     * @AIGeneratedComment.
     */
    public ChatbotLogProcessor(DelegateContext context, DelegateResponse response, long companyId)
    {
        this.context = context;
        this.response = response;
        this.companyId = companyId;
    }


    /**
     * The entry point for executing the ChatbotLogProcessor when run in a separate
     * thread. This method is expected to invoke the internal process for creating and
     * saving chatbot logs. It handles any exceptions thrown during the log creation
     * process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(companyId);
            logger.info("Invoked ChatbotLogProcessor");
            createAndSaveChatbotLogs(context);
            logger.info("Done ChatbotLog Processing");
        }
        catch (SystemException | NoSuchSubscriberException e)
        {
            logger.error("Error while saving chatbot logs into database", e);
        }
        finally
        {
            this.companyId = 0;
            this.context = null;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Creates and saves chatbot logs based on the provided delegate context. This method
     * encapsulates the logic for generating log entries and persisting them to the
     * system's storage. It may throw exceptions if the subscriber is not found or if a
     * system error occurs during the logging process.
     *
     * @param context The delegate context containing information for log creation.
     * @throws SystemException If a system error prevents logging.
     * @throws NoSuchSubscriberException If the subscriber referenced in the context does
     *             not exist.
     *
     * @AIGeneratedComment.
     */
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
