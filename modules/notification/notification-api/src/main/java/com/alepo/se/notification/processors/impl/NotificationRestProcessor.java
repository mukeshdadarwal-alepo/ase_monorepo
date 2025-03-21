package com.alepo.se.notification.processors.impl;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.osgi.service.component.annotations.Component;

/**
 * NotificationRestProcessor is a workflow processor implementation that handles
 * notification trigger requests.
 * 
 * This class processes notification events by extracting relevant data from the
 * delegate context, constructing appropriate trigger requests, and invoking the
 * notification service to deliver notifications to recipients. It handles
 * various notification parameters including event names, recipients, and
 * additional contextual data.
 * 
 * The processor supports: - Mapping workflow event names to notification types
 * - Extracting recipient information in various formats (comma-separated
 * strings, JSON arrays) - Passing context parameters as notification data items
 * - Configuring notification delivery options (sync/async, priority,
 * time-to-live)
 *
 * @AIGeneratedComment.
 *
 * @author aditi.sardeshpande
 */
@Component(service = RequestProcessorAbstract.class)
public class NotificationRestProcessor extends RequestProcessorAbstract {
	String eventName_;
	private static final Log _log = LogFactoryUtil.getLog(NotificationRestProcessor.class);
	private static final Set<String> STANDARD_PARAMETERS = new HashSet<>(
			Arrays.asList("eventName", "isSync", "priority", "timeToLive"));
	private static final int DEFAULT_PRIORITY = 4;
	private static final long DEFAULT_TIME_TO_LIVE = 0;

	public NotificationRestProcessor(String configParam) throws Exception {
		super(configParam, false);
		eventName_ = configParam;
	}

	@Override
	protected DelegateResponse processRequest(DelegateContext context) {
		_log.info("Processing notification trigger request");
		DelegateResponse response = getNewResponseObject();
		String operationName = "notificationTrigger";
		try {
			// Get the event name from context
			String eventName = null;
			if (eventName_.contains("ctx.")) {
				eventName = GetterUtil.getString(String.valueOf(context.getValue(eventName_.replace("ctx.", ""), eventName_.replace("ctx.", ""))));
			} else {
				eventName = eventName_;
			}
			
			if (eventName == null || eventName.isEmpty()) {
				response.setStatusKey(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "eventName");
				return response;
			}    
			// Get the required parameters from context
			String notificationType = GetterUtil.getString(context.getValue("eventName"), eventName);
			_log.info("Processing notification trigger request eventName =" + notificationType);	
			// Extract any additional parameters for the notification
			Map<String, String> parameters = extractParameters(context);

			// Create and populate trigger request
			TriggerRequest triggerRequest = createTriggerRequest(notificationType, parameters);

			// Prepare the request array (the service accepts an array of requests)
			TriggerRequest[] requests = new TriggerRequest[1];
			requests[0] = triggerRequest;
			// Trigger the notification
			TriggerResponse[] triggerResponses = NotificationServiceUtil.trigger(requests);
			for (TriggerResponse responseObj : triggerResponses) {
				context.setValue("eventNo", responseObj.getEventNo());
				context.setValue("notificationId", responseObj.getNotificationId());
				context.setValue("statusCode", responseObj.getStatusCode());
				context.setValue("statusMessage", responseObj.getStatusMessage());
			}
			response.setStatusKey(operationName, BasicErrorCodes.KEY_SUCCESS);
		} catch (Exception e) {
			_log.error("Unexpected error processing notification request :" + e.getMessage());
			response.setStatusKey(operationName, BasicErrorCodes.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST);
		}
		return response;
	}

	/**
	 * Extracts additional parameters from the context
	 * 
	 * @param context The delegate context
	 * @return Map of parameter key-value pairs
	 */
	private Map<String, String> extractParameters(DelegateContext context) {
		Map<String, String> parameters = new HashMap<>();

		Boolean isSync = GetterUtil.getBoolean(context.getValue("isSync"));
		parameters.put("isSync", isSync.toString());
		// Also include any other parameters in the context that aren't standard
		// parameters
		Map<String, Object> allParams = context.getKeyparamMap();
		for (Map.Entry<String, Object> entry : allParams.entrySet()) {
			String key = entry.getKey();
			// Skip standard parameters
			if (!STANDARD_PARAMETERS.contains(key)) {
				parameters.put(key, String.valueOf(entry.getValue()));
			}
		}
		return parameters;
	}

	/**
	 * Creates a TriggerRequest object from the extracted parameters
	 * 
	 * @param notificationType The type of notification
	 * @param parameters       Additional parameters
	 * @return Populated TriggerRequest object
	 */
	private TriggerRequest createTriggerRequest(String eventName, Map<String, String> parameters) {
		TriggerRequest request = new TriggerRequest();
		// Set the event name
		request.setEventName(eventName);
		// Set sync flag if provided in parameters
		if (parameters.containsKey("isSync")) {
			request.setSync(Boolean.parseBoolean(parameters.get("isSync")));
			// Remove it from parameters to avoid duplication
			parameters.remove("isSync");
		}

		// Set priority if provided in parameters, otherwise use default value
		int priority = DEFAULT_PRIORITY;
		if (parameters.containsKey("priority")) {
			priority = GetterUtil.getInteger(parameters.get("priority"), DEFAULT_PRIORITY);
			// Remove it from parameters to avoid duplication
			parameters.remove("priority");
		}
		request.setPriority(priority);

		// Set timeToLive if provided in parameters, otherwise use default value
		long timeToLive = DEFAULT_TIME_TO_LIVE;
		if (parameters.containsKey("timeToLive")) {
			timeToLive = GetterUtil.getLong(parameters.get("timeToLive"), DEFAULT_TIME_TO_LIVE);
			// Remove it from parameters to avoid duplication
			parameters.remove("timeToLive");
		}
		request.setTimeToLive(timeToLive);

		// Create DataItem array for all parameters
		List<DataItem> dataItemList = new ArrayList<>();
		// Add all additional parameters as DataItems
		for (Map.Entry<String, String> entry : parameters.entrySet()) {
			DataItem paramItem = new DataItem();
			paramItem.setKey(entry.getKey());
			paramItem.setValue(entry.getValue());
			dataItemList.add(paramItem);
		}
		// Set the DataItems array
		if (!dataItemList.isEmpty()) {
			request.setDataItems(dataItemList.toArray(new DataItem[0]));
		}
		return request;
	}
}
