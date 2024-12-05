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

import com.alepo.se.config.management.model.ConfNodeType;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ConfNodeType in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ConfNodeTypeCacheModel implements CacheModel<ConfNodeType>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ConfNodeTypeCacheModel))
        {
            return false;
        }
        ConfNodeTypeCacheModel confNodeTypeCacheModel = (ConfNodeTypeCacheModel) object;
        if (recId == confNodeTypeCacheModel.recId)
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
        StringBundler sb = new StringBundler(13);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recId=");
        sb.append(recId);
        sb.append(", typeName=");
        sb.append(typeName);
        sb.append(", description=");
        sb.append(description);
        sb.append(", params=");
        sb.append(params);
        sb.append(", installationPath=");
        sb.append(installationPath);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ConfNodeType toEntityModel()
    {
        ConfNodeTypeImpl confNodeTypeImpl = new ConfNodeTypeImpl();
        confNodeTypeImpl.setCompanyId(companyId);
        confNodeTypeImpl.setRecId(recId);
        if (typeName == null)
        {
            confNodeTypeImpl.setTypeName("");
        }
        else
        {
            confNodeTypeImpl.setTypeName(typeName);
        }
        if (description == null)
        {
            confNodeTypeImpl.setDescription("");
        }
        else
        {
            confNodeTypeImpl.setDescription(description);
        }
        if (params == null)
        {
            confNodeTypeImpl.setParams("");
        }
        else
        {
            confNodeTypeImpl.setParams(params);
        }
        if (installationPath == null)
        {
            confNodeTypeImpl.setInstallationPath("");
        }
        else
        {
            confNodeTypeImpl.setInstallationPath(installationPath);
        }
        confNodeTypeImpl.resetOriginalValues();
        return confNodeTypeImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        typeName = objectInput.readUTF();
        description = objectInput.readUTF();
        params = objectInput.readUTF();
        installationPath = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recId);
        if (typeName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(typeName);
        }
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        if (params == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(params);
        }
        if (installationPath == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(installationPath);
        }
    }

    public long companyId;
    public long recId;
    public String typeName;
    public String description;
    public String params;
    public String installationPath;
}