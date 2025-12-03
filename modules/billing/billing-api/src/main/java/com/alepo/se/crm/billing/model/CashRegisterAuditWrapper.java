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
 * This class is a wrapper for {@link CashRegisterAudit}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterAudit
 * @generated
 */
public class CashRegisterAuditWrapper extends BaseModelWrapper<CashRegisterAudit> implements CashRegisterAudit, ModelWrapper<CashRegisterAudit>
{

    public CashRegisterAuditWrapper(CashRegisterAudit cashRegisterAudit)
    {
        super(cashRegisterAudit);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("auditIndex", getAuditIndex());
        attributes.put("cashRegisterId", getCashRegisterId());
        attributes.put("remarks", getRemarks());
        attributes.put("openBalance", getOpenBalance());
        attributes.put("closeBalance", getCloseBalance());
        attributes.put("balanceDifference", getBalanceDifference());
        attributes.put("updatedBy", getUpdatedBy());
        attributes.put("closeTime", getCloseTime());
        attributes.put("startDate", getStartDate());
        attributes.put("status", getStatus());
        attributes.put("isVerified", isIsVerified());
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
        Long auditIndex = (Long) attributes.get("auditIndex");
        if (auditIndex != null)
        {
            setAuditIndex(auditIndex);
        }
        String cashRegisterId = (String) attributes.get("cashRegisterId");
        if (cashRegisterId != null)
        {
            setCashRegisterId(cashRegisterId);
        }
        String remarks = (String) attributes.get("remarks");
        if (remarks != null)
        {
            setRemarks(remarks);
        }
        Double openBalance = (Double) attributes.get("openBalance");
        if (openBalance != null)
        {
            setOpenBalance(openBalance);
        }
        Double closeBalance = (Double) attributes.get("closeBalance");
        if (closeBalance != null)
        {
            setCloseBalance(closeBalance);
        }
        Double balanceDifference = (Double) attributes.get("balanceDifference");
        if (balanceDifference != null)
        {
            setBalanceDifference(balanceDifference);
        }
        String updatedBy = (String) attributes.get("updatedBy");
        if (updatedBy != null)
        {
            setUpdatedBy(updatedBy);
        }
        Date closeTime = (Date) attributes.get("closeTime");
        if (closeTime != null)
        {
            setCloseTime(closeTime);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        Boolean isVerified = (Boolean) attributes.get("isVerified");
        if (isVerified != null)
        {
            setIsVerified(isVerified);
        }
    }


    /**
     * Returns the audit index of this cash register audit.
     *
     * @return the audit index of this cash register audit
     */
    @Override
    public long getAuditIndex()
    {
        return model.getAuditIndex();
    }


    /**
     * Returns the balance difference of this cash register audit.
     *
     * @return the balance difference of this cash register audit
     */
    @Override
    public double getBalanceDifference()
    {
        return model.getBalanceDifference();
    }


    /**
     * Returns the cash register ID of this cash register audit.
     *
     * @return the cash register ID of this cash register audit
     */
    @Override
    public String getCashRegisterId()
    {
        return model.getCashRegisterId();
    }


    /**
     * Returns the close balance of this cash register audit.
     *
     * @return the close balance of this cash register audit
     */
    @Override
    public double getCloseBalance()
    {
        return model.getCloseBalance();
    }


    /**
     * Returns the close time of this cash register audit.
     *
     * @return the close time of this cash register audit
     */
    @Override
    public Date getCloseTime()
    {
        return model.getCloseTime();
    }


    /**
     * Returns the company ID of this cash register audit.
     *
     * @return the company ID of this cash register audit
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the is verified of this cash register audit.
     *
     * @return the is verified of this cash register audit
     */
    @Override
    public boolean getIsVerified()
    {
        return model.getIsVerified();
    }


    /**
     * Returns the open balance of this cash register audit.
     *
     * @return the open balance of this cash register audit
     */
    @Override
    public double getOpenBalance()
    {
        return model.getOpenBalance();
    }


    /**
     * Returns the primary key of this cash register audit.
     *
     * @return the primary key of this cash register audit
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the remarks of this cash register audit.
     *
     * @return the remarks of this cash register audit
     */
    @Override
    public String getRemarks()
    {
        return model.getRemarks();
    }


    /**
     * Returns the start date of this cash register audit.
     *
     * @return the start date of this cash register audit
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the status of this cash register audit.
     *
     * @return the status of this cash register audit
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the updated by of this cash register audit.
     *
     * @return the updated by of this cash register audit
     */
    @Override
    public String getUpdatedBy()
    {
        return model.getUpdatedBy();
    }


    /**
     * Returns <code>true</code> if this cash register audit is is verified.
     *
     * @return <code>true</code> if this cash register audit is is verified;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsVerified()
    {
        return model.isIsVerified();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the audit index of this cash register audit.
     *
     * @param auditIndex the audit index of this cash register audit
     */
    @Override
    public void setAuditIndex(long auditIndex)
    {
        model.setAuditIndex(auditIndex);
    }


    /**
     * Sets the balance difference of this cash register audit.
     *
     * @param balanceDifference the balance difference of this cash register audit
     */
    @Override
    public void setBalanceDifference(double balanceDifference)
    {
        model.setBalanceDifference(balanceDifference);
    }


    /**
     * Sets the cash register ID of this cash register audit.
     *
     * @param cashRegisterId the cash register ID of this cash register audit
     */
    @Override
    public void setCashRegisterId(String cashRegisterId)
    {
        model.setCashRegisterId(cashRegisterId);
    }


    /**
     * Sets the close balance of this cash register audit.
     *
     * @param closeBalance the close balance of this cash register audit
     */
    @Override
    public void setCloseBalance(double closeBalance)
    {
        model.setCloseBalance(closeBalance);
    }


    /**
     * Sets the close time of this cash register audit.
     *
     * @param closeTime the close time of this cash register audit
     */
    @Override
    public void setCloseTime(Date closeTime)
    {
        model.setCloseTime(closeTime);
    }


    /**
     * Sets the company ID of this cash register audit.
     *
     * @param companyId the company ID of this cash register audit
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets whether this cash register audit is is verified.
     *
     * @param isVerified the is verified of this cash register audit
     */
    @Override
    public void setIsVerified(boolean isVerified)
    {
        model.setIsVerified(isVerified);
    }


    /**
     * Sets the open balance of this cash register audit.
     *
     * @param openBalance the open balance of this cash register audit
     */
    @Override
    public void setOpenBalance(double openBalance)
    {
        model.setOpenBalance(openBalance);
    }


    /**
     * Sets the primary key of this cash register audit.
     *
     * @param primaryKey the primary key of this cash register audit
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the remarks of this cash register audit.
     *
     * @param remarks the remarks of this cash register audit
     */
    @Override
    public void setRemarks(String remarks)
    {
        model.setRemarks(remarks);
    }


    /**
     * Sets the start date of this cash register audit.
     *
     * @param startDate the start date of this cash register audit
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the status of this cash register audit.
     *
     * @param status the status of this cash register audit
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the updated by of this cash register audit.
     *
     * @param updatedBy the updated by of this cash register audit
     */
    @Override
    public void setUpdatedBy(String updatedBy)
    {
        model.setUpdatedBy(updatedBy);
    }


    @Override
    protected CashRegisterAuditWrapper wrap(CashRegisterAudit cashRegisterAudit)
    {
        return new CashRegisterAuditWrapper(cashRegisterAudit);
    }
}