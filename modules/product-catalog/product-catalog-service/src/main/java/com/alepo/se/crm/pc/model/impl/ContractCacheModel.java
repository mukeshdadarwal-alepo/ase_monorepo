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

import com.alepo.se.crm.pc.model.Contract;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Contract in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ContractCacheModel implements CacheModel<Contract>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ContractCacheModel))
        {
            return false;
        }
        ContractCacheModel contractCacheModel = (ContractCacheModel) object;
        if (contractIndex == contractCacheModel.contractIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, contractIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(55);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", contractIndex=");
        sb.append(contractIndex);
        sb.append(", name=");
        sb.append(name);
        sb.append(", description=");
        sb.append(description);
        sb.append(", tenure=");
        sb.append(tenure);
        sb.append(", availableFrom=");
        sb.append(availableFrom);
        sb.append(", withdrawOn=");
        sb.append(withdrawOn);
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
        sb.append(", customNumField6=");
        sb.append(customNumField6);
        sb.append(", customNumField7=");
        sb.append(customNumField7);
        sb.append(", customNumField8=");
        sb.append(customNumField8);
        sb.append(", customNumField9=");
        sb.append(customNumField9);
        sb.append(", customNumField10=");
        sb.append(customNumField10);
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
    public Contract toEntityModel()
    {
        ContractImpl contractImpl = new ContractImpl();
        contractImpl.setCompanyId(companyId);
        contractImpl.setContractIndex(contractIndex);
        if (name == null)
        {
            contractImpl.setName("");
        }
        else
        {
            contractImpl.setName(name);
        }
        if (description == null)
        {
            contractImpl.setDescription("");
        }
        else
        {
            contractImpl.setDescription(description);
        }
        contractImpl.setTenure(tenure);
        if (availableFrom == Long.MIN_VALUE)
        {
            contractImpl.setAvailableFrom(null);
        }
        else
        {
            contractImpl.setAvailableFrom(new Date(availableFrom));
        }
        if (withdrawOn == Long.MIN_VALUE)
        {
            contractImpl.setWithdrawOn(null);
        }
        else
        {
            contractImpl.setWithdrawOn(new Date(withdrawOn));
        }
        if (customField1 == null)
        {
            contractImpl.setCustomField1("");
        }
        else
        {
            contractImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            contractImpl.setCustomField2("");
        }
        else
        {
            contractImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            contractImpl.setCustomField3("");
        }
        else
        {
            contractImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            contractImpl.setCustomField4("");
        }
        else
        {
            contractImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            contractImpl.setCustomField5("");
        }
        else
        {
            contractImpl.setCustomField5(customField5);
        }
        contractImpl.setCustomNumField1(customNumField1);
        contractImpl.setCustomNumField2(customNumField2);
        contractImpl.setCustomNumField3(customNumField3);
        contractImpl.setCustomNumField4(customNumField4);
        contractImpl.setCustomNumField5(customNumField5);
        contractImpl.setCustomNumField6(customNumField6);
        contractImpl.setCustomNumField7(customNumField7);
        contractImpl.setCustomNumField8(customNumField8);
        contractImpl.setCustomNumField9(customNumField9);
        contractImpl.setCustomNumField10(customNumField10);
        if (customDate1 == Long.MIN_VALUE)
        {
            contractImpl.setCustomDate1(null);
        }
        else
        {
            contractImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            contractImpl.setCustomDate2(null);
        }
        else
        {
            contractImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            contractImpl.setCustomDate3(null);
        }
        else
        {
            contractImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            contractImpl.setCustomDate4(null);
        }
        else
        {
            contractImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            contractImpl.setCustomDate5(null);
        }
        else
        {
            contractImpl.setCustomDate5(new Date(customDate5));
        }
        contractImpl.resetOriginalValues();
        return contractImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        contractIndex = objectInput.readLong();
        name = objectInput.readUTF();
        description = objectInput.readUTF();
        tenure = objectInput.readInt();
        availableFrom = objectInput.readLong();
        withdrawOn = objectInput.readLong();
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
        customNumField6 = objectInput.readLong();
        customNumField7 = objectInput.readLong();
        customNumField8 = objectInput.readLong();
        customNumField9 = objectInput.readLong();
        customNumField10 = objectInput.readLong();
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
        objectOutput.writeLong(contractIndex);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(tenure);
        objectOutput.writeLong(availableFrom);
        objectOutput.writeLong(withdrawOn);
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
        objectOutput.writeLong(customNumField6);
        objectOutput.writeLong(customNumField7);
        objectOutput.writeLong(customNumField8);
        objectOutput.writeLong(customNumField9);
        objectOutput.writeLong(customNumField10);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
    }

    public long companyId;
    public long contractIndex;
    public String name;
    public String description;
    public int tenure;
    public long availableFrom;
    public long withdrawOn;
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
    public long customNumField6;
    public long customNumField7;
    public long customNumField8;
    public long customNumField9;
    public long customNumField10;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
}