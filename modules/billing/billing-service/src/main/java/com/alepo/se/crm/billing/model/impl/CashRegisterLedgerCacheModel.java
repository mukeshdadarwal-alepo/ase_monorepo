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
package com.alepo.se.crm.billing.model.impl;

import com.alepo.se.crm.billing.model.CashRegisterLedger;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CashRegisterLedger in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CashRegisterLedgerCacheModel implements CacheModel<CashRegisterLedger>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CashRegisterLedgerCacheModel))
        {
            return false;
        }
        CashRegisterLedgerCacheModel cashRegisterLedgerCacheModel = (CashRegisterLedgerCacheModel) object;
        if (ledgerIndex == cashRegisterLedgerCacheModel.ledgerIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, ledgerIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(35);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", ledgerIndex=");
        sb.append(ledgerIndex);
        sb.append(", cashRegisterIndex=");
        sb.append(cashRegisterIndex);
        sb.append(", cashTendered=");
        sb.append(cashTendered);
        sb.append(", transactionValue=");
        sb.append(transactionValue);
        sb.append(", changeReturned=");
        sb.append(changeReturned);
        sb.append(", balance=");
        sb.append(balance);
        sb.append(", transactionType=");
        sb.append(transactionType);
        sb.append(", transactionBy=");
        sb.append(transactionBy);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", remarks=");
        sb.append(remarks);
        sb.append(", subscriberId=");
        sb.append(subscriberId);
        sb.append(", paymentMethod=");
        sb.append(paymentMethod);
        sb.append(", operation=");
        sb.append(operation);
        sb.append(", reference=");
        sb.append(reference);
        sb.append(", adjustmentType=");
        sb.append(adjustmentType);
        sb.append(", number=");
        sb.append(number);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CashRegisterLedger toEntityModel()
    {
        CashRegisterLedgerImpl cashRegisterLedgerImpl = new CashRegisterLedgerImpl();
        cashRegisterLedgerImpl.setCompanyId(companyId);
        cashRegisterLedgerImpl.setLedgerIndex(ledgerIndex);
        cashRegisterLedgerImpl.setCashRegisterIndex(cashRegisterIndex);
        cashRegisterLedgerImpl.setCashTendered(cashTendered);
        cashRegisterLedgerImpl.setTransactionValue(transactionValue);
        cashRegisterLedgerImpl.setChangeReturned(changeReturned);
        cashRegisterLedgerImpl.setBalance(balance);
        if (transactionType == null)
        {
            cashRegisterLedgerImpl.setTransactionType("");
        }
        else
        {
            cashRegisterLedgerImpl.setTransactionType(transactionType);
        }
        if (transactionBy == null)
        {
            cashRegisterLedgerImpl.setTransactionBy("");
        }
        else
        {
            cashRegisterLedgerImpl.setTransactionBy(transactionBy);
        }
        if (transactionDate == Long.MIN_VALUE)
        {
            cashRegisterLedgerImpl.setTransactionDate(null);
        }
        else
        {
            cashRegisterLedgerImpl.setTransactionDate(new Date(transactionDate));
        }
        if (remarks == null)
        {
            cashRegisterLedgerImpl.setRemarks("");
        }
        else
        {
            cashRegisterLedgerImpl.setRemarks(remarks);
        }
        if (subscriberId == null)
        {
            cashRegisterLedgerImpl.setSubscriberId("");
        }
        else
        {
            cashRegisterLedgerImpl.setSubscriberId(subscriberId);
        }
        cashRegisterLedgerImpl.setPaymentMethod(paymentMethod);
        if (operation == null)
        {
            cashRegisterLedgerImpl.setOperation("");
        }
        else
        {
            cashRegisterLedgerImpl.setOperation(operation);
        }
        cashRegisterLedgerImpl.setReference(reference);
        if (adjustmentType == null)
        {
            cashRegisterLedgerImpl.setAdjustmentType("");
        }
        else
        {
            cashRegisterLedgerImpl.setAdjustmentType(adjustmentType);
        }
        if (number == null)
        {
            cashRegisterLedgerImpl.setNumber("");
        }
        else
        {
            cashRegisterLedgerImpl.setNumber(number);
        }
        cashRegisterLedgerImpl.resetOriginalValues();
        return cashRegisterLedgerImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        ledgerIndex = objectInput.readLong();
        cashRegisterIndex = objectInput.readLong();
        cashTendered = objectInput.readDouble();
        transactionValue = objectInput.readDouble();
        changeReturned = objectInput.readDouble();
        balance = objectInput.readDouble();
        transactionType = objectInput.readUTF();
        transactionBy = objectInput.readUTF();
        transactionDate = objectInput.readLong();
        remarks = objectInput.readUTF();
        subscriberId = objectInput.readUTF();
        paymentMethod = objectInput.readInt();
        operation = objectInput.readUTF();
        reference = objectInput.readInt();
        adjustmentType = objectInput.readUTF();
        number = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(ledgerIndex);
        objectOutput.writeLong(cashRegisterIndex);
        objectOutput.writeDouble(cashTendered);
        objectOutput.writeDouble(transactionValue);
        objectOutput.writeDouble(changeReturned);
        objectOutput.writeDouble(balance);
        if (transactionType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionType);
        }
        if (transactionBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionBy);
        }
        objectOutput.writeLong(transactionDate);
        if (remarks == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remarks);
        }
        if (subscriberId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberId);
        }
        objectOutput.writeInt(paymentMethod);
        if (operation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operation);
        }
        objectOutput.writeInt(reference);
        if (adjustmentType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(adjustmentType);
        }
        if (number == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(number);
        }
    }

    public long companyId;
    public long ledgerIndex;
    public long cashRegisterIndex;
    public double cashTendered;
    public double transactionValue;
    public double changeReturned;
    public double balance;
    public String transactionType;
    public String transactionBy;
    public long transactionDate;
    public String remarks;
    public String subscriberId;
    public int paymentMethod;
    public String operation;
    public int reference;
    public String adjustmentType;
    public String number;
}