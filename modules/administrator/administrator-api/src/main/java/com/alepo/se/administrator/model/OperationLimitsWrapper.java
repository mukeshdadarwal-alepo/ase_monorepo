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
package com.alepo.se.administrator.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link OperationLimits}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimits
 * @generated
 */
public class OperationLimitsWrapper extends BaseModelWrapper<OperationLimits> implements ModelWrapper<OperationLimits>, OperationLimits
{

    public OperationLimitsWrapper(OperationLimits operationLimits)
    {
        super(operationLimits);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("operationLimitIndex", getOperationLimitIndex());
        attributes.put("operationsEventIndex", getOperationsEventIndex());
        attributes.put("applyLimitFor", getApplyLimitFor());
        attributes.put("roleId", getRoleId());
        attributes.put("limitType", getLimitType());
        attributes.put("limitConfiguration", getLimitConfiguration());
        attributes.put("description", getDescription());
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
        Long operationLimitIndex = (Long) attributes.get("operationLimitIndex");
        if (operationLimitIndex != null)
        {
            setOperationLimitIndex(operationLimitIndex);
        }
        Long operationsEventIndex = (Long) attributes.get("operationsEventIndex");
        if (operationsEventIndex != null)
        {
            setOperationsEventIndex(operationsEventIndex);
        }
        Integer applyLimitFor = (Integer) attributes.get("applyLimitFor");
        if (applyLimitFor != null)
        {
            setApplyLimitFor(applyLimitFor);
        }
        Long roleId = (Long) attributes.get("roleId");
        if (roleId != null)
        {
            setRoleId(roleId);
        }
        Integer limitType = (Integer) attributes.get("limitType");
        if (limitType != null)
        {
            setLimitType(limitType);
        }
        String limitConfiguration = (String) attributes.get("limitConfiguration");
        if (limitConfiguration != null)
        {
            setLimitConfiguration(limitConfiguration);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
    }


    /**
     * Returns the apply limit for of this operation limits.
     *
     * @return the apply limit for of this operation limits
     */
    @Override
    public int getApplyLimitFor()
    {
        return model.getApplyLimitFor();
    }


    /**
     * Returns the company ID of this operation limits.
     *
     * @return the company ID of this operation limits
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this operation limits.
     *
     * @return the description of this operation limits
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the limit configuration of this operation limits.
     *
     * @return the limit configuration of this operation limits
     */
    @Override
    public String getLimitConfiguration()
    {
        return model.getLimitConfiguration();
    }


    /**
     * Returns the limit type of this operation limits.
     *
     * @return the limit type of this operation limits
     */
    @Override
    public int getLimitType()
    {
        return model.getLimitType();
    }


    /**
     * Returns the operation limit index of this operation limits.
     *
     * @return the operation limit index of this operation limits
     */
    @Override
    public long getOperationLimitIndex()
    {
        return model.getOperationLimitIndex();
    }


    /**
     * Returns the operations event index of this operation limits.
     *
     * @return the operations event index of this operation limits
     */
    @Override
    public long getOperationsEventIndex()
    {
        return model.getOperationsEventIndex();
    }


    /**
     * Returns the primary key of this operation limits.
     *
     * @return the primary key of this operation limits
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the role ID of this operation limits.
     *
     * @return the role ID of this operation limits
     */
    @Override
    public long getRoleId()
    {
        return model.getRoleId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the apply limit for of this operation limits.
     *
     * @param applyLimitFor the apply limit for of this operation limits
     */
    @Override
    public void setApplyLimitFor(int applyLimitFor)
    {
        model.setApplyLimitFor(applyLimitFor);
    }


    /**
     * Sets the company ID of this operation limits.
     *
     * @param companyId the company ID of this operation limits
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this operation limits.
     *
     * @param description the description of this operation limits
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the limit configuration of this operation limits.
     *
     * @param limitConfiguration the limit configuration of this operation limits
     */
    @Override
    public void setLimitConfiguration(String limitConfiguration)
    {
        model.setLimitConfiguration(limitConfiguration);
    }


    /**
     * Sets the limit type of this operation limits.
     *
     * @param limitType the limit type of this operation limits
     */
    @Override
    public void setLimitType(int limitType)
    {
        model.setLimitType(limitType);
    }


    /**
     * Sets the operation limit index of this operation limits.
     *
     * @param operationLimitIndex the operation limit index of this operation limits
     */
    @Override
    public void setOperationLimitIndex(long operationLimitIndex)
    {
        model.setOperationLimitIndex(operationLimitIndex);
    }


    /**
     * Sets the operations event index of this operation limits.
     *
     * @param operationsEventIndex the operations event index of this operation limits
     */
    @Override
    public void setOperationsEventIndex(long operationsEventIndex)
    {
        model.setOperationsEventIndex(operationsEventIndex);
    }


    /**
     * Sets the primary key of this operation limits.
     *
     * @param primaryKey the primary key of this operation limits
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the role ID of this operation limits.
     *
     * @param roleId the role ID of this operation limits
     */
    @Override
    public void setRoleId(long roleId)
    {
        model.setRoleId(roleId);
    }


    @Override
    protected OperationLimitsWrapper wrap(OperationLimits operationLimits)
    {
        return new OperationLimitsWrapper(operationLimits);
    }
}