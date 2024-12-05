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
 * {@link com.alepo.se.crm.pc.service.http.PlanServiceOptionsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PlanServiceOptionsSoap implements Serializable
{

    public static PlanServiceOptionsSoap toSoapModel(PlanServiceOptions model)
    {
        PlanServiceOptionsSoap soapModel = new PlanServiceOptionsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPlanServiceOptionIndex(model.getPlanServiceOptionIndex());
        soapModel.setServiceIndex(model.getServiceIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setPlanIndex(model.getPlanIndex());
        return soapModel;
    }


    public static PlanServiceOptionsSoap[] toSoapModels(PlanServiceOptions[] models)
    {
        PlanServiceOptionsSoap[] soapModels = new PlanServiceOptionsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PlanServiceOptionsSoap[][] toSoapModels(PlanServiceOptions[][] models)
    {
        PlanServiceOptionsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PlanServiceOptionsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PlanServiceOptionsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PlanServiceOptionsSoap[] toSoapModels(List<PlanServiceOptions> models)
    {
        List<PlanServiceOptionsSoap> soapModels = new ArrayList<PlanServiceOptionsSoap>(models.size());
        for (PlanServiceOptions model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PlanServiceOptionsSoap[soapModels.size()]);
    }


    public PlanServiceOptionsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _planServiceOptionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPlanServiceOptionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPlanServiceOptionIndex()
    {
        return _planServiceOptionIndex;
    }


    public void setPlanServiceOptionIndex(long planServiceOptionIndex)
    {
        _planServiceOptionIndex = planServiceOptionIndex;
    }


    public long getServiceIndex()
    {
        return _serviceIndex;
    }


    public void setServiceIndex(long serviceIndex)
    {
        _serviceIndex = serviceIndex;
    }


    public long getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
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
    private long _planServiceOptionIndex;
    private long _serviceIndex;
    private long _serviceOptionIndex;
    private long _planIndex;
}