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
 * {@link com.alepo.se.crm.pc.service.http.PlanContractMappingServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PlanContractMappingSoap implements Serializable
{

    public static PlanContractMappingSoap toSoapModel(PlanContractMapping model)
    {
        PlanContractMappingSoap soapModel = new PlanContractMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPlanContractMappingIndex(model.getPlanContractMappingIndex());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setContractIndex(model.getContractIndex());
        return soapModel;
    }


    public static PlanContractMappingSoap[] toSoapModels(PlanContractMapping[] models)
    {
        PlanContractMappingSoap[] soapModels = new PlanContractMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PlanContractMappingSoap[][] toSoapModels(PlanContractMapping[][] models)
    {
        PlanContractMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PlanContractMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PlanContractMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PlanContractMappingSoap[] toSoapModels(List<PlanContractMapping> models)
    {
        List<PlanContractMappingSoap> soapModels = new ArrayList<PlanContractMappingSoap>(models.size());
        for (PlanContractMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PlanContractMappingSoap[soapModels.size()]);
    }


    public PlanContractMappingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _planContractMappingIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPlanContractMappingIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPlanContractMappingIndex()
    {
        return _planContractMappingIndex;
    }


    public void setPlanContractMappingIndex(long planContractMappingIndex)
    {
        _planContractMappingIndex = planContractMappingIndex;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }


    public long getContractIndex()
    {
        return _contractIndex;
    }


    public void setContractIndex(long contractIndex)
    {
        _contractIndex = contractIndex;
    }

    private long _companyId;
    private long _planContractMappingIndex;
    private long _planIndex;
    private long _contractIndex;
}