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
 * This class is a wrapper for {@link SwitchProductConfigEOP}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOP
 * @generated
 */
public class SwitchProductConfigEOPWrapper extends BaseModelWrapper<SwitchProductConfigEOP>
        implements
            ModelWrapper<SwitchProductConfigEOP>,
            SwitchProductConfigEOP
{

    public SwitchProductConfigEOPWrapper(SwitchProductConfigEOP switchProductConfigEOP)
    {
        super(switchProductConfigEOP);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("planChangeRequestIndex", getPlanChangeRequestIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("planIndex", getPlanIndex());
        attributes.put("createDate", getCreateDate());
        attributes.put("effectiveDate", getEffectiveDate());
        attributes.put("operationType", getOperationType());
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
        Long planChangeRequestIndex = (Long) attributes.get("planChangeRequestIndex");
        if (planChangeRequestIndex != null)
        {
            setPlanChangeRequestIndex(planChangeRequestIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Date effectiveDate = (Date) attributes.get("effectiveDate");
        if (effectiveDate != null)
        {
            setEffectiveDate(effectiveDate);
        }
        String operationType = (String) attributes.get("operationType");
        if (operationType != null)
        {
            setOperationType(operationType);
        }
    }


    /**
     * Returns the company ID of this switch product config eop.
     *
     * @return the company ID of this switch product config eop
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this switch product config eop.
     *
     * @return the create date of this switch product config eop
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the effective date of this switch product config eop.
     *
     * @return the effective date of this switch product config eop
     */
    @Override
    public Date getEffectiveDate()
    {
        return model.getEffectiveDate();
    }


    /**
     * Returns the operation type of this switch product config eop.
     *
     * @return the operation type of this switch product config eop
     */
    @Override
    public String getOperationType()
    {
        return model.getOperationType();
    }


    /**
     * Returns the plan change request index of this switch product config eop.
     *
     * @return the plan change request index of this switch product config eop
     */
    @Override
    public long getPlanChangeRequestIndex()
    {
        return model.getPlanChangeRequestIndex();
    }


    /**
     * Returns the plan index of this switch product config eop.
     *
     * @return the plan index of this switch product config eop
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this switch product config eop.
     *
     * @return the primary key of this switch product config eop
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the user index of this switch product config eop.
     *
     * @return the user index of this switch product config eop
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
     * Sets the company ID of this switch product config eop.
     *
     * @param companyId the company ID of this switch product config eop
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this switch product config eop.
     *
     * @param createDate the create date of this switch product config eop
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the effective date of this switch product config eop.
     *
     * @param effectiveDate the effective date of this switch product config eop
     */
    @Override
    public void setEffectiveDate(Date effectiveDate)
    {
        model.setEffectiveDate(effectiveDate);
    }


    /**
     * Sets the operation type of this switch product config eop.
     *
     * @param operationType the operation type of this switch product config eop
     */
    @Override
    public void setOperationType(String operationType)
    {
        model.setOperationType(operationType);
    }


    /**
     * Sets the plan change request index of this switch product config eop.
     *
     * @param planChangeRequestIndex the plan change request index of this switch product
     *            config eop
     */
    @Override
    public void setPlanChangeRequestIndex(long planChangeRequestIndex)
    {
        model.setPlanChangeRequestIndex(planChangeRequestIndex);
    }


    /**
     * Sets the plan index of this switch product config eop.
     *
     * @param planIndex the plan index of this switch product config eop
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this switch product config eop.
     *
     * @param primaryKey the primary key of this switch product config eop
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the user index of this switch product config eop.
     *
     * @param userIndex the user index of this switch product config eop
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected SwitchProductConfigEOPWrapper wrap(SwitchProductConfigEOP switchProductConfigEOP)
    {
        return new SwitchProductConfigEOPWrapper(switchProductConfigEOP);
    }
}