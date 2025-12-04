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

import com.alepo.se.crm.tt.model.AppliedEscalationRule;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing AppliedEscalationRule in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AppliedEscalationRuleCacheModel implements CacheModel<AppliedEscalationRule>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AppliedEscalationRuleCacheModel))
        {
            return false;
        }
        AppliedEscalationRuleCacheModel appliedEscalationRuleCacheModel = (AppliedEscalationRuleCacheModel) object;
        if (appliedEscalationRuleIndex == appliedEscalationRuleCacheModel.appliedEscalationRuleIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, appliedEscalationRuleIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", appliedEscalationRuleIndex=");
        sb.append(appliedEscalationRuleIndex);
        sb.append(", troubleTicketIndex=");
        sb.append(troubleTicketIndex);
        sb.append(", escalationRuleIndex=");
        sb.append(escalationRuleIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AppliedEscalationRule toEntityModel()
    {
        AppliedEscalationRuleImpl appliedEscalationRuleImpl = new AppliedEscalationRuleImpl();
        appliedEscalationRuleImpl.setCompanyId(companyId);
        appliedEscalationRuleImpl.setAppliedEscalationRuleIndex(appliedEscalationRuleIndex);
        appliedEscalationRuleImpl.setTroubleTicketIndex(troubleTicketIndex);
        appliedEscalationRuleImpl.setEscalationRuleIndex(escalationRuleIndex);
        appliedEscalationRuleImpl.resetOriginalValues();
        return appliedEscalationRuleImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        appliedEscalationRuleIndex = objectInput.readLong();
        troubleTicketIndex = objectInput.readLong();
        escalationRuleIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(appliedEscalationRuleIndex);
        objectOutput.writeLong(troubleTicketIndex);
        objectOutput.writeLong(escalationRuleIndex);
    }

    public long companyId;
    public long appliedEscalationRuleIndex;
    public long troubleTicketIndex;
    public long escalationRuleIndex;
}