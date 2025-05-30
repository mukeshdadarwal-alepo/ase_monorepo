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
package com.alepo.se.config.management.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.config.management.service.http.ConfOperationsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ConfOperationsSoap implements Serializable
{

    public static ConfOperationsSoap toSoapModel(ConfOperations model)
    {
        ConfOperationsSoap soapModel = new ConfOperationsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setOperationName(model.getOperationName());
        soapModel.setOperationType(model.getOperationType());
        soapModel.setOperationDescription(model.getOperationDescription());
        soapModel.setFilePath(model.getFilePath());
        soapModel.setNodeType(model.getNodeType());
        soapModel.setIsGlobal(model.getIsGlobal());
        soapModel.setIsAsync(model.getIsAsync());
        return soapModel;
    }


    public static ConfOperationsSoap[] toSoapModels(ConfOperations[] models)
    {
        ConfOperationsSoap[] soapModels = new ConfOperationsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ConfOperationsSoap[][] toSoapModels(ConfOperations[][] models)
    {
        ConfOperationsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ConfOperationsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ConfOperationsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ConfOperationsSoap[] toSoapModels(List<ConfOperations> models)
    {
        List<ConfOperationsSoap> soapModels = new ArrayList<ConfOperationsSoap>(models.size());
        for (ConfOperations model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ConfOperationsSoap[soapModels.size()]);
    }


    public ConfOperationsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _recId;
    }


    public void setPrimaryKey(long pk)
    {
        setRecId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRecId()
    {
        return _recId;
    }


    public void setRecId(long recId)
    {
        _recId = recId;
    }


    public String getOperationName()
    {
        return _operationName;
    }


    public void setOperationName(String operationName)
    {
        _operationName = operationName;
    }


    public String getOperationType()
    {
        return _operationType;
    }


    public void setOperationType(String operationType)
    {
        _operationType = operationType;
    }


    public String getOperationDescription()
    {
        return _operationDescription;
    }


    public void setOperationDescription(String operationDescription)
    {
        _operationDescription = operationDescription;
    }


    public String getFilePath()
    {
        return _filePath;
    }


    public void setFilePath(String filePath)
    {
        _filePath = filePath;
    }


    public long getNodeType()
    {
        return _nodeType;
    }


    public void setNodeType(long nodeType)
    {
        _nodeType = nodeType;
    }


    public int getIsGlobal()
    {
        return _isGlobal;
    }


    public void setIsGlobal(int isGlobal)
    {
        _isGlobal = isGlobal;
    }


    public int getIsAsync()
    {
        return _isAsync;
    }


    public void setIsAsync(int isAsync)
    {
        _isAsync = isAsync;
    }

    private long _companyId;
    private long _recId;
    private String _operationName;
    private String _operationType;
    private String _operationDescription;
    private String _filePath;
    private long _nodeType;
    private int _isGlobal;
    private int _isAsync;
}