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

import com.alepo.se.config.management.model.LogPath;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing LogPath in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class LogPathCacheModel implements CacheModel<LogPath>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof LogPathCacheModel))
        {
            return false;
        }
        LogPathCacheModel logPathCacheModel = (LogPathCacheModel) object;
        if (recId == logPathCacheModel.recId)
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
        StringBundler sb = new StringBundler(11);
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
        sb.append("}");
        return sb.toString();
    }


    @Override
    public LogPath toEntityModel()
    {
        LogPathImpl logPathImpl = new LogPathImpl();
        logPathImpl.setCompanyId(companyId);
        logPathImpl.setRecId(recId);
        logPathImpl.setNodeType(nodeType);
        if (pathName == null)
        {
            logPathImpl.setPathName("");
        }
        else
        {
            logPathImpl.setPathName(pathName);
        }
        if (path == null)
        {
            logPathImpl.setPath("");
        }
        else
        {
            logPathImpl.setPath(path);
        }
        logPathImpl.resetOriginalValues();
        return logPathImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readLong();
        nodeType = objectInput.readLong();
        pathName = objectInput.readUTF();
        path = objectInput.readUTF();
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
    }

    public long companyId;
    public long recId;
    public long nodeType;
    public String pathName;
    public String path;
}