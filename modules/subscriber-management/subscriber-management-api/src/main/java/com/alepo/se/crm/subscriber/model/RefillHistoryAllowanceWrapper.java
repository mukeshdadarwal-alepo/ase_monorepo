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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link RefillHistoryAllowance}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryAllowance
 * @generated
 */
public class RefillHistoryAllowanceWrapper extends BaseModelWrapper<RefillHistoryAllowance>
        implements
            ModelWrapper<RefillHistoryAllowance>,
            RefillHistoryAllowance
{

    public RefillHistoryAllowanceWrapper(RefillHistoryAllowance refillHistoryAllowance)
    {
        super(refillHistoryAllowance);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("refillhistoryallowanceindex", getRefillhistoryallowanceindex());
        attributes.put("refillhistoryindex", getRefillhistoryindex());
        attributes.put("allowances", getAllowances());
        attributes.put("validity", getValidity());
        attributes.put("banktypeindex", getBanktypeindex());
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
        Long refillhistoryallowanceindex = (Long) attributes.get("refillhistoryallowanceindex");
        if (refillhistoryallowanceindex != null)
        {
            setRefillhistoryallowanceindex(refillhistoryallowanceindex);
        }
        Long refillhistoryindex = (Long) attributes.get("refillhistoryindex");
        if (refillhistoryindex != null)
        {
            setRefillhistoryindex(refillhistoryindex);
        }
        String allowances = (String) attributes.get("allowances");
        if (allowances != null)
        {
            setAllowances(allowances);
        }
        Date validity = (Date) attributes.get("validity");
        if (validity != null)
        {
            setValidity(validity);
        }
        Long banktypeindex = (Long) attributes.get("banktypeindex");
        if (banktypeindex != null)
        {
            setBanktypeindex(banktypeindex);
        }
    }


    /**
     * Returns the allowances of this refill history allowance.
     *
     * @return the allowances of this refill history allowance
     */
    @Override
    public String getAllowances()
    {
        return model.getAllowances();
    }


    /**
     * Returns the banktypeindex of this refill history allowance.
     *
     * @return the banktypeindex of this refill history allowance
     */
    @Override
    public Long getBanktypeindex()
    {
        return model.getBanktypeindex();
    }


    /**
     * Returns the company ID of this refill history allowance.
     *
     * @return the company ID of this refill history allowance
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this refill history allowance.
     *
     * @return the primary key of this refill history allowance
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the refillhistoryallowanceindex of this refill history allowance.
     *
     * @return the refillhistoryallowanceindex of this refill history allowance
     */
    @Override
    public long getRefillhistoryallowanceindex()
    {
        return model.getRefillhistoryallowanceindex();
    }


    /**
     * Returns the refillhistoryindex of this refill history allowance.
     *
     * @return the refillhistoryindex of this refill history allowance
     */
    @Override
    public long getRefillhistoryindex()
    {
        return model.getRefillhistoryindex();
    }


    /**
     * Returns the validity of this refill history allowance.
     *
     * @return the validity of this refill history allowance
     */
    @Override
    public Date getValidity()
    {
        return model.getValidity();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the allowances of this refill history allowance.
     *
     * @param allowances the allowances of this refill history allowance
     */
    @Override
    public void setAllowances(String allowances)
    {
        model.setAllowances(allowances);
    }


    /**
     * Sets the banktypeindex of this refill history allowance.
     *
     * @param banktypeindex the banktypeindex of this refill history allowance
     */
    @Override
    public void setBanktypeindex(Long banktypeindex)
    {
        model.setBanktypeindex(banktypeindex);
    }


    /**
     * Sets the company ID of this refill history allowance.
     *
     * @param companyId the company ID of this refill history allowance
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this refill history allowance.
     *
     * @param primaryKey the primary key of this refill history allowance
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the refillhistoryallowanceindex of this refill history allowance.
     *
     * @param refillhistoryallowanceindex the refillhistoryallowanceindex of this refill
     *            history allowance
     */
    @Override
    public void setRefillhistoryallowanceindex(long refillhistoryallowanceindex)
    {
        model.setRefillhistoryallowanceindex(refillhistoryallowanceindex);
    }


    /**
     * Sets the refillhistoryindex of this refill history allowance.
     *
     * @param refillhistoryindex the refillhistoryindex of this refill history allowance
     */
    @Override
    public void setRefillhistoryindex(long refillhistoryindex)
    {
        model.setRefillhistoryindex(refillhistoryindex);
    }


    /**
     * Sets the validity of this refill history allowance.
     *
     * @param validity the validity of this refill history allowance
     */
    @Override
    public void setValidity(Date validity)
    {
        model.setValidity(validity);
    }


    @Override
    protected RefillHistoryAllowanceWrapper wrap(RefillHistoryAllowance refillHistoryAllowance)
    {
        return new RefillHistoryAllowanceWrapper(refillHistoryAllowance);
    }
}