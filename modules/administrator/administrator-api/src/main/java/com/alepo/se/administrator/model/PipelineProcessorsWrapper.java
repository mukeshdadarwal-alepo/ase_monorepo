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
 * This class is a wrapper for {@link PipelineProcessors}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineProcessors
 * @generated
 */
public class PipelineProcessorsWrapper extends BaseModelWrapper<PipelineProcessors> implements ModelWrapper<PipelineProcessors>, PipelineProcessors
{

    public PipelineProcessorsWrapper(PipelineProcessors pipelineProcessors)
    {
        super(pipelineProcessors);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("processorIndex", getProcessorIndex());
        attributes.put("operationIndex", getOperationIndex());
        attributes.put("processorType", getProcessorType());
        attributes.put("processorData", getProcessorData());
        attributes.put("processorArguments", getProcessorArguments());
        attributes.put("parentProcessorIndex", getParentProcessorIndex());
        attributes.put("returnExecution", isReturnExecution());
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
        Long processorIndex = (Long) attributes.get("processorIndex");
        if (processorIndex != null)
        {
            setProcessorIndex(processorIndex);
        }
        Long operationIndex = (Long) attributes.get("operationIndex");
        if (operationIndex != null)
        {
            setOperationIndex(operationIndex);
        }
        String processorType = (String) attributes.get("processorType");
        if (processorType != null)
        {
            setProcessorType(processorType);
        }
        String processorData = (String) attributes.get("processorData");
        if (processorData != null)
        {
            setProcessorData(processorData);
        }
        String processorArguments = (String) attributes.get("processorArguments");
        if (processorArguments != null)
        {
            setProcessorArguments(processorArguments);
        }
        Long parentProcessorIndex = (Long) attributes.get("parentProcessorIndex");
        if (parentProcessorIndex != null)
        {
            setParentProcessorIndex(parentProcessorIndex);
        }
        Boolean returnExecution = (Boolean) attributes.get("returnExecution");
        if (returnExecution != null)
        {
            setReturnExecution(returnExecution);
        }
    }


    /**
     * Returns the company ID of this pipeline processors.
     *
     * @return the company ID of this pipeline processors
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the operation index of this pipeline processors.
     *
     * @return the operation index of this pipeline processors
     */
    @Override
    public long getOperationIndex()
    {
        return model.getOperationIndex();
    }


    /**
     * Returns the parent processor index of this pipeline processors.
     *
     * @return the parent processor index of this pipeline processors
     */
    @Override
    public long getParentProcessorIndex()
    {
        return model.getParentProcessorIndex();
    }


    /**
     * Returns the primary key of this pipeline processors.
     *
     * @return the primary key of this pipeline processors
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the processor arguments of this pipeline processors.
     *
     * @return the processor arguments of this pipeline processors
     */
    @Override
    public String getProcessorArguments()
    {
        return model.getProcessorArguments();
    }


    /**
     * Returns the processor data of this pipeline processors.
     *
     * @return the processor data of this pipeline processors
     */
    @Override
    public String getProcessorData()
    {
        return model.getProcessorData();
    }


    /**
     * Returns the processor index of this pipeline processors.
     *
     * @return the processor index of this pipeline processors
     */
    @Override
    public long getProcessorIndex()
    {
        return model.getProcessorIndex();
    }


    /**
     * Returns the processor type of this pipeline processors.
     *
     * @return the processor type of this pipeline processors
     */
    @Override
    public String getProcessorType()
    {
        return model.getProcessorType();
    }


    /**
     * Returns the return execution of this pipeline processors.
     *
     * @return the return execution of this pipeline processors
     */
    @Override
    public boolean getReturnExecution()
    {
        return model.getReturnExecution();
    }


    /**
     * Returns <code>true</code> if this pipeline processors is return execution.
     *
     * @return <code>true</code> if this pipeline processors is return execution;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isReturnExecution()
    {
        return model.isReturnExecution();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this pipeline processors.
     *
     * @param companyId the company ID of this pipeline processors
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the operation index of this pipeline processors.
     *
     * @param operationIndex the operation index of this pipeline processors
     */
    @Override
    public void setOperationIndex(long operationIndex)
    {
        model.setOperationIndex(operationIndex);
    }


    /**
     * Sets the parent processor index of this pipeline processors.
     *
     * @param parentProcessorIndex the parent processor index of this pipeline processors
     */
    @Override
    public void setParentProcessorIndex(long parentProcessorIndex)
    {
        model.setParentProcessorIndex(parentProcessorIndex);
    }


    /**
     * Sets the primary key of this pipeline processors.
     *
     * @param primaryKey the primary key of this pipeline processors
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the processor arguments of this pipeline processors.
     *
     * @param processorArguments the processor arguments of this pipeline processors
     */
    @Override
    public void setProcessorArguments(String processorArguments)
    {
        model.setProcessorArguments(processorArguments);
    }


    /**
     * Sets the processor data of this pipeline processors.
     *
     * @param processorData the processor data of this pipeline processors
     */
    @Override
    public void setProcessorData(String processorData)
    {
        model.setProcessorData(processorData);
    }


    /**
     * Sets the processor index of this pipeline processors.
     *
     * @param processorIndex the processor index of this pipeline processors
     */
    @Override
    public void setProcessorIndex(long processorIndex)
    {
        model.setProcessorIndex(processorIndex);
    }


    /**
     * Sets the processor type of this pipeline processors.
     *
     * @param processorType the processor type of this pipeline processors
     */
    @Override
    public void setProcessorType(String processorType)
    {
        model.setProcessorType(processorType);
    }


    /**
     * Sets whether this pipeline processors is return execution.
     *
     * @param returnExecution the return execution of this pipeline processors
     */
    @Override
    public void setReturnExecution(boolean returnExecution)
    {
        model.setReturnExecution(returnExecution);
    }


    @Override
    protected PipelineProcessorsWrapper wrap(PipelineProcessors pipelineProcessors)
    {
        return new PipelineProcessorsWrapper(pipelineProcessors);
    }
}