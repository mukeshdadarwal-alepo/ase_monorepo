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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.ZoneRateNames;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ZoneRateNames in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ZoneRateNamesCacheModel implements CacheModel<ZoneRateNames>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ZoneRateNamesCacheModel))
        {
            return false;
        }
        ZoneRateNamesCacheModel zoneRateNamesCacheModel = (ZoneRateNamesCacheModel) object;
        if (zoneRateID == zoneRateNamesCacheModel.zoneRateID)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, zoneRateID);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", zoneRateID=");
        sb.append(zoneRateID);
        sb.append(", zoneRateName=");
        sb.append(zoneRateName);
        sb.append(", zoneRateDescription=");
        sb.append(zoneRateDescription);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", isRoute=");
        sb.append(isRoute);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ZoneRateNames toEntityModel()
    {
        ZoneRateNamesImpl zoneRateNamesImpl = new ZoneRateNamesImpl();
        zoneRateNamesImpl.setCompanyId(companyId);
        zoneRateNamesImpl.setZoneRateID(zoneRateID);
        if (zoneRateName == null)
        {
            zoneRateNamesImpl.setZoneRateName("");
        }
        else
        {
            zoneRateNamesImpl.setZoneRateName(zoneRateName);
        }
        zoneRateNamesImpl.setZoneRateDescription(zoneRateDescription);
        zoneRateNamesImpl.setAffiliateIndex(affiliateIndex);
        zoneRateNamesImpl.setIsRoute(isRoute);
        zoneRateNamesImpl.resetOriginalValues();
        return zoneRateNamesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        zoneRateID = objectInput.readLong();
        zoneRateName = objectInput.readUTF();
        zoneRateDescription = objectInput.readUTF();
        affiliateIndex = objectInput.readInt();
        isRoute = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(zoneRateID);
        if (zoneRateName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(zoneRateName);
        }
        if (zoneRateDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(zoneRateDescription);
        }
        objectOutput.writeInt(affiliateIndex);
        objectOutput.writeInt(isRoute);
    }

    public long companyId;
    public long zoneRateID;
    public String zoneRateName;
    public String zoneRateDescription;
    public int affiliateIndex;
    public int isRoute;
}