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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link LocationMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LocationMapping
 * @generated
 */
public class LocationMappingWrapper extends BaseModelWrapper<LocationMapping> implements LocationMapping, ModelWrapper<LocationMapping>
{

    public LocationMappingWrapper(LocationMapping locationMapping)
    {
        super(locationMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("locationMappingIndex", getLocationMappingIndex());
        attributes.put("portalId", getPortalId());
        attributes.put("startIP", getStartIP());
        attributes.put("endIP", getEndIP());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("identificationmethod", getIdentificationmethod());
        attributes.put("commision", getCommision());
        attributes.put("SSID", getSSID());
        attributes.put("macAddress", getMacAddress());
        attributes.put("locationName", getLocationName());
        attributes.put("locationId", getLocationId());
        attributes.put("locationDescription", getLocationDescription());
        attributes.put("accessControllerMAC", getAccessControllerMAC());
        attributes.put("nasIndex", getNasIndex());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long locationMappingIndex = (Long) attributes.get("locationMappingIndex");
        if (locationMappingIndex != null)
        {
            setLocationMappingIndex(locationMappingIndex);
        }
        String portalId = (String) attributes.get("portalId");
        if (portalId != null)
        {
            setPortalId(portalId);
        }
        Integer startIP = (Integer) attributes.get("startIP");
        if (startIP != null)
        {
            setStartIP(startIP);
        }
        Integer endIP = (Integer) attributes.get("endIP");
        if (endIP != null)
        {
            setEndIP(endIP);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        String identificationmethod = (String) attributes.get("identificationmethod");
        if (identificationmethod != null)
        {
            setIdentificationmethod(identificationmethod);
        }
        Long commision = (Long) attributes.get("commision");
        if (commision != null)
        {
            setCommision(commision);
        }
        String SSID = (String) attributes.get("SSID");
        if (SSID != null)
        {
            setSSID(SSID);
        }
        String macAddress = (String) attributes.get("macAddress");
        if (macAddress != null)
        {
            setMacAddress(macAddress);
        }
        String locationName = (String) attributes.get("locationName");
        if (locationName != null)
        {
            setLocationName(locationName);
        }
        String locationId = (String) attributes.get("locationId");
        if (locationId != null)
        {
            setLocationId(locationId);
        }
        String locationDescription = (String) attributes.get("locationDescription");
        if (locationDescription != null)
        {
            setLocationDescription(locationDescription);
        }
        String accessControllerMAC = (String) attributes.get("accessControllerMAC");
        if (accessControllerMAC != null)
        {
            setAccessControllerMAC(accessControllerMAC);
        }
        Integer nasIndex = (Integer) attributes.get("nasIndex");
        if (nasIndex != null)
        {
            setNasIndex(nasIndex);
        }
    }


    /**
     * Returns the access controller mac of this location mapping.
     *
     * @return the access controller mac of this location mapping
     */
    @Override
    public String getAccessControllerMAC()
    {
        return model.getAccessControllerMAC();
    }


    /**
     * Returns the affiliate index of this location mapping.
     *
     * @return the affiliate index of this location mapping
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the commision of this location mapping.
     *
     * @return the commision of this location mapping
     */
    @Override
    public long getCommision()
    {
        return model.getCommision();
    }


    /**
     * Returns the company ID of this location mapping.
     *
     * @return the company ID of this location mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the end ip of this location mapping.
     *
     * @return the end ip of this location mapping
     */
    @Override
    public Integer getEndIP()
    {
        return model.getEndIP();
    }


    /**
     * Returns the identificationmethod of this location mapping.
     *
     * @return the identificationmethod of this location mapping
     */
    @Override
    public String getIdentificationmethod()
    {
        return model.getIdentificationmethod();
    }


    /**
     * Returns the location description of this location mapping.
     *
     * @return the location description of this location mapping
     */
    @Override
    public String getLocationDescription()
    {
        return model.getLocationDescription();
    }


    /**
     * Returns the location ID of this location mapping.
     *
     * @return the location ID of this location mapping
     */
    @Override
    public String getLocationId()
    {
        return model.getLocationId();
    }


    /**
     * Returns the location mapping index of this location mapping.
     *
     * @return the location mapping index of this location mapping
     */
    @Override
    public long getLocationMappingIndex()
    {
        return model.getLocationMappingIndex();
    }


    /**
     * Returns the location name of this location mapping.
     *
     * @return the location name of this location mapping
     */
    @Override
    public String getLocationName()
    {
        return model.getLocationName();
    }


    /**
     * Returns the mac address of this location mapping.
     *
     * @return the mac address of this location mapping
     */
    @Override
    public String getMacAddress()
    {
        return model.getMacAddress();
    }


    /**
     * Returns the nas index of this location mapping.
     *
     * @return the nas index of this location mapping
     */
    @Override
    public Integer getNasIndex()
    {
        return model.getNasIndex();
    }


    /**
     * Returns the portal ID of this location mapping.
     *
     * @return the portal ID of this location mapping
     */
    @Override
    public String getPortalId()
    {
        return model.getPortalId();
    }


    /**
     * Returns the primary key of this location mapping.
     *
     * @return the primary key of this location mapping
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the ssid of this location mapping.
     *
     * @return the ssid of this location mapping
     */
    @Override
    public String getSSID()
    {
        return model.getSSID();
    }


    /**
     * Returns the start ip of this location mapping.
     *
     * @return the start ip of this location mapping
     */
    @Override
    public Integer getStartIP()
    {
        return model.getStartIP();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the access controller mac of this location mapping.
     *
     * @param accessControllerMAC the access controller mac of this location mapping
     */
    @Override
    public void setAccessControllerMAC(String accessControllerMAC)
    {
        model.setAccessControllerMAC(accessControllerMAC);
    }


    /**
     * Sets the affiliate index of this location mapping.
     *
     * @param affiliateIndex the affiliate index of this location mapping
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the commision of this location mapping.
     *
     * @param commision the commision of this location mapping
     */
    @Override
    public void setCommision(long commision)
    {
        model.setCommision(commision);
    }


    /**
     * Sets the company ID of this location mapping.
     *
     * @param companyId the company ID of this location mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the end ip of this location mapping.
     *
     * @param endIP the end ip of this location mapping
     */
    @Override
    public void setEndIP(Integer endIP)
    {
        model.setEndIP(endIP);
    }


    /**
     * Sets the identificationmethod of this location mapping.
     *
     * @param identificationmethod the identificationmethod of this location mapping
     */
    @Override
    public void setIdentificationmethod(String identificationmethod)
    {
        model.setIdentificationmethod(identificationmethod);
    }


    /**
     * Sets the location description of this location mapping.
     *
     * @param locationDescription the location description of this location mapping
     */
    @Override
    public void setLocationDescription(String locationDescription)
    {
        model.setLocationDescription(locationDescription);
    }


    /**
     * Sets the location ID of this location mapping.
     *
     * @param locationId the location ID of this location mapping
     */
    @Override
    public void setLocationId(String locationId)
    {
        model.setLocationId(locationId);
    }


    /**
     * Sets the location mapping index of this location mapping.
     *
     * @param locationMappingIndex the location mapping index of this location mapping
     */
    @Override
    public void setLocationMappingIndex(long locationMappingIndex)
    {
        model.setLocationMappingIndex(locationMappingIndex);
    }


    /**
     * Sets the location name of this location mapping.
     *
     * @param locationName the location name of this location mapping
     */
    @Override
    public void setLocationName(String locationName)
    {
        model.setLocationName(locationName);
    }


    /**
     * Sets the mac address of this location mapping.
     *
     * @param macAddress the mac address of this location mapping
     */
    @Override
    public void setMacAddress(String macAddress)
    {
        model.setMacAddress(macAddress);
    }


    /**
     * Sets the nas index of this location mapping.
     *
     * @param nasIndex the nas index of this location mapping
     */
    @Override
    public void setNasIndex(Integer nasIndex)
    {
        model.setNasIndex(nasIndex);
    }


    /**
     * Sets the portal ID of this location mapping.
     *
     * @param portalId the portal ID of this location mapping
     */
    @Override
    public void setPortalId(String portalId)
    {
        model.setPortalId(portalId);
    }


    /**
     * Sets the primary key of this location mapping.
     *
     * @param primaryKey the primary key of this location mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the ssid of this location mapping.
     *
     * @param SSID the ssid of this location mapping
     */
    @Override
    public void setSSID(String SSID)
    {
        model.setSSID(SSID);
    }


    /**
     * Sets the start ip of this location mapping.
     *
     * @param startIP the start ip of this location mapping
     */
    @Override
    public void setStartIP(Integer startIP)
    {
        model.setStartIP(startIP);
    }


    @Override
    protected LocationMappingWrapper wrap(LocationMapping locationMapping)
    {
        return new LocationMappingWrapper(locationMapping);
    }
}