/*
 * Alepo Copyright
 */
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
 * The class NotificationDelayLoader is used to load the delayed notification messages.
 */
public class NotificationStartupHelper extends Thread
{

    /** The notinitialized. */
    private volatile static boolean initialized = false;
    /** The logger. */
    protected static final Log _log = LogFactoryUtil.getLog(NotificationStartupHelper.class);
    /** Script path **/
    private File file = new File(
            System.getProperties().getProperty("catalina.base") + File.separator + "conf" + File.separator + "ase" + File.separator + "scripts");


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Thread#run()
     */
    @Override
    public void run()
    {
        this.initializeNotificationEngine();
    }


    /**
     * Initializes the notification engine.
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


    private String readAfterScript(Event event)
    {
        return readFile(event.getEventname().replace(StringPool.SPACE, StringPool.UNDERLINE) + "_aftersc.txt");
    }


    private String readBeforeScript(Event event)
    {
        return readFile(event.getEventname().replace(StringPool.SPACE, StringPool.UNDERLINE) + "_beforesc.txt");
    }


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


    private void initializeConsumers()
    {
        NotificationMain.getInstance().initializeActiveMQConsumers();
    }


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
     * Closes the reader.
     *
     * @param reader the reader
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


    public static boolean isInitialized()
    {
        return initialized;
    }


    public static void setInitialized(boolean initialized)
    {
        NotificationStartupHelper.initialized = initialized;
    }
}
