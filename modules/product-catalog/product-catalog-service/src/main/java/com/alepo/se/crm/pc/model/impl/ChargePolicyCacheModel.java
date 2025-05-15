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

import com.alepo.se.crm.pc.model.ChargePolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ChargePolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ChargePolicyCacheModel implements CacheModel<ChargePolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ChargePolicyCacheModel))
        {
            return false;
        }
        ChargePolicyCacheModel chargePolicyCacheModel = (ChargePolicyCacheModel) object;
        if (chargePolicyIndex == chargePolicyCacheModel.chargePolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, chargePolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(49);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", chargePolicyIndex=");
        sb.append(chargePolicyIndex);
        sb.append(", chargeType=");
        sb.append(chargeType);
        sb.append(", chargePolicyName=");
        sb.append(chargePolicyName);
        sb.append(", chargePolicyDescription=");
        sb.append(chargePolicyDescription);
        sb.append(", active=");
        sb.append(active);
        sb.append(", glcode=");
        sb.append(glcode);
        sb.append(", charge=");
        sb.append(charge);
        sb.append(", taxPolicy=");
        sb.append(taxPolicy);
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
    public ChargePolicy toEntityModel()
    {
        ChargePolicyImpl chargePolicyImpl = new ChargePolicyImpl();
        chargePolicyImpl.setCompanyId(companyId);
        chargePolicyImpl.setChargePolicyIndex(chargePolicyIndex);
        chargePolicyImpl.setChargeType(chargeType);
        if (chargePolicyName == null)
        {
            chargePolicyImpl.setChargePolicyName("");
        }
        else
        {
            chargePolicyImpl.setChargePolicyName(chargePolicyName);
        }
        if (chargePolicyDescription == null)
        {
            chargePolicyImpl.setChargePolicyDescription("");
        }
        else
        {
            chargePolicyImpl.setChargePolicyDescription(chargePolicyDescription);
        }
        chargePolicyImpl.setActive(active);
        chargePolicyImpl.setGlcode(glcode);
        chargePolicyImpl.setCharge(charge);
        chargePolicyImpl.setTaxPolicy(taxPolicy);
        if (customField1 == null)
        {
            chargePolicyImpl.setCustomField1("");
        }
        else
        {
            chargePolicyImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            chargePolicyImpl.setCustomField2("");
        }
        else
        {
            chargePolicyImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            chargePolicyImpl.setCustomField3("");
        }
        else
        {
            chargePolicyImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            chargePolicyImpl.setCustomField4("");
        }
        else
        {
            chargePolicyImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            chargePolicyImpl.setCustomField5("");
        }
        else
        {
            chargePolicyImpl.setCustomField5(customField5);
        }
        chargePolicyImpl.setCustomNumField1(customNumField1);
        chargePolicyImpl.setCustomNumField2(customNumField2);
        chargePolicyImpl.setCustomNumField3(customNumField3);
        chargePolicyImpl.setCustomNumField4(customNumField4);
        chargePolicyImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            chargePolicyImpl.setCustomDate1(null);
        }
        else
        {
            chargePolicyImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            chargePolicyImpl.setCustomDate2(null);
        }
        else
        {
            chargePolicyImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            chargePolicyImpl.setCustomDate3(null);
        }
        else
        {
            chargePolicyImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            chargePolicyImpl.setCustomDate4(null);
        }
        else
        {
            chargePolicyImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            chargePolicyImpl.setCustomDate5(null);
        }
        else
        {
            chargePolicyImpl.setCustomDate5(new Date(customDate5));
        }
        chargePolicyImpl.resetOriginalValues();
        return chargePolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        chargePolicyIndex = objectInput.readLong();
        chargeType = objectInput.readInt();
        chargePolicyName = objectInput.readUTF();
        chargePolicyDescription = objectInput.readUTF();
        active = objectInput.readBoolean();
        glcode = objectInput.readInt();
        charge = objectInput.readDouble();
        taxPolicy = objectInput.readInt();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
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
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(chargePolicyIndex);
        objectOutput.writeInt(chargeType);
        if (chargePolicyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(chargePolicyName);
        }
        if (chargePolicyDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(chargePolicyDescription);
        }
        objectOutput.writeBoolean(active);
        objectOutput.writeInt(glcode);
        objectOutput.writeDouble(charge);
        objectOutput.writeInt(taxPolicy);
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
    }

    public long companyId;
    public long chargePolicyIndex;
    public int chargeType;
    public String chargePolicyName;
    public String chargePolicyDescription;
    public boolean active;
    public int glcode;
    public double charge;
    public int taxPolicy;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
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
}