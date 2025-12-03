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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SubscriberHierarchy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberHierarchyCacheModel implements CacheModel<SubscriberHierarchy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberHierarchyCacheModel))
        {
            return false;
        }
        SubscriberHierarchyCacheModel subscriberHierarchyCacheModel = (SubscriberHierarchyCacheModel) object;
        if (subscriberIndex == subscriberHierarchyCacheModel.subscriberIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, subscriberIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", subscriberId=");
        sb.append(subscriberId);
        sb.append(", subscriberName=");
        sb.append(subscriberName);
        sb.append(", parentSubscriberIndex=");
        sb.append(parentSubscriberIndex);
        sb.append(", rootUserIndex=");
        sb.append(rootUserIndex);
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
    public SubscriberHierarchy toEntityModel()
    {
        SubscriberHierarchyImpl subscriberHierarchyImpl = new SubscriberHierarchyImpl();
        subscriberHierarchyImpl.setCompanyId(companyId);
        subscriberHierarchyImpl.setSubscriberIndex(subscriberIndex);
        if (subscriberId == null)
        {
            subscriberHierarchyImpl.setSubscriberId("");
        }
        else
        {
            subscriberHierarchyImpl.setSubscriberId(subscriberId);
        }
        if (subscriberName == null)
        {
            subscriberHierarchyImpl.setSubscriberName("");
        }
        else
        {
            subscriberHierarchyImpl.setSubscriberName(subscriberName);
        }
        subscriberHierarchyImpl.setParentSubscriberIndex(parentSubscriberIndex);
        subscriberHierarchyImpl.setRootUserIndex(rootUserIndex);
        subscriberHierarchyImpl.setIsRoot(isRoot);
        subscriberHierarchyImpl.setIsParent(isParent);
        subscriberHierarchyImpl.setLevel(level);
        subscriberHierarchyImpl.resetOriginalValues();
        return subscriberHierarchyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        subscriberId = objectInput.readUTF();
        subscriberName = objectInput.readUTF();
        parentSubscriberIndex = objectInput.readLong();
        rootUserIndex = objectInput.readLong();
        isRoot = objectInput.readInt();
        isParent = objectInput.readInt();
        level = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(subscriberIndex);
        if (subscriberId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberId);
        }
        if (subscriberName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberName);
        }
        objectOutput.writeLong(parentSubscriberIndex);
        objectOutput.writeLong(rootUserIndex);
        objectOutput.writeInt(isRoot);
        objectOutput.writeInt(isParent);
        objectOutput.writeInt(level);
    }

    public long companyId;
    public long subscriberIndex;
    public String subscriberId;
    public String subscriberName;
    public long parentSubscriberIndex;
    public long rootUserIndex;
    public int isRoot;
    public int isParent;
    public int level;
}