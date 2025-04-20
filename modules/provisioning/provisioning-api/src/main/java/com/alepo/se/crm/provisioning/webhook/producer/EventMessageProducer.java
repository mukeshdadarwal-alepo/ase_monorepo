package com.alepo.se.crm.provisioning.webhook.producer;

import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.producer.model.EventMessage;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;


/**
 * Service for publishing event messages to ActiveMQ. This service handles the connection
 * and publishing logic for model events.
 *
 * @author AIGenerated
 */
@Component(immediate = true, property = {"messaging.event.queue=event_message_queue"}, service = EventMessageProducer.class)
public class EventMessageProducer
{

    private static final Log _log = LogFactoryUtil.getLog(EventMessageProducer.class);
    private ConnectionFactory connectionFactory;
    private Connection connection;
    private Session session;
    private MessageProducer producer;
    private Queue queue;


    @Activate
    @Modified
    protected void activate()
    {
        try
        {
            // Initialize ActiveMQ connection
            connectionFactory = new ActiveMQConnectionFactory(WebhookConstants.DEFAULT_BROKER_URL);
            connection = connectionFactory.createConnection();
            connection.start();
            // Create session, queue and producer
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            queue = session.createQueue(WebhookConstants.DEFAULT_QUEUE_NAME);
            producer = session.createProducer(queue);
            _log.info("EventMessageProducer initialized successfully");
        }
        catch (JMSException e)
        {
            _log.error("Failed to initialize EventMessageProducer: " + e.getMessage(), e);
        }
    }


    @Deactivate
    protected void deactivate()
    {
        try
        {
            if (producer != null)
            {
                producer.close();
            }
            if (session != null)
            {
                session.close();
            }
            if (connection != null)
            {
                connection.close();
            }
            _log.info("EventMessageProducer resources released");
        }
        catch (JMSException e)
        {
            _log.error("Error closing JMS resources: " + e.getMessage(), e);
        }
    }


    /**
     * Publishes an event message to the ActiveMQ topic.
     *
     * @param eventMessage The event message to publish
     * @return true if published successfully, false otherwise
     */
    public boolean publishMessage(EventMessage eventMessage)
    {
        try
        {
            if (producer == null || session == null)
            {
                _log.warn("Producer or session is null. Trying to reinitialize...");
                activate();
                if (producer == null || session == null)
                {
                    _log.error("Failed to reinitialize JMS resources");
                    return false;
                }
            }
            // Create and send text message with JSON content
            TextMessage message = session.createTextMessage(eventMessage.toString());
            message.setStringProperty("eventType", eventMessage.getEventType());
            message.setLongProperty("companyId", eventMessage.getCompanyId());
            message.setStringProperty("modelName", eventMessage.getModelName());
            producer.send(message);
            _log.debug("Published message: " + eventMessage.toString());
            return true;
        }
        catch (JMSException e)
        {
            _log.error("Failed to publish message: " + e.getMessage(), e);
            return false;
        }
    }
}