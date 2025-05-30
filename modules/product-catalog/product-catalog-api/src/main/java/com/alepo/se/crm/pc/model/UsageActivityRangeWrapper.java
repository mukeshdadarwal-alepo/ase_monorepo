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
 * This class is a wrapper for {@link UsageActivityRange}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UsageActivityRange
 * @generated
 */
public class UsageActivityRangeWrapper extends BaseModelWrapper<UsageActivityRange> implements ModelWrapper<UsageActivityRange>, UsageActivityRange
{

    public UsageActivityRangeWrapper(UsageActivityRange usageActivityRange)
    {
        super(usageActivityRange);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("activityRangeID", getActivityRangeID());
        attributes.put("activityID", getActivityID());
        attributes.put("activityRangePeriod", getActivityRangePeriod());
        attributes.put("lowUsageValue", getLowUsageValue());
        attributes.put("normalUsageValue", getNormalUsageValue());
        attributes.put("heavyUsageValue", getHeavyUsageValue());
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
        Long activityRangeID = (Long) attributes.get("activityRangeID");
        if (activityRangeID != null)
        {
            setActivityRangeID(activityRangeID);
        }
        Integer activityID = (Integer) attributes.get("activityID");
        if (activityID != null)
        {
            setActivityID(activityID);
        }
        String activityRangePeriod = (String) attributes.get("activityRangePeriod");
        if (activityRangePeriod != null)
        {
            setActivityRangePeriod(activityRangePeriod);
        }
        Integer lowUsageValue = (Integer) attributes.get("lowUsageValue");
        if (lowUsageValue != null)
        {
            setLowUsageValue(lowUsageValue);
        }
        Integer normalUsageValue = (Integer) attributes.get("normalUsageValue");
        if (normalUsageValue != null)
        {
            setNormalUsageValue(normalUsageValue);
        }
        Integer heavyUsageValue = (Integer) attributes.get("heavyUsageValue");
        if (heavyUsageValue != null)
        {
            setHeavyUsageValue(heavyUsageValue);
        }
    }


    /**
     * Returns the activity ID of this usage activity range.
     *
     * @return the activity ID of this usage activity range
     */
    @Override
    public int getActivityID()
    {
        return model.getActivityID();
    }


    /**
     * Returns the activity range ID of this usage activity range.
     *
     * @return the activity range ID of this usage activity range
     */
    @Override
    public long getActivityRangeID()
    {
        return model.getActivityRangeID();
    }


    /**
     * Returns the activity range period of this usage activity range.
     *
     * @return the activity range period of this usage activity range
     */
    @Override
    public String getActivityRangePeriod()
    {
        return model.getActivityRangePeriod();
    }


    /**
     * Returns the company ID of this usage activity range.
     *
     * @return the company ID of this usage activity range
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the heavy usage value of this usage activity range.
     *
     * @return the heavy usage value of this usage activity range
     */
    @Override
    public int getHeavyUsageValue()
    {
        return model.getHeavyUsageValue();
    }


    /**
     * Returns the low usage value of this usage activity range.
     *
     * @return the low usage value of this usage activity range
     */
    @Override
    public int getLowUsageValue()
    {
        return model.getLowUsageValue();
    }


    /**
     * Returns the normal usage value of this usage activity range.
     *
     * @return the normal usage value of this usage activity range
     */
    @Override
    public int getNormalUsageValue()
    {
        return model.getNormalUsageValue();
    }


    /**
     * Returns the primary key of this usage activity range.
     *
     * @return the primary key of this usage activity range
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
     * Sets the activity ID of this usage activity range.
     *
     * @param activityID the activity ID of this usage activity range
     */
    @Override
    public void setActivityID(int activityID)
    {
        model.setActivityID(activityID);
    }


    /**
     * Sets the activity range ID of this usage activity range.
     *
     * @param activityRangeID the activity range ID of this usage activity range
     */
    @Override
    public void setActivityRangeID(long activityRangeID)
    {
        model.setActivityRangeID(activityRangeID);
    }


    /**
     * Sets the activity range period of this usage activity range.
     *
     * @param activityRangePeriod the activity range period of this usage activity range
     */
    @Override
    public void setActivityRangePeriod(String activityRangePeriod)
    {
        model.setActivityRangePeriod(activityRangePeriod);
    }


    /**
     * Sets the company ID of this usage activity range.
     *
     * @param companyId the company ID of this usage activity range
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the heavy usage value of this usage activity range.
     *
     * @param heavyUsageValue the heavy usage value of this usage activity range
     */
    @Override
    public void setHeavyUsageValue(int heavyUsageValue)
    {
        model.setHeavyUsageValue(heavyUsageValue);
    }


    /**
     * Sets the low usage value of this usage activity range.
     *
     * @param lowUsageValue the low usage value of this usage activity range
     */
    @Override
    public void setLowUsageValue(int lowUsageValue)
    {
        model.setLowUsageValue(lowUsageValue);
    }


    /**
     * Sets the normal usage value of this usage activity range.
     *
     * @param normalUsageValue the normal usage value of this usage activity range
     */
    @Override
    public void setNormalUsageValue(int normalUsageValue)
    {
        model.setNormalUsageValue(normalUsageValue);
    }


    /**
     * Sets the primary key of this usage activity range.
     *
     * @param primaryKey the primary key of this usage activity range
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected UsageActivityRangeWrapper wrap(UsageActivityRange usageActivityRange)
    {
        return new UsageActivityRangeWrapper(usageActivityRange);
    }
}