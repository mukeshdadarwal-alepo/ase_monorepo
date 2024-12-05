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
package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.reseller.model.AffiliateAllowances;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing AffiliateAllowances in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AffiliateAllowancesCacheModel implements CacheModel<AffiliateAllowances>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AffiliateAllowancesCacheModel))
        {
            return false;
        }
        AffiliateAllowancesCacheModel affiliateAllowancesCacheModel = (AffiliateAllowancesCacheModel) object;
        if (bankInstanceIndex == affiliateAllowancesCacheModel.bankInstanceIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, bankInstanceIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(31);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", bankInstanceIndex=");
        sb.append(bankInstanceIndex);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", balance=");
        sb.append(balance);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", validityDate=");
        sb.append(validityDate);
        sb.append(", creditLimit=");
        sb.append(creditLimit);
        sb.append(", isUnlimitedBank=");
        sb.append(isUnlimitedBank);
        sb.append(", customInfo1=");
        sb.append(customInfo1);
        sb.append(", customInfo2=");
        sb.append(customInfo2);
        sb.append(", customInfo3=");
        sb.append(customInfo3);
        sb.append(", customInfo4=");
        sb.append(customInfo4);
        sb.append(", customNumField1=");
        sb.append(customNumField1);
        sb.append(", customNumField2=");
        sb.append(customNumField2);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AffiliateAllowances toEntityModel()
    {
        AffiliateAllowancesImpl affiliateAllowancesImpl = new AffiliateAllowancesImpl();
        affiliateAllowancesImpl.setCompanyId(companyId);
        affiliateAllowancesImpl.setBankInstanceIndex(bankInstanceIndex);
        affiliateAllowancesImpl.setAffiliateIndex(affiliateIndex);
        affiliateAllowancesImpl.setBankTypeIndex(bankTypeIndex);
        affiliateAllowancesImpl.setBalance(balance);
        if (startDate == Long.MIN_VALUE)
        {
            affiliateAllowancesImpl.setStartDate(null);
        }
        else
        {
            affiliateAllowancesImpl.setStartDate(new Date(startDate));
        }
        if (validityDate == Long.MIN_VALUE)
        {
            affiliateAllowancesImpl.setValidityDate(null);
        }
        else
        {
            affiliateAllowancesImpl.setValidityDate(new Date(validityDate));
        }
        affiliateAllowancesImpl.setCreditLimit(creditLimit);
        affiliateAllowancesImpl.setIsUnlimitedBank(isUnlimitedBank);
        if (customInfo1 == null)
        {
            affiliateAllowancesImpl.setCustomInfo1("");
        }
        else
        {
            affiliateAllowancesImpl.setCustomInfo1(customInfo1);
        }
        if (customInfo2 == null)
        {
            affiliateAllowancesImpl.setCustomInfo2("");
        }
        else
        {
            affiliateAllowancesImpl.setCustomInfo2(customInfo2);
        }
        if (customInfo3 == null)
        {
            affiliateAllowancesImpl.setCustomInfo3("");
        }
        else
        {
            affiliateAllowancesImpl.setCustomInfo3(customInfo3);
        }
        if (customInfo4 == null)
        {
            affiliateAllowancesImpl.setCustomInfo4("");
        }
        else
        {
            affiliateAllowancesImpl.setCustomInfo4(customInfo4);
        }
        affiliateAllowancesImpl.setCustomNumField1(customNumField1);
        affiliateAllowancesImpl.setCustomNumField2(customNumField2);
        affiliateAllowancesImpl.resetOriginalValues();
        return affiliateAllowancesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        bankInstanceIndex = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
        bankTypeIndex = objectInput.readLong();
        balance = objectInput.readDouble();
        startDate = objectInput.readLong();
        validityDate = objectInput.readLong();
        creditLimit = objectInput.readDouble();
        isUnlimitedBank = objectInput.readBoolean();
        customInfo1 = objectInput.readUTF();
        customInfo2 = objectInput.readUTF();
        customInfo3 = objectInput.readUTF();
        customInfo4 = objectInput.readUTF();
        customNumField1 = objectInput.readLong();
        customNumField2 = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(bankInstanceIndex);
        objectOutput.writeLong(affiliateIndex);
        objectOutput.writeLong(bankTypeIndex);
        objectOutput.writeDouble(balance);
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(validityDate);
        objectOutput.writeDouble(creditLimit);
        objectOutput.writeBoolean(isUnlimitedBank);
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
        objectOutput.writeLong(customNumField1);
        objectOutput.writeLong(customNumField2);
    }

    public long companyId;
    public long bankInstanceIndex;
    public long affiliateIndex;
    public long bankTypeIndex;
    public double balance;
    public long startDate;
    public long validityDate;
    public double creditLimit;
    public boolean isUnlimitedBank;
    public String customInfo1;
    public String customInfo2;
    public String customInfo3;
    public String customInfo4;
    public long customNumField1;
    public long customNumField2;
}