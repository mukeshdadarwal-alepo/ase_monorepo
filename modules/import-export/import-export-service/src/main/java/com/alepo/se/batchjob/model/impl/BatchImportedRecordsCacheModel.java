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
package com.alepo.se.batchjob.model.impl;

import com.alepo.se.batchjob.model.BatchImportedRecords;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing BatchImportedRecords in entity cache.
 *
 * @author Jitendra Jaware
 * @generated
 */
public class BatchImportedRecordsCacheModel implements CacheModel<BatchImportedRecords>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BatchImportedRecordsCacheModel))
        {
            return false;
        }
        BatchImportedRecordsCacheModel batchImportedRecordsCacheModel = (BatchImportedRecordsCacheModel) object;
        if (recordIndex == batchImportedRecordsCacheModel.recordIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, recordIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recordIndex=");
        sb.append(recordIndex);
        sb.append(", batchImportLogIndex=");
        sb.append(batchImportLogIndex);
        sb.append(", errorCode=");
        sb.append(errorCode);
        sb.append(", errorMessage=");
        sb.append(errorMessage);
        sb.append(", recordData=");
        sb.append(recordData);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BatchImportedRecords toEntityModel()
    {
        BatchImportedRecordsImpl batchImportedRecordsImpl = new BatchImportedRecordsImpl();
        batchImportedRecordsImpl.setCompanyId(companyId);
        batchImportedRecordsImpl.setRecordIndex(recordIndex);
        batchImportedRecordsImpl.setBatchImportLogIndex(batchImportLogIndex);
        if (errorCode == null)
        {
            batchImportedRecordsImpl.setErrorCode("");
        }
        else
        {
            batchImportedRecordsImpl.setErrorCode(errorCode);
        }
        if (errorMessage == null)
        {
            batchImportedRecordsImpl.setErrorMessage("");
        }
        else
        {
            batchImportedRecordsImpl.setErrorMessage(errorMessage);
        }
        if (recordData == null)
        {
            batchImportedRecordsImpl.setRecordData("");
        }
        else
        {
            batchImportedRecordsImpl.setRecordData(recordData);
        }
        batchImportedRecordsImpl.resetOriginalValues();
        return batchImportedRecordsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recordIndex = objectInput.readLong();
        batchImportLogIndex = objectInput.readLong();
        errorCode = objectInput.readUTF();
        errorMessage = objectInput.readUTF();
        recordData = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recordIndex);
        objectOutput.writeLong(batchImportLogIndex);
        if (errorCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(errorCode);
        }
        if (errorMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(errorMessage);
        }
        if (recordData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(recordData);
        }
    }

    public long companyId;
    public long recordIndex;
    public long batchImportLogIndex;
    public String errorCode;
    public String errorMessage;
    public String recordData;
}