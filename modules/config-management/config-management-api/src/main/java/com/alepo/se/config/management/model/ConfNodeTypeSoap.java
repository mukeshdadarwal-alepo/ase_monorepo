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
 * {@link com.alepo.se.config.management.service.http.ConfNodeTypeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ConfNodeTypeSoap implements Serializable
{

    public static ConfNodeTypeSoap toSoapModel(ConfNodeType model)
    {
        ConfNodeTypeSoap soapModel = new ConfNodeTypeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRecId(model.getRecId());
        soapModel.setTypeName(model.getTypeName());
        soapModel.setDescription(model.getDescription());
        soapModel.setParams(model.getParams());
        soapModel.setInstallationPath(model.getInstallationPath());
        return soapModel;
    }


    public static ConfNodeTypeSoap[] toSoapModels(ConfNodeType[] models)
    {
        ConfNodeTypeSoap[] soapModels = new ConfNodeTypeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ConfNodeTypeSoap[][] toSoapModels(ConfNodeType[][] models)
    {
        ConfNodeTypeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ConfNodeTypeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ConfNodeTypeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ConfNodeTypeSoap[] toSoapModels(List<ConfNodeType> models)
    {
        List<ConfNodeTypeSoap> soapModels = new ArrayList<ConfNodeTypeSoap>(models.size());
        for (ConfNodeType model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ConfNodeTypeSoap[soapModels.size()]);
    }


    public ConfNodeTypeSoap()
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


    public String getTypeName()
    {
        return _typeName;
    }


    public void setTypeName(String typeName)
    {
        _typeName = typeName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public String getParams()
    {
        return _params;
    }


    public void setParams(String params)
    {
        _params = params;
    }


    public String getInstallationPath()
    {
        return _installationPath;
    }


    public void setInstallationPath(String installationPath)
    {
        _installationPath = installationPath;
    }

    private long _companyId;
    private long _recId;
    private String _typeName;
    private String _description;
    private String _params;
    private String _installationPath;
}