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
 * This class is a wrapper for {@link PipelineBeanShells}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineBeanShells
 * @generated
 */
public class PipelineBeanShellsWrapper extends BaseModelWrapper<PipelineBeanShells> implements ModelWrapper<PipelineBeanShells>, PipelineBeanShells
{

    public PipelineBeanShellsWrapper(PipelineBeanShells pipelineBeanShells)
    {
        super(pipelineBeanShells);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("processorIndex", getProcessorIndex());
        attributes.put("beanShellScript", getBeanShellScript());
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
        String beanShellScript = (String) attributes.get("beanShellScript");
        if (beanShellScript != null)
        {
            setBeanShellScript(beanShellScript);
        }
    }


    /**
     * Returns the bean shell script of this pipeline bean shells.
     *
     * @return the bean shell script of this pipeline bean shells
     */
    @Override
    public String getBeanShellScript()
    {
        return model.getBeanShellScript();
    }


    /**
     * Returns the company ID of this pipeline bean shells.
     *
     * @return the company ID of this pipeline bean shells
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this pipeline bean shells.
     *
     * @return the primary key of this pipeline bean shells
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the processor index of this pipeline bean shells.
     *
     * @return the processor index of this pipeline bean shells
     */
    @Override
    public long getProcessorIndex()
    {
        return model.getProcessorIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bean shell script of this pipeline bean shells.
     *
     * @param beanShellScript the bean shell script of this pipeline bean shells
     */
    @Override
    public void setBeanShellScript(String beanShellScript)
    {
        model.setBeanShellScript(beanShellScript);
    }


    /**
     * Sets the company ID of this pipeline bean shells.
     *
     * @param companyId the company ID of this pipeline bean shells
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this pipeline bean shells.
     *
     * @param primaryKey the primary key of this pipeline bean shells
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the processor index of this pipeline bean shells.
     *
     * @param processorIndex the processor index of this pipeline bean shells
     */
    @Override
    public void setProcessorIndex(long processorIndex)
    {
        model.setProcessorIndex(processorIndex);
    }


    @Override
    protected PipelineBeanShellsWrapper wrap(PipelineBeanShells pipelineBeanShells)
    {
        return new PipelineBeanShellsWrapper(pipelineBeanShells);
    }
}