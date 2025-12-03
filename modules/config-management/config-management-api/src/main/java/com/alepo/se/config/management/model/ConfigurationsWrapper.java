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
 * This class is a wrapper for {@link Configurations}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Configurations
 * @generated
 */
public class ConfigurationsWrapper extends BaseModelWrapper<Configurations> implements Configurations, ModelWrapper<Configurations>
{

    public ConfigurationsWrapper(Configurations configurations)
    {
        super(configurations);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("configId", getConfigId());
        attributes.put("updatingHost", getUpdatingHost());
        attributes.put("operationIds", getOperationIds());
        attributes.put("confPathId", getConfPathId());
        attributes.put("configurationFile", getConfigurationFile());
        attributes.put("dateAdded", getDateAdded());
        attributes.put("configType", getConfigType());
        attributes.put("clusterOperation", getClusterOperation());
        attributes.put("nodeTypeId", getNodeTypeId());
        attributes.put("updatingUser", getUpdatingUser());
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
        Long configId = (Long) attributes.get("configId");
        if (configId != null)
        {
            setConfigId(configId);
        }
        String updatingHost = (String) attributes.get("updatingHost");
        if (updatingHost != null)
        {
            setUpdatingHost(updatingHost);
        }
        String operationIds = (String) attributes.get("operationIds");
        if (operationIds != null)
        {
            setOperationIds(operationIds);
        }
        Long confPathId = (Long) attributes.get("confPathId");
        if (confPathId != null)
        {
            setConfPathId(confPathId);
        }
        String configurationFile = (String) attributes.get("configurationFile");
        if (configurationFile != null)
        {
            setConfigurationFile(configurationFile);
        }
        Date dateAdded = (Date) attributes.get("dateAdded");
        if (dateAdded != null)
        {
            setDateAdded(dateAdded);
        }
        String configType = (String) attributes.get("configType");
        if (configType != null)
        {
            setConfigType(configType);
        }
        Integer clusterOperation = (Integer) attributes.get("clusterOperation");
        if (clusterOperation != null)
        {
            setClusterOperation(clusterOperation);
        }
        Long nodeTypeId = (Long) attributes.get("nodeTypeId");
        if (nodeTypeId != null)
        {
            setNodeTypeId(nodeTypeId);
        }
        String updatingUser = (String) attributes.get("updatingUser");
        if (updatingUser != null)
        {
            setUpdatingUser(updatingUser);
        }
    }


    /**
     * Returns the cluster operation of this configurations.
     *
     * @return the cluster operation of this configurations
     */
    @Override
    public int getClusterOperation()
    {
        return model.getClusterOperation();
    }


    /**
     * Returns the company ID of this configurations.
     *
     * @return the company ID of this configurations
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the config ID of this configurations.
     *
     * @return the config ID of this configurations
     */
    @Override
    public long getConfigId()
    {
        return model.getConfigId();
    }


    /**
     * Returns the config type of this configurations.
     *
     * @return the config type of this configurations
     */
    @Override
    public String getConfigType()
    {
        return model.getConfigType();
    }


    /**
     * Returns the configuration file of this configurations.
     *
     * @return the configuration file of this configurations
     */
    @Override
    public String getConfigurationFile()
    {
        return model.getConfigurationFile();
    }


    /**
     * Returns the conf path ID of this configurations.
     *
     * @return the conf path ID of this configurations
     */
    @Override
    public long getConfPathId()
    {
        return model.getConfPathId();
    }


    /**
     * Returns the date added of this configurations.
     *
     * @return the date added of this configurations
     */
    @Override
    public Date getDateAdded()
    {
        return model.getDateAdded();
    }


    /**
     * Returns the node type ID of this configurations.
     *
     * @return the node type ID of this configurations
     */
    @Override
    public long getNodeTypeId()
    {
        return model.getNodeTypeId();
    }


    /**
     * Returns the operation IDs of this configurations.
     *
     * @return the operation IDs of this configurations
     */
    @Override
    public String getOperationIds()
    {
        return model.getOperationIds();
    }


    /**
     * Returns the primary key of this configurations.
     *
     * @return the primary key of this configurations
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the updating host of this configurations.
     *
     * @return the updating host of this configurations
     */
    @Override
    public String getUpdatingHost()
    {
        return model.getUpdatingHost();
    }


    /**
     * Returns the updating user of this configurations.
     *
     * @return the updating user of this configurations
     */
    @Override
    public String getUpdatingUser()
    {
        return model.getUpdatingUser();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the cluster operation of this configurations.
     *
     * @param clusterOperation the cluster operation of this configurations
     */
    @Override
    public void setClusterOperation(int clusterOperation)
    {
        model.setClusterOperation(clusterOperation);
    }


    /**
     * Sets the company ID of this configurations.
     *
     * @param companyId the company ID of this configurations
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the config ID of this configurations.
     *
     * @param configId the config ID of this configurations
     */
    @Override
    public void setConfigId(long configId)
    {
        model.setConfigId(configId);
    }


    /**
     * Sets the config type of this configurations.
     *
     * @param configType the config type of this configurations
     */
    @Override
    public void setConfigType(String configType)
    {
        model.setConfigType(configType);
    }


    /**
     * Sets the configuration file of this configurations.
     *
     * @param configurationFile the configuration file of this configurations
     */
    @Override
    public void setConfigurationFile(String configurationFile)
    {
        model.setConfigurationFile(configurationFile);
    }


    /**
     * Sets the conf path ID of this configurations.
     *
     * @param confPathId the conf path ID of this configurations
     */
    @Override
    public void setConfPathId(long confPathId)
    {
        model.setConfPathId(confPathId);
    }


    /**
     * Sets the date added of this configurations.
     *
     * @param dateAdded the date added of this configurations
     */
    @Override
    public void setDateAdded(Date dateAdded)
    {
        model.setDateAdded(dateAdded);
    }


    /**
     * Sets the node type ID of this configurations.
     *
     * @param nodeTypeId the node type ID of this configurations
     */
    @Override
    public void setNodeTypeId(long nodeTypeId)
    {
        model.setNodeTypeId(nodeTypeId);
    }


    /**
     * Sets the operation IDs of this configurations.
     *
     * @param operationIds the operation IDs of this configurations
     */
    @Override
    public void setOperationIds(String operationIds)
    {
        model.setOperationIds(operationIds);
    }


    /**
     * Sets the primary key of this configurations.
     *
     * @param primaryKey the primary key of this configurations
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the updating host of this configurations.
     *
     * @param updatingHost the updating host of this configurations
     */
    @Override
    public void setUpdatingHost(String updatingHost)
    {
        model.setUpdatingHost(updatingHost);
    }


    /**
     * Sets the updating user of this configurations.
     *
     * @param updatingUser the updating user of this configurations
     */
    @Override
    public void setUpdatingUser(String updatingUser)
    {
        model.setUpdatingUser(updatingUser);
    }


    @Override
    protected ConfigurationsWrapper wrap(Configurations configurations)
    {
        return new ConfigurationsWrapper(configurations);
    }
}