/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.TriggerRequest;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
import com.alepo.se.notification.service.NotificationServiceUtil;


// TODO: Auto-generated Javadoc
/**
 * The class CustomScheduleEventProcessor implements the scheduled event processor to create custom scheduled events.
 */
public class CustomScheduleEventProcessor implements ScheduledEventProcessor
{

    /*
     * Processes the scheduled event.
     * 
     * @see
     * com.alepo.notification.processors.factory.ScheduledEventProcessor#processScheduledEvent
     * (java.lang.String, java.lang.String)
     */
    @Override
    public void processScheduledEvent(String eventName, String jobName)
    {
        TriggerRequest request = new TriggerRequest();
        request.setEventName(eventName);
        DataItem[] dataItems = new DataItem[1];
        dataItems[0] = new DataItem("ScheduledJobName", jobName);
        request.setDataItems(dataItems);
        request.setSync(true);
        TriggerRequest[] requestArr = new TriggerRequest[1];
        requestArr[0] = request;
        TriggerResponse[] trigger = NotificationServiceUtil.trigger(requestArr);
        if (trigger != null && trigger.length > 0)
        {
            trigger[0].getNotificationId();
        }
    }
}
