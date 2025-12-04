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

import com.alepo.se.crm.pc.model.AccountsSwitchFees;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing AccountsSwitchFees in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AccountsSwitchFeesCacheModel implements CacheModel<AccountsSwitchFees>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AccountsSwitchFeesCacheModel))
        {
            return false;
        }
        AccountsSwitchFeesCacheModel accountsSwitchFeesCacheModel = (AccountsSwitchFeesCacheModel) object;
        if (accountsSwitchFeesIndex == accountsSwitchFeesCacheModel.accountsSwitchFeesIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, accountsSwitchFeesIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(51);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", accountsSwitchFeesIndex=");
        sb.append(accountsSwitchFeesIndex);
        sb.append(", origAccountIndex=");
        sb.append(origAccountIndex);
        sb.append(", destAccountIndex=");
        sb.append(destAccountIndex);
        sb.append(", charge=");
        sb.append(charge);
        sb.append(", adminImmediate=");
        sb.append(adminImmediate);
        sb.append(", adminPeriodEnd=");
        sb.append(adminPeriodEnd);
        sb.append(", userImmediate=");
        sb.append(userImmediate);
        sb.append(", userPeriodEnd=");
        sb.append(userPeriodEnd);
        sb.append(", servicesSetupFee=");
        sb.append(servicesSetupFee);
        sb.append(", switchGlCode=");
        sb.append(switchGlCode);
        sb.append(", resetCycleCountonSwitch=");
        sb.append(resetCycleCountonSwitch);
        sb.append(", noRefundOnSwitch=");
        sb.append(noRefundOnSwitch);
        sb.append(", carryOverBank=");
        sb.append(carryOverBank);
        sb.append(", accountResetRemainBank=");
        sb.append(accountResetRemainBank);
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
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AccountsSwitchFees toEntityModel()
    {
        AccountsSwitchFeesImpl accountsSwitchFeesImpl = new AccountsSwitchFeesImpl();
        accountsSwitchFeesImpl.setCompanyId(companyId);
        accountsSwitchFeesImpl.setAccountsSwitchFeesIndex(accountsSwitchFeesIndex);
        accountsSwitchFeesImpl.setOrigAccountIndex(origAccountIndex);
        accountsSwitchFeesImpl.setDestAccountIndex(destAccountIndex);
        accountsSwitchFeesImpl.setCharge(charge);
        accountsSwitchFeesImpl.setAdminImmediate(adminImmediate);
        accountsSwitchFeesImpl.setAdminPeriodEnd(adminPeriodEnd);
        accountsSwitchFeesImpl.setUserImmediate(userImmediate);
        accountsSwitchFeesImpl.setUserPeriodEnd(userPeriodEnd);
        accountsSwitchFeesImpl.setServicesSetupFee(servicesSetupFee);
        accountsSwitchFeesImpl.setSwitchGlCode(switchGlCode);
        accountsSwitchFeesImpl.setResetCycleCountonSwitch(resetCycleCountonSwitch);
        accountsSwitchFeesImpl.setNoRefundOnSwitch(noRefundOnSwitch);
        accountsSwitchFeesImpl.setCarryOverBank(carryOverBank);
        accountsSwitchFeesImpl.setAccountResetRemainBank(accountResetRemainBank);
        if (customField1 == null)
        {
            accountsSwitchFeesImpl.setCustomField1("");
        }
        else
        {
            accountsSwitchFeesImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            accountsSwitchFeesImpl.setCustomField2("");
        }
        else
        {
            accountsSwitchFeesImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            accountsSwitchFeesImpl.setCustomField3("");
        }
        else
        {
            accountsSwitchFeesImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            accountsSwitchFeesImpl.setCustomField4("");
        }
        else
        {
            accountsSwitchFeesImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            accountsSwitchFeesImpl.setCustomField5("");
        }
        else
        {
            accountsSwitchFeesImpl.setCustomField5(customField5);
        }
        accountsSwitchFeesImpl.setCustomNumField1(customNumField1);
        accountsSwitchFeesImpl.setCustomNumField2(customNumField2);
        accountsSwitchFeesImpl.setCustomNumField3(customNumField3);
        accountsSwitchFeesImpl.setCustomNumField4(customNumField4);
        accountsSwitchFeesImpl.setCustomNumField5(customNumField5);
        accountsSwitchFeesImpl.resetOriginalValues();
        return accountsSwitchFeesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        accountsSwitchFeesIndex = objectInput.readLong();
        origAccountIndex = objectInput.readInt();
        destAccountIndex = objectInput.readInt();
        charge = objectInput.readFloat();
        adminImmediate = objectInput.readBoolean();
        adminPeriodEnd = objectInput.readBoolean();
        userImmediate = objectInput.readBoolean();
        userPeriodEnd = objectInput.readBoolean();
        servicesSetupFee = objectInput.readBoolean();
        switchGlCode = objectInput.readInt();
        resetCycleCountonSwitch = objectInput.readBoolean();
        noRefundOnSwitch = objectInput.readBoolean();
        carryOverBank = objectInput.readBoolean();
        accountResetRemainBank = objectInput.readInt();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readInt();
        customNumField2 = objectInput.readInt();
        customNumField3 = objectInput.readInt();
        customNumField4 = objectInput.readInt();
        customNumField5 = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(accountsSwitchFeesIndex);
        objectOutput.writeInt(origAccountIndex);
        objectOutput.writeInt(destAccountIndex);
        objectOutput.writeFloat(charge);
        objectOutput.writeBoolean(adminImmediate);
        objectOutput.writeBoolean(adminPeriodEnd);
        objectOutput.writeBoolean(userImmediate);
        objectOutput.writeBoolean(userPeriodEnd);
        objectOutput.writeBoolean(servicesSetupFee);
        objectOutput.writeInt(switchGlCode);
        objectOutput.writeBoolean(resetCycleCountonSwitch);
        objectOutput.writeBoolean(noRefundOnSwitch);
        objectOutput.writeBoolean(carryOverBank);
        objectOutput.writeInt(accountResetRemainBank);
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
        objectOutput.writeInt(customNumField1);
        objectOutput.writeInt(customNumField2);
        objectOutput.writeInt(customNumField3);
        objectOutput.writeInt(customNumField4);
        objectOutput.writeInt(customNumField5);
    }

    public long companyId;
    public long accountsSwitchFeesIndex;
    public int origAccountIndex;
    public int destAccountIndex;
    public float charge;
    public boolean adminImmediate;
    public boolean adminPeriodEnd;
    public boolean userImmediate;
    public boolean userPeriodEnd;
    public boolean servicesSetupFee;
    public int switchGlCode;
    public boolean resetCycleCountonSwitch;
    public boolean noRefundOnSwitch;
    public boolean carryOverBank;
    public int accountResetRemainBank;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public int customNumField1;
    public int customNumField2;
    public int customNumField3;
    public int customNumField4;
    public int customNumField5;
}