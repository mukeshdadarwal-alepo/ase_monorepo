// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerNotificationRequest.java
package com.alepo.notification.processors.vo;

import java.io.Serializable;


// Referenced classes of package com.alepo.notification.processors.vo:
// TriggerRequest
/**
 * Represents a request to trigger a notification.
 *
 * This class encapsulates the data necessary to perform a notification trigger, such as
 * notification identifiers and associated requests. It implements Serializable to allow
 * the object to be serialized for transmission or storage.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class TriggerNotificationRequest implements Serializable
{

    /**
     * Provides a string representation of the TriggerNotificationRequest object.
     *
     * @return A string that represents the current object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "TriggerNotificationRequest [request=" + request + ", notificationId=" + notificationId + "]";
    }


    /**
     * Constructor for TriggerNotificationRequest. Initializes a new instance of the
     * class.
     *
     * @AIGeneratedComment.
     */
    public TriggerNotificationRequest()
    {
    }


    /**
     * Creates a new instance of TriggerNotificationRequest.
     *
     * @return A new instance of TriggerNotificationRequest.
     *
     * @AIGeneratedComment.
     */
    public static TriggerNotificationRequest createTriggerNotificationRequest()
    {
        return new TriggerNotificationRequest();
    }


    /**
     * Retrieves the TriggerRequest associated with this notification request.
     *
     * @return The associated TriggerRequest object.
     *
     * @AIGeneratedComment.
     */
    public TriggerRequest getRequest()
    {
        return request;
    }


    /**
     * Assigns a TriggerRequest to this notification request.
     *
     * @param request The TriggerRequest object to be associated with this notification
     *            request.
     *
     * @AIGeneratedComment.
     */
    public void setRequest(TriggerRequest request)
    {
        this.request = request;
    }


    /**
     * Retrieves the notification ID associated with this request.
     *
     * @return The notification ID.
     *
     * @AIGeneratedComment.
     */
    public long getNotificationId()
    {
        return notificationId;
    }


    /**
     * Sets the notification ID for this request.
     *
     * @param notificationId The unique ID of the notification to be set.
     *
     * @AIGeneratedComment.
     */
    public void setNotificationId(long notificationId)
    {
        this.notificationId = notificationId;
    }

    private TriggerRequest request;
    private long notificationId;
}