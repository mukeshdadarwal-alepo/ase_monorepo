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

import com.alepo.se.crm.subscriber.model.RefillHistoryLog;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing RefillHistoryLog in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RefillHistoryLogCacheModel implements CacheModel<RefillHistoryLog>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RefillHistoryLogCacheModel))
        {
            return false;
        }
        RefillHistoryLogCacheModel refillHistoryLogCacheModel = (RefillHistoryLogCacheModel) object;
        if (refillhistoryindex == refillHistoryLogCacheModel.refillhistoryindex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, refillhistoryindex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", refillhistoryindex=");
        sb.append(refillhistoryindex);
        sb.append(", pcofferid=");
        sb.append(pcofferid);
        sb.append(", offercost=");
        sb.append(offercost);
        sb.append(", eventlogIndex=");
        sb.append(eventlogIndex);
        sb.append(", refilldate=");
        sb.append(refilldate);
        sb.append(", userindex=");
        sb.append(userindex);
        sb.append(", userid=");
        sb.append(userid);
        sb.append(", subscriptionidentifier=");
        sb.append(subscriptionidentifier);
        sb.append(", affiliateindex=");
        sb.append(affiliateindex);
        sb.append(", dispatchorderdetailindex=");
        sb.append(dispatchorderdetailindex);
        sb.append(", performedby=");
        sb.append(performedby);
        sb.append(", sources=");
        sb.append(sources);
        sb.append(", remark=");
        sb.append(remark);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public RefillHistoryLog toEntityModel()
    {
        RefillHistoryLogImpl refillHistoryLogImpl = new RefillHistoryLogImpl();
        refillHistoryLogImpl.setCompanyId(companyId);
        refillHistoryLogImpl.setRefillhistoryindex(refillhistoryindex);
        if (pcofferid == null)
        {
            refillHistoryLogImpl.setPcofferid("");
        }
        else
        {
            refillHistoryLogImpl.setPcofferid(pcofferid);
        }
        refillHistoryLogImpl.setOffercost(offercost);
        refillHistoryLogImpl.setEventlogIndex(eventlogIndex);
        if (refilldate == Long.MIN_VALUE)
        {
            refillHistoryLogImpl.setRefilldate(null);
        }
        else
        {
            refillHistoryLogImpl.setRefilldate(new Date(refilldate));
        }
        refillHistoryLogImpl.setUserindex(userindex);
        if (userid == null)
        {
            refillHistoryLogImpl.setUserid("");
        }
        else
        {
            refillHistoryLogImpl.setUserid(userid);
        }
        if (subscriptionidentifier == null)
        {
            refillHistoryLogImpl.setSubscriptionidentifier("");
        }
        else
        {
            refillHistoryLogImpl.setSubscriptionidentifier(subscriptionidentifier);
        }
        refillHistoryLogImpl.setAffiliateindex(affiliateindex);
        refillHistoryLogImpl.setDispatchorderdetailindex(dispatchorderdetailindex);
        if (performedby == null)
        {
            refillHistoryLogImpl.setPerformedby("");
        }
        else
        {
            refillHistoryLogImpl.setPerformedby(performedby);
        }
        if (sources == null)
        {
            refillHistoryLogImpl.setSources("");
        }
        else
        {
            refillHistoryLogImpl.setSources(sources);
        }
        if (remark == null)
        {
            refillHistoryLogImpl.setRemark("");
        }
        else
        {
            refillHistoryLogImpl.setRemark(remark);
        }
        refillHistoryLogImpl.resetOriginalValues();
        return refillHistoryLogImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        refillhistoryindex = objectInput.readLong();
        pcofferid = objectInput.readUTF();
        offercost = objectInput.readDouble();
        eventlogIndex = objectInput.readLong();
        refilldate = objectInput.readLong();
        userindex = objectInput.readLong();
        userid = objectInput.readUTF();
        subscriptionidentifier = objectInput.readUTF();
        affiliateindex = objectInput.readLong();
        dispatchorderdetailindex = objectInput.readLong();
        performedby = objectInput.readUTF();
        sources = objectInput.readUTF();
        remark = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(refillhistoryindex);
        if (pcofferid == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pcofferid);
        }
        objectOutput.writeDouble(offercost);
        objectOutput.writeLong(eventlogIndex);
        objectOutput.writeLong(refilldate);
        objectOutput.writeLong(userindex);
        if (userid == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userid);
        }
        if (subscriptionidentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriptionidentifier);
        }
        objectOutput.writeLong(affiliateindex);
        objectOutput.writeLong(dispatchorderdetailindex);
        if (performedby == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(performedby);
        }
        if (sources == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sources);
        }
        if (remark == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(remark);
        }
    }

    public long companyId;
    public long refillhistoryindex;
    public String pcofferid;
    public double offercost;
    public long eventlogIndex;
    public long refilldate;
    public long userindex;
    public String userid;
    public String subscriptionidentifier;
    public long affiliateindex;
    public long dispatchorderdetailindex;
    public String performedby;
    public String sources;
    public String remark;
}