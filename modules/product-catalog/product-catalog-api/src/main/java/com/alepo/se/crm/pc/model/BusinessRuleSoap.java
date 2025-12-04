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
 * {@link com.alepo.se.crm.pc.service.http.BusinessRuleServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class BusinessRuleSoap implements Serializable
{

    public static BusinessRuleSoap toSoapModel(BusinessRule model)
    {
        BusinessRuleSoap soapModel = new BusinessRuleSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setBusinessRuleIndex(model.getBusinessRuleIndex());
        soapModel.setRuleId(model.getRuleId());
        soapModel.setRuleName(model.getRuleName());
        soapModel.setRuleDescription(model.getRuleDescription());
        soapModel.setRuleCategory(model.getRuleCategory());
        soapModel.setAttributeName(model.getAttributeName());
        soapModel.setOperator(model.getOperator());
        soapModel.setValue(model.getValue());
        soapModel.setValueType(model.getValueType());
        soapModel.setRuleStatus(model.getRuleStatus());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setModifiedDate(model.getModifiedDate());
        return soapModel;
    }


    public static BusinessRuleSoap[] toSoapModels(BusinessRule[] models)
    {
        BusinessRuleSoap[] soapModels = new BusinessRuleSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static BusinessRuleSoap[][] toSoapModels(BusinessRule[][] models)
    {
        BusinessRuleSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new BusinessRuleSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new BusinessRuleSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static BusinessRuleSoap[] toSoapModels(List<BusinessRule> models)
    {
        List<BusinessRuleSoap> soapModels = new ArrayList<BusinessRuleSoap>(models.size());
        for (BusinessRule model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new BusinessRuleSoap[soapModels.size()]);
    }


    public BusinessRuleSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _businessRuleIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setBusinessRuleIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getBusinessRuleIndex()
    {
        return _businessRuleIndex;
    }


    public void setBusinessRuleIndex(long businessRuleIndex)
    {
        _businessRuleIndex = businessRuleIndex;
    }


    public String getRuleId()
    {
        return _ruleId;
    }


    public void setRuleId(String ruleId)
    {
        _ruleId = ruleId;
    }


    public String getRuleName()
    {
        return _ruleName;
    }


    public void setRuleName(String ruleName)
    {
        _ruleName = ruleName;
    }


    public String getRuleDescription()
    {
        return _ruleDescription;
    }


    public void setRuleDescription(String ruleDescription)
    {
        _ruleDescription = ruleDescription;
    }


    public String getRuleCategory()
    {
        return _ruleCategory;
    }


    public void setRuleCategory(String ruleCategory)
    {
        _ruleCategory = ruleCategory;
    }


    public String getAttributeName()
    {
        return _attributeName;
    }


    public void setAttributeName(String attributeName)
    {
        _attributeName = attributeName;
    }


    public String getOperator()
    {
        return _operator;
    }


    public void setOperator(String operator)
    {
        _operator = operator;
    }


    public String getValue()
    {
        return _value;
    }


    public void setValue(String value)
    {
        _value = value;
    }


    public String getValueType()
    {
        return _valueType;
    }


    public void setValueType(String valueType)
    {
        _valueType = valueType;
    }


    public String getRuleStatus()
    {
        return _ruleStatus;
    }


    public void setRuleStatus(String ruleStatus)
    {
        _ruleStatus = ruleStatus;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public Date getModifiedDate()
    {
        return _modifiedDate;
    }


    public void setModifiedDate(Date modifiedDate)
    {
        _modifiedDate = modifiedDate;
    }

    private long _companyId;
    private long _businessRuleIndex;
    private String _ruleId;
    private String _ruleName;
    private String _ruleDescription;
    private String _ruleCategory;
    private String _attributeName;
    private String _operator;
    private String _value;
    private String _valueType;
    private String _ruleStatus;
    private Date _createDate;
    private Date _modifiedDate;
}