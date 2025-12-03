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
package com.alepo.se.notification.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link EventVariables}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EventVariables
 * @generated
 */
public class EventVariablesWrapper extends BaseModelWrapper<EventVariables> implements EventVariables, ModelWrapper<EventVariables>
{

    public EventVariablesWrapper(EventVariables eventVariables)
    {
        super(eventVariables);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("variableName", getVariableName());
        attributes.put("executeScript", getExecuteScript());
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
        String variableName = (String) attributes.get("variableName");
        if (variableName != null)
        {
            setVariableName(variableName);
        }
        String executeScript = (String) attributes.get("executeScript");
        if (executeScript != null)
        {
            setExecuteScript(executeScript);
        }
    }


    /**
     * Returns the company ID of this event variables.
     *
     * @return the company ID of this event variables
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the execute script of this event variables.
     *
     * @return the execute script of this event variables
     */
    @Override
    public String getExecuteScript()
    {
        return model.getExecuteScript();
    }


    /**
     * Returns the primary key of this event variables.
     *
     * @return the primary key of this event variables
     */
    @Override
    public String getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the variable name of this event variables.
     *
     * @return the variable name of this event variables
     */
    @Override
    public String getVariableName()
    {
        return model.getVariableName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this event variables.
     *
     * @param companyId the company ID of this event variables
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the execute script of this event variables.
     *
     * @param executeScript the execute script of this event variables
     */
    @Override
    public void setExecuteScript(String executeScript)
    {
        model.setExecuteScript(executeScript);
    }


    /**
     * Sets the primary key of this event variables.
     *
     * @param primaryKey the primary key of this event variables
     */
    @Override
    public void setPrimaryKey(String primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the variable name of this event variables.
     *
     * @param variableName the variable name of this event variables
     */
    @Override
    public void setVariableName(String variableName)
    {
        model.setVariableName(variableName);
    }


    @Override
    protected EventVariablesWrapper wrap(EventVariables eventVariables)
    {
        return new EventVariablesWrapper(eventVariables);
    }
}