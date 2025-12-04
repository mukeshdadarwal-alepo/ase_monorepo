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
package com.alepo.se.crm.subscriber.model;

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
public class CustomQuerySoap implements Serializable
{

    public static CustomQuerySoap toSoapModel(CustomQuery model)
    {
        CustomQuerySoap soapModel = new CustomQuerySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setQueryId(model.getQueryId());
        return soapModel;
    }


    public static CustomQuerySoap[] toSoapModels(CustomQuery[] models)
    {
        CustomQuerySoap[] soapModels = new CustomQuerySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CustomQuerySoap[][] toSoapModels(CustomQuery[][] models)
    {
        CustomQuerySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CustomQuerySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CustomQuerySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CustomQuerySoap[] toSoapModels(List<CustomQuery> models)
    {
        List<CustomQuerySoap> soapModels = new ArrayList<CustomQuerySoap>(models.size());
        for (CustomQuery model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CustomQuerySoap[soapModels.size()]);
    }


    public CustomQuerySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _queryId;
    }


    public void setPrimaryKey(long pk)
    {
        setQueryId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getQueryId()
    {
        return _queryId;
    }


    public void setQueryId(long queryId)
    {
        _queryId = queryId;
    }

    private long _companyId;
    private long _queryId;
}