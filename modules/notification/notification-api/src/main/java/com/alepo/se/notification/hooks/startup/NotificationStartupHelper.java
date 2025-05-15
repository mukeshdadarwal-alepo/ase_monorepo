package com.alepo.se.notification.hooks.startup;

import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.processors.factory.NotificationMessageListener;
import com.alepo.se.notification.processors.impl.NotificationMain;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Destination;
import com.liferay.portal.kernel.messaging.DestinationConfiguration;
import com.liferay.portal.kernel.messaging.DestinationFactoryUtil;
import com.liferay.portal.kernel.messaging.MessageBusUtil;
import com.liferay.portal.kernel.messaging.MessageListener;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;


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
     * Represents the file path to the directory containing scripts for the application.
     * It is constructed using the system property 'catalina.base' to locate the Tomcat
     * installation directory and then appending the relative path to the scripts
     * directory. This file object is used to perform file operations such as reading
     * scripts during application startup.
     *
     * @AIGeneratedComment.
     */
    private File file = new File(
            System.getProperties().getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator + "scripts");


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
        // Wait until at least one company is available
        while (CompanyLocalServiceUtil.getCompaniesCount() <= 0)
        {
            try
            {
                Thread.sleep(1000); // Wait for 1 second before checking again
            }
            catch (InterruptedException e)
            {
                // Handle interruption
                Thread.currentThread().interrupt();
                return;
            }
        }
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
        importScripts();
        registerListener();
    }


    /**
     * Imports scripts from a predefined file location into the system. This method is
     * typically called during startup to load necessary scripts into the application. It
     * reads scripts from a file and processes them as per the application's requirements.
     *
     * @AIGeneratedComment.
     */
    public void importScripts()
    {
        _log.info("NotificationStartupHelper.importScripts()");
        InputStream inputStreamProperty = null, extInputStreamProperty = null;
        ClassLoader loader = null;
        try
        {
            URL[] urls = {file.toURI().toURL()};
            loader = new URLClassLoader(urls);
            inputStreamProperty = loader.getResourceAsStream("eventtypes.properties");
            extInputStreamProperty = loader.getResourceAsStream("eventtypes-ext.properties");
            Properties props = new Properties();
            if (inputStreamProperty != null)
            {
                props.load(inputStreamProperty);
            }
            if (extInputStreamProperty != null)
            {
                props.load(extInputStreamProperty);
            }
            List<Event> events = EventLocalServiceUtil.getEvents(0, EventLocalServiceUtil.getEventsCount());
            for (Event event : events)
            {
                try
                {
                    event.setEventtype(readEventType(event, props));
                    if (StringUtils.isEmpty(event.getBeforesc()))
                    {
                        event.setBeforesc(readBeforeScript(event));
                    }
                    if (StringUtils.isEmpty(event.getAftersc()))
                    {
                        event.setAftersc(readAfterScript(event));
                    }
                    if (StringUtils.isEmpty(event.getDisplayName()))
                    {
                        event.setDisplayName(StringPool.SPACE);
                    }
                    EventLocalServiceUtil.updateEvent(event);
                }
                catch (SystemException e)
                {
                    _log.error("Failed to update event: " + event.getEventname() + e.getMessage());
                }
                catch (Exception e)
                {
                    _log.error("Failed to update event: " + event.getEventname() + e.getMessage());
                }
            }
        }
        catch (IOException e)
        {
            _log.error("Failed to initialize and import event scripts" + e.getMessage());
        }
        catch (RuntimeException e)
        {
            _log.error("Failed to initialize and import event scripts" + e.getMessage());
        }
        finally
        {
            closeStream(inputStreamProperty);
            closeStream(extInputStreamProperty);
            loader = null;
        }
        _log.info("All scripts imported successfully!");
    }


    /**
     * Closes the provided InputStream and releases any system resources associated with
     * it. This method is used to ensure that the input streams are properly closed after
     * use to prevent resource leaks.
     *
     * @param inputStream The InputStream to be closed.
     *
     * @AIGeneratedComment.
     */
    private void closeStream(InputStream inputStream)
    {
        try
        {
            if (inputStream != null)
                inputStream.close();
        }
        catch (IOException e)
        {
            _log.error("Error occurred: " + e.getMessage());
        }
    }


    /**
     * Reads the script to be executed after the event is processed.
     *
     * @param event The event for which the after script is to be read.
     * @return The script as a String, or null if no script is associated with the event.
     *
     * @AIGeneratedComment.
     */
    private String readAfterScript(Event event)
    {
        return readFile(event.getEventname().replace(StringPool.SPACE, StringPool.UNDERLINE) + "_aftersc.txt");
    }


    /**
     * Reads the script to be executed before the event is processed.
     *
     * @param event The event for which the before script is to be read.
     * @return The script as a String, or null if no script is associated with the event.
     *
     * @AIGeneratedComment.
     */
    private String readBeforeScript(Event event)
    {
        return readFile(event.getEventname().replace(StringPool.SPACE, StringPool.UNDERLINE) + "_beforesc.txt");
    }


    /**
     * Reads the content of a file and returns it as a string.
     *
     * @param filepath The path to the file to be read.
     * @return The contents of the file as a String.
     *
     * @AIGeneratedComment.
     */
    private String readFile(String filepath)
    {
        String content = StringPool.BLANK;
        BufferedReader reader = null;
        ClassLoader loader = null;
        try
        {
            URL[] urls = {file.toURI().toURL()};
            loader = new URLClassLoader(urls);
            InputStream resourceAsStream = loader.getResourceAsStream(filepath);
            if (resourceAsStream != null)
            {
                // Initializes a new StringBuilder instance for building strings.
                reader = new BufferedReader(new InputStreamReader(resourceAsStream, Charset.defaultCharset()));
                StringBuilder builder = new StringBuilder();
                String c = null;
                while ((c = reader.readLine()) != null)
                {
                    builder.append(c).append(StringPool.NEW_LINE);
                }
                content = builder.toString();
            }
        }
        catch (IOException e)
        {
            _log.error("Failed to read file!" + e.getMessage());
        }
        finally
        {
            closeReader(reader);
        }
        return content;
    }


    /**
     * Reads the event type from an event using the provided properties.
     *
     * @param event The event whose type is to be read.
     * @param props The properties used to interpret the event type.
     * @return The event type as an integer.
     *
     * @AIGeneratedComment.
     */
    private int readEventType(Event event, Properties props)
    {
        if (props.containsKey(event.getEventname()))
        {
            DynamicQuery query = EventTypeLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("typename").eq(props.get(event.getEventname())));
            List<EventType> resultList = EventTypeLocalServiceUtil.dynamicQuery(query);
            if (!resultList.isEmpty())
            {
                EventType eventType = resultList.get(0);
                return eventType.getEventtypeid();
            }
        }
        return event.getEventtype();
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
     * Closes the given BufferedReader.
     *
     * @param reader The BufferedReader to close. @AIGeneratedComment.
     */
    private static void closeReader(BufferedReader reader)
    {
        if (reader != null)
        {
            try
            {
                reader.close();
            }
            catch (IOException e)
            {
                _log.error(e);
            }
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
