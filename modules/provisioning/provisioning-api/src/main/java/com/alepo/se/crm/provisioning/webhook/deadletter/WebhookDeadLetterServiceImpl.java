package com.alepo.se.crm.provisioning.webhook.deadletter;

import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.model.WebhookDeadLetterMessage;
import com.alepo.se.crm.provisioning.webhook.service.WebhookDeadLetterService;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import java.util.List;
import java.util.Map;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.ReferenceCardinality;
import org.osgi.service.component.annotations.ReferencePolicy;
import org.osgi.service.component.annotations.ReferencePolicyOption;


/**
 * Implementation of WebhookDeadLetterService that sends failed messages to ActiveMQ.
 */
@Component(immediate = true, service = WebhookDeadLetterService.class)
public class WebhookDeadLetterServiceImpl implements WebhookDeadLetterService
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookDeadLetterServiceImpl.class);
    @Reference(
            service = SystemConfigurationsLocalService.class, cardinality = ReferenceCardinality.MANDATORY, policy = ReferencePolicy.STATIC,
            policyOption = ReferencePolicyOption.GREEDY)
    private volatile SystemConfigurationsLocalService systemConfigurationsLocalService;
    private String activeMQUrl;
    private ConnectionFactory connectionFactory;
    private Connection connection;
    private Session session;
    private MessageProducer producer;


    @Activate
    protected void activate()
    {
        try
        {
            Map<String, String> configuration = systemConfigurationsLocalService.getConfiguration("admin", "NotificationFW");
            activeMQUrl = configuration.get("activemq.url");
            if (activeMQUrl == null || activeMQUrl.trim().isEmpty())
            {
                _log.error("ActiveMQ URL configuration is missing");
                return;
            }
            connectionFactory = new ActiveMQConnectionFactory(ActiveMQConnectionFactory.DEFAULT_USER, ActiveMQConnectionFactory.DEFAULT_PASSWORD,
                    activeMQUrl);
            connection = connectionFactory.createConnection();
            connection.start();
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination destination = session.createQueue(WebhookConstants.DEAD_LETTER_QUEUE_NAME);
            producer = session.createProducer(destination);
            _log.info("WebhookDeadLetterService activated with ActiveMQ connection to " + activeMQUrl);
        }
        catch (Exception e)
        {
            _log.error("Error initializing ActiveMQ connection: " + e.getMessage(), e);
            closeResources();
        }
    }


    @Deactivate
    protected void deactivate()
    {
        closeResources();
        _log.info("WebhookDeadLetterService deactivated");
    }


    private void closeResources()
    {
        try
        {
            if (producer != null)
            {
                producer.close();
                producer = null;
            }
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
            _log.error("Error closing ActiveMQ resources: " + e.getMessage(), e);
        }
    }


    @Override
    public void addToDeadLetterQueue(WebhookDeadLetterMessage message)
    {
        try
        {
            if (producer == null)
            {
                _log.error("ActiveMQ producer is not initialized");
                return;
            }
            JSONObject jsonMessage = JSONFactoryUtil.createJSONObject();
            jsonMessage.put("webhookConfigId", message.getWebhookConfigId());
            jsonMessage.put("url", message.getUrl());
            jsonMessage.put("method", message.getMethod());
            jsonMessage.put("body", message.getBody());
            jsonMessage.put("headers", JSONFactoryUtil.createJSONObject(message.getHeaders()));
            jsonMessage.put("responseCode", message.getResponseCode());
            jsonMessage.put("response", message.getResponse());
            jsonMessage.put("failureReason", message.getFailureReason());
            jsonMessage.put("lastAttemptTime", message.getLastAttemptTime().getTime());
            jsonMessage.put("retryCount", message.getRetryCount());
            TextMessage textMessage = session.createTextMessage(jsonMessage.toString());
            textMessage.setStringProperty("messageId", message.getWebhookConfigId() + "_" + System.currentTimeMillis());
            textMessage.setIntProperty("retryCount", message.getRetryCount());
            producer.send(textMessage);
            _log.info("Added message to ActiveMQ dead letter queue: " + message.getWebhookConfigId());
        }
        catch (Exception e)
        {
            _log.error("Error sending message to ActiveMQ: " + e.getMessage(), e);
            // Try to reconnect on failure
            closeResources();
            activate();
        }
    }


    @Override
    public List<WebhookDeadLetterMessage> getMessagesForRetry(int maxMessages)
    {
        // This method would be implemented if you need to retrieve messages from the
        // queue
        // For ActiveMQ, you would typically use a separate consumer/listener instead
        throw new UnsupportedOperationException("Retrieval from ActiveMQ queue should be handled by a separate consumer");
    }


    @Override
    public void removeFromDeadLetterQueue(long webhookConfigId, long messageId)
    {
        // Messages are automatically removed from ActiveMQ when consumed
        // No implementation needed
    }


    @Override
    public void updateRetryStatus(WebhookDeadLetterMessage message)
    {
        // For ActiveMQ, retry status would be handled by the consumer
        // No implementation needed
    }
}