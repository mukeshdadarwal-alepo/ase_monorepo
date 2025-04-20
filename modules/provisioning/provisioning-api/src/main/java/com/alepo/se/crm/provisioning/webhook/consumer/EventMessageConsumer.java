package com.alepo.se.crm.provisioning.webhook.consumer;

import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.producer.model.EventMessage;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.MessageListener;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.ReferenceCardinality;
import org.osgi.service.component.annotations.ReferencePolicy;
import org.osgi.service.component.annotations.ReferencePolicyOption;


/**
 * Consumer for event messages from ActiveMQ. Listens for events and processes them using
 * the WebhookProcessor.
 *
 * @author AIGenerated
 */
@Component(immediate = true, property = {"service.ranking:Integer=0"}, service = EventMessageConsumer.class)
public class EventMessageConsumer implements MessageListener
{

    private static final Log _log = LogFactoryUtil.getLog(EventMessageConsumer.class);
    private ConnectionFactory connectionFactory;
    private Connection connection;
    private Session session;
    private MessageConsumer consumer;
    private Queue queue;
    @Reference
    private WebhookProcessor webhookProcessor;
    @Reference(
            service = SystemConfigurationsLocalService.class, cardinality = ReferenceCardinality.MANDATORY, policy = ReferencePolicy.STATIC,
            policyOption = ReferencePolicyOption.GREEDY, bind = "setSystemConfigurationsLocalService")
    private volatile SystemConfigurationsLocalService systemConfigurationsLocalService;


    protected void setSystemConfigurationsLocalService(SystemConfigurationsLocalService systemConfigurationsLocalService)
    {
        this.systemConfigurationsLocalService = systemConfigurationsLocalService;
        initializeJMSResources();
    }


    @Activate
    protected void activate()
    {
        if (systemConfigurationsLocalService != null)
        {
            initializeJMSResources();
        }
    }


    private void initializeJMSResources()
    {
        try
        {
            if (connection != null)
            {
                // Already initialized
                return;
            }
            Map<String, String> configuration = systemConfigurationsLocalService.getConfiguration("admin", "NotificationFW");
            String url = configuration.get("activemq.url");
            if (url == null || url.trim().isEmpty())
            {
                _log.error("ActiveMQ URL configuration is missing");
                return;
            }
            // Initialize ActiveMQ connection
            connectionFactory = new ActiveMQConnectionFactory(ActiveMQConnectionFactory.DEFAULT_USER, ActiveMQConnectionFactory.DEFAULT_PASSWORD,
                    url);
            connection = connectionFactory.createConnection();
            // Create session and queue
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            queue = session.createQueue(WebhookConstants.DEFAULT_QUEUE_NAME);
            // Create consumer
            consumer = session.createConsumer(queue);
            consumer.setMessageListener(this);
            // Start connection
            connection.start();
            _log.info("EventMessageConsumer initialized successfully");
        }
        catch (Exception e)
        {
            _log.error("Failed to initialize EventMessageConsumer: " + e.getMessage(), e);
            cleanup();
        }
    }


    private void cleanup()
    {
        try
        {
            if (consumer != null)
            {
                consumer.close();
                consumer = null;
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
        catch (JMSException e)
        {
            _log.error("Error cleaning up JMS resources: " + e.getMessage(), e);
        }
    }


    @Deactivate
    protected void deactivate()
    {
        cleanup();
        _log.info("EventMessageConsumer resources released");
    }


    @Override
    public void onMessage(Message message)
    {
        try
        {
            if (message instanceof TextMessage)
            {
                TextMessage textMessage = (TextMessage) message;
                String messageContent = textMessage.getText();
                _log.debug("Received message: " + messageContent);
                // Convert message content to EventMessage
                EventMessage eventMessage = parseEventMessage(messageContent);
                // Process event with webhook processor
                webhookProcessor.processEvent(eventMessage);
            }
            else
            {
                _log.warn("Received non-text message: " + message);
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing received message: " + e.getMessage(), e);
        }
    }


    /**
     * Parse a JSON string into an EventMessage object.
     *
     * @param messageContent The JSON string to parse
     * @return The parsed EventMessage
     * @throws JSONException If parsing fails
     */
    private EventMessage parseEventMessage(String messageContent) throws JSONException
    {
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject(messageContent);
        EventMessage eventMessage = new EventMessage();
        eventMessage.setEventType(jsonObject.getString("eventType"));
        eventMessage.setCompanyId(jsonObject.getLong("companyId"));
        eventMessage.setModelName(jsonObject.getString("modelName"));
        // Set event time
        long eventTimeMillis = jsonObject.getLong("eventTime");
        eventMessage.setEventTime(new Date(eventTimeMillis));
        // Parse model data
        JSONObject modelDataJson = jsonObject.getJSONObject("modelData");
        Map<String, Object> modelData = new HashMap<>();
        for (String key : modelDataJson.keySet())
        {
            modelData.put(key, modelDataJson.get(key));
        }
        eventMessage.setModelData(modelData);
        return eventMessage;
    }
}