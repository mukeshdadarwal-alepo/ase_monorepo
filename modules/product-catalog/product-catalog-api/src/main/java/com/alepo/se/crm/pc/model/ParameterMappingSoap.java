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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.ParameterMappingServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ParameterMappingSoap implements Serializable
{

    public static ParameterMappingSoap toSoapModel(ParameterMapping model)
    {
        ParameterMappingSoap soapModel = new ParameterMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setParameterMappingIndex(model.getParameterMappingIndex());
        soapModel.setProvisioningTargetIndex(model.getProvisioningTargetIndex());
        soapModel.setServiceParameterIndex(model.getServiceParameterIndex());
        soapModel.setTargetParameterIndex(model.getTargetParameterIndex());
        return soapModel;
    }


    public static ParameterMappingSoap[] toSoapModels(ParameterMapping[] models)
    {
        ParameterMappingSoap[] soapModels = new ParameterMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ParameterMappingSoap[][] toSoapModels(ParameterMapping[][] models)
    {
        ParameterMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ParameterMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ParameterMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ParameterMappingSoap[] toSoapModels(List<ParameterMapping> models)
    {
        List<ParameterMappingSoap> soapModels = new ArrayList<ParameterMappingSoap>(models.size());
        for (ParameterMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ParameterMappingSoap[soapModels.size()]);
    }


    public ParameterMappingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _parameterMappingIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setParameterMappingIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getParameterMappingIndex()
    {
        return _parameterMappingIndex;
    }


    public void setParameterMappingIndex(long parameterMappingIndex)
    {
        _parameterMappingIndex = parameterMappingIndex;
    }


    public long getProvisioningTargetIndex()
    {
        return _provisioningTargetIndex;
    }


    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        _provisioningTargetIndex = provisioningTargetIndex;
    }


    public long getServiceParameterIndex()
    {
        return _serviceParameterIndex;
    }


    public void setServiceParameterIndex(long serviceParameterIndex)
    {
        _serviceParameterIndex = serviceParameterIndex;
    }


    public long getTargetParameterIndex()
    {
        return _targetParameterIndex;
    }


    public void setTargetParameterIndex(long targetParameterIndex)
    {
        _targetParameterIndex = targetParameterIndex;
    }

    private long _companyId;
    private long _parameterMappingIndex;
    private long _provisioningTargetIndex;
    private long _serviceParameterIndex;
    private long _targetParameterIndex;
}