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

import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SubscriptionIdentifier in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriptionIdentifierCacheModel implements CacheModel<SubscriptionIdentifier>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriptionIdentifierCacheModel))
        {
            return false;
        }
        SubscriptionIdentifierCacheModel subscriptionIdentifierCacheModel = (SubscriptionIdentifierCacheModel) object;
        if (subscriptionIdentifierIndex == subscriptionIdentifierCacheModel.subscriptionIdentifierIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, subscriptionIdentifierIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", identifierKey=");
        sb.append(identifierKey);
        sb.append(", identifierValue=");
        sb.append(identifierValue);
        sb.append(", subscriptionType=");
        sb.append(subscriptionType);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriptionIdentifier toEntityModel()
    {
        SubscriptionIdentifierImpl subscriptionIdentifierImpl = new SubscriptionIdentifierImpl();
        subscriptionIdentifierImpl.setCompanyId(companyId);
        subscriptionIdentifierImpl.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        subscriptionIdentifierImpl.setSubscriberIndex(subscriberIndex);
        if (identifierKey == null)
        {
            subscriptionIdentifierImpl.setIdentifierKey("");
        }
        else
        {
            subscriptionIdentifierImpl.setIdentifierKey(identifierKey);
        }
        if (identifierValue == null)
        {
            subscriptionIdentifierImpl.setIdentifierValue("");
        }
        else
        {
            subscriptionIdentifierImpl.setIdentifierValue(identifierValue);
        }
        subscriptionIdentifierImpl.setSubscriptionType(subscriptionType);
        subscriptionIdentifierImpl.resetOriginalValues();
        return subscriptionIdentifierImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        subscriptionIdentifierIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        identifierKey = objectInput.readUTF();
        identifierValue = objectInput.readUTF();
        subscriptionType = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(subscriptionIdentifierIndex);
        objectOutput.writeLong(subscriberIndex);
        if (identifierKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(identifierKey);
        }
        if (identifierValue == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(identifierValue);
        }
        if (subscriptionType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriptionType);
        }
    }

    public long companyId;
    public long subscriptionIdentifierIndex;
    public long subscriberIndex;
    public String identifierKey;
    public String identifierValue;
    public String subscriptionType;
}