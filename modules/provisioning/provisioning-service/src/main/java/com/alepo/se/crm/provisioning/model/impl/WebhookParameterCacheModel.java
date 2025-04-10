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

import com.alepo.se.crm.provisioning.model.WebhookParameter;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing WebhookParameter in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class WebhookParameterCacheModel implements CacheModel<WebhookParameter>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof WebhookParameterCacheModel))
        {
            return false;
        }
        WebhookParameterCacheModel webhookParameterCacheModel = (WebhookParameterCacheModel) object;
        if (webhookParameterId == webhookParameterCacheModel.webhookParameterId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, webhookParameterId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{webhookParameterId=");
        sb.append(webhookParameterId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", modifiedDate=");
        sb.append(modifiedDate);
        sb.append(", webhookConfigId=");
        sb.append(webhookConfigId);
        sb.append(", name=");
        sb.append(name);
        sb.append(", value=");
        sb.append(value);
        sb.append(", type=");
        sb.append(type);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public WebhookParameter toEntityModel()
    {
        WebhookParameterImpl webhookParameterImpl = new WebhookParameterImpl();
        webhookParameterImpl.setWebhookParameterId(webhookParameterId);
        webhookParameterImpl.setCompanyId(companyId);
        if (createDate == Long.MIN_VALUE)
        {
            webhookParameterImpl.setCreateDate(null);
        }
        else
        {
            webhookParameterImpl.setCreateDate(new Date(createDate));
        }
        if (modifiedDate == Long.MIN_VALUE)
        {
            webhookParameterImpl.setModifiedDate(null);
        }
        else
        {
            webhookParameterImpl.setModifiedDate(new Date(modifiedDate));
        }
        webhookParameterImpl.setWebhookConfigId(webhookConfigId);
        if (name == null)
        {
            webhookParameterImpl.setName("");
        }
        else
        {
            webhookParameterImpl.setName(name);
        }
        if (value == null)
        {
            webhookParameterImpl.setValue("");
        }
        else
        {
            webhookParameterImpl.setValue(value);
        }
        if (type == null)
        {
            webhookParameterImpl.setType("");
        }
        else
        {
            webhookParameterImpl.setType(type);
        }
        webhookParameterImpl.resetOriginalValues();
        return webhookParameterImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        webhookParameterId = objectInput.readLong();
        companyId = objectInput.readLong();
        createDate = objectInput.readLong();
        modifiedDate = objectInput.readLong();
        webhookConfigId = objectInput.readLong();
        name = objectInput.readUTF();
        value = objectInput.readUTF();
        type = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(webhookParameterId);
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(modifiedDate);
        objectOutput.writeLong(webhookConfigId);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        if (value == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(value);
        }
        if (type == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(type);
        }
    }

    public long webhookParameterId;
    public long companyId;
    public long createDate;
    public long modifiedDate;
    public long webhookConfigId;
    public String name;
    public String value;
    public String type;
}