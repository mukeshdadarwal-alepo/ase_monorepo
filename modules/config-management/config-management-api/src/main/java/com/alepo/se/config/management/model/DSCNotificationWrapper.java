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
 * This class is a wrapper for {@link DSCNotification}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DSCNotification
 * @generated
 */
public class DSCNotificationWrapper extends BaseModelWrapper<DSCNotification> implements DSCNotification, ModelWrapper<DSCNotification>
{

    public DSCNotificationWrapper(DSCNotification dscNotification)
    {
        super(dscNotification);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recId", getRecId());
        attributes.put("configurationId", getConfigurationId());
        attributes.put("nodeId", getNodeId());
        attributes.put("notifyPort", getNotifyPort());
        attributes.put("modifiedData", getModifiedData());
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
        Long configurationId = (Long) attributes.get("configurationId");
        if (configurationId != null)
        {
            setConfigurationId(configurationId);
        }
        Long nodeId = (Long) attributes.get("nodeId");
        if (nodeId != null)
        {
            setNodeId(nodeId);
        }
        String notifyPort = (String) attributes.get("notifyPort");
        if (notifyPort != null)
        {
            setNotifyPort(notifyPort);
        }
        String modifiedData = (String) attributes.get("modifiedData");
        if (modifiedData != null)
        {
            setModifiedData(modifiedData);
        }
    }


    /**
     * Returns the company ID of this dsc notification.
     *
     * @return the company ID of this dsc notification
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the configuration ID of this dsc notification.
     *
     * @return the configuration ID of this dsc notification
     */
    @Override
    public long getConfigurationId()
    {
        return model.getConfigurationId();
    }


    /**
     * Returns the modified data of this dsc notification.
     *
     * @return the modified data of this dsc notification
     */
    @Override
    public String getModifiedData()
    {
        return model.getModifiedData();
    }


    /**
     * Returns the node ID of this dsc notification.
     *
     * @return the node ID of this dsc notification
     */
    @Override
    public long getNodeId()
    {
        return model.getNodeId();
    }


    /**
     * Returns the notify port of this dsc notification.
     *
     * @return the notify port of this dsc notification
     */
    @Override
    public String getNotifyPort()
    {
        return model.getNotifyPort();
    }


    /**
     * Returns the primary key of this dsc notification.
     *
     * @return the primary key of this dsc notification
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rec ID of this dsc notification.
     *
     * @return the rec ID of this dsc notification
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
     * Sets the company ID of this dsc notification.
     *
     * @param companyId the company ID of this dsc notification
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the configuration ID of this dsc notification.
     *
     * @param configurationId the configuration ID of this dsc notification
     */
    @Override
    public void setConfigurationId(long configurationId)
    {
        model.setConfigurationId(configurationId);
    }


    /**
     * Sets the modified data of this dsc notification.
     *
     * @param modifiedData the modified data of this dsc notification
     */
    @Override
    public void setModifiedData(String modifiedData)
    {
        model.setModifiedData(modifiedData);
    }


    /**
     * Sets the node ID of this dsc notification.
     *
     * @param nodeId the node ID of this dsc notification
     */
    @Override
    public void setNodeId(long nodeId)
    {
        model.setNodeId(nodeId);
    }


    /**
     * Sets the notify port of this dsc notification.
     *
     * @param notifyPort the notify port of this dsc notification
     */
    @Override
    public void setNotifyPort(String notifyPort)
    {
        model.setNotifyPort(notifyPort);
    }


    /**
     * Sets the primary key of this dsc notification.
     *
     * @param primaryKey the primary key of this dsc notification
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rec ID of this dsc notification.
     *
     * @param recId the rec ID of this dsc notification
     */
    @Override
    public void setRecId(long recId)
    {
        model.setRecId(recId);
    }


    @Override
    protected DSCNotificationWrapper wrap(DSCNotification dscNotification)
    {
        return new DSCNotificationWrapper(dscNotification);
    }
}