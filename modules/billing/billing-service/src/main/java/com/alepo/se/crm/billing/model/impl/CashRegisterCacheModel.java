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

import com.alepo.se.crm.billing.model.CashRegister;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CashRegister in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CashRegisterCacheModel implements CacheModel<CashRegister>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CashRegisterCacheModel))
        {
            return false;
        }
        CashRegisterCacheModel cashRegisterCacheModel = (CashRegisterCacheModel) object;
        if (cashRegisterIndex == cashRegisterCacheModel.cashRegisterIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, cashRegisterIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(23);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", cashRegisterIndex=");
        sb.append(cashRegisterIndex);
        sb.append(", cashRegisterId=");
        sb.append(cashRegisterId);
        sb.append(", description=");
        sb.append(description);
        sb.append(", currentBalance=");
        sb.append(currentBalance);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", assignedTo=");
        sb.append(assignedTo);
        sb.append(", updatedBy=");
        sb.append(updatedBy);
        sb.append(", updatedDate=");
        sb.append(updatedDate);
        sb.append(", clockInOutTime=");
        sb.append(clockInOutTime);
        sb.append(", status=");
        sb.append(status);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CashRegister toEntityModel()
    {
        CashRegisterImpl cashRegisterImpl = new CashRegisterImpl();
        cashRegisterImpl.setCompanyId(companyId);
        cashRegisterImpl.setCashRegisterIndex(cashRegisterIndex);
        if (cashRegisterId == null)
        {
            cashRegisterImpl.setCashRegisterId("");
        }
        else
        {
            cashRegisterImpl.setCashRegisterId(cashRegisterId);
        }
        if (description == null)
        {
            cashRegisterImpl.setDescription("");
        }
        else
        {
            cashRegisterImpl.setDescription(description);
        }
        cashRegisterImpl.setCurrentBalance(currentBalance);
        cashRegisterImpl.setAffiliateIndex(affiliateIndex);
        if (assignedTo == null)
        {
            cashRegisterImpl.setAssignedTo("");
        }
        else
        {
            cashRegisterImpl.setAssignedTo(assignedTo);
        }
        if (updatedBy == null)
        {
            cashRegisterImpl.setUpdatedBy("");
        }
        else
        {
            cashRegisterImpl.setUpdatedBy(updatedBy);
        }
        if (updatedDate == Long.MIN_VALUE)
        {
            cashRegisterImpl.setUpdatedDate(null);
        }
        else
        {
            cashRegisterImpl.setUpdatedDate(new Date(updatedDate));
        }
        if (clockInOutTime == Long.MIN_VALUE)
        {
            cashRegisterImpl.setClockInOutTime(null);
        }
        else
        {
            cashRegisterImpl.setClockInOutTime(new Date(clockInOutTime));
        }
        cashRegisterImpl.setStatus(status);
        cashRegisterImpl.resetOriginalValues();
        return cashRegisterImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        cashRegisterIndex = objectInput.readLong();
        cashRegisterId = objectInput.readUTF();
        description = objectInput.readUTF();
        currentBalance = objectInput.readDouble();
        affiliateIndex = objectInput.readLong();
        assignedTo = objectInput.readUTF();
        updatedBy = objectInput.readUTF();
        updatedDate = objectInput.readLong();
        clockInOutTime = objectInput.readLong();
        status = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(cashRegisterIndex);
        if (cashRegisterId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cashRegisterId);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeDouble(currentBalance);
        objectOutput.writeLong(affiliateIndex);
        if (assignedTo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(assignedTo);
        }
        if (updatedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(updatedBy);
        }
        objectOutput.writeLong(updatedDate);
        objectOutput.writeLong(clockInOutTime);
        objectOutput.writeInt(status);
    }

    public long companyId;
    public long cashRegisterIndex;
    public String cashRegisterId;
    public String description;
    public double currentBalance;
    public long affiliateIndex;
    public String assignedTo;
    public String updatedBy;
    public long updatedDate;
    public long clockInOutTime;
    public int status;
}