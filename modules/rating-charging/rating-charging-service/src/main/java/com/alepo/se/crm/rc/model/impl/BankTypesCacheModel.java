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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.BankTypes;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing BankTypes in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BankTypesCacheModel implements CacheModel<BankTypes>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BankTypesCacheModel))
        {
            return false;
        }
        BankTypesCacheModel bankTypesCacheModel = (BankTypesCacheModel) object;
        if (bankTypeIndex == bankTypesCacheModel.bankTypeIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, bankTypeIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", bankName=");
        sb.append(bankName);
        sb.append(", bankDescription=");
        sb.append(bankDescription);
        sb.append(", bankCategory=");
        sb.append(bankCategory);
        sb.append(", serviceUnitType=");
        sb.append(serviceUnitType);
        sb.append(", isActive=");
        sb.append(isActive);
        sb.append(", isSharedBank=");
        sb.append(isSharedBank);
        sb.append(", creditLimitTokenLabel=");
        sb.append(creditLimitTokenLabel);
        sb.append(", usageMonitorKey=");
        sb.append(usageMonitorKey);
        sb.append(", glCodeForOverageUsage=");
        sb.append(glCodeForOverageUsage);
        sb.append(", isExternalBank=");
        sb.append(isExternalBank);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BankTypes toEntityModel()
    {
        BankTypesImpl bankTypesImpl = new BankTypesImpl();
        bankTypesImpl.setCompanyId(companyId);
        bankTypesImpl.setBankTypeIndex(bankTypeIndex);
        if (bankName == null)
        {
            bankTypesImpl.setBankName("");
        }
        else
        {
            bankTypesImpl.setBankName(bankName);
        }
        if (bankDescription == null)
        {
            bankTypesImpl.setBankDescription("");
        }
        else
        {
            bankTypesImpl.setBankDescription(bankDescription);
        }
        bankTypesImpl.setBankCategory(bankCategory);
        if (serviceUnitType == null)
        {
            bankTypesImpl.setServiceUnitType("");
        }
        else
        {
            bankTypesImpl.setServiceUnitType(serviceUnitType);
        }
        bankTypesImpl.setIsActive(isActive);
        bankTypesImpl.setIsSharedBank(isSharedBank);
        bankTypesImpl.setCreditLimitTokenLabel(creditLimitTokenLabel);
        if (usageMonitorKey == null)
        {
            bankTypesImpl.setUsageMonitorKey("");
        }
        else
        {
            bankTypesImpl.setUsageMonitorKey(usageMonitorKey);
        }
        bankTypesImpl.setGlCodeForOverageUsage(glCodeForOverageUsage);
        bankTypesImpl.setIsExternalBank(isExternalBank);
        bankTypesImpl.resetOriginalValues();
        return bankTypesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        bankTypeIndex = objectInput.readLong();
        bankName = objectInput.readUTF();
        bankDescription = objectInput.readUTF();
        bankCategory = objectInput.readInt();
        serviceUnitType = objectInput.readUTF();
        isActive = objectInput.readInt();
        isSharedBank = objectInput.readBoolean();
        creditLimitTokenLabel = objectInput.readUTF();
        usageMonitorKey = objectInput.readUTF();
        glCodeForOverageUsage = objectInput.readInt();
        isExternalBank = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(bankTypeIndex);
        if (bankName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankName);
        }
        if (bankDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(bankDescription);
        }
        objectOutput.writeInt(bankCategory);
        if (serviceUnitType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceUnitType);
        }
        objectOutput.writeInt(isActive);
        objectOutput.writeBoolean(isSharedBank);
        if (creditLimitTokenLabel == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(creditLimitTokenLabel);
        }
        if (usageMonitorKey == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(usageMonitorKey);
        }
        objectOutput.writeInt(glCodeForOverageUsage);
        objectOutput.writeInt(isExternalBank);
    }

    public long companyId;
    public long bankTypeIndex;
    public String bankName;
    public String bankDescription;
    public int bankCategory;
    public String serviceUnitType;
    public int isActive;
    public boolean isSharedBank;
    public String creditLimitTokenLabel;
    public String usageMonitorKey;
    public int glCodeForOverageUsage;
    public int isExternalBank;
}