/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: EventProducerImpl.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.notification.exception.custom.NotificationServiceException;
import com.alepo.se.notification.messagebus.util.NotificationMDCHelper;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.intf.DBProcessor;
import com.alepo.se.notification.processors.intf.EventProducerIntf;
import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.processors.pojo.TriggerRequest;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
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


// TODO: Auto-generated Javadoc
/**
 * The class EventProducerImpl contains the utility methods to manage and send the
 * notifications to the subscriber.
 */
public final class EventProducerImpl implements EventProducerIntf
{

    /** The persistent. */
    public static final boolean persistent = Boolean.parseBoolean(PropertiesUtil.getInstance().getString("activemq.durable"));
    /** The subject. */
    public static final String subject = PropertiesUtil.getInstance().getString("activemq.queue.name");
    /** The producer map. */
    private Map<String, MessageProducer> producerMap;
    /** The session. */
    private Session session;
    /** The connection. */
    Connection connection;
    /** The is cleaning. */
    private static volatile boolean isCleaning;
    /** The is initializing. */
    private static volatile boolean isInitializing;
    /** The mutex. */
    private static Object MUTEX = new Object();
    /** The MUTE x1. */
    private static Object MUTEX1 = new Object();
    /** The url. */
    private static String url = PropertiesUtil.getInstance().getString("activemq.url");
    /** The _log. */
    private static final Log _log = LogFactoryUtil.getLog(EventProducerImpl.class);
    /** The obj. */
    private static EventProducerIntf obj = new EventProducerImpl();


    /**
     * Instantiates a new event producer impl.
     */
    private EventProducerImpl()
    {
        // initializeProducer();
    }


    /**
     * Initializes the producers.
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
     * Creates the connection.
     * 
     * @throws Exception the exception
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
     * Creates the session.
     * 
     * @throws Exception the exception
     */
    private void createSession() throws Exception
    {
        session = connection.createSession(false, ActiveMQSession.AUTO_ACKNOWLEDGE);
    }


    /**
     * Returns the single instance of event producer impl.
     * 
     * @return single instance of EventProducerImpl
     */
    public static EventProducerIntf getInstance()
    {
        return obj;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.notification.processors.intf.EventProducerIntf#publish(
     * TriggerNotificationRequest)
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
     * Queues the message.
     * 
     * @param producer the producer
     * @param message the message
     * @param timeToLive
     * @throws JMSException the JMS exception
     * @throws NotificationServiceException the notification service exception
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
     * Creates the object message.
     * 
     * @param request the request
     * @param event the event
     * @return the object message
     * @throws JMSException the JMS exception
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
     * Sets the time to live.
     * 
     * @param timeToLive the time to live
     * @param producer the producer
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
     * Checks and initializes the producers.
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
     * Returns the producer.
     * 
     * @param typename the typename
     * @return the producer
     * @throws Exception the exception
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
     * Closes the producer.
     * 
     * @param typename the typename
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
     * Creates the producer.
     * 
     * @param typename the typename
     * @throws Exception the exception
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
     * Does the clean up.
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
     * Closes the connection.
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
     * Closes the session.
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
     * Closes the producer.
     * 
     * @param messageProducer the message producer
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