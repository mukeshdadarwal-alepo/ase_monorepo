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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link BatchImportedRecords}.
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportedRecords
 * @generated
 */
public class BatchImportedRecordsWrapper extends BaseModelWrapper<BatchImportedRecords>
        implements
            BatchImportedRecords,
            ModelWrapper<BatchImportedRecords>
{

    public BatchImportedRecordsWrapper(BatchImportedRecords batchImportedRecords)
    {
        super(batchImportedRecords);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("recordIndex", getRecordIndex());
        attributes.put("batchImportLogIndex", getBatchImportLogIndex());
        attributes.put("errorCode", getErrorCode());
        attributes.put("errorMessage", getErrorMessage());
        attributes.put("recordData", getRecordData());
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
        Long recordIndex = (Long) attributes.get("recordIndex");
        if (recordIndex != null)
        {
            setRecordIndex(recordIndex);
        }
        Long batchImportLogIndex = (Long) attributes.get("batchImportLogIndex");
        if (batchImportLogIndex != null)
        {
            setBatchImportLogIndex(batchImportLogIndex);
        }
        String errorCode = (String) attributes.get("errorCode");
        if (errorCode != null)
        {
            setErrorCode(errorCode);
        }
        String errorMessage = (String) attributes.get("errorMessage");
        if (errorMessage != null)
        {
            setErrorMessage(errorMessage);
        }
        String recordData = (String) attributes.get("recordData");
        if (recordData != null)
        {
            setRecordData(recordData);
        }
    }


    /**
     * Returns the batch import log index of this batch imported records.
     *
     * @return the batch import log index of this batch imported records
     */
    @Override
    public long getBatchImportLogIndex()
    {
        return model.getBatchImportLogIndex();
    }


    /**
     * Returns the company ID of this batch imported records.
     *
     * @return the company ID of this batch imported records
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the error code of this batch imported records.
     *
     * @return the error code of this batch imported records
     */
    @Override
    public String getErrorCode()
    {
        return model.getErrorCode();
    }


    /**
     * Returns the error message of this batch imported records.
     *
     * @return the error message of this batch imported records
     */
    @Override
    public String getErrorMessage()
    {
        return model.getErrorMessage();
    }


    /**
     * Returns the primary key of this batch imported records.
     *
     * @return the primary key of this batch imported records
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the record data of this batch imported records.
     *
     * @return the record data of this batch imported records
     */
    @Override
    public String getRecordData()
    {
        return model.getRecordData();
    }


    /**
     * Returns the record index of this batch imported records.
     *
     * @return the record index of this batch imported records
     */
    @Override
    public long getRecordIndex()
    {
        return model.getRecordIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the batch import log index of this batch imported records.
     *
     * @param batchImportLogIndex the batch import log index of this batch imported
     *            records
     */
    @Override
    public void setBatchImportLogIndex(long batchImportLogIndex)
    {
        model.setBatchImportLogIndex(batchImportLogIndex);
    }


    /**
     * Sets the company ID of this batch imported records.
     *
     * @param companyId the company ID of this batch imported records
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the error code of this batch imported records.
     *
     * @param errorCode the error code of this batch imported records
     */
    @Override
    public void setErrorCode(String errorCode)
    {
        model.setErrorCode(errorCode);
    }


    /**
     * Sets the error message of this batch imported records.
     *
     * @param errorMessage the error message of this batch imported records
     */
    @Override
    public void setErrorMessage(String errorMessage)
    {
        model.setErrorMessage(errorMessage);
    }


    /**
     * Sets the primary key of this batch imported records.
     *
     * @param primaryKey the primary key of this batch imported records
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the record data of this batch imported records.
     *
     * @param recordData the record data of this batch imported records
     */
    @Override
    public void setRecordData(String recordData)
    {
        model.setRecordData(recordData);
    }


    /**
     * Sets the record index of this batch imported records.
     *
     * @param recordIndex the record index of this batch imported records
     */
    @Override
    public void setRecordIndex(long recordIndex)
    {
        model.setRecordIndex(recordIndex);
    }


    @Override
    protected BatchImportedRecordsWrapper wrap(BatchImportedRecords batchImportedRecords)
    {
        return new BatchImportedRecordsWrapper(batchImportedRecords);
    }
}