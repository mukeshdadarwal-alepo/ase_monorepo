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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.LogedInTableauClientIp;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing LogedInTableauClientIp in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LogedInTableauClientIpCacheModel implements CacheModel<LogedInTableauClientIp>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof LogedInTableauClientIpCacheModel))
        {
            return false;
        }
        LogedInTableauClientIpCacheModel logedInTableauClientIpCacheModel = (LogedInTableauClientIpCacheModel) object;
        if (clientIp.equals(logedInTableauClientIpCacheModel.clientIp))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, clientIp);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", clientIp=");
        sb.append(clientIp);
        sb.append(", tableauTicket=");
        sb.append(tableauTicket);
        sb.append(", accessCount=");
        sb.append(accessCount);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public LogedInTableauClientIp toEntityModel()
    {
        LogedInTableauClientIpImpl logedInTableauClientIpImpl = new LogedInTableauClientIpImpl();
        logedInTableauClientIpImpl.setCompanyId(companyId);
        if (clientIp == null)
        {
            logedInTableauClientIpImpl.setClientIp("");
        }
        else
        {
            logedInTableauClientIpImpl.setClientIp(clientIp);
        }
        if (tableauTicket == null)
        {
            logedInTableauClientIpImpl.setTableauTicket("");
        }
        else
        {
            logedInTableauClientIpImpl.setTableauTicket(tableauTicket);
        }
        logedInTableauClientIpImpl.setAccessCount(accessCount);
        logedInTableauClientIpImpl.resetOriginalValues();
        return logedInTableauClientIpImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        clientIp = objectInput.readUTF();
        tableauTicket = objectInput.readUTF();
        accessCount = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (clientIp == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(clientIp);
        }
        if (tableauTicket == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(tableauTicket);
        }
        objectOutput.writeInt(accessCount);
    }

    public long companyId;
    public String clientIp;
    public String tableauTicket;
    public int accessCount;
}