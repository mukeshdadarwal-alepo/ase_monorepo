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
 * This class is a wrapper for {@link ConfFilePath}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfFilePath
 * @generated
 */
public class ConfFilePathWrapper extends BaseModelWrapper<ConfFilePath> implements ConfFilePath, ModelWrapper<ConfFilePath>
{

    public ConfFilePathWrapper(ConfFilePath confFilePath)
    {
        super(confFilePath);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("nodeType", getNodeType());
        attributes.put("pathName", getPathName());
        attributes.put("path", getPath());
        attributes.put("isGlobal", getIsGlobal());
        attributes.put("operationIds", getOperationIds());
        attributes.put("isHidden", getIsHidden());
        attributes.put("isSpecial", getIsSpecial());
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
        Long nodeType = (Long) attributes.get("nodeType");
        if (nodeType != null)
        {
            setNodeType(nodeType);
        }
        String pathName = (String) attributes.get("pathName");
        if (pathName != null)
        {
            setPathName(pathName);
        }
        String path = (String) attributes.get("path");
        if (path != null)
        {
            setPath(path);
        }
        Integer isGlobal = (Integer) attributes.get("isGlobal");
        if (isGlobal != null)
        {
            setIsGlobal(isGlobal);
        }
        String operationIds = (String) attributes.get("operationIds");
        if (operationIds != null)
        {
            setOperationIds(operationIds);
        }
        Integer isHidden = (Integer) attributes.get("isHidden");
        if (isHidden != null)
        {
            setIsHidden(isHidden);
        }
        Integer isSpecial = (Integer) attributes.get("isSpecial");
        if (isSpecial != null)
        {
            setIsSpecial(isSpecial);
        }
    }


    /**
     * Returns the company ID of this conf file path.
     *
     * @return the company ID of this conf file path
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the is global of this conf file path.
     *
     * @return the is global of this conf file path
     */
    @Override
    public int getIsGlobal()
    {
        return model.getIsGlobal();
    }


    /**
     * Returns the is hidden of this conf file path.
     *
     * @return the is hidden of this conf file path
     */
    @Override
    public int getIsHidden()
    {
        return model.getIsHidden();
    }


    /**
     * Returns the is special of this conf file path.
     *
     * @return the is special of this conf file path
     */
    @Override
    public int getIsSpecial()
    {
        return model.getIsSpecial();
    }


    /**
     * Returns the node type of this conf file path.
     *
     * @return the node type of this conf file path
     */
    @Override
    public long getNodeType()
    {
        return model.getNodeType();
    }


    /**
     * Returns the operation IDs of this conf file path.
     *
     * @return the operation IDs of this conf file path
     */
    @Override
    public String getOperationIds()
    {
        return model.getOperationIds();
    }


    /**
     * Returns the path of this conf file path.
     *
     * @return the path of this conf file path
     */
    @Override
    public String getPath()
    {
        return model.getPath();
    }


    /**
     * Returns the path name of this conf file path.
     *
     * @return the path name of this conf file path
     */
    @Override
    public String getPathName()
    {
        return model.getPathName();
    }


    /**
     * Returns the primary key of this conf file path.
     *
     * @return the primary key of this conf file path
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this conf file path.
     *
     * @return the rec ID of this conf file path
     */
    @Override
    public long getRecId()
    {
        return model.getRecId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this conf file path.
     *
     * @param companyId the company ID of this conf file path
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the is global of this conf file path.
     *
     * @param isGlobal the is global of this conf file path
     */
    @Override
    public void setIsGlobal(int isGlobal)
    {
        model.setIsGlobal(isGlobal);
    }


    /**
     * Sets the is hidden of this conf file path.
     *
     * @param isHidden the is hidden of this conf file path
     */
    @Override
    public void setIsHidden(int isHidden)
    {
        model.setIsHidden(isHidden);
    }


    /**
     * Sets the is special of this conf file path.
     *
     * @param isSpecial the is special of this conf file path
     */
    @Override
    public void setIsSpecial(int isSpecial)
    {
        model.setIsSpecial(isSpecial);
    }


    /**
     * Sets the node type of this conf file path.
     *
     * @param nodeType the node type of this conf file path
     */
    @Override
    public void setNodeType(long nodeType)
    {
        model.setNodeType(nodeType);
    }


    /**
     * Sets the operation IDs of this conf file path.
     *
     * @param operationIds the operation IDs of this conf file path
     */
    @Override
    public void setOperationIds(String operationIds)
    {
        model.setOperationIds(operationIds);
    }


    /**
     * Sets the path of this conf file path.
     *
     * @param path the path of this conf file path
     */
    @Override
    public void setPath(String path)
    {
        model.setPath(path);
    }


    /**
     * Sets the path name of this conf file path.
     *
     * @param pathName the path name of this conf file path
     */
    @Override
    public void setPathName(String pathName)
    {
        model.setPathName(pathName);
    }


    /**
     * Sets the primary key of this conf file path.
     *
     * @param primaryKey the primary key of this conf file path
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this conf file path.
     *
     * @param recId the rec ID of this conf file path
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    @Override
    protected ConfFilePathWrapper wrap(ConfFilePath confFilePath)
    {
        return new ConfFilePathWrapper(confFilePath);
    }
}