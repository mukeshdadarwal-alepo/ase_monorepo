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
 * {@link com.alepo.se.crm.pc.service.http.PromotionalPolicyServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PromotionalPolicySoap implements Serializable
{

    public static PromotionalPolicySoap toSoapModel(PromotionalPolicy model)
    {
        PromotionalPolicySoap soapModel = new PromotionalPolicySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPromotionalPolicyIndex(model.getPromotionalPolicyIndex());
        soapModel.setName(model.getName());
        soapModel.setPromotionalRule(model.getPromotionalRule());
        soapModel.setAction(model.getAction());
        soapModel.setActionData(model.getActionData());
        soapModel.setDescription(model.getDescription());
        soapModel.setPromotionalGlCode(model.getPromotionalGlCode());
        return soapModel;
    }


    public static PromotionalPolicySoap[] toSoapModels(PromotionalPolicy[] models)
    {
        PromotionalPolicySoap[] soapModels = new PromotionalPolicySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PromotionalPolicySoap[][] toSoapModels(PromotionalPolicy[][] models)
    {
        PromotionalPolicySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PromotionalPolicySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PromotionalPolicySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PromotionalPolicySoap[] toSoapModels(List<PromotionalPolicy> models)
    {
        List<PromotionalPolicySoap> soapModels = new ArrayList<PromotionalPolicySoap>(models.size());
        for (PromotionalPolicy model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PromotionalPolicySoap[soapModels.size()]);
    }


    public PromotionalPolicySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _promotionalPolicyIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPromotionalPolicyIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPromotionalPolicyIndex()
    {
        return _promotionalPolicyIndex;
    }


    public void setPromotionalPolicyIndex(long promotionalPolicyIndex)
    {
        _promotionalPolicyIndex = promotionalPolicyIndex;
    }


    public String getName()
    {
        return _name;
    }


    public void setName(String name)
    {
        _name = name;
    }


    public String getPromotionalRule()
    {
        return _promotionalRule;
    }


    public void setPromotionalRule(String promotionalRule)
    {
        _promotionalRule = promotionalRule;
    }


    public int getAction()
    {
        return _action;
    }


    public void setAction(int action)
    {
        _action = action;
    }


    public int getActionData()
    {
        return _actionData;
    }


    public void setActionData(int actionData)
    {
        _actionData = actionData;
    }


    public String getDescription()
    {
        return _description;
    }


    public void setDescription(String description)
    {
        _description = description;
    }


    public int getPromotionalGlCode()
    {
        return _promotionalGlCode;
    }


    public void setPromotionalGlCode(int promotionalGlCode)
    {
        _promotionalGlCode = promotionalGlCode;
    }

    private long _companyId;
    private long _promotionalPolicyIndex;
    private String _name;
    private String _promotionalRule;
    private int _action;
    private int _actionData;
    private String _description;
    private int _promotionalGlCode;
}