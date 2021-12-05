/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.factory;

// TODO: Auto-generated Javadoc
/**
 * This is ScheduledEventProcessor interface.
 */
public interface ScheduledEventProcessor
{

    /**
     * Processes the scheduled event.
     *
     * @param eventName the event name
     * @param jobName the job name
     */
    void processScheduledEvent(String eventName, String jobName);
}
