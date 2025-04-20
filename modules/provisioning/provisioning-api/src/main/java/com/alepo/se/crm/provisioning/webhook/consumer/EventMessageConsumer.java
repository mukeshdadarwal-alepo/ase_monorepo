package com.alepo.se.crm.provisioning.webhook.consumer;

import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.WebhookUtil;
import com.alepo.se.crm.provisioning.webhook.producer.model.EventMessage;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.ExceptionListener;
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
public class EventMessageConsumer implements MessageListener, ExceptionListener
{

    private static final Log _log = LogFactoryUtil.getLog(EventMessageConsumer.class);
    private ConnectionFactory connectionFactory;
    private Connection connection;
    private Map<String, List<Session>> sessionsMap;
    private Map<String, List<MessageConsumer>> consumersMap;
    private static volatile boolean isCleaning;
    private static volatile boolean isInitializing;
    private static final Object MUTEX = new Object();
    private static final Object MUTEX_INIT = new Object();
    private String activeMQUrl;
    private static final int DEFAULT_CONSUMERS_PER_QUEUE = 1;
    @Reference
    private WebhookProcessor webhookProcessor;
    @Reference(
            service = SystemConfigurationsLocalService.class, cardinality = ReferenceCardinality.MANDATORY, policy = ReferencePolicy.STATIC,
            policyOption = ReferencePolicyOption.GREEDY, bind = "setSystemConfigurationsLocalService")
    private volatile SystemConfigurationsLocalService systemConfigurationsLocalService;


    protected void setSystemConfigurationsLocalService(SystemConfigurationsLocalService systemConfigurationsLocalService)
    {
        this.systemConfigurationsLocalService = systemConfigurationsLocalService;
        checkAndInitializeConsumers();
    }


    @Activate
    protected void activate()
    {
        if (systemConfigurationsLocalService != null)
        {
            checkAndInitializeConsumers();
        }
    }


    /**
     * Checks the current state of consumers and initializes them if necessary. This
     * method ensures that all required consumers are ready for consuming messages.
     */
    private void checkAndInitializeConsumers()
    {
        Map<String, String> configuration = systemConfigurationsLocalService.getConfiguration("admin", "NotificationFW");
        String configUrl = configuration.get("activemq.url");
        if (configUrl == null || configUrl.trim().isEmpty())
        {
            _log.error("ActiveMQ URL configuration is missing");
            return;
        }
        if (activeMQUrl != null && configUrl.equalsIgnoreCase(activeMQUrl))
        {
            if (consumersMap == null || consumersMap.isEmpty())
            {
                initializeJMSResources();
            }
        }
        else
        {
            activeMQUrl = configUrl;
            initializeJMSResources();
        }
    }


    private void initializeJMSResources()
    {
        if (!isInitializing)
        {
            synchronized (MUTEX_INIT)
            {
                if (!isInitializing)
                {
                    doCleanup();
                    isInitializing = true;
                    sessionsMap = Collections.synchronizedMap(new HashMap<String, List<Session>>());
                    consumersMap = Collections.synchronizedMap(new HashMap<String, List<MessageConsumer>>());
                    try
                    {
                        // Initialize ActiveMQ connection
                        connectionFactory = new ActiveMQConnectionFactory(ActiveMQConnectionFactory.DEFAULT_USER,
                                ActiveMQConnectionFactory.DEFAULT_PASSWORD, activeMQUrl);
                        _log.info("Connecting to ActiveMQ URL: " + activeMQUrl);
                        connection = connectionFactory.createConnection();
                        connection.setExceptionListener(this);
                        connection.start();
                        // Create consumer for default queue
                        createConsumer(WebhookConstants.DEFAULT_QUEUE_NAME);
                        _log.info("EventMessageConsumer initialized successfully");
                        isInitializing = false;
                    }
                    catch (Exception e)
                    {
                        _log.error("Failed to initialize EventMessageConsumer: " + e.getMessage(), e);
                        doCleanup();
                    }
                    isInitializing = false;
                }
            }
        }
    }


    /**
     * Creates a consumer for the specified queue name with multiple consumer instances
     * for concurrent processing.
     *
     * @param queueName The name of the queue for which to create consumers
     * @throws Exception if there is an error creating the consumers
     */
    private void createConsumer(String queueName) throws Exception
    {
        List<Session> sessions = new ArrayList<Session>();
        List<MessageConsumer> consumers = new ArrayList<MessageConsumer>();
        int numberOfConsumers = DEFAULT_CONSUMERS_PER_QUEUE;
        Map<String, String> configuration = systemConfigurationsLocalService.getConfiguration("admin", "NotificationFW");
        String configConsumers = configuration.get("activemq.consumers");
        if (configConsumers != null && !configConsumers.isEmpty())
        {
            try
            {
                numberOfConsumers = Integer.parseInt(configConsumers);
            }
            catch (NumberFormatException e)
            {
                _log.warn("Invalid activemq.consumers value: " + configConsumers + ", using default: " + DEFAULT_CONSUMERS_PER_QUEUE);
            }
        }
        for (int i = 0; i < numberOfConsumers; i++)
        {
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination destination = session.createQueue(queueName);
            MessageConsumer consumer = session.createConsumer(destination);
            consumer.setMessageListener(this);
            sessions.add(session);
            consumers.add(consumer);
            _log.debug("Created consumer " + (i + 1) + " for queue: " + queueName);
        }
        sessionsMap.put(queueName, sessions);
        consumersMap.put(queueName, consumers);
        _log.info("Created " + consumers.size() + " consumers for queue: " + queueName);
    }


    private void doCleanup()
    {
        if (!isCleaning && !isInitializing)
        {
            synchronized (MUTEX)
            {
                if (!isCleaning && !isInitializing)
                {
                    isCleaning = true;
                    _log.info("Cleanup on consumers invoked");
                    closeConsumers();
                    closeSessions();
                    closeConnection();
                    _log.info("Cleanup done...");
                    isCleaning = false;
                }
            }
        }
    }


    /**
     * Closes all active consumers.
     */
    private void closeConsumers()
    {
        if (consumersMap != null)
        {
            for (Iterator<String> iterator = consumersMap.keySet().iterator(); iterator.hasNext();)
            {
                String queueName = iterator.next();
                closeConsumer(consumersMap.get(queueName));
            }
            consumersMap.clear();
        }
    }


    /**
     * Closes all consumers in the provided list.
     *
     * @param consumers The list of consumers to be closed
     */
    private void closeConsumer(List<MessageConsumer> consumers)
    {
        if (consumers != null)
        {
            for (MessageConsumer consumer : consumers)
            {
                try
                {
                    _log.info("Closing consumer " + consumer);
                    consumer.close();
                }
                catch (Exception e)
                {
                    _log.error("Error closing consumer: " + e.getMessage(), e);
                }
            }
        }
    }


    /**
     * Closes all active sessions.
     */
    private void closeSessions()
    {
        if (sessionsMap != null)
        {
            for (Iterator<String> iterator = sessionsMap.keySet().iterator(); iterator.hasNext();)
            {
                String queueName = iterator.next();
                closeSession(sessionsMap.get(queueName));
            }
            sessionsMap.clear();
        }
    }


    /**
     * Closes all sessions in the provided list.
     *
     * @param sessions The list of sessions to be closed
     */
    private void closeSession(List<Session> sessions)
    {
        if (sessions != null)
        {
            for (Session session : sessions)
            {
                try
                {
                    _log.info("Closing session " + session);
                    session.close();
                }
                catch (Exception e)
                {
                    _log.error("Error closing session: " + e.getMessage(), e);
                }
            }
        }
    }


    /**
     * Closes the JMS connection.
     */
    private void closeConnection()
    {
        try
        {
            if (connection != null)
            {
                connection.close();
                connection = null;
            }
        }
        catch (Exception e)
        {
            _log.error("Error closing connection: " + e.getMessage(), e);
        }
    }


    @Deactivate
    protected void deactivate()
    {
        doCleanup();
        _log.info("EventMessageConsumer resources released");
    }


    /**
     * Exception listener implementation that handles JMS exceptions by reinitializing
     * resources.
     */
    @Override
    public void onException(JMSException exception)
    {
        _log.error("JMS Exception occurred. Reinitializing consumers.", exception);
        // Reinitialize in a separate thread to avoid blocking the JMS provider's thread
        new Thread(() -> {
            doCleanup();
            checkAndInitializeConsumers();
        }, "ConsumerReinitializer").start();
    }


    /**
     * Checks if the consumer is properly initialized and attempts to reinitialize if
     * needed.
     * 
     * @return true if consumer is initialized or reinitialization was successful, false
     *         otherwise
     */
    private boolean ensureConsumerInitialized()
    {
        if (connection != null && !consumersMap.isEmpty() && !sessionsMap.isEmpty())
        {
            try
            {
                // Test connection by getting metadata
                connection.getMetaData();
                return true;
            }
            catch (JMSException e)
            {
                _log.warn("Connection test failed, attempting reinitialization", e);
            }
        }
        // Reinitialize resources
        checkAndInitializeConsumers();
        return connection != null && !consumersMap.isEmpty() && !sessionsMap.isEmpty();
    }


    @Override
    public void onMessage(Message message)
    {
        try
        {
            // Ensure consumer is initialized before processing message
            if (!ensureConsumerInitialized())
            {
                _log.error("Failed to initialize consumer. Message processing skipped.");
                return;
            }
            if (message instanceof TextMessage)
            {
                TextMessage textMessage = (TextMessage) message;
                String messageContent = textMessage.getText();
                _log.debug("Received message: " + messageContent);
                // Convert message content to EventMessage
                EventMessage eventMessage = WebhookUtil.parseEventMessage(messageContent);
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
     * Reinitializes a specific consumer by queue name.
     *
     * @param queueName The name of the queue whose consumer should be reinitialized
     * @return true if successful, false otherwise
     */
    public boolean reinitializeConsumer(String queueName)
    {
        try
        {
            if (consumersMap != null && consumersMap.containsKey(queueName))
            {
                closeConsumer(consumersMap.get(queueName));
                consumersMap.remove(queueName);
            }
            if (sessionsMap != null && sessionsMap.containsKey(queueName))
            {
                closeSession(sessionsMap.get(queueName));
                sessionsMap.remove(queueName);
            }
            createConsumer(queueName);
            return true;
        }
        catch (Exception e)
        {
            _log.error("Failed to reinitialize consumer for queue: " + queueName, e);
            return false;
        }
    }
}