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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Services}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Services
 * @generated
 */
public class ServicesWrapper extends BaseModelWrapper<Services> implements ModelWrapper<Services>, Services
{

    public ServicesWrapper(Services services)
    {
        super(services);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("serviceIndex", getServiceIndex());
        attributes.put("serviceName", getServiceName());
        attributes.put("description", getDescription());
        attributes.put("serviceType", getServiceType());
        attributes.put("onAddCommand", getOnAddCommand());
        attributes.put("onUpdateCommand", getOnUpdateCommand());
        attributes.put("onRemoveCommand", getOnRemoveCommand());
        attributes.put("subscriptionType", getSubscriptionType());
        attributes.put("serviceDisplayName", getServiceDisplayName());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long serviceIndex = (Long) attributes.get("serviceIndex");
        if (serviceIndex != null)
        {
            setServiceIndex(serviceIndex);
        }
        String serviceName = (String) attributes.get("serviceName");
        if (serviceName != null)
        {
            setServiceName(serviceName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer serviceType = (Integer) attributes.get("serviceType");
        if (serviceType != null)
        {
            setServiceType(serviceType);
        }
        String onAddCommand = (String) attributes.get("onAddCommand");
        if (onAddCommand != null)
        {
            setOnAddCommand(onAddCommand);
        }
        String onUpdateCommand = (String) attributes.get("onUpdateCommand");
        if (onUpdateCommand != null)
        {
            setOnUpdateCommand(onUpdateCommand);
        }
        String onRemoveCommand = (String) attributes.get("onRemoveCommand");
        if (onRemoveCommand != null)
        {
            setOnRemoveCommand(onRemoveCommand);
        }
        String subscriptionType = (String) attributes.get("subscriptionType");
        if (subscriptionType != null)
        {
            setSubscriptionType(subscriptionType);
        }
        String serviceDisplayName = (String) attributes.get("serviceDisplayName");
        if (serviceDisplayName != null)
        {
            setServiceDisplayName(serviceDisplayName);
        }
    }


    /**
     * Fetches the service type value of given service type.
     *
     * @return
     * @throws SystemException
     */
    @Override
    public com.liferay.portal.kernel.json.JSONObject fetchServiceTypeValue()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchServiceTypeValue();
    }


    @Override
    public String getAddCommmandByTarget(String targetSystem)
    {
        return model.getAddCommmandByTarget(targetSystem);
    }


    /**
     * Returns the description of this services.
     *
     * @return the description of this services
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the on add command of this services.
     *
     * @return the on add command of this services
     */
    @Override
    public String getOnAddCommand()
    {
        return model.getOnAddCommand();
    }


    /**
     * Returns the on remove command of this services.
     *
     * @return the on remove command of this services
     */
    @Override
    public String getOnRemoveCommand()
    {
        return model.getOnRemoveCommand();
    }


    /**
     * Returns the on update command of this services.
     *
     * @return the on update command of this services
     */
    @Override
    public String getOnUpdateCommand()
    {
        return model.getOnUpdateCommand();
    }


    /**
     * Returns the primary key of this services.
     *
     * @return the primary key of this services
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public String getRemoveCommmandByTarget(String targetSystem)
    {
        return model.getRemoveCommmandByTarget(targetSystem);
    }


    /**
     * Returns the service display name of this services.
     *
     * @return the service display name of this services
     */
    @Override
    public String getServiceDisplayName()
    {
        return model.getServiceDisplayName();
    }


    /**
     * Returns the service index of this services.
     *
     * @return the service index of this services
     */
    @Override
    public long getServiceIndex()
    {
        return model.getServiceIndex();
    }


    /**
     * Returns the service name of this services.
     *
     * @return the service name of this services
     */
    @Override
    public String getServiceName()
    {
        return model.getServiceName();
    }


    /**
     * Returns the service type of this services.
     *
     * @return the service type of this services
     */
    @Override
    public int getServiceType()
    {
        return model.getServiceType();
    }


    /**
     * Returns the subscription type of this services.
     *
     * @return the subscription type of this services
     */
    @Override
    public String getSubscriptionType()
    {
        return model.getSubscriptionType();
    }


    @Override
    public String getUpdateCommmandByTarget(String targetSystem)
    {
        return model.getUpdateCommmandByTarget(targetSystem);
    }


    @Override
    public boolean isExternalActivationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isExternalActivationRequired();
    }


    @Override
    public boolean isExternalCancellationRequired()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isExternalCancellationRequired();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the description of this services.
     *
     * @param description the description of this services
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the on add command of this services.
     *
     * @param onAddCommand the on add command of this services
     */
    @Override
    public void setOnAddCommand(String onAddCommand)
    {
        model.setOnAddCommand(onAddCommand);
    }


    /**
     * Sets the on remove command of this services.
     *
     * @param onRemoveCommand the on remove command of this services
     */
    @Override
    public void setOnRemoveCommand(String onRemoveCommand)
    {
        model.setOnRemoveCommand(onRemoveCommand);
    }


    /**
     * Sets the on update command of this services.
     *
     * @param onUpdateCommand the on update command of this services
     */
    @Override
    public void setOnUpdateCommand(String onUpdateCommand)
    {
        model.setOnUpdateCommand(onUpdateCommand);
    }


    /**
     * Sets the primary key of this services.
     *
     * @param primaryKey the primary key of this services
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the service display name of this services.
     *
     * @param serviceDisplayName the service display name of this services
     */
    @Override
    public void setServiceDisplayName(String serviceDisplayName)
    {
        model.setServiceDisplayName(serviceDisplayName);
    }


    /**
     * Sets the service index of this services.
     *
     * @param serviceIndex the service index of this services
     */
    @Override
    public void setServiceIndex(long serviceIndex)
    {
        model.setServiceIndex(serviceIndex);
    }


    /**
     * Sets the service name of this services.
     *
     * @param serviceName the service name of this services
     */
    @Override
    public void setServiceName(String serviceName)
    {
        model.setServiceName(serviceName);
    }


    /**
     * Sets the service type of this services.
     *
     * @param serviceType the service type of this services
     */
    @Override
    public void setServiceType(int serviceType)
    {
        model.setServiceType(serviceType);
    }


    /**
     * Sets the subscription type of this services.
     *
     * @param subscriptionType the subscription type of this services
     */
    @Override
    public void setSubscriptionType(String subscriptionType)
    {
        model.setSubscriptionType(subscriptionType);
    }


    @Override
    protected ServicesWrapper wrap(Services services)
    {
        return new ServicesWrapper(services);
    }
}