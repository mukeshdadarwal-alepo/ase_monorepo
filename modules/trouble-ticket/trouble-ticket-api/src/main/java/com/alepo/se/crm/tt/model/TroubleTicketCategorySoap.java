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
package com.alepo.se.crm.tt.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.TroubleTicketCategoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TroubleTicketCategorySoap implements Serializable
{

    public static TroubleTicketCategorySoap toSoapModel(TroubleTicketCategory model)
    {
        TroubleTicketCategorySoap soapModel = new TroubleTicketCategorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTtCategoryIndex(model.getTtCategoryIndex());
        soapModel.setTtType(model.getTtType());
        soapModel.setTtCategoryName(model.getTtCategoryName());
        soapModel.setTtCategoryDescription(model.getTtCategoryDescription());
        soapModel.setTtApplicableFor(model.getTtApplicableFor());
        return soapModel;
    }


    public static TroubleTicketCategorySoap[] toSoapModels(TroubleTicketCategory[] models)
    {
        TroubleTicketCategorySoap[] soapModels = new TroubleTicketCategorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TroubleTicketCategorySoap[][] toSoapModels(TroubleTicketCategory[][] models)
    {
        TroubleTicketCategorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TroubleTicketCategorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TroubleTicketCategorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TroubleTicketCategorySoap[] toSoapModels(List<TroubleTicketCategory> models)
    {
        List<TroubleTicketCategorySoap> soapModels = new ArrayList<TroubleTicketCategorySoap>(models.size());
        for (TroubleTicketCategory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TroubleTicketCategorySoap[soapModels.size()]);
    }


    public TroubleTicketCategorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ttCategoryIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTtCategoryIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTtCategoryIndex()
    {
        return _ttCategoryIndex;
    }


    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        _ttCategoryIndex = ttCategoryIndex;
    }


    public String getTtType()
    {
        return _ttType;
    }


    public void setTtType(String ttType)
    {
        _ttType = ttType;
    }


    public String getTtCategoryName()
    {
        return _ttCategoryName;
    }


    public void setTtCategoryName(String ttCategoryName)
    {
        _ttCategoryName = ttCategoryName;
    }


    public String getTtCategoryDescription()
    {
        return _ttCategoryDescription;
    }


    public void setTtCategoryDescription(String ttCategoryDescription)
    {
        _ttCategoryDescription = ttCategoryDescription;
    }


    public String getTtApplicableFor()
    {
        return _ttApplicableFor;
    }


    public void setTtApplicableFor(String ttApplicableFor)
    {
        _ttApplicableFor = ttApplicableFor;
    }

    private long _companyId;
    private long _ttCategoryIndex;
    private String _ttType;
    private String _ttCategoryName;
    private String _ttCategoryDescription;
    private String _ttApplicableFor;
}