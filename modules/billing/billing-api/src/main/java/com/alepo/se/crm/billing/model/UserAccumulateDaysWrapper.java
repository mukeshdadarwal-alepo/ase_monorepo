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
 * This class is a wrapper for {@link UserAccumulateDays}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserAccumulateDays
 * @generated
 */
public class UserAccumulateDaysWrapper extends BaseModelWrapper<UserAccumulateDays> implements ModelWrapper<UserAccumulateDays>, UserAccumulateDays
{

    public UserAccumulateDaysWrapper(UserAccumulateDays userAccumulateDays)
    {
        super(userAccumulateDays);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("accumulateDaysIndex", getAccumulateDaysIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("adjustedOnDate", getAdjustedOnDate());
        attributes.put("days", getDays());
        attributes.put("months", getMonths());
        attributes.put("minutes", getMinutes());
        attributes.put("transactionType", getTransactionType());
        attributes.put("comments", getComments());
        attributes.put("adminUser", getAdminUser());
        attributes.put("operationEventIndex", getOperationEventIndex());
        attributes.put("bankName", getBankName());
        attributes.put("bankCategory", getBankCategory());
        attributes.put("serviceIndices", getServiceIndices());
        attributes.put("serviceIdentifier", getServiceIdentifier());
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
        Long accumulateDaysIndex = (Long) attributes.get("accumulateDaysIndex");
        if (accumulateDaysIndex != null)
        {
            setAccumulateDaysIndex(accumulateDaysIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Date adjustedOnDate = (Date) attributes.get("adjustedOnDate");
        if (adjustedOnDate != null)
        {
            setAdjustedOnDate(adjustedOnDate);
        }
        Integer days = (Integer) attributes.get("days");
        if (days != null)
        {
            setDays(days);
        }
        Integer months = (Integer) attributes.get("months");
        if (months != null)
        {
            setMonths(months);
        }
        Integer minutes = (Integer) attributes.get("minutes");
        if (minutes != null)
        {
            setMinutes(minutes);
        }
        Integer transactionType = (Integer) attributes.get("transactionType");
        if (transactionType != null)
        {
            setTransactionType(transactionType);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
        String adminUser = (String) attributes.get("adminUser");
        if (adminUser != null)
        {
            setAdminUser(adminUser);
        }
        Long operationEventIndex = (Long) attributes.get("operationEventIndex");
        if (operationEventIndex != null)
        {
            setOperationEventIndex(operationEventIndex);
        }
        String bankName = (String) attributes.get("bankName");
        if (bankName != null)
        {
            setBankName(bankName);
        }
        Integer bankCategory = (Integer) attributes.get("bankCategory");
        if (bankCategory != null)
        {
            setBankCategory(bankCategory);
        }
        String serviceIndices = (String) attributes.get("serviceIndices");
        if (serviceIndices != null)
        {
            setServiceIndices(serviceIndices);
        }
        String serviceIdentifier = (String) attributes.get("serviceIdentifier");
        if (serviceIdentifier != null)
        {
            setServiceIdentifier(serviceIdentifier);
        }
    }


    /**
     * Returns the accumulate days index of this user accumulate days.
     *
     * @return the accumulate days index of this user accumulate days
     */
    @Override
    public long getAccumulateDaysIndex()
    {
        return model.getAccumulateDaysIndex();
    }


    /**
     * Returns the adjusted on date of this user accumulate days.
     *
     * @return the adjusted on date of this user accumulate days
     */
    @Override
    public Date getAdjustedOnDate()
    {
        return model.getAdjustedOnDate();
    }


    /**
     * Returns the admin user of this user accumulate days.
     *
     * @return the admin user of this user accumulate days
     */
    @Override
    public String getAdminUser()
    {
        return model.getAdminUser();
    }


    /**
     * Returns the bank category of this user accumulate days.
     *
     * @return the bank category of this user accumulate days
     */
    @Override
    public int getBankCategory()
    {
        return model.getBankCategory();
    }


    /**
     * Returns the bank name of this user accumulate days.
     *
     * @return the bank name of this user accumulate days
     */
    @Override
    public String getBankName()
    {
        return model.getBankName();
    }


    /**
     * Returns the comments of this user accumulate days.
     *
     * @return the comments of this user accumulate days
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this user accumulate days.
     *
     * @return the company ID of this user accumulate days
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the days of this user accumulate days.
     *
     * @return the days of this user accumulate days
     */
    @Override
    public int getDays()
    {
        return model.getDays();
    }


    /**
     * Returns the minutes of this user accumulate days.
     *
     * @return the minutes of this user accumulate days
     */
    @Override
    public int getMinutes()
    {
        return model.getMinutes();
    }


    /**
     * Returns the months of this user accumulate days.
     *
     * @return the months of this user accumulate days
     */
    @Override
    public int getMonths()
    {
        return model.getMonths();
    }


    /**
     * Returns the operation event index of this user accumulate days.
     *
     * @return the operation event index of this user accumulate days
     */
    @Override
    public long getOperationEventIndex()
    {
        return model.getOperationEventIndex();
    }


    /**
     * Returns the primary key of this user accumulate days.
     *
     * @return the primary key of this user accumulate days
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the service identifier of this user accumulate days.
     *
     * @return the service identifier of this user accumulate days
     */
    @Override
    public String getServiceIdentifier()
    {
        return model.getServiceIdentifier();
    }


    /**
     * Returns the service indices of this user accumulate days.
     *
     * @return the service indices of this user accumulate days
     */
    @Override
    public String getServiceIndices()
    {
        return model.getServiceIndices();
    }


    /**
     * Returns the transaction type of this user accumulate days.
     *
     * @return the transaction type of this user accumulate days
     */
    @Override
    public int getTransactionType()
    {
        return model.getTransactionType();
    }


    /**
     * Returns the user index of this user accumulate days.
     *
     * @return the user index of this user accumulate days
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the accumulate days index of this user accumulate days.
     *
     * @param accumulateDaysIndex the accumulate days index of this user accumulate days
     */
    @Override
    public void setAccumulateDaysIndex(long accumulateDaysIndex)
    {
        model.setAccumulateDaysIndex(accumulateDaysIndex);
    }


    /**
     * Sets the adjusted on date of this user accumulate days.
     *
     * @param adjustedOnDate the adjusted on date of this user accumulate days
     */
    @Override
    public void setAdjustedOnDate(Date adjustedOnDate)
    {
        model.setAdjustedOnDate(adjustedOnDate);
    }


    /**
     * Sets the admin user of this user accumulate days.
     *
     * @param adminUser the admin user of this user accumulate days
     */
    @Override
    public void setAdminUser(String adminUser)
    {
        model.setAdminUser(adminUser);
    }


    /**
     * Sets the bank category of this user accumulate days.
     *
     * @param bankCategory the bank category of this user accumulate days
     */
    @Override
    public void setBankCategory(int bankCategory)
    {
        model.setBankCategory(bankCategory);
    }


    /**
     * Sets the bank name of this user accumulate days.
     *
     * @param bankName the bank name of this user accumulate days
     */
    @Override
    public void setBankName(String bankName)
    {
        model.setBankName(bankName);
    }


    /**
     * Sets the comments of this user accumulate days.
     *
     * @param comments the comments of this user accumulate days
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this user accumulate days.
     *
     * @param companyId the company ID of this user accumulate days
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the days of this user accumulate days.
     *
     * @param days the days of this user accumulate days
     */
    @Override
    public void setDays(int days)
    {
        model.setDays(days);
    }


    /**
     * Sets the minutes of this user accumulate days.
     *
     * @param minutes the minutes of this user accumulate days
     */
    @Override
    public void setMinutes(int minutes)
    {
        model.setMinutes(minutes);
    }


    /**
     * Sets the months of this user accumulate days.
     *
     * @param months the months of this user accumulate days
     */
    @Override
    public void setMonths(int months)
    {
        model.setMonths(months);
    }


    /**
     * Sets the operation event index of this user accumulate days.
     *
     * @param operationEventIndex the operation event index of this user accumulate days
     */
    @Override
    public void setOperationEventIndex(long operationEventIndex)
    {
        model.setOperationEventIndex(operationEventIndex);
    }


    /**
     * Sets the primary key of this user accumulate days.
     *
     * @param primaryKey the primary key of this user accumulate days
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service identifier of this user accumulate days.
     *
     * @param serviceIdentifier the service identifier of this user accumulate days
     */
    @Override
    public void setServiceIdentifier(String serviceIdentifier)
    {
        model.setServiceIdentifier(serviceIdentifier);
    }


    /**
     * Sets the service indices of this user accumulate days.
     *
     * @param serviceIndices the service indices of this user accumulate days
     */
    @Override
    public void setServiceIndices(String serviceIndices)
    {
        model.setServiceIndices(serviceIndices);
    }


    /**
     * Sets the transaction type of this user accumulate days.
     *
     * @param transactionType the transaction type of this user accumulate days
     */
    @Override
    public void setTransactionType(int transactionType)
    {
        model.setTransactionType(transactionType);
    }


    /**
     * Sets the user index of this user accumulate days.
     *
     * @param userIndex the user index of this user accumulate days
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected UserAccumulateDaysWrapper wrap(UserAccumulateDays userAccumulateDays)
    {
        return new UserAccumulateDaysWrapper(userAccumulateDays);
    }
}