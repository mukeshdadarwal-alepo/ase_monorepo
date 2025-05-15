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

import com.alepo.se.crm.pc.model.LocationMapping;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing LocationMapping in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LocationMappingCacheModel implements CacheModel<LocationMapping>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof LocationMappingCacheModel))
        {
            return false;
        }
        LocationMappingCacheModel locationMappingCacheModel = (LocationMappingCacheModel) object;
        if (locationMappingIndex == locationMappingCacheModel.locationMappingIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, locationMappingIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(31);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", locationMappingIndex=");
        sb.append(locationMappingIndex);
        sb.append(", portalId=");
        sb.append(portalId);
        sb.append(", startIP=");
        sb.append(startIP);
        sb.append(", endIP=");
        sb.append(endIP);
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", identificationmethod=");
        sb.append(identificationmethod);
        sb.append(", commision=");
        sb.append(commision);
        sb.append(", SSID=");
        sb.append(SSID);
        sb.append(", macAddress=");
        sb.append(macAddress);
        sb.append(", locationName=");
        sb.append(locationName);
        sb.append(", locationId=");
        sb.append(locationId);
        sb.append(", locationDescription=");
        sb.append(locationDescription);
        sb.append(", accessControllerMAC=");
        sb.append(accessControllerMAC);
        sb.append(", nasIndex=");
        sb.append(nasIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public LocationMapping toEntityModel()
    {
        LocationMappingImpl locationMappingImpl = new LocationMappingImpl();
        locationMappingImpl.setCompanyId(companyId);
        locationMappingImpl.setLocationMappingIndex(locationMappingIndex);
        if (portalId == null)
        {
            locationMappingImpl.setPortalId("");
        }
        else
        {
            locationMappingImpl.setPortalId(portalId);
        }
        locationMappingImpl.setStartIP(startIP);
        locationMappingImpl.setEndIP(endIP);
        locationMappingImpl.setAffiliateIndex(affiliateIndex);
        if (identificationmethod == null)
        {
            locationMappingImpl.setIdentificationmethod("");
        }
        else
        {
            locationMappingImpl.setIdentificationmethod(identificationmethod);
        }
        locationMappingImpl.setCommision(commision);
        if (SSID == null)
        {
            locationMappingImpl.setSSID("");
        }
        else
        {
            locationMappingImpl.setSSID(SSID);
        }
        if (macAddress == null)
        {
            locationMappingImpl.setMacAddress("");
        }
        else
        {
            locationMappingImpl.setMacAddress(macAddress);
        }
        if (locationName == null)
        {
            locationMappingImpl.setLocationName("");
        }
        else
        {
            locationMappingImpl.setLocationName(locationName);
        }
        if (locationId == null)
        {
            locationMappingImpl.setLocationId("");
        }
        else
        {
            locationMappingImpl.setLocationId(locationId);
        }
        if (locationDescription == null)
        {
            locationMappingImpl.setLocationDescription("");
        }
        else
        {
            locationMappingImpl.setLocationDescription(locationDescription);
        }
        if (accessControllerMAC == null)
        {
            locationMappingImpl.setAccessControllerMAC("");
        }
        else
        {
            locationMappingImpl.setAccessControllerMAC(accessControllerMAC);
        }
        locationMappingImpl.setNasIndex(nasIndex);
        locationMappingImpl.resetOriginalValues();
        return locationMappingImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        locationMappingIndex = objectInput.readLong();
        portalId = objectInput.readUTF();
        startIP = objectInput.readInt();
        endIP = objectInput.readInt();
        affiliateIndex = objectInput.readLong();
        identificationmethod = objectInput.readUTF();
        commision = objectInput.readLong();
        SSID = objectInput.readUTF();
        macAddress = objectInput.readUTF();
        locationName = objectInput.readUTF();
        locationId = objectInput.readUTF();
        locationDescription = objectInput.readUTF();
        accessControllerMAC = objectInput.readUTF();
        nasIndex = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(locationMappingIndex);
        if (portalId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(portalId);
        }
        objectOutput.writeInt(startIP);
        objectOutput.writeInt(endIP);
        objectOutput.writeLong(affiliateIndex);
        if (identificationmethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(identificationmethod);
        }
        objectOutput.writeLong(commision);
        if (SSID == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(SSID);
        }
        if (macAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(macAddress);
        }
        if (locationName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(locationName);
        }
        if (locationId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(locationId);
        }
        if (locationDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(locationDescription);
        }
        if (accessControllerMAC == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(accessControllerMAC);
        }
        objectOutput.writeInt(nasIndex);
    }

    public long companyId;
    public long locationMappingIndex;
    public String portalId;
    public int startIP;
    public int endIP;
    public long affiliateIndex;
    public String identificationmethod;
    public long commision;
    public String SSID;
    public String macAddress;
    public String locationName;
    public String locationId;
    public String locationDescription;
    public String accessControllerMAC;
    public int nasIndex;
}