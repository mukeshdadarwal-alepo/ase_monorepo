package com.alepo.se.notification.messagebus.event;

import com.alepo.se.notification.constants.NotificationAPIKeys;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.DestinationEventListener;
import com.liferay.portal.kernel.messaging.MessageListener;

import org.osgi.service.component.annotations.Component;


/**
 * The AlepoSEDestinationEventListener class implements the DestinationEventListener
 * interface to handle events related to message destinations.
 *
 * It provides functionality to manage the registration and unregistration of message
 * listeners to various destinations, enabling the handling of messages as they are sent
 * and received.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"destination.name=" + NotificationAPIKeys.DESTINATION_PARALLEL}, service = DestinationEventListener.class)
public class AlepoSEDestinationEventListener implements DestinationEventListener
{

    /**
     * Registers a message listener with the specified destination name.
     *
     * This method is called to establish an association between a message listener and a
     * destination, allowing the listener to begin receiving messages sent to that
     * destination.
     *
     * @param destinationName The name of the destination to which the listener will be
     *            registered.
     * @param messageListener The message listener instance to register.
     *
     * @AIGeneratedComment.
     */
    public void messageListenerRegistered(String destinationName, MessageListener messageListener)
    {
        _log.info("**********messageListenerRegistered***********" + destinationName);
    }


    /**
     * Unregisters a message listener associated with the specified destination name.
     *
     * This method is invoked to remove the association between a message listener and a
     * destination, effectively stopping the listener from receiving any further messages
     * from that destination.
     *
     * @param destinationName The name of the destination from which the listener is being
     *            unregistered.
     * @param messageListener The message listener instance to unregister.
     *
     * @AIGeneratedComment.
     */
    public void messageListenerUnregistered(String destinationName, MessageListener messageListener)
    {
        _log.info("**********messageListenerUnregistered***********" + destinationName);
    }

    private static final Log _log = LogFactoryUtil.getLog(AlepoSEDestinationEventListener.class);
}