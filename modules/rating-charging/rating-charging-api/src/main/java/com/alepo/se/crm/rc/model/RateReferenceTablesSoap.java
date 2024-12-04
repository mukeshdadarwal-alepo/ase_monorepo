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
package com.alepo.se.crm.rc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.RateReferenceTablesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class RateReferenceTablesSoap implements Serializable
{

    public static RateReferenceTablesSoap toSoapModel(RateReferenceTables model)
    {
        RateReferenceTablesSoap soapModel = new RateReferenceTablesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setRateReferenceTableIndex(model.getRateReferenceTableIndex());
        soapModel.setReferenceTableName(model.getReferenceTableName());
        soapModel.setDescription(model.getDescription());
        return soapModel;
    }


    public static RateReferenceTablesSoap[] toSoapModels(RateReferenceTables[] models)
    {
        RateReferenceTablesSoap[] soapModels = new RateReferenceTablesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static RateReferenceTablesSoap[][] toSoapModels(RateReferenceTables[][] models)
    {
        RateReferenceTablesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new RateReferenceTablesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new RateReferenceTablesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static RateReferenceTablesSoap[] toSoapModels(List<RateReferenceTables> models)
    {
        List<RateReferenceTablesSoap> soapModels = new ArrayList<RateReferenceTablesSoap>(models.size());
        for (RateReferenceTables model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new RateReferenceTablesSoap[soapModels.size()]);
    }


    public RateReferenceTablesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _rateReferenceTableIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setRateReferenceTableIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getRateReferenceTableIndex()
    {
        return _rateReferenceTableIndex;
    }


    public void setRateReferenceTableIndex(long rateReferenceTableIndex)
    {
        _rateReferenceTableIndex = rateReferenceTableIndex;
    }


    public String getReferenceTableName()
    {
        return _referenceTableName;
    }


    public void setReferenceTableName(String referenceTableName)
    {
        _referenceTableName = referenceTableName;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }

    private long _companyId;
    private long _rateReferenceTableIndex;
    private String _referenceTableName;
    private String _description;
}