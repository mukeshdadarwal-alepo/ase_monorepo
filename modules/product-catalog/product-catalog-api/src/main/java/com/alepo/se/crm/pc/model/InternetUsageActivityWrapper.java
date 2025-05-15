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
 * This class is a wrapper for {@link InternetUsageActivity}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InternetUsageActivity
 * @generated
 */
public class InternetUsageActivityWrapper extends BaseModelWrapper<InternetUsageActivity>
        implements
            InternetUsageActivity,
            ModelWrapper<InternetUsageActivity>
{

    public InternetUsageActivityWrapper(InternetUsageActivity internetUsageActivity)
    {
        super(internetUsageActivity);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("activityID", getActivityID());
        attributes.put("activityGroupID", getActivityGroupID());
        attributes.put("activityName", getActivityName());
        attributes.put("activityUnitName", getActivityUnitName());
        attributes.put("activityDescription", getActivityDescription());
        attributes.put("usageCalcFactor", getUsageCalcFactor());
        attributes.put("calcFactorDataUnit", getCalcFactorDataUnit());
        attributes.put("usageCalcFactorInBytes", getUsageCalcFactorInBytes());
        attributes.put("isActive", isIsActive());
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
        Long activityID = (Long) attributes.get("activityID");
        if (activityID != null)
        {
            setActivityID(activityID);
        }
        String activityGroupID = (String) attributes.get("activityGroupID");
        if (activityGroupID != null)
        {
            setActivityGroupID(activityGroupID);
        }
        String activityName = (String) attributes.get("activityName");
        if (activityName != null)
        {
            setActivityName(activityName);
        }
        String activityUnitName = (String) attributes.get("activityUnitName");
        if (activityUnitName != null)
        {
            setActivityUnitName(activityUnitName);
        }
        String activityDescription = (String) attributes.get("activityDescription");
        if (activityDescription != null)
        {
            setActivityDescription(activityDescription);
        }
        Integer usageCalcFactor = (Integer) attributes.get("usageCalcFactor");
        if (usageCalcFactor != null)
        {
            setUsageCalcFactor(usageCalcFactor);
        }
        String calcFactorDataUnit = (String) attributes.get("calcFactorDataUnit");
        if (calcFactorDataUnit != null)
        {
            setCalcFactorDataUnit(calcFactorDataUnit);
        }
        Long usageCalcFactorInBytes = (Long) attributes.get("usageCalcFactorInBytes");
        if (usageCalcFactorInBytes != null)
        {
            setUsageCalcFactorInBytes(usageCalcFactorInBytes);
        }
        Boolean isActive = (Boolean) attributes.get("isActive");
        if (isActive != null)
        {
            setIsActive(isActive);
        }
    }


    /**
     * Returns the activity description of this internet usage activity.
     *
     * @return the activity description of this internet usage activity
     */
    @Override
    public String getActivityDescription()
    {
        return model.getActivityDescription();
    }


    /**
     * Returns the activity group ID of this internet usage activity.
     *
     * @return the activity group ID of this internet usage activity
     */
    @Override
    public String getActivityGroupID()
    {
        return model.getActivityGroupID();
    }


    /**
     * Returns the activity ID of this internet usage activity.
     *
     * @return the activity ID of this internet usage activity
     */
    @Override
    public long getActivityID()
    {
        return model.getActivityID();
    }


    /**
     * Returns the activity name of this internet usage activity.
     *
     * @return the activity name of this internet usage activity
     */
    @Override
    public String getActivityName()
    {
        return model.getActivityName();
    }


    /**
     * Returns the activity unit name of this internet usage activity.
     *
     * @return the activity unit name of this internet usage activity
     */
    @Override
    public String getActivityUnitName()
    {
        return model.getActivityUnitName();
    }


    /**
     * Returns the calc factor data unit of this internet usage activity.
     *
     * @return the calc factor data unit of this internet usage activity
     */
    @Override
    public String getCalcFactorDataUnit()
    {
        return model.getCalcFactorDataUnit();
    }


    /**
     * Returns the company ID of this internet usage activity.
     *
     * @return the company ID of this internet usage activity
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the is active of this internet usage activity.
     *
     * @return the is active of this internet usage activity
     */
    @Override
    public boolean getIsActive()
    {
        return model.getIsActive();
    }


    /**
     * Returns the primary key of this internet usage activity.
     *
     * @return the primary key of this internet usage activity
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the usage calc factor of this internet usage activity.
     *
     * @return the usage calc factor of this internet usage activity
     */
    @Override
    public int getUsageCalcFactor()
    {
        return model.getUsageCalcFactor();
    }


    /**
     * Returns the usage calc factor in bytes of this internet usage activity.
     *
     * @return the usage calc factor in bytes of this internet usage activity
     */
    @Override
    public long getUsageCalcFactorInBytes()
    {
        return model.getUsageCalcFactorInBytes();
    }


    /**
     * Returns <code>true</code> if this internet usage activity is is active.
     *
     * @return <code>true</code> if this internet usage activity is is active;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsActive()
    {
        return model.isIsActive();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the activity description of this internet usage activity.
     *
     * @param activityDescription the activity description of this internet usage activity
     */
    @Override
    public void setActivityDescription(String activityDescription)
    {
        model.setActivityDescription(activityDescription);
    }


    /**
     * Sets the activity group ID of this internet usage activity.
     *
     * @param activityGroupID the activity group ID of this internet usage activity
     */
    @Override
    public void setActivityGroupID(String activityGroupID)
    {
        model.setActivityGroupID(activityGroupID);
    }


    /**
     * Sets the activity ID of this internet usage activity.
     *
     * @param activityID the activity ID of this internet usage activity
     */
    @Override
    public void setActivityID(long activityID)
    {
        model.setActivityID(activityID);
    }


    /**
     * Sets the activity name of this internet usage activity.
     *
     * @param activityName the activity name of this internet usage activity
     */
    @Override
    public void setActivityName(String activityName)
    {
        model.setActivityName(activityName);
    }


    /**
     * Sets the activity unit name of this internet usage activity.
     *
     * @param activityUnitName the activity unit name of this internet usage activity
     */
    @Override
    public void setActivityUnitName(String activityUnitName)
    {
        model.setActivityUnitName(activityUnitName);
    }


    /**
     * Sets the calc factor data unit of this internet usage activity.
     *
     * @param calcFactorDataUnit the calc factor data unit of this internet usage activity
     */
    @Override
    public void setCalcFactorDataUnit(String calcFactorDataUnit)
    {
        model.setCalcFactorDataUnit(calcFactorDataUnit);
    }


    /**
     * Sets the company ID of this internet usage activity.
     *
     * @param companyId the company ID of this internet usage activity
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets whether this internet usage activity is is active.
     *
     * @param isActive the is active of this internet usage activity
     */
    @Override
    public void setIsActive(boolean isActive)
    {
        model.setIsActive(isActive);
    }


    /**
     * Sets the primary key of this internet usage activity.
     *
     * @param primaryKey the primary key of this internet usage activity
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the usage calc factor of this internet usage activity.
     *
     * @param usageCalcFactor the usage calc factor of this internet usage activity
     */
    @Override
    public void setUsageCalcFactor(int usageCalcFactor)
    {
        model.setUsageCalcFactor(usageCalcFactor);
    }


    /**
     * Sets the usage calc factor in bytes of this internet usage activity.
     *
     * @param usageCalcFactorInBytes the usage calc factor in bytes of this internet usage
     *            activity
     */
    @Override
    public void setUsageCalcFactorInBytes(long usageCalcFactorInBytes)
    {
        model.setUsageCalcFactorInBytes(usageCalcFactorInBytes);
    }


    @Override
    protected InternetUsageActivityWrapper wrap(InternetUsageActivity internetUsageActivity)
    {
        return new InternetUsageActivityWrapper(internetUsageActivity);
    }
}