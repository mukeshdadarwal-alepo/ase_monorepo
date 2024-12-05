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
 * This class is a wrapper for {@link CashRegister}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegister
 * @generated
 */
public class CashRegisterWrapper extends BaseModelWrapper<CashRegister> implements CashRegister, ModelWrapper<CashRegister>
{

    public CashRegisterWrapper(CashRegister cashRegister)
    {
        super(cashRegister);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("cashRegisterIndex", getCashRegisterIndex());
        attributes.put("cashRegisterId", getCashRegisterId());
        attributes.put("description", getDescription());
        attributes.put("currentBalance", getCurrentBalance());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("assignedTo", getAssignedTo());
        attributes.put("updatedBy", getUpdatedBy());
        attributes.put("updatedDate", getUpdatedDate());
        attributes.put("clockInOutTime", getClockInOutTime());
        attributes.put("status", getStatus());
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
        Long cashRegisterIndex = (Long) attributes.get("cashRegisterIndex");
        if (cashRegisterIndex != null)
        {
            setCashRegisterIndex(cashRegisterIndex);
        }
        String cashRegisterId = (String) attributes.get("cashRegisterId");
        if (cashRegisterId != null)
        {
            setCashRegisterId(cashRegisterId);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Double currentBalance = (Double) attributes.get("currentBalance");
        if (currentBalance != null)
        {
            setCurrentBalance(currentBalance);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        String assignedTo = (String) attributes.get("assignedTo");
        if (assignedTo != null)
        {
            setAssignedTo(assignedTo);
        }
        String updatedBy = (String) attributes.get("updatedBy");
        if (updatedBy != null)
        {
            setUpdatedBy(updatedBy);
        }
        Date updatedDate = (Date) attributes.get("updatedDate");
        if (updatedDate != null)
        {
            setUpdatedDate(updatedDate);
        }
        Date clockInOutTime = (Date) attributes.get("clockInOutTime");
        if (clockInOutTime != null)
        {
            setClockInOutTime(clockInOutTime);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
    }


    /**
     * Returns the affiliate index of this cash register.
     *
     * @return the affiliate index of this cash register
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the assigned to of this cash register.
     *
     * @return the assigned to of this cash register
     */
    @Override
    public String getAssignedTo()
    {
        return model.getAssignedTo();
    }


    /**
     * Returns the cash register ID of this cash register.
     *
     * @return the cash register ID of this cash register
     */
    @Override
    public String getCashRegisterId()
    {
        return model.getCashRegisterId();
    }


    /**
     * Returns the cash register index of this cash register.
     *
     * @return the cash register index of this cash register
     */
    @Override
    public long getCashRegisterIndex()
    {
        return model.getCashRegisterIndex();
    }


    /**
     * Returns the clock in out time of this cash register.
     *
     * @return the clock in out time of this cash register
     */
    @Override
    public Date getClockInOutTime()
    {
        return model.getClockInOutTime();
    }


    /**
     * Returns the company ID of this cash register.
     *
     * @return the company ID of this cash register
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the current balance of this cash register.
     *
     * @return the current balance of this cash register
     */
    @Override
    public double getCurrentBalance()
    {
        return model.getCurrentBalance();
    }


    /**
     * Returns the description of this cash register.
     *
     * @return the description of this cash register
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the primary key of this cash register.
     *
     * @return the primary key of this cash register
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the status of this cash register.
     *
     * @return the status of this cash register
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the updated by of this cash register.
     *
     * @return the updated by of this cash register
     */
    @Override
    public String getUpdatedBy()
    {
        return model.getUpdatedBy();
    }


    /**
     * Returns the updated date of this cash register.
     *
     * @return the updated date of this cash register
     */
    @Override
    public Date getUpdatedDate()
    {
        return model.getUpdatedDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this cash register.
     *
     * @param affiliateIndex the affiliate index of this cash register
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the assigned to of this cash register.
     *
     * @param assignedTo the assigned to of this cash register
     */
    @Override
    public void setAssignedTo(String assignedTo)
    {
        model.setAssignedTo(assignedTo);
    }


    /**
     * Sets the cash register ID of this cash register.
     *
     * @param cashRegisterId the cash register ID of this cash register
     */
    @Override
    public void setCashRegisterId(String cashRegisterId)
    {
        model.setCashRegisterId(cashRegisterId);
    }


    /**
     * Sets the cash register index of this cash register.
     *
     * @param cashRegisterIndex the cash register index of this cash register
     */
    @Override
    public void setCashRegisterIndex(long cashRegisterIndex)
    {
        model.setCashRegisterIndex(cashRegisterIndex);
    }


    /**
     * Sets the clock in out time of this cash register.
     *
     * @param clockInOutTime the clock in out time of this cash register
     */
    @Override
    public void setClockInOutTime(Date clockInOutTime)
    {
        model.setClockInOutTime(clockInOutTime);
    }


    /**
     * Sets the company ID of this cash register.
     *
     * @param companyId the company ID of this cash register
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the current balance of this cash register.
     *
     * @param currentBalance the current balance of this cash register
     */
    @Override
    public void setCurrentBalance(double currentBalance)
    {
        model.setCurrentBalance(currentBalance);
    }


    /**
     * Sets the description of this cash register.
     *
     * @param description the description of this cash register
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the primary key of this cash register.
     *
     * @param primaryKey the primary key of this cash register
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the status of this cash register.
     *
     * @param status the status of this cash register
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the updated by of this cash register.
     *
     * @param updatedBy the updated by of this cash register
     */
    @Override
    public void setUpdatedBy(String updatedBy)
    {
        model.setUpdatedBy(updatedBy);
    }


    /**
     * Sets the updated date of this cash register.
     *
     * @param updatedDate the updated date of this cash register
     */
    @Override
    public void setUpdatedDate(Date updatedDate)
    {
        model.setUpdatedDate(updatedDate);
    }


    @Override
    protected CashRegisterWrapper wrap(CashRegister cashRegister)
    {
        return new CashRegisterWrapper(cashRegister);
    }
}