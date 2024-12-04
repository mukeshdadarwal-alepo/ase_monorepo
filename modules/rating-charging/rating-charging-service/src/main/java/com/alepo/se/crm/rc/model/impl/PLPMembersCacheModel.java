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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.PLPMembers;
import com.alepo.se.crm.rc.service.persistence.PLPMembersPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PLPMembers in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PLPMembersCacheModel implements CacheModel<PLPMembers>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PLPMembersCacheModel))
        {
            return false;
        }
        PLPMembersCacheModel plpMembersCacheModel = (PLPMembersCacheModel) object;
        if (plpMembersPK.equals(plpMembersCacheModel.plpMembersPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, plpMembersPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", subscriptionIndex=");
        sb.append(subscriptionIndex);
        sb.append(", plpMember=");
        sb.append(plpMember);
        sb.append(", plpMemberExpiry=");
        sb.append(plpMemberExpiry);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PLPMembers toEntityModel()
    {
        PLPMembersImpl plpMembersImpl = new PLPMembersImpl();
        plpMembersImpl.setCompanyId(companyId);
        plpMembersImpl.setSubscriptionIndex(subscriptionIndex);
        if (plpMember == null)
        {
            plpMembersImpl.setPlpMember("");
        }
        else
        {
            plpMembersImpl.setPlpMember(plpMember);
        }
        if (plpMemberExpiry == Long.MIN_VALUE)
        {
            plpMembersImpl.setPlpMemberExpiry(null);
        }
        else
        {
            plpMembersImpl.setPlpMemberExpiry(new Date(plpMemberExpiry));
        }
        plpMembersImpl.setServiceTransactionIndex(serviceTransactionIndex);
        plpMembersImpl.resetOriginalValues();
        return plpMembersImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        subscriptionIndex = objectInput.readLong();
        plpMember = objectInput.readUTF();
        plpMemberExpiry = objectInput.readLong();
        serviceTransactionIndex = objectInput.readLong();
        plpMembersPK = new PLPMembersPK(subscriptionIndex, serviceTransactionIndex);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(subscriptionIndex);
        if (plpMember == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(plpMember);
        }
        objectOutput.writeLong(plpMemberExpiry);
        objectOutput.writeLong(serviceTransactionIndex);
    }

    public long companyId;
    public long subscriptionIndex;
    public String plpMember;
    public long plpMemberExpiry;
    public long serviceTransactionIndex;
    public transient PLPMembersPK plpMembersPK;
}