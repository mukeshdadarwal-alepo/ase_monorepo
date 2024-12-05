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
 * This class is a wrapper for {@link PackageAdvisorActivityLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorActivityLog
 * @generated
 */
public class PackageAdvisorActivityLogWrapper extends BaseModelWrapper<PackageAdvisorActivityLog>
        implements
            ModelWrapper<PackageAdvisorActivityLog>,
            PackageAdvisorActivityLog
{

    public PackageAdvisorActivityLogWrapper(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        super(packageAdvisorActivityLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("packageAdvisorActivityLogID", getPackageAdvisorActivityLogID());
        attributes.put("packageAdvisorLogIndex", getPackageAdvisorLogIndex());
        attributes.put("activityName", getActivityName());
        attributes.put("ActivityUsageValue", getActivityUsageValue());
        attributes.put("activityUsagePeriod", getActivityUsagePeriod());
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
        Long packageAdvisorActivityLogID = (Long) attributes.get("packageAdvisorActivityLogID");
        if (packageAdvisorActivityLogID != null)
        {
            setPackageAdvisorActivityLogID(packageAdvisorActivityLogID);
        }
        Long packageAdvisorLogIndex = (Long) attributes.get("packageAdvisorLogIndex");
        if (packageAdvisorLogIndex != null)
        {
            setPackageAdvisorLogIndex(packageAdvisorLogIndex);
        }
        String activityName = (String) attributes.get("activityName");
        if (activityName != null)
        {
            setActivityName(activityName);
        }
        Integer ActivityUsageValue = (Integer) attributes.get("ActivityUsageValue");
        if (ActivityUsageValue != null)
        {
            setActivityUsageValue(ActivityUsageValue);
        }
        String activityUsagePeriod = (String) attributes.get("activityUsagePeriod");
        if (activityUsagePeriod != null)
        {
            setActivityUsagePeriod(activityUsagePeriod);
        }
    }


    /**
     * Returns the activity name of this package advisor activity log.
     *
     * @return the activity name of this package advisor activity log
     */
    @Override
    public String getActivityName()
    {
        return model.getActivityName();
    }


    /**
     * Returns the activity usage period of this package advisor activity log.
     *
     * @return the activity usage period of this package advisor activity log
     */
    @Override
    public String getActivityUsagePeriod()
    {
        return model.getActivityUsagePeriod();
    }


    /**
     * Returns the activity usage value of this package advisor activity log.
     *
     * @return the activity usage value of this package advisor activity log
     */
    @Override
    public int getActivityUsageValue()
    {
        return model.getActivityUsageValue();
    }


    /**
     * Returns the company ID of this package advisor activity log.
     *
     * @return the company ID of this package advisor activity log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the package advisor activity log ID of this package advisor activity log.
     *
     * @return the package advisor activity log ID of this package advisor activity log
     */
    @Override
    public long getPackageAdvisorActivityLogID()
    {
        return model.getPackageAdvisorActivityLogID();
    }


    /**
     * Returns the package advisor log index of this package advisor activity log.
     *
     * @return the package advisor log index of this package advisor activity log
     */
    @Override
    public long getPackageAdvisorLogIndex()
    {
        return model.getPackageAdvisorLogIndex();
    }


    /**
     * Returns the primary key of this package advisor activity log.
     *
     * @return the primary key of this package advisor activity log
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
     * Sets the activity name of this package advisor activity log.
     *
     * @param activityName the activity name of this package advisor activity log
     */
    @Override
    public void setActivityName(String activityName)
    {
        model.setActivityName(activityName);
    }


    /**
     * Sets the activity usage period of this package advisor activity log.
     *
     * @param activityUsagePeriod the activity usage period of this package advisor
     *            activity log
     */
    @Override
    public void setActivityUsagePeriod(String activityUsagePeriod)
    {
        model.setActivityUsagePeriod(activityUsagePeriod);
    }


    /**
     * Sets the activity usage value of this package advisor activity log.
     *
     * @param ActivityUsageValue the activity usage value of this package advisor activity
     *            log
     */
    @Override
    public void setActivityUsageValue(int ActivityUsageValue)
    {
        model.setActivityUsageValue(ActivityUsageValue);
    }


    /**
     * Sets the company ID of this package advisor activity log.
     *
     * @param companyId the company ID of this package advisor activity log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the package advisor activity log ID of this package advisor activity log.
     *
     * @param packageAdvisorActivityLogID the package advisor activity log ID of this
     *            package advisor activity log
     */
    @Override
    public void setPackageAdvisorActivityLogID(long packageAdvisorActivityLogID)
    {
        model.setPackageAdvisorActivityLogID(packageAdvisorActivityLogID);
    }


    /**
     * Sets the package advisor log index of this package advisor activity log.
     *
     * @param packageAdvisorLogIndex the package advisor log index of this package advisor
     *            activity log
     */
    @Override
    public void setPackageAdvisorLogIndex(long packageAdvisorLogIndex)
    {
        model.setPackageAdvisorLogIndex(packageAdvisorLogIndex);
    }


    /**
     * Sets the primary key of this package advisor activity log.
     *
     * @param primaryKey the primary key of this package advisor activity log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected PackageAdvisorActivityLogWrapper wrap(PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return new PackageAdvisorActivityLogWrapper(packageAdvisorActivityLog);
    }
}