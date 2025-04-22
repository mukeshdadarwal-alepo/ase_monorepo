/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.provisioning.webhook;

import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.alepo.se.crm.provisioning.webhook.model.DeadLetterMessage;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.KeyValuePair;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;


/**
 * Utility methods for webhook operations
 *
 * @author YourName
 */
public class WebhookUtil
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookUtil.class);
    // Pattern to match template variables in a string: {{variable.name}}
    private static final Pattern TEMPLATE_PATTERN = Pattern.compile("\\{\\{([^}]+)\\}\\}");
    // Thread pool for asynchronous webhook execution
    private static final ExecutorService _executorService = Executors.newFixedThreadPool(5);


    /**
     * Returns the list of available event types for webhooks
     *
     * @return list of key-value pairs where key is the event type code and value is the
     *         display name
     */
    public static List<KeyValuePair> getEventTypes()
    {
        List<KeyValuePair> eventTypes = new ArrayList<>();
        // User-related events
        eventTypes.add(new KeyValuePair("subscriber.created", "Subscriber Created"));
        eventTypes.add(new KeyValuePair("subscriber.updated", "Subscriber Updated"));
        eventTypes.add(new KeyValuePair("subscriber.deleted", "Subscriber Deleted"));
        // Subscription-related events
        eventTypes.add(new KeyValuePair("servicetransaction.purchased", "Service Purchased"));
        eventTypes.add(new KeyValuePair("servicetransaction.updated", "Service Updated"));
        eventTypes.add(new KeyValuePair("servicetransaction.cancelled", "Service Cancelled"));
        eventTypes.add(new KeyValuePair("servicetransaction.expired", "Service Expired"));
        // Payment-related events
        eventTypes.add(new KeyValuePair("payment.success", "Payment Success"));
        eventTypes.add(new KeyValuePair("payment.failed", "Payment Failed"));
        eventTypes.add(new KeyValuePair("bill.generated", "Bill Generated"));
        return eventTypes;
    }


    /**
     * Parse a JSON string into an EventMessage object.
     *
     * @param messageContent The JSON string to parse
     * @return The parsed EventMessage
     * @throws JSONException If parsing fails
     */
    public static EventMessage parseEventMessage(String messageContent) throws JSONException
    {
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject(messageContent);
        EventMessage eventMessage = new EventMessage();
        eventMessage.setEventType(jsonObject.getString("eventType"));
        eventMessage.setCompanyId(jsonObject.getLong("companyId"));
        eventMessage.setModelName(jsonObject.getString("modelName"));
        // Set event time
        long eventTimeMillis = jsonObject.getLong("eventTime");
        eventMessage.setEventTime(new Date(eventTimeMillis));
        // Parse model data
        JSONObject modelDataJson = jsonObject.getJSONObject("modelData");
        Map<String, Object> modelData = new HashMap<>();
        for (String key : modelDataJson.keySet())
        {
            modelData.put(key, modelDataJson.get(key));
        }
        eventMessage.setModelData(modelData);
        return eventMessage;
    }


    /**
     * Parse a JSON string into a DeadLetterMessage object.
     *
     * @param messageContent The JSON string to parse
     * @return The parsed DeadLetterMessage
     * @throws JSONException If parsing fails
     */
    public static DeadLetterMessage parseDeadLetterMessage(String messageContent) throws JSONException
    {
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject(messageContent);
        DeadLetterMessage deadLetterMessage = new DeadLetterMessage();
        // Set message ID
        deadLetterMessage.setMessageId(jsonObject.getString("messageId"));
        // Set error message
        deadLetterMessage.setErrorMessage(jsonObject.getString("errorMessage"));
        // Set retry count
        deadLetterMessage.setRetryCount(jsonObject.getInt("retryCount"));
        // Set created time
        long createdTimeMillis = jsonObject.getLong("createdTime");
        deadLetterMessage.setCreatedTime(new Date(createdTimeMillis));
        // Set last retry time if available
        if (jsonObject.has("lastRetryTime"))
        {
            long lastRetryTimeMillis = jsonObject.getLong("lastRetryTime");
            deadLetterMessage.setLastRetryTime(new Date(lastRetryTimeMillis));
        }
        // Parse original message
        JSONObject originalMessageJson = jsonObject.getJSONObject("originalMessage");
        EventMessage originalMessage = parseEventMessage(originalMessageJson.toString());
        deadLetterMessage.setOriginalMessage(originalMessage);
        return deadLetterMessage;
    }
}