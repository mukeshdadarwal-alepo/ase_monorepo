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
package com.alepo.se.crm.provisioning.model.impl;

import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing WebhookExecutionLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class WebhookExecutionLogCacheModel implements CacheModel<WebhookExecutionLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof WebhookExecutionLogCacheModel))
        {
            return false;
        }
        WebhookExecutionLogCacheModel webhookExecutionLogCacheModel = (WebhookExecutionLogCacheModel) object;
        if (executionLogId == webhookExecutionLogCacheModel.executionLogId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, executionLogId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(31);
        sb.append("{executionLogId=");
        sb.append(executionLogId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append(", modelName=");
        sb.append(modelName);
        sb.append(", modelId=");
        sb.append(modelId);
        sb.append(", requestUrl=");
        sb.append(requestUrl);
        sb.append(", requestMethod=");
        sb.append(requestMethod);
        sb.append(", requestBody=");
        sb.append(requestBody);
        sb.append(", responseCode=");
        sb.append(responseCode);
        sb.append(", responseBody=");
        sb.append(responseBody);
        sb.append(", status=");
        sb.append(status);
        sb.append(", errorMessage=");
        sb.append(errorMessage);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public WebhookExecutionLog toEntityModel()
    {
        WebhookExecutionLogImpl webhookExecutionLogImpl = new WebhookExecutionLogImpl();
        webhookExecutionLogImpl.setExecutionLogId(executionLogId);
        webhookExecutionLogImpl.setCompanyId(companyId);
        if (createDate == Long.MIN_VALUE)
        {
            webhookExecutionLogImpl.setCreateDate(null);
        }
        else
        {
            webhookExecutionLogImpl.setCreateDate(new Date(createDate));
        }
        webhookExecutionLogImpl.setWebhookConfigId(webhookConfigId);
        if (eventType == null)
        {
            webhookExecutionLogImpl.setEventType("");
        }
        else
        {
            webhookExecutionLogImpl.setEventType(eventType);
        }
        if (modelName == null)
        {
            webhookExecutionLogImpl.setModelName("");
        }
        else
        {
            webhookExecutionLogImpl.setModelName(modelName);
        }
        if (modelId == null)
        {
            webhookExecutionLogImpl.setModelId("");
        }
        else
        {
            webhookExecutionLogImpl.setModelId(modelId);
        }
        if (requestUrl == null)
        {
            webhookExecutionLogImpl.setRequestUrl("");
        }
        else
        {
            webhookExecutionLogImpl.setRequestUrl(requestUrl);
        }
        if (requestMethod == null)
        {
            webhookExecutionLogImpl.setRequestMethod("");
        }
        else
        {
            webhookExecutionLogImpl.setRequestMethod(requestMethod);
        }
        if (requestBody == null)
        {
            webhookExecutionLogImpl.setRequestBody("");
        }
        else
        {
            webhookExecutionLogImpl.setRequestBody(requestBody);
        }
        webhookExecutionLogImpl.setResponseCode(responseCode);
        if (responseBody == null)
        {
            webhookExecutionLogImpl.setResponseBody("");
        }
        else
        {
            webhookExecutionLogImpl.setResponseBody(responseBody);
        }
        webhookExecutionLogImpl.setStatus(status);
        if (errorMessage == null)
        {
            webhookExecutionLogImpl.setErrorMessage("");
        }
        else
        {
            webhookExecutionLogImpl.setErrorMessage(errorMessage);
        }
        webhookExecutionLogImpl.setUserIndex(userIndex);
        webhookExecutionLogImpl.resetOriginalValues();
        return webhookExecutionLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        executionLogId = objectInput.readLong();
        companyId = objectInput.readLong();
        createDate = objectInput.readLong();
        webhookConfigId = objectInput.readLong();
        eventType = objectInput.readUTF();
        modelName = objectInput.readUTF();
        modelId = objectInput.readUTF();
        requestUrl = objectInput.readUTF();
        requestMethod = objectInput.readUTF();
        requestBody = objectInput.readUTF();
        responseCode = objectInput.readInt();
        responseBody = objectInput.readUTF();
        status = objectInput.readBoolean();
        errorMessage = objectInput.readUTF();
        userIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(executionLogId);
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(webhookConfigId);
        if (eventType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventType);
        }
        if (modelName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(modelName);
        }
        if (modelId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(modelId);
        }
        if (requestUrl == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(requestUrl);
        }
        if (requestMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(requestMethod);
        }
        if (requestBody == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(requestBody);
        }
        objectOutput.writeInt(responseCode);
        if (responseBody == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseBody);
        }
        objectOutput.writeBoolean(status);
        if (errorMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(errorMessage);
        }
        objectOutput.writeLong(userIndex);
    }

    public long executionLogId;
    public long companyId;
    public long createDate;
    public long webhookConfigId;
    public String eventType;
    public String modelName;
    public String modelId;
    public String requestUrl;
    public String requestMethod;
    public String requestBody;
    public int responseCode;
    public String responseBody;
    public boolean status;
    public String errorMessage;
    public long userIndex;
}