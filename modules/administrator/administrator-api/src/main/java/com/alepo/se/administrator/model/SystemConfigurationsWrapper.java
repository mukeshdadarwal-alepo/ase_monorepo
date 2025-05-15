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
 * This class is a wrapper for {@link SystemConfigurations}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemConfigurations
 * @generated
 */
public class SystemConfigurationsWrapper extends BaseModelWrapper<SystemConfigurations>
        implements
            ModelWrapper<SystemConfigurations>,
            SystemConfigurations
{

    public SystemConfigurationsWrapper(SystemConfigurations systemConfigurations)
    {
        super(systemConfigurations);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("subSystemIndex", getSubSystemIndex());
        attributes.put("configGroup", getConfigGroup());
        attributes.put("configKey", getConfigKey());
        attributes.put("configValue", getConfigValue());
        attributes.put("valueType", getValueType());
        attributes.put("description", getDescription());
        attributes.put("listValue", getListValue());
        attributes.put("disabled", isDisabled());
        attributes.put("whoCanUpdate", getWhoCanUpdate());
        attributes.put("tags", getTags());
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
        Long subSystemIndex = (Long) attributes.get("subSystemIndex");
        if (subSystemIndex != null)
        {
            setSubSystemIndex(subSystemIndex);
        }
        String configGroup = (String) attributes.get("configGroup");
        if (configGroup != null)
        {
            setConfigGroup(configGroup);
        }
        String configKey = (String) attributes.get("configKey");
        if (configKey != null)
        {
            setConfigKey(configKey);
        }
        String configValue = (String) attributes.get("configValue");
        if (configValue != null)
        {
            setConfigValue(configValue);
        }
        String valueType = (String) attributes.get("valueType");
        if (valueType != null)
        {
            setValueType(valueType);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        String listValue = (String) attributes.get("listValue");
        if (listValue != null)
        {
            setListValue(listValue);
        }
        Boolean disabled = (Boolean) attributes.get("disabled");
        if (disabled != null)
        {
            setDisabled(disabled);
        }
        Integer whoCanUpdate = (Integer) attributes.get("whoCanUpdate");
        if (whoCanUpdate != null)
        {
            setWhoCanUpdate(whoCanUpdate);
        }
        String tags = (String) attributes.get("tags");
        if (tags != null)
        {
            setTags(tags);
        }
    }


    /**
     * Returns the company ID of this system configurations.
     *
     * @return the company ID of this system configurations
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the config group of this system configurations.
     *
     * @return the config group of this system configurations
     */
    @Override
    public String getConfigGroup()
    {
        return model.getConfigGroup();
    }


    /**
     * Returns the config key of this system configurations.
     *
     * @return the config key of this system configurations
     */
    @Override
    public String getConfigKey()
    {
        return model.getConfigKey();
    }


    /**
     * Returns the config value of this system configurations.
     *
     * @return the config value of this system configurations
     */
    @Override
    public String getConfigValue()
    {
        return model.getConfigValue();
    }


    /**
     * Returns the description of this system configurations.
     *
     * @return the description of this system configurations
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the disabled of this system configurations.
     *
     * @return the disabled of this system configurations
     */
    @Override
    public boolean getDisabled()
    {
        return model.getDisabled();
    }


    /**
     * Returns the list value of this system configurations.
     *
     * @return the list value of this system configurations
     */
    @Override
    public String getListValue()
    {
        return model.getListValue();
    }


    /**
     * Returns the primary key of this system configurations.
     *
     * @return the primary key of this system configurations
     */
    @Override
    public com.alepo.se.administrator.service.persistence.SystemConfigurationsPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the sub system index of this system configurations.
     *
     * @return the sub system index of this system configurations
     */
    @Override
    public long getSubSystemIndex()
    {
        return model.getSubSystemIndex();
    }


    /**
     * Returns the tags of this system configurations.
     *
     * @return the tags of this system configurations
     */
    @Override
    public String getTags()
    {
        return model.getTags();
    }


    /**
     * Returns the value type of this system configurations.
     *
     * @return the value type of this system configurations
     */
    @Override
    public String getValueType()
    {
        return model.getValueType();
    }


    /**
     * Returns the who can update of this system configurations.
     *
     * @return the who can update of this system configurations
     */
    @Override
    public int getWhoCanUpdate()
    {
        return model.getWhoCanUpdate();
    }


    /**
     * Returns <code>true</code> if this system configurations is disabled.
     *
     * @return <code>true</code> if this system configurations is disabled;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isDisabled()
    {
        return model.isDisabled();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this system configurations.
     *
     * @param companyId the company ID of this system configurations
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the config group of this system configurations.
     *
     * @param configGroup the config group of this system configurations
     */
    @Override
    public void setConfigGroup(String configGroup)
    {
        model.setConfigGroup(configGroup);
    }


    /**
     * Sets the config key of this system configurations.
     *
     * @param configKey the config key of this system configurations
     */
    @Override
    public void setConfigKey(String configKey)
    {
        model.setConfigKey(configKey);
    }


    /**
     * Sets the config value of this system configurations.
     *
     * @param configValue the config value of this system configurations
     */
    @Override
    public void setConfigValue(String configValue)
    {
        model.setConfigValue(configValue);
    }


    /**
     * Sets the description of this system configurations.
     *
     * @param description the description of this system configurations
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets whether this system configurations is disabled.
     *
     * @param disabled the disabled of this system configurations
     */
    @Override
    public void setDisabled(boolean disabled)
    {
        model.setDisabled(disabled);
    }


    /**
     * Sets the list value of this system configurations.
     *
     * @param listValue the list value of this system configurations
     */
    @Override
    public void setListValue(String listValue)
    {
        model.setListValue(listValue);
    }


    /**
     * Sets the primary key of this system configurations.
     *
     * @param primaryKey the primary key of this system configurations
     */
    @Override
    public void setPrimaryKey(com.alepo.se.administrator.service.persistence.SystemConfigurationsPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the sub system index of this system configurations.
     *
     * @param subSystemIndex the sub system index of this system configurations
     */
    @Override
    public void setSubSystemIndex(long subSystemIndex)
    {
        model.setSubSystemIndex(subSystemIndex);
    }


    /**
     * Sets the tags of this system configurations.
     *
     * @param tags the tags of this system configurations
     */
    @Override
    public void setTags(String tags)
    {
        model.setTags(tags);
    }


    /**
     * Sets the value type of this system configurations.
     *
     * @param valueType the value type of this system configurations
     */
    @Override
    public void setValueType(String valueType)
    {
        model.setValueType(valueType);
    }


    /**
     * Sets the who can update of this system configurations.
     *
     * @param whoCanUpdate the who can update of this system configurations
     */
    @Override
    public void setWhoCanUpdate(int whoCanUpdate)
    {
        model.setWhoCanUpdate(whoCanUpdate);
    }


    @Override
    protected SystemConfigurationsWrapper wrap(SystemConfigurations systemConfigurations)
    {
        return new SystemConfigurationsWrapper(systemConfigurations);
    }
}