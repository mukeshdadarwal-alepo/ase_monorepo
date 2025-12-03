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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ProvisioningRetryLogs}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningRetryLogs
 * @generated
 */
public class ProvisioningRetryLogsWrapper extends BaseModelWrapper<ProvisioningRetryLogs>
        implements
            ModelWrapper<ProvisioningRetryLogs>,
            ProvisioningRetryLogs
{

    public ProvisioningRetryLogsWrapper(ProvisioningRetryLogs provisioningRetryLogs)
    {
        super(provisioningRetryLogs);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("provisioningRetryLogIndex", getProvisioningRetryLogIndex());
        attributes.put("provisioningLogIndex", getProvisioningLogIndex());
        attributes.put("command", getCommand());
        attributes.put("dateOfProvisioning", getDateOfProvisioning());
        attributes.put("retriedByUser", getRetriedByUser());
        attributes.put("errorMessage", getErrorMessage());
        attributes.put("errorCode", getErrorCode());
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
        Long provisioningRetryLogIndex = (Long) attributes.get("provisioningRetryLogIndex");
        if (provisioningRetryLogIndex != null)
        {
            setProvisioningRetryLogIndex(provisioningRetryLogIndex);
        }
        Long provisioningLogIndex = (Long) attributes.get("provisioningLogIndex");
        if (provisioningLogIndex != null)
        {
            setProvisioningLogIndex(provisioningLogIndex);
        }
        String command = (String) attributes.get("command");
        if (command != null)
        {
            setCommand(command);
        }
        Date dateOfProvisioning = (Date) attributes.get("dateOfProvisioning");
        if (dateOfProvisioning != null)
        {
            setDateOfProvisioning(dateOfProvisioning);
        }
        Long retriedByUser = (Long) attributes.get("retriedByUser");
        if (retriedByUser != null)
        {
            setRetriedByUser(retriedByUser);
        }
        String errorMessage = (String) attributes.get("errorMessage");
        if (errorMessage != null)
        {
            setErrorMessage(errorMessage);
        }
        String errorCode = (String) attributes.get("errorCode");
        if (errorCode != null)
        {
            setErrorCode(errorCode);
        }
    }


    /**
     * Returns the command of this provisioning retry logs.
     *
     * @return the command of this provisioning retry logs
     */
    @Override
    public String getCommand()
    {
        return model.getCommand();
    }


    /**
     * Returns the company ID of this provisioning retry logs.
     *
     * @return the company ID of this provisioning retry logs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the date of provisioning of this provisioning retry logs.
     *
     * @return the date of provisioning of this provisioning retry logs
     */
    @Override
    public Date getDateOfProvisioning()
    {
        return model.getDateOfProvisioning();
    }


    /**
     * Returns the error code of this provisioning retry logs.
     *
     * @return the error code of this provisioning retry logs
     */
    @Override
    public String getErrorCode()
    {
        return model.getErrorCode();
    }


    /**
     * Returns the error message of this provisioning retry logs.
     *
     * @return the error message of this provisioning retry logs
     */
    @Override
    public String getErrorMessage()
    {
        return model.getErrorMessage();
    }


    /**
     * Returns the primary key of this provisioning retry logs.
     *
     * @return the primary key of this provisioning retry logs
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provisioning log index of this provisioning retry logs.
     *
     * @return the provisioning log index of this provisioning retry logs
     */
    @Override
    public long getProvisioningLogIndex()
    {
        return model.getProvisioningLogIndex();
    }


    /**
     * Returns the provisioning retry log index of this provisioning retry logs.
     *
     * @return the provisioning retry log index of this provisioning retry logs
     */
    @Override
    public long getProvisioningRetryLogIndex()
    {
        return model.getProvisioningRetryLogIndex();
    }


    /**
     * Returns the retried by user of this provisioning retry logs.
     *
     * @return the retried by user of this provisioning retry logs
     */
    @Override
    public long getRetriedByUser()
    {
        return model.getRetriedByUser();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the command of this provisioning retry logs.
     *
     * @param command the command of this provisioning retry logs
     */
    @Override
    public void setCommand(String command)
    {
        model.setCommand(command);
    }


    /**
     * Sets the company ID of this provisioning retry logs.
     *
     * @param companyId the company ID of this provisioning retry logs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the date of provisioning of this provisioning retry logs.
     *
     * @param dateOfProvisioning the date of provisioning of this provisioning retry logs
     */
    @Override
    public void setDateOfProvisioning(Date dateOfProvisioning)
    {
        model.setDateOfProvisioning(dateOfProvisioning);
    }


    /**
     * Sets the error code of this provisioning retry logs.
     *
     * @param errorCode the error code of this provisioning retry logs
     */
    @Override
    public void setErrorCode(String errorCode)
    {
        model.setErrorCode(errorCode);
    }


    /**
     * Sets the error message of this provisioning retry logs.
     *
     * @param errorMessage the error message of this provisioning retry logs
     */
    @Override
    public void setErrorMessage(String errorMessage)
    {
        model.setErrorMessage(errorMessage);
    }


    /**
     * Sets the primary key of this provisioning retry logs.
     *
     * @param primaryKey the primary key of this provisioning retry logs
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provisioning log index of this provisioning retry logs.
     *
     * @param provisioningLogIndex the provisioning log index of this provisioning retry
     *            logs
     */
    @Override
    public void setProvisioningLogIndex(long provisioningLogIndex)
    {
        model.setProvisioningLogIndex(provisioningLogIndex);
    }


    /**
     * Sets the provisioning retry log index of this provisioning retry logs.
     *
     * @param provisioningRetryLogIndex the provisioning retry log index of this
     *            provisioning retry logs
     */
    @Override
    public void setProvisioningRetryLogIndex(long provisioningRetryLogIndex)
    {
        model.setProvisioningRetryLogIndex(provisioningRetryLogIndex);
    }


    /**
     * Sets the retried by user of this provisioning retry logs.
     *
     * @param retriedByUser the retried by user of this provisioning retry logs
     */
    @Override
    public void setRetriedByUser(long retriedByUser)
    {
        model.setRetriedByUser(retriedByUser);
    }


    @Override
    protected ProvisioningRetryLogsWrapper wrap(ProvisioningRetryLogs provisioningRetryLogs)
    {
        return new ProvisioningRetryLogsWrapper(provisioningRetryLogs);
    }
}