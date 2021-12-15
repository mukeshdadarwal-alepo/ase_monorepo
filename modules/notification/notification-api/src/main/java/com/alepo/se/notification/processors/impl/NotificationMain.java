/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: NotificationMain.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

import javax.jms.ExceptionListener;
import javax.jms.JMSException;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.ClientInternalExceptionListener;
import org.apache.activemq.transport.TransportListener;


// TODO: Auto-generated Javadoc
/**
 * The class NotificationMain initializes the consumer, communicates with active mq and
 * then send notification messages to the subscriber.
 */
public final class NotificationMain
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(NotificationMain.class);
    /** The instance. */
    private static NotificationMain instance = new NotificationMain();
    /** The event consumer. */
    private EventConsumer eventConsumer;
    /** The initializing. */
    private volatile AtomicInteger initializing = new AtomicInteger(0);
    /** The mutex. */
    private final Object MUTEX = new Object();


    /**
     * Instantiates a new notification main.
     */
    private NotificationMain()
    {
    }


    /**
     * Initializes the consumers.
     */
    public void initializeConsumers()
    {
        initializing.getAndIncrement();
        synchronized (MUTEX)
        {
            if (initializing.get() == 1)
            {
                reinitializeAllConsumers();
                FailedEventProcessor.startProcessing();
                // NotificationDelayLoader.setNotinitialized(false);
            }
        }
        initializing.getAndDecrement();
    }


    /**
     * Reinitializes all the consumers.
     * 
     * @return the int
     */
    public int reinitializeAllConsumers()
    {
        try
        {
            if (eventConsumer != null)
            {
                // TODO:
                // eventConsumer.doCleanup();
            }
            startConsumerFactory();
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage());
            _log.trace(ex);
            return 2;
        }
        return 0;
    }


    /**
     * Starts the consumer factory.
     */
    private void startConsumerFactory()
    {
        eventConsumer = new EventConsumer();
        eventConsumer.start();
    }


    /**
     * Returns the consumer count.
     * 
     * @return the consumers count
     */
    public Map<String, Integer> getConsumersCount()
    {
        Map<String, Integer> consumersMap = new TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER);
        try
        {
            List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
            for (EventType type : types)
            {
                // TODO:
                // consumersMap.put(type.getTypename(),
                // eventConsumer.getConsumerCount(type.getTypename()));
            }
        }
        catch (Exception ex)
        {
            _log.error("Error in cunsumnser count " + ex);
        }
        return consumersMap;
    }


    /**
     * Reinitializes the consumer.
     * 
     * @param consumerId the consumer id
     * @return the int
     */
    public int reinitializeConsumer(String consumerId)
    {
        try
        {
            // TODO:
            return 1; // eventConsumer.reInitializeConsumer(consumerId);
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage());
            _log.trace(ex);
            return 2;
        }
    }


    /**
     * Returns the single instance of notification main.
     * 
     * @return single instance of NotificationMain
     */
    public static NotificationMain getInstance()
    {
        return instance;
    }


    /**
     * Sets the exception listeners.
     * 
     * @param connectionFactory the new exception listeners
     */
    public void setExceptionListeners(ActiveMQConnectionFactory connectionFactory)
    {
        try
        {
            _log.info("adding exception listeners to connection factory");
            connectionFactory.setTransportListener(new TransportListener()
            {

                @Override
                public void transportResumed()
                {
                    _log.info("ActiveMQ Connection Transport Resumed");
                }


                @Override
                public void transportInterupted()
                {
                    _log.error("ActiveMQ Connection Transport Interrupted");
                }


                @Override
                public void onException(IOException error)
                {
                    _log.error("ActiveMQ Connection Transport Error");
                    _log.error(error);
                }


                @Override
                public void onCommand(Object command)
                {
                    _log.info("ActiveMQ Connection Transport Command Invoked ::" + command);
                }
            });
            connectionFactory.setExceptionListener(new ExceptionListener()
            {

                @Override
                public void onException(JMSException error)
                {
                    _log.error("ActiveMQ Connection JMX Exception Occurred");
                    _log.error(error);
                }
            });
            connectionFactory.setClientInternalExceptionListener(new ClientInternalExceptionListener()
            {

                @Override
                public void onException(Throwable exception)
                {
                    _log.error("ActiveMQ Connection Client Exception");
                    _log.error(exception);
                }
            });
        }
        catch (Exception ex)
        {
            _log.error("Failed to attached exception listeners", ex);
        }
    }
}