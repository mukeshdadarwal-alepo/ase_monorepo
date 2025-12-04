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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.pc.service.http.PlanBusinessRuleMappingServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PlanBusinessRuleMappingSoap implements Serializable
{

    public static PlanBusinessRuleMappingSoap toSoapModel(PlanBusinessRuleMapping model)
    {
        PlanBusinessRuleMappingSoap soapModel = new PlanBusinessRuleMappingSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPlanRuleMappingIndex(model.getPlanRuleMappingIndex());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setBusinessRuleIndex(model.getBusinessRuleIndex());
        soapModel.setRuleCombinationLogic(model.getRuleCombinationLogic());
        soapModel.setPriority(model.getPriority());
        soapModel.setCreateDate(model.getCreateDate());
        return soapModel;
    }


    public static PlanBusinessRuleMappingSoap[] toSoapModels(PlanBusinessRuleMapping[] models)
    {
        PlanBusinessRuleMappingSoap[] soapModels = new PlanBusinessRuleMappingSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PlanBusinessRuleMappingSoap[][] toSoapModels(PlanBusinessRuleMapping[][] models)
    {
        PlanBusinessRuleMappingSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PlanBusinessRuleMappingSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PlanBusinessRuleMappingSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PlanBusinessRuleMappingSoap[] toSoapModels(List<PlanBusinessRuleMapping> models)
    {
        List<PlanBusinessRuleMappingSoap> soapModels = new ArrayList<PlanBusinessRuleMappingSoap>(models.size());
        for (PlanBusinessRuleMapping model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PlanBusinessRuleMappingSoap[soapModels.size()]);
    }


    public PlanBusinessRuleMappingSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _planRuleMappingIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPlanRuleMappingIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPlanRuleMappingIndex()
    {
        return _planRuleMappingIndex;
    }


    public void setPlanRuleMappingIndex(long planRuleMappingIndex)
    {
        _planRuleMappingIndex = planRuleMappingIndex;
    }


    public long getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(long planIndex)
    {
        _planIndex = planIndex;
    }


    public long getBusinessRuleIndex()
    {
        return _businessRuleIndex;
    }


    public void setBusinessRuleIndex(long businessRuleIndex)
    {
        _businessRuleIndex = businessRuleIndex;
    }


    public String getRuleCombinationLogic()
    {
        return _ruleCombinationLogic;
    }


    public void setRuleCombinationLogic(String ruleCombinationLogic)
    {
        _ruleCombinationLogic = ruleCombinationLogic;
    }


    public int getPriority()
    {
        return _priority;
    }


    public void setPriority(int priority)
    {
        _priority = priority;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }

    private long _companyId;
    private long _planRuleMappingIndex;
    private long _planIndex;
    private long _businessRuleIndex;
    private String _ruleCombinationLogic;
    private int _priority;
    private Date _createDate;
}