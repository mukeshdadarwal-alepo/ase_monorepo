/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: EventProducerIntf.java
package com.alepo.se.notification.processors.intf;

import com.alepo.se.notification.exception.custom.NotificationServiceException;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;
import com.alepo.se.notification.processors.pojo.TriggerResponse;


// TODO: Auto-generated Javadoc
/**
 * This is the EventProducerIntf interface.
 */
public interface EventProducerIntf
{

    /**
     * Publishes the notification.
     * 
     * @param triggernotificationrequest the triggernotificationrequest
     * @return the trigger response
     * @throws NotificationServiceException the notification service exception
     */
    TriggerResponse publish(TriggerNotificationRequest triggernotificationrequest) throws NotificationServiceException;
}