/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: DBProcessor.java
package com.alepo.se.notification.processors.intf;

import com.alepo.se.notification.exception.custom.DBServiceException;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerNotificationRequest;

import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * This is the DBProcessor interface.
 */
public interface DBProcessor
{

    /**
     * Returns the event.
     * 
     * @param triggernotificationrequest the triggernotificationrequest
     * @return the event
     * @throws DBServiceException the DB service exception
     */
    Notification getEvent(TriggerNotificationRequest triggernotificationrequest) throws DBServiceException;


    /**
     * Returns the failed events.
     * 
     * @param start the start
     * @param end the end
     * @return the failed events
     * @throws DBServiceException the DB service exception
     */
    List getFailedEvents(int start, int end) throws DBServiceException;
}