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
package com.alepo.se.config.management.model.impl;

import com.alepo.se.config.management.model.ConfOperations;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ConfOperations in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ConfOperationsCacheModel implements CacheModel<ConfOperations>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ConfOperationsCacheModel))
        {
            return false;
        }
        ConfOperationsCacheModel confOperationsCacheModel = (ConfOperationsCacheModel) object;
        if (recId == confOperationsCacheModel.recId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, recId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(19);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recId=");
        sb.append(recId);
        sb.append(", operationName=");
        sb.append(operationName);
        sb.append(", operationType=");
        sb.append(operationType);
        sb.append(", operationDescription=");
        sb.append(operationDescription);
        sb.append(", filePath=");
        sb.append(filePath);
        sb.append(", nodeType=");
        sb.append(nodeType);
        sb.append(", isGlobal=");
        sb.append(isGlobal);
        sb.append(", isAsync=");
        sb.append(isAsync);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ConfOperations toEntityModel()
    {
        ConfOperationsImpl confOperationsImpl = new ConfOperationsImpl();
        confOperationsImpl.setCompanyId(companyId);
        confOperationsImpl.setRecId(recId);
        if (operationName == null)
        {
            confOperationsImpl.setOperationName("");
        }
        else
        {
            confOperationsImpl.setOperationName(operationName);
        }
        if (operationType == null)
        {
            confOperationsImpl.setOperationType("");
        }
        else
        {
            confOperationsImpl.setOperationType(operationType);
        }
        if (operationDescription == null)
        {
            confOperationsImpl.setOperationDescription("");
        }
        else
        {
            confOperationsImpl.setOperationDescription(operationDescription);
        }
        if (filePath == null)
        {
            confOperationsImpl.setFilePath("");
        }
        else
        {
            confOperationsImpl.setFilePath(filePath);
        }
        confOperationsImpl.setNodeType(nodeType);
        confOperationsImpl.setIsGlobal(isGlobal);
        confOperationsImpl.setIsAsync(isAsync);
        confOperationsImpl.resetOriginalValues();
        return confOperationsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        operationName = objectInput.readUTF();
        operationType = objectInput.readUTF();
        operationDescription = objectInput.readUTF();
        filePath = objectInput.readUTF();
        nodeType = objectInput.readLong();
        isGlobal = objectInput.readInt();
        isAsync = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recId);
        if (operationName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationName);
        }
        if (operationType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationType);
        }
        if (operationDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationDescription);
        }
        if (filePath == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(filePath);
        }
        objectOutput.writeLong(nodeType);
        objectOutput.writeInt(isGlobal);
        objectOutput.writeInt(isAsync);
    }

    public long companyId;
    public long recId;
    public String operationName;
    public String operationType;
    public String operationDescription;
    public String filePath;
    public long nodeType;
    public int isGlobal;
    public int isAsync;
}