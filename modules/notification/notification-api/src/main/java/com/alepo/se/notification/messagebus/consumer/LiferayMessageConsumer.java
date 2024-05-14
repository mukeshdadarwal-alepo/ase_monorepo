package com.alepo.se.notification.messagebus.consumer;

import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.alepo.se.notification.messagebus.util.NotificationMDCHelper;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.impl.Dispatcher;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.messaging.MessageListener;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"destination.name=" + NotificationAPIKeys.DESTINATION_PARALLEL}, service = MessageListener.class)
public class LiferayMessageConsumer implements MessageListener
{

    @Override
    public void receive(Message message)
    {
        try
        {
            Dispatcher dispatcher = ProcessorObjectFactory.getDispatcher();
            NotificationMDCHelper.toMDCContextFromMessageBusObject(message);
            TriggerNotificationRequest request = (TriggerNotificationRequest) message.getPayload();
            _log.info("AutomaticRegisteredParellelMessageListener Message::" + request);
            dispatcher.dispatchEvent(request);
        }
        catch (Exception e)
        {
            _log.error("Error occurred: " + e.getMessage());
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(LiferayMessageConsumer.class);
}