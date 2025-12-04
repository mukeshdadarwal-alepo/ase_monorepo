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

import com.alepo.se.crm.subscriber.model.RecurringGiftTransfer;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing RecurringGiftTransfer in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RecurringGiftTransferCacheModel implements CacheModel<RecurringGiftTransfer>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RecurringGiftTransferCacheModel))
        {
            return false;
        }
        RecurringGiftTransferCacheModel recurringGiftTransferCacheModel = (RecurringGiftTransferCacheModel) object;
        if (recurringGiftTransferIndex == recurringGiftTransferCacheModel.recurringGiftTransferIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, recurringGiftTransferIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recurringGiftTransferIndex=");
        sb.append(recurringGiftTransferIndex);
        sb.append(", gifterSubscriptionIdentifier=");
        sb.append(gifterSubscriptionIdentifier);
        sb.append(", gifterSubscriberIndex=");
        sb.append(gifterSubscriberIndex);
        sb.append(", gifteeSubscriptionIdentifier=");
        sb.append(gifteeSubscriptionIdentifier);
        sb.append(", gifteeSubscriberIndex=");
        sb.append(gifteeSubscriberIndex);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", amountToTransfer=");
        sb.append(amountToTransfer);
        sb.append(", unit=");
        sb.append(unit);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", Custominfo1=");
        sb.append(Custominfo1);
        sb.append(", Custominfo2=");
        sb.append(Custominfo2);
        sb.append(", accType=");
        sb.append(accType);
        sb.append(", comments=");
        sb.append(comments);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RecurringGiftTransfer toEntityModel()
    {
        RecurringGiftTransferImpl recurringGiftTransferImpl = new RecurringGiftTransferImpl();
        recurringGiftTransferImpl.setCompanyId(companyId);
        recurringGiftTransferImpl.setRecurringGiftTransferIndex(recurringGiftTransferIndex);
        if (gifterSubscriptionIdentifier == null)
        {
            recurringGiftTransferImpl.setGifterSubscriptionIdentifier("");
        }
        else
        {
            recurringGiftTransferImpl.setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
        }
        recurringGiftTransferImpl.setGifterSubscriberIndex(gifterSubscriberIndex);
        if (gifteeSubscriptionIdentifier == null)
        {
            recurringGiftTransferImpl.setGifteeSubscriptionIdentifier("");
        }
        else
        {
            recurringGiftTransferImpl.setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
        }
        recurringGiftTransferImpl.setGifteeSubscriberIndex(gifteeSubscriberIndex);
        recurringGiftTransferImpl.setBankTypeIndex(bankTypeIndex);
        recurringGiftTransferImpl.setAmountToTransfer(amountToTransfer);
        if (unit == null)
        {
            recurringGiftTransferImpl.setUnit("");
        }
        else
        {
            recurringGiftTransferImpl.setUnit(unit);
        }
        if (transactionDate == Long.MIN_VALUE)
        {
            recurringGiftTransferImpl.setTransactionDate(null);
        }
        else
        {
            recurringGiftTransferImpl.setTransactionDate(new Date(transactionDate));
        }
        if (Custominfo1 == null)
        {
            recurringGiftTransferImpl.setCustominfo1("");
        }
        else
        {
            recurringGiftTransferImpl.setCustominfo1(Custominfo1);
        }
        if (Custominfo2 == null)
        {
            recurringGiftTransferImpl.setCustominfo2("");
        }
        else
        {
            recurringGiftTransferImpl.setCustominfo2(Custominfo2);
        }
        if (accType == null)
        {
            recurringGiftTransferImpl.setAccType("");
        }
        else
        {
            recurringGiftTransferImpl.setAccType(accType);
        }
        if (comments == null)
        {
            recurringGiftTransferImpl.setComments("");
        }
        else
        {
            recurringGiftTransferImpl.setComments(comments);
        }
        recurringGiftTransferImpl.resetOriginalValues();
        return recurringGiftTransferImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recurringGiftTransferIndex = objectInput.readLong();
        gifterSubscriptionIdentifier = objectInput.readUTF();
        gifterSubscriberIndex = objectInput.readLong();
        gifteeSubscriptionIdentifier = objectInput.readUTF();
        gifteeSubscriberIndex = objectInput.readLong();
        bankTypeIndex = objectInput.readLong();
        amountToTransfer = objectInput.readLong();
        unit = objectInput.readUTF();
        transactionDate = objectInput.readLong();
        Custominfo1 = objectInput.readUTF();
        Custominfo2 = objectInput.readUTF();
        accType = objectInput.readUTF();
        comments = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recurringGiftTransferIndex);
        if (gifterSubscriptionIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(gifterSubscriptionIdentifier);
        }
        objectOutput.writeLong(gifterSubscriberIndex);
        if (gifteeSubscriptionIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(gifteeSubscriptionIdentifier);
        }
        objectOutput.writeLong(gifteeSubscriberIndex);
        objectOutput.writeLong(bankTypeIndex);
        objectOutput.writeLong(amountToTransfer);
        if (unit == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(unit);
        }
        objectOutput.writeLong(transactionDate);
        if (Custominfo1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(Custominfo1);
        }
        if (Custominfo2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(Custominfo2);
        }
        if (accType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(accType);
        }
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
    }

    public long companyId;
    public long recurringGiftTransferIndex;
    public String gifterSubscriptionIdentifier;
    public long gifterSubscriberIndex;
    public String gifteeSubscriptionIdentifier;
    public long gifteeSubscriberIndex;
    public long bankTypeIndex;
    public long amountToTransfer;
    public String unit;
    public long transactionDate;
    public String Custominfo1;
    public String Custominfo2;
    public String accType;
    public String comments;
}