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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.PipelineOperations;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PipelineOperations in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PipelineOperationsCacheModel implements CacheModel<PipelineOperations>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PipelineOperationsCacheModel))
        {
            return false;
        }
        PipelineOperationsCacheModel pipelineOperationsCacheModel = (PipelineOperationsCacheModel) object;
        if (operationIndex == pipelineOperationsCacheModel.operationIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, operationIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(9);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", operationIndex=");
        sb.append(operationIndex);
        sb.append(", operationName=");
        sb.append(operationName);
        sb.append(", operationDescription=");
        sb.append(operationDescription);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PipelineOperations toEntityModel()
    {
        PipelineOperationsImpl pipelineOperationsImpl = new PipelineOperationsImpl();
        pipelineOperationsImpl.setCompanyId(companyId);
        pipelineOperationsImpl.setOperationIndex(operationIndex);
        if (operationName == null)
        {
            pipelineOperationsImpl.setOperationName("");
        }
        else
        {
            pipelineOperationsImpl.setOperationName(operationName);
        }
        if (operationDescription == null)
        {
            pipelineOperationsImpl.setOperationDescription("");
        }
        else
        {
            pipelineOperationsImpl.setOperationDescription(operationDescription);
        }
        pipelineOperationsImpl.resetOriginalValues();
        return pipelineOperationsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        operationIndex = objectInput.readLong();
        operationName = objectInput.readUTF();
        operationDescription = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(operationIndex);
        if (operationName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationName);
        }
        if (operationDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationDescription);
        }
    }

    public long companyId;
    public long operationIndex;
    public String operationName;
    public String operationDescription;
}