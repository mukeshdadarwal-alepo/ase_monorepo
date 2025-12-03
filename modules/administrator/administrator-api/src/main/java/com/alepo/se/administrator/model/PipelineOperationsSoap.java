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
package com.alepo.se.administrator.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.administrator.service.http.PipelineOperationsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PipelineOperationsSoap implements Serializable
{

    public static PipelineOperationsSoap toSoapModel(PipelineOperations model)
    {
        PipelineOperationsSoap soapModel = new PipelineOperationsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setOperationIndex(model.getOperationIndex());
        soapModel.setOperationName(model.getOperationName());
        soapModel.setOperationDescription(model.getOperationDescription());
        return soapModel;
    }


    public static PipelineOperationsSoap[] toSoapModels(PipelineOperations[] models)
    {
        PipelineOperationsSoap[] soapModels = new PipelineOperationsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PipelineOperationsSoap[][] toSoapModels(PipelineOperations[][] models)
    {
        PipelineOperationsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PipelineOperationsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PipelineOperationsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PipelineOperationsSoap[] toSoapModels(List<PipelineOperations> models)
    {
        List<PipelineOperationsSoap> soapModels = new ArrayList<PipelineOperationsSoap>(models.size());
        for (PipelineOperations model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PipelineOperationsSoap[soapModels.size()]);
    }


    public PipelineOperationsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _operationIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setOperationIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getOperationIndex()
    {
        return _operationIndex;
    }


    public void setOperationIndex(long operationIndex)
    {
        _operationIndex = operationIndex;
    }


    public String getOperationName()
    {
        return _operationName;
    }


    public void setOperationName(String operationName)
    {
        _operationName = operationName;
    }


    public String getOperationDescription()
    {
        return _operationDescription;
    }


    public void setOperationDescription(String operationDescription)
    {
        _operationDescription = operationDescription;
    }

    private long _companyId;
    private long _operationIndex;
    private String _operationName;
    private String _operationDescription;
}