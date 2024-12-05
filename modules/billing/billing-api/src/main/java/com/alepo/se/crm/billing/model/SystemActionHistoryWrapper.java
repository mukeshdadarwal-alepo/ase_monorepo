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
package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SystemActionHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemActionHistory
 * @generated
 */
public class SystemActionHistoryWrapper extends BaseModelWrapper<SystemActionHistory>
        implements
            ModelWrapper<SystemActionHistory>,
            SystemActionHistory
{

    public SystemActionHistoryWrapper(SystemActionHistory systemActionHistory)
    {
        super(systemActionHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("actionType", getActionType());
        attributes.put("actionDate", getActionDate());
        attributes.put("startTime", getStartTime());
        attributes.put("endTime", getEndTime());
        attributes.put("status", getStatus());
        attributes.put("maxBillingErrorAllowed", getMaxBillingErrorAllowed());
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
        Integer actionType = (Integer) attributes.get("actionType");
        if (actionType != null)
        {
            setActionType(actionType);
        }
        Date actionDate = (Date) attributes.get("actionDate");
        if (actionDate != null)
        {
            setActionDate(actionDate);
        }
        Date startTime = (Date) attributes.get("startTime");
        if (startTime != null)
        {
            setStartTime(startTime);
        }
        Date endTime = (Date) attributes.get("endTime");
        if (endTime != null)
        {
            setEndTime(endTime);
        }
        String status = (String) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Integer maxBillingErrorAllowed = (Integer) attributes.get("maxBillingErrorAllowed");
        if (maxBillingErrorAllowed != null)
        {
            setMaxBillingErrorAllowed(maxBillingErrorAllowed);
        }
    }


    /**
     * Returns the action date of this system action history.
     *
     * @return the action date of this system action history
     */
    @Override
    public Date getActionDate()
    {
        return model.getActionDate();
    }


    /**
     * Returns the action type of this system action history.
     *
     * @return the action type of this system action history
     */
    @Override
    public int getActionType()
    {
        return model.getActionType();
    }


    /**
     * Returns the company ID of this system action history.
     *
     * @return the company ID of this system action history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the end time of this system action history.
     *
     * @return the end time of this system action history
     */
    @Override
    public Date getEndTime()
    {
        return model.getEndTime();
    }


    /**
     * Returns the max billing error allowed of this system action history.
     *
     * @return the max billing error allowed of this system action history
     */
    @Override
    public int getMaxBillingErrorAllowed()
    {
        return model.getMaxBillingErrorAllowed();
    }


    /**
     * Returns the primary key of this system action history.
     *
     * @return the primary key of this system action history
     */
    @Override
    public int getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the start time of this system action history.
     *
     * @return the start time of this system action history
     */
    @Override
    public Date getStartTime()
    {
        return model.getStartTime();
    }


    /**
     * Returns the status of this system action history.
     *
     * @return the status of this system action history
     */
    @Override
    public String getStatus()
    {
        return model.getStatus();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the action date of this system action history.
     *
     * @param actionDate the action date of this system action history
     */
    @Override
    public void setActionDate(Date actionDate)
    {
        model.setActionDate(actionDate);
    }


    /**
     * Sets the action type of this system action history.
     *
     * @param actionType the action type of this system action history
     */
    @Override
    public void setActionType(int actionType)
    {
        model.setActionType(actionType);
    }


    /**
     * Sets the company ID of this system action history.
     *
     * @param companyId the company ID of this system action history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the end time of this system action history.
     *
     * @param endTime the end time of this system action history
     */
    @Override
    public void setEndTime(Date endTime)
    {
        model.setEndTime(endTime);
    }


    /**
     * Sets the max billing error allowed of this system action history.
     *
     * @param maxBillingErrorAllowed the max billing error allowed of this system action
     *            history
     */
    @Override
    public void setMaxBillingErrorAllowed(int maxBillingErrorAllowed)
    {
        model.setMaxBillingErrorAllowed(maxBillingErrorAllowed);
    }


    /**
     * Sets the primary key of this system action history.
     *
     * @param primaryKey the primary key of this system action history
     */
    @Override
    public void setPrimaryKey(int primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the start time of this system action history.
     *
     * @param startTime the start time of this system action history
     */
    @Override
    public void setStartTime(Date startTime)
    {
        model.setStartTime(startTime);
    }


    /**
     * Sets the status of this system action history.
     *
     * @param status the status of this system action history
     */
    @Override
    public void setStatus(String status)
    {
        model.setStatus(status);
    }


    @Override
    protected SystemActionHistoryWrapper wrap(SystemActionHistory systemActionHistory)
    {
        return new SystemActionHistoryWrapper(systemActionHistory);
    }
}