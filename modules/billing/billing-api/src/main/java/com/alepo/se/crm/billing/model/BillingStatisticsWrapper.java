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
 * This class is a wrapper for {@link BillingStatistics}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingStatistics
 * @generated
 */
public class BillingStatisticsWrapper extends BaseModelWrapper<BillingStatistics> implements BillingStatistics, ModelWrapper<BillingStatistics>
{

    public BillingStatisticsWrapper(BillingStatistics billingStatistics)
    {
        super(billingStatistics);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("billingStatisticsIndex", getBillingStatisticsIndex());
        attributes.put("actionDate", getActionDate());
        attributes.put("startTime", getStartTime());
        attributes.put("endTime", getEndTime());
        attributes.put("status", getStatus());
        attributes.put("totalNoOfUsersPicked", getTotalNoOfUsersPicked());
        attributes.put("totalNoOfUsersProcessed", getTotalNoOfUsersProcessed());
        attributes.put("noOfUsersBilledSuccessfully", getNoOfUsersBilledSuccessfully());
        attributes.put("noOfUsersFailed", getNoOfUsersFailed());
        attributes.put("noOfInvoices", getNoOfInvoices());
        attributes.put("duration", getDuration());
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
        Long billingStatisticsIndex = (Long) attributes.get("billingStatisticsIndex");
        if (billingStatisticsIndex != null)
        {
            setBillingStatisticsIndex(billingStatisticsIndex);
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
        Long totalNoOfUsersPicked = (Long) attributes.get("totalNoOfUsersPicked");
        if (totalNoOfUsersPicked != null)
        {
            setTotalNoOfUsersPicked(totalNoOfUsersPicked);
        }
        Long totalNoOfUsersProcessed = (Long) attributes.get("totalNoOfUsersProcessed");
        if (totalNoOfUsersProcessed != null)
        {
            setTotalNoOfUsersProcessed(totalNoOfUsersProcessed);
        }
        Long noOfUsersBilledSuccessfully = (Long) attributes.get("noOfUsersBilledSuccessfully");
        if (noOfUsersBilledSuccessfully != null)
        {
            setNoOfUsersBilledSuccessfully(noOfUsersBilledSuccessfully);
        }
        Long noOfUsersFailed = (Long) attributes.get("noOfUsersFailed");
        if (noOfUsersFailed != null)
        {
            setNoOfUsersFailed(noOfUsersFailed);
        }
        Long noOfInvoices = (Long) attributes.get("noOfInvoices");
        if (noOfInvoices != null)
        {
            setNoOfInvoices(noOfInvoices);
        }
        Long duration = (Long) attributes.get("duration");
        if (duration != null)
        {
            setDuration(duration);
        }
    }


    /**
     * Returns the action date of this billing statistics.
     *
     * @return the action date of this billing statistics
     */
    @Override
    public Date getActionDate()
    {
        return model.getActionDate();
    }


    /**
     * Returns the billing statistics index of this billing statistics.
     *
     * @return the billing statistics index of this billing statistics
     */
    @Override
    public long getBillingStatisticsIndex()
    {
        return model.getBillingStatisticsIndex();
    }


    /**
     * Returns the company ID of this billing statistics.
     *
     * @return the company ID of this billing statistics
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the duration of this billing statistics.
     *
     * @return the duration of this billing statistics
     */
    @Override
    public long getDuration()
    {
        return model.getDuration();
    }


    /**
     * Returns the end time of this billing statistics.
     *
     * @return the end time of this billing statistics
     */
    @Override
    public Date getEndTime()
    {
        return model.getEndTime();
    }


    /**
     * Returns the no of invoices of this billing statistics.
     *
     * @return the no of invoices of this billing statistics
     */
    @Override
    public long getNoOfInvoices()
    {
        return model.getNoOfInvoices();
    }


    /**
     * Returns the no of users billed successfully of this billing statistics.
     *
     * @return the no of users billed successfully of this billing statistics
     */
    @Override
    public long getNoOfUsersBilledSuccessfully()
    {
        return model.getNoOfUsersBilledSuccessfully();
    }


    /**
     * Returns the no of users failed of this billing statistics.
     *
     * @return the no of users failed of this billing statistics
     */
    @Override
    public long getNoOfUsersFailed()
    {
        return model.getNoOfUsersFailed();
    }


    /**
     * Returns the primary key of this billing statistics.
     *
     * @return the primary key of this billing statistics
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the start time of this billing statistics.
     *
     * @return the start time of this billing statistics
     */
    @Override
    public Date getStartTime()
    {
        return model.getStartTime();
    }


    /**
     * Returns the status of this billing statistics.
     *
     * @return the status of this billing statistics
     */
    @Override
    public String getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the total no of users picked of this billing statistics.
     *
     * @return the total no of users picked of this billing statistics
     */
    @Override
    public long getTotalNoOfUsersPicked()
    {
        return model.getTotalNoOfUsersPicked();
    }


    /**
     * Returns the total no of users processed of this billing statistics.
     *
     * @return the total no of users processed of this billing statistics
     */
    @Override
    public long getTotalNoOfUsersProcessed()
    {
        return model.getTotalNoOfUsersProcessed();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the action date of this billing statistics.
     *
     * @param actionDate the action date of this billing statistics
     */
    @Override
    public void setActionDate(Date actionDate)
    {
        model.setActionDate(actionDate);
    }


    /**
     * Sets the billing statistics index of this billing statistics.
     *
     * @param billingStatisticsIndex the billing statistics index of this billing
     *            statistics
     */
    @Override
    public void setBillingStatisticsIndex(long billingStatisticsIndex)
    {
        model.setBillingStatisticsIndex(billingStatisticsIndex);
    }


    /**
     * Sets the company ID of this billing statistics.
     *
     * @param companyId the company ID of this billing statistics
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the duration of this billing statistics.
     *
     * @param duration the duration of this billing statistics
     */
    @Override
    public void setDuration(long duration)
    {
        model.setDuration(duration);
    }


    /**
     * Sets the end time of this billing statistics.
     *
     * @param endTime the end time of this billing statistics
     */
    @Override
    public void setEndTime(Date endTime)
    {
        model.setEndTime(endTime);
    }


    /**
     * Sets the no of invoices of this billing statistics.
     *
     * @param noOfInvoices the no of invoices of this billing statistics
     */
    @Override
    public void setNoOfInvoices(long noOfInvoices)
    {
        model.setNoOfInvoices(noOfInvoices);
    }


    /**
     * Sets the no of users billed successfully of this billing statistics.
     *
     * @param noOfUsersBilledSuccessfully the no of users billed successfully of this
     *            billing statistics
     */
    @Override
    public void setNoOfUsersBilledSuccessfully(long noOfUsersBilledSuccessfully)
    {
        model.setNoOfUsersBilledSuccessfully(noOfUsersBilledSuccessfully);
    }


    /**
     * Sets the no of users failed of this billing statistics.
     *
     * @param noOfUsersFailed the no of users failed of this billing statistics
     */
    @Override
    public void setNoOfUsersFailed(long noOfUsersFailed)
    {
        model.setNoOfUsersFailed(noOfUsersFailed);
    }


    /**
     * Sets the primary key of this billing statistics.
     *
     * @param primaryKey the primary key of this billing statistics
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the start time of this billing statistics.
     *
     * @param startTime the start time of this billing statistics
     */
    @Override
    public void setStartTime(Date startTime)
    {
        model.setStartTime(startTime);
    }


    /**
     * Sets the status of this billing statistics.
     *
     * @param status the status of this billing statistics
     */
    @Override
    public void setStatus(String status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the total no of users picked of this billing statistics.
     *
     * @param totalNoOfUsersPicked the total no of users picked of this billing statistics
     */
    @Override
    public void setTotalNoOfUsersPicked(long totalNoOfUsersPicked)
    {
        model.setTotalNoOfUsersPicked(totalNoOfUsersPicked);
    }


    /**
     * Sets the total no of users processed of this billing statistics.
     *
     * @param totalNoOfUsersProcessed the total no of users processed of this billing
     *            statistics
     */
    @Override
    public void setTotalNoOfUsersProcessed(long totalNoOfUsersProcessed)
    {
        model.setTotalNoOfUsersProcessed(totalNoOfUsersProcessed);
    }


    @Override
    protected BillingStatisticsWrapper wrap(BillingStatistics billingStatistics)
    {
        return new BillingStatisticsWrapper(billingStatistics);
    }
}