/*
 * Alepo Copyright
 */
package com.alepo.se.notification.hooks.startup;

import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.model.EventType;
import com.alepo.se.notification.processors.factory.NotificationMessageListener;
import com.alepo.se.notification.processors.impl.NotificationMain;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.EventTypeLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.MessageBusUtil;
import com.liferay.portal.kernel.messaging.ParallelDestination;
import com.liferay.portal.kernel.util.File;
import com.liferay.portal.util.FileImpl;
import com.liferay.portal.util.PropsUtil;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;

// TODO: Auto-generated Javadoc
/**
 * The class NotificationDelayLoader is used to load the delayed notification
 * messages.
 */
public class NotificationDelayLoader extends Thread {

	/** The notinitialized. */
	private volatile static boolean notinitialized = true;
	/** The logger. */
	protected static final Log logger = LogFactoryUtil.getLog(NotificationDelayLoader.class);

	/**
	 * Sets the not initialized parameter.
	 * 
	 * @param notinitializedParameter the new notinitialized
	 */
	public static void setNotinitialized(boolean notinitializedParameter) {
		notinitialized = notinitializedParameter;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@Override
	public void run() {
		NotificationDelayLoader.initializeNotificationEngine();
	}

	/**
	 * Initializes the notification engine.
	 */
	@SuppressWarnings("rawtypes")
	private static void initializeNotificationEngine() {
		try {
			try {
				long min = 10;
				logger.info(
						"NotificationStartupEvents : waiting to extract modules and class loading for " + min + " min");
				Thread.sleep(10000l * min);
			} catch (Throwable e) {
				logger.error("waiting for extract time of war... failed");
			}
			try {
				if (!MessageBusUtil.hasMessageListener("NotificationMessageListener")) {
					logger.info("Registering MessageListener for Scheduler");
					// TODO: Compiler resolve
					com.liferay.portal.kernel.messaging.Destination destination = new ParallelDestination();
					// new ParallelDestination("NotificationMessageListener");
					//
					MessageBusUtil.addDestination(destination);
					MessageBusUtil.registerMessageListener("NotificationMessageListener",
							new NotificationMessageListener());
				}
			} catch (Exception e) {
				logger.info("Registering MessageListener for Scheduler failed");
				logger.error(e.getMessage(), e);
			}
			logger.info("Notification Startup called");
			// check if notification f/w is enabled ...
			boolean enabled = true;
			try {
				String isEnabled = PropsUtil.get("notification.enabled");
				if (isEnabled != null && !isEnabled.equals("")) {
					if (Boolean.parseBoolean(isEnabled)) {
						enabled = true;
					} else {
						enabled = false;
					}
				}
			} catch (Exception e) {
				logger.debug("Failed to get Notification Enable property from Notification.properties");
			}
			if (enabled && notinitialized) {
				NotificationMain.getInstance().initializeConsumers();
				logger.info("Notification Event processors started");
			} else {
				logger.info("Notification Event Processing is disabled by configuration");
			}
		} catch (Throwable e) {
			logger.info("Notification Startup failed");
			logger.error(e.getMessage(), e);
		}
		try {
			// check directory if events updated...
			File isUpdated = new FileImpl();
			// get Event Types
			java.io.File updateFolder = new java.io.File(
					System.getProperty("catalina.base") + "/webapps/notification-5.2.3.1/WEB-INF/sql/scripts/");
			java.io.File propertyFile = new java.io.File(updateFolder, "eventtypes.properties");
			java.io.File extPropertyFile = new java.io.File(updateFolder, "eventtypes-ext.properties");
			logger.debug("path is " + isUpdated.getAbsolutePath(updateFolder));
			boolean updateEventType = false;
			Properties prop = new Properties();
			FileInputStream inputStreamPropery = null;
			try {
				if (propertyFile.exists()) {
					inputStreamPropery = new FileInputStream(propertyFile);
					;
					prop.load(inputStreamPropery);
					updateEventType = true;
				}
			} catch (IOException ex) {
				logger.error(ex);
			} finally {
				if (inputStreamPropery != null) {
					inputStreamPropery.close();
				}
			}
			try {
				if (extPropertyFile.exists()) {
					inputStreamPropery = new FileInputStream(extPropertyFile);
					;
					prop.load(inputStreamPropery);
					updateEventType = true;
				}
			} catch (IOException ex) {
				logger.error(ex);
			} finally {
				if (inputStreamPropery != null) {
					inputStreamPropery.close();
				}
			}
			logger.info("Updating Event table ....");
			List<Event> events = EventLocalServiceUtil.getEvents(0, EventLocalServiceUtil.getEventsCount());
			for (Event event : events) {
				try {
					readFile(updateFolder, event, isUpdated);
					if (updateEventType) {
						String eventKey = event.getEventname().replace(" ", "_");
						if (prop.containsKey(eventKey)) {
							DynamicQuery query = DynamicQueryFactoryUtil.forClass(EventType.class)
									.add(PropertyFactoryUtil.forName("typename").eq(prop.get(eventKey)));
							List resultList = EventTypeLocalServiceUtil.dynamicQuery(query);
							if (!resultList.isEmpty()) {
								EventType eventType = (EventType) resultList.get(0);
								event.setEventtype(eventType.getEventtypeid());
							} else {
								logger.debug("Event type is empty for event name : " + eventKey);
							}
						}
					}
					EventLocalServiceUtil.updateEvent(event);
				} catch (SystemException sysExcp) {
					logger.debug(sysExcp.getMessage());
					logger.error(sysExcp);
				} catch (Exception excep) {
					logger.debug(excep.getMessage());
					logger.error(excep);
				}
			}
		} catch (IOException ex) {
			logger.debug(ex.getMessage());
			logger.error(ex);
		} catch (SystemException e) {
			logger.debug(e.getMessage());
			logger.error(e);
		}
		logger.debug("Delay Loading completed");
	}

	/**
	 * Reads the file.
	 *
	 * @param updateFolder the update folder
	 * @param event        the event
	 * @param isUpdated    the is updated
	 */
	private static void readFile(java.io.File updateFolder, Event event, File isUpdated) {
		setBeforeSc(updateFolder, event, isUpdated);
		setAfterSc(updateFolder, event, isUpdated);
	}

	/**
	 * Sets the after sc.
	 *
	 * @param updateFolder the update folder
	 * @param event        the event
	 * @param isUpdated    the is updated
	 */
	private static void setBeforeSc(java.io.File updateFolder, Event event, File isUpdated) {
		BufferedReader reader = null;
		try {
			java.io.File eventFilebf = new java.io.File(updateFolder,
					event.getEventname().replace(" ", "_") + "_beforesc.txt");
			if (isUpdated.exists(eventFilebf)) {
				reader = new BufferedReader(
						new InputStreamReader(new FileInputStream(eventFilebf), Charset.defaultCharset()));
				StringBuilder builder = new StringBuilder();
				String c = null;
				while ((c = reader.readLine()) != null) {
					builder.append(c).append("\n");
				}
				if (StringUtils.isEmpty(event.getBeforesc())) {
					logger.trace("event " + event.getEventname() + " is updated with beforesc \n\r" + builder);
					event.setBeforesc(builder.toString());
				} else {
					logger.trace("event " + event.getEventname() + " is already updated with beforesc");
				}
			} else {
				logger.debug("event beforesc file not present " + isUpdated.getAbsolutePath(eventFilebf));
			}
		} catch (Exception exception) {
			logger.debug(exception);
		} finally {
			closeReader(reader);
		}
	}

	/**
	 * Sets the before sc.
	 *
	 * @param updateFolder the update folder
	 * @param event        the event
	 * @param isUpdated    the is updated
	 */
	private static void setAfterSc(java.io.File updateFolder, Event event, File isUpdated) {
		BufferedReader reader = null;
		try {
			java.io.File eventFileaf = new java.io.File(updateFolder,
					event.getEventname().replace(" ", "_") + "_aftersc.txt");
			if (isUpdated.exists(eventFileaf)) {
				reader = new BufferedReader(
						new InputStreamReader(new FileInputStream(eventFileaf), Charset.defaultCharset()));
				StringBuilder builder = new StringBuilder();
				String c = null;
				while ((c = reader.readLine()) != null) {
					builder.append(c + "\n");
				}
				if (StringUtils.isEmpty(event.getAftersc())) {
					logger.trace("event " + event.getEventname() + " is updated with aftersc \n\r" + builder);
					event.setAftersc(builder.toString());
				} else {
					logger.trace("event " + event.getEventname() + " is already updated with aftersc");
				}
			} else {
				logger.debug("event aftersc file not present " + isUpdated.getAbsolutePath(eventFileaf));
			}
		} catch (Exception exception) {
			logger.debug(exception);
		} finally {
			closeReader(reader);
		}
	}

	/**
	 * Closes the reader.
	 *
	 * @param reader the reader
	 */
	private static void closeReader(BufferedReader reader) {
		if (reader != null) {
			try {
				reader.close();
			} catch (IOException e) {
				logger.error(e);
			}
		}
	}
}
