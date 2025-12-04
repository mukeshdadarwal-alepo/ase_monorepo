// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: EventProducerImpl.java
package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.notification.exception.custom.NotificationServiceException;
import com.alepo.se.notification.messagebus.util.NotificationMDCHelper;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.intf.DBProcessor;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.alepo.se.utils.logger.PerformanceLogger;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.jms.Connection;
import javax.jms.Destination;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.ObjectMessage;
import javax.jms.Session;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.ActiveMQSession;
import org.apache.activemq.ScheduledMessage;


/**
 * Provides a concrete implementation of the EventProducerIntf. This final class is
 * responsible for the production and dispatch of events within the system. It ensures
 * that events are generated and handled according to the specified interfaces and logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class EventProducerImpl implements EventProducerIntf
{

    public static final boolean persistent = Boolean.parseBoolean(PropertiesUtil.getInstance().getString("activemq.durable"));
    public static final String subject = PropertiesUtil.getInstance().getString("activemq.queue.name");
    private Map<String, MessageProducer> producerMap;
    private Session session;
    Connection connection;
    private static volatile boolean isCleaning;
    private static volatile boolean isInitializing;
    /**
     * A mutex object used for synchronization purposes. This mutex is used to control
     * access to shared resources or operations to ensure thread safety.
     *
     * @AIGeneratedComment.
     */
    private static Object MUTEX = new Object();
    /**
     * A mutex object used for synchronization purposes. This particular mutex may be used
     * to control access to a second set of resources or operations to ensure thread
     * safety.
     *
     * @AIGeneratedComment.
     */
    private static Object MUTEX1 = new Object();
    private static String url = PropertiesUtil.getInstance().getString("activemq.url");
    private static final Log _log = LogFactoryUtil.getLog(EventProducerImpl.class);
    /**
     * The singleton instance of EventProducerImpl. This static member holds the single
     * instance of the EventProducerImpl that will be returned by getInstance().
     *
     * @AIGeneratedComment.
     */
    private static EventProducerIntf obj = new EventProducerImpl();


    /**
     * Constructs a new instance of EventProducerImpl. This constructor is private to
     * prevent direct instantiation and to enforce the singleton pattern.
     *
     * @AIGeneratedComment.
     */
    private EventProducerImpl()
    {
        // initializeProducer();
    }


    /**
     * Initializes the message producers for the event producer. This method sets up the
     * necessary message producers for each destination the event producer will use.
     *
     * @AIGeneratedComment.
     */
    private void initializeProducers()
    {
        if (!isInitializing)
        {
            synchronized (MUTEX1)
            {
                if (!isInitializing)
                {
                    doCleanup();
                    isInitializing = true;
                    producerMap = Collections.synchronizedMap(new HashMap<String, MessageProducer>());
                    try
                    {
                        createConnection();
                        createSession();
                        List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
                        for (EventType type : types)
                        {
                            createProducer(type.getTypename());
                            _log.debug("Producer Initialized successfully for " + type.getTypename());
                        }
                        isInitializing = false;
                    }
                    catch (Exception e)
                    {
                        doCleanup();
                        _log.error(e.getMessage(), e);
                    }
                    isInitializing = false;
                }
            }
        }
    }


    /**
     * Establishes a connection to the messaging service. This method is responsible for
     * initializing the connection required to send messages.
     *
     * @throws Exception if there is an error establishing the connection.
     *
     * @AIGeneratedComment.
     */
    private void createConnection() throws Exception
    {
        ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(ActiveMQConnectionFactory.DEFAULT_USER,
                ActiveMQConnectionFactory.DEFAULT_PASSWORD, url);
        _log.info(new StringBuilder().append("trying to connect with url === ").append(url).toString());
        connectionFactory.setUseDedicatedTaskRunner(false);
        connectionFactory.setAlwaysSyncSend(false);
        connectionFactory.setUseAsyncSend(true);
        connectionFactory.setProducerWindowSize(1024000);
        _log.debug("Initializing ActiveMQ Connection Factory");
        NotificationMain.getInstance().setExceptionListeners(connectionFactory);
        connection = connectionFactory.createConnection();
        connection.start();
    }


    /**
     * Creates a new session for sending messages. It establishes a session within the
     * context of the current connection, enabling message production.
     *
     * @throws Exception if there is an error creating the session.
     *
     * @AIGeneratedComment.
     */
    private void createSession() throws Exception
    {
        session = connection.createSession(false, ActiveMQSession.AUTO_ACKNOWLEDGE);
    }


    /**
     * Retrieves the singleton instance of the EventProducerIntf implementation. Ensures
     * that only one instance of the event producer is used throughout the application.
     *
     * @return The singleton instance of the EventProducerIntf.
     *
     * @AIGeneratedComment.
     */
    public static EventProducerIntf getInstance()
    {
        return obj;
    }


    /**
     * Publishes a notification based on the provided trigger notification request. It
     * processes the request and triggers the appropriate notification mechanism.
     *
     * @param request The trigger notification request containing the necessary
     *            information to publish the notification.
     * @return A response object that contains the result of the publish operation.
     * @throws NotificationServiceException if the publishing process encounters an error.
     *
     * @AIGeneratedComment.
     */
    public TriggerResponse publish(TriggerNotificationRequest request) throws NotificationServiceException
    {
        long startTimePublish = System.currentTimeMillis();
        checkAndInitializeProducers();
        try
        {
            TriggerResponse res = new TriggerResponse();
            TriggerRequest event = request.getRequest();
            DBProcessor db = ProcessorObjectFactory.getDBProcessor();
            Notification notification = db.getEvent(request);
            MessageProducer producer = getProducer(notification.getEventType().getTypename());
            if (producer == null)
            {
                throw new Exception("Could not get Producer for queuing message into ActiveMQ, sending failed....");
            }
            else
            {
                _log.info("Notification using queue " + notification.getEventType().getTypename() + " to publish message");
                // setTimeToLive(event.getTimeToLive(), producer);
                ObjectMessage message = createObjectMessage(request, event);
                NotificationMDCHelper.fromMDCContextToActiveMQObject(message);
                long startTimeSendMessage = System.currentTimeMillis();
                queueMessage(producer, message, event.getTimeToLive());
                message.acknowledge();
                _log.info(new StringBuilder().append("Request ").append(event.getEventName()).append(" queued successfully.").toString());
                res.setNotificationId(request.getNotificationId());
                res.setStatusCode(102);
                res.setStatusMessage("Request queued successfully.");
                long totalTimeSend = System.currentTimeMillis() - startTimeSendMessage;
                long totalTimeinPublish = System.currentTimeMillis() - startTimePublish;
                _log.info("Queued Message :: " + request);
                PerformanceLogger.logPerformance(EventProducerImpl.class,
                        "QueueMessage - " + notification.getEventType().getTypename() + " -" + event.getEventName(), totalTimeSend);
                PerformanceLogger.logPerformance(EventProducerImpl.class,
                        "PublishMessage - " + notification.getEventType().getTypename() + " - " + event.getEventName(), totalTimeinPublish);
                return res;
            }
        }
        catch (Exception e)
        {
            doCleanup();
            throw new NotificationServiceException(e.getMessage(), e);
        }
    }


    /**
     * Queues a message for delivery using the specified message producer with a defined
     * time to live. The message will be sent to the destination associated with the
     * producer and will be available for the specified duration before it expires.
     *
     * @param producer The message producer used to send the message.
     * @param message The object message to be sent.
     * @param timeToLive The duration in milliseconds that the message should be available
     *            for consumption.
     * @throws JMSException if there is an issue with JMS operations.
     * @throws NotificationServiceException if there is an issue specific to the
     *             notification service.
     *
     * @AIGeneratedComment.
     */
    private void queueMessage(MessageProducer producer, ObjectMessage message, long timeToLive) throws JMSException, NotificationServiceException
    {
        if (timeToLive != 0L)
        {
            producer.send(message, message.getJMSDeliveryMode(), message.getJMSPriority(), timeToLive);
        }
        else
        {
            producer.send(message);
        }
    }


    /**
     * Creates an ObjectMessage from the given TriggerNotificationRequest and
     * TriggerRequest. This method packages the provided request and event into a JMS
     * ObjectMessage for sending.
     *
     * @param request The TriggerNotificationRequest to be included in the message.
     * @param event The TriggerRequest to be included in the message.
     * @return The newly created ObjectMessage containing the request and event.
     * @throws JMSException if there is an error during message creation.
     *
     * @AIGeneratedComment.
     */
    private ObjectMessage createObjectMessage(TriggerNotificationRequest request, TriggerRequest event) throws JMSException
    {
        try
        {
            ObjectMessage message = session.createObjectMessage(request);
            // advance activemq options
            DataItem item = event.containsItem("AMQ_SCHEDULED_DELAY");
            if (item != null)
            {
                long time = GetterUtil.getLong(item.getValue()) * 1000;
                _log.info("Setting AMQ_SCHEDULED_DELAY for message deliver to " + item.getValue() + " Seconds");
                message.setLongProperty(ScheduledMessage.AMQ_SCHEDULED_DELAY, time);
            }
            message.setJMSPriority(event.getPriority());
            _log.info("Object Message created ::" + message);
            return message;
        }
        catch (JMSException ex)
        {
            _log.debug("Failed to create object message ::" + ex);
            _log.trace(ex);
            throw ex;
        }
    }


    /**
     * Sets the time-to-live for messages sent by the specified producer. This method
     * configures how long messages should be considered valid before expiring.
     *
     * @param timeToLive The duration in milliseconds that messages should remain valid.
     * @param producer The MessageProducer whose message time-to-live is to be set.
     *
     * @AIGeneratedComment.
     */
    private void setTimeToLive(long timeToLive, MessageProducer producer)
    {
        try
        {
            if (timeToLive != 0L)
            {
                producer.setTimeToLive(timeToLive);
            }
        }
        catch (Exception ex)
        {
            _log.error("Error in setting time to live ::" + ex.getMessage());
            _log.trace(ex);
        }
    }


    /**
     * Checks the current state of producers and initializes them if necessary. This
     * method ensures that all required producers are ready for sending messages.
     *
     * @AIGeneratedComment.
     */
    private void checkAndInitializeProducers()
    {
        String configurationURL = GetterUtil.getString(ConfUtil.getInstance().getKeyValue("NotificationFW", "activemq.url", ""));
        if (configurationURL.equalsIgnoreCase(url))
        {
            if (producerMap == null || producerMap.isEmpty())
            {
                initializeProducers();
            }
        }
        else
        {
            url = configurationURL;
            initializeProducers();
        }
    }


    /**
     * Retrieves the MessageProducer for the specified type. This method fetches an
     * existing producer or creates a new one if it does not exist for the given type
     * name.
     *
     * @param typename The type name for which the producer is to be retrieved.
     * @return The MessageProducer associated with the given type name.
     * @throws Exception if there is an error retrieving or creating the producer.
     *
     * @AIGeneratedComment.
     */
    private MessageProducer getProducer(String typename) throws Exception
    {
        if (!producerMap.containsKey(typename))
        {
            try
            {
                createProducer(typename);
            }
            catch (javax.jms.IllegalStateException e)
            {
                closeProducer(typename);
                closeSession();
                createSession();
                createProducer(typename);
            }
        }
        return producerMap.get(typename);
    }


    /**
     * Closes the MessageProducer associated with the given type name. This method is
     * responsible for ensuring that the producer for the specified type is properly
     * closed.
     *
     * @param typename The type name whose producer should be closed.
     *
     * @AIGeneratedComment.
     */
    private void closeProducer(String typename)
    {
        if (!producerMap.containsKey(typename))
        {
            closeProducer(producerMap.get(typename));
            producerMap.remove(typename);
        }
    }


    /**
     * Creates a MessageProducer for the specified type. This method initializes a
     * producer for sending messages to a destination defined by 'typename'.
     *
     * @param typename The type name that identifies the destination for the producer.
     * @throws Exception if there is an error creating the producer.
     *
     * @AIGeneratedComment.
     */
    private void createProducer(String typename) throws Exception
    {
        MessageProducer producer = null;
        if (session != null)
        {
            Destination destination = session.createQueue(subject + "." + typename);
            producer = session.createProducer(destination);
            if (persistent)
            {
                producer.setDeliveryMode(2);
            }
            else
            {
                producer.setDeliveryMode(1);
            }
            producerMap.put(typename, producer);
        }
    }


    /**
     * Performs a comprehensive cleanup of resources such as connections, sessions, and
     * producers. This method is typically called to release resources when they are no
     * longer needed.
     *
     * @AIGeneratedComment.
     */
    private void doCleanup()
    {
        if (!isCleaning && !isInitializing)
        {
            synchronized (MUTEX)
            {
                if (!isCleaning && !isInitializing)
                {
                    isCleaning = true;
                    _log.info("Cleanup on producers invoked");
                    if (producerMap != null)
                    {
                        for (Iterator<String> iterator = producerMap.keySet().iterator(); iterator.hasNext();)
                        {
                            String eventType = (String) iterator.next();
                            closeProducer(producerMap.get(eventType));
                        }
                        producerMap.clear();
                    }
                    producerMap = null;
                    closeSession();
                    closeConnection();
                    NotificationMain.getInstance().reinitializeAllConsumers();
                    _log.info("Cleanup done ...");
                    isCleaning = false;
                }
            }
        }
    }


    /**
     * Closes the JMS connection used by this instance. This method ensures proper cleanup
     * of connection resources to prevent resource leaks.
     *
     * @AIGeneratedComment.
     */
    private void closeConnection()
    {
        try
        {
            if (connection != null)
            {
                connection.close();
            }
        }
        catch (Exception ex)
        {
            _log.error("unable to close connection " + ex);
        }
    }


    /**
     * Closes the JMS session held by this instance. This method is responsible for
     * ensuring that the session resources are released.
     *
     * @AIGeneratedComment.
     */
    private void closeSession()
    {
        try
        {
            if (session != null)
            {
                session.close();
            }
        }
        catch (Exception ex)
        {
            _log.error("unable to close connection " + ex);
        }
    }


    /**
     * Closes the provided MessageProducer resource if it is not null. This method ensures
     * that the MessageProducer's resources are cleanly released.
     *
     * @param messageProducer The MessageProducer to close.
     *
     * @AIGeneratedComment.
     */
    private void closeProducer(MessageProducer messageProducer)
    {
        try
        {
            _log.info("Closing producer " + messageProducer);
            messageProducer.close();
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage());
            _log.trace(ex);
        }
    }
}