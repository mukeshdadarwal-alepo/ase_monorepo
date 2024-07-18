package com.alepo.se.notification.messagebus.producer;

import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.notification.messagebus.util.NotificationMDCHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Destination;
import com.liferay.portal.kernel.messaging.DestinationStatistics;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.messaging.MessageBus;
import com.liferay.portal.kernel.messaging.MessageBusException;
import com.liferay.portal.kernel.messaging.MessageBusUtil;
import com.liferay.portal.kernel.messaging.MessageListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The MessageBusProducerServiceImpl class provides implementation for producing and
 * managing messages within a message bus system.
 *
 * This service is responsible for sending notifications, retrieving listener information,
 * and gathering statistics about message destinations. It encapsulates the logic for
 * interacting with the underlying messaging infrastructure.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, service = MessageBusProducerServiceImpl.class)
public class MessageBusProducerServiceImpl
{

    /**
     * Sends a notification request to a destination asynchronously. This method allows
     * the sender to continue processing other tasks while the message is being delivered.
     * It is typically used when the sender does not require an immediate confirmation of
     * delivery.
     *
     * @param request The notification request object containing the message data to be
     *            sent.
     * @param destinationName The name of the destination where the notification will be
     *            sent.
     * @return A TriggerResponse indicating the result of the send operation.
     *
     * @AIGeneratedComment.
     */
    public TriggerResponse send(TriggerNotificationRequest request, String destinationName)
    {
        TriggerResponse res = new TriggerResponse();
        Message messageobj = new Message();
        messageobj.setPayload(request);
        try
        {
            NotificationMDCHelper.fromMDCContextToMessageBusObject(messageobj);
            res.setNotificationId(request.getNotificationId());
            res.setStatusCode(102);
            res.setStatusMessage("Request queued successfully.");
            _messageBus.sendMessage(destinationName, messageobj);
            // MessageBusUtil.sendMessage(destinationName, message);
        }
        catch (RuntimeException e)
        {
            // TODO: handle exception
        }
        return res;
    }


    /**
     * Sends a notification request to a destination synchronously. This method ensures
     * that the message is delivered before proceeding to the next instruction. It is used
     * when the sender requires an immediate confirmation of message delivery.
     *
     * @param request The notification request object that contains the data to be sent.
     * @param destinationName The name of the destination where the notification will be
     *            sent.
     * @throws MessagingException if the message cannot be delivered synchronously.
     *
     * @AIGeneratedComment.
     */
    public void sendSynchronous(TriggerNotificationRequest request, String destinationName)
    {
        try
        {
            Message messageobj = new Message();
            messageobj.setPayload(request);
            // MessageBusUtil.sendSynchronousMessage(destinationName, messageobj);
            MessageBusUtil.sendSynchronousMessage(destinationName, messageobj, TIME_OUT);
        }
        catch (MessageBusException e)
        {
            _log.error("Error occurred: " + e.getMessage());
        }
    }


    /**
     * Fetches the statistics for a particular message destination. This method provides
     * insights such as the number of messages sent, messages received, and listeners
     * count for the specified destination.
     *
     * @param destinationName The name of the destination whose statistics are being
     *            requested.
     * @return An instance of DestinationStatistics containing various metrics related to
     *         the destination.
     *
     * @AIGeneratedComment.
     */
    public DestinationStatistics getDestinationStatistics(String destinationName)
    {
        Destination destination = _messageBus.getDestination(destinationName);
        Set<MessageListener> listeners = destination.getMessageListeners();
        for (MessageListener curListener : listeners)
        {
            _log.trace("MessageSenderServiceImpl.getDestinationStatistics()" + curListener);
        }
        DestinationStatistics dstatiStrics = destination.getDestinationStatistics();
        return dstatiStrics;
    }


    /**
     * Retrieves a list of listeners registered for a given destination. This method is
     * used to manage and inspect the listeners that are interested in receiving
     * notifications for a specific message destination.
     *
     * @param destinationName The name of the destination for which listeners are to be
     *            retrieved.
     * @return A list of listeners associated with the specified destination name.
     *
     * @AIGeneratedComment.
     */
    public List<String> getListeners(String destinationName)
    {
        Destination destination = _messageBus.getDestination(destinationName);
        Set<MessageListener> listeners = destination.getMessageListeners();
        /**
         * Initializes a new ArrayList to hold the list of listeners.
         *
         * @AIGeneratedComment.
         */
        List<String> listenersList = new ArrayList<String>();
        for (MessageListener curListener : listeners)
        {
            listenersList.add(curListener.toString());
        }
        return listenersList;
    }

    @Reference
    private MessageBus _messageBus;
    private static final Log _log = LogFactoryUtil.getLog(MessageBusProducerServiceImpl.class);
    private static final int TIME_OUT = 3000;
}
