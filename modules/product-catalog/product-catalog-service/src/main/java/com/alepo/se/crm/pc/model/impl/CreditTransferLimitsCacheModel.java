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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.CreditTransferLimits;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CreditTransferLimits in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CreditTransferLimitsCacheModel implements CacheModel<CreditTransferLimits>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CreditTransferLimitsCacheModel))
        {
            return false;
        }
        CreditTransferLimitsCacheModel creditTransferLimitsCacheModel = (CreditTransferLimitsCacheModel) object;
        if (creditTransferLimitIndex == creditTransferLimitsCacheModel.creditTransferLimitIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, creditTransferLimitIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(47);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", creditTransferLimitIndex=");
        sb.append(creditTransferLimitIndex);
        sb.append(", creditTransferPolicyIndex=");
        sb.append(creditTransferPolicyIndex);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", limitType=");
        sb.append(limitType);
        sb.append(", minTransactionValue=");
        sb.append(minTransactionValue);
        sb.append(", maxTransactionValue=");
        sb.append(maxTransactionValue);
        sb.append(", offerId=");
        sb.append(offerId);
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
    public CreditTransferLimits toEntityModel()
    {
        CreditTransferLimitsImpl creditTransferLimitsImpl = new CreditTransferLimitsImpl();
        creditTransferLimitsImpl.setCompanyId(companyId);
        creditTransferLimitsImpl.setCreditTransferLimitIndex(creditTransferLimitIndex);
        creditTransferLimitsImpl.setCreditTransferPolicyIndex(creditTransferPolicyIndex);
        creditTransferLimitsImpl.setBankTypeIndex(bankTypeIndex);
        creditTransferLimitsImpl.setLimitType(limitType);
        creditTransferLimitsImpl.setMinTransactionValue(minTransactionValue);
        creditTransferLimitsImpl.setMaxTransactionValue(maxTransactionValue);
        if (offerId == null)
        {
            creditTransferLimitsImpl.setOfferId("");
        }
        else
        {
            creditTransferLimitsImpl.setOfferId(offerId);
        }
        if (customField1 == null)
        {
            creditTransferLimitsImpl.setCustomField1("");
        }
        else
        {
            creditTransferLimitsImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            creditTransferLimitsImpl.setCustomField2("");
        }
        else
        {
            creditTransferLimitsImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            creditTransferLimitsImpl.setCustomField3("");
        }
        else
        {
            creditTransferLimitsImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            creditTransferLimitsImpl.setCustomField4("");
        }
        else
        {
            creditTransferLimitsImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            creditTransferLimitsImpl.setCustomField5("");
        }
        else
        {
            creditTransferLimitsImpl.setCustomField5(customField5);
        }
        creditTransferLimitsImpl.setCustomNumField1(customNumField1);
        creditTransferLimitsImpl.setCustomNumField2(customNumField2);
        creditTransferLimitsImpl.setCustomNumField3(customNumField3);
        creditTransferLimitsImpl.setCustomNumField4(customNumField4);
        creditTransferLimitsImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            creditTransferLimitsImpl.setCustomDate1(null);
        }
        else
        {
            creditTransferLimitsImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            creditTransferLimitsImpl.setCustomDate2(null);
        }
        else
        {
            creditTransferLimitsImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            creditTransferLimitsImpl.setCustomDate3(null);
        }
        else
        {
            creditTransferLimitsImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            creditTransferLimitsImpl.setCustomDate4(null);
        }
        else
        {
            creditTransferLimitsImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            creditTransferLimitsImpl.setCustomDate5(null);
        }
        else
        {
            creditTransferLimitsImpl.setCustomDate5(new Date(customDate5));
        }
        creditTransferLimitsImpl.resetOriginalValues();
        return creditTransferLimitsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        creditTransferLimitIndex = objectInput.readLong();
        creditTransferPolicyIndex = objectInput.readLong();
        bankTypeIndex = objectInput.readLong();
        limitType = objectInput.readInt();
        minTransactionValue = objectInput.readFloat();
        maxTransactionValue = objectInput.readFloat();
        offerId = objectInput.readUTF();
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
        objectOutput.writeLong(creditTransferLimitIndex);
        objectOutput.writeLong(creditTransferPolicyIndex);
        objectOutput.writeLong(bankTypeIndex);
        objectOutput.writeInt(limitType);
        objectOutput.writeFloat(minTransactionValue);
        objectOutput.writeFloat(maxTransactionValue);
        if (offerId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(offerId);
        }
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
    public long creditTransferLimitIndex;
    public long creditTransferPolicyIndex;
    public long bankTypeIndex;
    public int limitType;
    public float minTransactionValue;
    public float maxTransactionValue;
    public String offerId;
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