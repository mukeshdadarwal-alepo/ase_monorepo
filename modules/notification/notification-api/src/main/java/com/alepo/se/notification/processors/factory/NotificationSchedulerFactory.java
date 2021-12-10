/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.processors.pojo.SchedulerRequestNotification;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.scheduler.SchedulerEngineHelper;
import com.liferay.portal.kernel.scheduler.SchedulerException;
import com.liferay.portal.kernel.scheduler.StorageType;
import com.liferay.portal.kernel.scheduler.Trigger;
import com.liferay.portal.kernel.scheduler.TriggerFactory;
import com.liferay.portal.kernel.scheduler.TriggerFactoryUtil;
import com.liferay.portal.kernel.scheduler.TriggerState;
import com.liferay.portal.kernel.scheduler.messaging.SchedulerResponse;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.lang.time.DateUtils;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


// TODO: Auto-generated Javadoc
/**
 * The class NotificationSchedulerFactory acts as a factory for creating notification
 * scheduler objects.
 */
@Component(immediate = true, service = NotificationSchedulerFactory.class)
public final class NotificationSchedulerFactory
{

    /** The groupname. */
    private String GROUPNAME;
    /** The listenername. */
    private static final int EXCEPTIONS_MAX_SIZE = 10;
    private static final String DESTINATION_NAME = "NotificationMessageListener";
    /** The log. */
    private static Log log = LogFactoryUtil.getLog(NotificationSchedulerFactory.class);
    /** The factory instance map. */
    private static Map<String, NotificationSchedulerFactory> factoryInstanceMap = new HashMap<String, NotificationSchedulerFactory>(2);


    public NotificationSchedulerFactory()
    {
    }


    /**
     * Instantiates a new notification scheduler factory.
     * 
     * @param groupName the group name
     * @param listenerName the listener name
     */
    private NotificationSchedulerFactory(String groupName, String listenerName)
    {
        this.GROUPNAME = groupName;
    }


    /**
     * Returns the single instance of notification scheduler factory.
     * 
     * @return single instance of NotificationSchedulerFactory
     */
    public static NotificationSchedulerFactory getInstance()
    {
        return getInstance("Notification", "NotificationMessageListener");
    }


    /**
     * Returns the single instance of notification scheduler factory based on group name
     * and listener name.
     * 
     * @param groupName the group name
     * @param listenerName the listener name
     * @return single instance of NotificationSchedulerFactory
     */
    public static NotificationSchedulerFactory getInstance(String groupName, String listenerName)
    {
        NotificationSchedulerFactory instance;
        if (factoryInstanceMap.containsKey(groupName + "@|@" + listenerName))
        {
            instance = factoryInstanceMap.get(groupName + "@|@" + listenerName);
        }
        else
        {
            instance = new NotificationSchedulerFactory(groupName, listenerName);
            factoryInstanceMap.put(groupName + "@|@" + listenerName, instance);
        }
        return instance;
    }


    /**
     * Schedules the event based on event identifier, cron text, start date, end date and
     * event processing class.
     * 
     * @param eventIdentifier the event identifier
     * @param cronText the cron text
     * @param startDate the start date
     * @param endDate the end date
     * @param eventProcessingClass the event processing class
     * @throws SchedulerException the scheduler exception
     */
    public void scheduleEvent(String eventIdentifier, String cronText, Date startDate, Date endDate, String eventProcessingClass)
            throws SchedulerException
    {
        Trigger trigger = TriggerFactoryUtil.createTrigger(UUID.randomUUID().toString(), this.GROUPNAME, startDate, endDate, cronText);
        Message message = new Message();
        message.put("EventId", eventIdentifier);
        message.put("EventProcessingClass", eventProcessingClass);
        _schedulerEngineHelper.schedule(trigger, StorageType.PERSISTED, "Sample description for event job: " + eventIdentifier, DESTINATION_NAME,
                message, EXCEPTIONS_MAX_SIZE);
    }


    /**
     * Schedules the event based on event identifier, cron text and event processing
     * class.
     * 
     * @param eventIdentifier the event identifier
     * @param cronText the cron text
     * @param eventProcessingClass the event processing class
     * @throws SchedulerException the scheduler exception
     */
    public void scheduleEvent(String eventIdentifier, String cronText, String eventProcessingClass) throws SchedulerException
    {
        scheduleEvent(eventIdentifier, cronText, new Date(), DateUtils.addYears(new Date(), 40), eventProcessingClass);
    }


    /**
     * Returns the scheduled events.
     * 
     * @return the scheduled events
     */
    public List<SchedulerRequestNotification> getScheduledEvents()
    {
        try
        {
            List<SchedulerRequestNotification> list = new ArrayList<SchedulerRequestNotification>();
            List<SchedulerResponse> scheduledJobs = _schedulerEngineHelper.getScheduledJobs(GROUPNAME, StorageType.PERSISTED);
            for (SchedulerResponse request : scheduledJobs)
            {
                list.add(SchedulerRequestNotification.createSchedulerRequest(request, _schedulerEngineHelper));
            }
            return list;
        }
        catch (Exception ex)
        {
            return new ArrayList<SchedulerRequestNotification>();
        }
    }


    /**
     * Returns the column name.
     * 
     * @param column the column
     * @return the column name
     */
    protected String getColumnName(String column)
    {
        if (column.startsWith("primaryKey."))
        {
            return column.replace("primaryKey.", "");
        }
        return column;
    }


    /**
     * Removes the scheduled job based on job name.
     * 
     * @param jobName the job name
     */
    public void removeScheduledJob(String jobName)
    {
        try
        {
            _schedulerEngineHelper.unschedule(jobName, GROUPNAME, StorageType.PERSISTED);
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Removes the scheduled job based on identifier and event processing class.
     * 
     * @param identifier the identifier
     * @param eventProcessingClass the event processing class
     */
    public void removeScheduledJob(String identifier, String eventProcessingClass)
    {
        try
        {
            List<SchedulerRequestNotification> scheduledEvents = getScheduledEvents();
            for (SchedulerRequestNotification event : scheduledEvents)
            {
                JSONObject messageBody = JSONFactoryUtil.createJSONObject(event.getMessageBody());
                String eventIdentifier = messageBody.getString("EventId");
                String eventProcessingClassEvent = messageBody.getString("EventProcessingClass");
                if (eventProcessingClassEvent.equalsIgnoreCase(eventProcessingClass) && eventIdentifier.equalsIgnoreCase(identifier))
                {
                    removeScheduledJob(event.getJobName());
                }
            }
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Pauses the job name.
     * 
     * @param jobName the job name
     */
    public void pause(String jobName)
    {
        try
        {
            _schedulerEngineHelper.pause(jobName, GROUPNAME, StorageType.PERSISTED);
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Resumes the job name.
     * 
     * @param jobName the job name
     */
    public void resume(String jobName)
    {
        try
        {
            _schedulerEngineHelper.resume(jobName, GROUPNAME, StorageType.PERSISTED);
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Returns the state of job name.
     * 
     * @param jobName the job name
     * @return the state
     */
    public String getState(String jobName)
    {
        try
        {
            TriggerState jobState = _schedulerEngineHelper.getJobState(jobName, GROUPNAME, StorageType.PERSISTED);
            return jobState.toString();
        }
        catch (Exception e)
        {
            log.error(e);
        }
        return "Failed to retrive";
    }


    /**
     * Triggers the job name.
     * 
     * @param jobName the job name
     */
    public void trigger(String jobName)
    {
        try
        {
            // TODO:
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }

    @Reference
    private SchedulerEngineHelper _schedulerEngineHelper;
    //
    @Reference
    private TriggerFactory _triggerFactory;
}
