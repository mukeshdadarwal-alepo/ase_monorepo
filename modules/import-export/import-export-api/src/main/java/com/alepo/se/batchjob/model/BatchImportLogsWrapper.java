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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link BatchImportLogs}.
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportLogs
 * @generated
 */
public class BatchImportLogsWrapper extends BaseModelWrapper<BatchImportLogs> implements BatchImportLogs, ModelWrapper<BatchImportLogs>
{

    public BatchImportLogsWrapper(BatchImportLogs batchImportLogs)
    {
        super(batchImportLogs);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("batchImportLogIndex", getBatchImportLogIndex());
        attributes.put("identifier", getIdentifier());
        attributes.put("numOfThreads", getNumOfThreads());
        attributes.put("status", getStatus());
        attributes.put("importInfo", getImportInfo());
        attributes.put("importDate", getImportDate());
        attributes.put("importedBy", getImportedBy());
        attributes.put("importFileName", getImportFileName());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long batchImportLogIndex = (Long) attributes.get("batchImportLogIndex");
        if (batchImportLogIndex != null)
        {
            setBatchImportLogIndex(batchImportLogIndex);
        }
        String identifier = (String) attributes.get("identifier");
        if (identifier != null)
        {
            setIdentifier(identifier);
        }
        Integer numOfThreads = (Integer) attributes.get("numOfThreads");
        if (numOfThreads != null)
        {
            setNumOfThreads(numOfThreads);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        String importInfo = (String) attributes.get("importInfo");
        if (importInfo != null)
        {
            setImportInfo(importInfo);
        }
        Date importDate = (Date) attributes.get("importDate");
        if (importDate != null)
        {
            setImportDate(importDate);
        }
        String importedBy = (String) attributes.get("importedBy");
        if (importedBy != null)
        {
            setImportedBy(importedBy);
        }
        String importFileName = (String) attributes.get("importFileName");
        if (importFileName != null)
        {
            setImportFileName(importFileName);
        }
    }


    /**
     * Returns the batch import log index of this batch import logs.
     *
     * @return the batch import log index of this batch import logs
     */
    @Override
    public long getBatchImportLogIndex()
    {
        return model.getBatchImportLogIndex();
    }


    /**
     * Returns the company ID of this batch import logs.
     *
     * @return the company ID of this batch import logs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the identifier of this batch import logs.
     *
     * @return the identifier of this batch import logs
     */
    @Override
    public String getIdentifier()
    {
        return model.getIdentifier();
    }


    /**
     * Returns the import date of this batch import logs.
     *
     * @return the import date of this batch import logs
     */
    @Override
    public Date getImportDate()
    {
        return model.getImportDate();
    }


    /**
     * Returns the imported by of this batch import logs.
     *
     * @return the imported by of this batch import logs
     */
    @Override
    public String getImportedBy()
    {
        return model.getImportedBy();
    }


    /**
     * Returns the import file name of this batch import logs.
     *
     * @return the import file name of this batch import logs
     */
    @Override
    public String getImportFileName()
    {
        return model.getImportFileName();
    }


    /**
     * Returns the import info of this batch import logs.
     *
     * @return the import info of this batch import logs
     */
    @Override
    public String getImportInfo()
    {
        return model.getImportInfo();
    }


    /**
     * Returns the num of threads of this batch import logs.
     *
     * @return the num of threads of this batch import logs
     */
    @Override
    public int getNumOfThreads()
    {
        return model.getNumOfThreads();
    }


    /**
     * Returns the primary key of this batch import logs.
     *
     * @return the primary key of this batch import logs
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the status of this batch import logs.
     *
     * @return the status of this batch import logs
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the batch import log index of this batch import logs.
     *
     * @param batchImportLogIndex the batch import log index of this batch import logs
     */
    @Override
    public void setBatchImportLogIndex(long batchImportLogIndex)
    {
        model.setBatchImportLogIndex(batchImportLogIndex);
    }


    /**
     * Sets the company ID of this batch import logs.
     *
     * @param companyId the company ID of this batch import logs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the identifier of this batch import logs.
     *
     * @param identifier the identifier of this batch import logs
     */
    @Override
    public void setIdentifier(String identifier)
    {
        model.setIdentifier(identifier);
    }


    /**
     * Sets the import date of this batch import logs.
     *
     * @param importDate the import date of this batch import logs
     */
    @Override
    public void setImportDate(Date importDate)
    {
        model.setImportDate(importDate);
    }


    /**
     * Sets the imported by of this batch import logs.
     *
     * @param importedBy the imported by of this batch import logs
     */
    @Override
    public void setImportedBy(String importedBy)
    {
        model.setImportedBy(importedBy);
    }


    /**
     * Sets the import file name of this batch import logs.
     *
     * @param importFileName the import file name of this batch import logs
     */
    @Override
    public void setImportFileName(String importFileName)
    {
        model.setImportFileName(importFileName);
    }


    /**
     * Sets the import info of this batch import logs.
     *
     * @param importInfo the import info of this batch import logs
     */
    @Override
    public void setImportInfo(String importInfo)
    {
        model.setImportInfo(importInfo);
    }


    /**
     * Sets the num of threads of this batch import logs.
     *
     * @param numOfThreads the num of threads of this batch import logs
     */
    @Override
    public void setNumOfThreads(int numOfThreads)
    {
        model.setNumOfThreads(numOfThreads);
    }


    /**
     * Sets the primary key of this batch import logs.
     *
     * @param primaryKey the primary key of this batch import logs
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the status of this batch import logs.
     *
     * @param status the status of this batch import logs
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    @Override
    protected BatchImportLogsWrapper wrap(BatchImportLogs batchImportLogs)
    {
        return new BatchImportLogsWrapper(batchImportLogs);
    }
}