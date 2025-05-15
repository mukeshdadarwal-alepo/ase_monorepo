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

import com.alepo.se.crm.pc.model.PromotionalPolicy;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing PromotionalPolicy in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PromotionalPolicyCacheModel implements CacheModel<PromotionalPolicy>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PromotionalPolicyCacheModel))
        {
            return false;
        }
        PromotionalPolicyCacheModel promotionalPolicyCacheModel = (PromotionalPolicyCacheModel) object;
        if (promotionalPolicyIndex == promotionalPolicyCacheModel.promotionalPolicyIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, promotionalPolicyIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", promotionalPolicyIndex=");
        sb.append(promotionalPolicyIndex);
        sb.append(", name=");
        sb.append(name);
        sb.append(", promotionalRule=");
        sb.append(promotionalRule);
        sb.append(", action=");
        sb.append(action);
        sb.append(", actionData=");
        sb.append(actionData);
        sb.append(", description=");
        sb.append(description);
        sb.append(", promotionalGlCode=");
        sb.append(promotionalGlCode);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PromotionalPolicy toEntityModel()
    {
        PromotionalPolicyImpl promotionalPolicyImpl = new PromotionalPolicyImpl();
        promotionalPolicyImpl.setCompanyId(companyId);
        promotionalPolicyImpl.setPromotionalPolicyIndex(promotionalPolicyIndex);
        if (name == null)
        {
            promotionalPolicyImpl.setName("");
        }
        else
        {
            promotionalPolicyImpl.setName(name);
        }
        if (promotionalRule == null)
        {
            promotionalPolicyImpl.setPromotionalRule("");
        }
        else
        {
            promotionalPolicyImpl.setPromotionalRule(promotionalRule);
        }
        promotionalPolicyImpl.setAction(action);
        promotionalPolicyImpl.setActionData(actionData);
        if (description == null)
        {
            promotionalPolicyImpl.setDescription("");
        }
        else
        {
            promotionalPolicyImpl.setDescription(description);
        }
        promotionalPolicyImpl.setPromotionalGlCode(promotionalGlCode);
        promotionalPolicyImpl.resetOriginalValues();
        return promotionalPolicyImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        promotionalPolicyIndex = objectInput.readLong();
        name = objectInput.readUTF();
        promotionalRule = objectInput.readUTF();
        action = objectInput.readInt();
        actionData = objectInput.readInt();
        description = objectInput.readUTF();
        promotionalGlCode = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(promotionalPolicyIndex);
        if (name == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(name);
        }
        if (promotionalRule == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(promotionalRule);
        }
        objectOutput.writeInt(action);
        objectOutput.writeInt(actionData);
        if (description == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(description);
        }
        objectOutput.writeInt(promotionalGlCode);
    }

    public long companyId;
    public long promotionalPolicyIndex;
    public String name;
    public String promotionalRule;
    public int action;
    public int actionData;
    public String description;
    public int promotionalGlCode;
}