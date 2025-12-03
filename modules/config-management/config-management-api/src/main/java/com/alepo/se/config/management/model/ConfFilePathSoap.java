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
 * {@link com.alepo.se.config.management.service.http.ConfFilePathServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ConfFilePathSoap implements Serializable
{

    public static ConfFilePathSoap toSoapModel(ConfFilePath model)
    {
        ConfFilePathSoap soapModel = new ConfFilePathSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setNodeType(model.getNodeType());
        soapModel.setPathName(model.getPathName());
        soapModel.setPath(model.getPath());
        soapModel.setIsGlobal(model.getIsGlobal());
        soapModel.setOperationIds(model.getOperationIds());
        soapModel.setIsHidden(model.getIsHidden());
        soapModel.setIsSpecial(model.getIsSpecial());
        return soapModel;
    }


    public static ConfFilePathSoap[] toSoapModels(ConfFilePath[] models)
    {
        ConfFilePathSoap[] soapModels = new ConfFilePathSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ConfFilePathSoap[][] toSoapModels(ConfFilePath[][] models)
    {
        ConfFilePathSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ConfFilePathSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ConfFilePathSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ConfFilePathSoap[] toSoapModels(List<ConfFilePath> models)
    {
        List<ConfFilePathSoap> soapModels = new ArrayList<ConfFilePathSoap>(models.size());
        for (ConfFilePath model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ConfFilePathSoap[soapModels.size()]);
    }


    public ConfFilePathSoap()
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


    public int getIsGlobal()
    {
        return _isGlobal;
    }


    public void setIsGlobal(int isGlobal)
    {
        _isGlobal = isGlobal;
    }


    public String getOperationIds()
    {
        return _operationIds;
    }


    public void setOperationIds(String operationIds)
    {
        _operationIds = operationIds;
    }


    public int getIsHidden()
    {
        return _isHidden;
    }


    public void setIsHidden(int isHidden)
    {
        _isHidden = isHidden;
    }


    public int getIsSpecial()
    {
        return _isSpecial;
    }


    public void setIsSpecial(int isSpecial)
    {
        _isSpecial = isSpecial;
    }

    private long _companyId;
    private long _recId;
    private long _nodeType;
    private String _pathName;
    private String _path;
    private int _isGlobal;
    private String _operationIds;
    private int _isHidden;
    private int _isSpecial;
}