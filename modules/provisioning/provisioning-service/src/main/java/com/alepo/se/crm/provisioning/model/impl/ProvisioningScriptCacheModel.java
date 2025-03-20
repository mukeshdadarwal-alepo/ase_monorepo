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
package com.alepo.se.crm.provisioning.model.impl;

import com.alepo.se.crm.provisioning.model.ProvisioningScript;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ProvisioningScript in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ProvisioningScriptCacheModel implements CacheModel<ProvisioningScript>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ProvisioningScriptCacheModel))
        {
            return false;
        }
        ProvisioningScriptCacheModel provisioningScriptCacheModel = (ProvisioningScriptCacheModel) object;
        if (scriptIndex == provisioningScriptCacheModel.scriptIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, scriptIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", scriptIndex=");
        sb.append(scriptIndex);
        sb.append(", scriptName=");
        sb.append(scriptName);
        sb.append(", scriptContent=");
        sb.append(scriptContent);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", modifiedDate=");
        sb.append(modifiedDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ProvisioningScript toEntityModel()
    {
        ProvisioningScriptImpl provisioningScriptImpl = new ProvisioningScriptImpl();
        provisioningScriptImpl.setCompanyId(companyId);
        provisioningScriptImpl.setScriptIndex(scriptIndex);
        if (scriptName == null)
        {
            provisioningScriptImpl.setScriptName("");
        }
        else
        {
            provisioningScriptImpl.setScriptName(scriptName);
        }
        if (scriptContent == null)
        {
            provisioningScriptImpl.setScriptContent("");
        }
        else
        {
            provisioningScriptImpl.setScriptContent(scriptContent);
        }
        if (createDate == Long.MIN_VALUE)
        {
            provisioningScriptImpl.setCreateDate(null);
        }
        else
        {
            provisioningScriptImpl.setCreateDate(new Date(createDate));
        }
        if (modifiedDate == Long.MIN_VALUE)
        {
            provisioningScriptImpl.setModifiedDate(null);
        }
        else
        {
            provisioningScriptImpl.setModifiedDate(new Date(modifiedDate));
        }
        provisioningScriptImpl.resetOriginalValues();
        return provisioningScriptImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        scriptIndex = objectInput.readLong();
        scriptName = objectInput.readUTF();
        scriptContent = objectInput.readUTF();
        createDate = objectInput.readLong();
        modifiedDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(scriptIndex);
        if (scriptName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(scriptName);
        }
        if (scriptContent == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(scriptContent);
        }
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(modifiedDate);
    }

    public long companyId;
    public long scriptIndex;
    public String scriptName;
    public String scriptContent;
    public long createDate;
    public long modifiedDate;
}