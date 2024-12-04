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
 * This class is a wrapper for {@link TieredTariffPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicy
 * @generated
 */
public class TieredTariffPolicyWrapper extends BaseModelWrapper<TieredTariffPolicy> implements ModelWrapper<TieredTariffPolicy>, TieredTariffPolicy
{

    public TieredTariffPolicyWrapper(TieredTariffPolicy tieredTariffPolicy)
    {
        super(tieredTariffPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("tieredTariffPolicyIndex", getTieredTariffPolicyIndex());
        attributes.put("name", getName());
        attributes.put("description", getDescription());
        attributes.put("countFreeTime", getCountFreeTime());
        attributes.put("accumulation", getAccumulation());
        attributes.put("nonAccumulated", isNonAccumulated());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("serviceIdentifier", getServiceIdentifier());
        attributes.put("ratingGroupidentifier", getRatingGroupidentifier());
        attributes.put("isActive", getIsActive());
        attributes.put("usageAccumulator", getUsageAccumulator());
        attributes.put("serviceUnitType", getServiceUnitType());
        attributes.put("isPcrf", getIsPcrf());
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
        Long tieredTariffPolicyIndex = (Long) attributes.get("tieredTariffPolicyIndex");
        if (tieredTariffPolicyIndex != null)
        {
            setTieredTariffPolicyIndex(tieredTariffPolicyIndex);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer countFreeTime = (Integer) attributes.get("countFreeTime");
        if (countFreeTime != null)
        {
            setCountFreeTime(countFreeTime);
        }
        Integer accumulation = (Integer) attributes.get("accumulation");
        if (accumulation != null)
        {
            setAccumulation(accumulation);
        }
        Boolean nonAccumulated = (Boolean) attributes.get("nonAccumulated");
        if (nonAccumulated != null)
        {
            setNonAccumulated(nonAccumulated);
        }
        Integer affiliateIndex = (Integer) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Integer serviceIdentifier = (Integer) attributes.get("serviceIdentifier");
        if (serviceIdentifier != null)
        {
            setServiceIdentifier(serviceIdentifier);
        }
        Integer ratingGroupidentifier = (Integer) attributes.get("ratingGroupidentifier");
        if (ratingGroupidentifier != null)
        {
            setRatingGroupidentifier(ratingGroupidentifier);
        }
        Integer isActive = (Integer) attributes.get("isActive");
        if (isActive != null)
        {
            setIsActive(isActive);
        }
        String usageAccumulator = (String) attributes.get("usageAccumulator");
        if (usageAccumulator != null)
        {
            setUsageAccumulator(usageAccumulator);
        }
        String serviceUnitType = (String) attributes.get("serviceUnitType");
        if (serviceUnitType != null)
        {
            setServiceUnitType(serviceUnitType);
        }
        Integer isPcrf = (Integer) attributes.get("isPcrf");
        if (isPcrf != null)
        {
            setIsPcrf(isPcrf);
        }
    }


    /**
     * Returns the accumulation of this tiered tariff policy.
     *
     * @return the accumulation of this tiered tariff policy
     */
    @Override
    public int getAccumulation()
    {
        return model.getAccumulation();
    }


    /**
     * Returns the affiliate index of this tiered tariff policy.
     *
     * @return the affiliate index of this tiered tariff policy
     */
    @Override
    public int getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the company ID of this tiered tariff policy.
     *
     * @return the company ID of this tiered tariff policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the count free time of this tiered tariff policy.
     *
     * @return the count free time of this tiered tariff policy
     */
    @Override
    public int getCountFreeTime()
    {
        return model.getCountFreeTime();
    }


    /**
     * Returns the description of this tiered tariff policy.
     *
     * @return the description of this tiered tariff policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the is active of this tiered tariff policy.
     *
     * @return the is active of this tiered tariff policy
     */
    @Override
    public int getIsActive()
    {
        return model.getIsActive();
    }


    /**
     * Returns the is pcrf of this tiered tariff policy.
     *
     * @return the is pcrf of this tiered tariff policy
     */
    @Override
    public int getIsPcrf()
    {
        return model.getIsPcrf();
    }


    /**
     * Returns the name of this tiered tariff policy.
     *
     * @return the name of this tiered tariff policy
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the non accumulated of this tiered tariff policy.
     *
     * @return the non accumulated of this tiered tariff policy
     */
    @Override
    public boolean getNonAccumulated()
    {
        return model.getNonAccumulated();
    }


    /**
     * Returns the primary key of this tiered tariff policy.
     *
     * @return the primary key of this tiered tariff policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rating groupidentifier of this tiered tariff policy.
     *
     * @return the rating groupidentifier of this tiered tariff policy
     */
    @Override
    public Integer getRatingGroupidentifier()
    {
        return model.getRatingGroupidentifier();
    }


    /**
     * Returns the service identifier of this tiered tariff policy.
     *
     * @return the service identifier of this tiered tariff policy
     */
    @Override
    public Integer getServiceIdentifier()
    {
        return model.getServiceIdentifier();
    }


    /**
     * Returns the service unit type of this tiered tariff policy.
     *
     * @return the service unit type of this tiered tariff policy
     */
    @Override
    public String getServiceUnitType()
    {
        return model.getServiceUnitType();
    }


    /**
     * Returns the tiered tariff policy index of this tiered tariff policy.
     *
     * @return the tiered tariff policy index of this tiered tariff policy
     */
    @Override
    public long getTieredTariffPolicyIndex()
    {
        return model.getTieredTariffPolicyIndex();
    }


    /**
     * Returns the usage accumulator of this tiered tariff policy.
     *
     * @return the usage accumulator of this tiered tariff policy
     */
    @Override
    public String getUsageAccumulator()
    {
        return model.getUsageAccumulator();
    }


    /**
     * Returns <code>true</code> if this tiered tariff policy is non accumulated.
     *
     * @return <code>true</code> if this tiered tariff policy is non accumulated;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isNonAccumulated()
    {
        return model.isNonAccumulated();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the accumulation of this tiered tariff policy.
     *
     * @param accumulation the accumulation of this tiered tariff policy
     */
    @Override
    public void setAccumulation(int accumulation)
    {
        model.setAccumulation(accumulation);
    }


    /**
     * Sets the affiliate index of this tiered tariff policy.
     *
     * @param affiliateIndex the affiliate index of this tiered tariff policy
     */
    @Override
    public void setAffiliateIndex(int affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the company ID of this tiered tariff policy.
     *
     * @param companyId the company ID of this tiered tariff policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the count free time of this tiered tariff policy.
     *
     * @param countFreeTime the count free time of this tiered tariff policy
     */
    @Override
    public void setCountFreeTime(int countFreeTime)
    {
        model.setCountFreeTime(countFreeTime);
    }


    /**
     * Sets the description of this tiered tariff policy.
     *
     * @param description the description of this tiered tariff policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the is active of this tiered tariff policy.
     *
     * @param isActive the is active of this tiered tariff policy
     */
    @Override
    public void setIsActive(int isActive)
    {
        model.setIsActive(isActive);
    }


    /**
     * Sets the is pcrf of this tiered tariff policy.
     *
     * @param isPcrf the is pcrf of this tiered tariff policy
     */
    @Override
    public void setIsPcrf(int isPcrf)
    {
        model.setIsPcrf(isPcrf);
    }


    /**
     * Sets the name of this tiered tariff policy.
     *
     * @param name the name of this tiered tariff policy
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets whether this tiered tariff policy is non accumulated.
     *
     * @param nonAccumulated the non accumulated of this tiered tariff policy
     */
    @Override
    public void setNonAccumulated(boolean nonAccumulated)
    {
        model.setNonAccumulated(nonAccumulated);
    }


    /**
     * Sets the primary key of this tiered tariff policy.
     *
     * @param primaryKey the primary key of this tiered tariff policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rating groupidentifier of this tiered tariff policy.
     *
     * @param ratingGroupidentifier the rating groupidentifier of this tiered tariff
     *            policy
     */
    @Override
    public void setRatingGroupidentifier(Integer ratingGroupidentifier)
    {
        model.setRatingGroupidentifier(ratingGroupidentifier);
    }


    /**
     * Sets the service identifier of this tiered tariff policy.
     *
     * @param serviceIdentifier the service identifier of this tiered tariff policy
     */
    @Override
    public void setServiceIdentifier(Integer serviceIdentifier)
    {
        model.setServiceIdentifier(serviceIdentifier);
    }


    /**
     * Sets the service unit type of this tiered tariff policy.
     *
     * @param serviceUnitType the service unit type of this tiered tariff policy
     */
    @Override
    public void setServiceUnitType(String serviceUnitType)
    {
        model.setServiceUnitType(serviceUnitType);
    }


    /**
     * Sets the tiered tariff policy index of this tiered tariff policy.
     *
     * @param tieredTariffPolicyIndex the tiered tariff policy index of this tiered tariff
     *            policy
     */
    @Override
    public void setTieredTariffPolicyIndex(long tieredTariffPolicyIndex)
    {
        model.setTieredTariffPolicyIndex(tieredTariffPolicyIndex);
    }


    /**
     * Sets the usage accumulator of this tiered tariff policy.
     *
     * @param usageAccumulator the usage accumulator of this tiered tariff policy
     */
    @Override
    public void setUsageAccumulator(String usageAccumulator)
    {
        model.setUsageAccumulator(usageAccumulator);
    }


    @Override
    protected TieredTariffPolicyWrapper wrap(TieredTariffPolicy tieredTariffPolicy)
    {
        return new TieredTariffPolicyWrapper(tieredTariffPolicy);
    }
}