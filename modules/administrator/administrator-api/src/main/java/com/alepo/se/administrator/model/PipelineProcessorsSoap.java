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
 * {@link com.alepo.se.administrator.service.http.PipelineProcessorsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PipelineProcessorsSoap implements Serializable
{

    public static PipelineProcessorsSoap toSoapModel(PipelineProcessors model)
    {
        PipelineProcessorsSoap soapModel = new PipelineProcessorsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setProcessorIndex(model.getProcessorIndex());
        soapModel.setOperationIndex(model.getOperationIndex());
        soapModel.setProcessorType(model.getProcessorType());
        soapModel.setProcessorData(model.getProcessorData());
        soapModel.setProcessorArguments(model.getProcessorArguments());
        soapModel.setParentProcessorIndex(model.getParentProcessorIndex());
        soapModel.setReturnExecution(model.isReturnExecution());
        return soapModel;
    }


    public static PipelineProcessorsSoap[] toSoapModels(PipelineProcessors[] models)
    {
        PipelineProcessorsSoap[] soapModels = new PipelineProcessorsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PipelineProcessorsSoap[][] toSoapModels(PipelineProcessors[][] models)
    {
        PipelineProcessorsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PipelineProcessorsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PipelineProcessorsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PipelineProcessorsSoap[] toSoapModels(List<PipelineProcessors> models)
    {
        List<PipelineProcessorsSoap> soapModels = new ArrayList<PipelineProcessorsSoap>(models.size());
        for (PipelineProcessors model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PipelineProcessorsSoap[soapModels.size()]);
    }


    public PipelineProcessorsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _processorIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setProcessorIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getProcessorIndex()
    {
        return _processorIndex;
    }


    public void setProcessorIndex(long processorIndex)
    {
        _processorIndex = processorIndex;
    }


    public long getOperationIndex()
    {
        return _operationIndex;
    }


    public void setOperationIndex(long operationIndex)
    {
        _operationIndex = operationIndex;
    }


    public String getProcessorType()
    {
        return _processorType;
    }


    public void setProcessorType(String processorType)
    {
        _processorType = processorType;
    }


    public String getProcessorData()
    {
        return _processorData;
    }


    public void setProcessorData(String processorData)
    {
        _processorData = processorData;
    }


    public String getProcessorArguments()
    {
        return _processorArguments;
    }


    public void setProcessorArguments(String processorArguments)
    {
        _processorArguments = processorArguments;
    }


    public long getParentProcessorIndex()
    {
        return _parentProcessorIndex;
    }


    public void setParentProcessorIndex(long parentProcessorIndex)
    {
        _parentProcessorIndex = parentProcessorIndex;
    }


    public boolean getReturnExecution()
    {
        return _returnExecution;
    }


    public boolean isReturnExecution()
    {
        return _returnExecution;
    }


    public void setReturnExecution(boolean returnExecution)
    {
        _returnExecution = returnExecution;
    }

    private long _companyId;
    private long _processorIndex;
    private long _operationIndex;
    private String _processorType;
    private String _processorData;
    private String _processorArguments;
    private long _parentProcessorIndex;
    private boolean _returnExecution;
}