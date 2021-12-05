/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.pojo;

import com.alepo.se.notification.processors.factory.NotificationSchedulerFactory;
import com.liferay.portal.kernel.util.DateUtil;

import java.util.Date;

// TODO: Auto-generated Javadoc
/**
 * The class SchedulerRequestNotification extends a scheduler request class to
 * manage the notification requests for the subscriber.
 */
//TODO: compilation resolution
@SuppressWarnings("serial")
public class SchedulerRequestNotification  {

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
	/** The cluster node active. */
	private String clusterNodeActive;

	/**
	 * Instantiates a new scheduler request notification.
	 * 
	 * @param superObj the super obj
	 */
	public SchedulerRequestNotification(SchedulerRequestNotification superObj) {
		command = superObj.getCommand();
		jobName = superObj.getJobName();
		groupName = superObj.getGroupName();
		cronText = superObj.getCronText();
		startDate = superObj.getStartDate();
		endDate = superObj.getEndDate();
		description = superObj.getDescription();
		destination = superObj.getDestination();
		messageBody = superObj.getMessageBody();
		//lastFireDate = superObj.getPreviousFireTime();
		//nextFireDate = superObj.getNextFireTime();
		state = NotificationSchedulerFactory.getInstance().getState(jobName);
		setClusterNodeActive(NotificationSchedulerFactory.getInstance().getClusterState());
	}

	/**
	 * Creates the scheduler request.
	 *
	 * @param superObj the super obj
	 * @return the scheduler request notification
	 */
	public static SchedulerRequestNotification createSchedulerRequest(SchedulerRequestNotification superObj) {
		return new SchedulerRequestNotification(superObj);
	}

	/**
	 * Returns the last fire date.
	 * 
	 * @return the last fire date
	 */
	public Date getLastFireDate() {
		/**
		 * Returning the copy of the date object as it exposes the internal
		 * representation of the date object. Raised By FindBug
		 */
		if (lastFireDate == null) {
			return null;
		}
		Date lastFireDate2 = DateUtil.newDate();
		lastFireDate2.setTime(lastFireDate.getTime());
		return lastFireDate2;
	}

	/**
	 * Sets the last fire date.
	 * 
	 * @param lastFireDate the new last fire date
	 */
	public void setLastFireDate(Date lastFireDate) {
		Date lastFireDate2 = DateUtil.newDate();
		lastFireDate2.setTime(lastFireDate.getTime());
		this.lastFireDate = lastFireDate2;
	}

	/**
	 * Returns the next fire date.
	 * 
	 * @return the next fire date
	 */
	public Date getNextFireDate() {
		if (nextFireDate == null) {
			return null;
		}
		Date lastFireDate2 = DateUtil.newDate();
		lastFireDate2.setTime(nextFireDate.getTime());
		return lastFireDate2;
	}

	/**
	 * Sets the next fire date.
	 * 
	 * @param nextFireDate the new next fire date
	 */
	public void setNextFireDate(Date nextFireDate) {
		Date nextFireDate2 = DateUtil.newDate();
		nextFireDate2.setTime(nextFireDate.getTime());
		this.nextFireDate = nextFireDate2;
	}

	/*
	 * Returns the command.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getCommand()
	 */
	public String getCommand() {
		return command;
	}

	/*
	 * Sets the command.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setCommand(
	 * java. lang.String)
	 */
	public void setCommand(String command) {
		this.command = command;
	}

	/*
	 * Returns the job name.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getJobName()
	 */
	public String getJobName() {
		return jobName;
	}

	/*
	 * Sets the job name.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setJobName(
	 * java. lang.String)
	 */
	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	/*
	 * Returns the group name.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getGroupName()
	 */
	public String getGroupName() {
		return groupName;
	}

	/*
	 * Sets the group name.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setGroupName(
	 * java .lang.String)
	 */
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	/*
	 * Returns the cron text.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getCronText()
	 */
	public String getCronText() {
		return cronText;
	}

	/*
	 * Sets the cron text.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setCronText(
	 * java .lang.String)
	 */
	public void setCronText(String cronText) {
		this.cronText = cronText;
	}

	/*
	 * Returns the start date.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getStartDate()
	 */
	public Date getStartDate() {
		if (startDate == null) {
			return null;
		}
		Date startDate2 = DateUtil.newDate();
		startDate2.setTime(startDate.getTime());
		return startDate2;
	}

	/*
	 * Sets the start date.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setStartDate(
	 * java .util.Date)
	 */
	public void setStartDate(Date startDate) {
		Date startDate2 = DateUtil.newDate();
		startDate2.setTime(startDate.getTime());
		this.startDate = startDate2;
	}

	/*
	 * Returns the end date.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getEndDate()
	 */
	public Date getEndDate() {
		if (endDate == null) {
			return null;
		}
		Date endDate2 = DateUtil.newDate();
		endDate2.setTime(endDate.getTime());
		return endDate2;
	}

	/*
	 * Sets the end date.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setEndDate(
	 * java. util.Date)
	 */
	public void setEndDate(Date endDate) {
		Date endDate2 = DateUtil.newDate();
		endDate2.setTime(endDate.getTime());
		this.endDate = endDate2;
	}

	/*
	 * Returns the description.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getDescription
	 * ()
	 */
	public String getDescription() {
		return description;
	}

	/*
	 * Sets the description.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setDescription
	 * (java .lang.String)
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/*
	 * Returns the destination.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getDestination
	 * ()
	 */
	public String getDestination() {
		return destination;
	}

	/*
	 * Sets the destination.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setDestination
	 * (java .lang.String)
	 */
	public void setDestination(String destination) {
		this.destination = destination;
	}

	/*
	 * Returns the message body.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#getMessageBody
	 * ()
	 */
	public String getMessageBody() {
		return messageBody;
	}

	/*
	 * Sets the message body.
	 * 
	 * @see
	 * com.liferay.portal.kernel.scheduler.messaging.SchedulerRequest#setMessageBody
	 * (java .lang.String)
	 */
	public void setMessageBody(String messageBody) {
		this.messageBody = messageBody;
	}

	/**
	 * Sets the state.
	 * 
	 * @param state the new state
	 */
	public void setState(String state) {
		this.state = state;
	}

	/**
	 * Returns the state.
	 * 
	 * @return the state
	 */
	public String getState() {
		return state;
	}

	/**
	 * Sets the cluster node as active.
	 * 
	 * @param clusterNodeActive the new cluster node active
	 */
	private void setClusterNodeActive(String clusterNodeActive) {
		this.clusterNodeActive = clusterNodeActive;
	}

	/**
	 * Returns the active cluster node.
	 * 
	 * @return the cluster node active
	 */
	public String getClusterNodeActive() {
		return clusterNodeActive;
	}
}
