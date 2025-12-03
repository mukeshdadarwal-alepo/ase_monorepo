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

import com.alepo.se.crm.subscriber.model.CreditLineStatement;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CreditLineStatement in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CreditLineStatementCacheModel implements CacheModel<CreditLineStatement>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CreditLineStatementCacheModel))
        {
            return false;
        }
        CreditLineStatementCacheModel creditLineStatementCacheModel = (CreditLineStatementCacheModel) object;
        if (statementIndex == creditLineStatementCacheModel.statementIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, statementIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", statementIndex=");
        sb.append(statementIndex);
        sb.append(", bankInstanceIndex=");
        sb.append(bankInstanceIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", creditLine=");
        sb.append(creditLine);
        sb.append(", performedBy=");
        sb.append(performedBy);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", transactionID=");
        sb.append(transactionID);
        sb.append(", charge=");
        sb.append(charge);
        sb.append(", reset=");
        sb.append(reset);
        sb.append(", resetBy=");
        sb.append(resetBy);
        sb.append(", feeRecovered=");
        sb.append(feeRecovered);
        sb.append(", chargeToRecover=");
        sb.append(chargeToRecover);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CreditLineStatement toEntityModel()
    {
        CreditLineStatementImpl creditLineStatementImpl = new CreditLineStatementImpl();
        creditLineStatementImpl.setCompanyId(companyId);
        creditLineStatementImpl.setStatementIndex(statementIndex);
        creditLineStatementImpl.setBankInstanceIndex(bankInstanceIndex);
        creditLineStatementImpl.setSubscriberIndex(subscriberIndex);
        creditLineStatementImpl.setCreditLine(creditLine);
        if (performedBy == null)
        {
            creditLineStatementImpl.setPerformedBy("");
        }
        else
        {
            creditLineStatementImpl.setPerformedBy(performedBy);
        }
        if (transactionDate == Long.MIN_VALUE)
        {
            creditLineStatementImpl.setTransactionDate(null);
        }
        else
        {
            creditLineStatementImpl.setTransactionDate(new Date(transactionDate));
        }
        if (expiryDate == Long.MIN_VALUE)
        {
            creditLineStatementImpl.setExpiryDate(null);
        }
        else
        {
            creditLineStatementImpl.setExpiryDate(new Date(expiryDate));
        }
        if (transactionID == null)
        {
            creditLineStatementImpl.setTransactionID("");
        }
        else
        {
            creditLineStatementImpl.setTransactionID(transactionID);
        }
        creditLineStatementImpl.setCharge(charge);
        creditLineStatementImpl.setReset(reset);
        if (resetBy == null)
        {
            creditLineStatementImpl.setResetBy("");
        }
        else
        {
            creditLineStatementImpl.setResetBy(resetBy);
        }
        creditLineStatementImpl.setFeeRecovered(feeRecovered);
        creditLineStatementImpl.setChargeToRecover(chargeToRecover);
        creditLineStatementImpl.resetOriginalValues();
        return creditLineStatementImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        statementIndex = objectInput.readLong();
        bankInstanceIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        creditLine = objectInput.readDouble();
        performedBy = objectInput.readUTF();
        transactionDate = objectInput.readLong();
        expiryDate = objectInput.readLong();
        transactionID = objectInput.readUTF();
        charge = objectInput.readDouble();
        reset = objectInput.readBoolean();
        resetBy = objectInput.readUTF();
        feeRecovered = objectInput.readBoolean();
        chargeToRecover = objectInput.readDouble();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(statementIndex);
        objectOutput.writeLong(bankInstanceIndex);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeDouble(creditLine);
        if (performedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedBy);
        }
        objectOutput.writeLong(transactionDate);
        objectOutput.writeLong(expiryDate);
        if (transactionID == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionID);
        }
        objectOutput.writeDouble(charge);
        objectOutput.writeBoolean(reset);
        if (resetBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(resetBy);
        }
        objectOutput.writeBoolean(feeRecovered);
        objectOutput.writeDouble(chargeToRecover);
    }

    public long companyId;
    public long statementIndex;
    public long bankInstanceIndex;
    public long subscriberIndex;
    public double creditLine;
    public String performedBy;
    public long transactionDate;
    public long expiryDate;
    public String transactionID;
    public double charge;
    public boolean reset;
    public String resetBy;
    public boolean feeRecovered;
    public double chargeToRecover;
}