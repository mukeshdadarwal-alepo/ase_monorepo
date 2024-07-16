// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerResponse.java
package com.alepo.notification.processors.vo;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;


// Referenced classes of package com.alepo.notification.processors.vo:
/**
 * Represents a response to a trigger event in the system.
 *
 * This class is used to encapsulate the data related to notifications triggered by
 * certain events, and implements Serializable for object serialization.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
// DataItem
public class TriggerResponse implements Serializable
{

    /**
     * Provides a string representation of the TriggerResponse object.
     *
     * @return A string that represents the current TriggerResponse object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "TriggerResponse [eventNo=" + eventNo + ", notificationId=" + notificationId + ", statusCode=" + statusCode + ", statusMessage="
                + statusMessage + ", responseDate=" + responseDate + ", dataItems=" + Arrays.toString(dataItems) + "]";
    }


    /**
     * Constructor for TriggerResponse class. Initializes a new instance of the
     * TriggerResponse class.
     *
     * @AIGeneratedComment.
     */
    public TriggerResponse()
    {
    }


    /**
     * Retrieves the notification ID associated with this trigger response.
     *
     * @return The notification ID of this trigger response.
     *
     * @AIGeneratedComment.
     */
    public long getNotificationId()
    {
        return notificationId;
    }


    /**
     * Sets the notification ID for this trigger response.
     *
     * @param notificationId The unique ID of the notification to be set.
     *
     * @AIGeneratedComment.
     */
    public void setNotificationId(long notificationId)
    {
        this.notificationId = notificationId;
    }


    /**
     * Retrieves the status code associated with this instance.
     *
     * @return The status code.
     *
     * @AIGeneratedComment.
     */
    public int getStatusCode()
    {
        return statusCode;
    }


    /**
     * Sets the status code for this instance.
     *
     * @param statusCode The status code to set.
     *
     * @AIGeneratedComment.
     */
    public void setStatusCode(int statusCode)
    {
        this.statusCode = statusCode;
    }


    /**
     * Retrieves the status message associated with this instance.
     *
     * @return The status message.
     *
     * @AIGeneratedComment.
     */
    public String getStatusMessage()
    {
        return statusMessage;
    }


    /**
     * Sets the status message for this instance.
     *
     * @param statusMessage The status message to set.
     *
     * @AIGeneratedComment.
     */
    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    /**
     * Retrieves the response date associated with this instance.
     *
     * @return The Date object representing the response date.
     *
     * @AIGeneratedComment.
     */
    public Date getResponseDate()
    {
        return responseDate;
    }


    /**
     * Sets the response date for this instance.
     *
     * @param responseDate The Date object representing the response date to set.
     *
     * @AIGeneratedComment.
     */
    public void setResponseDate(Date responseDate)
    {
        this.responseDate = responseDate;
    }


    /**
     * Retrieves the array of data items associated with this instance.
     *
     * @return The array of DataItem objects.
     *
     * @AIGeneratedComment.
     */
    public DataItem[] getDataItems()
    {
        return dataItems;
    }


    /**
     * Sets the array of data items associated with this instance.
     *
     * @param dataItems The array of DataItem objects to set.
     *
     * @AIGeneratedComment.
     */
    public void setDataItems(DataItem dataItems[])
    {
        this.dataItems = dataItems;
    }


    /**
     * Retrieves the event number associated with this instance.
     *
     * @return The event number.
     *
     * @AIGeneratedComment.
     */
    public int getEventNo()
    {
        return eventNo;
    }


    /**
     * Sets the event number for this instance.
     *
     * @param eventNo The event number to set.
     *
     * @AIGeneratedComment.
     */
    public void setEventNo(int eventNo)
    {
        this.eventNo = eventNo;
    }

    private int eventNo;
    private static final long serialVersionUID = 1L;
    private long notificationId;
    private int statusCode;
    private String statusMessage;
    private Date responseDate;
    private DataItem dataItems[];
}