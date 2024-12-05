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
 * This class is a wrapper for {@link BatchImportFiles}.
 * </p>
 *
 * @author Jitendra Jaware
 * @see BatchImportFiles
 * @generated
 */
public class BatchImportFilesWrapper extends BaseModelWrapper<BatchImportFiles> implements BatchImportFiles, ModelWrapper<BatchImportFiles>
{

    public BatchImportFilesWrapper(BatchImportFiles batchImportFiles)
    {
        super(batchImportFiles);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("batchImportLogIndex", getBatchImportLogIndex());
        attributes.put("importFileContents", getImportFileContents());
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
        String importFileContents = (String) attributes.get("importFileContents");
        if (importFileContents != null)
        {
            setImportFileContents(importFileContents);
        }
    }


    /**
     * Returns the batch import log index of this batch import files.
     *
     * @return the batch import log index of this batch import files
     */
    @Override
    public long getBatchImportLogIndex()
    {
        return model.getBatchImportLogIndex();
    }


    /**
     * Returns the company ID of this batch import files.
     *
     * @return the company ID of this batch import files
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the import file contents of this batch import files.
     *
     * @return the import file contents of this batch import files
     */
    @Override
    public String getImportFileContents()
    {
        return model.getImportFileContents();
    }


    /**
     * Returns the primary key of this batch import files.
     *
     * @return the primary key of this batch import files
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the batch import log index of this batch import files.
     *
     * @param batchImportLogIndex the batch import log index of this batch import files
     */
    @Override
    public void setBatchImportLogIndex(long batchImportLogIndex)
    {
        model.setBatchImportLogIndex(batchImportLogIndex);
    }


    /**
     * Sets the company ID of this batch import files.
     *
     * @param companyId the company ID of this batch import files
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the import file contents of this batch import files.
     *
     * @param importFileContents the import file contents of this batch import files
     */
    @Override
    public void setImportFileContents(String importFileContents)
    {
        model.setImportFileContents(importFileContents);
    }


    /**
     * Sets the primary key of this batch import files.
     *
     * @param primaryKey the primary key of this batch import files
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected BatchImportFilesWrapper wrap(BatchImportFiles batchImportFiles)
    {
        return new BatchImportFilesWrapper(batchImportFiles);
    }
}