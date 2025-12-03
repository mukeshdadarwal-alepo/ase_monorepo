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

import com.alepo.se.administrator.model.PipelineBeanShells;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PipelineBeanShells in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PipelineBeanShellsCacheModel implements CacheModel<PipelineBeanShells>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PipelineBeanShellsCacheModel))
        {
            return false;
        }
        PipelineBeanShellsCacheModel pipelineBeanShellsCacheModel = (PipelineBeanShellsCacheModel) object;
        if (processorIndex == pipelineBeanShellsCacheModel.processorIndex)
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
        StringBundler sb = new StringBundler(7);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", processorIndex=");
        sb.append(processorIndex);
        sb.append(", beanShellScript=");
        sb.append(beanShellScript);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PipelineBeanShells toEntityModel()
    {
        PipelineBeanShellsImpl pipelineBeanShellsImpl = new PipelineBeanShellsImpl();
        pipelineBeanShellsImpl.setCompanyId(companyId);
        pipelineBeanShellsImpl.setProcessorIndex(processorIndex);
        if (beanShellScript == null)
        {
            pipelineBeanShellsImpl.setBeanShellScript("");
        }
        else
        {
            pipelineBeanShellsImpl.setBeanShellScript(beanShellScript);
        }
        pipelineBeanShellsImpl.resetOriginalValues();
        return pipelineBeanShellsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        processorIndex = objectInput.readLong();
        beanShellScript = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(processorIndex);
        if (beanShellScript == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(beanShellScript);
        }
    }

    public long companyId;
    public long processorIndex;
    public String beanShellScript;
}