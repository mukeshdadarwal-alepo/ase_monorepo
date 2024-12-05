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
 * {@link com.alepo.se.crm.provisioning.service.http.ProvisioningTargetParametersServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ProvisioningTargetParametersSoap implements Serializable
{

    public static ProvisioningTargetParametersSoap toSoapModel(ProvisioningTargetParameters model)
    {
        ProvisioningTargetParametersSoap soapModel = new ProvisioningTargetParametersSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTargetParameterIndex(model.getTargetParameterIndex());
        soapModel.setTargetParameterName(model.getTargetParameterName());
        soapModel.setProvisioningTargetIndex(model.getProvisioningTargetIndex());
        soapModel.setParameterDescription(model.getParameterDescription());
        return soapModel;
    }


    public static ProvisioningTargetParametersSoap[] toSoapModels(ProvisioningTargetParameters[] models)
    {
        ProvisioningTargetParametersSoap[] soapModels = new ProvisioningTargetParametersSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningTargetParametersSoap[][] toSoapModels(ProvisioningTargetParameters[][] models)
    {
        ProvisioningTargetParametersSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ProvisioningTargetParametersSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ProvisioningTargetParametersSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningTargetParametersSoap[] toSoapModels(List<ProvisioningTargetParameters> models)
    {
        List<ProvisioningTargetParametersSoap> soapModels = new ArrayList<ProvisioningTargetParametersSoap>(models.size());
        for (ProvisioningTargetParameters model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ProvisioningTargetParametersSoap[soapModels.size()]);
    }


    public ProvisioningTargetParametersSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _targetParameterIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTargetParameterIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTargetParameterIndex()
    {
        return _targetParameterIndex;
    }


    public void setTargetParameterIndex(long targetParameterIndex)
    {
        _targetParameterIndex = targetParameterIndex;
    }


    public String getTargetParameterName()
    {
        return _targetParameterName;
    }


    public void setTargetParameterName(String targetParameterName)
    {
        _targetParameterName = targetParameterName;
    }


    public long getProvisioningTargetIndex()
    {
        return _provisioningTargetIndex;
    }


    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        _provisioningTargetIndex = provisioningTargetIndex;
    }


    public String getParameterDescription()
    {
        return _parameterDescription;
    }


    public void setParameterDescription(String parameterDescription)
    {
        _parameterDescription = parameterDescription;
    }

    private long _companyId;
    private long _targetParameterIndex;
    private String _targetParameterName;
    private long _provisioningTargetIndex;
    private String _parameterDescription;
}