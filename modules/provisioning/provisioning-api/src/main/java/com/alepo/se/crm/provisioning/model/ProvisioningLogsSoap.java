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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.provisioning.service.http.ProvisioningLogsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ProvisioningLogsSoap implements Serializable
{

    public static ProvisioningLogsSoap toSoapModel(ProvisioningLogs model)
    {
        ProvisioningLogsSoap soapModel = new ProvisioningLogsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setProvisioningLogIndex(model.getProvisioningLogIndex());
        soapModel.setProvisioningLogIdentifier(model.getProvisioningLogIdentifier());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setCommand(model.getCommand());
        soapModel.setErrorCode(model.getErrorCode());
        soapModel.setErrorMessage(model.getErrorMessage());
        soapModel.setRetryCount(model.getRetryCount());
        soapModel.setDateOfProvisioning(model.getDateOfProvisioning());
        soapModel.setLastProvisionedDate(model.getLastProvisionedDate());
        soapModel.setCommandName(model.getCommandName());
        soapModel.setProvisioningTargetIndex(model.getProvisioningTargetIndex());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        soapModel.setProvisioningTransactionId(model.getProvisioningTransactionId());
        soapModel.setOperationName(model.getOperationName());
        soapModel.setJobName(model.getJobName());
        return soapModel;
    }


    public static ProvisioningLogsSoap[] toSoapModels(ProvisioningLogs[] models)
    {
        ProvisioningLogsSoap[] soapModels = new ProvisioningLogsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningLogsSoap[][] toSoapModels(ProvisioningLogs[][] models)
    {
        ProvisioningLogsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ProvisioningLogsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ProvisioningLogsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningLogsSoap[] toSoapModels(List<ProvisioningLogs> models)
    {
        List<ProvisioningLogsSoap> soapModels = new ArrayList<ProvisioningLogsSoap>(models.size());
        for (ProvisioningLogs model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ProvisioningLogsSoap[soapModels.size()]);
    }


    public ProvisioningLogsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _provisioningLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setProvisioningLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getProvisioningLogIndex()
    {
        return _provisioningLogIndex;
    }


    public void setProvisioningLogIndex(long provisioningLogIndex)
    {
        _provisioningLogIndex = provisioningLogIndex;
    }


    public String getProvisioningLogIdentifier()
    {
        return _provisioningLogIdentifier;
    }


    public void setProvisioningLogIdentifier(String provisioningLogIdentifier)
    {
        _provisioningLogIdentifier = provisioningLogIdentifier;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public String getCommand()
    {
        return _command;
    }


    public void setCommand(String command)
    {
        _command = command;
    }


    public int getErrorCode()
    {
        return _errorCode;
    }


    public void setErrorCode(int errorCode)
    {
        _errorCode = errorCode;
    }


    public String getErrorMessage()
    {
        return _errorMessage;
    }


    public void setErrorMessage(String errorMessage)
    {
        _errorMessage = errorMessage;
    }


    public int getRetryCount()
    {
        return _retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        _retryCount = retryCount;
    }


    public Date getDateOfProvisioning()
    {
        return _dateOfProvisioning;
    }


    public void setDateOfProvisioning(Date dateOfProvisioning)
    {
        _dateOfProvisioning = dateOfProvisioning;
    }


    public Date getLastProvisionedDate()
    {
        return _lastProvisionedDate;
    }


    public void setLastProvisionedDate(Date lastProvisionedDate)
    {
        _lastProvisionedDate = lastProvisionedDate;
    }


    public String getCommandName()
    {
        return _commandName;
    }


    public void setCommandName(String commandName)
    {
        _commandName = commandName;
    }


    public long getProvisioningTargetIndex()
    {
        return _provisioningTargetIndex;
    }


    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        _provisioningTargetIndex = provisioningTargetIndex;
    }


    public long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }


    public String getProvisioningTransactionId()
    {
        return _provisioningTransactionId;
    }


    public void setProvisioningTransactionId(String provisioningTransactionId)
    {
        _provisioningTransactionId = provisioningTransactionId;
    }


    public String getOperationName()
    {
        return _operationName;
    }


    public void setOperationName(String operationName)
    {
        _operationName = operationName;
    }


    public String getJobName()
    {
        return _jobName;
    }


    public void setJobName(String jobName)
    {
        _jobName = jobName;
    }

    private long _companyId;
    private long _provisioningLogIndex;
    private String _provisioningLogIdentifier;
    private long _userIndex;
    private String _command;
    private int _errorCode;
    private String _errorMessage;
    private int _retryCount;
    private Date _dateOfProvisioning;
    private Date _lastProvisionedDate;
    private String _commandName;
    private long _provisioningTargetIndex;
    private long _serviceTransactionIndex;
    private String _provisioningTransactionId;
    private String _operationName;
    private String _jobName;
}