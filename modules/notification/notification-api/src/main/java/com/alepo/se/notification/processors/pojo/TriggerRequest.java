// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerRequest.java
package com.alepo.se.notification.processors.pojo;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Base64;

import java.io.*;
import java.util.Arrays;


// Referenced classes of package com.alepo.notification.processors.vo:
// DataItem
public class TriggerRequest implements Serializable
{

    @Override
    public String toString()
    {
        return "TriggerRequest [eventName=" + eventName + ", isSync=" + isSync + ", eventNo=" + eventNo
                + ", dataItems=" + Arrays.toString(dataItems) + ", priority=" + priority + ", timeToLive=" + timeToLive
                + "]";
    }


    public TriggerRequest()
    {
        isSync = true;
    }


    public String getEventName()
    {
        return eventName;
    }


    public void setEventName(String eventName)
    {
        this.eventName = eventName;
    }


    public DataItem[] getDataItems()
    {
        return dataItems;
    }


    public void setDataItems(DataItem dataItems[])
    {
        this.dataItems = dataItems;
    }


    public int getPriority()
    {
        return priority;
    }


    public void setPriority(int priority)
    {
        this.priority = priority;
    }


    public int getEventNo()
    {
        return eventNo;
    }


    public void setEventNo(int eventNo)
    {
        this.eventNo = eventNo;
    }


    public long getTimeToLive()
    {
        return timeToLive;
    }


    public void setTimeToLive(long timeToLive)
    {
        this.timeToLive = timeToLive;
    }


    public void setSync(boolean isSync)
    {
        this.isSync = isSync;
    }


    public boolean isSync()
    {
        return isSync;
    }


    public DataItem containsItem(String key)
    {
        if (dataItems != null)
        {
            DataItem arr$[] = dataItems;
            int len$ = arr$.length;
            for (int i$ = 0; i$ < len$; i$++)
            {
                DataItem item = arr$[i$];
                if (item.getKey().equalsIgnoreCase(key))
                    return item;
            }
        }
        return null;
    }


    public String serialize()
    {
        try
        {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(this);
            oos.close();
            return Base64.encode(baos.toByteArray());
        }
        catch (Exception e)
        {
            return "";
        }
    }


    public void deserialize(String data)
    {
        try
        {
            byte datas[] = Base64.decode(data);
            ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(datas));
            TriggerRequest o = (TriggerRequest) ois.readObject();
            ois.close();
            dataItems = o.getDataItems();
            eventNo = o.getEventNo();
            eventName = o.getEventName();
            isSync = o.isSync();
            priority = o.getPriority();
            timeToLive = o.getTimeToLive();
        }
        catch (Exception e)
        {
            _log.error(e.getMessage(), e);
        }
    }


    public String toXmlString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("<trigger>");
        sb.append("<column><column-name>eventNo</column-name><column-value><![CDATA[");
        sb.append(getEventNo());
        sb.append("]]></column-value></column>");
        sb.append("<column><column-name>eventName</column-name><column-value><![CDATA[");
        sb.append(getEventName());
        sb.append("]]></column-value></column>");
        sb.append("<column><column-name>isSync</column-name><column-value><![CDATA[");
        sb.append(isSync());
        sb.append("]]></column-value></column>");
        sb.append("<column><column-name>priority</column-name><column-value><![CDATA[");
        sb.append(getPriority());
        sb.append("]]></column-value></column>");
        sb.append("<column><column-name>timeToLive</column-name><column-value><![CDATA[");
        sb.append(getTimeToLive());
        sb.append("]]></column-value></column>");
        sb.append("<column><column-name>dataItems</column-name><column-value>");
        if (dataItems != null)
        {
            DataItem arr$[] = dataItems;
            int len$ = arr$.length;
            for (int i$ = 0; i$ < len$; i$++)
            {
                DataItem item = arr$[i$];
                sb.append((new StringBuilder()).append("<dataItem><key>").append(item.getKey())
                        .append("</key><value><![CDATA[").toString());
                sb.append(item.getValue());
                sb.append("]]></value></dataItem>");
            }
        }
        sb.append("</column-value></column>");
        sb.append("</trigger>");
        return sb.toString();
    }

    private static final long serialVersionUID = 1L;
    private String eventName;
    private boolean isSync;
    private int eventNo;
    private DataItem dataItems[];
    private int priority;
    private long timeToLive;
    private static Log _log = LogFactoryUtil.getLog(TriggerRequest.class);
}