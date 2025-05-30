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

import com.alepo.se.batchjob.model.BatchImportFiles;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing BatchImportFiles in entity cache.
 *
 * @author Jitendra Jaware
 * @generated
 */
public class BatchImportFilesCacheModel implements CacheModel<BatchImportFiles>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BatchImportFilesCacheModel))
        {
            return false;
        }
        BatchImportFilesCacheModel batchImportFilesCacheModel = (BatchImportFilesCacheModel) object;
        if (batchImportLogIndex == batchImportFilesCacheModel.batchImportLogIndex)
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
        StringBundler sb = new StringBundler(7);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", batchImportLogIndex=");
        sb.append(batchImportLogIndex);
        sb.append(", importFileContents=");
        sb.append(importFileContents);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BatchImportFiles toEntityModel()
    {
        BatchImportFilesImpl batchImportFilesImpl = new BatchImportFilesImpl();
        batchImportFilesImpl.setCompanyId(companyId);
        batchImportFilesImpl.setBatchImportLogIndex(batchImportLogIndex);
        if (importFileContents == null)
        {
            batchImportFilesImpl.setImportFileContents("");
        }
        else
        {
            batchImportFilesImpl.setImportFileContents(importFileContents);
        }
        batchImportFilesImpl.resetOriginalValues();
        return batchImportFilesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        batchImportLogIndex = objectInput.readLong();
        importFileContents = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(batchImportLogIndex);
        if (importFileContents == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(importFileContents);
        }
    }

    public long companyId;
    public long batchImportLogIndex;
    public String importFileContents;
}