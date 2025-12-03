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
package com.alepo.se.crm.provisioning.service.impl;

import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;
import com.alepo.se.crm.provisioning.service.base.WebhookExecutionLogLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the webhook execution log local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.provisioning.service.WebhookExecutionLogLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebhookExecutionLogLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.provisioning.model.WebhookExecutionLog", service = AopService.class)
public class WebhookExecutionLogLocalServiceImpl extends WebhookExecutionLogLocalServiceBaseImpl
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.provisioning.service.WebhookExecutionLogLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.provisioning.service.WebhookExecutionLogLocalServiceUtil</
     * code>.
     */
    /**
     * Adds a new webhook execution log entry to the database.
     *
     * @param webhookConfigId ID of the webhook configuration
     * @param companyId ID of the company
     * @param eventType Type of the event that triggered the webhook
     * @param modelName Name of the model that triggered the event
     * @param modelId ID of the model instance
     * @param url The processed URL that was called
     * @param httpMethod The HTTP method used (GET, POST, etc.)
     * @param requestBody The request body that was sent
     * @param responseCode The HTTP response code received
     * @param responseBody The response body received (truncated if too long)
     * @param success Whether the webhook execution was successful
     * @param errorMessage Error message if the execution failed
     * @return The created WebhookExecutionLog
     */
    public WebhookExecutionLog addWebhookExecutionLog(long webhookConfigId, long companyId, String eventType, String modelName, String modelId,
            String url, String httpMethod, String requestBody, int responseCode, String responseBody, boolean success, String errorMessage)
    {
        // Create new webhook execution log
        WebhookExecutionLog executionLog = createWebhookExecutionLog(CounterLocalServiceUtil.increment());
        // Set the fields
        executionLog.setWebhookConfigId(webhookConfigId);
        executionLog.setCompanyId(companyId);
        executionLog.setEventType(eventType);
        executionLog.setModelName(modelName);
        executionLog.setModelId(modelId);
        executionLog.setRequestUrl(url);
        executionLog.setRequestMethod(httpMethod);
        executionLog.setRequestBody(requestBody);
        executionLog.setResponseCode(responseCode);
        executionLog.setResponseBody(responseBody);
        executionLog.setStatus(success);
        executionLog.setErrorMessage(errorMessage);
        Date now = new Date();
        executionLog.setCreateDate(now);
        // executionLog.setModifiedDate(now);
        // Persist to database
        return addWebhookExecutionLog(executionLog);
    }
}