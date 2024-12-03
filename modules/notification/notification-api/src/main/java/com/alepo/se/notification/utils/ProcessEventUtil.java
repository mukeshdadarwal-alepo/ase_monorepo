package com.alepo.se.notification.utils;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.notification.service.NotificationServiceUtil;


/**
 * Utility class for processing scheduler events. This class implements the Singleton
 * pattern to ensure only one instance exists throughout the application lifecycle.
 */
public class ProcessEventUtil
{

    /** The single instance of ProcessEventUtil maintained across the application */
    private static ProcessEventUtil instance;


    /**
     * Private constructor to prevent direct instantiation. Part of Singleton pattern
     * implementation to ensure instance control.
     */
    private ProcessEventUtil()
    {
    }


    /**
     * Gets the single instance of ProcessEventUtil. Creates a new instance if one doesn't
     * exist, ensuring thread-safe singleton implementation.
     *
     * @return The singleton instance of ProcessEventUtil
     */
    public static synchronized ProcessEventUtil getInstance()
    {
        if (instance == null)
        {
            instance = new ProcessEventUtil();
        }
        return instance;
    }


    /**
     * Triggers a scheduler event with specified parameters. Creates and processes a
     * trigger request for scheduled jobs with the given event name and job name. The
     * method synchronously processes the event and retrieves the notification ID.
     *
     * @param eventName The name of the scheduler event to trigger
     * @param jobName The name of the scheduled job to be processed
     */
    public void triggerScheduler(String eventName, String jobName)
    {
        // Initialize and configure the trigger request
        TriggerRequest request = new TriggerRequest();
        request.setEventName(eventName);
        // Configure job-specific data items
        DataItem[] dataItems = new DataItem[1];
        dataItems[0] = new DataItem("ScheduledJobName", jobName);
        request.setDataItems(dataItems);
        request.setSync(true);
        // Prepare and execute the trigger request
        TriggerRequest[] requestArr = new TriggerRequest[1];
        requestArr[0] = request;
        TriggerResponse[] trigger = NotificationServiceUtil.trigger(requestArr);
        // Extract notification ID if response exists
        if (trigger != null && trigger.length > 0)
        {
            trigger[0].getNotificationId();
        }
    }
}