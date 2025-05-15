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
 * This class is a wrapper for {@link LocationPlanMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LocationPlanMapping
 * @generated
 */
public class LocationPlanMappingWrapper extends BaseModelWrapper<LocationPlanMapping>
        implements
            LocationPlanMapping,
            ModelWrapper<LocationPlanMapping>
{

    public LocationPlanMappingWrapper(LocationPlanMapping locationPlanMapping)
    {
        super(locationPlanMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("locationPlanMappingIndex", getLocationPlanMappingIndex());
        attributes.put("locationIndex", getLocationIndex());
        attributes.put("planIndex", getPlanIndex());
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
        Long locationPlanMappingIndex = (Long) attributes.get("locationPlanMappingIndex");
        if (locationPlanMappingIndex != null)
        {
            setLocationPlanMappingIndex(locationPlanMappingIndex);
        }
        Long locationIndex = (Long) attributes.get("locationIndex");
        if (locationIndex != null)
        {
            setLocationIndex(locationIndex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
    }


    /**
     * Returns the company ID of this location plan mapping.
     *
     * @return the company ID of this location plan mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the location index of this location plan mapping.
     *
     * @return the location index of this location plan mapping
     */
    @Override
    public long getLocationIndex()
    {
        return model.getLocationIndex();
    }


    /**
     * Returns the location plan mapping index of this location plan mapping.
     *
     * @return the location plan mapping index of this location plan mapping
     */
    @Override
    public long getLocationPlanMappingIndex()
    {
        return model.getLocationPlanMappingIndex();
    }


    /**
     * Returns the plan index of this location plan mapping.
     *
     * @return the plan index of this location plan mapping
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this location plan mapping.
     *
     * @return the primary key of this location plan mapping
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this location plan mapping.
     *
     * @param companyId the company ID of this location plan mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the location index of this location plan mapping.
     *
     * @param locationIndex the location index of this location plan mapping
     */
    @Override
    public void setLocationIndex(long locationIndex)
    {
        model.setLocationIndex(locationIndex);
    }


    /**
     * Sets the location plan mapping index of this location plan mapping.
     *
     * @param locationPlanMappingIndex the location plan mapping index of this location
     *            plan mapping
     */
    @Override
    public void setLocationPlanMappingIndex(long locationPlanMappingIndex)
    {
        model.setLocationPlanMappingIndex(locationPlanMappingIndex);
    }


    /**
     * Sets the plan index of this location plan mapping.
     *
     * @param planIndex the plan index of this location plan mapping
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this location plan mapping.
     *
     * @param primaryKey the primary key of this location plan mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected LocationPlanMappingWrapper wrap(LocationPlanMapping locationPlanMapping)
    {
        return new LocationPlanMappingWrapper(locationPlanMapping);
    }
}