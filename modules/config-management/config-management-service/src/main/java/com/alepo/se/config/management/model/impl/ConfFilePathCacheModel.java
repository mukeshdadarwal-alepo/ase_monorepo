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

import com.alepo.se.config.management.model.ConfFilePath;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing ConfFilePath in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ConfFilePathCacheModel implements CacheModel<ConfFilePath>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ConfFilePathCacheModel))
        {
            return false;
        }
        ConfFilePathCacheModel confFilePathCacheModel = (ConfFilePathCacheModel) object;
        if (recId == confFilePathCacheModel.recId)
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
        sb.append(", nodeType=");
        sb.append(nodeType);
        sb.append(", pathName=");
        sb.append(pathName);
        sb.append(", path=");
        sb.append(path);
        sb.append(", isGlobal=");
        sb.append(isGlobal);
        sb.append(", operationIds=");
        sb.append(operationIds);
        sb.append(", isHidden=");
        sb.append(isHidden);
        sb.append(", isSpecial=");
        sb.append(isSpecial);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ConfFilePath toEntityModel()
    {
        ConfFilePathImpl confFilePathImpl = new ConfFilePathImpl();
        confFilePathImpl.setCompanyId(companyId);
        confFilePathImpl.setRecId(recId);
        confFilePathImpl.setNodeType(nodeType);
        if (pathName == null)
        {
            confFilePathImpl.setPathName("");
        }
        else
        {
            confFilePathImpl.setPathName(pathName);
        }
        if (path == null)
        {
            confFilePathImpl.setPath("");
        }
        else
        {
            confFilePathImpl.setPath(path);
        }
        confFilePathImpl.setIsGlobal(isGlobal);
        if (operationIds == null)
        {
            confFilePathImpl.setOperationIds("");
        }
        else
        {
            confFilePathImpl.setOperationIds(operationIds);
        }
        confFilePathImpl.setIsHidden(isHidden);
        confFilePathImpl.setIsSpecial(isSpecial);
        confFilePathImpl.resetOriginalValues();
        return confFilePathImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        nodeType = objectInput.readLong();
        pathName = objectInput.readUTF();
        path = objectInput.readUTF();
        isGlobal = objectInput.readInt();
        operationIds = objectInput.readUTF();
        isHidden = objectInput.readInt();
        isSpecial = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(recId);
        objectOutput.writeLong(nodeType);
        if (pathName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pathName);
        }
        if (path == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(path);
        }
        objectOutput.writeInt(isGlobal);
        if (operationIds == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operationIds);
        }
        objectOutput.writeInt(isHidden);
        objectOutput.writeInt(isSpecial);
    }

    public long companyId;
    public long recId;
    public long nodeType;
    public String pathName;
    public String path;
    public int isGlobal;
    public String operationIds;
    public int isHidden;
    public int isSpecial;
}