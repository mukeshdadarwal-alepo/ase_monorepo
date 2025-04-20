package com.alepo.se.crm.provisioning.webhook.consumer;

import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.producer.model.EventMessage;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * Consumer for event messages from ActiveMQ. Listens for events and processes them using
 * the WebhookProcessor.
 *
 * @author AIGenerated
 */
@Component(immediate = true, service = EventMessageConsumer.class)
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


    @Activate
    protected void activate()
    {
        try
        {
            // Initialize ActiveMQ connection
            connectionFactory = new ActiveMQConnectionFactory(WebhookConstants.DEFAULT_BROKER_URL);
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
        catch (JMSException e)
        {
            _log.error("Failed to initialize EventMessageConsumer: " + e.getMessage(), e);
        }
    }


    @Deactivate
    protected void deactivate()
    {
        try
        {
            if (consumer != null)
            {
                consumer.close();
            }
            if (session != null)
            {
                session.close();
            }
            if (connection != null)
            {
                connection.close();
            }
            _log.info("EventMessageConsumer resources released");
        }
        catch (JMSException e)
        {
            _log.error("Error closing JMS resources: " + e.getMessage(), e);
        }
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