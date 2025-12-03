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

import com.alepo.se.batchjob.model.BatchImportLogs;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BatchImportLogs in entity cache.
 *
 * @author Jitendra Jaware
 * @generated
 */
public class BatchImportLogsCacheModel implements CacheModel<BatchImportLogs>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BatchImportLogsCacheModel))
        {
            return false;
        }
        BatchImportLogsCacheModel batchImportLogsCacheModel = (BatchImportLogsCacheModel) object;
        if (batchImportLogIndex == batchImportLogsCacheModel.batchImportLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, batchImportLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", batchImportLogIndex=");
        sb.append(batchImportLogIndex);
        sb.append(", identifier=");
        sb.append(identifier);
        sb.append(", numOfThreads=");
        sb.append(numOfThreads);
        sb.append(", status=");
        sb.append(status);
        sb.append(", importInfo=");
        sb.append(importInfo);
        sb.append(", importDate=");
        sb.append(importDate);
        sb.append(", importedBy=");
        sb.append(importedBy);
        sb.append(", importFileName=");
        sb.append(importFileName);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BatchImportLogs toEntityModel()
    {
        BatchImportLogsImpl batchImportLogsImpl = new BatchImportLogsImpl();
        batchImportLogsImpl.setCompanyId(companyId);
        batchImportLogsImpl.setBatchImportLogIndex(batchImportLogIndex);
        if (identifier == null)
        {
            batchImportLogsImpl.setIdentifier("");
        }
        else
        {
            batchImportLogsImpl.setIdentifier(identifier);
        }
        batchImportLogsImpl.setNumOfThreads(numOfThreads);
        batchImportLogsImpl.setStatus(status);
        if (importInfo == null)
        {
            batchImportLogsImpl.setImportInfo("");
        }
        else
        {
            batchImportLogsImpl.setImportInfo(importInfo);
        }
        if (importDate == Long.MIN_VALUE)
        {
            batchImportLogsImpl.setImportDate(null);
        }
        else
        {
            batchImportLogsImpl.setImportDate(new Date(importDate));
        }
        if (importedBy == null)
        {
            batchImportLogsImpl.setImportedBy("");
        }
        else
        {
            batchImportLogsImpl.setImportedBy(importedBy);
        }
        if (importFileName == null)
        {
            batchImportLogsImpl.setImportFileName("");
        }
        else
        {
            batchImportLogsImpl.setImportFileName(importFileName);
        }
        batchImportLogsImpl.resetOriginalValues();
        return batchImportLogsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        batchImportLogIndex = objectInput.readLong();
        identifier = objectInput.readUTF();
        numOfThreads = objectInput.readInt();
        status = objectInput.readInt();
        importInfo = objectInput.readUTF();
        importDate = objectInput.readLong();
        importedBy = objectInput.readUTF();
        importFileName = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(batchImportLogIndex);
        if (identifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(identifier);
        }
        objectOutput.writeInt(numOfThreads);
        objectOutput.writeInt(status);
        if (importInfo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(importInfo);
        }
        objectOutput.writeLong(importDate);
        if (importedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(importedBy);
        }
        if (importFileName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(importFileName);
        }
    }

    public long companyId;
    public long batchImportLogIndex;
    public String identifier;
    public int numOfThreads;
    public int status;
    public String importInfo;
    public long importDate;
    public String importedBy;
    public String importFileName;
}