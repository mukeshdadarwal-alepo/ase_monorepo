package com.alepo.notification.processors.vo;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.scheduler.SchedulerEngineHelperUtil;
import com.liferay.portal.kernel.scheduler.messaging.SchedulerResponse;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.Map;


/**
 * Represents a notification request for scheduler events.
 *
 * This class encapsulates details of a scheduler job, such as job name, command to
 * execute, and firing times. It provides getters and setters to manipulate these
 * properties.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SchedulerRequestNotification
{

    private Date lastFireDate;
    private Date nextFireDate;
    private String command;
    private String jobName;
    private String groupName;
    private String cronText;
    private Date startDate;
    private Date endDate;
    private String description;
    private String destination;
    private String messageBody;
    private String state;
    private String eventId;
    private Map<String, Object> messageBodyMap;


    /**
     * Creates a new SchedulerRequestNotification instance from a SchedulerResponse
     * object.
     *
     * This method is typically used to convert a response from the scheduler into a
     * request notification that can be processed further.
     *
     * @param schedulerResponse The SchedulerResponse object from which to create the
     *            notification.
     * @return A new instance of SchedulerRequestNotification created from the provided
     *         SchedulerResponse.
     *
     * @AIGeneratedComment.
     */
    public static SchedulerRequestNotification createSchedulerRequest(SchedulerResponse schedulerResponse)
    {
        SchedulerRequestNotification schedulerRequest = new SchedulerRequestNotification();
        schedulerRequest.setJobName(schedulerResponse.getJobName());
        schedulerRequest.setEventId(schedulerResponse.getMessage().getValues().get("EventId").toString());
        schedulerRequest.setGroupName(schedulerResponse.getGroupName());
        schedulerRequest.setStartDate(schedulerResponse.getTrigger().getStartDate());
        schedulerRequest.setEndDate(schedulerResponse.getTrigger().getEndDate());
        schedulerRequest.setDescription(schedulerResponse.getDescription());
        schedulerRequest.setDestination(schedulerResponse.getDestinationName());
        schedulerRequest.setMessageBodyMap(schedulerResponse.getMessage().getValues());
        schedulerRequest.setMessageBody(GetterUtil.getString(schedulerResponse.getMessage().getPayload(), "{}"));
        schedulerRequest.setCronText(GetterUtil.getString(schedulerResponse.getMessage().getValues().get("cronText"), StringPool.BLANK));
        schedulerRequest.setLastFireDate(SchedulerEngineHelperUtil.getPreviousFireTime(schedulerResponse));
        schedulerRequest.setNextFireDate(SchedulerEngineHelperUtil.getNextFireTime(schedulerResponse));
        schedulerRequest.setState(SchedulerEngineHelperUtil.getJobState(schedulerResponse).toString());
        return schedulerRequest;
    }


    /**
     * Retrieves the last fire date for the job.
     *
     * @return The Date object representing the last time the job ran.
     *
     * @AIGeneratedComment.
     */
    public Date getLastFireDate()
    {
        return lastFireDate;
    }


    /**
     * Sets the last fire date for the job.
     *
     * @param lastFireDate The Date object representing the last time the job ran.
     *
     * @AIGeneratedComment.
     */
    public void setLastFireDate(Date lastFireDate)
    {
        this.lastFireDate = lastFireDate;
    }


    /**
     * Retrieves the next scheduled fire date for the job.
     *
     * @return The Date object representing the next time the job is scheduled to run.
     *
     * @AIGeneratedComment.
     */
    public Date getNextFireDate()
    {
        return nextFireDate;
    }


    /**
     * Sets the next scheduled fire date for the job.
     *
     * @param nextFireDate The Date object representing the next time the job is scheduled
     *            to run.
     *
     * @AIGeneratedComment.
     */
    public void setNextFireDate(Date nextFireDate)
    {
        this.nextFireDate = nextFireDate;
    }


    /**
     * Retrieves the command that the job will execute.
     *
     * @return The command string.
     *
     * @AIGeneratedComment.
     */
    public String getCommand()
    {
        return command;
    }


    /**
     * Sets the command to be executed by the job.
     *
     * @param command The command string to be set.
     *
     * @AIGeneratedComment.
     */
    public void setCommand(String command)
    {
        this.command = command;
    }


    /**
     * Retrieves the name of the job.
     *
     * @return The name of the job.
     *
     * @AIGeneratedComment.
     */
    public String getJobName()
    {
        return jobName;
    }


    /**
     * Sets the name of the job.
     *
     * @param jobName The name to be assigned to the job.
     *
     * @AIGeneratedComment.
     */
    public void setJobName(String jobName)
    {
        this.jobName = jobName;
    }


    /**
     * Retrieves the group name associated with the object.
     *
     * @return The current group name of the object.
     *
     * @AIGeneratedComment.
     */
    public String getGroupName()
    {
        return groupName;
    }


    /**
     * Sets the group name associated with the object.
     *
     * @param groupName The new group name to set.
     *
     * @AIGeneratedComment.
     */
    public void setGroupName(String groupName)
    {
        this.groupName = groupName;
    }


    /**
     * Retrieves the CRON expression text used for scheduling.
     *
     * @return The current CRON text of the object.
     *
     * @AIGeneratedComment.
     */
    public String getCronText()
    {
        return cronText;
    }


    /**
     * Sets the CRON expression text for scheduling purposes.
     *
     * @param cronText The CRON expression text to set.
     *
     * @AIGeneratedComment.
     */
    public void setCronText(String cronText)
    {
        this.cronText = cronText;
    }


    /**
     * Retrieves the start date of the object's validity period.
     *
     * @return The start date of the object.
     *
     * @AIGeneratedComment.
     */
    public Date getStartDate()
    {
        return startDate;
    }


    /**
     * Sets the start date of the object's validity period.
     *
     * @param startDate The start date to set.
     *
     * @AIGeneratedComment.
     */
    public void setStartDate(Date startDate)
    {
        this.startDate = startDate;
    }


    /**
     * Retrieves the end date of the object's validity period.
     *
     * @return The end date of the object.
     *
     * @AIGeneratedComment.
     */
    public Date getEndDate()
    {
        return endDate;
    }


    /**
     * Sets the end date of the object's validity period.
     *
     * @param endDate The end date to set.
     *
     * @AIGeneratedComment.
     */
    public void setEndDate(Date endDate)
    {
        this.endDate = endDate;
    }


    /**
     * Retrieves the description of the object.
     *
     * @return The current description of the object.
     *
     * @AIGeneratedComment.
     */
    public String getDescription()
    {
        return description;
    }


    /**
     * Sets the description of the object.
     *
     * @param description The new description to set.
     *
     * @AIGeneratedComment.
     */
    public void setDescription(String description)
    {
        this.description = description;
    }


    /**
     * Retrieves the destination address where the message will be sent.
     *
     * @return The destination address as a String.
     *
     * @AIGeneratedComment.
     */
    public String getDestination()
    {
        return destination;
    }


    /**
     * Sets the destination address for the message.
     *
     * @param destination The destination address where the message should be sent.
     *
     * @AIGeneratedComment.
     */
    public void setDestination(String destination)
    {
        this.destination = destination;
    }


    /**
     * Retrieves the body content of the message.
     *
     * @return The message body content as a String.
     *
     * @AIGeneratedComment.
     */
    public String getMessageBody()
    {
        return messageBody;
    }


    /**
     * Sets the body content of the message.
     *
     * @param messageBody The string containing the message body content.
     *
     * @AIGeneratedComment.
     */
    public void setMessageBody(String messageBody)
    {
        this.messageBody = messageBody;
    }


    /**
     * Sets the state of the event.
     *
     * @param state The new state to set for the event.
     *
     * @AIGeneratedComment.
     */
    public void setState(String state)
    {
        this.state = state;
    }


    /**
     * Gets the current state of the event.
     *
     * @return The current state as a String.
     *
     * @AIGeneratedComment.
     */
    public String getState()
    {
        return state;
    }


    /**
     * Retrieves the unique identifier of the event.
     *
     * @return The event's unique identifier.
     *
     * @AIGeneratedComment.
     */
    public String getEventId()
    {
        return eventId;
    }


    /**
     * Assigns the unique identifier for the event.
     *
     * @param eventId The unique identifier to be set for the event.
     *
     * @AIGeneratedComment.
     */
    public void setEventId(String eventId)
    {
        this.eventId = eventId;
    }


    /**
     * Retrieves the map that contains the message body content.
     *
     * @return A map with keys representing the content types and values as the message
     *         body content.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getMessageBodyMap()
    {
        return messageBodyMap;
    }


    /**
     * Sets the mapping of message body content to their corresponding keys.
     *
     * @param messageBodyMap The map containing message body data as key-value pairs.
     *
     * @AIGeneratedComment.
     */
    public void setMessageBodyMap(Map<String, Object> messageBodyMap)
    {
        this.messageBodyMap = messageBodyMap;
    }
}
