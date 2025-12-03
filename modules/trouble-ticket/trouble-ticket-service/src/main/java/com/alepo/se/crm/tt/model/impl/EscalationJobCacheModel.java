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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.crm.tt.model.EscalationJob;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing EscalationJob in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EscalationJobCacheModel implements CacheModel<EscalationJob>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EscalationJobCacheModel))
        {
            return false;
        }
        EscalationJobCacheModel escalationJobCacheModel = (EscalationJobCacheModel) object;
        if (escalationJobIndex == escalationJobCacheModel.escalationJobIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, escalationJobIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", escalationJobIndex=");
        sb.append(escalationJobIndex);
        sb.append(", troubleTicketIndex=");
        sb.append(troubleTicketIndex);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", updateDate=");
        sb.append(updateDate);
        sb.append(", escalationDate=");
        sb.append(escalationDate);
        sb.append(", troubleTicketEscalationRuleIndex=");
        sb.append(troubleTicketEscalationRuleIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public EscalationJob toEntityModel()
    {
        EscalationJobImpl escalationJobImpl = new EscalationJobImpl();
        escalationJobImpl.setCompanyId(companyId);
        escalationJobImpl.setEscalationJobIndex(escalationJobIndex);
        escalationJobImpl.setTroubleTicketIndex(troubleTicketIndex);
        if (createDate == Long.MIN_VALUE)
        {
            escalationJobImpl.setCreateDate(null);
        }
        else
        {
            escalationJobImpl.setCreateDate(new Date(createDate));
        }
        if (createdBy == null)
        {
            escalationJobImpl.setCreatedBy("");
        }
        else
        {
            escalationJobImpl.setCreatedBy(createdBy);
        }
        if (updateDate == Long.MIN_VALUE)
        {
            escalationJobImpl.setUpdateDate(null);
        }
        else
        {
            escalationJobImpl.setUpdateDate(new Date(updateDate));
        }
        if (escalationDate == Long.MIN_VALUE)
        {
            escalationJobImpl.setEscalationDate(null);
        }
        else
        {
            escalationJobImpl.setEscalationDate(new Date(escalationDate));
        }
        escalationJobImpl.setTroubleTicketEscalationRuleIndex(troubleTicketEscalationRuleIndex);
        escalationJobImpl.resetOriginalValues();
        return escalationJobImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        escalationJobIndex = objectInput.readLong();
        troubleTicketIndex = objectInput.readLong();
        createDate = objectInput.readLong();
        createdBy = objectInput.readUTF();
        updateDate = objectInput.readLong();
        escalationDate = objectInput.readLong();
        troubleTicketEscalationRuleIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(escalationJobIndex);
        objectOutput.writeLong(troubleTicketIndex);
        objectOutput.writeLong(createDate);
        if (createdBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(createdBy);
        }
        objectOutput.writeLong(updateDate);
        objectOutput.writeLong(escalationDate);
        objectOutput.writeLong(troubleTicketEscalationRuleIndex);
    }

    public long companyId;
    public long escalationJobIndex;
    public long troubleTicketIndex;
    public long createDate;
    public String createdBy;
    public long updateDate;
    public long escalationDate;
    public long troubleTicketEscalationRuleIndex;
}