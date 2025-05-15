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
 * This class is a wrapper for {@link PlanContractMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanContractMapping
 * @generated
 */
public class PlanContractMappingWrapper extends BaseModelWrapper<PlanContractMapping>
        implements
            ModelWrapper<PlanContractMapping>,
            PlanContractMapping
{

    public PlanContractMappingWrapper(PlanContractMapping planContractMapping)
    {
        super(planContractMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("planContractMappingIndex", getPlanContractMappingIndex());
        attributes.put("planIndex", getPlanIndex());
        attributes.put("contractIndex", getContractIndex());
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
        Long planContractMappingIndex = (Long) attributes.get("planContractMappingIndex");
        if (planContractMappingIndex != null)
        {
            setPlanContractMappingIndex(planContractMappingIndex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        Long contractIndex = (Long) attributes.get("contractIndex");
        if (contractIndex != null)
        {
            setContractIndex(contractIndex);
        }
    }


    /**
     * Returns the company ID of this plan contract mapping.
     *
     * @return the company ID of this plan contract mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contract index of this plan contract mapping.
     *
     * @return the contract index of this plan contract mapping
     */
    @Override
    public long getContractIndex()
    {
        return model.getContractIndex();
    }


    /**
     * Returns the plan contract mapping index of this plan contract mapping.
     *
     * @return the plan contract mapping index of this plan contract mapping
     */
    @Override
    public long getPlanContractMappingIndex()
    {
        return model.getPlanContractMappingIndex();
    }


    /**
     * Returns the plan index of this plan contract mapping.
     *
     * @return the plan index of this plan contract mapping
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this plan contract mapping.
     *
     * @return the primary key of this plan contract mapping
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
     * Sets the company ID of this plan contract mapping.
     *
     * @param companyId the company ID of this plan contract mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contract index of this plan contract mapping.
     *
     * @param contractIndex the contract index of this plan contract mapping
     */
    @Override
    public void setContractIndex(long contractIndex)
    {
        model.setContractIndex(contractIndex);
    }


    /**
     * Sets the plan contract mapping index of this plan contract mapping.
     *
     * @param planContractMappingIndex the plan contract mapping index of this plan
     *            contract mapping
     */
    @Override
    public void setPlanContractMappingIndex(long planContractMappingIndex)
    {
        model.setPlanContractMappingIndex(planContractMappingIndex);
    }


    /**
     * Sets the plan index of this plan contract mapping.
     *
     * @param planIndex the plan index of this plan contract mapping
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this plan contract mapping.
     *
     * @param primaryKey the primary key of this plan contract mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected PlanContractMappingWrapper wrap(PlanContractMapping planContractMapping)
    {
        return new PlanContractMappingWrapper(planContractMapping);
    }
}