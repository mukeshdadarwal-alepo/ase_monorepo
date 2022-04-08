package com.alepo.se.notification.messagebus.event;

import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.DestinationEventListener;
import com.liferay.portal.kernel.messaging.MessageListener;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"destination.name=" + NotificationAPIKeys.DESTINATION_PARALLEL}, service = DestinationEventListener.class)
public class AlepoSEDestinationEventListener implements DestinationEventListener
{

    public void messageListenerRegistered(String destinationName, MessageListener messageListener)
    {
        _log.info("**********messageListenerRegistered***********" + destinationName);
    }


    public void messageListenerUnregistered(String destinationName, MessageListener messageListener)
    {
        _log.info("**********messageListenerUnregistered***********" + destinationName);
    }

    private static final Log _log = LogFactoryUtil.getLog(AlepoSEDestinationEventListener.class);
}