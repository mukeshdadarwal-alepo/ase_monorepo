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
 * {@link com.alepo.se.crm.provisioning.service.http.ProvisioningRetryLogsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ProvisioningRetryLogsSoap implements Serializable
{

    public static ProvisioningRetryLogsSoap toSoapModel(ProvisioningRetryLogs model)
    {
        ProvisioningRetryLogsSoap soapModel = new ProvisioningRetryLogsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setProvisioningRetryLogIndex(model.getProvisioningRetryLogIndex());
        soapModel.setProvisioningLogIndex(model.getProvisioningLogIndex());
        soapModel.setCommand(model.getCommand());
        soapModel.setDateOfProvisioning(model.getDateOfProvisioning());
        soapModel.setRetriedByUser(model.getRetriedByUser());
        soapModel.setErrorMessage(model.getErrorMessage());
        soapModel.setErrorCode(model.getErrorCode());
        return soapModel;
    }


    public static ProvisioningRetryLogsSoap[] toSoapModels(ProvisioningRetryLogs[] models)
    {
        ProvisioningRetryLogsSoap[] soapModels = new ProvisioningRetryLogsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningRetryLogsSoap[][] toSoapModels(ProvisioningRetryLogs[][] models)
    {
        ProvisioningRetryLogsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ProvisioningRetryLogsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ProvisioningRetryLogsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningRetryLogsSoap[] toSoapModels(List<ProvisioningRetryLogs> models)
    {
        List<ProvisioningRetryLogsSoap> soapModels = new ArrayList<ProvisioningRetryLogsSoap>(models.size());
        for (ProvisioningRetryLogs model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ProvisioningRetryLogsSoap[soapModels.size()]);
    }


    public ProvisioningRetryLogsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _provisioningRetryLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setProvisioningRetryLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getProvisioningRetryLogIndex()
    {
        return _provisioningRetryLogIndex;
    }


    public void setProvisioningRetryLogIndex(long provisioningRetryLogIndex)
    {
        _provisioningRetryLogIndex = provisioningRetryLogIndex;
    }


    public long getProvisioningLogIndex()
    {
        return _provisioningLogIndex;
    }


    public void setProvisioningLogIndex(long provisioningLogIndex)
    {
        _provisioningLogIndex = provisioningLogIndex;
    }


    public String getCommand()
    {
        return _command;
    }


    public void setCommand(String command)
    {
        _command = command;
    }


    public Date getDateOfProvisioning()
    {
        return _dateOfProvisioning;
    }


    public void setDateOfProvisioning(Date dateOfProvisioning)
    {
        _dateOfProvisioning = dateOfProvisioning;
    }


    public long getRetriedByUser()
    {
        return _retriedByUser;
    }


    public void setRetriedByUser(long retriedByUser)
    {
        _retriedByUser = retriedByUser;
    }


    public String getErrorMessage()
    {
        return _errorMessage;
    }


    public void setErrorMessage(String errorMessage)
    {
        _errorMessage = errorMessage;
    }


    public String getErrorCode()
    {
        return _errorCode;
    }


    public void setErrorCode(String errorCode)
    {
        _errorCode = errorCode;
    }

    private long _companyId;
    private long _provisioningRetryLogIndex;
    private long _provisioningLogIndex;
    private String _command;
    private Date _dateOfProvisioning;
    private long _retriedByUser;
    private String _errorMessage;
    private String _errorCode;
}