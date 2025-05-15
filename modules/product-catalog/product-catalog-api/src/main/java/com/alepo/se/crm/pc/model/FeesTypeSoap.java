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
package com.alepo.se.crm.pc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.FeesTypeServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class FeesTypeSoap implements Serializable
{

    public static FeesTypeSoap toSoapModel(FeesType model)
    {
        FeesTypeSoap soapModel = new FeesTypeSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setFeeTypeIndex(model.getFeeTypeIndex());
        soapModel.setName(model.getName());
        soapModel.setDescription(model.getDescription());
        soapModel.setGlCode(model.getGlCode());
        soapModel.setFeeCategory(model.getFeeCategory());
        return soapModel;
    }


    public static FeesTypeSoap[] toSoapModels(FeesType[] models)
    {
        FeesTypeSoap[] soapModels = new FeesTypeSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static FeesTypeSoap[][] toSoapModels(FeesType[][] models)
    {
        FeesTypeSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new FeesTypeSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new FeesTypeSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static FeesTypeSoap[] toSoapModels(List<FeesType> models)
    {
        List<FeesTypeSoap> soapModels = new ArrayList<FeesTypeSoap>(models.size());
        for (FeesType model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new FeesTypeSoap[soapModels.size()]);
    }


    public FeesTypeSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _feeTypeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setFeeTypeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getFeeTypeIndex()
    {
        return _feeTypeIndex;
    }


    public void setFeeTypeIndex(long feeTypeIndex)
    {
        _feeTypeIndex = feeTypeIndex;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getGlCode()
    {
        return _glCode;
    }


    public void setGlCode(int glCode)
    {
        _glCode = glCode;
    }


    public int getFeeCategory()
    {
        return _feeCategory;
    }


    public void setFeeCategory(int feeCategory)
    {
        _feeCategory = feeCategory;
    }

    private long _companyId;
    private long _feeTypeIndex;
    private String _name;
    private String _description;
    private int _glCode;
    private int _feeCategory;
}