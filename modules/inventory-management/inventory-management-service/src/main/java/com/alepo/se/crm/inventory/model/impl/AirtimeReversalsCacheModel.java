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
package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.AirtimeReversals;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing AirtimeReversals in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AirtimeReversalsCacheModel implements CacheModel<AirtimeReversals>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AirtimeReversalsCacheModel))
        {
            return false;
        }
        AirtimeReversalsCacheModel airtimeReversalsCacheModel = (AirtimeReversalsCacheModel) object;
        if (airtimeReversalIndex == airtimeReversalsCacheModel.airtimeReversalIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, airtimeReversalIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", airtimeReversalIndex=");
        sb.append(airtimeReversalIndex);
        sb.append(", salesOrderIndex=");
        sb.append(salesOrderIndex);
        sb.append(", dispatchOrderDetailIndex=");
        sb.append(dispatchOrderDetailIndex);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", systemUserIndex=");
        sb.append(systemUserIndex);
        sb.append(", serialNumber=");
        sb.append(serialNumber);
        sb.append(", transactionDate=");
        sb.append(transactionDate);
        sb.append(", comments=");
        sb.append(comments);
        sb.append(", debitedFrom=");
        sb.append(debitedFrom);
        sb.append(", creditedTo=");
        sb.append(creditedTo);
        sb.append(", glCode=");
        sb.append(glCode);
        sb.append(", remark=");
        sb.append(remark);
        sb.append(", rewardPoints=");
        sb.append(rewardPoints);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public AirtimeReversals toEntityModel()
    {
        AirtimeReversalsImpl airtimeReversalsImpl = new AirtimeReversalsImpl();
        airtimeReversalsImpl.setCompanyId(companyId);
        airtimeReversalsImpl.setAirtimeReversalIndex(airtimeReversalIndex);
        airtimeReversalsImpl.setSalesOrderIndex(salesOrderIndex);
        airtimeReversalsImpl.setDispatchOrderDetailIndex(dispatchOrderDetailIndex);
        airtimeReversalsImpl.setAffiliateIndex(affiliateIndex);
        airtimeReversalsImpl.setSystemUserIndex(systemUserIndex);
        if (serialNumber == null)
        {
            airtimeReversalsImpl.setSerialNumber("");
        }
        else
        {
            airtimeReversalsImpl.setSerialNumber(serialNumber);
        }
        if (transactionDate == Long.MIN_VALUE)
        {
            airtimeReversalsImpl.setTransactionDate(null);
        }
        else
        {
            airtimeReversalsImpl.setTransactionDate(new Date(transactionDate));
        }
        if (comments == null)
        {
            airtimeReversalsImpl.setComments("");
        }
        else
        {
            airtimeReversalsImpl.setComments(comments);
        }
        airtimeReversalsImpl.setDebitedFrom(debitedFrom);
        airtimeReversalsImpl.setCreditedTo(creditedTo);
        airtimeReversalsImpl.setGlCode(glCode);
        if (remark == null)
        {
            airtimeReversalsImpl.setRemark("");
        }
        else
        {
            airtimeReversalsImpl.setRemark(remark);
        }
        if (rewardPoints == null)
        {
            airtimeReversalsImpl.setRewardPoints("");
        }
        else
        {
            airtimeReversalsImpl.setRewardPoints(rewardPoints);
        }
        airtimeReversalsImpl.resetOriginalValues();
        return airtimeReversalsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        airtimeReversalIndex = objectInput.readLong();
        salesOrderIndex = objectInput.readLong();
        dispatchOrderDetailIndex = objectInput.readLong();
        affiliateIndex = objectInput.readLong();
        systemUserIndex = objectInput.readLong();
        serialNumber = objectInput.readUTF();
        transactionDate = objectInput.readLong();
        comments = objectInput.readUTF();
        debitedFrom = objectInput.readLong();
        creditedTo = objectInput.readLong();
        glCode = objectInput.readInt();
        remark = objectInput.readUTF();
        rewardPoints = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(airtimeReversalIndex);
        objectOutput.writeLong(salesOrderIndex);
        objectOutput.writeLong(dispatchOrderDetailIndex);
        objectOutput.writeLong(affiliateIndex);
        objectOutput.writeLong(systemUserIndex);
        if (serialNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serialNumber);
        }
        objectOutput.writeLong(transactionDate);
        if (comments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(comments);
        }
        objectOutput.writeLong(debitedFrom);
        objectOutput.writeLong(creditedTo);
        objectOutput.writeInt(glCode);
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
        if (rewardPoints == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rewardPoints);
        }
    }

    public long companyId;
    public long airtimeReversalIndex;
    public long salesOrderIndex;
    public long dispatchOrderDetailIndex;
    public long affiliateIndex;
    public long systemUserIndex;
    public String serialNumber;
    public long transactionDate;
    public String comments;
    public long debitedFrom;
    public long creditedTo;
    public int glCode;
    public String remark;
    public String rewardPoints;
}