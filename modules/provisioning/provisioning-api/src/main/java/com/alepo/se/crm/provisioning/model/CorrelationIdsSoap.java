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

import com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.provisioning.service.http.CorrelationIdsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CorrelationIdsSoap implements Serializable
{

    public static CorrelationIdsSoap toSoapModel(CorrelationIds model)
    {
        CorrelationIdsSoap soapModel = new CorrelationIdsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceTransactionIndex(model.getServiceTransactionIndex());
        soapModel.setExternalSystemName(model.getExternalSystemName());
        soapModel.setExternalSystemId(model.getExternalSystemId());
        return soapModel;
    }


    public static CorrelationIdsSoap[] toSoapModels(CorrelationIds[] models)
    {
        CorrelationIdsSoap[] soapModels = new CorrelationIdsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CorrelationIdsSoap[][] toSoapModels(CorrelationIds[][] models)
    {
        CorrelationIdsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CorrelationIdsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CorrelationIdsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CorrelationIdsSoap[] toSoapModels(List<CorrelationIds> models)
    {
        List<CorrelationIdsSoap> soapModels = new ArrayList<CorrelationIdsSoap>(models.size());
        for (CorrelationIds model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CorrelationIdsSoap[soapModels.size()]);
    }


    public CorrelationIdsSoap()
    {
    }


    public CorrelationIdsPK getPrimaryKey()
    {
        return new CorrelationIdsPK(_serviceTransactionIndex, _externalSystemName);
    }


    public void setPrimaryKey(CorrelationIdsPK pk)
    {
        setServiceTransactionIndex(pk.serviceTransactionIndex);
        setExternalSystemName(pk.externalSystemName);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceTransactionIndex()
    {
        return _serviceTransactionIndex;
    }


    public void setServiceTransactionIndex(long serviceTransactionIndex)
    {
        _serviceTransactionIndex = serviceTransactionIndex;
    }


    public String getExternalSystemName()
    {
        return _externalSystemName;
    }


    public void setExternalSystemName(String externalSystemName)
    {
        _externalSystemName = externalSystemName;
    }


    public String getExternalSystemId()
    {
        return _externalSystemId;
    }


    public void setExternalSystemId(String externalSystemId)
    {
        _externalSystemId = externalSystemId;
    }

    private long _companyId;
    private long _serviceTransactionIndex;
    private String _externalSystemName;
    private String _externalSystemId;
}