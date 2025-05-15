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

import com.alepo.se.crm.pc.model.LocationPlanMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing LocationPlanMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LocationPlanMappingCacheModel implements CacheModel<LocationPlanMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof LocationPlanMappingCacheModel))
        {
            return false;
        }
        LocationPlanMappingCacheModel locationPlanMappingCacheModel = (LocationPlanMappingCacheModel) object;
        if (locationPlanMappingIndex == locationPlanMappingCacheModel.locationPlanMappingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, locationPlanMappingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", locationPlanMappingIndex=");
        sb.append(locationPlanMappingIndex);
        sb.append(", locationIndex=");
        sb.append(locationIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public LocationPlanMapping toEntityModel()
    {
        LocationPlanMappingImpl locationPlanMappingImpl = new LocationPlanMappingImpl();
        locationPlanMappingImpl.setCompanyId(companyId);
        locationPlanMappingImpl.setLocationPlanMappingIndex(locationPlanMappingIndex);
        locationPlanMappingImpl.setLocationIndex(locationIndex);
        locationPlanMappingImpl.setPlanIndex(planIndex);
        locationPlanMappingImpl.resetOriginalValues();
        return locationPlanMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        locationPlanMappingIndex = objectInput.readLong();
        locationIndex = objectInput.readLong();
        planIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(locationPlanMappingIndex);
        objectOutput.writeLong(locationIndex);
        objectOutput.writeLong(planIndex);
    }

    public long companyId;
    public long locationPlanMappingIndex;
    public long locationIndex;
    public long planIndex;
}