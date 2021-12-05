// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerNotificationRequest.java
package com.alepo.se.notification.processors.pojo;

import java.io.Serializable;


// Referenced classes of package com.alepo.notification.processors.vo:
// TriggerRequest
@SuppressWarnings("serial")
public class TriggerNotificationRequest implements Serializable
{

    @Override
    public String toString()
    {
        return "TriggerNotificationRequest [request=" + request + ", notificationId=" + notificationId + "]";
    }


    public TriggerNotificationRequest()
    {
    }


    public static TriggerNotificationRequest createTriggerNotificationRequest()
    {
        return new TriggerNotificationRequest();
    }


    public TriggerRequest getRequest()
    {
        return request;
    }


    public void setRequest(TriggerRequest request)
    {
        this.request = request;
    }


    public long getNotificationId()
    {
        return notificationId;
    }


    public void setNotificationId(long notificationId)
    {
        this.notificationId = notificationId;
    }

    private TriggerRequest request;
    private long notificationId;
}