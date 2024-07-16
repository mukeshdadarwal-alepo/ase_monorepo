// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: EventProducerIntf.java
package com.alepo.se.notification.processors.intf;

import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.notification.exception.custom.NotificationServiceException;


/**
 * The EventProducerIntf interface defines the contract for classes that will produce
 * events.
 *
 * Implementations of this interface are responsible for generating events and publishing
 * them to a designated event handling system or message broker. It provides the necessary
 * methods that must be implemented to ensure consistent event production throughout the
 * application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface EventProducerIntf
{

    TriggerResponse publish(TriggerNotificationRequest triggernotificationrequest) throws NotificationServiceException;
}