package com.alepo.se.notification.processors.factory;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.notification.service.NotificationServiceUtil;


/**
 * The CustomScheduleEventProcessor class is responsible for processing scheduled events.
 *
 * It implements the ScheduledEventProcessor interface and defines the logic for handling
 * events that are triggered on a schedule. This class is typically used in conjunction
 * with a scheduler to perform time-based operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CustomScheduleEventProcessor implements ScheduledEventProcessor
{

    /**
     * Processes a scheduled event based on the given event and job names.
     *
     * This method is typically invoked by a scheduling system when a scheduled event
     * occurs. It is responsible for executing the logic associated with the event, which
     * could include tasks such as triggering a job or performing a routine check.
     *
     * @param eventName The name of the event to process.
     * @param jobName The name of the job to execute in response to the event.
     *
     * @AIGeneratedComment.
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
