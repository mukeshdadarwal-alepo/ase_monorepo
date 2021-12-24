/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: EventConsumer.java
package com.alepo.se.notification.processors.impl;

import com.alepo.se.notification.messagebus.util.NotificationMDCHelper;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import javax.jms.Connection;
import javax.jms.Destination;
import javax.jms.ExceptionListener;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;
import javax.jms.Session;

import org.apache.activemq.ActiveMQConnection;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.ActiveMQSession;
import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
// Referenced classes of package com.alepo.notification.processors.impl:
/**
 * The class EventConsumer uses event dispatcher to send notifications to the third-party
 * system. The third party system communicates with event consumer which then send
 * notifications to the subscriber.
 */
// Dispatcher
public class EventConsumer extends Thread implements ExceptionListener
{

    /** The consumers map. */
    private final Map<String, List<MessageConsumer>> consumersMap = new TreeMap<String, List<MessageConsumer>>(String.CASE_INSENSITIVE_ORDER);
    /** The sessions map. */
    private final Map<String, List<Session>> sessionsMap = new TreeMap<String, List<Session>>(String.CASE_INSENSITIVE_ORDER);
    /** The subject. */
    private final String subject;
    /** The topic. */
    private final boolean topic;
    /** The user. */
    private final String user;
    /** The password. */
    private final String password;
    /** The url. */
    private final String url;
    /** The durable. */
    private final boolean durable;
    /** The client id. */
    private String clientId;
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(EventConsumer.class);
    /** The connection. */
    Connection connection;


    /**
     * Instantiates a new event consumer.
     */
    public EventConsumer()
    {
        topic = false;
        user = ActiveMQConnection.DEFAULT_USER;
        password = ActiveMQConnection.DEFAULT_PASSWORD;
        _log.info("reading broker properties from portlet-ext.properties ...");
        subject = PropertiesUtil.getInstance().getString("activemq.queue.name");
        url = PropertiesUtil.getInstance().getString("activemq.url");
        durable = Boolean.parseBoolean(PropertiesUtil.getInstance().getString("activemq.durable"));
        showParameters();
    }


    /**
     * Shows the parameters.
     */
    private void showParameters()
    {
        _log.debug(new StringBuilder().append("Connecting to URL: ").append(url).toString());
        _log.debug(new StringBuilder().append("Consuming ").append(topic ? "topic" : "queue").append(": ").append(subject).toString());
        _log.debug(new StringBuilder().append("Using a ").append(durable ? "durable" : "non-durable").append(" subscription").toString());
    }


    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Thread#run()
     */
    public void run()
    {
        ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(user, password, url);
        NotificationMain.getInstance().setExceptionListeners(connectionFactory);
        try
        {
            connection = connectionFactory.createConnection();
            // get all event type here and create queue for that
            if (durable && clientId != null && clientId.length() > 0 && !"null".equals(clientId))
            {
                connection.setClientID(clientId);
            }
            connection.setExceptionListener(this);
            connection.start();
            createConsumers();
            _log.debug("Consumers initialized successfully...");
        }
        catch (Exception e)
        {
            closeSession();
            closeConnection();
            _log.error("Failed to connect with ActiveMQ, Please check configuration parameters/ActiveMQ Installation");
            _log.error(new StringBuilder().append("[").append(getName()).append("] Caught: ").append(e).toString());
            _log.debug(e);
        }
    }


    /**
     * Creates the consumer.
     *
     * @throws Exception the exception
     */
    private void createConsumers() throws Exception
    {
        List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, EventTypeLocalServiceUtil.getEventTypesCount());
        for (EventType type : types)
        {
            createConsumer(type.getTypename());
        }
    }


    /**
     * Creates the consumer based on consumer id.
     * 
     * @param consumerId the consumer id
     * @throws Exception the exception
     */
    private void createConsumer(String consumerId) throws Exception
    {
        List<String> disabledQueuesList = getDisabledQueues();
        if (!(disabledQueuesList != null && disabledQueuesList.contains(consumerId)))
        {
            List<Session> sessions = new ArrayList<Session>();
            List<MessageConsumer> consumers = new ArrayList<MessageConsumer>();
            int numberOfConsumers = GetterUtil.getInteger(PropertiesUtil.getInstance().getString("activemq.consumers"), 1);
            for (int i = 0; i < numberOfConsumers; i++)
            {
                Session session = connection.createSession(false, ActiveMQSession.AUTO_ACKNOWLEDGE);
                Destination destination = session.createQueue(subject + "." + consumerId);
                MessageConsumer consumer = session.createConsumer(destination);
                consumer.setMessageListener(createMessageDequeuer());
                sessions.add(session);
                consumers.add(consumer);
            }
            sessionsMap.put(consumerId, sessions);
            consumersMap.put(consumerId, consumers);
        }
    }


    /**
     * Returns the disabled queues.
     * 
     * @return the disabled queues
     */
    private List<String> getDisabledQueues()
    {
        try
        {
            String disabledQueues = GetterUtil.getString(PropsUtil.get("notification.queues.disabled"), StringPool.BLANK);
            if (StringUtils.isNotBlank(disabledQueues))
            {
                String[] queues = disabledQueues.split(",");
                return java.util.Arrays.asList(queues);
            }
        }
        catch (Exception e)
        {
            _log.debug("failed to read disabled queues from notification.properties", e);
        }
        return null;
    }


    /**
     * Does the clean up.
     */
    public void doCleanup()
    {
        _log.error("Starting ActiveMQ consumer cleanup");
        closeConsumers();
        closeSession();
        closeConnection();
        _log.error("ActiveMQ consumer cleanup done");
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
            _log.error(ex.getMessage());
            _log.trace(ex);
        }
    }


    /**
     * Closes the consumer.
     */
    private void closeConsumers()
    {
        for (Entry<String, List<MessageConsumer>> entry : consumersMap.entrySet())
        {
            closeConsumer(entry.getValue());
        }
        consumersMap.clear();
    }


    /**
     * Closes the consumer based on list of consumers.
     * 
     * @param listOfConsumers the list of consumers
     */
    private void closeConsumer(List<MessageConsumer> listOfConsumers)
    {
        if (listOfConsumers != null)
        {
            for (MessageConsumer consumers : listOfConsumers)
            {
                try
                {
                    consumers.close();
                    _log.info("Closing Consumer " + consumers);
                }
                catch (Exception ex)
                {
                    _log.error(ex.getMessage());
                    _log.trace(ex);
                }
            }
        }
    }


    /**
     * Closes the session.
     */
    private void closeSession()
    {
        for (Entry<String, List<Session>> entry : sessionsMap.entrySet())
        {
            closeSession(entry.getValue());
        }
        sessionsMap.clear();
    }


    /**
     * Reinitializes the consumer.
     * 
     * @param consumerId the consumer id
     * @return the int
     */
    public int reInitializeConsumer(String consumerId)
    {
        int intialized = 0;
        try
        {
            List<String> disabledQueuesList = getDisabledQueues();
            if (disabledQueuesList != null && disabledQueuesList.contains(consumerId))
            {
                intialized = 1;
            }
            else
            {
                if (consumersMap.containsKey(consumerId))
                {
                    closeConsumer(consumersMap.get(consumerId));
                    consumersMap.remove(consumerId);
                }
                if (sessionsMap.containsKey(consumerId))
                {
                    closeSession(sessionsMap.get(consumerId));
                    sessionsMap.remove(consumerId);
                }
                if (sessionsMap.get(consumerId) == null)
                {
                    intialized = 4;
                }
                else
                {
                    createConsumer(consumerId);
                }
            }
        }
        catch (Exception ex)
        {
            _log.error(ex.getMessage());
            _log.trace(ex);
            intialized = 2;
        }
        return intialized;
    }


    /**
     * Closes the session based on session list.
     * 
     * @param sessionsList the sessions list
     */
    private void closeSession(List<Session> sessionsList)
    {
        if (sessionsList != null)
        {
            for (Session session : sessionsList)
            {
                try
                {
                    _log.info("Closing Session " + session);
                    session.close();
                }
                catch (Exception ex)
                {
                    _log.error(ex.getMessage());
                    _log.trace(ex);
                }
            }
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see javax.jms.ExceptionListener#onException(javax.jms.JMSException)
     */
    public void onException(JMSException ex)
    {
        synchronized (ex)
        {
            _log.info(new StringBuilder().append("[").append(getName()).append("] JMS Exception occured.  Shutting down client.").toString());
            _log.error(ex);
            NotificationMain.getInstance().reinitializeAllConsumers();
        }
    }


    /**
     * Creates the message de-queuer.
     *
     * @return the message dequeuer
     */
    public MessageDequeuer createMessageDequeuer()
    {
        return new MessageDequeuer();
    }

    /**
     * The Class MessageDequeuer.
     */
    private class MessageDequeuer implements MessageListener
    {

        /*
         * (non-Javadoc)
         * 
         * @see javax.jms.MessageListener#onMessage(javax.jms.Message)
         */
        @Override
        public void onMessage(Message message)
        {
            try
            {
                if (message instanceof ObjectMessage)
                {
                    _log.info("Consumer Object Hash Code :" + this.hashCode());
                    ObjectMessage txtMsg = (ObjectMessage) message;
                    NotificationMDCHelper.toMDCContextFromActiveMQObject(txtMsg);
                    Object eventObj = txtMsg.getObject();
                    _log.debug(new StringBuilder().append("Event consumed ").append(eventObj).toString());
                    if (eventObj instanceof TriggerNotificationRequest)
                    {
                        Dispatcher dispatcher = ProcessorObjectFactory.getDispatcher();
                        dispatcher.dispatchEvent((TriggerNotificationRequest) eventObj);
                    }
                }
                message.acknowledge();
            }
            catch (Throwable e)
            {
                _log.info(new StringBuilder().append("[").append(getName()).append("] Caught: ").append(e).toString());
            }
        }
    }


    /**
     * Returns the consumer count.
     * 
     * @param typename the typename
     * @return the consumer count
     */
    public int getConsumerCount(String typename)
    {
        if (consumersMap.containsKey(typename))
        {
            return consumersMap.get(typename).size();
        }
        return 0;
    }
}