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

import com.alepo.se.crm.tt.model.TicketHierarchy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing TicketHierarchy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TicketHierarchyCacheModel implements CacheModel<TicketHierarchy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof TicketHierarchyCacheModel))
        {
            return false;
        }
        TicketHierarchyCacheModel ticketHierarchyCacheModel = (TicketHierarchyCacheModel) object;
        if (ticketIndex == ticketHierarchyCacheModel.ticketIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ticketIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ticketIndex=");
        sb.append(ticketIndex);
        sb.append(", parentTicketIndex=");
        sb.append(parentTicketIndex);
        sb.append(", rootTicketIndex=");
        sb.append(rootTicketIndex);
        sb.append(", isRoot=");
        sb.append(isRoot);
        sb.append(", isParent=");
        sb.append(isParent);
        sb.append(", level=");
        sb.append(level);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public TicketHierarchy toEntityModel()
    {
        TicketHierarchyImpl ticketHierarchyImpl = new TicketHierarchyImpl();
        ticketHierarchyImpl.setCompanyId(companyId);
        ticketHierarchyImpl.setTicketIndex(ticketIndex);
        ticketHierarchyImpl.setParentTicketIndex(parentTicketIndex);
        ticketHierarchyImpl.setRootTicketIndex(rootTicketIndex);
        ticketHierarchyImpl.setIsRoot(isRoot);
        ticketHierarchyImpl.setIsParent(isParent);
        ticketHierarchyImpl.setLevel(level);
        ticketHierarchyImpl.resetOriginalValues();
        return ticketHierarchyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ticketIndex = objectInput.readLong();
        parentTicketIndex = objectInput.readLong();
        rootTicketIndex = objectInput.readLong();
        isRoot = objectInput.readInt();
        isParent = objectInput.readInt();
        level = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ticketIndex);
        objectOutput.writeLong(parentTicketIndex);
        objectOutput.writeLong(rootTicketIndex);
        objectOutput.writeInt(isRoot);
        objectOutput.writeInt(isParent);
        objectOutput.writeInt(level);
    }

    public long companyId;
    public long ticketIndex;
    public long parentTicketIndex;
    public long rootTicketIndex;
    public int isRoot;
    public int isParent;
    public int level;
}