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
 * {@link com.alepo.se.crm.tt.service.http.TTSubcategoryDeptServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class TTSubcategoryDeptSoap implements Serializable
{

    public static TTSubcategoryDeptSoap toSoapModel(TTSubcategoryDept model)
    {
        TTSubcategoryDeptSoap soapModel = new TTSubcategoryDeptSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setTtSubcategoryDeptIndex(model.getTtSubcategoryDeptIndex());
        soapModel.setTtCategoryIndex(model.getTtCategoryIndex());
        soapModel.setTtSubcategoryIndex(model.getTtSubcategoryIndex());
        soapModel.setTtUserGroupIndex(model.getTtUserGroupIndex());
        return soapModel;
    }


    public static TTSubcategoryDeptSoap[] toSoapModels(TTSubcategoryDept[] models)
    {
        TTSubcategoryDeptSoap[] soapModels = new TTSubcategoryDeptSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static TTSubcategoryDeptSoap[][] toSoapModels(TTSubcategoryDept[][] models)
    {
        TTSubcategoryDeptSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new TTSubcategoryDeptSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new TTSubcategoryDeptSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static TTSubcategoryDeptSoap[] toSoapModels(List<TTSubcategoryDept> models)
    {
        List<TTSubcategoryDeptSoap> soapModels = new ArrayList<TTSubcategoryDeptSoap>(models.size());
        for (TTSubcategoryDept model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new TTSubcategoryDeptSoap[soapModels.size()]);
    }


    public TTSubcategoryDeptSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _ttSubcategoryDeptIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setTtSubcategoryDeptIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getTtSubcategoryDeptIndex()
    {
        return _ttSubcategoryDeptIndex;
    }


    public void setTtSubcategoryDeptIndex(long ttSubcategoryDeptIndex)
    {
        _ttSubcategoryDeptIndex = ttSubcategoryDeptIndex;
    }


    public long getTtCategoryIndex()
    {
        return _ttCategoryIndex;
    }


    public void setTtCategoryIndex(long ttCategoryIndex)
    {
        _ttCategoryIndex = ttCategoryIndex;
    }


    public long getTtSubcategoryIndex()
    {
        return _ttSubcategoryIndex;
    }


    public void setTtSubcategoryIndex(long ttSubcategoryIndex)
    {
        _ttSubcategoryIndex = ttSubcategoryIndex;
    }


    public long getTtUserGroupIndex()
    {
        return _ttUserGroupIndex;
    }


    public void setTtUserGroupIndex(long ttUserGroupIndex)
    {
        _ttUserGroupIndex = ttUserGroupIndex;
    }

    private long _companyId;
    private long _ttSubcategoryDeptIndex;
    private long _ttCategoryIndex;
    private long _ttSubcategoryIndex;
    private long _ttUserGroupIndex;
}