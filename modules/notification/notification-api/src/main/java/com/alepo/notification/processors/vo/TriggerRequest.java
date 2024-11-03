// Decompiled by DJ v3.12.12.96 Copyright 2011 Atanas Neshkov Date: 2/23/2012 2:17:25 PM
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerRequest.java
package com.alepo.notification.processors.vo;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Base64;

import java.io.*;
import java.util.Arrays;


// Referenced classes of package com.alepo.notification.processors.vo:
/**
 * Represents a request to trigger an event in a system. This class holds information such
 * as event name, priority, and associated data items. It is designed to be passed through
 * systems that handle event-driven operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
// DataItem
public class TriggerRequest implements Serializable
{

    /**
     * Provides a string representation of the TriggerRequest object. This typically
     * includes the event name, priority, and associated data items.
     *
     * @return A string representation of the TriggerRequest instance.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "TriggerRequest [eventName=" + eventName + ", isSync=" + isSync + ", eventNo=" + eventNo + ", dataItems=" + Arrays.toString(dataItems)
                + ", priority=" + priority + ", timeToLive=" + timeToLive + "]";
    }


    /**
     * Constructor for creating a new TriggerRequest instance. Initializes a new instance
     * of the TriggerRequest class with default values.
     *
     * @AIGeneratedComment.
     */
    public TriggerRequest()
    {
        isSync = true;
    }


    /**
     * Retrieves the name of the event associated with this trigger request.
     *
     * @return The event name.
     *
     * @AIGeneratedComment.
     */
    public String getEventName()
    {
        return eventName;
    }


    /**
     * Sets the name of the event for this trigger request.
     *
     * @param eventName The name of the event to be set.
     *
     * @AIGeneratedComment.
     */
    public void setEventName(String eventName)
    {
        this.eventName = eventName;
    }


    /**
     * Retrieves the array of data items associated with this trigger request.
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
     * Sets the array of data items associated with this trigger request.
     *
     * @param dataItems The array of DataItem objects to be associated with this trigger
     *            request.
     *
     * @AIGeneratedComment.
     */
    public void setDataItems(DataItem dataItems[])
    {
        this.dataItems = dataItems;
    }


    /**
     * Retrieves the priority level of this trigger request.
     *
     * @return The current priority level.
     *
     * @AIGeneratedComment.
     */
    public int getPriority()
    {
        return priority;
    }


    /**
     * Sets the priority level for this trigger request.
     *
     * @param priority The priority level to be set.
     *
     * @AIGeneratedComment.
     */
    public void setPriority(int priority)
    {
        this.priority = priority;
    }


    /**
     * Retrieves the unique event number associated with this trigger request.
     *
     * @return The unique event number.
     *
     * @AIGeneratedComment.
     */
    public int getEventNo()
    {
        return eventNo;
    }


    /**
     * Sets the event number for the object. The event number is typically used to track
     * or identify specific instances of events or actions associated with the object.
     *
     * @param eventNo The event number to assign to the object.
     *
     * @AIGeneratedComment.
     */
    public void setEventNo(int eventNo)
    {
        this.eventNo = eventNo;
    }


    /**
     * Retrieves the time-to-live (TTL) for the object. The TTL value indicates the
     * remaining time in milliseconds before the object is considered expired.
     *
     * @return The time-to-live in milliseconds.
     *
     * @AIGeneratedComment.
     */
    public long getTimeToLive()
    {
        return timeToLive;
    }


    /**
     * Sets the time-to-live (TTL) for the object. The TTL is used to determine how long
     * the object should be considered valid before it needs to be refreshed or discarded.
     *
     * @param timeToLive The duration in milliseconds that the object should remain valid.
     *
     * @AIGeneratedComment.
     */
    public void setTimeToLive(long timeToLive)
    {
        this.timeToLive = timeToLive;
    }


    /**
     * Sets the synchronization flag for the object. This method marks the object for
     * synchronization, indicating that its state should be updated in the persistent
     * store or another system.
     *
     * @param isSync The synchronization flag to set.
     *
     * @AIGeneratedComment.
     */
    public void setSync(boolean isSync)
    {
        this.isSync = isSync;
    }


    /**
     * Checks if the object is marked for synchronization. The synchronization flag
     * indicates whether the object's state needs to be synchronized with a persistent
     * store or another system.
     *
     * @return True if the object is marked for synchronization, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isSync()
    {
        return isSync;
    }


    /**
     * Checks if the specified key is present in the data items. If the key is found, the
     * corresponding DataItem is returned; otherwise, null is returned.
     *
     * @param key The key to search for in the data items.
     * @return The DataItem associated with the specified key, or null if the key is not
     *         found.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Serializes the object's state to a string representation. This method converts the
     * current state of the object into a standardized format, such as JSON or XML.
     *
     * @return The serialized string representation of the object.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Deserializes the given string into the object's data structure. This method parses
     * the input string, typically in JSON or XML format, and populates the object's
     * fields.
     *
     * @param data The string representation of the object's state to be deserialized.
     * @throws IllegalArgumentException if the input data is not in a valid format.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Converts the current state of the object into its XML string representation. This
     * method iterates through the data items and constructs an XML structure.
     *
     * @return A string representing the object in XML format.
     *
     * @AIGeneratedComment.
     */
    public String toXmlString()
    {
        /**
         * Initializes a new instance of StringBuilder with a default capacity.
         *
         * @AIGeneratedComment.
         */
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
                sb.append((new StringBuilder()).append("<dataItem><key>").append(item.getKey()).append("</key><value><![CDATA[").toString());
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