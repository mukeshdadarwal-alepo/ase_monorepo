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
 * This class is a wrapper for {@link PackageAdvisor}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisor
 * @generated
 */
public class PackageAdvisorWrapper extends BaseModelWrapper<PackageAdvisor> implements ModelWrapper<PackageAdvisor>, PackageAdvisor
{

    public PackageAdvisorWrapper(PackageAdvisor packageAdvisor)
    {
        super(packageAdvisor);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("packageAdvisorID", getPackageAdvisorID());
        attributes.put("planID", getPlanID());
        attributes.put("minUsageIndicator", getMinUsageIndicator());
        attributes.put("maxUsageIndicator", getMaxUsageIndicator());
        attributes.put("usageIndicatorUnit", getUsageIndicatorUnit());
        attributes.put("minBandwidthIndicator", getMinBandwidthIndicator());
        attributes.put("maxBandwidthIndicator", getMaxBandwidthIndicator());
        attributes.put("bandwidthUnit", getBandwidthUnit());
        attributes.put("SuitablePlanPeriod", getSuitablePlanPeriod());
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
        Long packageAdvisorID = (Long) attributes.get("packageAdvisorID");
        if (packageAdvisorID != null)
        {
            setPackageAdvisorID(packageAdvisorID);
        }
        Integer planID = (Integer) attributes.get("planID");
        if (planID != null)
        {
            setPlanID(planID);
        }
        Double minUsageIndicator = (Double) attributes.get("minUsageIndicator");
        if (minUsageIndicator != null)
        {
            setMinUsageIndicator(minUsageIndicator);
        }
        Double maxUsageIndicator = (Double) attributes.get("maxUsageIndicator");
        if (maxUsageIndicator != null)
        {
            setMaxUsageIndicator(maxUsageIndicator);
        }
        String usageIndicatorUnit = (String) attributes.get("usageIndicatorUnit");
        if (usageIndicatorUnit != null)
        {
            setUsageIndicatorUnit(usageIndicatorUnit);
        }
        Integer minBandwidthIndicator = (Integer) attributes.get("minBandwidthIndicator");
        if (minBandwidthIndicator != null)
        {
            setMinBandwidthIndicator(minBandwidthIndicator);
        }
        Integer maxBandwidthIndicator = (Integer) attributes.get("maxBandwidthIndicator");
        if (maxBandwidthIndicator != null)
        {
            setMaxBandwidthIndicator(maxBandwidthIndicator);
        }
        String bandwidthUnit = (String) attributes.get("bandwidthUnit");
        if (bandwidthUnit != null)
        {
            setBandwidthUnit(bandwidthUnit);
        }
        String SuitablePlanPeriod = (String) attributes.get("SuitablePlanPeriod");
        if (SuitablePlanPeriod != null)
        {
            setSuitablePlanPeriod(SuitablePlanPeriod);
        }
    }


    /**
     * Returns the bandwidth unit of this package advisor.
     *
     * @return the bandwidth unit of this package advisor
     */
    @Override
    public String getBandwidthUnit()
    {
        return model.getBandwidthUnit();
    }


    /**
     * Returns the company ID of this package advisor.
     *
     * @return the company ID of this package advisor
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the max bandwidth indicator of this package advisor.
     *
     * @return the max bandwidth indicator of this package advisor
     */
    @Override
    public int getMaxBandwidthIndicator()
    {
        return model.getMaxBandwidthIndicator();
    }


    /**
     * Returns the max usage indicator of this package advisor.
     *
     * @return the max usage indicator of this package advisor
     */
    @Override
    public double getMaxUsageIndicator()
    {
        return model.getMaxUsageIndicator();
    }


    /**
     * Returns the min bandwidth indicator of this package advisor.
     *
     * @return the min bandwidth indicator of this package advisor
     */
    @Override
    public int getMinBandwidthIndicator()
    {
        return model.getMinBandwidthIndicator();
    }


    /**
     * Returns the min usage indicator of this package advisor.
     *
     * @return the min usage indicator of this package advisor
     */
    @Override
    public double getMinUsageIndicator()
    {
        return model.getMinUsageIndicator();
    }


    /**
     * Returns the package advisor ID of this package advisor.
     *
     * @return the package advisor ID of this package advisor
     */
    @Override
    public long getPackageAdvisorID()
    {
        return model.getPackageAdvisorID();
    }


    /**
     * Returns the plan ID of this package advisor.
     *
     * @return the plan ID of this package advisor
     */
    @Override
    public int getPlanID()
    {
        return model.getPlanID();
    }


    /**
     * Returns the primary key of this package advisor.
     *
     * @return the primary key of this package advisor
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the suitable plan period of this package advisor.
     *
     * @return the suitable plan period of this package advisor
     */
    @Override
    public String getSuitablePlanPeriod()
    {
        return model.getSuitablePlanPeriod();
    }


    /**
     * Returns the usage indicator unit of this package advisor.
     *
     * @return the usage indicator unit of this package advisor
     */
    @Override
    public String getUsageIndicatorUnit()
    {
        return model.getUsageIndicatorUnit();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bandwidth unit of this package advisor.
     *
     * @param bandwidthUnit the bandwidth unit of this package advisor
     */
    @Override
    public void setBandwidthUnit(String bandwidthUnit)
    {
        model.setBandwidthUnit(bandwidthUnit);
    }


    /**
     * Sets the company ID of this package advisor.
     *
     * @param companyId the company ID of this package advisor
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the max bandwidth indicator of this package advisor.
     *
     * @param maxBandwidthIndicator the max bandwidth indicator of this package advisor
     */
    @Override
    public void setMaxBandwidthIndicator(int maxBandwidthIndicator)
    {
        model.setMaxBandwidthIndicator(maxBandwidthIndicator);
    }


    /**
     * Sets the max usage indicator of this package advisor.
     *
     * @param maxUsageIndicator the max usage indicator of this package advisor
     */
    @Override
    public void setMaxUsageIndicator(double maxUsageIndicator)
    {
        model.setMaxUsageIndicator(maxUsageIndicator);
    }


    /**
     * Sets the min bandwidth indicator of this package advisor.
     *
     * @param minBandwidthIndicator the min bandwidth indicator of this package advisor
     */
    @Override
    public void setMinBandwidthIndicator(int minBandwidthIndicator)
    {
        model.setMinBandwidthIndicator(minBandwidthIndicator);
    }


    /**
     * Sets the min usage indicator of this package advisor.
     *
     * @param minUsageIndicator the min usage indicator of this package advisor
     */
    @Override
    public void setMinUsageIndicator(double minUsageIndicator)
    {
        model.setMinUsageIndicator(minUsageIndicator);
    }


    /**
     * Sets the package advisor ID of this package advisor.
     *
     * @param packageAdvisorID the package advisor ID of this package advisor
     */
    @Override
    public void setPackageAdvisorID(long packageAdvisorID)
    {
        model.setPackageAdvisorID(packageAdvisorID);
    }


    /**
     * Sets the plan ID of this package advisor.
     *
     * @param planID the plan ID of this package advisor
     */
    @Override
    public void setPlanID(int planID)
    {
        model.setPlanID(planID);
    }


    /**
     * Sets the primary key of this package advisor.
     *
     * @param primaryKey the primary key of this package advisor
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the suitable plan period of this package advisor.
     *
     * @param SuitablePlanPeriod the suitable plan period of this package advisor
     */
    @Override
    public void setSuitablePlanPeriod(String SuitablePlanPeriod)
    {
        model.setSuitablePlanPeriod(SuitablePlanPeriod);
    }


    /**
     * Sets the usage indicator unit of this package advisor.
     *
     * @param usageIndicatorUnit the usage indicator unit of this package advisor
     */
    @Override
    public void setUsageIndicatorUnit(String usageIndicatorUnit)
    {
        model.setUsageIndicatorUnit(usageIndicatorUnit);
    }


    @Override
    protected PackageAdvisorWrapper wrap(PackageAdvisor packageAdvisor)
    {
        return new PackageAdvisorWrapper(packageAdvisor);
    }
}