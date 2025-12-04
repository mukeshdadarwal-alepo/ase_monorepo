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

import com.alepo.se.crm.billing.model.Bills;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Bills in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillsCacheModel implements CacheModel<Bills>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BillsCacheModel))
        {
            return false;
        }
        BillsCacheModel billsCacheModel = (BillsCacheModel) object;
        if (billIndex == billsCacheModel.billIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, billIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(87);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", billIndex=");
        sb.append(billIndex);
        sb.append(", billType=");
        sb.append(billType);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", paymentNumber=");
        sb.append(paymentNumber);
        sb.append(", billStartDate=");
        sb.append(billStartDate);
        sb.append(", billEndDate=");
        sb.append(billEndDate);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", emailed=");
        sb.append(emailed);
        sb.append(", charged=");
        sb.append(charged);
        sb.append(", emailedSessions=");
        sb.append(emailedSessions);
        sb.append(", exported1=");
        sb.append(exported1);
        sb.append(", exported2=");
        sb.append(exported2);
        sb.append(", paymentBalance=");
        sb.append(paymentBalance);
        sb.append(", total=");
        sb.append(total);
        sb.append(", subTotal=");
        sb.append(subTotal);
        sb.append(", exported3=");
        sb.append(exported3);
        sb.append(", dueDate=");
        sb.append(dueDate);
        sb.append(", invoicePath=");
        sb.append(invoicePath);
        sb.append(", preferredCurrency=");
        sb.append(preferredCurrency);
        sb.append(", totalForeignCurrencyCharge=");
        sb.append(totalForeignCurrencyCharge);
        sb.append(", toForeignCurrencyExchRate=");
        sb.append(toForeignCurrencyExchRate);
        sb.append(", fromForeignCurrencyExchRate=");
        sb.append(fromForeignCurrencyExchRate);
        sb.append(", foreignCurrencyTotal=");
        sb.append(foreignCurrencyTotal);
        sb.append(", foreignCurrencySubTotal=");
        sb.append(foreignCurrencySubTotal);
        sb.append(", unpaidAmount=");
        sb.append(unpaidAmount);
        sb.append(", payBydate=");
        sb.append(payBydate);
        sb.append(", sendForAllocation=");
        sb.append(sendForAllocation);
        sb.append(", status=");
        sb.append(status);
        sb.append(", referenceBillIndex=");
        sb.append(referenceBillIndex);
        sb.append(", customField1=");
        sb.append(customField1);
        sb.append(", customField2=");
        sb.append(customField2);
        sb.append(", customField3=");
        sb.append(customField3);
        sb.append(", customField4=");
        sb.append(customField4);
        sb.append(", customField5=");
        sb.append(customField5);
        sb.append(", lastUpdateDate=");
        sb.append(lastUpdateDate);
        sb.append(", externalRefNo=");
        sb.append(externalRefNo);
        sb.append(", usagePeriodStartDate=");
        sb.append(usagePeriodStartDate);
        sb.append(", usagePeriodEndDate=");
        sb.append(usagePeriodEndDate);
        sb.append(", srcAcctIndex=");
        sb.append(srcAcctIndex);
        sb.append(", descAcctIndex=");
        sb.append(descAcctIndex);
        sb.append(", billingFunctionalCode=");
        sb.append(billingFunctionalCode);
        sb.append(", billTestTargetIndex=");
        sb.append(billTestTargetIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Bills toEntityModel()
    {
        BillsImpl billsImpl = new BillsImpl();
        billsImpl.setCompanyId(companyId);
        billsImpl.setBillIndex(billIndex);
        billsImpl.setBillType(billType);
        billsImpl.setUserIndex(userIndex);
        billsImpl.setPaymentNumber(paymentNumber);
        if (billStartDate == Long.MIN_VALUE)
        {
            billsImpl.setBillStartDate(null);
        }
        else
        {
            billsImpl.setBillStartDate(new Date(billStartDate));
        }
        if (billEndDate == Long.MIN_VALUE)
        {
            billsImpl.setBillEndDate(null);
        }
        else
        {
            billsImpl.setBillEndDate(new Date(billEndDate));
        }
        if (createDate == Long.MIN_VALUE)
        {
            billsImpl.setCreateDate(null);
        }
        else
        {
            billsImpl.setCreateDate(new Date(createDate));
        }
        billsImpl.setEmailed(emailed);
        billsImpl.setCharged(charged);
        billsImpl.setEmailedSessions(emailedSessions);
        billsImpl.setExported1(exported1);
        billsImpl.setExported2(exported2);
        billsImpl.setPaymentBalance(paymentBalance);
        billsImpl.setTotal(total);
        billsImpl.setSubTotal(subTotal);
        billsImpl.setExported3(exported3);
        if (dueDate == Long.MIN_VALUE)
        {
            billsImpl.setDueDate(null);
        }
        else
        {
            billsImpl.setDueDate(new Date(dueDate));
        }
        if (invoicePath == null)
        {
            billsImpl.setInvoicePath("");
        }
        else
        {
            billsImpl.setInvoicePath(invoicePath);
        }
        if (preferredCurrency == null)
        {
            billsImpl.setPreferredCurrency("");
        }
        else
        {
            billsImpl.setPreferredCurrency(preferredCurrency);
        }
        billsImpl.setTotalForeignCurrencyCharge(totalForeignCurrencyCharge);
        billsImpl.setToForeignCurrencyExchRate(toForeignCurrencyExchRate);
        billsImpl.setFromForeignCurrencyExchRate(fromForeignCurrencyExchRate);
        billsImpl.setForeignCurrencyTotal(foreignCurrencyTotal);
        billsImpl.setForeignCurrencySubTotal(foreignCurrencySubTotal);
        billsImpl.setUnpaidAmount(unpaidAmount);
        if (payBydate == Long.MIN_VALUE)
        {
            billsImpl.setPayBydate(null);
        }
        else
        {
            billsImpl.setPayBydate(new Date(payBydate));
        }
        billsImpl.setSendForAllocation(sendForAllocation);
        billsImpl.setStatus(status);
        billsImpl.setReferenceBillIndex(referenceBillIndex);
        if (customField1 == null)
        {
            billsImpl.setCustomField1("");
        }
        else
        {
            billsImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            billsImpl.setCustomField2("");
        }
        else
        {
            billsImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            billsImpl.setCustomField3("");
        }
        else
        {
            billsImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            billsImpl.setCustomField4("");
        }
        else
        {
            billsImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            billsImpl.setCustomField5("");
        }
        else
        {
            billsImpl.setCustomField5(customField5);
        }
        if (lastUpdateDate == Long.MIN_VALUE)
        {
            billsImpl.setLastUpdateDate(null);
        }
        else
        {
            billsImpl.setLastUpdateDate(new Date(lastUpdateDate));
        }
        if (externalRefNo == null)
        {
            billsImpl.setExternalRefNo("");
        }
        else
        {
            billsImpl.setExternalRefNo(externalRefNo);
        }
        if (usagePeriodStartDate == Long.MIN_VALUE)
        {
            billsImpl.setUsagePeriodStartDate(null);
        }
        else
        {
            billsImpl.setUsagePeriodStartDate(new Date(usagePeriodStartDate));
        }
        if (usagePeriodEndDate == Long.MIN_VALUE)
        {
            billsImpl.setUsagePeriodEndDate(null);
        }
        else
        {
            billsImpl.setUsagePeriodEndDate(new Date(usagePeriodEndDate));
        }
        billsImpl.setSrcAcctIndex(srcAcctIndex);
        billsImpl.setDescAcctIndex(descAcctIndex);
        billsImpl.setBillingFunctionalCode(billingFunctionalCode);
        billsImpl.setBillTestTargetIndex(billTestTargetIndex);
        billsImpl.resetOriginalValues();
        return billsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        billIndex = objectInput.readLong();
        billType = objectInput.readInt();
        userIndex = objectInput.readLong();
        paymentNumber = objectInput.readInt();
        billStartDate = objectInput.readLong();
        billEndDate = objectInput.readLong();
        createDate = objectInput.readLong();
        emailed = objectInput.readBoolean();
        charged = objectInput.readBoolean();
        emailedSessions = objectInput.readBoolean();
        exported1 = objectInput.readBoolean();
        exported2 = objectInput.readBoolean();
        paymentBalance = objectInput.readDouble();
        total = objectInput.readDouble();
        subTotal = objectInput.readDouble();
        exported3 = objectInput.readInt();
        dueDate = objectInput.readLong();
        invoicePath = objectInput.readUTF();
        preferredCurrency = objectInput.readUTF();
        totalForeignCurrencyCharge = objectInput.readFloat();
        toForeignCurrencyExchRate = objectInput.readFloat();
        fromForeignCurrencyExchRate = objectInput.readFloat();
        foreignCurrencyTotal = objectInput.readDouble();
        foreignCurrencySubTotal = objectInput.readDouble();
        unpaidAmount = objectInput.readDouble();
        payBydate = objectInput.readLong();
        sendForAllocation = objectInput.readBoolean();
        status = objectInput.readInt();
        referenceBillIndex = objectInput.readInt();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        lastUpdateDate = objectInput.readLong();
        externalRefNo = objectInput.readUTF();
        usagePeriodStartDate = objectInput.readLong();
        usagePeriodEndDate = objectInput.readLong();
        srcAcctIndex = objectInput.readInt();
        descAcctIndex = objectInput.readInt();
        billingFunctionalCode = objectInput.readInt();
        billTestTargetIndex = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(billIndex);
        objectOutput.writeInt(billType);
        objectOutput.writeLong(userIndex);
        objectOutput.writeInt(paymentNumber);
        objectOutput.writeLong(billStartDate);
        objectOutput.writeLong(billEndDate);
        objectOutput.writeLong(createDate);
        objectOutput.writeBoolean(emailed);
        objectOutput.writeBoolean(charged);
        objectOutput.writeBoolean(emailedSessions);
        objectOutput.writeBoolean(exported1);
        objectOutput.writeBoolean(exported2);
        objectOutput.writeDouble(paymentBalance);
        objectOutput.writeDouble(total);
        objectOutput.writeDouble(subTotal);
        objectOutput.writeInt(exported3);
        objectOutput.writeLong(dueDate);
        if (invoicePath == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(invoicePath);
        }
        if (preferredCurrency == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(preferredCurrency);
        }
        objectOutput.writeFloat(totalForeignCurrencyCharge);
        objectOutput.writeFloat(toForeignCurrencyExchRate);
        objectOutput.writeFloat(fromForeignCurrencyExchRate);
        objectOutput.writeDouble(foreignCurrencyTotal);
        objectOutput.writeDouble(foreignCurrencySubTotal);
        objectOutput.writeDouble(unpaidAmount);
        objectOutput.writeLong(payBydate);
        objectOutput.writeBoolean(sendForAllocation);
        objectOutput.writeInt(status);
        objectOutput.writeInt(referenceBillIndex);
        if (customField1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField1);
        }
        if (customField2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField2);
        }
        if (customField3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField3);
        }
        if (customField4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField4);
        }
        if (customField5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField5);
        }
        objectOutput.writeLong(lastUpdateDate);
        if (externalRefNo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(externalRefNo);
        }
        objectOutput.writeLong(usagePeriodStartDate);
        objectOutput.writeLong(usagePeriodEndDate);
        objectOutput.writeInt(srcAcctIndex);
        objectOutput.writeInt(descAcctIndex);
        objectOutput.writeInt(billingFunctionalCode);
        objectOutput.writeInt(billTestTargetIndex);
    }

    public long companyId;
    public long billIndex;
    public int billType;
    public long userIndex;
    public int paymentNumber;
    public long billStartDate;
    public long billEndDate;
    public long createDate;
    public boolean emailed;
    public boolean charged;
    public boolean emailedSessions;
    public boolean exported1;
    public boolean exported2;
    public double paymentBalance;
    public double total;
    public double subTotal;
    public int exported3;
    public long dueDate;
    public String invoicePath;
    public String preferredCurrency;
    public float totalForeignCurrencyCharge;
    public float toForeignCurrencyExchRate;
    public float fromForeignCurrencyExchRate;
    public double foreignCurrencyTotal;
    public double foreignCurrencySubTotal;
    public double unpaidAmount;
    public long payBydate;
    public boolean sendForAllocation;
    public int status;
    public int referenceBillIndex;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public long lastUpdateDate;
    public String externalRefNo;
    public long usagePeriodStartDate;
    public long usagePeriodEndDate;
    public int srcAcctIndex;
    public int descAcctIndex;
    public int billingFunctionalCode;
    public int billTestTargetIndex;
}