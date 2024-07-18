// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: NotificationMain.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.notification.hooks.startup.NotificationStartupHelper;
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


/**
 * The NotificationMain class is responsible for managing the lifecycle of message
 * consumers. As a final class, it cannot be subclassed. It follows the Singleton design
 * pattern to ensure that only one instance manages consumer threads throughout the
 * application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class NotificationMain
{

    private static Log _log = LogFactoryUtil.getLog(NotificationMain.class);
    /**
     * The single instance of NotificationMain as part of the Singleton pattern. This
     * static instance is initialized on class loading and ensures that only one instance
     * of NotificationMain is ever created.
     *
     * @AIGeneratedComment.
     */
    private static NotificationMain instance = new NotificationMain();
    private EventConsumer eventConsumer;
    /**
     * An AtomicInteger that keeps track of the initialization state of the consumers. The
     * volatile keyword ensures that the variable is read from main memory, ensuring
     * visibility of changes across threads.
     *
     * @AIGeneratedComment.
     */
    private volatile AtomicInteger initializing = new AtomicInteger(0);
    /**
     * The MUTEX object is used for synchronization purposes to control access to shared
     * resources within the class.
     *
     * @AIGeneratedComment.
     */
    private final Object MUTEX = new Object();


    /**
     * Private constructor for NotificationMain to prevent direct instantiation. This
     * constructor is part of the Singleton pattern implementation to ensure only one
     * instance of NotificationMain exists.
     *
     * @AIGeneratedComment.
     */
    private NotificationMain()
    {
    }


    /**
     * Initializes the consumers for ActiveMQ message queues. This method sets up the
     * necessary infrastructure for message consumption from ActiveMQ queues.
     *
     * @AIGeneratedComment.
     */
    public void initializeActiveMQConsumers()
    {
        initializing.getAndIncrement();
        synchronized (MUTEX)
        {
            if (initializing.get() == 1)
            {
                reinitializeAllConsumers();
                FailedEventProcessor.startProcessing();
                NotificationStartupHelper.setInitialized(true);
            }
        }
        initializing.getAndDecrement();
    }


    /**
     * Attempts to reinitialize all consumers by shutting them down and restarting them.
     * This may be used in case of a critical failure or when a refresh of consumer
     * instances is needed.
     *
     * @return The number of consumers that were successfully reinitialized.
     *
     * @AIGeneratedComment.
     */
    public int reinitializeAllConsumers()
    {
        try
        {
            if (eventConsumer != null)
            {
                eventConsumer.doCleanup();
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
     * Initiates the consumer factory which is responsible for creating and managing
     * consumer threads. This method is intended to be invoked internally to start the
     * process of message consumption.
     *
     * @AIGeneratedComment.
     */
    private void startConsumerFactory()
    {
        eventConsumer = new EventConsumer();
        eventConsumer.start();
    }


    /**
     * Retrieves a map containing the count of active consumers for each topic.
     *
     * @return A Map where each key is a topic name and the corresponding value is the
     *         number of active consumers.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Integer> getConsumersCount()
    {
        /**
         * Maintains a map of consumers with case-insensitive ordering of keys. This map
         * stores the consumer identifiers and their respective status codes.
         *
         * @AIGeneratedComment.
         */
        Map<String, Integer> consumersMap = new TreeMap<String, Integer>(String.CASE_INSENSITIVE_ORDER);
        try
        {
            List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
            for (EventType type : types)
            {
                consumersMap.put(type.getTypename(), eventConsumer.getConsumerCount(type.getTypename()));
            }
        }
        catch (Exception ex)
        {
            _log.error("Error in cunsumnser count " + ex);
        }
        return consumersMap;
    }


    /**
     * Attempts to reinitialize a consumer with the given consumerId. This may involve
     * re-establishing connections or resetting session states.
     *
     * @param consumerId The identifier of the consumer to reinitialize.
     * @return The status code representing the outcome of the reinitialization process.
     *
     * @AIGeneratedComment.
     */
    public int reinitializeConsumer(String consumerId)
    {
        try
        {
            return eventConsumer.reInitializeConsumer(consumerId);
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage());
            _log.trace(ex);
            return 2;
        }
    }


    /**
     * Retrieves the singleton instance of NotificationMain.
     *
     * @return The singleton instance of NotificationMain.
     *
     * @AIGeneratedComment.
     */
    public static NotificationMain getInstance()
    {
        return instance;
    }


    /**
     * Configures the connection factory with exception listeners for error handling.
     *
     * @param connectionFactory The ActiveMQConnectionFactory to configure.
     *
     * @AIGeneratedComment.
     */
    public void setExceptionListeners(ActiveMQConnectionFactory connectionFactory)
    {
        try
        {
            _log.info("adding exception listeners to connection factory");
            connectionFactory.setTransportListener(new TransportListener()
            {

                /**
                 * Invoked when the transport layer resumes after an interruption. This
                 * method should contain logic to handle the resumption of normal
                 * operations.
                 *
                 * @AIGeneratedComment.
                 */
                @Override
                public void transportResumed()
                {
                    _log.info("ActiveMQ Connection Transport Resumed");
                }


                /**
                 * Invoked when the transport layer experiences an interruption. This
                 * method should contain logic to handle reconnection or alerting
                 * mechanisms.
                 *
                 * @AIGeneratedComment.
                 */
                @Override
                public void transportInterupted()
                {
                    _log.error("ActiveMQ Connection Transport Interrupted");
                }


                /**
                 * Handles IOExceptions that may occur during input/output operations with
                 * the JMS provider.
                 *
                 * @param error The IOException that occurred.
                 *
                 * @AIGeneratedComment.
                 */
                @Override
                public void onException(IOException error)
                {
                    _log.error("ActiveMQ Connection Transport Error");
                    _log.error(error);
                }


                /**
                 * Processes the command object received from the JMS provider.
                 *
                 * @param command The command object to be processed.
                 *
                 * @AIGeneratedComment.
                 */
                @Override
                public void onCommand(Object command)
                {
                    _log.info("ActiveMQ Connection Transport Command Invoked ::" + command);
                }
            });
            connectionFactory.setExceptionListener(new ExceptionListener()
            {

                /**
                 * Specifically handles JMSException that may occur during JMS operations.
                 *
                 * @param error The JMSException that occurred.
                 *
                 * @AIGeneratedComment.
                 */
                @Override
                public void onException(JMSException error)
                {
                    _log.error("ActiveMQ Connection JMX Exception Occurred");
                    _log.error(error);
                }
            });
            connectionFactory.setClientInternalExceptionListener(new ClientInternalExceptionListener()
            {

                /**
                 * Handles the generic exception that may occur during message processing.
                 *
                 * @param exception The exception that occurred.
                 *
                 * @AIGeneratedComment.
                 */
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