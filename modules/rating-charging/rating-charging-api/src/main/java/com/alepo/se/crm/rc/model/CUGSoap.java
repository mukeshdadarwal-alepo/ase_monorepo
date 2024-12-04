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
 * {@link com.alepo.se.crm.rc.service.http.CUGServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CUGSoap implements Serializable
{

    public static CUGSoap toSoapModel(CUG model)
    {
        CUGSoap soapModel = new CUGSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setCugIndex(model.getCugIndex());
        soapModel.setCugId(model.getCugId());
        soapModel.setRatingIdentifier(model.getRatingIdentifier());
        soapModel.setBillingGroupId(model.getBillingGroupId());
        soapModel.setCugDescription(model.getCugDescription());
        return soapModel;
    }


    public static CUGSoap[] toSoapModels(CUG[] models)
    {
        CUGSoap[] soapModels = new CUGSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CUGSoap[][] toSoapModels(CUG[][] models)
    {
        CUGSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CUGSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CUGSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CUGSoap[] toSoapModels(List<CUG> models)
    {
        List<CUGSoap> soapModels = new ArrayList<CUGSoap>(models.size());
        for (CUG model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CUGSoap[soapModels.size()]);
    }


    public CUGSoap()
    {
    }


    public String getPrimaryKey()
    {
        return _cugId;
    }


    public void setPrimaryKey(String pk)
    {
        setCugId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getCugIndex()
    {
        return _cugIndex;
    }


    public void setCugIndex(long cugIndex)
    {
        _cugIndex = cugIndex;
    }


    public String getCugId()
    {
        return _cugId;
    }


    public void setCugId(String cugId)
    {
        _cugId = cugId;
    }


    public String getRatingIdentifier()
    {
        return _ratingIdentifier;
    }


    public void setRatingIdentifier(String ratingIdentifier)
    {
        _ratingIdentifier = ratingIdentifier;
    }


    public Integer getBillingGroupId()
    {
        return _billingGroupId;
    }


    public void setBillingGroupId(Integer billingGroupId)
    {
        _billingGroupId = billingGroupId;
    }


    public String getCugDescription()
    {
        return _cugDescription;
    }


    public void setCugDescription(String cugDescription)
    {
        _cugDescription = cugDescription;
    }

    private long _companyId;
    private long _cugIndex;
    private String _cugId;
    private String _ratingIdentifier;
    private Integer _billingGroupId;
    private String _cugDescription;
}