/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.pojo;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.scheduler.SchedulerEngineHelperUtil;
import com.liferay.portal.kernel.scheduler.messaging.SchedulerResponse;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class SchedulerRequestNotification extends a scheduler request class to manage the
 * notification requests for the subscriber.
 */
public class SchedulerRequestNotification
{

    /** The last fire date. */
    private Date lastFireDate;
    /** The next fire date. */
    private Date nextFireDate;
    /** The command. */
    private String command;
    /** The job name. */
    private String jobName;
    /** The group name. */
    private String groupName;
    /** The cron text. */
    private String cronText;
    /** The start date. */
    private Date startDate;
    /** The end date. */
    private Date endDate;
    /** The description. */
    private String description;
    /** The destination. */
    private String destination;
    /** The message body. */
    private String messageBody;
    /** The state. */
    private String state;
    /** The eventId. */
    private String eventId;
    private Map<String, Object> messageBodyMap;


    /**
     * Creates the scheduler request.
     *
     * @param schedulerResponse the super obj
     * @param _schedulerEngineHelper
     * @return the scheduler request notification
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
     * Returns the last fire date.
     * 
     * @return the last fire date
     */
    public Date getLastFireDate()
    {
        return lastFireDate;
    }


    /**
     * Sets the last fire date.
     * 
     * @param lastFireDate the new last fire date
     */
    public void setLastFireDate(Date lastFireDate)
    {
        this.lastFireDate = lastFireDate;
    }


    /**
     * Returns the next fire date.
     * 
     * @return the next fire date
     */
    public Date getNextFireDate()
    {
        return nextFireDate;
    }


    /**
     * Sets the next fire date.
     * 
     * @param nextFireDate the new next fire date
     */
    public void setNextFireDate(Date nextFireDate)
    {
        this.nextFireDate = nextFireDate;
    }


    /*
     * Returns the command.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getCommand()
     */
    public String getCommand()
    {
        return command;
    }


    /*
     * Sets the command.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setCommand(
     * java. lang.String)
     */
    public void setCommand(String command)
    {
        this.command = command;
    }


    /*
     * Returns the job name.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getJobName()
     */
    public String getJobName()
    {
        return jobName;
    }


    /*
     * Sets the job name.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setJobName(
     * java. lang.String)
     */
    public void setJobName(String jobName)
    {
        this.jobName = jobName;
    }


    /*
     * Returns the group name.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getGroupName()
     */
    public String getGroupName()
    {
        return groupName;
    }


    /*
     * Sets the group name.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setGroupName(
     * java .lang.String)
     */
    public void setGroupName(String groupName)
    {
        this.groupName = groupName;
    }


    /*
     * Returns the cron text.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getCronText()
     */
    public String getCronText()
    {
        return cronText;
    }


    /*
     * Sets the cron text.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setCronText(
     * java .lang.String)
     */
    public void setCronText(String cronText)
    {
        this.cronText = cronText;
    }


    /*
     * Returns the start date.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getStartDate()
     */
    public Date getStartDate()
    {
        return startDate;
    }


    /*
     * Sets the start date.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setStartDate(
     * java .util.Date)
     */
    public void setStartDate(Date startDate)
    {
        this.startDate = startDate;
    }


    /*
     * Returns the end date.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getEndDate()
     */
    public Date getEndDate()
    {
        return endDate;
    }


    /*
     * Sets the end date.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setEndDate(
     * java. util.Date)
     */
    public void setEndDate(Date endDate)
    {
        this.endDate = endDate;
    }


    /*
     * Returns the description.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getDescription
     * ()
     */
    public String getDescription()
    {
        return description;
    }


    /*
     * Sets the description.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setDescription
     * (java .lang.String)
     */
    public void setDescription(String description)
    {
        this.description = description;
    }


    /*
     * Returns the destination.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getDestination
     * ()
     */
    public String getDestination()
    {
        return destination;
    }


    /*
     * Sets the destination.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setDestination
     * (java .lang.String)
     */
    public void setDestination(String destination)
    {
        this.destination = destination;
    }


    /*
     * Returns the message body.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getMessageBody
     * ()
     */
    public String getMessageBody()
    {
        return messageBody;
    }


    /*
     * Sets the message body.
     * 
     * @see com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setMessageBody
     * (java .lang.String)
     */
    public void setMessageBody(String messageBody)
    {
        this.messageBody = messageBody;
    }


    /**
     * Sets the state.
     * 
     * @param state the new state
     */
    public void setState(String state)
    {
        this.state = state;
    }


    /**
     * Returns the state.
     * 
     * @return the state
     */
    public String getState()
    {
        return state;
    }


    public String getEventId()
    {
        return eventId;
    }


    public void setEventId(String eventId)
    {
        this.eventId = eventId;
    }


    public Map<String, Object> getMessageBodyMap()
    {
        return messageBodyMap;
    }


    public void setMessageBodyMap(Map<String, Object> messageBodyMap)
    {
        this.messageBodyMap = messageBodyMap;
    }
}
