package com.alepo.se.notification.messagebus.event;

import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Destination;
import com.liferay.portal.kernel.messaging.MessageBusEventListener;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"destination.name=" + NotificationAPIKeys.DESTINATION_PARALLEL}, service = MessageBusEventListener.class)
public class MessageBusEventListenerNotification implements MessageBusEventListener
{

    @Override
    public void destinationAdded(Destination destination)
    {
        _log.info("**********Destination Added***********" + destination.getName());
    }


    @Override
    public void destinationRemoved(Destination destination)
    {
        _log.info("**********Destination Removed***********" + destination.getName());
    }
    
    

    private static final Log _log = LogFactoryUtil.getLog(MessageBusEventListenerNotification.class);
}