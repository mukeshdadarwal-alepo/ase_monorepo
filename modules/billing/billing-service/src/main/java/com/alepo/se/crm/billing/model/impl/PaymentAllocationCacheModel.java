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

import com.alepo.se.crm.billing.model.PaymentAllocation;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PaymentAllocation in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PaymentAllocationCacheModel implements CacheModel<PaymentAllocation>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PaymentAllocationCacheModel))
        {
            return false;
        }
        PaymentAllocationCacheModel paymentAllocationCacheModel = (PaymentAllocationCacheModel) object;
        if (paymentAllocationIndex == paymentAllocationCacheModel.paymentAllocationIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, paymentAllocationIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(53);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", paymentAllocationIndex=");
        sb.append(paymentAllocationIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", paymentIndex=");
        sb.append(paymentIndex);
        sb.append(", billIndex=");
        sb.append(billIndex);
        sb.append(", debitPaymentIndex=");
        sb.append(debitPaymentIndex);
        sb.append(", allocatedAmount=");
        sb.append(allocatedAmount);
        sb.append(", billDueDate=");
        sb.append(billDueDate);
        sb.append(", paymentDate=");
        sb.append(paymentDate);
        sb.append(", discrepancyAdjusted=");
        sb.append(discrepancyAdjusted);
        sb.append(", adjustedGlCode=");
        sb.append(adjustedGlCode);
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
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PaymentAllocation toEntityModel()
    {
        PaymentAllocationImpl paymentAllocationImpl = new PaymentAllocationImpl();
        paymentAllocationImpl.setCompanyId(companyId);
        paymentAllocationImpl.setPaymentAllocationIndex(paymentAllocationIndex);
        paymentAllocationImpl.setUserIndex(userIndex);
        paymentAllocationImpl.setPaymentIndex(paymentIndex);
        paymentAllocationImpl.setBillIndex(billIndex);
        paymentAllocationImpl.setDebitPaymentIndex(debitPaymentIndex);
        paymentAllocationImpl.setAllocatedAmount(allocatedAmount);
        if (billDueDate == Long.MIN_VALUE)
        {
            paymentAllocationImpl.setBillDueDate(null);
        }
        else
        {
            paymentAllocationImpl.setBillDueDate(new Date(billDueDate));
        }
        if (paymentDate == Long.MIN_VALUE)
        {
            paymentAllocationImpl.setPaymentDate(null);
        }
        else
        {
            paymentAllocationImpl.setPaymentDate(new Date(paymentDate));
        }
        paymentAllocationImpl.setDiscrepancyAdjusted(discrepancyAdjusted);
        paymentAllocationImpl.setAdjustedGlCode(adjustedGlCode);
        if (customField1 == null)
        {
            paymentAllocationImpl.setCustomField1("");
        }
        else
        {
            paymentAllocationImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            paymentAllocationImpl.setCustomField2("");
        }
        else
        {
            paymentAllocationImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            paymentAllocationImpl.setCustomField3("");
        }
        else
        {
            paymentAllocationImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            paymentAllocationImpl.setCustomField4("");
        }
        else
        {
            paymentAllocationImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            paymentAllocationImpl.setCustomField5("");
        }
        else
        {
            paymentAllocationImpl.setCustomField5(customField5);
        }
        paymentAllocationImpl.setCustomNumField1(customNumField1);
        paymentAllocationImpl.setCustomNumField2(customNumField2);
        paymentAllocationImpl.setCustomNumField3(customNumField3);
        paymentAllocationImpl.setCustomNumField4(customNumField4);
        paymentAllocationImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            paymentAllocationImpl.setCustomDate1(null);
        }
        else
        {
            paymentAllocationImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            paymentAllocationImpl.setCustomDate2(null);
        }
        else
        {
            paymentAllocationImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            paymentAllocationImpl.setCustomDate3(null);
        }
        else
        {
            paymentAllocationImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            paymentAllocationImpl.setCustomDate4(null);
        }
        else
        {
            paymentAllocationImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            paymentAllocationImpl.setCustomDate5(null);
        }
        else
        {
            paymentAllocationImpl.setCustomDate5(new Date(customDate5));
        }
        paymentAllocationImpl.resetOriginalValues();
        return paymentAllocationImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        paymentAllocationIndex = objectInput.readLong();
        userIndex = objectInput.readLong();
        paymentIndex = objectInput.readLong();
        billIndex = objectInput.readLong();
        debitPaymentIndex = objectInput.readLong();
        allocatedAmount = objectInput.readDouble();
        billDueDate = objectInput.readLong();
        paymentDate = objectInput.readLong();
        discrepancyAdjusted = objectInput.readInt();
        adjustedGlCode = objectInput.readInt();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readDouble();
        customNumField2 = objectInput.readDouble();
        customNumField3 = objectInput.readDouble();
        customNumField4 = objectInput.readDouble();
        customNumField5 = objectInput.readDouble();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(paymentAllocationIndex);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(paymentIndex);
        objectOutput.writeLong(billIndex);
        objectOutput.writeLong(debitPaymentIndex);
        objectOutput.writeDouble(allocatedAmount);
        objectOutput.writeLong(billDueDate);
        objectOutput.writeLong(paymentDate);
        objectOutput.writeInt(discrepancyAdjusted);
        objectOutput.writeInt(adjustedGlCode);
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
        objectOutput.writeDouble(customNumField1);
        objectOutput.writeDouble(customNumField2);
        objectOutput.writeDouble(customNumField3);
        objectOutput.writeDouble(customNumField4);
        objectOutput.writeDouble(customNumField5);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
    }

    public long companyId;
    public long paymentAllocationIndex;
    public long userIndex;
    public long paymentIndex;
    public long billIndex;
    public long debitPaymentIndex;
    public double allocatedAmount;
    public long billDueDate;
    public long paymentDate;
    public int discrepancyAdjusted;
    public int adjustedGlCode;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public double customNumField1;
    public double customNumField2;
    public double customNumField3;
    public double customNumField4;
    public double customNumField5;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
}