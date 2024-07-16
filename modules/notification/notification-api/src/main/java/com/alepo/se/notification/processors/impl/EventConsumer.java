// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: EventConsumer.java
package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.se.notification.messagebus.util.NotificationMDCHelper;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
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


// Referenced classes of package com.alepo.notification.processors.impl:
/**
 * The EventConsumer class extends the Thread class and implements the ExceptionListener
 * interface.
 *
 * This class is designed to consume and process events in a separate thread of execution.
 * It also handles exceptions that may occur during event consumption.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
// Dispatcher
public class EventConsumer extends Thread implements ExceptionListener
{

    /**
     * A map to keep track of message consumers based on their IDs. The TreeMap is
     * case-insensitive, allowing for consistent access regardless of the case used in
     * consumer IDs.
     *
     * @AIGeneratedComment.
     */
    private final Map<String, List<MessageConsumer>> consumersMap = new TreeMap<String, List<MessageConsumer>>(String.CASE_INSENSITIVE_ORDER);
    /**
     * A map to hold the sessions associated with each consumer ID. The TreeMap is
     * initialized with case-insensitive order to ensure correct handling of consumer IDs
     * regardless of their case.
     *
     * @AIGeneratedComment.
     */
    private final Map<String, List<Session>> sessionsMap = new TreeMap<String, List<Session>>(String.CASE_INSENSITIVE_ORDER);
    private final String subject;
    private final boolean topic;
    private final String user;
    private final String password;
    private final String url;
    private final boolean durable;
    private String clientId;
    private static Log _log = LogFactoryUtil.getLog(EventConsumer.class);
    Connection connection;


    /**
     * Constructor for EventConsumer. This constructor initializes the consumer with the
     * necessary settings and resources.
     *
     * @AIGeneratedComment.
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
     * Displays the parameters currently set for the consumer. This method is used for
     * debugging and logging purposes to show the configuration parameters.
     *
     * @AIGeneratedComment.
     */
    private void showParameters()
    {
        _log.debug(new StringBuilder().append("Connecting to URL: ").append(url).toString());
        _log.debug(new StringBuilder().append("Consuming ").append(topic ? "topic" : "queue").append(": ").append(subject).toString());
        _log.debug(new StringBuilder().append("Using a ").append(durable ? "durable" : "non-durable").append(" subscription").toString());
    }


    /**
     * The entry point for the thread execution. This method contains the main processing
     * logic that the thread will execute when started.
     *
     * @AIGeneratedComment.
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
     * Initializes the creation of consumers based on predefined configurations. This
     * method iterates through the configuration and creates consumers accordingly.
     *
     * @throws Exception if there is an error in creating one or more consumers.
     *
     * @AIGeneratedComment.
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
     * Creates a consumer with the specified consumer ID. This method sets up message
     * consumption from a queue or topic based on the provided consumer ID.
     *
     * @param consumerId The unique identifier for the consumer to create.
     * @throws Exception if the consumer creation fails due to configuration errors or
     *             other issues.
     *
     * @AIGeneratedComment.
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
     * Retrieves a list of queue names that are currently disabled. This method is used to
     * prevent processing messages from queues that should not be active.
     *
     * @return A list of disabled queue names.
     *
     * @AIGeneratedComment.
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
     * Performs cleanup operations such as freeing resources and finalizing processes.
     * This method is typically called to clean up resources that are no longer needed.
     *
     * @AIGeneratedComment.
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
     * Closes the active database or network connection. This method ensures that the
     * connection is properly terminated to avoid resource leakage.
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
            _log.error(ex.getMessage());
            _log.trace(ex);
        }
    }


    /**
     * Closes all active consumers.
     *
     * This method is used to close all consumers managed by this instance, ensuring that
     * all resources are properly released.
     *
     * @AIGeneratedComment.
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
     * Closes all consumers in the provided list.
     *
     * This method iterates over the list of consumers and closes each one to ensure
     * proper resource management.
     * 
     * @param listOfConsumers The list of consumers to be closed.
     *
     * @AIGeneratedComment.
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
     * Closes the current session.
     *
     * This method is responsible for safely closing the session and releasing any
     * associated resources.
     *
     * @AIGeneratedComment.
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
     * Re-initializes the consumer with the given ID.
     *
     * This method attempts to reset the consumer's state and reconnect it to the message
     * source.
     * 
     * @param consumerId The identifier of the consumer to be re-initialized.
     * @return The status code indicating the result of the re-initialization process.
     *
     * @AIGeneratedComment.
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
     * Closes all sessions in the provided list.
     *
     * This method iterates over the list of sessions and closes each one to free up
     * resources.
     * 
     * @param sessionsList The list of sessions to be closed.
     *
     * @AIGeneratedComment.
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


    /**
     * Handles exceptions thrown in the context of JMS operations.
     *
     * @param ex The JMSException that was thrown.
     *
     * @AIGeneratedComment.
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
     * Factory method to create a new instance of MessageDequeuer.
     *
     * This method initializes a new MessageDequeuer which will listen for and process
     * incoming messages.
     * 
     * @return A new instance of MessageDequeuer.
     *
     * @AIGeneratedComment.
     */
    public MessageDequeuer createMessageDequeuer()
    {
        return new MessageDequeuer();
    }

    /**
     * The MessageDequeuer class implements the MessageListener interface and defines the
     * onMessage method.
     *
     * This class is responsible for handling the dequeuing of messages from the message
     * queue and processing them as per the implemented business logic.
     *
     * @AIGeneratedComment.
     *
     * @author jitendra.jaware
     */
    private class MessageDequeuer implements MessageListener
    {

        /**
         * Callback method that is called when a message is received. It processes the
         * incoming message as per the business logic defined.
         *
         * @param message The message that was received and is to be processed.
         *
         * @AIGeneratedComment.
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
     * Retrieves the number of active consumers for a given type.
     *
     * @param typename The type of the consumer.
     * @return The count of active consumers associated with the specified type.
     *
     * @AIGeneratedComment.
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