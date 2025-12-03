package com.alepo.se.notification.hooks.startup;

import com.alepo.se.notification.processors.factory.NotificationMessageListener;
import com.alepo.se.notification.processors.impl.NotificationMain;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Destination;
import com.liferay.portal.kernel.messaging.DestinationConfiguration;
import com.liferay.portal.kernel.messaging.DestinationFactoryUtil;
import com.liferay.portal.kernel.messaging.MessageBusUtil;
import com.liferay.portal.kernel.messaging.MessageListener;


/**
 * The NotificationStartupHelper class extends the Thread class to perform startup
 * operations for the notification system in a separate execution thread.
 *
 * This class is responsible for the initialization and setup of notification-related
 * components and ensures that the notification system is ready to process and deliver
 * notifications as soon as the application is started.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class NotificationStartupHelper extends Thread
{

    private volatile static boolean initialized = false;
    protected static final Log _log = LogFactoryUtil.getLog(NotificationStartupHelper.class);


    /**
     * The entry point for the thread when it is started. This method contains the logic
     * that is executed when the thread is run. It is responsible for orchestrating the
     * startup sequence of the notification system, including initialization and script
     * importation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        this.initializeNotificationEngine();
    }


    /**
     * Initializes the notification engine of the application. This method is responsible
     * for setting up the necessary components to enable notification delivery, such as
     * configuring message templates, establishing connections to notification services,
     * or preparing the environment for notification dispatch.
     *
     * @AIGeneratedComment.
     */
    private void initializeNotificationEngine()
    {
        if (!isInitialized())
        {
            initializeConsumers();
        }
        registerListener();
    }


    /**
     * Initializes the consumers for processing messages.
     *
     * This method sets up the necessary infrastructure for message consumption such as
     * creating consumer threads or setting up connections to message queues.
     *
     * @AIGeneratedComment.
     */
    private void initializeConsumers()
    {
        NotificationMain.getInstance().initializeActiveMQConsumers();
    }


    /**
     * Registers a listener for system events.
     *
     * This method is typically used to initialize event handling and should be called
     * during system startup or when adding new listeners.
     *
     * @AIGeneratedComment.
     */
    public void registerListener()
    {
        try
        {
            String destinationName = NotificationMessageListener.class.getSimpleName();
            String className = NotificationMessageListener.class.getName();
            //
            DestinationConfiguration destinationConfig = DestinationConfiguration.createParallelDestinationConfiguration(destinationName);
            Destination parallelDestination = DestinationFactoryUtil.createDestination(destinationConfig);
            ClassLoader classLoader = NotificationMessageListener.class.getClassLoader();
            MessageListener messageListener = (MessageListener) classLoader.loadClass(className).getDeclaredConstructor().newInstance();
            parallelDestination.register(messageListener);
            MessageBusUtil.addDestination(parallelDestination);
        }
        catch (Exception e)
        {
            _log.error("System failed to register listener!" + e.getLocalizedMessage());
            _log.error("Error occurred: " + e.getMessage());
        }
    }


    /**
     * Checks whether the system is already initialized.
     *
     * @return True if the system is initialized, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public static boolean isInitialized()
    {
        return initialized;
    }


    /**
     * Sets the initialization state of the system.
     *
     * @param initialized A boolean value representing the new initialization state.
     *
     * @AIGeneratedComment.
     */
    public static void setInitialized(boolean initialized)
    {
        NotificationStartupHelper.initialized = initialized;
    }
}
