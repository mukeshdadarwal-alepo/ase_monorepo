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
 * This class is a wrapper for {@link PlanServiceOptions}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptions
 * @generated
 */
public class PlanServiceOptionsWrapper extends BaseModelWrapper<PlanServiceOptions> implements ModelWrapper<PlanServiceOptions>, PlanServiceOptions
{

    public PlanServiceOptionsWrapper(PlanServiceOptions planServiceOptions)
    {
        super(planServiceOptions);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("planServiceOptionIndex", getPlanServiceOptionIndex());
        attributes.put("serviceIndex", getServiceIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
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
        Long planServiceOptionIndex = (Long) attributes.get("planServiceOptionIndex");
        if (planServiceOptionIndex != null)
        {
            setPlanServiceOptionIndex(planServiceOptionIndex);
        }
        Long serviceIndex = (Long) attributes.get("serviceIndex");
        if (serviceIndex != null)
        {
            setServiceIndex(serviceIndex);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
    }


    /**
     * Returns the company ID of this plan service options.
     *
     * @return the company ID of this plan service options
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the plan index of this plan service options.
     *
     * @return the plan index of this plan service options
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the plan service option index of this plan service options.
     *
     * @return the plan service option index of this plan service options
     */
    @Override
    public long getPlanServiceOptionIndex()
    {
        return model.getPlanServiceOptionIndex();
    }


    /**
     * Returns the primary key of this plan service options.
     *
     * @return the primary key of this plan service options
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service index of this plan service options.
     *
     * @return the service index of this plan service options
     */
    @Override
    public long getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Returns the service option index of this plan service options.
     *
     * @return the service option index of this plan service options
     */
    @Override
    public long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this plan service options.
     *
     * @param companyId the company ID of this plan service options
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the plan index of this plan service options.
     *
     * @param planIndex the plan index of this plan service options
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the plan service option index of this plan service options.
     *
     * @param planServiceOptionIndex the plan service option index of this plan service
     *            options
     */
    @Override
    public void setPlanServiceOptionIndex(long planServiceOptionIndex)
    {
        model.setPlanServiceOptionIndex(planServiceOptionIndex);
    }


    /**
     * Sets the primary key of this plan service options.
     *
     * @param primaryKey the primary key of this plan service options
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service index of this plan service options.
     *
     * @param serviceIndex the service index of this plan service options
     */
    @Override
    public void setServiceIndex(long serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service option index of this plan service options.
     *
     * @param serviceOptionIndex the service option index of this plan service options
     */
    @Override
    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    @Override
    protected PlanServiceOptionsWrapper wrap(PlanServiceOptions planServiceOptions)
    {
        return new PlanServiceOptionsWrapper(planServiceOptions);
    }
}