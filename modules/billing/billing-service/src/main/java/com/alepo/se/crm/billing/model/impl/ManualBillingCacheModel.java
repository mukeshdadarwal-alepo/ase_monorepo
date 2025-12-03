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

import com.alepo.se.crm.billing.model.ManualBilling;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ManualBilling in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ManualBillingCacheModel implements CacheModel<ManualBilling>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ManualBillingCacheModel))
        {
            return false;
        }
        ManualBillingCacheModel manualBillingCacheModel = (ManualBillingCacheModel) object;
        if (manualBillingIndex == manualBillingCacheModel.manualBillingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, manualBillingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", manualBillingIndex=");
        sb.append(manualBillingIndex);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", type=");
        sb.append(type);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", creator=");
        sb.append(creator);
        sb.append(", charge=");
        sb.append(charge);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", chargeGlCode=");
        sb.append(chargeGlCode);
        sb.append(", chargePolicyIndex=");
        sb.append(chargePolicyIndex);
        sb.append(", status=");
        sb.append(status);
        sb.append(", info1=");
        sb.append(info1);
        sb.append(", info2=");
        sb.append(info2);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ManualBilling toEntityModel()
    {
        ManualBillingImpl manualBillingImpl = new ManualBillingImpl();
        manualBillingImpl.setCompanyId(companyId);
        manualBillingImpl.setManualBillingIndex(manualBillingIndex);
        if (createDate == Long.MIN_VALUE)
        {
            manualBillingImpl.setCreateDate(null);
        }
        else
        {
            manualBillingImpl.setCreateDate(new Date(createDate));
        }
        manualBillingImpl.setType(type);
        manualBillingImpl.setUserIndex(userIndex);
        manualBillingImpl.setCreator(creator);
        manualBillingImpl.setCharge(charge);
        if (remark == null)
        {
            manualBillingImpl.setRemark("");
        }
        else
        {
            manualBillingImpl.setRemark(remark);
        }
        manualBillingImpl.setChargeGlCode(chargeGlCode);
        manualBillingImpl.setChargePolicyIndex(chargePolicyIndex);
        manualBillingImpl.setStatus(status);
        if (info1 == null)
        {
            manualBillingImpl.setInfo1("");
        }
        else
        {
            manualBillingImpl.setInfo1(info1);
        }
        if (info2 == null)
        {
            manualBillingImpl.setInfo2("");
        }
        else
        {
            manualBillingImpl.setInfo2(info2);
        }
        manualBillingImpl.resetOriginalValues();
        return manualBillingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        manualBillingIndex = objectInput.readLong();
        createDate = objectInput.readLong();
        type = objectInput.readInt();
        userIndex = objectInput.readLong();
        creator = objectInput.readLong();
        charge = objectInput.readFloat();
        remark = objectInput.readUTF();
        chargeGlCode = objectInput.readInt();
        chargePolicyIndex = objectInput.readInt();
        status = objectInput.readInt();
        info1 = objectInput.readUTF();
        info2 = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(manualBillingIndex);
        objectOutput.writeLong(createDate);
        objectOutput.writeInt(type);
        objectOutput.writeLong(userIndex);
        objectOutput.writeLong(creator);
        objectOutput.writeFloat(charge);
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        objectOutput.writeInt(chargeGlCode);
        objectOutput.writeInt(chargePolicyIndex);
        objectOutput.writeInt(status);
        if (info1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(info1);
        }
        if (info2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(info2);
        }
    }

    public long companyId;
    public long manualBillingIndex;
    public long createDate;
    public int type;
    public long userIndex;
    public long creator;
    public float charge;
    public String remark;
    public int chargeGlCode;
    public int chargePolicyIndex;
    public int status;
    public String info1;
    public String info2;
}