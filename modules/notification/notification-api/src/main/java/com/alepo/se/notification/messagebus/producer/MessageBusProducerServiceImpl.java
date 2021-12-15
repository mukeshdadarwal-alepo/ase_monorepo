package com.alepo.se.notification.messagebus.producer;

import com.alepo.se.notification.messagebus.util.NotificationMDCHelper;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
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


@Component(immediate = true, service = MessageBusProducerServiceImpl.class)
public class MessageBusProducerServiceImpl
{

    public TriggerResponse send(TriggerNotificationRequest request, String destinationName)
    {
        TriggerResponse res = new TriggerResponse();
        Message messageobj = new Message();
        messageobj.setPayload(request);
        try
        {
            NotificationMDCHelper.extractAndSetValuesInNotificationrequest(messageobj);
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
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    public DestinationStatistics getDestinationStatistics(String destinationName)
    {
        Destination destination = _messageBus.getDestination(destinationName);
        Set<MessageListener> listeners = destination.getMessageListeners();
        for (MessageListener curListener : listeners)
        {
            System.out.println("MessageSenderServiceImpl.getDestinationStatistics()" + curListener);
        }
        DestinationStatistics dstatiStrics = destination.getDestinationStatistics();
        return dstatiStrics;
    }


    public List<String> getListeners(String destinationName)
    {
        Destination destination = _messageBus.getDestination(destinationName);
        Set<MessageListener> listeners = destination.getMessageListeners();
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
