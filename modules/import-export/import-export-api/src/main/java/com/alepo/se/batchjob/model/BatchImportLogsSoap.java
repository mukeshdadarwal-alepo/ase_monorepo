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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.batchjob.service.http.BatchImportLogsServiceSoap}.
 *
 * @author Jitendra Jaware
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BatchImportLogsSoap implements Serializable
{

    public static BatchImportLogsSoap toSoapModel(BatchImportLogs model)
    {
        BatchImportLogsSoap soapModel = new BatchImportLogsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBatchImportLogIndex(model.getBatchImportLogIndex());
        soapModel.setIdentifier(model.getIdentifier());
        soapModel.setNumOfThreads(model.getNumOfThreads());
        soapModel.setStatus(model.getStatus());
        soapModel.setImportInfo(model.getImportInfo());
        soapModel.setImportDate(model.getImportDate());
        soapModel.setImportedBy(model.getImportedBy());
        soapModel.setImportFileName(model.getImportFileName());
        return soapModel;
    }


    public static BatchImportLogsSoap[] toSoapModels(BatchImportLogs[] models)
    {
        BatchImportLogsSoap[] soapModels = new BatchImportLogsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BatchImportLogsSoap[][] toSoapModels(BatchImportLogs[][] models)
    {
        BatchImportLogsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BatchImportLogsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BatchImportLogsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BatchImportLogsSoap[] toSoapModels(List<BatchImportLogs> models)
    {
        List<BatchImportLogsSoap> soapModels = new ArrayList<BatchImportLogsSoap>(models.size());
        for (BatchImportLogs model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BatchImportLogsSoap[soapModels.size()]);
    }


    public BatchImportLogsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _batchImportLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBatchImportLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBatchImportLogIndex()
    {
        return _batchImportLogIndex;
    }


    public void setBatchImportLogIndex(long batchImportLogIndex)
    {
        _batchImportLogIndex = batchImportLogIndex;
    }


    public String getIdentifier()
    {
        return _identifier;
    }


    public void setIdentifier(String identifier)
    {
        _identifier = identifier;
    }


    public int getNumOfThreads()
    {
        return _numOfThreads;
    }


    public void setNumOfThreads(int numOfThreads)
    {
        _numOfThreads = numOfThreads;
    }


    public int getStatus()
    {
        return _status;
    }


    public void setStatus(int status)
    {
        _status = status;
    }


    public String getImportInfo()
    {
        return _importInfo;
    }


    public void setImportInfo(String importInfo)
    {
        _importInfo = importInfo;
    }


    public Date getImportDate()
    {
        return _importDate;
    }


    public void setImportDate(Date importDate)
    {
        _importDate = importDate;
    }


    public String getImportedBy()
    {
        return _importedBy;
    }


    public void setImportedBy(String importedBy)
    {
        _importedBy = importedBy;
    }


    public String getImportFileName()
    {
        return _importFileName;
    }


    public void setImportFileName(String importFileName)
    {
        _importFileName = importFileName;
    }

    private long _companyId;
    private long _batchImportLogIndex;
    private String _identifier;
    private int _numOfThreads;
    private int _status;
    private String _importInfo;
    private Date _importDate;
    private String _importedBy;
    private String _importFileName;
}