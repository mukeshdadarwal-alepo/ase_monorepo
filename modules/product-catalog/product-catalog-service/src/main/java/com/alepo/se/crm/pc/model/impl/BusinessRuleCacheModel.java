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
package com.alepo.se.crm.pc.model.impl;

import com.alepo.se.crm.pc.model.BusinessRule;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing BusinessRule in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class BusinessRuleCacheModel implements CacheModel<BusinessRule>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof BusinessRuleCacheModel))
        {
            return false;
        }
        BusinessRuleCacheModel businessRuleCacheModel = (BusinessRuleCacheModel) object;
        if (businessRuleIndex == businessRuleCacheModel.businessRuleIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, businessRuleIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", businessRuleIndex=");
        sb.append(businessRuleIndex);
        sb.append(", ruleId=");
        sb.append(ruleId);
        sb.append(", ruleName=");
        sb.append(ruleName);
        sb.append(", ruleDescription=");
        sb.append(ruleDescription);
        sb.append(", ruleCategory=");
        sb.append(ruleCategory);
        sb.append(", attributeName=");
        sb.append(attributeName);
        sb.append(", operator=");
        sb.append(operator);
        sb.append(", value=");
        sb.append(value);
        sb.append(", valueType=");
        sb.append(valueType);
        sb.append(", ruleStatus=");
        sb.append(ruleStatus);
        sb.append(", createDate=");
        sb.append(createDate);
        sb.append(", modifiedDate=");
        sb.append(modifiedDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public BusinessRule toEntityModel()
    {
        BusinessRuleImpl businessRuleImpl = new BusinessRuleImpl();
        businessRuleImpl.setCompanyId(companyId);
        businessRuleImpl.setBusinessRuleIndex(businessRuleIndex);
        if (ruleId == null)
        {
            businessRuleImpl.setRuleId("");
        }
        else
        {
            businessRuleImpl.setRuleId(ruleId);
        }
        if (ruleName == null)
        {
            businessRuleImpl.setRuleName("");
        }
        else
        {
            businessRuleImpl.setRuleName(ruleName);
        }
        if (ruleDescription == null)
        {
            businessRuleImpl.setRuleDescription("");
        }
        else
        {
            businessRuleImpl.setRuleDescription(ruleDescription);
        }
        if (ruleCategory == null)
        {
            businessRuleImpl.setRuleCategory("");
        }
        else
        {
            businessRuleImpl.setRuleCategory(ruleCategory);
        }
        if (attributeName == null)
        {
            businessRuleImpl.setAttributeName("");
        }
        else
        {
            businessRuleImpl.setAttributeName(attributeName);
        }
        if (operator == null)
        {
            businessRuleImpl.setOperator("");
        }
        else
        {
            businessRuleImpl.setOperator(operator);
        }
        if (value == null)
        {
            businessRuleImpl.setValue("");
        }
        else
        {
            businessRuleImpl.setValue(value);
        }
        if (valueType == null)
        {
            businessRuleImpl.setValueType("");
        }
        else
        {
            businessRuleImpl.setValueType(valueType);
        }
        if (ruleStatus == null)
        {
            businessRuleImpl.setRuleStatus("");
        }
        else
        {
            businessRuleImpl.setRuleStatus(ruleStatus);
        }
        if (createDate == Long.MIN_VALUE)
        {
            businessRuleImpl.setCreateDate(null);
        }
        else
        {
            businessRuleImpl.setCreateDate(new Date(createDate));
        }
        if (modifiedDate == Long.MIN_VALUE)
        {
            businessRuleImpl.setModifiedDate(null);
        }
        else
        {
            businessRuleImpl.setModifiedDate(new Date(modifiedDate));
        }
        businessRuleImpl.resetOriginalValues();
        return businessRuleImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        businessRuleIndex = objectInput.readLong();
        ruleId = objectInput.readUTF();
        ruleName = objectInput.readUTF();
        ruleDescription = objectInput.readUTF();
        ruleCategory = objectInput.readUTF();
        attributeName = objectInput.readUTF();
        operator = objectInput.readUTF();
        value = objectInput.readUTF();
        valueType = objectInput.readUTF();
        ruleStatus = objectInput.readUTF();
        createDate = objectInput.readLong();
        modifiedDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(businessRuleIndex);
        if (ruleId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleId);
        }
        if (ruleName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleName);
        }
        if (ruleDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleDescription);
        }
        if (ruleCategory == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleCategory);
        }
        if (attributeName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(attributeName);
        }
        if (operator == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(operator);
        }
        if (value == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(value);
        }
        if (valueType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(valueType);
        }
        if (ruleStatus == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ruleStatus);
        }
        objectOutput.writeLong(createDate);
        objectOutput.writeLong(modifiedDate);
    }

    public long companyId;
    public long businessRuleIndex;
    public String ruleId;
    public String ruleName;
    public String ruleDescription;
    public String ruleCategory;
    public String attributeName;
    public String operator;
    public String value;
    public String valueType;
    public String ruleStatus;
    public long createDate;
    public long modifiedDate;
}