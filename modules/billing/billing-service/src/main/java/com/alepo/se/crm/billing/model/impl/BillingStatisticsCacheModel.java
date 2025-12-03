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

import com.alepo.se.crm.billing.model.BillingStatistics;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BillingStatistics in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BillingStatisticsCacheModel implements CacheModel<BillingStatistics>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BillingStatisticsCacheModel))
        {
            return false;
        }
        BillingStatisticsCacheModel billingStatisticsCacheModel = (BillingStatisticsCacheModel) object;
        if (billingStatisticsIndex == billingStatisticsCacheModel.billingStatisticsIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, billingStatisticsIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", billingStatisticsIndex=");
        sb.append(billingStatisticsIndex);
        sb.append(", actionDate=");
        sb.append(actionDate);
        sb.append(", startTime=");
        sb.append(startTime);
        sb.append(", endTime=");
        sb.append(endTime);
        sb.append(", status=");
        sb.append(status);
        sb.append(", totalNoOfUsersPicked=");
        sb.append(totalNoOfUsersPicked);
        sb.append(", totalNoOfUsersProcessed=");
        sb.append(totalNoOfUsersProcessed);
        sb.append(", noOfUsersBilledSuccessfully=");
        sb.append(noOfUsersBilledSuccessfully);
        sb.append(", noOfUsersFailed=");
        sb.append(noOfUsersFailed);
        sb.append(", noOfInvoices=");
        sb.append(noOfInvoices);
        sb.append(", duration=");
        sb.append(duration);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BillingStatistics toEntityModel()
    {
        BillingStatisticsImpl billingStatisticsImpl = new BillingStatisticsImpl();
        billingStatisticsImpl.setCompanyId(companyId);
        billingStatisticsImpl.setBillingStatisticsIndex(billingStatisticsIndex);
        if (actionDate == Long.MIN_VALUE)
        {
            billingStatisticsImpl.setActionDate(null);
        }
        else
        {
            billingStatisticsImpl.setActionDate(new Date(actionDate));
        }
        if (startTime == Long.MIN_VALUE)
        {
            billingStatisticsImpl.setStartTime(null);
        }
        else
        {
            billingStatisticsImpl.setStartTime(new Date(startTime));
        }
        if (endTime == Long.MIN_VALUE)
        {
            billingStatisticsImpl.setEndTime(null);
        }
        else
        {
            billingStatisticsImpl.setEndTime(new Date(endTime));
        }
        if (status == null)
        {
            billingStatisticsImpl.setStatus("");
        }
        else
        {
            billingStatisticsImpl.setStatus(status);
        }
        billingStatisticsImpl.setTotalNoOfUsersPicked(totalNoOfUsersPicked);
        billingStatisticsImpl.setTotalNoOfUsersProcessed(totalNoOfUsersProcessed);
        billingStatisticsImpl.setNoOfUsersBilledSuccessfully(noOfUsersBilledSuccessfully);
        billingStatisticsImpl.setNoOfUsersFailed(noOfUsersFailed);
        billingStatisticsImpl.setNoOfInvoices(noOfInvoices);
        billingStatisticsImpl.setDuration(duration);
        billingStatisticsImpl.resetOriginalValues();
        return billingStatisticsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        billingStatisticsIndex = objectInput.readLong();
        actionDate = objectInput.readLong();
        startTime = objectInput.readLong();
        endTime = objectInput.readLong();
        status = objectInput.readUTF();
        totalNoOfUsersPicked = objectInput.readLong();
        totalNoOfUsersProcessed = objectInput.readLong();
        noOfUsersBilledSuccessfully = objectInput.readLong();
        noOfUsersFailed = objectInput.readLong();
        noOfInvoices = objectInput.readLong();
        duration = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(billingStatisticsIndex);
        objectOutput.writeLong(actionDate);
        objectOutput.writeLong(startTime);
        objectOutput.writeLong(endTime);
        if (status == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(status);
        }
        objectOutput.writeLong(totalNoOfUsersPicked);
        objectOutput.writeLong(totalNoOfUsersProcessed);
        objectOutput.writeLong(noOfUsersBilledSuccessfully);
        objectOutput.writeLong(noOfUsersFailed);
        objectOutput.writeLong(noOfInvoices);
        objectOutput.writeLong(duration);
    }

    public long companyId;
    public long billingStatisticsIndex;
    public long actionDate;
    public long startTime;
    public long endTime;
    public String status;
    public long totalNoOfUsersPicked;
    public long totalNoOfUsersProcessed;
    public long noOfUsersBilledSuccessfully;
    public long noOfUsersFailed;
    public long noOfInvoices;
    public long duration;
}