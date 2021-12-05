// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerResponse.java
package com.alepo.se.notification.processors.pojo;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;


// Referenced classes of package com.alepo.notification.processors.vo:
// DataItem
public class TriggerResponse implements Serializable
{

    @Override
    public String toString()
    {
        return "TriggerResponse [eventNo=" + eventNo + ", notificationId=" + notificationId + ", statusCode="
                + statusCode + ", statusMessage=" + statusMessage + ", responseDate=" + responseDate + ", dataItems="
                + Arrays.toString(dataItems) + "]";
    }


    public TriggerResponse()
    {
    }


    public long getNotificationId()
    {
        return notificationId;
    }


    public void setNotificationId(long notificationId)
    {
        this.notificationId = notificationId;
    }


    public int getStatusCode()
    {
        return statusCode;
    }


    public void setStatusCode(int statusCode)
    {
        this.statusCode = statusCode;
    }


    public String getStatusMessage()
    {
        return statusMessage;
    }


    public void setStatusMessage(String statusMessage)
    {
        this.statusMessage = statusMessage;
    }


    public Date getResponseDate()
    {
        return responseDate;
    }


    public void setResponseDate(Date responseDate)
    {
        this.responseDate = responseDate;
    }


    public DataItem[] getDataItems()
    {
        return dataItems;
    }


    public void setDataItems(DataItem dataItems[])
    {
        this.dataItems = dataItems;
    }


    public int getEventNo()
    {
        return eventNo;
    }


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