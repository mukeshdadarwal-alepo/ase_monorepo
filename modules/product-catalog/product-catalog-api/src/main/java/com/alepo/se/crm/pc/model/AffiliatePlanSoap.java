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
 * {@link com.alepo.se.crm.pc.service.http.AffiliatePlanServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class AffiliatePlanSoap implements Serializable
{

    public static AffiliatePlanSoap toSoapModel(AffiliatePlan model)
    {
        AffiliatePlanSoap soapModel = new AffiliatePlanSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setAffiliatePlanIndex(model.getAffiliatePlanIndex());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setPlanIndex(model.getPlanIndex());
        return soapModel;
    }


    public static AffiliatePlanSoap[] toSoapModels(AffiliatePlan[] models)
    {
        AffiliatePlanSoap[] soapModels = new AffiliatePlanSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static AffiliatePlanSoap[][] toSoapModels(AffiliatePlan[][] models)
    {
        AffiliatePlanSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new AffiliatePlanSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new AffiliatePlanSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static AffiliatePlanSoap[] toSoapModels(List<AffiliatePlan> models)
    {
        List<AffiliatePlanSoap> soapModels = new ArrayList<AffiliatePlanSoap>(models.size());
        for (AffiliatePlan model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new AffiliatePlanSoap[soapModels.size()]);
    }


    public AffiliatePlanSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _affiliatePlanIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setAffiliatePlanIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getAffiliatePlanIndex()
    {
        return _affiliatePlanIndex;
    }


    public void setAffiliatePlanIndex(long affiliatePlanIndex)
    {
        _affiliatePlanIndex = affiliatePlanIndex;
    }


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }

    private long _companyId;
    private long _affiliatePlanIndex;
    private long _affiliateIndex;
    private long _planIndex;
}