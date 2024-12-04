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

import com.alepo.se.crm.rc.model.CUGMembers;
import com.alepo.se.crm.rc.service.persistence.CUGMembersPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing CUGMembers in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CUGMembersCacheModel implements CacheModel<CUGMembers>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CUGMembersCacheModel))
        {
            return false;
        }
        CUGMembersCacheModel cugMembersCacheModel = (CUGMembersCacheModel) object;
        if (cugMembersPK.equals(cugMembersCacheModel.cugMembersPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, cugMembersPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(7);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", cugId=");
        sb.append(cugId);
        sb.append(", msisdnNumber=");
        sb.append(msisdnNumber);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CUGMembers toEntityModel()
    {
        CUGMembersImpl cugMembersImpl = new CUGMembersImpl();
        cugMembersImpl.setCompanyId(companyId);
        if (cugId == null)
        {
            cugMembersImpl.setCugId("");
        }
        else
        {
            cugMembersImpl.setCugId(cugId);
        }
        if (msisdnNumber == null)
        {
            cugMembersImpl.setMsisdnNumber("");
        }
        else
        {
            cugMembersImpl.setMsisdnNumber(msisdnNumber);
        }
        cugMembersImpl.resetOriginalValues();
        return cugMembersImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        cugId = objectInput.readUTF();
        msisdnNumber = objectInput.readUTF();
        cugMembersPK = new CUGMembersPK(cugId, msisdnNumber);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (cugId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cugId);
        }
        if (msisdnNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(msisdnNumber);
        }
    }

    public long companyId;
    public String cugId;
    public String msisdnNumber;
    public transient CUGMembersPK cugMembersPK;
}