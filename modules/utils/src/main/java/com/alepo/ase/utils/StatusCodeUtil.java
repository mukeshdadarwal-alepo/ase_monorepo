/*
 * Alepo Copyright
 */
package com.alepo.ase.utils;

import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.File;
import java.util.Locale;
import java.util.NoSuchElementException;
//TODO:
//import org.apache.commons.configuration.HierarchicalINIConfiguration;
//import org.apache.commons.configuration.reloading.FileChangedReloadingStrategy;
import org.apache.commons.lang.StringUtils;

// TODO: Auto-generated Javadoc
/**
 * The class StatusCodeUtil represents the status of a request.
 */
public final class StatusCodeUtil {

	/** The Constant SEPARATOR. */
	private static final String SEPARATOR = "\n--------------------------------------------------------------------------";
	/** The logger. */
	private static Log logger = LogFactoryUtil.getLog(StatusCodeUtil.class);
	/** The config. */
	// private HierarchicalINIConfiguration config;

	/**
	 * Instantiates a new status code util.
	 */
	private StatusCodeUtil() {
		try {
			String fileName = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + "ROOT"
					+ File.separator + "WEB-INF" + File.separator + "classes" + File.separator + "resources"
					+ File.separator + "Error_Messages.properties";
			// setConfig(new HierarchicalINIConfiguration(fileName));
			// getConfig().setReloadingStrategy(new FileChangedReloadingStrategy());
		} catch (Exception ex) {
			logger.error("Error occurred while loading status message" + ex);
		}
	}

	/**
	 * The Class StatusCodeUtilSingletonHelper.
	 */
	private static class StatusCodeUtilSingletonHelper {

		/** The Constant INSTANCE. */
		private static final StatusCodeUtil INSTANCE = new StatusCodeUtil();
	}

	/**
	 * Gets the single instance of status code util.
	 * 
	 * @return single instance of StatusCodeUtil
	 */
	public static StatusCodeUtil getInstance() {
		return StatusCodeUtilSingletonHelper.INSTANCE;
	}

	/**
	 * Gets the configuration.
	 * 
	 * @return the config
	 */
	/*
	 * public HierarchicalINIConfiguration getConfig() { return config; }
	 * 
	 * 
	 *//**
		 * Sets the configuration.
		 * 
		 * @param config the new config
		 *//*
			 * public void setConfig(HierarchicalINIConfiguration config) { this.config =
			 * config; }
			 */

	/**
	 * Returns the status code and message.
	 * 
	 * @param operation the operation
	 * @param statusKey the status key
	 * @param args      the args
	 * @return the status code and message
	 * @throws NoSuchElementException the no such element exception
	 */
	public Status getStatusCodeAndMessage(String operation, String statusKey, String... args) {
		Status status = new Status();
		Long statusCode = getStatusCode(operation, statusKey);
		String statusMessage = "";
		statusMessage = createStatusMessage(operation, statusKey, args);
		status.setStatusKey(statusKey);
		status.setStatusCode(statusCode);
		status.setStatusMessage(statusMessage);
		return status;
	}

	/**
	 * Gets the status code.
	 *
	 * @param operation the operation
	 * @param statusKey the status key
	 * @return the status code
	 */
	public Long getStatusCode(String operation, String statusKey) {
		Long statusCode = null;
		try {
			// HierarchicalINIConfiguration config = getInstance().getConfig();
			String errorKey = getOperationStatusKey(operation, statusKey);
			// statusCode = config.getLong(errorKey);
		} catch (NoSuchElementException e) {
			try {
				StringBuilder buffer = new StringBuilder(200);
				buffer.append(SEPARATOR);
				buffer.append("\n Error code is missing for key :" + operation + "_" + statusKey);
				buffer.append(SEPARATOR);
				logger.warn(buffer.toString());
				statusCode = 0L;// config.getLong(statusKey);
			} catch (NoSuchElementException ex) {
				StringBuffer buffer = new StringBuffer(200);
				buffer.append(SEPARATOR);
				buffer.append("\n Please add error code for key : '" + operation + "_" + statusKey + "' or '"
						+ statusKey + "'");
				buffer.append(SEPARATOR);
				logger.error(buffer.toString());
				statusCode = 99999999L;
			}
		}
		return statusCode;
	}

	/**
	 * Creates the status message.
	 *
	 * @param operation the operation
	 * @param statusKey the status key
	 * @param args      the args
	 * @return the string
	 */
	private String createStatusMessage(String operation, String statusKey, String... args) {
		String statusMessage = "";
		Locale locale = CommonUtils.getUserLocale();
		String operationStatusKey = getOperationStatusKey(operation, statusKey);
		String languageKey = getOperationLanguageKey(operation, statusKey, operationStatusKey);
		statusMessage = getOperationMessage(locale, languageKey, statusKey, operationStatusKey);
		if (args != null) {
			statusMessage = replaceArguments(statusMessage, args);
		}
		return statusMessage;
	}

	/**
	 * Gets the operation message.
	 *
	 * @param locale             the locale
	 * @param languageKey        the language key
	 * @param statusKey          the status key
	 * @param operationStatusKey the operation status key
	 * @return the operation message
	 */
	private String getOperationMessage(Locale locale, String languageKey, String statusKey, String operationStatusKey) {
		String statusMessage = LanguageUtil.get(locale, languageKey);
		if (statusMessage.equalsIgnoreCase(operationStatusKey)) {
			statusMessage = LanguageUtil.get(locale, statusKey);
		}
		if (statusMessage.equalsIgnoreCase(statusKey)) {
			StringBuilder buffer = new StringBuilder(200);
			buffer.append(SEPARATOR);
			buffer.append("\n Language entry for '" + languageKey + "' and '" + statusKey
					+ "' key is missing, please add for either.");
			buffer.append(SEPARATOR);
			logger.warn(buffer.toString());
		}
		return statusMessage;
	}

	/**
	 * Gets the operation language key.
	 *
	 * @param operation          the operation
	 * @param statusKey          the status key
	 * @param operationStatusKey the operation status key
	 * @return the operation language key
	 */
	private String getOperationLanguageKey(String operation, String statusKey, String operationStatusKey) {
		if (StringUtils.isBlank(operation)) {
			return statusKey;
		} else {
			return operationStatusKey;
		}
	}

	/**
	 * Gets the operation status key.
	 *
	 * @param operation the operation
	 * @param statusKey the status key
	 * @return the operation status key
	 */
	private String getOperationStatusKey(String operation, String statusKey) {
		if (StringUtils.isBlank(operation)) {
			return statusKey;
		} else {
			return operation + "_" + statusKey;
		}
	}

	/**
	 * Replaces the arguments based on status message and arguments.
	 *
	 * @param statusMessage the status message
	 * @param args          the args
	 * @return the string
	 */
	private String replaceArguments(String statusMessage, String[] args) {
		String messageToReplace = statusMessage;
		for (int argIndex = 0; argIndex < args.length; argIndex++) {
			String arg = args[argIndex];
			messageToReplace = replaceArgeument(messageToReplace, arg, argIndex);
		}
		return messageToReplace;
	}

	/**
	 * Replaces the arguments based on message to be replaced, argument and argument
	 * index.
	 *
	 * @param messageToReplace the message to replace
	 * @param arg              the arg
	 * @param argIndex         the arg index
	 * @return the string
	 */
	private String replaceArgeument(String messageToReplace, String arg, int argIndex) {
		if (StringUtils.isEmpty(arg)) {
			return messageToReplace.replaceAll("\\[\\{\\d\\}\\]", "");
		} else {
			return messageToReplace.replaceAll("\\{[\\s]*" + argIndex + "[\\s]*\\}", arg);
		}
	}
}
