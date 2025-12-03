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

import com.alepo.se.crm.subscriber.model.CreditTransferHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CreditTransferHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CreditTransferHistoryCacheModel implements CacheModel<CreditTransferHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CreditTransferHistoryCacheModel))
        {
            return false;
        }
        CreditTransferHistoryCacheModel creditTransferHistoryCacheModel = (CreditTransferHistoryCacheModel) object;
        if (historyIndex == creditTransferHistoryCacheModel.historyIndex)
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
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", historyIndex=");
        sb.append(historyIndex);
        sb.append(", sourceSubscriberIndex=");
        sb.append(sourceSubscriberIndex);
        sb.append(", destSubscriberIndex=");
        sb.append(destSubscriberIndex);
        sb.append(", transferFee=");
        sb.append(transferFee);
        sb.append(", dataAllowance=");
        sb.append(dataAllowance);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", balanceTransferred=");
        sb.append(balanceTransferred);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", comments=");
        sb.append(comments);
        sb.append(", gifterSubscriptionIdentifier=");
        sb.append(gifterSubscriptionIdentifier);
        sb.append(", gifteeSubscriptionIdentifier=");
        sb.append(gifteeSubscriptionIdentifier);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CreditTransferHistory toEntityModel()
    {
        CreditTransferHistoryImpl creditTransferHistoryImpl = new CreditTransferHistoryImpl();
        creditTransferHistoryImpl.setCompanyId(companyId);
        creditTransferHistoryImpl.setHistoryIndex(historyIndex);
        creditTransferHistoryImpl.setSourceSubscriberIndex(sourceSubscriberIndex);
        creditTransferHistoryImpl.setDestSubscriberIndex(destSubscriberIndex);
        creditTransferHistoryImpl.setTransferFee(transferFee);
        creditTransferHistoryImpl.setDataAllowance(dataAllowance);
        creditTransferHistoryImpl.setBankTypeIndex(bankTypeIndex);
        creditTransferHistoryImpl.setBalanceTransferred(balanceTransferred);
        if (transactionDate == Long.MIN_VALUE)
        {
            creditTransferHistoryImpl.setTransactionDate(null);
        }
        else
        {
            creditTransferHistoryImpl.setTransactionDate(new Date(transactionDate));
        }
        if (remark == null)
        {
            creditTransferHistoryImpl.setRemark("");
        }
        else
        {
            creditTransferHistoryImpl.setRemark(remark);
        }
        if (comments == null)
        {
            creditTransferHistoryImpl.setComments("");
        }
        else
        {
            creditTransferHistoryImpl.setComments(comments);
        }
        if (gifterSubscriptionIdentifier == null)
        {
            creditTransferHistoryImpl.setGifterSubscriptionIdentifier("");
        }
        else
        {
            creditTransferHistoryImpl.setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
        }
        if (gifteeSubscriptionIdentifier == null)
        {
            creditTransferHistoryImpl.setGifteeSubscriptionIdentifier("");
        }
        else
        {
            creditTransferHistoryImpl.setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
        }
        creditTransferHistoryImpl.resetOriginalValues();
        return creditTransferHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        historyIndex = objectInput.readLong();
        sourceSubscriberIndex = objectInput.readLong();
        destSubscriberIndex = objectInput.readLong();
        transferFee = objectInput.readDouble();
        dataAllowance = objectInput.readDouble();
        bankTypeIndex = objectInput.readLong();
        balanceTransferred = objectInput.readDouble();
        transactionDate = objectInput.readLong();
        remark = objectInput.readUTF();
        comments = objectInput.readUTF();
        gifterSubscriptionIdentifier = objectInput.readUTF();
        gifteeSubscriptionIdentifier = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(historyIndex);
        objectOutput.writeLong(sourceSubscriberIndex);
        objectOutput.writeLong(destSubscriberIndex);
        objectOutput.writeDouble(transferFee);
        objectOutput.writeDouble(dataAllowance);
        objectOutput.writeLong(bankTypeIndex);
        objectOutput.writeDouble(balanceTransferred);
        objectOutput.writeLong(transactionDate);
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
        if (gifterSubscriptionIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(gifterSubscriptionIdentifier);
        }
        if (gifteeSubscriptionIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(gifteeSubscriptionIdentifier);
        }
    }

    public long companyId;
    public long historyIndex;
    public long sourceSubscriberIndex;
    public long destSubscriberIndex;
    public double transferFee;
    public double dataAllowance;
    public long bankTypeIndex;
    public double balanceTransferred;
    public long transactionDate;
    public String remark;
    public String comments;
    public String gifterSubscriptionIdentifier;
    public String gifteeSubscriptionIdentifier;
}