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
package com.alepo.se.config.management.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ConfNodeType}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfNodeType
 * @generated
 */
public class ConfNodeTypeWrapper extends BaseModelWrapper<ConfNodeType> implements ConfNodeType, ModelWrapper<ConfNodeType>
{

    public ConfNodeTypeWrapper(ConfNodeType confNodeType)
    {
        super(confNodeType);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("typeName", getTypeName());
        attributes.put("description", getDescription());
        attributes.put("params", getParams());
        attributes.put("installationPath", getInstallationPath());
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
        Long recId = (Long) attributes.get("recId");
        if (recId != null)
        {
            setRecId(recId);
        }
        String typeName = (String) attributes.get("typeName");
        if (typeName != null)
        {
            setTypeName(typeName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        String params = (String) attributes.get("params");
        if (params != null)
        {
            setParams(params);
        }
        String installationPath = (String) attributes.get("installationPath");
        if (installationPath != null)
        {
            setInstallationPath(installationPath);
        }
    }


    /**
     * Returns the company ID of this conf node type.
     *
     * @return the company ID of this conf node type
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this conf node type.
     *
     * @return the description of this conf node type
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the installation path of this conf node type.
     *
     * @return the installation path of this conf node type
     */
    @Override
    public String getInstallationPath()
    {
        return model.getInstallationPath();
    }


    /**
     * Returns the params of this conf node type.
     *
     * @return the params of this conf node type
     */
    @Override
    public String getParams()
    {
        return model.getParams();
    }


    /**
     * Returns the primary key of this conf node type.
     *
     * @return the primary key of this conf node type
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this conf node type.
     *
     * @return the rec ID of this conf node type
     */
    @Override
    public long getRecId()
    {
        return model.getRecId();
    }


    /**
     * Returns the type name of this conf node type.
     *
     * @return the type name of this conf node type
     */
    @Override
    public String getTypeName()
    {
        return model.getTypeName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this conf node type.
     *
     * @param companyId the company ID of this conf node type
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this conf node type.
     *
     * @param description the description of this conf node type
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the installation path of this conf node type.
     *
     * @param installationPath the installation path of this conf node type
     */
    @Override
    public void setInstallationPath(String installationPath)
    {
        model.setInstallationPath(installationPath);
    }


    /**
     * Sets the params of this conf node type.
     *
     * @param params the params of this conf node type
     */
    @Override
    public void setParams(String params)
    {
        model.setParams(params);
    }


    /**
     * Sets the primary key of this conf node type.
     *
     * @param primaryKey the primary key of this conf node type
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this conf node type.
     *
     * @param recId the rec ID of this conf node type
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    /**
     * Sets the type name of this conf node type.
     *
     * @param typeName the type name of this conf node type
     */
    @Override
    public void setTypeName(String typeName)
    {
        model.setTypeName(typeName);
    }


    @Override
    protected ConfNodeTypeWrapper wrap(ConfNodeType confNodeType)
    {
        return new ConfNodeTypeWrapper(confNodeType);
    }
}