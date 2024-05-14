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
public class ZoneRatesPK implements Comparable<ZoneRatesPK>, Serializable
{

    public long zoneRateID;
    public String numberPrefix;


    public ZoneRatesPK()
    {
    }


    public ZoneRatesPK(long zoneRateID, String numberPrefix)
    {
        this.zoneRateID = zoneRateID;
        this.numberPrefix = numberPrefix;
    }


    public long getZoneRateID()
    {
        return zoneRateID;
    }


    public void setZoneRateID(long zoneRateID)
    {
        this.zoneRateID = zoneRateID;
    }


    public String getNumberPrefix()
    {
        return numberPrefix;
    }


    public void setNumberPrefix(String numberPrefix)
    {
        this.numberPrefix = numberPrefix;
    }


    @Override
    public int compareTo(ZoneRatesPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        if (zoneRateID < pk.zoneRateID)
        {
            value = -1;
        }
        else if (zoneRateID > pk.zoneRateID)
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
        value = numberPrefix.compareTo(pk.numberPrefix);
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
        if (!(object instanceof ZoneRatesPK))
        {
            return false;
        }
        ZoneRatesPK pk = (ZoneRatesPK) object;
        if ((zoneRateID == pk.zoneRateID) && numberPrefix.equals(pk.numberPrefix))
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
        hashCode = HashUtil.hash(hashCode, zoneRateID);
        hashCode = HashUtil.hash(hashCode, numberPrefix);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("zoneRateID=");
        sb.append(zoneRateID);
        sb.append(", numberPrefix=");
        sb.append(numberPrefix);
        sb.append("}");
        return sb.toString();
    }
}