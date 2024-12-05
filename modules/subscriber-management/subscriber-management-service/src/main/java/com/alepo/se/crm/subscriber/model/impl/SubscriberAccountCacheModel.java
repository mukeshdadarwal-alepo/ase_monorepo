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

import com.alepo.se.crm.subscriber.model.SubscriberAccount;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SubscriberAccount in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberAccountCacheModel implements CacheModel<SubscriberAccount>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberAccountCacheModel))
        {
            return false;
        }
        SubscriberAccountCacheModel subscriberAccountCacheModel = (SubscriberAccountCacheModel) object;
        if (accountIndex == subscriberAccountCacheModel.accountIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, accountIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(55);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", accountIndex=");
        sb.append(accountIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", status=");
        sb.append(status);
        sb.append(", encryptionMethod=");
        sb.append(encryptionMethod);
        sb.append(", directDebitDays=");
        sb.append(directDebitDays);
        sb.append(", CNF5=");
        sb.append(CNF5);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", modifiedDate=");
        sb.append(modifiedDate);
        sb.append(", DF3=");
        sb.append(DF3);
        sb.append(", DF4=");
        sb.append(DF4);
        sb.append(", DF5=");
        sb.append(DF5);
        sb.append(", encryptedAccountHoldersName=");
        sb.append(encryptedAccountHoldersName);
        sb.append(", encryptedAccountNumber=");
        sb.append(encryptedAccountNumber);
        sb.append(", encryptedBankName=");
        sb.append(encryptedBankName);
        sb.append(", encryptedBranchCode=");
        sb.append(encryptedBranchCode);
        sb.append(", encryptedBranchAddress=");
        sb.append(encryptedBranchAddress);
        sb.append(", encryptedAccountType=");
        sb.append(encryptedAccountType);
        sb.append(", encryptedCustomField7=");
        sb.append(encryptedCustomField7);
        sb.append(", encryptedCustomField8=");
        sb.append(encryptedCustomField8);
        sb.append(", encryptedCustomField9=");
        sb.append(encryptedCustomField9);
        sb.append(", encryptedCustomField10=");
        sb.append(encryptedCustomField10);
        sb.append(", encryptedCustomField11=");
        sb.append(encryptedCustomField11);
        sb.append(", encryptedCustomField12=");
        sb.append(encryptedCustomField12);
        sb.append(", encryptedCustomField13=");
        sb.append(encryptedCustomField13);
        sb.append(", encryptedCustomField14=");
        sb.append(encryptedCustomField14);
        sb.append(", encryptedCustomField15=");
        sb.append(encryptedCustomField15);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriberAccount toEntityModel()
    {
        SubscriberAccountImpl subscriberAccountImpl = new SubscriberAccountImpl();
        subscriberAccountImpl.setCompanyId(companyId);
        subscriberAccountImpl.setAccountIndex(accountIndex);
        subscriberAccountImpl.setSubscriberIndex(subscriberIndex);
        subscriberAccountImpl.setStatus(status);
        subscriberAccountImpl.setEncryptionMethod(encryptionMethod);
        subscriberAccountImpl.setDirectDebitDays(directDebitDays);
        subscriberAccountImpl.setCNF5(CNF5);
        if (createDate == Long.MIN_VALUE)
        {
            subscriberAccountImpl.setCreateDate(null);
        }
        else
        {
            subscriberAccountImpl.setCreateDate(new Date(createDate));
        }
        if (modifiedDate == Long.MIN_VALUE)
        {
            subscriberAccountImpl.setModifiedDate(null);
        }
        else
        {
            subscriberAccountImpl.setModifiedDate(new Date(modifiedDate));
        }
        if (DF3 == Long.MIN_VALUE)
        {
            subscriberAccountImpl.setDF3(null);
        }
        else
        {
            subscriberAccountImpl.setDF3(new Date(DF3));
        }
        if (DF4 == Long.MIN_VALUE)
        {
            subscriberAccountImpl.setDF4(null);
        }
        else
        {
            subscriberAccountImpl.setDF4(new Date(DF4));
        }
        if (DF5 == Long.MIN_VALUE)
        {
            subscriberAccountImpl.setDF5(null);
        }
        else
        {
            subscriberAccountImpl.setDF5(new Date(DF5));
        }
        if (encryptedAccountHoldersName == null)
        {
            subscriberAccountImpl.setEncryptedAccountHoldersName("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedAccountHoldersName(encryptedAccountHoldersName);
        }
        if (encryptedAccountNumber == null)
        {
            subscriberAccountImpl.setEncryptedAccountNumber("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedAccountNumber(encryptedAccountNumber);
        }
        if (encryptedBankName == null)
        {
            subscriberAccountImpl.setEncryptedBankName("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedBankName(encryptedBankName);
        }
        if (encryptedBranchCode == null)
        {
            subscriberAccountImpl.setEncryptedBranchCode("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedBranchCode(encryptedBranchCode);
        }
        if (encryptedBranchAddress == null)
        {
            subscriberAccountImpl.setEncryptedBranchAddress("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedBranchAddress(encryptedBranchAddress);
        }
        if (encryptedAccountType == null)
        {
            subscriberAccountImpl.setEncryptedAccountType("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedAccountType(encryptedAccountType);
        }
        if (encryptedCustomField7 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField7("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField7(encryptedCustomField7);
        }
        if (encryptedCustomField8 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField8("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField8(encryptedCustomField8);
        }
        if (encryptedCustomField9 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField9("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField9(encryptedCustomField9);
        }
        if (encryptedCustomField10 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField10("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField10(encryptedCustomField10);
        }
        if (encryptedCustomField11 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField11("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField11(encryptedCustomField11);
        }
        if (encryptedCustomField12 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField12("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField12(encryptedCustomField12);
        }
        if (encryptedCustomField13 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField13("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField13(encryptedCustomField13);
        }
        if (encryptedCustomField14 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField14("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField14(encryptedCustomField14);
        }
        if (encryptedCustomField15 == null)
        {
            subscriberAccountImpl.setEncryptedCustomField15("");
        }
        else
        {
            subscriberAccountImpl.setEncryptedCustomField15(encryptedCustomField15);
        }
        subscriberAccountImpl.resetOriginalValues();
        return subscriberAccountImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        accountIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        status = objectInput.readInt();
        encryptionMethod = objectInput.readLong();
        directDebitDays = objectInput.readInt();
        CNF5 = objectInput.readLong();
        createDate = objectInput.readLong();
        modifiedDate = objectInput.readLong();
        DF3 = objectInput.readLong();
        DF4 = objectInput.readLong();
        DF5 = objectInput.readLong();
        encryptedAccountHoldersName = objectInput.readUTF();
        encryptedAccountNumber = objectInput.readUTF();
        encryptedBankName = objectInput.readUTF();
        encryptedBranchCode = objectInput.readUTF();
        encryptedBranchAddress = objectInput.readUTF();
        encryptedAccountType = objectInput.readUTF();
        encryptedCustomField7 = objectInput.readUTF();
        encryptedCustomField8 = objectInput.readUTF();
        encryptedCustomField9 = objectInput.readUTF();
        encryptedCustomField10 = objectInput.readUTF();
        encryptedCustomField11 = objectInput.readUTF();
        encryptedCustomField12 = objectInput.readUTF();
        encryptedCustomField13 = objectInput.readUTF();
        encryptedCustomField14 = objectInput.readUTF();
        encryptedCustomField15 = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(accountIndex);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeInt(status);
        objectOutput.writeLong(encryptionMethod);
        objectOutput.writeInt(directDebitDays);
        objectOutput.writeLong(CNF5);
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(modifiedDate);
        objectOutput.writeLong(DF3);
        objectOutput.writeLong(DF4);
        objectOutput.writeLong(DF5);
        if (encryptedAccountHoldersName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedAccountHoldersName);
        }
        if (encryptedAccountNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedAccountNumber);
        }
        if (encryptedBankName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedBankName);
        }
        if (encryptedBranchCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedBranchCode);
        }
        if (encryptedBranchAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedBranchAddress);
        }
        if (encryptedAccountType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedAccountType);
        }
        if (encryptedCustomField7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField7);
        }
        if (encryptedCustomField8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField8);
        }
        if (encryptedCustomField9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField9);
        }
        if (encryptedCustomField10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField10);
        }
        if (encryptedCustomField11 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField11);
        }
        if (encryptedCustomField12 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField12);
        }
        if (encryptedCustomField13 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField13);
        }
        if (encryptedCustomField14 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField14);
        }
        if (encryptedCustomField15 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedCustomField15);
        }
    }

    public long companyId;
    public long accountIndex;
    public long subscriberIndex;
    public int status;
    public long encryptionMethod;
    public int directDebitDays;
    public long CNF5;
    public long createDate;
    public long modifiedDate;
    public long DF3;
    public long DF4;
    public long DF5;
    public String encryptedAccountHoldersName;
    public String encryptedAccountNumber;
    public String encryptedBankName;
    public String encryptedBranchCode;
    public String encryptedBranchAddress;
    public String encryptedAccountType;
    public String encryptedCustomField7;
    public String encryptedCustomField8;
    public String encryptedCustomField9;
    public String encryptedCustomField10;
    public String encryptedCustomField11;
    public String encryptedCustomField12;
    public String encryptedCustomField13;
    public String encryptedCustomField14;
    public String encryptedCustomField15;
}