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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.provisioning.service.http.ProvisioningTargetsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ProvisioningTargetsSoap implements Serializable
{

    public static ProvisioningTargetsSoap toSoapModel(ProvisioningTargets model)
    {
        ProvisioningTargetsSoap soapModel = new ProvisioningTargetsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setProvisioningTargetIndex(model.getProvisioningTargetIndex());
        soapModel.setProvisioningTargetName(model.getProvisioningTargetName());
        soapModel.setProvisioningTargetLabel(model.getProvisioningTargetLabel());
        soapModel.setTargetDescription(model.getTargetDescription());
        soapModel.setExecutionOrder(model.getExecutionOrder());
        soapModel.setWebServiceEndPoint(model.getWebServiceEndPoint());
        soapModel.setWebServiceEndPointUser(model.getWebServiceEndPointUser());
        soapModel.setEncryptedWebServiceEndPointPassword(model.getEncryptedWebServiceEndPointPassword());
        soapModel.setPasswordEncryptionMethod(model.getPasswordEncryptionMethod());
        soapModel.setBasicAuth(model.isBasicAuth());
        soapModel.setAsync(model.isAsync());
        soapModel.setActive(model.isActive());
        soapModel.setDateFormat(model.getDateFormat());
        return soapModel;
    }


    public static ProvisioningTargetsSoap[] toSoapModels(ProvisioningTargets[] models)
    {
        ProvisioningTargetsSoap[] soapModels = new ProvisioningTargetsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningTargetsSoap[][] toSoapModels(ProvisioningTargets[][] models)
    {
        ProvisioningTargetsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ProvisioningTargetsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ProvisioningTargetsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningTargetsSoap[] toSoapModels(List<ProvisioningTargets> models)
    {
        List<ProvisioningTargetsSoap> soapModels = new ArrayList<ProvisioningTargetsSoap>(models.size());
        for (ProvisioningTargets model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ProvisioningTargetsSoap[soapModels.size()]);
    }


    public ProvisioningTargetsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _provisioningTargetIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setProvisioningTargetIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getProvisioningTargetIndex()
    {
        return _provisioningTargetIndex;
    }


    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        _provisioningTargetIndex = provisioningTargetIndex;
    }


    public String getProvisioningTargetName()
    {
        return _provisioningTargetName;
    }


    public void setProvisioningTargetName(String provisioningTargetName)
    {
        _provisioningTargetName = provisioningTargetName;
    }


    public String getProvisioningTargetLabel()
    {
        return _provisioningTargetLabel;
    }


    public void setProvisioningTargetLabel(String provisioningTargetLabel)
    {
        _provisioningTargetLabel = provisioningTargetLabel;
    }


    public String getTargetDescription()
    {
        return _targetDescription;
    }


    public void setTargetDescription(String targetDescription)
    {
        _targetDescription = targetDescription;
    }


    public int getExecutionOrder()
    {
        return _executionOrder;
    }


    public void setExecutionOrder(int executionOrder)
    {
        _executionOrder = executionOrder;
    }


    public String getWebServiceEndPoint()
    {
        return _webServiceEndPoint;
    }


    public void setWebServiceEndPoint(String webServiceEndPoint)
    {
        _webServiceEndPoint = webServiceEndPoint;
    }


    public String getWebServiceEndPointUser()
    {
        return _webServiceEndPointUser;
    }


    public void setWebServiceEndPointUser(String webServiceEndPointUser)
    {
        _webServiceEndPointUser = webServiceEndPointUser;
    }


    public String getEncryptedWebServiceEndPointPassword()
    {
        return _encryptedWebServiceEndPointPassword;
    }


    public void setEncryptedWebServiceEndPointPassword(String encryptedWebServiceEndPointPassword)
    {
        _encryptedWebServiceEndPointPassword = encryptedWebServiceEndPointPassword;
    }


    public int getPasswordEncryptionMethod()
    {
        return _passwordEncryptionMethod;
    }


    public void setPasswordEncryptionMethod(int passwordEncryptionMethod)
    {
        _passwordEncryptionMethod = passwordEncryptionMethod;
    }


    public boolean getBasicAuth()
    {
        return _basicAuth;
    }


    public boolean isBasicAuth()
    {
        return _basicAuth;
    }


    public void setBasicAuth(boolean basicAuth)
    {
        _basicAuth = basicAuth;
    }


    public boolean getAsync()
    {
        return _async;
    }


    public boolean isAsync()
    {
        return _async;
    }


    public void setAsync(boolean async)
    {
        _async = async;
    }


    public boolean getActive()
    {
        return _active;
    }


    public boolean isActive()
    {
        return _active;
    }


    public void setActive(boolean active)
    {
        _active = active;
    }


    public String getDateFormat()
    {
        return _dateFormat;
    }


    public void setDateFormat(String dateFormat)
    {
        _dateFormat = dateFormat;
    }

    private long _companyId;
    private long _provisioningTargetIndex;
    private String _provisioningTargetName;
    private String _provisioningTargetLabel;
    private String _targetDescription;
    private int _executionOrder;
    private String _webServiceEndPoint;
    private String _webServiceEndPointUser;
    private String _encryptedWebServiceEndPointPassword;
    private int _passwordEncryptionMethod;
    private boolean _basicAuth;
    private boolean _async;
    private boolean _active;
    private String _dateFormat;
}