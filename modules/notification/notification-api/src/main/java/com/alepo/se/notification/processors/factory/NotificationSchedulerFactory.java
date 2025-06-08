package com.alepo.se.notification.processors.factory;

import com.alepo.notification.processors.vo.SchedulerRequestNotification;
import com.alepo.se.utils.constants.CronExpressionExt;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.scheduler.SchedulerEngineHelperUtil;
import com.liferay.portal.kernel.scheduler.SchedulerException;
import com.liferay.portal.kernel.scheduler.StorageType;
import com.liferay.portal.kernel.scheduler.Trigger;
import com.liferay.portal.kernel.scheduler.TriggerFactoryUtil;
import com.liferay.portal.kernel.scheduler.TriggerState;
import com.liferay.portal.kernel.scheduler.messaging.SchedulerResponse;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.lang.time.DateUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides a factory for creating and managing singleton instances of
 * NotificationSchedulerFactory. It ensures that only one instance of the factory is
 * created per group and listener name combination.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, service = NotificationSchedulerFactory.class)
public final class NotificationSchedulerFactory
{

    private String GROUPNAME;
    private static final int EXCEPTIONS_MAX_SIZE = 10;
    private static final String DESTINATION_NAME = "NotificationMessageListener";
    private static Log log = LogFactoryUtil.getLog(NotificationSchedulerFactory.class);
    /**
     * A map to hold instances of NotificationSchedulerFactory, keyed by a combination of
     * group and listener names. It is initialized to hold up to two instances to manage
     * singleton instances for different configurations.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, NotificationSchedulerFactory> factoryInstanceMap = new HashMap<String, NotificationSchedulerFactory>(2);


    /**
     * Constructs a new default NotificationSchedulerFactory. This constructor is public
     * to allow instantiation with default parameters.
     *
     * @AIGeneratedComment.
     */
    public NotificationSchedulerFactory()
    {
    }


    /**
     * Constructs a new NotificationSchedulerFactory with the specified group and listener
     * names. This constructor is private to enforce the singleton pattern through the
     * getInstance methods.
     *
     * @param groupName The name of the group for which the factory is created.
     * @param listenerName The name of the listener for the factory.
     *
     * @AIGeneratedComment.
     */
    private NotificationSchedulerFactory(String groupName, String listenerName)
    {
        this.GROUPNAME = groupName;
    }


    /**
     * Retrieves the default singleton instance of NotificationSchedulerFactory. If no
     * instance has been created yet, this method will create a new one with default
     * parameters.
     *
     * @return The default NotificationSchedulerFactory instance.
     *
     * @AIGeneratedComment.
     */
    public static NotificationSchedulerFactory getInstance()
    {
        return getInstance("Notification", "NotificationMessageListener");
    }


    /**
     * Retrieves the singleton instance of NotificationSchedulerFactory for the specified
     * group and listener names. If an instance does not already exist, a new one is
     * created and returned.
     *
     * @param groupName The name of the group for which the factory is to be retrieved.
     * @param listenerName The name of the listener for the factory.
     * @return The NotificationSchedulerFactory instance corresponding to the given group
     *         and listener names.
     *
     * @AIGeneratedComment.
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
     * Schedules a new event with an option to trigger immediately using the provided
     * identifier, cron expression, start date, end date, event processing class, and an
     * immediate trigger flag.
     *
     * @param eventIdentifier The unique identifier for the event to be scheduled.
     * @param cronText The cron expression defining the event's schedule.
     * @param startDate The date and time when the event becomes active.
     * @param endDate The date and time when the event becomes inactive.
     * @param eventProcessingClass The fully qualified name of the class that handles the
     *            event processing.
     * @param triggerNow A boolean flag indicating whether the event should be triggered
     *            immediately upon scheduling.
     *
     * @AIGeneratedComment.
     */
    public void scheduleEvent(String eventIdentifier, String cronText, Date startDate, Date endDate, String eventProcessingClass, boolean triggerNow)
            throws SchedulerException
    {
        Trigger trigger = TriggerFactoryUtil.createTrigger(UUID.randomUUID().toString(), this.GROUPNAME, startDate, endDate, cronText);
        Message message = new Message();
        message.put("EventId", eventIdentifier);
        message.put("EventProcessingClass", eventProcessingClass);
        message.put("cronText", cronText);
        message.put("TriggerNow", triggerNow);
        SchedulerEngineHelperUtil.schedule(trigger, StorageType.PERSISTED, "Sample description for event job: " + eventIdentifier, DESTINATION_NAME,
                message, EXCEPTIONS_MAX_SIZE);
    }


    /**
     * Schedules a new event with a specific time frame using the provided identifier,
     * cron expression, start date, end date, and event processing class.
     *
     * @param eventIdentifier The unique identifier for the event to be scheduled.
     * @param cronText The cron expression defining the event's schedule.
     * @param startDate The date and time when the event becomes active.
     * @param endDate The date and time when the event becomes inactive.
     * @param eventProcessingClass The fully qualified name of the class that handles the
     *            event processing.
     *
     * @AIGeneratedComment.
     */
    public void scheduleEvent(String eventIdentifier, String cronText, Date startDate, Date endDate, String eventProcessingClass)
            throws SchedulerException
    {
        scheduleEvent(eventIdentifier, cronText, startDate, endDate, eventProcessingClass, false);
    }


    /**
     * Schedules a new event using the provided identifier, cron expression, and event
     * processing class. Throws a SchedulerException if the scheduling fails.
     *
     * @param eventIdentifier The unique identifier for the event to be scheduled.
     * @param cronText The cron expression defining the event's schedule.
     * @param eventProcessingClass The fully qualified name of the class that handles the
     *            event processing.
     * @throws SchedulerException if there is an error during the scheduling process.
     *
     * @AIGeneratedComment.
     */
    public void scheduleEvent(String eventIdentifier, String cronText, String eventProcessingClass) throws SchedulerException
    {
        scheduleEvent(eventIdentifier, cronText, AjaxHelper.getCurrentDateTime(), DateUtils.addYears(AjaxHelper.getCurrentDateTime(), 40), eventProcessingClass);
    }


    /**
     * Fetches a list of all scheduled events in the form of SchedulerRequestNotification
     * objects.
     *
     * @return A List of SchedulerRequestNotification objects representing all the
     *         scheduled events.
     *
     * @AIGeneratedComment.
     */
    public List<SchedulerRequestNotification> getScheduledEvents()
    {
        try
        {
            List<SchedulerRequestNotification> list = new ArrayList<SchedulerRequestNotification>();
            List<SchedulerResponse> scheduledJobs = SchedulerEngineHelperUtil.getScheduledJobs(GROUPNAME, StorageType.PERSISTED);
            for (SchedulerResponse request : scheduledJobs)
            {
                list.add(SchedulerRequestNotification.createSchedulerRequest(request));
            }
            return list;
        }
        catch (Exception ex)
        {
            return new ArrayList<SchedulerRequestNotification>();
        }
    }


    /**
     * Retrieves the column name from the database schema based on the provided column
     * identifier.
     *
     * @param column The identifier of the column whose name is to be retrieved.
     * @return The name of the column as a String.
     *
     * @AIGeneratedComment.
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
     * Removes a scheduled job from the system using its job name.
     *
     * @param jobName The name of the job to be removed.
     *
     * @AIGeneratedComment.
     */
    public void removeScheduledJob(String jobName)
    {
        try
        {
            SchedulerEngineHelperUtil.delete(jobName, GROUPNAME, StorageType.PERSISTED);
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Removes a scheduled job from the system using its identifier and the associated
     * event processing class.
     *
     * @param identifier The unique identifier of the job to be removed.
     * @param eventProcessingClass The fully qualified name of the event processing class
     *            associated with the job.
     *
     * @AIGeneratedComment.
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
     * Pauses the execution of the job identified by jobName.
     *
     * @param jobName The name of the job to be paused.
     *
     * @AIGeneratedComment.
     */
    public void pause(String jobName)
    {
        try
        {
            SchedulerEngineHelperUtil.pause(jobName, GROUPNAME, StorageType.PERSISTED);
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Resumes the execution of a paused job identified by jobName.
     *
     * @param jobName The name of the job to be resumed.
     *
     * @AIGeneratedComment.
     */
    public void resume(String jobName)
    {
        try
        {
            SchedulerEngineHelperUtil.resume(jobName, GROUPNAME, StorageType.PERSISTED);
        }
        catch (Exception e)
        {
            log.error(e);
        }
    }


    /**
     * Retrieves the current state of the job identified by jobName.
     *
     * @param jobName The name of the job whose state is to be retrieved.
     * @return The state of the specified job as a String.
     *
     * @AIGeneratedComment.
     */
    public String getState(String jobName)
    {
        try
        {
            TriggerState jobState = SchedulerEngineHelperUtil.getJobState(jobName, GROUPNAME, StorageType.PERSISTED);
            return jobState.toString();
        }
        catch (Exception e)
        {
            log.error(e);
        }
        return "Failed to retrive";
    }


    /**
     * Calculates the next execution date for a job based on the given CRON pattern
     * starting from a base date. This method uses the CRON pattern to determine the
     * subsequent time the job should run.
     *
     * @param cronPattern The CRON pattern defining the frequency of job execution.
     * @param baseDate The date from which to calculate the next execution time.
     * @return The next execution date calculated from the base date using the CRON
     *         pattern.
     * @throws ParseException if the CRON pattern is invalid or cannot be parsed.
     *
     * @AIGeneratedComment.
     */
    public Date calculateNextExecutionDate(String cronPattern, Date baseDate) throws ParseException
    {
        CronExpressionExt cronExpression = new CronExpressionExt(cronPattern);
        Date nextExecutionDate = cronExpression.getNextValidTimeAfter(baseDate);
        log.debug("Calculated next execution date: " + nextExecutionDate + " for cron pattern: " + cronPattern);
        return nextExecutionDate;
    }
}
