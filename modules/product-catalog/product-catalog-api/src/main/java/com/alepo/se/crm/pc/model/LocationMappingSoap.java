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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class LocationMappingSoap implements Serializable
{

    public static LocationMappingSoap toSoapModel(LocationMapping model)
    {
        LocationMappingSoap soapModel = new LocationMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setLocationMappingIndex(model.getLocationMappingIndex());
        soapModel.setPortalId(model.getPortalId());
        soapModel.setStartIP(model.getStartIP());
        soapModel.setEndIP(model.getEndIP());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setIdentificationmethod(model.getIdentificationmethod());
        soapModel.setCommision(model.getCommision());
        soapModel.setSSID(model.getSSID());
        soapModel.setMacAddress(model.getMacAddress());
        soapModel.setLocationName(model.getLocationName());
        soapModel.setLocationId(model.getLocationId());
        soapModel.setLocationDescription(model.getLocationDescription());
        soapModel.setAccessControllerMAC(model.getAccessControllerMAC());
        soapModel.setNasIndex(model.getNasIndex());
        return soapModel;
    }


    public static LocationMappingSoap[] toSoapModels(LocationMapping[] models)
    {
        LocationMappingSoap[] soapModels = new LocationMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static LocationMappingSoap[][] toSoapModels(LocationMapping[][] models)
    {
        LocationMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new LocationMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new LocationMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static LocationMappingSoap[] toSoapModels(List<LocationMapping> models)
    {
        List<LocationMappingSoap> soapModels = new ArrayList<LocationMappingSoap>(models.size());
        for (LocationMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new LocationMappingSoap[soapModels.size()]);
    }


    public LocationMappingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _locationMappingIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setLocationMappingIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getLocationMappingIndex()
    {
        return _locationMappingIndex;
    }


    public void setLocationMappingIndex(long locationMappingIndex)
    {
        _locationMappingIndex = locationMappingIndex;
    }


    public String getPortalId()
    {
        return _portalId;
    }


    public void setPortalId(String portalId)
    {
        _portalId = portalId;
    }


    public Integer getStartIP()
    {
        return _startIP;
    }


    public void setStartIP(Integer startIP)
    {
        _startIP = startIP;
    }


    public Integer getEndIP()
    {
        return _endIP;
    }


    public void setEndIP(Integer endIP)
    {
        _endIP = endIP;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public String getIdentificationmethod()
    {
        return _identificationmethod;
    }


    public void setIdentificationmethod(String identificationmethod)
    {
        _identificationmethod = identificationmethod;
    }


    public long getCommision()
    {
        return _commision;
    }


    public void setCommision(long commision)
    {
        _commision = commision;
    }


    public String getSSID()
    {
        return _SSID;
    }


    public void setSSID(String SSID)
    {
        _SSID = SSID;
    }


    public String getMacAddress()
    {
        return _macAddress;
    }


    public void setMacAddress(String macAddress)
    {
        _macAddress = macAddress;
    }


    public String getLocationName()
    {
        return _locationName;
    }


    public void setLocationName(String locationName)
    {
        _locationName = locationName;
    }


    public String getLocationId()
    {
        return _locationId;
    }


    public void setLocationId(String locationId)
    {
        _locationId = locationId;
    }


    public String getLocationDescription()
    {
        return _locationDescription;
    }


    public void setLocationDescription(String locationDescription)
    {
        _locationDescription = locationDescription;
    }


    public String getAccessControllerMAC()
    {
        return _accessControllerMAC;
    }


    public void setAccessControllerMAC(String accessControllerMAC)
    {
        _accessControllerMAC = accessControllerMAC;
    }


    public Integer getNasIndex()
    {
        return _nasIndex;
    }


    public void setNasIndex(Integer nasIndex)
    {
        _nasIndex = nasIndex;
    }

    private long _companyId;
    private long _locationMappingIndex;
    private String _portalId;
    private Integer _startIP;
    private Integer _endIP;
    private long _affiliateIndex;
    private String _identificationmethod;
    private long _commision;
    private String _SSID;
    private String _macAddress;
    private String _locationName;
    private String _locationId;
    private String _locationDescription;
    private String _accessControllerMAC;
    private Integer _nasIndex;
}