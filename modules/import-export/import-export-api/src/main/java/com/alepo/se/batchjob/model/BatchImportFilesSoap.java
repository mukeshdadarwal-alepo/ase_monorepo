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
 * {@link com.alepo.se.batchjob.service.http.BatchImportFilesServiceSoap}.
 *
 * @author Jitendra Jaware
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BatchImportFilesSoap implements Serializable
{

    public static BatchImportFilesSoap toSoapModel(BatchImportFiles model)
    {
        BatchImportFilesSoap soapModel = new BatchImportFilesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBatchImportLogIndex(model.getBatchImportLogIndex());
        soapModel.setImportFileContents(model.getImportFileContents());
        return soapModel;
    }


    public static BatchImportFilesSoap[] toSoapModels(BatchImportFiles[] models)
    {
        BatchImportFilesSoap[] soapModels = new BatchImportFilesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BatchImportFilesSoap[][] toSoapModels(BatchImportFiles[][] models)
    {
        BatchImportFilesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BatchImportFilesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BatchImportFilesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BatchImportFilesSoap[] toSoapModels(List<BatchImportFiles> models)
    {
        List<BatchImportFilesSoap> soapModels = new ArrayList<BatchImportFilesSoap>(models.size());
        for (BatchImportFiles model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BatchImportFilesSoap[soapModels.size()]);
    }


    public BatchImportFilesSoap()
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


    public String getImportFileContents()
    {
        return _importFileContents;
    }


    public void setImportFileContents(String importFileContents)
    {
        _importFileContents = importFileContents;
    }

    private long _companyId;
    private long _batchImportLogIndex;
    private String _importFileContents;
}