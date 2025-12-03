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
package com.alepo.se.crm.provisioning.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ProvisioningTargets}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargets
 * @generated
 */
public class ProvisioningTargetsWrapper extends BaseModelWrapper<ProvisioningTargets>
        implements
            ModelWrapper<ProvisioningTargets>,
            ProvisioningTargets
{

    public ProvisioningTargetsWrapper(ProvisioningTargets provisioningTargets)
    {
        super(provisioningTargets);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("provisioningTargetIndex", getProvisioningTargetIndex());
        attributes.put("provisioningTargetName", getProvisioningTargetName());
        attributes.put("provisioningTargetLabel", getProvisioningTargetLabel());
        attributes.put("targetDescription", getTargetDescription());
        attributes.put("executionOrder", getExecutionOrder());
        attributes.put("webServiceEndPoint", getWebServiceEndPoint());
        attributes.put("webServiceEndPointUser", getWebServiceEndPointUser());
        attributes.put("encryptedWebServiceEndPointPassword", getEncryptedWebServiceEndPointPassword());
        attributes.put("passwordEncryptionMethod", getPasswordEncryptionMethod());
        attributes.put("basicAuth", isBasicAuth());
        attributes.put("async", isAsync());
        attributes.put("active", isActive());
        attributes.put("dateFormat", getDateFormat());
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
        Long provisioningTargetIndex = (Long) attributes.get("provisioningTargetIndex");
        if (provisioningTargetIndex != null)
        {
            setProvisioningTargetIndex(provisioningTargetIndex);
        }
        String provisioningTargetName = (String) attributes.get("provisioningTargetName");
        if (provisioningTargetName != null)
        {
            setProvisioningTargetName(provisioningTargetName);
        }
        String provisioningTargetLabel = (String) attributes.get("provisioningTargetLabel");
        if (provisioningTargetLabel != null)
        {
            setProvisioningTargetLabel(provisioningTargetLabel);
        }
        String targetDescription = (String) attributes.get("targetDescription");
        if (targetDescription != null)
        {
            setTargetDescription(targetDescription);
        }
        Integer executionOrder = (Integer) attributes.get("executionOrder");
        if (executionOrder != null)
        {
            setExecutionOrder(executionOrder);
        }
        String webServiceEndPoint = (String) attributes.get("webServiceEndPoint");
        if (webServiceEndPoint != null)
        {
            setWebServiceEndPoint(webServiceEndPoint);
        }
        String webServiceEndPointUser = (String) attributes.get("webServiceEndPointUser");
        if (webServiceEndPointUser != null)
        {
            setWebServiceEndPointUser(webServiceEndPointUser);
        }
        String encryptedWebServiceEndPointPassword = (String) attributes.get("encryptedWebServiceEndPointPassword");
        if (encryptedWebServiceEndPointPassword != null)
        {
            setEncryptedWebServiceEndPointPassword(encryptedWebServiceEndPointPassword);
        }
        Integer passwordEncryptionMethod = (Integer) attributes.get("passwordEncryptionMethod");
        if (passwordEncryptionMethod != null)
        {
            setPasswordEncryptionMethod(passwordEncryptionMethod);
        }
        Boolean basicAuth = (Boolean) attributes.get("basicAuth");
        if (basicAuth != null)
        {
            setBasicAuth(basicAuth);
        }
        Boolean async = (Boolean) attributes.get("async");
        if (async != null)
        {
            setAsync(async);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        String dateFormat = (String) attributes.get("dateFormat");
        if (dateFormat != null)
        {
            setDateFormat(dateFormat);
        }
    }


    /**
     * Returns the active of this provisioning targets.
     *
     * @return the active of this provisioning targets
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the async of this provisioning targets.
     *
     * @return the async of this provisioning targets
     */
    @Override
    public boolean getAsync()
    {
        return model.getAsync();
    }


    /**
     * Returns the basic auth of this provisioning targets.
     *
     * @return the basic auth of this provisioning targets
     */
    @Override
    public boolean getBasicAuth()
    {
        return model.getBasicAuth();
    }


    /**
     * Returns the company ID of this provisioning targets.
     *
     * @return the company ID of this provisioning targets
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the date format of this provisioning targets.
     *
     * @return the date format of this provisioning targets
     */
    @Override
    public String getDateFormat()
    {
        return model.getDateFormat();
    }


    /**
     * Returns the encrypted web service end point password of this provisioning targets.
     *
     * @return the encrypted web service end point password of this provisioning targets
     */
    @Override
    public String getEncryptedWebServiceEndPointPassword()
    {
        return model.getEncryptedWebServiceEndPointPassword();
    }


    /**
     * Returns the execution order of this provisioning targets.
     *
     * @return the execution order of this provisioning targets
     */
    @Override
    public int getExecutionOrder()
    {
        return model.getExecutionOrder();
    }


    /**
     * Returns the password encryption method of this provisioning targets.
     *
     * @return the password encryption method of this provisioning targets
     */
    @Override
    public int getPasswordEncryptionMethod()
    {
        return model.getPasswordEncryptionMethod();
    }


    /**
     * Returns the primary key of this provisioning targets.
     *
     * @return the primary key of this provisioning targets
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provisioning target index of this provisioning targets.
     *
     * @return the provisioning target index of this provisioning targets
     */
    @Override
    public long getProvisioningTargetIndex()
    {
        return model.getProvisioningTargetIndex();
    }


    /**
     * Returns the provisioning target label of this provisioning targets.
     *
     * @return the provisioning target label of this provisioning targets
     */
    @Override
    public String getProvisioningTargetLabel()
    {
        return model.getProvisioningTargetLabel();
    }


    /**
     * Returns the provisioning target name of this provisioning targets.
     *
     * @return the provisioning target name of this provisioning targets
     */
    @Override
    public String getProvisioningTargetName()
    {
        return model.getProvisioningTargetName();
    }


    /**
     * Returns the target description of this provisioning targets.
     *
     * @return the target description of this provisioning targets
     */
    @Override
    public String getTargetDescription()
    {
        return model.getTargetDescription();
    }


    /**
     * Returns the web service end point of this provisioning targets.
     *
     * @return the web service end point of this provisioning targets
     */
    @Override
    public String getWebServiceEndPoint()
    {
        return model.getWebServiceEndPoint();
    }


    /**
     * Retrieves the password used for authenticating with the web service endpoint. This
     * method is typically used when establishing a secure connection with the web
     * service.
     *
     * @return The password as a String used for the web service endpoint
     *         authentication. @AIGeneratedComment.
     */
    @Override
    public String getWebServiceEndPointPassword()
    {
        return model.getWebServiceEndPointPassword();
    }


    /**
     * Returns the web service end point user of this provisioning targets.
     *
     * @return the web service end point user of this provisioning targets
     */
    @Override
    public String getWebServiceEndPointUser()
    {
        return model.getWebServiceEndPointUser();
    }


    /**
     * Returns <code>true</code> if this provisioning targets is active.
     *
     * @return <code>true</code> if this provisioning targets is active;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    /**
     * Returns <code>true</code> if this provisioning targets is async.
     *
     * @return <code>true</code> if this provisioning targets is async; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isAsync()
    {
        return model.isAsync();
    }


    /**
     * Returns <code>true</code> if this provisioning targets is basic auth.
     *
     * @return <code>true</code> if this provisioning targets is basic auth;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isBasicAuth()
    {
        return model.isBasicAuth();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this provisioning targets is active.
     *
     * @param active the active of this provisioning targets
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets whether this provisioning targets is async.
     *
     * @param async the async of this provisioning targets
     */
    @Override
    public void setAsync(boolean async)
    {
        model.setAsync(async);
    }


    /**
     * Sets whether this provisioning targets is basic auth.
     *
     * @param basicAuth the basic auth of this provisioning targets
     */
    @Override
    public void setBasicAuth(boolean basicAuth)
    {
        model.setBasicAuth(basicAuth);
    }


    /**
     * Sets the company ID of this provisioning targets.
     *
     * @param companyId the company ID of this provisioning targets
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the date format of this provisioning targets.
     *
     * @param dateFormat the date format of this provisioning targets
     */
    @Override
    public void setDateFormat(String dateFormat)
    {
        model.setDateFormat(dateFormat);
    }


    /**
     * Sets the encrypted web service end point password of this provisioning targets.
     *
     * @param encryptedWebServiceEndPointPassword the encrypted web service end point
     *            password of this provisioning targets
     */
    @Override
    public void setEncryptedWebServiceEndPointPassword(String encryptedWebServiceEndPointPassword)
    {
        model.setEncryptedWebServiceEndPointPassword(encryptedWebServiceEndPointPassword);
    }


    /**
     * Sets the execution order of this provisioning targets.
     *
     * @param executionOrder the execution order of this provisioning targets
     */
    @Override
    public void setExecutionOrder(int executionOrder)
    {
        model.setExecutionOrder(executionOrder);
    }


    /**
     * Sets the password encryption method of this provisioning targets.
     *
     * @param passwordEncryptionMethod the password encryption method of this provisioning
     *            targets
     */
    @Override
    public void setPasswordEncryptionMethod(int passwordEncryptionMethod)
    {
        model.setPasswordEncryptionMethod(passwordEncryptionMethod);
    }


    /**
     * Sets the primary key of this provisioning targets.
     *
     * @param primaryKey the primary key of this provisioning targets
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provisioning target index of this provisioning targets.
     *
     * @param provisioningTargetIndex the provisioning target index of this provisioning
     *            targets
     */
    @Override
    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        model.setProvisioningTargetIndex(provisioningTargetIndex);
    }


    /**
     * Sets the provisioning target label of this provisioning targets.
     *
     * @param provisioningTargetLabel the provisioning target label of this provisioning
     *            targets
     */
    @Override
    public void setProvisioningTargetLabel(String provisioningTargetLabel)
    {
        model.setProvisioningTargetLabel(provisioningTargetLabel);
    }


    /**
     * Sets the provisioning target name of this provisioning targets.
     *
     * @param provisioningTargetName the provisioning target name of this provisioning
     *            targets
     */
    @Override
    public void setProvisioningTargetName(String provisioningTargetName)
    {
        model.setProvisioningTargetName(provisioningTargetName);
    }


    /**
     * Sets the target description of this provisioning targets.
     *
     * @param targetDescription the target description of this provisioning targets
     */
    @Override
    public void setTargetDescription(String targetDescription)
    {
        model.setTargetDescription(targetDescription);
    }


    /**
     * Sets the web service end point of this provisioning targets.
     *
     * @param webServiceEndPoint the web service end point of this provisioning targets
     */
    @Override
    public void setWebServiceEndPoint(String webServiceEndPoint)
    {
        model.setWebServiceEndPoint(webServiceEndPoint);
    }


    /**
     * Sets the password for the web service endpoint authentication. This password is
     * stored securely and used during communication with the web service.
     *
     * @param password_ The password String to set for the web service
     *            endpoint. @AIGeneratedComment.
     */
    @Override
    public void setWebServiceEndPointPassword(String password_)
    {
        model.setWebServiceEndPointPassword(password_);
    }


    /**
     * Sets the web service end point user of this provisioning targets.
     *
     * @param webServiceEndPointUser the web service end point user of this provisioning
     *            targets
     */
    @Override
    public void setWebServiceEndPointUser(String webServiceEndPointUser)
    {
        model.setWebServiceEndPointUser(webServiceEndPointUser);
    }


    /**
     * Overrides the standard toString method to provide a string representation of the
     * ProvisioningTargetsImpl object. This may include important state information useful
     * for logging or debugging purposes.
     *
     * @return A string representation of the ProvisioningTargetsImpl
     *         instance. @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return model.toString();
    }


    @Override
    protected ProvisioningTargetsWrapper wrap(ProvisioningTargets provisioningTargets)
    {
        return new ProvisioningTargetsWrapper(provisioningTargets);
    }
}