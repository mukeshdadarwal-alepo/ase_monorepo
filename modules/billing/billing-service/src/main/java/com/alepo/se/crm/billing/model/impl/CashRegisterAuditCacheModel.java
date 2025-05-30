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

import com.alepo.se.crm.billing.model.CashRegisterAudit;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing CashRegisterAudit in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CashRegisterAuditCacheModel implements CacheModel<CashRegisterAudit>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CashRegisterAuditCacheModel))
        {
            return false;
        }
        CashRegisterAuditCacheModel cashRegisterAuditCacheModel = (CashRegisterAuditCacheModel) object;
        if (auditIndex == cashRegisterAuditCacheModel.auditIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, auditIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", auditIndex=");
        sb.append(auditIndex);
        sb.append(", cashRegisterId=");
        sb.append(cashRegisterId);
        sb.append(", remarks=");
        sb.append(remarks);
        sb.append(", openBalance=");
        sb.append(openBalance);
        sb.append(", closeBalance=");
        sb.append(closeBalance);
        sb.append(", balanceDifference=");
        sb.append(balanceDifference);
        sb.append(", updatedBy=");
        sb.append(updatedBy);
        sb.append(", closeTime=");
        sb.append(closeTime);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", status=");
        sb.append(status);
        sb.append(", isVerified=");
        sb.append(isVerified);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CashRegisterAudit toEntityModel()
    {
        CashRegisterAuditImpl cashRegisterAuditImpl = new CashRegisterAuditImpl();
        cashRegisterAuditImpl.setCompanyId(companyId);
        cashRegisterAuditImpl.setAuditIndex(auditIndex);
        if (cashRegisterId == null)
        {
            cashRegisterAuditImpl.setCashRegisterId("");
        }
        else
        {
            cashRegisterAuditImpl.setCashRegisterId(cashRegisterId);
        }
        if (remarks == null)
        {
            cashRegisterAuditImpl.setRemarks("");
        }
        else
        {
            cashRegisterAuditImpl.setRemarks(remarks);
        }
        cashRegisterAuditImpl.setOpenBalance(openBalance);
        cashRegisterAuditImpl.setCloseBalance(closeBalance);
        cashRegisterAuditImpl.setBalanceDifference(balanceDifference);
        if (updatedBy == null)
        {
            cashRegisterAuditImpl.setUpdatedBy("");
        }
        else
        {
            cashRegisterAuditImpl.setUpdatedBy(updatedBy);
        }
        if (closeTime == Long.MIN_VALUE)
        {
            cashRegisterAuditImpl.setCloseTime(null);
        }
        else
        {
            cashRegisterAuditImpl.setCloseTime(new Date(closeTime));
        }
        if (startDate == Long.MIN_VALUE)
        {
            cashRegisterAuditImpl.setStartDate(null);
        }
        else
        {
            cashRegisterAuditImpl.setStartDate(new Date(startDate));
        }
        cashRegisterAuditImpl.setStatus(status);
        cashRegisterAuditImpl.setIsVerified(isVerified);
        cashRegisterAuditImpl.resetOriginalValues();
        return cashRegisterAuditImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        auditIndex = objectInput.readLong();
        cashRegisterId = objectInput.readUTF();
        remarks = objectInput.readUTF();
        openBalance = objectInput.readDouble();
        closeBalance = objectInput.readDouble();
        balanceDifference = objectInput.readDouble();
        updatedBy = objectInput.readUTF();
        closeTime = objectInput.readLong();
        startDate = objectInput.readLong();
        status = objectInput.readInt();
        isVerified = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(auditIndex);
        if (cashRegisterId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cashRegisterId);
        }
        if (remarks == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remarks);
        }
        objectOutput.writeDouble(openBalance);
        objectOutput.writeDouble(closeBalance);
        objectOutput.writeDouble(balanceDifference);
        if (updatedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(updatedBy);
        }
        objectOutput.writeLong(closeTime);
        objectOutput.writeLong(startDate);
        objectOutput.writeInt(status);
        objectOutput.writeBoolean(isVerified);
    }

    public long companyId;
    public long auditIndex;
    public String cashRegisterId;
    public String remarks;
    public double openBalance;
    public double closeBalance;
    public double balanceDifference;
    public String updatedBy;
    public long closeTime;
    public long startDate;
    public int status;
    public boolean isVerified;
}