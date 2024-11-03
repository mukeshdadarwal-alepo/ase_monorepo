package com.alepo.se.notification.messagebus.event;

import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Destination;
import com.liferay.portal.kernel.messaging.MessageBusEventListener;

import org.osgi.service.component.annotations.Component;


/**
 * The MessageBusEventListenerNotification class implements the MessageBusEventListener
 * interface to handle notification events related to message bus destinations.
 *
 * This class is responsible for defining the actions to be taken when a destination is
 * added or removed. It provides concrete implementation for the destinationAdded and
 * destinationRemoved methods.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"destination.name=" + NotificationAPIKeys.DESTINATION_PARALLEL}, service = MessageBusEventListener.class)
public class MessageBusEventListenerNotification implements MessageBusEventListener
{

    /**
     * Handles the addition of a new destination to the message bus.
     *
     * @param destination The destination that was added.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void destinationAdded(Destination destination)
    {
        _log.info("**********Destination Added***********" + destination.getName());
    }


    /**
     * Handles the removal of a destination from the message bus.
     *
     * @param destination The destination that was removed.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void destinationRemoved(Destination destination)
    {
        _log.info("**********Destination Removed***********" + destination.getName());
    }

    private static final Log _log = LogFactoryUtil.getLog(MessageBusEventListenerNotification.class);
}