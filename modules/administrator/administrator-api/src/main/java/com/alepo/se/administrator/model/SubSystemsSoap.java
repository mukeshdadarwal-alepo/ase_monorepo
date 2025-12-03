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
package com.alepo.se.administrator.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubSystemsSoap implements Serializable
{

    public static SubSystemsSoap toSoapModel(SubSystems model)
    {
        SubSystemsSoap soapModel = new SubSystemsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSubSystemIndex(model.getSubSystemIndex());
        soapModel.setSubSystemId(model.getSubSystemId());
        soapModel.setSubSystemType(model.getSubSystemType());
        return soapModel;
    }


    public static SubSystemsSoap[] toSoapModels(SubSystems[] models)
    {
        SubSystemsSoap[] soapModels = new SubSystemsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubSystemsSoap[][] toSoapModels(SubSystems[][] models)
    {
        SubSystemsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubSystemsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubSystemsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubSystemsSoap[] toSoapModels(List<SubSystems> models)
    {
        List<SubSystemsSoap> soapModels = new ArrayList<SubSystemsSoap>(models.size());
        for (SubSystems model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubSystemsSoap[soapModels.size()]);
    }


    public SubSystemsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _subSystemIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setSubSystemIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSubSystemIndex()
    {
        return _subSystemIndex;
    }


    public void setSubSystemIndex(long subSystemIndex)
    {
        _subSystemIndex = subSystemIndex;
    }


    public String getSubSystemId()
    {
        return _subSystemId;
    }


    public void setSubSystemId(String subSystemId)
    {
        _subSystemId = subSystemId;
    }


    public String getSubSystemType()
    {
        return _subSystemType;
    }


    public void setSubSystemType(String subSystemType)
    {
        _subSystemType = subSystemType;
    }

    private long _companyId;
    private long _subSystemIndex;
    private String _subSystemId;
    private String _subSystemType;
}