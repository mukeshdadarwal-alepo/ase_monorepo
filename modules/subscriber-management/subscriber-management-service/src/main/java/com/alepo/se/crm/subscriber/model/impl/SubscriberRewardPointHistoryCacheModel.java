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

import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SubscriberRewardPointHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberRewardPointHistoryCacheModel implements CacheModel<SubscriberRewardPointHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberRewardPointHistoryCacheModel))
        {
            return false;
        }
        SubscriberRewardPointHistoryCacheModel subscriberRewardPointHistoryCacheModel = (SubscriberRewardPointHistoryCacheModel) object;
        if (rewardPointHistoryIndex == subscriberRewardPointHistoryCacheModel.rewardPointHistoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, rewardPointHistoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(15);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", rewardPointHistoryIndex=");
        sb.append(rewardPointHistoryIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", pcOfferName=");
        sb.append(pcOfferName);
        sb.append(", operationCode=");
        sb.append(operationCode);
        sb.append(", rewardPoints=");
        sb.append(rewardPoints);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriberRewardPointHistory toEntityModel()
    {
        SubscriberRewardPointHistoryImpl subscriberRewardPointHistoryImpl = new SubscriberRewardPointHistoryImpl();
        subscriberRewardPointHistoryImpl.setCompanyId(companyId);
        subscriberRewardPointHistoryImpl.setRewardPointHistoryIndex(rewardPointHistoryIndex);
        subscriberRewardPointHistoryImpl.setUserIndex(userIndex);
        subscriberRewardPointHistoryImpl.setServiceOptionIndex(serviceOptionIndex);
        if (pcOfferName == null)
        {
            subscriberRewardPointHistoryImpl.setPcOfferName("");
        }
        else
        {
            subscriberRewardPointHistoryImpl.setPcOfferName(pcOfferName);
        }
        if (operationCode == null)
        {
            subscriberRewardPointHistoryImpl.setOperationCode("");
        }
        else
        {
            subscriberRewardPointHistoryImpl.setOperationCode(operationCode);
        }
        subscriberRewardPointHistoryImpl.setRewardPoints(rewardPoints);
        subscriberRewardPointHistoryImpl.resetOriginalValues();
        return subscriberRewardPointHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        rewardPointHistoryIndex = objectInput.readLong();
        userIndex = objectInput.readLong();
        serviceOptionIndex = objectInput.readLong();
        pcOfferName = objectInput.readUTF();
        operationCode = objectInput.readUTF();
        rewardPoints = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(rewardPointHistoryIndex);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(serviceOptionIndex);
        if (pcOfferName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pcOfferName);
        }
        if (operationCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationCode);
        }
        objectOutput.writeLong(rewardPoints);
    }

    public long companyId;
    public long rewardPointHistoryIndex;
    public long userIndex;
    public long serviceOptionIndex;
    public String pcOfferName;
    public String operationCode;
    public long rewardPoints;
}