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
package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ZoneRateNames}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRateNames
 * @generated
 */
public class ZoneRateNamesWrapper extends BaseModelWrapper<ZoneRateNames> implements ModelWrapper<ZoneRateNames>, ZoneRateNames
{

    public ZoneRateNamesWrapper(ZoneRateNames zoneRateNames)
    {
        super(zoneRateNames);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("zoneRateID", getZoneRateID());
        attributes.put("zoneRateName", getZoneRateName());
        attributes.put("zoneRateDescription", getZoneRateDescription());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("isRoute", getIsRoute());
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
        Long zoneRateID = (Long) attributes.get("zoneRateID");
        if (zoneRateID != null)
        {
            setZoneRateID(zoneRateID);
        }
        String zoneRateName = (String) attributes.get("zoneRateName");
        if (zoneRateName != null)
        {
            setZoneRateName(zoneRateName);
        }
        String zoneRateDescription = (String) attributes.get("zoneRateDescription");
        if (zoneRateDescription != null)
        {
            setZoneRateDescription(zoneRateDescription);
        }
        Integer affiliateIndex = (Integer) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Integer isRoute = (Integer) attributes.get("isRoute");
        if (isRoute != null)
        {
            setIsRoute(isRoute);
        }
    }


    /**
     * Returns the affiliate index of this zone rate names.
     *
     * @return the affiliate index of this zone rate names
     */
    @Override
    public int getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the company ID of this zone rate names.
     *
     * @return the company ID of this zone rate names
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the is route of this zone rate names.
     *
     * @return the is route of this zone rate names
     */
    @Override
    public int getIsRoute()
    {
        return model.getIsRoute();
    }


    /**
     * Returns the primary key of this zone rate names.
     *
     * @return the primary key of this zone rate names
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the zone rate description of this zone rate names.
     *
     * @return the zone rate description of this zone rate names
     */
    @Override
    public String getZoneRateDescription()
    {
        return model.getZoneRateDescription();
    }


    /**
     * Returns the zone rate ID of this zone rate names.
     *
     * @return the zone rate ID of this zone rate names
     */
    @Override
    public long getZoneRateID()
    {
        return model.getZoneRateID();
    }


    /**
     * Returns the zone rate name of this zone rate names.
     *
     * @return the zone rate name of this zone rate names
     */
    @Override
    public String getZoneRateName()
    {
        return model.getZoneRateName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this zone rate names.
     *
     * @param affiliateIndex the affiliate index of this zone rate names
     */
    @Override
    public void setAffiliateIndex(int affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the company ID of this zone rate names.
     *
     * @param companyId the company ID of this zone rate names
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the is route of this zone rate names.
     *
     * @param isRoute the is route of this zone rate names
     */
    @Override
    public void setIsRoute(int isRoute)
    {
        model.setIsRoute(isRoute);
    }


    /**
     * Sets the primary key of this zone rate names.
     *
     * @param primaryKey the primary key of this zone rate names
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the zone rate description of this zone rate names.
     *
     * @param zoneRateDescription the zone rate description of this zone rate names
     */
    @Override
    public void setZoneRateDescription(String zoneRateDescription)
    {
        model.setZoneRateDescription(zoneRateDescription);
    }


    /**
     * Sets the zone rate ID of this zone rate names.
     *
     * @param zoneRateID the zone rate ID of this zone rate names
     */
    @Override
    public void setZoneRateID(long zoneRateID)
    {
        model.setZoneRateID(zoneRateID);
    }


    /**
     * Sets the zone rate name of this zone rate names.
     *
     * @param zoneRateName the zone rate name of this zone rate names
     */
    @Override
    public void setZoneRateName(String zoneRateName)
    {
        model.setZoneRateName(zoneRateName);
    }


    @Override
    protected ZoneRateNamesWrapper wrap(ZoneRateNames zoneRateNames)
    {
        return new ZoneRateNamesWrapper(zoneRateNames);
    }
}