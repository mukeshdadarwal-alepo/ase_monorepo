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
 * This class is a wrapper for {@link PipelineOperations}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineOperations
 * @generated
 */
public class PipelineOperationsWrapper extends BaseModelWrapper<PipelineOperations> implements ModelWrapper<PipelineOperations>, PipelineOperations
{

    public PipelineOperationsWrapper(PipelineOperations pipelineOperations)
    {
        super(pipelineOperations);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("operationIndex", getOperationIndex());
        attributes.put("operationName", getOperationName());
        attributes.put("operationDescription", getOperationDescription());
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
        Long operationIndex = (Long) attributes.get("operationIndex");
        if (operationIndex != null)
        {
            setOperationIndex(operationIndex);
        }
        String operationName = (String) attributes.get("operationName");
        if (operationName != null)
        {
            setOperationName(operationName);
        }
        String operationDescription = (String) attributes.get("operationDescription");
        if (operationDescription != null)
        {
            setOperationDescription(operationDescription);
        }
    }


    /**
     * Returns the company ID of this pipeline operations.
     *
     * @return the company ID of this pipeline operations
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the operation description of this pipeline operations.
     *
     * @return the operation description of this pipeline operations
     */
    @Override
    public String getOperationDescription()
    {
        return model.getOperationDescription();
    }


    /**
     * Returns the operation index of this pipeline operations.
     *
     * @return the operation index of this pipeline operations
     */
    @Override
    public long getOperationIndex()
    {
        return model.getOperationIndex();
    }


    /**
     * Returns the operation name of this pipeline operations.
     *
     * @return the operation name of this pipeline operations
     */
    @Override
    public String getOperationName()
    {
        return model.getOperationName();
    }


    /**
     * Returns the primary key of this pipeline operations.
     *
     * @return the primary key of this pipeline operations
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this pipeline operations.
     *
     * @param companyId the company ID of this pipeline operations
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the operation description of this pipeline operations.
     *
     * @param operationDescription the operation description of this pipeline operations
     */
    @Override
    public void setOperationDescription(String operationDescription)
    {
        model.setOperationDescription(operationDescription);
    }


    /**
     * Sets the operation index of this pipeline operations.
     *
     * @param operationIndex the operation index of this pipeline operations
     */
    @Override
    public void setOperationIndex(long operationIndex)
    {
        model.setOperationIndex(operationIndex);
    }


    /**
     * Sets the operation name of this pipeline operations.
     *
     * @param operationName the operation name of this pipeline operations
     */
    @Override
    public void setOperationName(String operationName)
    {
        model.setOperationName(operationName);
    }


    /**
     * Sets the primary key of this pipeline operations.
     *
     * @param primaryKey the primary key of this pipeline operations
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected PipelineOperationsWrapper wrap(PipelineOperations pipelineOperations)
    {
        return new PipelineOperationsWrapper(pipelineOperations);
    }
}