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
package com.alepo.se.administrator.model.impl;

import com.alepo.se.administrator.model.CustomFieldsEntity;
import com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing CustomFieldsEntity in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CustomFieldsEntityCacheModel implements CacheModel<CustomFieldsEntity>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CustomFieldsEntityCacheModel))
        {
            return false;
        }
        CustomFieldsEntityCacheModel customFieldsEntityCacheModel = (CustomFieldsEntityCacheModel) object;
        if (customFieldsEntityPK.equals(customFieldsEntityCacheModel.customFieldsEntityPK))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, customFieldsEntityPK);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(29);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", entityName=");
        sb.append(entityName);
        sb.append(", fieldName=");
        sb.append(fieldName);
        sb.append(", fieldlabel=");
        sb.append(fieldlabel);
        sb.append(", fieldvalues=");
        sb.append(fieldvalues);
        sb.append(", required=");
        sb.append(required);
        sb.append(", validation=");
        sb.append(validation);
        sb.append(", expression=");
        sb.append(expression);
        sb.append(", fieldtype=");
        sb.append(fieldtype);
        sb.append(", isnumeric=");
        sb.append(isnumeric);
        sb.append(", enabled=");
        sb.append(enabled);
        sb.append(", readonly=");
        sb.append(readonly);
        sb.append(", fieldLength=");
        sb.append(fieldLength);
        sb.append(", orderNumber=");
        sb.append(orderNumber);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public CustomFieldsEntity toEntityModel()
    {
        CustomFieldsEntityImpl customFieldsEntityImpl = new CustomFieldsEntityImpl();
        customFieldsEntityImpl.setCompanyId(companyId);
        if (entityName == null)
        {
            customFieldsEntityImpl.setEntityName("");
        }
        else
        {
            customFieldsEntityImpl.setEntityName(entityName);
        }
        if (fieldName == null)
        {
            customFieldsEntityImpl.setFieldName("");
        }
        else
        {
            customFieldsEntityImpl.setFieldName(fieldName);
        }
        if (fieldlabel == null)
        {
            customFieldsEntityImpl.setFieldlabel("");
        }
        else
        {
            customFieldsEntityImpl.setFieldlabel(fieldlabel);
        }
        if (fieldvalues == null)
        {
            customFieldsEntityImpl.setFieldvalues("");
        }
        else
        {
            customFieldsEntityImpl.setFieldvalues(fieldvalues);
        }
        customFieldsEntityImpl.setRequired(required);
        if (validation == null)
        {
            customFieldsEntityImpl.setValidation("");
        }
        else
        {
            customFieldsEntityImpl.setValidation(validation);
        }
        if (expression == null)
        {
            customFieldsEntityImpl.setExpression("");
        }
        else
        {
            customFieldsEntityImpl.setExpression(expression);
        }
        if (fieldtype == null)
        {
            customFieldsEntityImpl.setFieldtype("");
        }
        else
        {
            customFieldsEntityImpl.setFieldtype(fieldtype);
        }
        customFieldsEntityImpl.setIsnumeric(isnumeric);
        customFieldsEntityImpl.setEnabled(enabled);
        customFieldsEntityImpl.setReadonly(readonly);
        customFieldsEntityImpl.setFieldLength(fieldLength);
        customFieldsEntityImpl.setOrderNumber(orderNumber);
        customFieldsEntityImpl.resetOriginalValues();
        return customFieldsEntityImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        entityName = objectInput.readUTF();
        fieldName = objectInput.readUTF();
        fieldlabel = objectInput.readUTF();
        fieldvalues = objectInput.readUTF();
        required = objectInput.readBoolean();
        validation = objectInput.readUTF();
        expression = objectInput.readUTF();
        fieldtype = objectInput.readUTF();
        isnumeric = objectInput.readBoolean();
        enabled = objectInput.readBoolean();
        readonly = objectInput.readBoolean();
        fieldLength = objectInput.readInt();
        orderNumber = objectInput.readInt();
        customFieldsEntityPK = new CustomFieldsEntityPK(companyId, entityName, fieldName);
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (entityName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(entityName);
        }
        if (fieldName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fieldName);
        }
        if (fieldlabel == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fieldlabel);
        }
        if (fieldvalues == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fieldvalues);
        }
        objectOutput.writeBoolean(required);
        if (validation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(validation);
        }
        if (expression == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(expression);
        }
        if (fieldtype == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(fieldtype);
        }
        objectOutput.writeBoolean(isnumeric);
        objectOutput.writeBoolean(enabled);
        objectOutput.writeBoolean(readonly);
        objectOutput.writeInt(fieldLength);
        objectOutput.writeInt(orderNumber);
    }

    public long companyId;
    public String entityName;
    public String fieldName;
    public String fieldlabel;
    public String fieldvalues;
    public boolean required;
    public String validation;
    public String expression;
    public String fieldtype;
    public boolean isnumeric;
    public boolean enabled;
    public boolean readonly;
    public int fieldLength;
    public int orderNumber;
    public transient CustomFieldsEntityPK customFieldsEntityPK;
}