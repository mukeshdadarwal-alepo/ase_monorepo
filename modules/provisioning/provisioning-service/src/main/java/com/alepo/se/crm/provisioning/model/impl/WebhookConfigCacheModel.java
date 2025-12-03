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

import com.alepo.se.crm.provisioning.model.WebhookConfig;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing WebhookConfig in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class WebhookConfigCacheModel implements CacheModel<WebhookConfig>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof WebhookConfigCacheModel))
        {
            return false;
        }
        WebhookConfigCacheModel webhookConfigCacheModel = (WebhookConfigCacheModel) object;
        if (webhookConfigId == webhookConfigCacheModel.webhookConfigId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, webhookConfigId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", modifiedDate=");
        sb.append(modifiedDate);
        sb.append(", name=");
        sb.append(name);
        sb.append(", description=");
        sb.append(description);
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append(", url=");
        sb.append(url);
        sb.append(", httpMethod=");
        sb.append(httpMethod);
        sb.append(", active=");
        sb.append(active);
        sb.append(", secret=");
        sb.append(secret);
        sb.append(", httpBody=");
        sb.append(httpBody);
        sb.append(", serviceTags=");
        sb.append(serviceTags);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public WebhookConfig toEntityModel()
    {
        WebhookConfigImpl webhookConfigImpl = new WebhookConfigImpl();
        webhookConfigImpl.setWebhookConfigId(webhookConfigId);
        webhookConfigImpl.setCompanyId(companyId);
        if (createDate == Long.MIN_VALUE)
        {
            webhookConfigImpl.setCreateDate(null);
        }
        else
        {
            webhookConfigImpl.setCreateDate(new Date(createDate));
        }
        if (modifiedDate == Long.MIN_VALUE)
        {
            webhookConfigImpl.setModifiedDate(null);
        }
        else
        {
            webhookConfigImpl.setModifiedDate(new Date(modifiedDate));
        }
        if (name == null)
        {
            webhookConfigImpl.setName("");
        }
        else
        {
            webhookConfigImpl.setName(name);
        }
        if (description == null)
        {
            webhookConfigImpl.setDescription("");
        }
        else
        {
            webhookConfigImpl.setDescription(description);
        }
        if (eventType == null)
        {
            webhookConfigImpl.setEventType("");
        }
        else
        {
            webhookConfigImpl.setEventType(eventType);
        }
        if (url == null)
        {
            webhookConfigImpl.setUrl("");
        }
        else
        {
            webhookConfigImpl.setUrl(url);
        }
        if (httpMethod == null)
        {
            webhookConfigImpl.setHttpMethod("");
        }
        else
        {
            webhookConfigImpl.setHttpMethod(httpMethod);
        }
        webhookConfigImpl.setActive(active);
        if (secret == null)
        {
            webhookConfigImpl.setSecret("");
        }
        else
        {
            webhookConfigImpl.setSecret(secret);
        }
        if (httpBody == null)
        {
            webhookConfigImpl.setHttpBody("");
        }
        else
        {
            webhookConfigImpl.setHttpBody(httpBody);
        }
        if (serviceTags == null)
        {
            webhookConfigImpl.setServiceTags("");
        }
        else
        {
            webhookConfigImpl.setServiceTags(serviceTags);
        }
        webhookConfigImpl.resetOriginalValues();
        return webhookConfigImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        webhookConfigId = objectInput.readLong();
        companyId = objectInput.readLong();
        createDate = objectInput.readLong();
        modifiedDate = objectInput.readLong();
        name = objectInput.readUTF();
        description = objectInput.readUTF();
        eventType = objectInput.readUTF();
        url = objectInput.readUTF();
        httpMethod = objectInput.readUTF();
        active = objectInput.readBoolean();
        secret = objectInput.readUTF();
        httpBody = objectInput.readUTF();
        serviceTags = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(webhookConfigId);
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(modifiedDate);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        if (eventType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventType);
        }
        if (url == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(url);
        }
        if (httpMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(httpMethod);
        }
        objectOutput.writeBoolean(active);
        if (secret == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(secret);
        }
        if (httpBody == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(httpBody);
        }
        if (serviceTags == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceTags);
        }
    }

    public long webhookConfigId;
    public long companyId;
    public long createDate;
    public long modifiedDate;
    public String name;
    public String description;
    public String eventType;
    public String url;
    public String httpMethod;
    public boolean active;
    public String secret;
    public String httpBody;
    public String serviceTags;
}