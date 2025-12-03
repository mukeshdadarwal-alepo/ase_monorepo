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
package com.alepo.se.administrator.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubSystems}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubSystems
 * @generated
 */
public class SubSystemsWrapper extends BaseModelWrapper<SubSystems> implements ModelWrapper<SubSystems>, SubSystems
{

    public SubSystemsWrapper(SubSystems subSystems)
    {
        super(subSystems);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("subSystemIndex", getSubSystemIndex());
        attributes.put("subSystemId", getSubSystemId());
        attributes.put("subSystemType", getSubSystemType());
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
        Long subSystemIndex = (Long) attributes.get("subSystemIndex");
        if (subSystemIndex != null)
        {
            setSubSystemIndex(subSystemIndex);
        }
        String subSystemId = (String) attributes.get("subSystemId");
        if (subSystemId != null)
        {
            setSubSystemId(subSystemId);
        }
        String subSystemType = (String) attributes.get("subSystemType");
        if (subSystemType != null)
        {
            setSubSystemType(subSystemType);
        }
    }


    /**
     * Returns the company ID of this sub systems.
     *
     * @return the company ID of this sub systems
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this sub systems.
     *
     * @return the primary key of this sub systems
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the sub system ID of this sub systems.
     *
     * @return the sub system ID of this sub systems
     */
    @Override
    public String getSubSystemId()
    {
        return model.getSubSystemId();
    }


    /**
     * Returns the sub system index of this sub systems.
     *
     * @return the sub system index of this sub systems
     */
    @Override
    public long getSubSystemIndex()
    {
        return model.getSubSystemIndex();
    }


    /**
     * Returns the sub system type of this sub systems.
     *
     * @return the sub system type of this sub systems
     */
    @Override
    public String getSubSystemType()
    {
        return model.getSubSystemType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this sub systems.
     *
     * @param companyId the company ID of this sub systems
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this sub systems.
     *
     * @param primaryKey the primary key of this sub systems
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the sub system ID of this sub systems.
     *
     * @param subSystemId the sub system ID of this sub systems
     */
    @Override
    public void setSubSystemId(String subSystemId)
    {
        model.setSubSystemId(subSystemId);
    }


    /**
     * Sets the sub system index of this sub systems.
     *
     * @param subSystemIndex the sub system index of this sub systems
     */
    @Override
    public void setSubSystemIndex(long subSystemIndex)
    {
        model.setSubSystemIndex(subSystemIndex);
    }


    /**
     * Sets the sub system type of this sub systems.
     *
     * @param subSystemType the sub system type of this sub systems
     */
    @Override
    public void setSubSystemType(String subSystemType)
    {
        model.setSubSystemType(subSystemType);
    }


    @Override
    protected SubSystemsWrapper wrap(SubSystems subSystems)
    {
        return new SubSystemsWrapper(subSystems);
    }
}