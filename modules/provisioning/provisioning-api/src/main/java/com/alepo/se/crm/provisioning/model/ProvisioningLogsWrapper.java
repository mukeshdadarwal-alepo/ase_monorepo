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
 * This class is a wrapper for {@link ProvisioningLogs}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningLogs
 * @generated
 */
public class ProvisioningLogsWrapper extends BaseModelWrapper<ProvisioningLogs> implements ModelWrapper<ProvisioningLogs>, ProvisioningLogs
{

    public ProvisioningLogsWrapper(ProvisioningLogs provisioningLogs)
    {
        super(provisioningLogs);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("provisioningLogIndex", getProvisioningLogIndex());
        attributes.put("provisioningLogIdentifier", getProvisioningLogIdentifier());
        attributes.put("userIndex", getUserIndex());
        attributes.put("command", getCommand());
        attributes.put("errorCode", getErrorCode());
        attributes.put("errorMessage", getErrorMessage());
        attributes.put("retryCount", getRetryCount());
        attributes.put("dateOfProvisioning", getDateOfProvisioning());
        attributes.put("lastProvisionedDate", getLastProvisionedDate());
        attributes.put("commandName", getCommandName());
        attributes.put("provisioningTargetIndex", getProvisioningTargetIndex());
        attributes.put("serviceTransactionIndex", getServiceTransactionIndex());
        attributes.put("provisioningTransactionId", getProvisioningTransactionId());
        attributes.put("operationName", getOperationName());
        attributes.put("jobName", getJobName());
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
        Long provisioningLogIndex = (Long) attributes.get("provisioningLogIndex");
        if (provisioningLogIndex != null)
        {
            setProvisioningLogIndex(provisioningLogIndex);
        }
        String provisioningLogIdentifier = (String) attributes.get("provisioningLogIdentifier");
        if (provisioningLogIdentifier != null)
        {
            setProvisioningLogIdentifier(provisioningLogIdentifier);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        String command = (String) attributes.get("command");
        if (command != null)
        {
            setCommand(command);
        }
        Integer errorCode = (Integer) attributes.get("errorCode");
        if (errorCode != null)
        {
            setErrorCode(errorCode);
        }
        String errorMessage = (String) attributes.get("errorMessage");
        if (errorMessage != null)
        {
            setErrorMessage(errorMessage);
        }
        Integer retryCount = (Integer) attributes.get("retryCount");
        if (retryCount != null)
        {
            setRetryCount(retryCount);
        }
        Date dateOfProvisioning = (Date) attributes.get("dateOfProvisioning");
        if (dateOfProvisioning != null)
        {
            setDateOfProvisioning(dateOfProvisioning);
        }
        Date lastProvisionedDate = (Date) attributes.get("lastProvisionedDate");
        if (lastProvisionedDate != null)
        {
            setLastProvisionedDate(lastProvisionedDate);
        }
        String commandName = (String) attributes.get("commandName");
        if (commandName != null)
        {
            setCommandName(commandName);
        }
        Long provisioningTargetIndex = (Long) attributes.get("provisioningTargetIndex");
        if (provisioningTargetIndex != null)
        {
            setProvisioningTargetIndex(provisioningTargetIndex);
        }
        Long serviceTransactionIndex = (Long) attributes.get("serviceTransactionIndex");
        if (serviceTransactionIndex != null)
        {
            setServiceTransactionIndex(serviceTransactionIndex);
        }
        String provisioningTransactionId = (String) attributes.get("provisioningTransactionId");
        if (provisioningTransactionId != null)
        {
            setProvisioningTransactionId(provisioningTransactionId);
        }
        String operationName = (String) attributes.get("operationName");
        if (operationName != null)
        {
            setOperationName(operationName);
        }
        String jobName = (String) attributes.get("jobName");
        if (jobName != null)
        {
            setJobName(jobName);
        }
    }


    /**
     * Returns the command of this provisioning logs.
     *
     * @return the command of this provisioning logs
     */
    @Override
    public String getCommand()
    {
        return model.getCommand();
    }


    /**
     * Returns the command name of this provisioning logs.
     *
     * @return the command name of this provisioning logs
     */
    @Override
    public String getCommandName()
    {
        return model.getCommandName();
    }


    /**
     * Returns the company ID of this provisioning logs.
     *
     * @return the company ID of this provisioning logs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the date of provisioning of this provisioning logs.
     *
     * @return the date of provisioning of this provisioning logs
     */
    @Override
    public Date getDateOfProvisioning()
    {
        return model.getDateOfProvisioning();
    }


    /**
     * Returns the error code of this provisioning logs.
     *
     * @return the error code of this provisioning logs
     */
    @Override
    public int getErrorCode()
    {
        return model.getErrorCode();
    }


    /**
     * Returns the error message of this provisioning logs.
     *
     * @return the error message of this provisioning logs
     */
    @Override
    public String getErrorMessage()
    {
        return model.getErrorMessage();
    }


    /**
     * Returns the job name of this provisioning logs.
     *
     * @return the job name of this provisioning logs
     */
    @Override
    public String getJobName()
    {
        return model.getJobName();
    }


    /**
     * Returns the last provisioned date of this provisioning logs.
     *
     * @return the last provisioned date of this provisioning logs
     */
    @Override
    public Date getLastProvisionedDate()
    {
        return model.getLastProvisionedDate();
    }


    /**
     * Returns the operation name of this provisioning logs.
     *
     * @return the operation name of this provisioning logs
     */
    @Override
    public String getOperationName()
    {
        return model.getOperationName();
    }


    /**
     * Returns the primary key of this provisioning logs.
     *
     * @return the primary key of this provisioning logs
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provisioning log identifier of this provisioning logs.
     *
     * @return the provisioning log identifier of this provisioning logs
     */
    @Override
    public String getProvisioningLogIdentifier()
    {
        return model.getProvisioningLogIdentifier();
    }


    /**
     * Returns the provisioning log index of this provisioning logs.
     *
     * @return the provisioning log index of this provisioning logs
     */
    @Override
    public long getProvisioningLogIndex()
    {
        return model.getProvisioningLogIndex();
    }


    /**
     * Returns the provisioning target index of this provisioning logs.
     *
     * @return the provisioning target index of this provisioning logs
     */
    @Override
    public long getProvisioningTargetIndex()
    {
        return model.getProvisioningTargetIndex();
    }


    /**
     * Returns the provisioning transaction ID of this provisioning logs.
     *
     * @return the provisioning transaction ID of this provisioning logs
     */
    @Override
    public String getProvisioningTransactionId()
    {
        return model.getProvisioningTransactionId();
    }


    /**
     * Returns the retry count of this provisioning logs.
     *
     * @return the retry count of this provisioning logs
     */
    @Override
    public int getRetryCount()
    {
        return model.getRetryCount();
    }


    /**
     * Returns the service transaction index of this provisioning logs.
     *
     * @return the service transaction index of this provisioning logs
     */
    @Override
    public long getServiceTransactionIndex()
    {
        return model.getServiceTransactionIndex();
    }


    /**
     * Returns the user index of this provisioning logs.
     *
     * @return the user index of this provisioning logs
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the command of this provisioning logs.
     *
     * @param command the command of this provisioning logs
     */
    @Override
    public void setCommand(String command)
    {
        model.setCommand(command);
    }


    /**
     * Sets the command name of this provisioning logs.
     *
     * @param commandName the command name of this provisioning logs
     */
    @Override
    public void setCommandName(String commandName)
    {
        model.setCommandName(commandName);
    }


    /**
     * Sets the company ID of this provisioning logs.
     *
     * @param companyId the company ID of this provisioning logs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the date of provisioning of this provisioning logs.
     *
     * @param dateOfProvisioning the date of provisioning of this provisioning logs
     */
    @Override
    public void setDateOfProvisioning(Date dateOfProvisioning)
    {
        model.setDateOfProvisioning(dateOfProvisioning);
    }


    /**
     * Sets the error code of this provisioning logs.
     *
     * @param errorCode the error code of this provisioning logs
     */
    @Override
    public void setErrorCode(int errorCode)
    {
        model.setErrorCode(errorCode);
    }


    /**
     * Sets the error message of this provisioning logs.
     *
     * @param errorMessage the error message of this provisioning logs
     */
    @Override
    public void setErrorMessage(String errorMessage)
    {
        model.setErrorMessage(errorMessage);
    }


    /**
     * Sets the job name of this provisioning logs.
     *
     * @param jobName the job name of this provisioning logs
     */
    @Override
    public void setJobName(String jobName)
    {
        model.setJobName(jobName);
    }


    /**
     * Sets the last provisioned date of this provisioning logs.
     *
     * @param lastProvisionedDate the last provisioned date of this provisioning logs
     */
    @Override
    public void setLastProvisionedDate(Date lastProvisionedDate)
    {
        model.setLastProvisionedDate(lastProvisionedDate);
    }


    /**
     * Sets the operation name of this provisioning logs.
     *
     * @param operationName the operation name of this provisioning logs
     */
    @Override
    public void setOperationName(String operationName)
    {
        model.setOperationName(operationName);
    }


    /**
     * Sets the primary key of this provisioning logs.
     *
     * @param primaryKey the primary key of this provisioning logs
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provisioning log identifier of this provisioning logs.
     *
     * @param provisioningLogIdentifier the provisioning log identifier of this
     *            provisioning logs
     */
    @Override
    public void setProvisioningLogIdentifier(String provisioningLogIdentifier)
    {
        model.setProvisioningLogIdentifier(provisioningLogIdentifier);
    }


    /**
     * Sets the provisioning log index of this provisioning logs.
     *
     * @param provisioningLogIndex the provisioning log index of this provisioning logs
     */
    @Override
    public void setProvisioningLogIndex(long provisioningLogIndex)
    {
        model.setProvisioningLogIndex(provisioningLogIndex);
    }


    /**
     * Sets the provisioning target index of this provisioning logs.
     *
     * @param provisioningTargetIndex the provisioning target index of this provisioning
     *            logs
     */
    @Override
    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        model.setProvisioningTargetIndex(provisioningTargetIndex);
    }


    /**
     * Sets the provisioning transaction ID of this provisioning logs.
     *
     * @param provisioningTransactionId the provisioning transaction ID of this
     *            provisioning logs
     */
    @Override
    public void setProvisioningTransactionId(String provisioningTransactionId)
    {
        model.setProvisioningTransactionId(provisioningTransactionId);
    }


    /**
     * Sets the retry count of this provisioning logs.
     *
     * @param retryCount the retry count of this provisioning logs
     */
    @Override
    public void setRetryCount(int retryCount)
    {
        model.setRetryCount(retryCount);
    }


    /**
     * Sets the service transaction index of this provisioning logs.
     *
     * @param serviceTransactionIndex the service transaction index of this provisioning
     *            logs
     */
    @Override
    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        model.setServiceTransactionIndex(serviceTransactionIndex);
    }


    /**
     * Sets the user index of this provisioning logs.
     *
     * @param userIndex the user index of this provisioning logs
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected ProvisioningLogsWrapper wrap(ProvisioningLogs provisioningLogs)
    {
        return new ProvisioningLogsWrapper(provisioningLogs);
    }
}