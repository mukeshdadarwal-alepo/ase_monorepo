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

import com.alepo.se.administrator.model.PipelineProcessors;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PipelineProcessors in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PipelineProcessorsCacheModel implements CacheModel<PipelineProcessors>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PipelineProcessorsCacheModel))
        {
            return false;
        }
        PipelineProcessorsCacheModel pipelineProcessorsCacheModel = (PipelineProcessorsCacheModel) object;
        if (processorIndex == pipelineProcessorsCacheModel.processorIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, processorIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", processorIndex=");
        sb.append(processorIndex);
        sb.append(", operationIndex=");
        sb.append(operationIndex);
        sb.append(", processorType=");
        sb.append(processorType);
        sb.append(", processorData=");
        sb.append(processorData);
        sb.append(", processorArguments=");
        sb.append(processorArguments);
        sb.append(", parentProcessorIndex=");
        sb.append(parentProcessorIndex);
        sb.append(", returnExecution=");
        sb.append(returnExecution);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PipelineProcessors toEntityModel()
    {
        PipelineProcessorsImpl pipelineProcessorsImpl = new PipelineProcessorsImpl();
        pipelineProcessorsImpl.setCompanyId(companyId);
        pipelineProcessorsImpl.setProcessorIndex(processorIndex);
        pipelineProcessorsImpl.setOperationIndex(operationIndex);
        if (processorType == null)
        {
            pipelineProcessorsImpl.setProcessorType("");
        }
        else
        {
            pipelineProcessorsImpl.setProcessorType(processorType);
        }
        if (processorData == null)
        {
            pipelineProcessorsImpl.setProcessorData("");
        }
        else
        {
            pipelineProcessorsImpl.setProcessorData(processorData);
        }
        if (processorArguments == null)
        {
            pipelineProcessorsImpl.setProcessorArguments("");
        }
        else
        {
            pipelineProcessorsImpl.setProcessorArguments(processorArguments);
        }
        pipelineProcessorsImpl.setParentProcessorIndex(parentProcessorIndex);
        pipelineProcessorsImpl.setReturnExecution(returnExecution);
        pipelineProcessorsImpl.resetOriginalValues();
        return pipelineProcessorsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        processorIndex = objectInput.readLong();
        operationIndex = objectInput.readLong();
        processorType = objectInput.readUTF();
        processorData = objectInput.readUTF();
        processorArguments = objectInput.readUTF();
        parentProcessorIndex = objectInput.readLong();
        returnExecution = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(processorIndex);
        objectOutput.writeLong(operationIndex);
        if (processorType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(processorType);
        }
        if (processorData == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(processorData);
        }
        if (processorArguments == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(processorArguments);
        }
        objectOutput.writeLong(parentProcessorIndex);
        objectOutput.writeBoolean(returnExecution);
    }

    public long companyId;
    public long processorIndex;
    public long operationIndex;
    public String processorType;
    public String processorData;
    public String processorArguments;
    public long parentProcessorIndex;
    public boolean returnExecution;
}