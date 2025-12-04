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

import com.alepo.se.crm.subscriber.model.RewardPointsStatement;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing RewardPointsStatement in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RewardPointsStatementCacheModel implements CacheModel<RewardPointsStatement>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RewardPointsStatementCacheModel))
        {
            return false;
        }
        RewardPointsStatementCacheModel rewardPointsStatementCacheModel = (RewardPointsStatementCacheModel) object;
        if (historyIndex == rewardPointsStatementCacheModel.historyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, historyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", historyIndex=");
        sb.append(historyIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", transactionValue=");
        sb.append(transactionValue);
        sb.append(", transactionType=");
        sb.append(transactionType);
        sb.append(", operationsEventIndex=");
        sb.append(operationsEventIndex);
        sb.append(", offerName=");
        sb.append(offerName);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", performedBy=");
        sb.append(performedBy);
        sb.append(", comments=");
        sb.append(comments);
        sb.append(", paymentNumber=");
        sb.append(paymentNumber);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RewardPointsStatement toEntityModel()
    {
        RewardPointsStatementImpl rewardPointsStatementImpl = new RewardPointsStatementImpl();
        rewardPointsStatementImpl.setCompanyId(companyId);
        rewardPointsStatementImpl.setHistoryIndex(historyIndex);
        rewardPointsStatementImpl.setSubscriberIndex(subscriberIndex);
        rewardPointsStatementImpl.setTransactionValue(transactionValue);
        if (transactionType == null)
        {
            rewardPointsStatementImpl.setTransactionType("");
        }
        else
        {
            rewardPointsStatementImpl.setTransactionType(transactionType);
        }
        rewardPointsStatementImpl.setOperationsEventIndex(operationsEventIndex);
        if (offerName == null)
        {
            rewardPointsStatementImpl.setOfferName("");
        }
        else
        {
            rewardPointsStatementImpl.setOfferName(offerName);
        }
        if (transactionDate == Long.MIN_VALUE)
        {
            rewardPointsStatementImpl.setTransactionDate(null);
        }
        else
        {
            rewardPointsStatementImpl.setTransactionDate(new Date(transactionDate));
        }
        if (expiryDate == Long.MIN_VALUE)
        {
            rewardPointsStatementImpl.setExpiryDate(null);
        }
        else
        {
            rewardPointsStatementImpl.setExpiryDate(new Date(expiryDate));
        }
        if (performedBy == null)
        {
            rewardPointsStatementImpl.setPerformedBy("");
        }
        else
        {
            rewardPointsStatementImpl.setPerformedBy(performedBy);
        }
        if (comments == null)
        {
            rewardPointsStatementImpl.setComments("");
        }
        else
        {
            rewardPointsStatementImpl.setComments(comments);
        }
        rewardPointsStatementImpl.setPaymentNumber(paymentNumber);
        rewardPointsStatementImpl.resetOriginalValues();
        return rewardPointsStatementImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        historyIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        transactionValue = objectInput.readLong();
        transactionType = objectInput.readUTF();
        operationsEventIndex = objectInput.readLong();
        offerName = objectInput.readUTF();
        transactionDate = objectInput.readLong();
        expiryDate = objectInput.readLong();
        performedBy = objectInput.readUTF();
        comments = objectInput.readUTF();
        paymentNumber = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(historyIndex);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(transactionValue);
        if (transactionType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionType);
        }
        objectOutput.writeLong(operationsEventIndex);
        if (offerName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(offerName);
        }
        objectOutput.writeLong(transactionDate);
        objectOutput.writeLong(expiryDate);
        if (performedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedBy);
        }
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
        objectOutput.writeLong(paymentNumber);
    }

    public long companyId;
    public long historyIndex;
    public long subscriberIndex;
    public long transactionValue;
    public String transactionType;
    public long operationsEventIndex;
    public String offerName;
    public long transactionDate;
    public long expiryDate;
    public String performedBy;
    public String comments;
    public long paymentNumber;
}