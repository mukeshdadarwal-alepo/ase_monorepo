package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.utils.ProcessEventUtil;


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
        ProcessEventUtil.getInstance().triggerScheduler(eventName, jobName);
    }
}
