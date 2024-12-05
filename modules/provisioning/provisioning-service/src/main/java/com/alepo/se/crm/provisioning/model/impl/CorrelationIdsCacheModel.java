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

import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing CorrelationIds in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CorrelationIdsCacheModel implements CacheModel<CorrelationIds>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CorrelationIdsCacheModel))
        {
            return false;
        }
        CorrelationIdsCacheModel correlationIdsCacheModel = (CorrelationIdsCacheModel) object;
        if (correlationIdsPK.equals(correlationIdsCacheModel.correlationIdsPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, correlationIdsPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", externalSystemName=");
        sb.append(externalSystemName);
        sb.append(", externalSystemId=");
        sb.append(externalSystemId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CorrelationIds toEntityModel()
    {
        CorrelationIdsImpl correlationIdsImpl = new CorrelationIdsImpl();
        correlationIdsImpl.setCompanyId(companyId);
        correlationIdsImpl.setServiceTransactionIndex(serviceTransactionIndex);
        if (externalSystemName == null)
        {
            correlationIdsImpl.setExternalSystemName("");
        }
        else
        {
            correlationIdsImpl.setExternalSystemName(externalSystemName);
        }
        if (externalSystemId == null)
        {
            correlationIdsImpl.setExternalSystemId("");
        }
        else
        {
            correlationIdsImpl.setExternalSystemId(externalSystemId);
        }
        correlationIdsImpl.resetOriginalValues();
        return correlationIdsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceTransactionIndex = objectInput.readLong();
        externalSystemName = objectInput.readUTF();
        externalSystemId = objectInput.readUTF();
        correlationIdsPK = new CorrelationIdsPK(serviceTransactionIndex, externalSystemName);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceTransactionIndex);
        if (externalSystemName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(externalSystemName);
        }
        if (externalSystemId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(externalSystemId);
        }
    }

    public long companyId;
    public long serviceTransactionIndex;
    public String externalSystemName;
    public String externalSystemId;
    public transient CorrelationIdsPK correlationIdsPK;
}