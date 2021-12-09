/*
 * Alepo Copyright
 */
package com.alepo.se.notification.hooks.startup;

import com.alepo.se.notification.model.Event;
import com.alepo.se.notification.processors.factory.NotificationMessageListener;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.Destination;
import com.liferay.portal.kernel.messaging.DestinationConfiguration;
import com.liferay.portal.kernel.messaging.DestinationFactoryUtil;
import com.liferay.portal.kernel.messaging.MessageBusUtil;
import com.liferay.portal.kernel.messaging.MessageListener;
import com.liferay.portal.kernel.util.File;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

import org.apache.commons.lang.StringUtils;

// TODO: Auto-generated Javadoc
/**
 * The class NotificationDelayLoader is used to load the delayed notification
 * messages.
 */
public class NotificationStartupHelper extends Thread {

	/** The notinitialized. */
	private volatile static boolean initialized = false;
	/** The logger. */
	protected static final Log _log = LogFactoryUtil.getLog(NotificationStartupHelper.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@Override
	public void run() {
		this.initializeNotificationEngine();
	}

	/**
	 * Initializes the notification engine.
	 */
	private void initializeNotificationEngine() {
		if (!initialized) {

		}
	}

	public static void registerListener() {
		try {
			String destinationName = NotificationMessageListener.class.getSimpleName();
			String className = NotificationMessageListener.class.getName();
			//
			DestinationConfiguration destinationConfig = DestinationConfiguration
					.createParallelDestinationConfiguration(destinationName);
			Destination parallelDestination = DestinationFactoryUtil.createDestination(destinationConfig);

			ClassLoader classLoader = NotificationMessageListener.class.getClassLoader();
			MessageListener messageListener = (MessageListener) classLoader.loadClass(className).newInstance();
			_log.info("messageListener :: " + messageListener);
			parallelDestination.register(messageListener);
			MessageBusUtil.addDestination(parallelDestination);
			// Create schedule job with cron expression.
			Destination destination = MessageBusUtil.getDestination(destinationName);
			_log.info("Listener registered successfully!" + destination.getName());
		} catch (Exception e) {
			_log.error("System failed to register listener!" + e.getLocalizedMessage());
			e.printStackTrace();
		}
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
					_log.trace("event " + event.getEventname() + " is updated with beforesc \n\r" + builder);
					event.setBeforesc(builder.toString());
				} else {
					_log.trace("event " + event.getEventname() + " is already updated with beforesc");
				}
			} else {
				_log.debug("event beforesc file not present " + isUpdated.getAbsolutePath(eventFilebf));
			}
		} catch (Exception exception) {
			_log.debug(exception);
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
					_log.trace("event " + event.getEventname() + " is updated with aftersc \n\r" + builder);
					event.setAftersc(builder.toString());
				} else {
					_log.trace("event " + event.getEventname() + " is already updated with aftersc");
				}
			} else {
				_log.debug("event aftersc file not present " + isUpdated.getAbsolutePath(eventFileaf));
			}
		} catch (Exception exception) {
			_log.debug(exception);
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
				_log.error(e);
			}
		}
	}
}
