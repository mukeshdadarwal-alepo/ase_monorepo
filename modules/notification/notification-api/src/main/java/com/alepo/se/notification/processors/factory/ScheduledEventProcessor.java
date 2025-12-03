package com.alepo.se.notification.processors.factory;

/**
 * The ScheduledEventProcessor interface defines the contract for processing scheduled
 * events.
 *
 * Implementations of this interface are responsible for handling the logic associated
 * with specific types of events that occur on a schedule, such as cron jobs or delayed
 * tasks.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface ScheduledEventProcessor
{

    void processScheduledEvent(String eventName, String jobName);
}
