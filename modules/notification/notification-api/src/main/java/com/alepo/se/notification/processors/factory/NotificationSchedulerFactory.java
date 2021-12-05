/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.factory;

import com.alepo.se.notification.processors.pojo.SchedulerRequestNotification;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.scheduler.SchedulerEngine;
import com.liferay.portal.kernel.scheduler.SchedulerException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.time.DateUtils;

// TODO: Auto-generated Javadoc
/**
 * The class NotificationSchedulerFactory acts as a factory for creating
 * notification scheduler objects.
 */
public final class NotificationSchedulerFactory {

	/** The groupname. */
	private final String GROUPNAME;
	/** The listenername. */
	private final String LISTENERNAME;
	/** The engine. */
	private static SchedulerEngine engine;
	/** The log. */
	private static Log log = LogFactoryUtil.getLog(NotificationSchedulerFactory.class);
	/** The factory instance map. */
	private static Map<String, NotificationSchedulerFactory> factoryInstanceMap = new HashMap<String, NotificationSchedulerFactory>(
			2);

	/**
	 * Instantiates a new notification scheduler factory.
	 * 
	 * @param groupName    the group name
	 * @param listenerName the listener name
	 */
	private NotificationSchedulerFactory(String groupName, String listenerName) {
		// TODO: Compiler resolve
		// setEngine((QuartzSchedulerEngineImpl) PortalBeanLocatorUtil.getBeanLocator()
		// .locate("com.liferay.portal.kernel.scheduler.SchedulerEngine"));
		this.GROUPNAME = groupName;
		this.LISTENERNAME = listenerName;
	}

	/**
	 * Returns the single instance of notification scheduler factory.
	 * 
	 * @return single instance of NotificationSchedulerFactory
	 */
	public static NotificationSchedulerFactory getInstance() {
		return getInstance("Notification", "NotificationMessageListener");
	}

	/**
	 * Returns the single instance of notification scheduler factory based on group
	 * name and listener name.
	 * 
	 * @param groupName    the group name
	 * @param listenerName the listener name
	 * @return single instance of NotificationSchedulerFactory
	 */
	public static NotificationSchedulerFactory getInstance(String groupName, String listenerName) {
		NotificationSchedulerFactory instance;
		if (factoryInstanceMap.containsKey(groupName + "@|@" + listenerName)) {
			instance = factoryInstanceMap.get(groupName + "@|@" + listenerName);
		} else {
			instance = new NotificationSchedulerFactory(groupName, listenerName);
			factoryInstanceMap.put(groupName + "@|@" + listenerName, instance);
		}
		return instance;
	}

	/**
	 * Schedules the event based on event identifier, cron text, start date, end
	 * date and event processing class.
	 * 
	 * @param eventIdentifier      the event identifier
	 * @param cronText             the cron text
	 * @param startDate            the start date
	 * @param endDate              the end date
	 * @param eventProcessingClass the event processing class
	 * @throws SchedulerException the scheduler exception
	 */
	public void scheduleEvent(String eventIdentifier, String cronText, Date startDate, Date endDate,
			String eventProcessingClass) throws SchedulerException {
		JSONObject obj = JSONFactoryUtil.createJSONObject();
		obj.put("EventId", eventIdentifier);
		obj.put("EventProcessingClass", eventProcessingClass);
		// engine.schedule("Notification","0 0/1 * * * ?",new
		// Date(),null,"Test Scheduler","NotificationMessageListener",obj.toString());
		//
		// TODO: Compilation fix
		// getEngine().schedule(GROUPNAME, cronText, startDate, endDate,
		// eventIdentifier, LISTENERNAME, obj.toString());
	}

	/**
	 * Schedules the event based on event identifier, cron text and event processing
	 * class.
	 * 
	 * @param eventIdentifier      the event identifier
	 * @param cronText             the cron text
	 * @param eventProcessingClass the event processing class
	 * @throws SchedulerException the scheduler exception
	 */
	public void scheduleEvent(String eventIdentifier, String cronText, String eventProcessingClass)
			throws SchedulerException {
		scheduleEvent(eventIdentifier, cronText, new Date(), DateUtils.addYears(new Date(), 40), eventProcessingClass);
	}

	/**
	 * Returns the scheduled events.
	 * 
	 * @return the scheduled events
	 */
	public List<SchedulerRequestNotification> getScheduledEvents() {
		try {
			List<SchedulerRequestNotification> list = new ArrayList<SchedulerRequestNotification>();
			// TODO: Compilation fix
			/*
			 * List<SchedulerRequest> scheduledJobs =
			 * getEngine().getScheduledJobs(GROUPNAME); for (SchedulerRequest request :
			 * scheduledJobs) {
			 * list.add(SchedulerRequestNotification.createSchedulerRequest(request)); }
			 */
			return list;
		} catch (Exception ex) {
			return new ArrayList<SchedulerRequestNotification>();
		}
	}

	/**
	 * Returns the column name.
	 * 
	 * @param column the column
	 * @return the column name
	 */
	protected String getColumnName(String column) {
		if (column.startsWith("primaryKey.")) {
			return column.replace("primaryKey.", "");
		}
		return column;
	}

	/**
	 * Removes the scheduled job based on job name.
	 * 
	 * @param jobName the job name
	 */
	public void removeScheduledJob(String jobName) {
		try {
			// TODO: Compilation Fix
			// getEngine().unschedule(jobName, GROUPNAME);
		} catch (Exception e) {
			log.error(e);
		}
	}

	/**
	 * Removes the scheduled job based on identifier and event processing class.
	 * 
	 * @param identifier           the identifier
	 * @param eventProcessingClass the event processing class
	 */
	public void removeScheduledJob(String identifier, String eventProcessingClass) {
		try {
			List<SchedulerRequestNotification> scheduledEvents = getScheduledEvents();
			for (SchedulerRequestNotification event : scheduledEvents) {
				JSONObject messageBody = JSONFactoryUtil.createJSONObject(event.getMessageBody());
				String eventIdentifier = messageBody.getString("EventId");
				String eventProcessingClassEvent = messageBody.getString("EventProcessingClass");
				if (eventProcessingClassEvent.equalsIgnoreCase(eventProcessingClass)
						&& eventIdentifier.equalsIgnoreCase(identifier)) {
					removeScheduledJob(event.getJobName());
				}
			}
		} catch (Exception e) {
			log.error(e);
		}
	}

	/**
	 * Pauses the job name.
	 * 
	 * @param jobName the job name
	 */
	public void pause(String jobName) {
		try {
			// TODO: Compilation Fix
			// getEngine().pause(jobName, GROUPNAME);
		} catch (Exception e) {
			log.error(e);
		}
	}

	/**
	 * Resumes the job name.
	 * 
	 * @param jobName the job name
	 */
	public void resume(String jobName) {
		try {
			// TODO: Compilation Fix
			// getEngine().resume(jobName, GROUPNAME);
		} catch (Exception e) {
			log.error(e);
		}
	}

	/**
	 * Returns the state of job name.
	 * 
	 * @param jobName the job name
	 * @return the state
	 */
	public String getState(String jobName) {
		try {
			// TODO: Compilation Fix
			return "";// getEngine().getState(jobName, GROUPNAME);
		} catch (Exception e) {
			log.error(e);
		}
		return "Failed to retrive";
	}

	/**
	 * Returns the cluster state.
	 * 
	 * @return the cluster state
	 */
	public String getClusterState() {
		// TODO: Compilation Fix
		return "";// getEngine().getClusterNodeActiveStatus();
	}

	/**
	 * Sets the scheduler engine.
	 * 
	 * @param engine the new engine
	 */
	private static void setEngine(SchedulerEngine engine) {
		NotificationSchedulerFactory.engine = engine;
	}

	/**
	 * Returns the scheduler engine.
	 * 
	 * @return the engine
	 */
	private static SchedulerEngine getEngine() {
		return engine;
	}

	/**
	 * Triggers the job name.
	 * 
	 * @param jobName the job name
	 */
	public void trigger(String jobName) {
		try {
			// TODO: Compiler fix
			// getEngine().trigger(jobName, GROUPNAME);
		} catch (Exception e) {
			log.error(e);
		}
	}
}
