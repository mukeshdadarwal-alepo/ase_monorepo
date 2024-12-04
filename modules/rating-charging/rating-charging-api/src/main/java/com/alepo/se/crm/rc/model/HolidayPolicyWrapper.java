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
 * This class is a wrapper for {@link HolidayPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HolidayPolicy
 * @generated
 */
public class HolidayPolicyWrapper extends BaseModelWrapper<HolidayPolicy> implements HolidayPolicy, ModelWrapper<HolidayPolicy>
{

    public HolidayPolicyWrapper(HolidayPolicy holidayPolicy)
    {
        super(holidayPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("holidayPolicyIndex", getHolidayPolicyIndex());
        attributes.put("holidayPolicyName", getHolidayPolicyName());
        attributes.put("description", getDescription());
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
        Long holidayPolicyIndex = (Long) attributes.get("holidayPolicyIndex");
        if (holidayPolicyIndex != null)
        {
            setHolidayPolicyIndex(holidayPolicyIndex);
        }
        String holidayPolicyName = (String) attributes.get("holidayPolicyName");
        if (holidayPolicyName != null)
        {
            setHolidayPolicyName(holidayPolicyName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
    }


    /**
     * Returns the company ID of this holiday policy.
     *
     * @return the company ID of this holiday policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this holiday policy.
     *
     * @return the description of this holiday policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the holiday policy index of this holiday policy.
     *
     * @return the holiday policy index of this holiday policy
     */
    @Override
    public long getHolidayPolicyIndex()
    {
        return model.getHolidayPolicyIndex();
    }


    /**
     * Returns the holiday policy name of this holiday policy.
     *
     * @return the holiday policy name of this holiday policy
     */
    @Override
    public String getHolidayPolicyName()
    {
        return model.getHolidayPolicyName();
    }


    /**
     * Returns the primary key of this holiday policy.
     *
     * @return the primary key of this holiday policy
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
     * Sets the company ID of this holiday policy.
     *
     * @param companyId the company ID of this holiday policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this holiday policy.
     *
     * @param description the description of this holiday policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the holiday policy index of this holiday policy.
     *
     * @param holidayPolicyIndex the holiday policy index of this holiday policy
     */
    @Override
    public void setHolidayPolicyIndex(long holidayPolicyIndex)
    {
        model.setHolidayPolicyIndex(holidayPolicyIndex);
    }


    /**
     * Sets the holiday policy name of this holiday policy.
     *
     * @param holidayPolicyName the holiday policy name of this holiday policy
     */
    @Override
    public void setHolidayPolicyName(String holidayPolicyName)
    {
        model.setHolidayPolicyName(holidayPolicyName);
    }


    /**
     * Sets the primary key of this holiday policy.
     *
     * @param primaryKey the primary key of this holiday policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected HolidayPolicyWrapper wrap(HolidayPolicy holidayPolicy)
    {
        return new HolidayPolicyWrapper(holidayPolicy);
    }
}