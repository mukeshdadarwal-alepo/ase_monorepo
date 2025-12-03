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
package com.alepo.se.administrator.service.persistence;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;

import java.io.Serializable;


/**
 * @author Brian Wing Shun Chan
 * @generated
 */
public class CustomFieldsEntityPK implements Comparable<CustomFieldsEntityPK>, Serializable
{

    public String entityName;
    public String fieldName;


    public CustomFieldsEntityPK()
    {
    }


    public CustomFieldsEntityPK(String entityName, String fieldName)
    {
        this.entityName = entityName;
        this.fieldName = fieldName;
    }


    public String getEntityName()
    {
        return entityName;
    }


    public void setEntityName(String entityName)
    {
        this.entityName = entityName;
    }


    public String getFieldName()
    {
        return fieldName;
    }


    public void setFieldName(String fieldName)
    {
        this.fieldName = fieldName;
    }


    @Override
    public int compareTo(CustomFieldsEntityPK pk)
    {
        if (pk == null)
        {
            return -1;
        }
        int value = 0;
        value = entityName.compareTo(pk.entityName);
        if (value != 0)
        {
            return value;
        }
        value = fieldName.compareTo(pk.fieldName);
        if (value != 0)
        {
            return value;
        }
        return 0;
    }


    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof CustomFieldsEntityPK))
        {
            return false;
        }
        CustomFieldsEntityPK pk = (CustomFieldsEntityPK) object;
        if (entityName.equals(pk.entityName) && fieldName.equals(pk.fieldName))
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    @Override
    public int hashCode()
    {
        int hashCode = 0;
        hashCode = HashUtil.hash(hashCode, entityName);
        hashCode = HashUtil.hash(hashCode, fieldName);
        return hashCode;
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(6);
        sb.append("{");
        sb.append("entityName=");
        sb.append(entityName);
        sb.append(", fieldName=");
        sb.append(fieldName);
        sb.append("}");
        return sb.toString();
    }
}