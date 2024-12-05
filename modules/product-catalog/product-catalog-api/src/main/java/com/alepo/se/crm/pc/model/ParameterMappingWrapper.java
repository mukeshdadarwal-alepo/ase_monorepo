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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ParameterMapping}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMapping
 * @generated
 */
public class ParameterMappingWrapper extends BaseModelWrapper<ParameterMapping> implements ModelWrapper<ParameterMapping>, ParameterMapping
{

    public ParameterMappingWrapper(ParameterMapping parameterMapping)
    {
        super(parameterMapping);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("parameterMappingIndex", getParameterMappingIndex());
        attributes.put("provisioningTargetIndex", getProvisioningTargetIndex());
        attributes.put("serviceParameterIndex", getServiceParameterIndex());
        attributes.put("targetParameterIndex", getTargetParameterIndex());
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
        Long parameterMappingIndex = (Long) attributes.get("parameterMappingIndex");
        if (parameterMappingIndex != null)
        {
            setParameterMappingIndex(parameterMappingIndex);
        }
        Long provisioningTargetIndex = (Long) attributes.get("provisioningTargetIndex");
        if (provisioningTargetIndex != null)
        {
            setProvisioningTargetIndex(provisioningTargetIndex);
        }
        Long serviceParameterIndex = (Long) attributes.get("serviceParameterIndex");
        if (serviceParameterIndex != null)
        {
            setServiceParameterIndex(serviceParameterIndex);
        }
        Long targetParameterIndex = (Long) attributes.get("targetParameterIndex");
        if (targetParameterIndex != null)
        {
            setTargetParameterIndex(targetParameterIndex);
        }
    }


    /**
     * Returns the company ID of this parameter mapping.
     *
     * @return the company ID of this parameter mapping
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the parameter mapping index of this parameter mapping.
     *
     * @return the parameter mapping index of this parameter mapping
     */
    @Override
    public long getParameterMappingIndex()
    {
        return model.getParameterMappingIndex();
    }


    /**
     * Returns the primary key of this parameter mapping.
     *
     * @return the primary key of this parameter mapping
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provisioning target index of this parameter mapping.
     *
     * @return the provisioning target index of this parameter mapping
     */
    @Override
    public long getProvisioningTargetIndex()
    {
        return model.getProvisioningTargetIndex();
    }


    /**
     * Returns the service parameter index of this parameter mapping.
     *
     * @return the service parameter index of this parameter mapping
     */
    @Override
    public long getServiceParameterIndex()
    {
        return model.getServiceParameterIndex();
    }


    /**
     * Returns the target parameter index of this parameter mapping.
     *
     * @return the target parameter index of this parameter mapping
     */
    @Override
    public long getTargetParameterIndex()
    {
        return model.getTargetParameterIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this parameter mapping.
     *
     * @param companyId the company ID of this parameter mapping
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the parameter mapping index of this parameter mapping.
     *
     * @param parameterMappingIndex the parameter mapping index of this parameter mapping
     */
    @Override
    public void setParameterMappingIndex(long parameterMappingIndex)
    {
        model.setParameterMappingIndex(parameterMappingIndex);
    }


    /**
     * Sets the primary key of this parameter mapping.
     *
     * @param primaryKey the primary key of this parameter mapping
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provisioning target index of this parameter mapping.
     *
     * @param provisioningTargetIndex the provisioning target index of this parameter
     *            mapping
     */
    @Override
    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        model.setProvisioningTargetIndex(provisioningTargetIndex);
    }


    /**
     * Sets the service parameter index of this parameter mapping.
     *
     * @param serviceParameterIndex the service parameter index of this parameter mapping
     */
    @Override
    public void setServiceParameterIndex(long serviceParameterIndex)
    {
        model.setServiceParameterIndex(serviceParameterIndex);
    }


    /**
     * Sets the target parameter index of this parameter mapping.
     *
     * @param targetParameterIndex the target parameter index of this parameter mapping
     */
    @Override
    public void setTargetParameterIndex(long targetParameterIndex)
    {
        model.setTargetParameterIndex(targetParameterIndex);
    }


    @Override
    protected ParameterMappingWrapper wrap(ParameterMapping parameterMapping)
    {
        return new ParameterMappingWrapper(parameterMapping);
    }
}