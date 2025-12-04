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
package com.alepo.se.crm.rc.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RatePlanPeriodPK implements Comparable<RatePlanPeriodPK>, Serializable
{

    public int ratePlanIndex;
    public int daysInWeek;
    public int startTime;
    public int holidayPolicyIndex;


    public RatePlanPeriodPK()
    {
    }


    public RatePlanPeriodPK(int ratePlanIndex, int daysInWeek, int startTime, int holidayPolicyIndex)
    {
        this.ratePlanIndex = ratePlanIndex;
        this.daysInWeek = daysInWeek;
        this.startTime = startTime;
        this.holidayPolicyIndex = holidayPolicyIndex;
    }


    public int getRatePlanIndex()
    {
        return ratePlanIndex;
    }


    public void setRatePlanIndex(int ratePlanIndex)
    {
        this.ratePlanIndex = ratePlanIndex;
    }


    public int getDaysInWeek()
    {
        return daysInWeek;
    }


    public void setDaysInWeek(int daysInWeek)
    {
        this.daysInWeek = daysInWeek;
    }


    public int getStartTime()
    {
        return startTime;
    }


    public void setStartTime(int startTime)
    {
        this.startTime = startTime;
    }


    public int getHolidayPolicyIndex()
    {
        return holidayPolicyIndex;
    }


    public void setHolidayPolicyIndex(int holidayPolicyIndex)
    {
        this.holidayPolicyIndex = holidayPolicyIndex;
    }


    @Override
    public int compareTo(RatePlanPeriodPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        if (ratePlanIndex < pk.ratePlanIndex)
        {
            value = -1;
        }
        else if (ratePlanIndex > pk.ratePlanIndex)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        if (daysInWeek < pk.daysInWeek)
        {
            value = -1;
        }
        else if (daysInWeek > pk.daysInWeek)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        if (startTime < pk.startTime)
        {
            value = -1;
        }
        else if (startTime > pk.startTime)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        if (holidayPolicyIndex < pk.holidayPolicyIndex)
        {
            value = -1;
        }
        else if (holidayPolicyIndex > pk.holidayPolicyIndex)
        {
            value = 1;
        }
        else
        {
            value = 0;
        }
        if (value != 0)
        {
            return value;
        }
        return 0;
    }


    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof RatePlanPeriodPK))
        {
            return false;
        }
        RatePlanPeriodPK pk = (RatePlanPeriodPK) object;
        if ((ratePlanIndex == pk.ratePlanIndex) && (daysInWeek == pk.daysInWeek) && (startTime == pk.startTime)
                && (holidayPolicyIndex == pk.holidayPolicyIndex))
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    @Override
    public int hashCode()
    {
        int hashCode = 0;
        hashCode = HashUtil.hash(hashCode, ratePlanIndex);
        hashCode = HashUtil.hash(hashCode, daysInWeek);
        hashCode = HashUtil.hash(hashCode, startTime);
        hashCode = HashUtil.hash(hashCode, holidayPolicyIndex);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(10);
        sb.append("{");
        sb.append("ratePlanIndex=");
        sb.append(ratePlanIndex);
        sb.append(", daysInWeek=");
        sb.append(daysInWeek);
        sb.append(", startTime=");
        sb.append(startTime);
        sb.append(", holidayPolicyIndex=");
        sb.append(holidayPolicyIndex);
        sb.append("}");
        return sb.toString();
    }
}