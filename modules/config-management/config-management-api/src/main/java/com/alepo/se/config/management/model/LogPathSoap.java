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
package com.alepo.se.config.management.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.config.management.service.http.LogPathServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class LogPathSoap implements Serializable
{

    public static LogPathSoap toSoapModel(LogPath model)
    {
        LogPathSoap soapModel = new LogPathSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setNodeType(model.getNodeType());
        soapModel.setPathName(model.getPathName());
        soapModel.setPath(model.getPath());
        return soapModel;
    }


    public static LogPathSoap[] toSoapModels(LogPath[] models)
    {
        LogPathSoap[] soapModels = new LogPathSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static LogPathSoap[][] toSoapModels(LogPath[][] models)
    {
        LogPathSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new LogPathSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new LogPathSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static LogPathSoap[] toSoapModels(List<LogPath> models)
    {
        List<LogPathSoap> soapModels = new ArrayList<LogPathSoap>(models.size());
        for (LogPath model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new LogPathSoap[soapModels.size()]);
    }


    public LogPathSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _recId;
    }


    public void setPrimaryKey(long pk)
    {
        setRecId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRecId()
    {
        return _recId;
    }


    public void setRecId(long recId)
    {
        _recId = recId;
    }


    public long getNodeType()
    {
        return _nodeType;
    }


    public void setNodeType(long nodeType)
    {
        _nodeType = nodeType;
    }


    public String getPathName()
    {
        return _pathName;
    }


    public void setPathName(String pathName)
    {
        _pathName = pathName;
    }


    public String getPath()
    {
        return _path;
    }


    public void setPath(String path)
    {
        _path = path;
    }

    private long _companyId;
    private long _recId;
    private long _nodeType;
    private String _pathName;
    private String _path;
}