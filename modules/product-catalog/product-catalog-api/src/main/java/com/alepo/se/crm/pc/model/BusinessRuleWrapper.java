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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link BusinessRule}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessRule
 * @generated
 */
public class BusinessRuleWrapper extends BaseModelWrapper<BusinessRule> implements BusinessRule, ModelWrapper<BusinessRule>
{

    public BusinessRuleWrapper(BusinessRule businessRule)
    {
        super(businessRule);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("businessRuleIndex", getBusinessRuleIndex());
        attributes.put("ruleId", getRuleId());
        attributes.put("ruleName", getRuleName());
        attributes.put("ruleDescription", getRuleDescription());
        attributes.put("ruleCategory", getRuleCategory());
        attributes.put("attributeName", getAttributeName());
        attributes.put("operator", getOperator());
        attributes.put("value", getValue());
        attributes.put("valueType", getValueType());
        attributes.put("ruleStatus", getRuleStatus());
        attributes.put("createDate", getCreateDate());
        attributes.put("modifiedDate", getModifiedDate());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long businessRuleIndex = (Long) attributes.get("businessRuleIndex");
        if (businessRuleIndex != null)
        {
            setBusinessRuleIndex(businessRuleIndex);
        }
        String ruleId = (String) attributes.get("ruleId");
        if (ruleId != null)
        {
            setRuleId(ruleId);
        }
        String ruleName = (String) attributes.get("ruleName");
        if (ruleName != null)
        {
            setRuleName(ruleName);
        }
        String ruleDescription = (String) attributes.get("ruleDescription");
        if (ruleDescription != null)
        {
            setRuleDescription(ruleDescription);
        }
        String ruleCategory = (String) attributes.get("ruleCategory");
        if (ruleCategory != null)
        {
            setRuleCategory(ruleCategory);
        }
        String attributeName = (String) attributes.get("attributeName");
        if (attributeName != null)
        {
            setAttributeName(attributeName);
        }
        String operator = (String) attributes.get("operator");
        if (operator != null)
        {
            setOperator(operator);
        }
        String value = (String) attributes.get("value");
        if (value != null)
        {
            setValue(value);
        }
        String valueType = (String) attributes.get("valueType");
        if (valueType != null)
        {
            setValueType(valueType);
        }
        String ruleStatus = (String) attributes.get("ruleStatus");
        if (ruleStatus != null)
        {
            setRuleStatus(ruleStatus);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Date modifiedDate = (Date) attributes.get("modifiedDate");
        if (modifiedDate != null)
        {
            setModifiedDate(modifiedDate);
        }
    }


    /**
     * Returns the attribute name of this business rule.
     *
     * @return the attribute name of this business rule
     */
    @Override
    public String getAttributeName()
    {
        return model.getAttributeName();
    }


    /**
     * Returns the business rule index of this business rule.
     *
     * @return the business rule index of this business rule
     */
    @Override
    public long getBusinessRuleIndex()
    {
        return model.getBusinessRuleIndex();
    }


    /**
     * Returns the company ID of this business rule.
     *
     * @return the company ID of this business rule
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this business rule.
     *
     * @return the create date of this business rule
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the modified date of this business rule.
     *
     * @return the modified date of this business rule
     */
    @Override
    public Date getModifiedDate()
    {
        return model.getModifiedDate();
    }


    /**
     * Returns the operator of this business rule.
     *
     * @return the operator of this business rule
     */
    @Override
    public String getOperator()
    {
        return model.getOperator();
    }


    /**
     * Returns the primary key of this business rule.
     *
     * @return the primary key of this business rule
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rule category of this business rule.
     *
     * @return the rule category of this business rule
     */
    @Override
    public String getRuleCategory()
    {
        return model.getRuleCategory();
    }


    /**
     * Returns the rule description of this business rule.
     *
     * @return the rule description of this business rule
     */
    @Override
    public String getRuleDescription()
    {
        return model.getRuleDescription();
    }


    /**
     * Returns the rule ID of this business rule.
     *
     * @return the rule ID of this business rule
     */
    @Override
    public String getRuleId()
    {
        return model.getRuleId();
    }


    /**
     * Returns the rule name of this business rule.
     *
     * @return the rule name of this business rule
     */
    @Override
    public String getRuleName()
    {
        return model.getRuleName();
    }


    /**
     * Returns the rule status of this business rule.
     *
     * @return the rule status of this business rule
     */
    @Override
    public String getRuleStatus()
    {
        return model.getRuleStatus();
    }


    /**
     * Returns the value of this business rule.
     *
     * @return the value of this business rule
     */
    @Override
    public String getValue()
    {
        return model.getValue();
    }


    /**
     * Returns the value type of this business rule.
     *
     * @return the value type of this business rule
     */
    @Override
    public String getValueType()
    {
        return model.getValueType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the attribute name of this business rule.
     *
     * @param attributeName the attribute name of this business rule
     */
    @Override
    public void setAttributeName(String attributeName)
    {
        model.setAttributeName(attributeName);
    }


    /**
     * Sets the business rule index of this business rule.
     *
     * @param businessRuleIndex the business rule index of this business rule
     */
    @Override
    public void setBusinessRuleIndex(long businessRuleIndex)
    {
        model.setBusinessRuleIndex(businessRuleIndex);
    }


    /**
     * Sets the company ID of this business rule.
     *
     * @param companyId the company ID of this business rule
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this business rule.
     *
     * @param createDate the create date of this business rule
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the modified date of this business rule.
     *
     * @param modifiedDate the modified date of this business rule
     */
    @Override
    public void setModifiedDate(Date modifiedDate)
    {
        model.setModifiedDate(modifiedDate);
    }


    /**
     * Sets the operator of this business rule.
     *
     * @param operator the operator of this business rule
     */
    @Override
    public void setOperator(String operator)
    {
        model.setOperator(operator);
    }


    /**
     * Sets the primary key of this business rule.
     *
     * @param primaryKey the primary key of this business rule
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rule category of this business rule.
     *
     * @param ruleCategory the rule category of this business rule
     */
    @Override
    public void setRuleCategory(String ruleCategory)
    {
        model.setRuleCategory(ruleCategory);
    }


    /**
     * Sets the rule description of this business rule.
     *
     * @param ruleDescription the rule description of this business rule
     */
    @Override
    public void setRuleDescription(String ruleDescription)
    {
        model.setRuleDescription(ruleDescription);
    }


    /**
     * Sets the rule ID of this business rule.
     *
     * @param ruleId the rule ID of this business rule
     */
    @Override
    public void setRuleId(String ruleId)
    {
        model.setRuleId(ruleId);
    }


    /**
     * Sets the rule name of this business rule.
     *
     * @param ruleName the rule name of this business rule
     */
    @Override
    public void setRuleName(String ruleName)
    {
        model.setRuleName(ruleName);
    }


    /**
     * Sets the rule status of this business rule.
     *
     * @param ruleStatus the rule status of this business rule
     */
    @Override
    public void setRuleStatus(String ruleStatus)
    {
        model.setRuleStatus(ruleStatus);
    }


    /**
     * Sets the value of this business rule.
     *
     * @param value the value of this business rule
     */
    @Override
    public void setValue(String value)
    {
        model.setValue(value);
    }


    /**
     * Sets the value type of this business rule.
     *
     * @param valueType the value type of this business rule
     */
    @Override
    public void setValueType(String valueType)
    {
        model.setValueType(valueType);
    }


    @Override
    protected BusinessRuleWrapper wrap(BusinessRule businessRule)
    {
        return new BusinessRuleWrapper(businessRule);
    }
}