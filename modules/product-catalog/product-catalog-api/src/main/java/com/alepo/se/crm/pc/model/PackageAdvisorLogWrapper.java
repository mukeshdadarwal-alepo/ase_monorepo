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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PackageAdvisorLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorLog
 * @generated
 */
public class PackageAdvisorLogWrapper extends BaseModelWrapper<PackageAdvisorLog> implements ModelWrapper<PackageAdvisorLog>, PackageAdvisorLog
{

    public PackageAdvisorLogWrapper(PackageAdvisorLog packageAdvisorLog)
    {
        super(packageAdvisorLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("packageAdvisorLogIndex", getPackageAdvisorLogIndex());
        attributes.put("sessionID", getSessionID());
        attributes.put("userID", getUserID());
        attributes.put("totalUsage", getTotalUsage());
        attributes.put("inputPlanPeriod", getInputPlanPeriod());
        attributes.put("inputBillType", getInputBillType());
        attributes.put("timestamp", getTimestamp());
        attributes.put("suggestedPlanList", getSuggestedPlanList());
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
        Long packageAdvisorLogIndex = (Long) attributes.get("packageAdvisorLogIndex");
        if (packageAdvisorLogIndex != null)
        {
            setPackageAdvisorLogIndex(packageAdvisorLogIndex);
        }
        String sessionID = (String) attributes.get("sessionID");
        if (sessionID != null)
        {
            setSessionID(sessionID);
        }
        Integer userID = (Integer) attributes.get("userID");
        if (userID != null)
        {
            setUserID(userID);
        }
        Integer totalUsage = (Integer) attributes.get("totalUsage");
        if (totalUsage != null)
        {
            setTotalUsage(totalUsage);
        }
        String inputPlanPeriod = (String) attributes.get("inputPlanPeriod");
        if (inputPlanPeriod != null)
        {
            setInputPlanPeriod(inputPlanPeriod);
        }
        String inputBillType = (String) attributes.get("inputBillType");
        if (inputBillType != null)
        {
            setInputBillType(inputBillType);
        }
        Date timestamp = (Date) attributes.get("timestamp");
        if (timestamp != null)
        {
            setTimestamp(timestamp);
        }
        String suggestedPlanList = (String) attributes.get("suggestedPlanList");
        if (suggestedPlanList != null)
        {
            setSuggestedPlanList(suggestedPlanList);
        }
    }


    /**
     * Returns the company ID of this package advisor log.
     *
     * @return the company ID of this package advisor log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the input bill type of this package advisor log.
     *
     * @return the input bill type of this package advisor log
     */
    @Override
    public String getInputBillType()
    {
        return model.getInputBillType();
    }


    /**
     * Returns the input plan period of this package advisor log.
     *
     * @return the input plan period of this package advisor log
     */
    @Override
    public String getInputPlanPeriod()
    {
        return model.getInputPlanPeriod();
    }


    /**
     * Returns the package advisor log index of this package advisor log.
     *
     * @return the package advisor log index of this package advisor log
     */
    @Override
    public long getPackageAdvisorLogIndex()
    {
        return model.getPackageAdvisorLogIndex();
    }


    /**
     * Returns the primary key of this package advisor log.
     *
     * @return the primary key of this package advisor log
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the session ID of this package advisor log.
     *
     * @return the session ID of this package advisor log
     */
    @Override
    public String getSessionID()
    {
        return model.getSessionID();
    }


    /**
     * Returns the suggested plan list of this package advisor log.
     *
     * @return the suggested plan list of this package advisor log
     */
    @Override
    public String getSuggestedPlanList()
    {
        return model.getSuggestedPlanList();
    }


    /**
     * Returns the timestamp of this package advisor log.
     *
     * @return the timestamp of this package advisor log
     */
    @Override
    public Date getTimestamp()
    {
        return model.getTimestamp();
    }


    /**
     * Returns the total usage of this package advisor log.
     *
     * @return the total usage of this package advisor log
     */
    @Override
    public int getTotalUsage()
    {
        return model.getTotalUsage();
    }


    /**
     * Returns the user ID of this package advisor log.
     *
     * @return the user ID of this package advisor log
     */
    @Override
    public int getUserID()
    {
        return model.getUserID();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this package advisor log.
     *
     * @param companyId the company ID of this package advisor log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the input bill type of this package advisor log.
     *
     * @param inputBillType the input bill type of this package advisor log
     */
    @Override
    public void setInputBillType(String inputBillType)
    {
        model.setInputBillType(inputBillType);
    }


    /**
     * Sets the input plan period of this package advisor log.
     *
     * @param inputPlanPeriod the input plan period of this package advisor log
     */
    @Override
    public void setInputPlanPeriod(String inputPlanPeriod)
    {
        model.setInputPlanPeriod(inputPlanPeriod);
    }


    /**
     * Sets the package advisor log index of this package advisor log.
     *
     * @param packageAdvisorLogIndex the package advisor log index of this package advisor
     *            log
     */
    @Override
    public void setPackageAdvisorLogIndex(long packageAdvisorLogIndex)
    {
        model.setPackageAdvisorLogIndex(packageAdvisorLogIndex);
    }


    /**
     * Sets the primary key of this package advisor log.
     *
     * @param primaryKey the primary key of this package advisor log
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the session ID of this package advisor log.
     *
     * @param sessionID the session ID of this package advisor log
     */
    @Override
    public void setSessionID(String sessionID)
    {
        model.setSessionID(sessionID);
    }


    /**
     * Sets the suggested plan list of this package advisor log.
     *
     * @param suggestedPlanList the suggested plan list of this package advisor log
     */
    @Override
    public void setSuggestedPlanList(String suggestedPlanList)
    {
        model.setSuggestedPlanList(suggestedPlanList);
    }


    /**
     * Sets the timestamp of this package advisor log.
     *
     * @param timestamp the timestamp of this package advisor log
     */
    @Override
    public void setTimestamp(Date timestamp)
    {
        model.setTimestamp(timestamp);
    }


    /**
     * Sets the total usage of this package advisor log.
     *
     * @param totalUsage the total usage of this package advisor log
     */
    @Override
    public void setTotalUsage(int totalUsage)
    {
        model.setTotalUsage(totalUsage);
    }


    /**
     * Sets the user ID of this package advisor log.
     *
     * @param userID the user ID of this package advisor log
     */
    @Override
    public void setUserID(int userID)
    {
        model.setUserID(userID);
    }


    @Override
    protected PackageAdvisorLogWrapper wrap(PackageAdvisorLog packageAdvisorLog)
    {
        return new PackageAdvisorLogWrapper(packageAdvisorLog);
    }
}