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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ConfigurationNodes}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfigurationNodes
 * @generated
 */
public class ConfigurationNodesWrapper extends BaseModelWrapper<ConfigurationNodes> implements ConfigurationNodes, ModelWrapper<ConfigurationNodes>
{

    public ConfigurationNodesWrapper(ConfigurationNodes configurationNodes)
    {
        super(configurationNodes);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("nodeId", getNodeId());
        attributes.put("svnVersion", getSvnVersion());
        attributes.put("configId", getConfigId());
        attributes.put("isProcessed", getIsProcessed());
        attributes.put("updatedDate", getUpdatedDate());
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
        Long nodeId = (Long) attributes.get("nodeId");
        if (nodeId != null)
        {
            setNodeId(nodeId);
        }
        Long svnVersion = (Long) attributes.get("svnVersion");
        if (svnVersion != null)
        {
            setSvnVersion(svnVersion);
        }
        Long configId = (Long) attributes.get("configId");
        if (configId != null)
        {
            setConfigId(configId);
        }
        Integer isProcessed = (Integer) attributes.get("isProcessed");
        if (isProcessed != null)
        {
            setIsProcessed(isProcessed);
        }
        Date updatedDate = (Date) attributes.get("updatedDate");
        if (updatedDate != null)
        {
            setUpdatedDate(updatedDate);
        }
    }


    /**
     * Returns the company ID of this configuration nodes.
     *
     * @return the company ID of this configuration nodes
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the config ID of this configuration nodes.
     *
     * @return the config ID of this configuration nodes
     */
    @Override
    public long getConfigId()
    {
        return model.getConfigId();
    }


    /**
     * Returns the is processed of this configuration nodes.
     *
     * @return the is processed of this configuration nodes
     */
    @Override
    public int getIsProcessed()
    {
        return model.getIsProcessed();
    }


    /**
     * Returns the node ID of this configuration nodes.
     *
     * @return the node ID of this configuration nodes
     */
    @Override
    public long getNodeId()
    {
        return model.getNodeId();
    }


    /**
     * Returns the primary key of this configuration nodes.
     *
     * @return the primary key of this configuration nodes
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this configuration nodes.
     *
     * @return the rec ID of this configuration nodes
     */
    @Override
    public long getRecId()
    {
        return model.getRecId();
    }


    /**
     * Returns the svn version of this configuration nodes.
     *
     * @return the svn version of this configuration nodes
     */
    @Override
    public long getSvnVersion()
    {
        return model.getSvnVersion();
    }


    /**
     * Returns the updated date of this configuration nodes.
     *
     * @return the updated date of this configuration nodes
     */
    @Override
    public Date getUpdatedDate()
    {
        return model.getUpdatedDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this configuration nodes.
     *
     * @param companyId the company ID of this configuration nodes
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the config ID of this configuration nodes.
     *
     * @param configId the config ID of this configuration nodes
     */
    @Override
    public void setConfigId(long configId)
    {
        model.setConfigId(configId);
    }


    /**
     * Sets the is processed of this configuration nodes.
     *
     * @param isProcessed the is processed of this configuration nodes
     */
    @Override
    public void setIsProcessed(int isProcessed)
    {
        model.setIsProcessed(isProcessed);
    }


    /**
     * Sets the node ID of this configuration nodes.
     *
     * @param nodeId the node ID of this configuration nodes
     */
    @Override
    public void setNodeId(long nodeId)
    {
        model.setNodeId(nodeId);
    }


    /**
     * Sets the primary key of this configuration nodes.
     *
     * @param primaryKey the primary key of this configuration nodes
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this configuration nodes.
     *
     * @param recId the rec ID of this configuration nodes
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    /**
     * Sets the svn version of this configuration nodes.
     *
     * @param svnVersion the svn version of this configuration nodes
     */
    @Override
    public void setSvnVersion(long svnVersion)
    {
        model.setSvnVersion(svnVersion);
    }


    /**
     * Sets the updated date of this configuration nodes.
     *
     * @param updatedDate the updated date of this configuration nodes
     */
    @Override
    public void setUpdatedDate(Date updatedDate)
    {
        model.setUpdatedDate(updatedDate);
    }


    @Override
    protected ConfigurationNodesWrapper wrap(ConfigurationNodes configurationNodes)
    {
        return new ConfigurationNodesWrapper(configurationNodes);
    }
}