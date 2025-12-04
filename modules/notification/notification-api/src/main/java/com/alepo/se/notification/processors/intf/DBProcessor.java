// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: DBProcessor.java
package com.alepo.se.notification.processors.intf;

import com.alepo.notification.processors.vo.Notification;
import com.alepo.notification.processors.vo.TriggerNotificationRequest;
import com.alepo.se.notification.exception.custom.DBServiceException;

import java.util.List;


/**
 * The DBProcessor interface defines the contract for classes that will handle database
 * operations.
 *
 * Implementations of this interface are expected to provide methods for processing
 * queries, updating records, and managing transactions. It serves as a core component in
 * the data access layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface DBProcessor
{

    Notification getEvent(TriggerNotificationRequest triggernotificationrequest) throws DBServiceException;


    List getFailedEvents(int start, int end) throws DBServiceException;
}