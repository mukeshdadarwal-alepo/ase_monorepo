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

import com.alepo.se.crm.subscriber.model.FinancialTransactions;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing FinancialTransactions in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class FinancialTransactionsCacheModel implements CacheModel<FinancialTransactions>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof FinancialTransactionsCacheModel))
        {
            return false;
        }
        FinancialTransactionsCacheModel financialTransactionsCacheModel = (FinancialTransactionsCacheModel) object;
        if (financialTransactionIndex == financialTransactionsCacheModel.financialTransactionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, financialTransactionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(59);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", financialTransactionIndex=");
        sb.append(financialTransactionIndex);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", operationEventIndex=");
        sb.append(operationEventIndex);
        sb.append(", balance=");
        sb.append(balance);
        sb.append(", totalInPreferredCurrency=");
        sb.append(totalInPreferredCurrency);
        sb.append(", transType=");
        sb.append(transType);
        sb.append(", reference=");
        sb.append(reference);
        sb.append(", total=");
        sb.append(total);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", performedBy=");
        sb.append(performedBy);
        sb.append(", customInfo1=");
        sb.append(customInfo1);
        sb.append(", customInfo2=");
        sb.append(customInfo2);
        sb.append(", customInfo3=");
        sb.append(customInfo3);
        sb.append(", customInfo4=");
        sb.append(customInfo4);
        sb.append(", customInfo5=");
        sb.append(customInfo5);
        sb.append(", customNumField1=");
        sb.append(customNumField1);
        sb.append(", customNumField2=");
        sb.append(customNumField2);
        sb.append(", customNumField3=");
        sb.append(customNumField3);
        sb.append(", customNumField4=");
        sb.append(customNumField4);
        sb.append(", customNumField5=");
        sb.append(customNumField5);
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", customDate3=");
        sb.append(customDate3);
        sb.append(", customDate4=");
        sb.append(customDate4);
        sb.append(", customDate5=");
        sb.append(customDate5);
        sb.append(", status=");
        sb.append(status);
        sb.append(", lastUpdateDate=");
        sb.append(lastUpdateDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public FinancialTransactions toEntityModel()
    {
        FinancialTransactionsImpl financialTransactionsImpl = new FinancialTransactionsImpl();
        financialTransactionsImpl.setCompanyId(companyId);
        financialTransactionsImpl.setFinancialTransactionIndex(financialTransactionIndex);
        if (createDate == Long.MIN_VALUE)
        {
            financialTransactionsImpl.setCreateDate(null);
        }
        else
        {
            financialTransactionsImpl.setCreateDate(new Date(createDate));
        }
        financialTransactionsImpl.setSubscriberIndex(subscriberIndex);
        financialTransactionsImpl.setOperationEventIndex(operationEventIndex);
        financialTransactionsImpl.setBalance(balance);
        financialTransactionsImpl.setTotalInPreferredCurrency(totalInPreferredCurrency);
        financialTransactionsImpl.setTransType(transType);
        financialTransactionsImpl.setReference(reference);
        financialTransactionsImpl.setTotal(total);
        if (remark == null)
        {
            financialTransactionsImpl.setRemark("");
        }
        else
        {
            financialTransactionsImpl.setRemark(remark);
        }
        if (performedBy == null)
        {
            financialTransactionsImpl.setPerformedBy("");
        }
        else
        {
            financialTransactionsImpl.setPerformedBy(performedBy);
        }
        if (customInfo1 == null)
        {
            financialTransactionsImpl.setCustomInfo1("");
        }
        else
        {
            financialTransactionsImpl.setCustomInfo1(customInfo1);
        }
        if (customInfo2 == null)
        {
            financialTransactionsImpl.setCustomInfo2("");
        }
        else
        {
            financialTransactionsImpl.setCustomInfo2(customInfo2);
        }
        if (customInfo3 == null)
        {
            financialTransactionsImpl.setCustomInfo3("");
        }
        else
        {
            financialTransactionsImpl.setCustomInfo3(customInfo3);
        }
        if (customInfo4 == null)
        {
            financialTransactionsImpl.setCustomInfo4("");
        }
        else
        {
            financialTransactionsImpl.setCustomInfo4(customInfo4);
        }
        if (customInfo5 == null)
        {
            financialTransactionsImpl.setCustomInfo5("");
        }
        else
        {
            financialTransactionsImpl.setCustomInfo5(customInfo5);
        }
        financialTransactionsImpl.setCustomNumField1(customNumField1);
        financialTransactionsImpl.setCustomNumField2(customNumField2);
        financialTransactionsImpl.setCustomNumField3(customNumField3);
        financialTransactionsImpl.setCustomNumField4(customNumField4);
        financialTransactionsImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            financialTransactionsImpl.setCustomDate1(null);
        }
        else
        {
            financialTransactionsImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            financialTransactionsImpl.setCustomDate2(null);
        }
        else
        {
            financialTransactionsImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            financialTransactionsImpl.setCustomDate3(null);
        }
        else
        {
            financialTransactionsImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            financialTransactionsImpl.setCustomDate4(null);
        }
        else
        {
            financialTransactionsImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            financialTransactionsImpl.setCustomDate5(null);
        }
        else
        {
            financialTransactionsImpl.setCustomDate5(new Date(customDate5));
        }
        financialTransactionsImpl.setStatus(status);
        if (lastUpdateDate == Long.MIN_VALUE)
        {
            financialTransactionsImpl.setLastUpdateDate(null);
        }
        else
        {
            financialTransactionsImpl.setLastUpdateDate(new Date(lastUpdateDate));
        }
        financialTransactionsImpl.resetOriginalValues();
        return financialTransactionsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        financialTransactionIndex = objectInput.readLong();
        createDate = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        operationEventIndex = objectInput.readLong();
        balance = objectInput.readDouble();
        totalInPreferredCurrency = objectInput.readDouble();
        transType = objectInput.readLong();
        reference = objectInput.readLong();
        total = objectInput.readDouble();
        remark = objectInput.readUTF();
        performedBy = objectInput.readUTF();
        customInfo1 = objectInput.readUTF();
        customInfo2 = objectInput.readUTF();
        customInfo3 = objectInput.readUTF();
        customInfo4 = objectInput.readUTF();
        customInfo5 = objectInput.readUTF();
        customNumField1 = objectInput.readLong();
        customNumField2 = objectInput.readLong();
        customNumField3 = objectInput.readLong();
        customNumField4 = objectInput.readLong();
        customNumField5 = objectInput.readLong();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
        status = objectInput.readInt();
        lastUpdateDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(financialTransactionIndex);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(operationEventIndex);
        objectOutput.writeDouble(balance);
        objectOutput.writeDouble(totalInPreferredCurrency);
        objectOutput.writeLong(transType);
        objectOutput.writeLong(reference);
        objectOutput.writeDouble(total);
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        if (performedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedBy);
        }
        if (customInfo1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo1);
        }
        if (customInfo2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo2);
        }
        if (customInfo3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo3);
        }
        if (customInfo4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo4);
        }
        if (customInfo5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customInfo5);
        }
        objectOutput.writeLong(customNumField1);
        objectOutput.writeLong(customNumField2);
        objectOutput.writeLong(customNumField3);
        objectOutput.writeLong(customNumField4);
        objectOutput.writeLong(customNumField5);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
        objectOutput.writeInt(status);
        objectOutput.writeLong(lastUpdateDate);
    }

    public long companyId;
    public long financialTransactionIndex;
    public long createDate;
    public long subscriberIndex;
    public long operationEventIndex;
    public double balance;
    public double totalInPreferredCurrency;
    public long transType;
    public long reference;
    public double total;
    public String remark;
    public String performedBy;
    public String customInfo1;
    public String customInfo2;
    public String customInfo3;
    public String customInfo4;
    public String customInfo5;
    public long customNumField1;
    public long customNumField2;
    public long customNumField3;
    public long customNumField4;
    public long customNumField5;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
    public int status;
    public long lastUpdateDate;
}