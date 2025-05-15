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
package com.alepo.se.batchjob.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.batchjob.service.http.BatchImportedRecordsServiceSoap}.
 *
 * @author Jitendra Jaware
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BatchImportedRecordsSoap implements Serializable
{

    public static BatchImportedRecordsSoap toSoapModel(BatchImportedRecords model)
    {
        BatchImportedRecordsSoap soapModel = new BatchImportedRecordsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecordIndex(model.getRecordIndex());
        soapModel.setBatchImportLogIndex(model.getBatchImportLogIndex());
        soapModel.setErrorCode(model.getErrorCode());
        soapModel.setErrorMessage(model.getErrorMessage());
        soapModel.setRecordData(model.getRecordData());
        return soapModel;
    }


    public static BatchImportedRecordsSoap[] toSoapModels(BatchImportedRecords[] models)
    {
        BatchImportedRecordsSoap[] soapModels = new BatchImportedRecordsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BatchImportedRecordsSoap[][] toSoapModels(BatchImportedRecords[][] models)
    {
        BatchImportedRecordsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BatchImportedRecordsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BatchImportedRecordsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BatchImportedRecordsSoap[] toSoapModels(List<BatchImportedRecords> models)
    {
        List<BatchImportedRecordsSoap> soapModels = new ArrayList<BatchImportedRecordsSoap>(models.size());
        for (BatchImportedRecords model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BatchImportedRecordsSoap[soapModels.size()]);
    }


    public BatchImportedRecordsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _recordIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRecordIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRecordIndex()
    {
        return _recordIndex;
    }


    public void setRecordIndex(long recordIndex)
    {
        _recordIndex = recordIndex;
    }


    public long getBatchImportLogIndex()
    {
        return _batchImportLogIndex;
    }


    public void setBatchImportLogIndex(long batchImportLogIndex)
    {
        _batchImportLogIndex = batchImportLogIndex;
    }


    public String getErrorCode()
    {
        return _errorCode;
    }


    public void setErrorCode(String errorCode)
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


    public String getRecordData()
    {
        return _recordData;
    }


    public void setRecordData(String recordData)
    {
        _recordData = recordData;
    }

    private long _companyId;
    private long _recordIndex;
    private long _batchImportLogIndex;
    private String _errorCode;
    private String _errorMessage;
    private String _recordData;
}