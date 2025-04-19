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

import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.KeyValuePair;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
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
}