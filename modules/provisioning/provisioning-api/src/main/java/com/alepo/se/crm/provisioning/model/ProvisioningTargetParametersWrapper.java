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
package com.alepo.se.crm.provisioning.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ProvisioningTargetParameters}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetParameters
 * @generated
 */
public class ProvisioningTargetParametersWrapper extends BaseModelWrapper<ProvisioningTargetParameters>
        implements
            ModelWrapper<ProvisioningTargetParameters>,
            ProvisioningTargetParameters
{

    public ProvisioningTargetParametersWrapper(ProvisioningTargetParameters provisioningTargetParameters)
    {
        super(provisioningTargetParameters);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("targetParameterIndex", getTargetParameterIndex());
        attributes.put("targetParameterName", getTargetParameterName());
        attributes.put("provisioningTargetIndex", getProvisioningTargetIndex());
        attributes.put("parameterDescription", getParameterDescription());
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
        Long targetParameterIndex = (Long) attributes.get("targetParameterIndex");
        if (targetParameterIndex != null)
        {
            setTargetParameterIndex(targetParameterIndex);
        }
        String targetParameterName = (String) attributes.get("targetParameterName");
        if (targetParameterName != null)
        {
            setTargetParameterName(targetParameterName);
        }
        Long provisioningTargetIndex = (Long) attributes.get("provisioningTargetIndex");
        if (provisioningTargetIndex != null)
        {
            setProvisioningTargetIndex(provisioningTargetIndex);
        }
        String parameterDescription = (String) attributes.get("parameterDescription");
        if (parameterDescription != null)
        {
            setParameterDescription(parameterDescription);
        }
    }


    /**
     * Returns the company ID of this provisioning target parameters.
     *
     * @return the company ID of this provisioning target parameters
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the parameter description of this provisioning target parameters.
     *
     * @return the parameter description of this provisioning target parameters
     */
    @Override
    public String getParameterDescription()
    {
        return model.getParameterDescription();
    }


    /**
     * Returns the primary key of this provisioning target parameters.
     *
     * @return the primary key of this provisioning target parameters
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provisioning target index of this provisioning target parameters.
     *
     * @return the provisioning target index of this provisioning target parameters
     */
    @Override
    public long getProvisioningTargetIndex()
    {
        return model.getProvisioningTargetIndex();
    }


    /**
     * Returns the target parameter index of this provisioning target parameters.
     *
     * @return the target parameter index of this provisioning target parameters
     */
    @Override
    public long getTargetParameterIndex()
    {
        return model.getTargetParameterIndex();
    }


    /**
     * Returns the target parameter name of this provisioning target parameters.
     *
     * @return the target parameter name of this provisioning target parameters
     */
    @Override
    public String getTargetParameterName()
    {
        return model.getTargetParameterName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this provisioning target parameters.
     *
     * @param companyId the company ID of this provisioning target parameters
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the parameter description of this provisioning target parameters.
     *
     * @param parameterDescription the parameter description of this provisioning target
     *            parameters
     */
    @Override
    public void setParameterDescription(String parameterDescription)
    {
        model.setParameterDescription(parameterDescription);
    }


    /**
     * Sets the primary key of this provisioning target parameters.
     *
     * @param primaryKey the primary key of this provisioning target parameters
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provisioning target index of this provisioning target parameters.
     *
     * @param provisioningTargetIndex the provisioning target index of this provisioning
     *            target parameters
     */
    @Override
    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        model.setProvisioningTargetIndex(provisioningTargetIndex);
    }


    /**
     * Sets the target parameter index of this provisioning target parameters.
     *
     * @param targetParameterIndex the target parameter index of this provisioning target
     *            parameters
     */
    @Override
    public void setTargetParameterIndex(long targetParameterIndex)
    {
        model.setTargetParameterIndex(targetParameterIndex);
    }


    /**
     * Sets the target parameter name of this provisioning target parameters.
     *
     * @param targetParameterName the target parameter name of this provisioning target
     *            parameters
     */
    @Override
    public void setTargetParameterName(String targetParameterName)
    {
        model.setTargetParameterName(targetParameterName);
    }


    @Override
    protected ProvisioningTargetParametersWrapper wrap(ProvisioningTargetParameters provisioningTargetParameters)
    {
        return new ProvisioningTargetParametersWrapper(provisioningTargetParameters);
    }
}