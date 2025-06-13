package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookExecutionLogLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.WebhookUtil;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookProcessor;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookResult;
import com.alepo.se.crm.provisioning.webhook.producer.EventMessageProducer;
import com.alepo.se.crm.provisioning.webhook.util.WebhookHttpExecutor;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.scheduler.SchedulerEngineHelper;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.Map;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.MessageConsumer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


/**
 * Processor for handling webhook dead letter queue messages with fallback to database.
 * Attempts to process messages from ActiveMQ first, falls back to webhook logs if
 * ActiveMQ is unavailable.
 */
@Component(service = RequestProcessorAbstract.class)
public class WebhookDeadLetterProcessor extends RequestProcessorAbstract
{

    public WebhookDeadLetterProcessor() throws AlepoCustomException
    {
        super(null, false);
    }

    private static final Log _log = LogFactoryUtil.getLog(WebhookDeadLetterProcessor.class);
    private static final long DEFAULT_RECEIVE_TIMEOUT = 5000; // 5 seconds
    @Reference
    private SchedulerEngineHelper schedulerEngineHelper;
    @Reference
    private WebhookProcessor webhookProcessor;
    @Reference
    private EventMessageProducer eventMessageProducer;
    private String activeMQUrl;
    private ConnectionFactory connectionFactory;
    private Connection connection;
    private Session session;
    private boolean processing = false;


    @Activate
    @Modified
    protected void activate()
    {
        _log.info("Activating WebhookDeadLetterProcessor");
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        operation = ctx.getOperationCode();
        try
        {
            _log.info("Starting scheduled webhook dead letter processing");
            processDeadLetterQueue(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    private boolean initializeJMSResources()
    {
        try
        {
            if (connection != null)
            {
                return true;
            }
            Map<String, String> configuration = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationFW");
            activeMQUrl = configuration.get("activemq.url");
            if (activeMQUrl == null || activeMQUrl.trim().isEmpty())
            {
                _log.error("ActiveMQ URL configuration is missing");
                return false;
            }
            connectionFactory = new ActiveMQConnectionFactory(ActiveMQConnectionFactory.DEFAULT_USER, ActiveMQConnectionFactory.DEFAULT_PASSWORD,
                    activeMQUrl);
            connection = connectionFactory.createConnection();
            connection.start();
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            return true;
        }
        catch (Exception e)
        {
            _log.error("Failed to initialize ActiveMQ connection: " + e.getMessage(), e);
            closeJMSResources();
            return false;
        }
    }


    private void closeJMSResources()
    {
        try
        {
            if (session != null)
            {
                session.close();
                session = null;
            }
            if (connection != null)
            {
                connection.close();
                connection = null;
            }
        }
        catch (Exception e)
        {
            _log.error("Error closing JMS resources: " + e.getMessage(), e);
        }
    }


    public void processDeadLetterQueue(DelegateContext ctx)
    {
        if (processing)
        {
            _log.warn("Dead letter processor is already running, skipping this execution");
            return;
        }
        processing = true;
        try
        {
            boolean activeMQAvailable = initializeJMSResources();
            if (activeMQAvailable)
            {
                processFromActiveMQ(ctx);
            }
            else
            {
                _log.info("ActiveMQ not available, falling back to webhook logs processing");
                processMessage(ctx);
            }
        }
        finally
        {
            closeJMSResources();
            processing = false;
        }
    }


    private void processFromActiveMQ(DelegateContext ctx)
    {
        try
        {
            Queue dlq = session.createQueue(WebhookConstants.DEAD_LETTER_QUEUE_NAME);
            MessageConsumer consumer = session.createConsumer(dlq);
            TextMessage message = (TextMessage) consumer.receive(DEFAULT_RECEIVE_TIMEOUT);
            if (message == null)
            {
                // return;
            }
            processMessage(ctx);
            consumer.close();
            _log.info("Processed messages from ActiveMQ");
        }
        catch (Exception e)
        {
            _log.error("Error processing from ActiveMQ: " + e.getMessage(), e);
        }
    }


    private void processMessage(DelegateContext ctx)
    {
        try
        {
            long webhooklogId = GetterUtil.getLong(ctx.getValue("webhooklogId"), 0);
            WebhookExecutionLog webhookExecutionLog = WebhookExecutionLogLocalServiceUtil.getWebhookExecutionLog(webhooklogId);
            WebhookConfig webhook = WebhookConfigLocalServiceUtil.getWebhookConfig(webhookExecutionLog.getWebhookConfigId());
            List<WebhookParameter> headerParams = WebhookParameterLocalServiceUtil
                    .getWebhookParametersByConfigIdAndType(webhook.getWebhookConfigId());
            // Execute the webhook request
            String httpBody = "";
            if (ctx.containsKey("body"))
            {
                httpBody = ctx.getStringValue("body");
            }
            else
            {
                httpBody = webhookExecutionLog.getRequestBody();
            }

            // Preserve the userIndex from the original execution log
            long userIndex = webhookExecutionLog.getUserIndex();
            
            WebhookResult result = WebhookHttpExecutor.executeHttpRequest(webhookExecutionLog.getRequestUrl(), webhook.getHttpMethod(), httpBody,
                    headerParams, webhook, null);
                    
            // Update the log while preserving the userIndex
            WebhookUtil.updateLogWebhookExecution(webhooklogId, webhook, result, httpBody);
            if (userIndex > 0) {
                webhookExecutionLog = WebhookExecutionLogLocalServiceUtil.getWebhookExecutionLog(webhooklogId);
                webhookExecutionLog.setUserIndex(userIndex);
                WebhookExecutionLogLocalServiceUtil.updateWebhookExecutionLog(webhookExecutionLog);
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing dead letter message: " + e.getMessage(), e);
        }
    }
}