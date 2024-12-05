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
package com.alepo.se.administrator.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link CustomFieldsEntity}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomFieldsEntity
 * @generated
 */
public class CustomFieldsEntityWrapper extends BaseModelWrapper<CustomFieldsEntity> implements CustomFieldsEntity, ModelWrapper<CustomFieldsEntity>
{

    public CustomFieldsEntityWrapper(CustomFieldsEntity customFieldsEntity)
    {
        super(customFieldsEntity);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("entityName", getEntityName());
        attributes.put("fieldName", getFieldName());
        attributes.put("fieldlabel", getFieldlabel());
        attributes.put("fieldvalues", getFieldvalues());
        attributes.put("required", isRequired());
        attributes.put("validation", getValidation());
        attributes.put("expression", getExpression());
        attributes.put("fieldtype", getFieldtype());
        attributes.put("isnumeric", isIsnumeric());
        attributes.put("enabled", isEnabled());
        attributes.put("readonly", isReadonly());
        attributes.put("fieldLength", getFieldLength());
        attributes.put("orderNumber", getOrderNumber());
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
        String entityName = (String) attributes.get("entityName");
        if (entityName != null)
        {
            setEntityName(entityName);
        }
        String fieldName = (String) attributes.get("fieldName");
        if (fieldName != null)
        {
            setFieldName(fieldName);
        }
        String fieldlabel = (String) attributes.get("fieldlabel");
        if (fieldlabel != null)
        {
            setFieldlabel(fieldlabel);
        }
        String fieldvalues = (String) attributes.get("fieldvalues");
        if (fieldvalues != null)
        {
            setFieldvalues(fieldvalues);
        }
        Boolean required = (Boolean) attributes.get("required");
        if (required != null)
        {
            setRequired(required);
        }
        String validation = (String) attributes.get("validation");
        if (validation != null)
        {
            setValidation(validation);
        }
        String expression = (String) attributes.get("expression");
        if (expression != null)
        {
            setExpression(expression);
        }
        String fieldtype = (String) attributes.get("fieldtype");
        if (fieldtype != null)
        {
            setFieldtype(fieldtype);
        }
        Boolean isnumeric = (Boolean) attributes.get("isnumeric");
        if (isnumeric != null)
        {
            setIsnumeric(isnumeric);
        }
        Boolean enabled = (Boolean) attributes.get("enabled");
        if (enabled != null)
        {
            setEnabled(enabled);
        }
        Boolean readonly = (Boolean) attributes.get("readonly");
        if (readonly != null)
        {
            setReadonly(readonly);
        }
        Integer fieldLength = (Integer) attributes.get("fieldLength");
        if (fieldLength != null)
        {
            setFieldLength(fieldLength);
        }
        Integer orderNumber = (Integer) attributes.get("orderNumber");
        if (orderNumber != null)
        {
            setOrderNumber(orderNumber);
        }
    }


    /**
     * Returns the company ID of this custom fields entity.
     *
     * @return the company ID of this custom fields entity
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the enabled of this custom fields entity.
     *
     * @return the enabled of this custom fields entity
     */
    @Override
    public boolean getEnabled()
    {
        return model.getEnabled();
    }


    /**
     * Returns the entity name of this custom fields entity.
     *
     * @return the entity name of this custom fields entity
     */
    @Override
    public String getEntityName()
    {
        return model.getEntityName();
    }


    /**
     * Returns the expression of this custom fields entity.
     *
     * @return the expression of this custom fields entity
     */
    @Override
    public String getExpression()
    {
        return model.getExpression();
    }


    /**
     * Returns the fieldlabel of this custom fields entity.
     *
     * @return the fieldlabel of this custom fields entity
     */
    @Override
    public String getFieldlabel()
    {
        return model.getFieldlabel();
    }


    /**
     * Returns the field length of this custom fields entity.
     *
     * @return the field length of this custom fields entity
     */
    @Override
    public int getFieldLength()
    {
        return model.getFieldLength();
    }


    /**
     * Returns the field name of this custom fields entity.
     *
     * @return the field name of this custom fields entity
     */
    @Override
    public String getFieldName()
    {
        return model.getFieldName();
    }


    /**
     * Returns the fieldtype of this custom fields entity.
     *
     * @return the fieldtype of this custom fields entity
     */
    @Override
    public String getFieldtype()
    {
        return model.getFieldtype();
    }


    /**
     * Returns the fieldvalues of this custom fields entity.
     *
     * @return the fieldvalues of this custom fields entity
     */
    @Override
    public String getFieldvalues()
    {
        return model.getFieldvalues();
    }


    /**
     * Returns the isnumeric of this custom fields entity.
     *
     * @return the isnumeric of this custom fields entity
     */
    @Override
    public boolean getIsnumeric()
    {
        return model.getIsnumeric();
    }


    /**
     * Returns the order number of this custom fields entity.
     *
     * @return the order number of this custom fields entity
     */
    @Override
    public int getOrderNumber()
    {
        return model.getOrderNumber();
    }


    /**
     * Returns the primary key of this custom fields entity.
     *
     * @return the primary key of this custom fields entity
     */
    @Override
    public com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the readonly of this custom fields entity.
     *
     * @return the readonly of this custom fields entity
     */
    @Override
    public boolean getReadonly()
    {
        return model.getReadonly();
    }


    /**
     * Returns the required of this custom fields entity.
     *
     * @return the required of this custom fields entity
     */
    @Override
    public boolean getRequired()
    {
        return model.getRequired();
    }


    /**
     * Returns the validation of this custom fields entity.
     *
     * @return the validation of this custom fields entity
     */
    @Override
    public String getValidation()
    {
        return model.getValidation();
    }


    /**
     * Returns <code>true</code> if this custom fields entity is enabled.
     *
     * @return <code>true</code> if this custom fields entity is enabled;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isEnabled()
    {
        return model.isEnabled();
    }


    /**
     * Returns <code>true</code> if this custom fields entity is isnumeric.
     *
     * @return <code>true</code> if this custom fields entity is isnumeric;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsnumeric()
    {
        return model.isIsnumeric();
    }


    /**
     * Returns <code>true</code> if this custom fields entity is readonly.
     *
     * @return <code>true</code> if this custom fields entity is readonly;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isReadonly()
    {
        return model.isReadonly();
    }


    /**
     * Returns <code>true</code> if this custom fields entity is required.
     *
     * @return <code>true</code> if this custom fields entity is required;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isRequired()
    {
        return model.isRequired();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this custom fields entity.
     *
     * @param companyId the company ID of this custom fields entity
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets whether this custom fields entity is enabled.
     *
     * @param enabled the enabled of this custom fields entity
     */
    @Override
    public void setEnabled(boolean enabled)
    {
        model.setEnabled(enabled);
    }


    /**
     * Sets the entity name of this custom fields entity.
     *
     * @param entityName the entity name of this custom fields entity
     */
    @Override
    public void setEntityName(String entityName)
    {
        model.setEntityName(entityName);
    }


    /**
     * Sets the expression of this custom fields entity.
     *
     * @param expression the expression of this custom fields entity
     */
    @Override
    public void setExpression(String expression)
    {
        model.setExpression(expression);
    }


    /**
     * Sets the fieldlabel of this custom fields entity.
     *
     * @param fieldlabel the fieldlabel of this custom fields entity
     */
    @Override
    public void setFieldlabel(String fieldlabel)
    {
        model.setFieldlabel(fieldlabel);
    }


    /**
     * Sets the field length of this custom fields entity.
     *
     * @param fieldLength the field length of this custom fields entity
     */
    @Override
    public void setFieldLength(int fieldLength)
    {
        model.setFieldLength(fieldLength);
    }


    /**
     * Sets the field name of this custom fields entity.
     *
     * @param fieldName the field name of this custom fields entity
     */
    @Override
    public void setFieldName(String fieldName)
    {
        model.setFieldName(fieldName);
    }


    /**
     * Sets the fieldtype of this custom fields entity.
     *
     * @param fieldtype the fieldtype of this custom fields entity
     */
    @Override
    public void setFieldtype(String fieldtype)
    {
        model.setFieldtype(fieldtype);
    }


    /**
     * Sets the fieldvalues of this custom fields entity.
     *
     * @param fieldvalues the fieldvalues of this custom fields entity
     */
    @Override
    public void setFieldvalues(String fieldvalues)
    {
        model.setFieldvalues(fieldvalues);
    }


    /**
     * Sets whether this custom fields entity is isnumeric.
     *
     * @param isnumeric the isnumeric of this custom fields entity
     */
    @Override
    public void setIsnumeric(boolean isnumeric)
    {
        model.setIsnumeric(isnumeric);
    }


    /**
     * Sets the order number of this custom fields entity.
     *
     * @param orderNumber the order number of this custom fields entity
     */
    @Override
    public void setOrderNumber(int orderNumber)
    {
        model.setOrderNumber(orderNumber);
    }


    /**
     * Sets the primary key of this custom fields entity.
     *
     * @param primaryKey the primary key of this custom fields entity
     */
    @Override
    public void setPrimaryKey(com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this custom fields entity is readonly.
     *
     * @param readonly the readonly of this custom fields entity
     */
    @Override
    public void setReadonly(boolean readonly)
    {
        model.setReadonly(readonly);
    }


    /**
     * Sets whether this custom fields entity is required.
     *
     * @param required the required of this custom fields entity
     */
    @Override
    public void setRequired(boolean required)
    {
        model.setRequired(required);
    }


    /**
     * Sets the validation of this custom fields entity.
     *
     * @param validation the validation of this custom fields entity
     */
    @Override
    public void setValidation(String validation)
    {
        model.setValidation(validation);
    }


    @Override
    protected CustomFieldsEntityWrapper wrap(CustomFieldsEntity customFieldsEntity)
    {
        return new CustomFieldsEntityWrapper(customFieldsEntity);
    }
}