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
 * This class is a wrapper for {@link LogPath}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LogPath
 * @generated
 */
public class LogPathWrapper extends BaseModelWrapper<LogPath> implements LogPath, ModelWrapper<LogPath>
{

    public LogPathWrapper(LogPath logPath)
    {
        super(logPath);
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
    }


    /**
     * Returns the company ID of this log path.
     *
     * @return the company ID of this log path
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the node type of this log path.
     *
     * @return the node type of this log path
     */
    @Override
    public long getNodeType()
    {
        return model.getNodeType();
    }


    /**
     * Returns the path of this log path.
     *
     * @return the path of this log path
     */
    @Override
    public String getPath()
    {
        return model.getPath();
    }


    /**
     * Returns the path name of this log path.
     *
     * @return the path name of this log path
     */
    @Override
    public String getPathName()
    {
        return model.getPathName();
    }


    /**
     * Returns the primary key of this log path.
     *
     * @return the primary key of this log path
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this log path.
     *
     * @return the rec ID of this log path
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
     * Sets the company ID of this log path.
     *
     * @param companyId the company ID of this log path
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the node type of this log path.
     *
     * @param nodeType the node type of this log path
     */
    @Override
    public void setNodeType(long nodeType)
    {
        model.setNodeType(nodeType);
    }


    /**
     * Sets the path of this log path.
     *
     * @param path the path of this log path
     */
    @Override
    public void setPath(String path)
    {
        model.setPath(path);
    }


    /**
     * Sets the path name of this log path.
     *
     * @param pathName the path name of this log path
     */
    @Override
    public void setPathName(String pathName)
    {
        model.setPathName(pathName);
    }


    /**
     * Sets the primary key of this log path.
     *
     * @param primaryKey the primary key of this log path
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this log path.
     *
     * @param recId the rec ID of this log path
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    @Override
    protected LogPathWrapper wrap(LogPath logPath)
    {
        return new LogPathWrapper(logPath);
    }
}