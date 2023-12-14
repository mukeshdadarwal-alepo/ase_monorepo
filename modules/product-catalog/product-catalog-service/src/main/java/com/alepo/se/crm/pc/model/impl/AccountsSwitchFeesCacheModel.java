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
        StringBundler sb = new StringBundler(27);
        sb.append("{accountsSwitchFeesIndex=");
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
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AccountsSwitchFees toEntityModel()
    {
        AccountsSwitchFeesImpl accountsSwitchFeesImpl = new AccountsSwitchFeesImpl();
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
        accountsSwitchFeesImpl.resetOriginalValues();
        return accountsSwitchFeesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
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
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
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
    }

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
}