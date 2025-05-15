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

import com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CustomFieldsEntitySoap implements Serializable
{

    public static CustomFieldsEntitySoap toSoapModel(CustomFieldsEntity model)
    {
        CustomFieldsEntitySoap soapModel = new CustomFieldsEntitySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setEntityName(model.getEntityName());
        soapModel.setFieldName(model.getFieldName());
        soapModel.setFieldlabel(model.getFieldlabel());
        soapModel.setFieldvalues(model.getFieldvalues());
        soapModel.setRequired(model.isRequired());
        soapModel.setValidation(model.getValidation());
        soapModel.setExpression(model.getExpression());
        soapModel.setFieldtype(model.getFieldtype());
        soapModel.setIsnumeric(model.isIsnumeric());
        soapModel.setEnabled(model.isEnabled());
        soapModel.setReadonly(model.isReadonly());
        soapModel.setFieldLength(model.getFieldLength());
        soapModel.setOrderNumber(model.getOrderNumber());
        return soapModel;
    }


    public static CustomFieldsEntitySoap[] toSoapModels(CustomFieldsEntity[] models)
    {
        CustomFieldsEntitySoap[] soapModels = new CustomFieldsEntitySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static CustomFieldsEntitySoap[][] toSoapModels(CustomFieldsEntity[][] models)
    {
        CustomFieldsEntitySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new CustomFieldsEntitySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new CustomFieldsEntitySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static CustomFieldsEntitySoap[] toSoapModels(List<CustomFieldsEntity> models)
    {
        List<CustomFieldsEntitySoap> soapModels = new ArrayList<CustomFieldsEntitySoap>(models.size());
        for (CustomFieldsEntity model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new CustomFieldsEntitySoap[soapModels.size()]);
    }


    public CustomFieldsEntitySoap()
    {
    }


    public CustomFieldsEntityPK getPrimaryKey()
    {
        return new CustomFieldsEntityPK(_companyId, _entityName, _fieldName);
    }


    public void setPrimaryKey(CustomFieldsEntityPK pk)
    {
        setCompanyId(pk.companyId);
        setEntityName(pk.entityName);
        setFieldName(pk.fieldName);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getEntityName()
    {
        return _entityName;
    }


    public void setEntityName(String entityName)
    {
        _entityName = entityName;
    }


    public String getFieldName()
    {
        return _fieldName;
    }


    public void setFieldName(String fieldName)
    {
        _fieldName = fieldName;
    }


    public String getFieldlabel()
    {
        return _fieldlabel;
    }


    public void setFieldlabel(String fieldlabel)
    {
        _fieldlabel = fieldlabel;
    }


    public String getFieldvalues()
    {
        return _fieldvalues;
    }


    public void setFieldvalues(String fieldvalues)
    {
        _fieldvalues = fieldvalues;
    }


    public boolean getRequired()
    {
        return _required;
    }


    public boolean isRequired()
    {
        return _required;
    }


    public void setRequired(boolean required)
    {
        _required = required;
    }


    public String getValidation()
    {
        return _validation;
    }


    public void setValidation(String validation)
    {
        _validation = validation;
    }


    public String getExpression()
    {
        return _expression;
    }


    public void setExpression(String expression)
    {
        _expression = expression;
    }


    public String getFieldtype()
    {
        return _fieldtype;
    }


    public void setFieldtype(String fieldtype)
    {
        _fieldtype = fieldtype;
    }


    public boolean getIsnumeric()
    {
        return _isnumeric;
    }


    public boolean isIsnumeric()
    {
        return _isnumeric;
    }


    public void setIsnumeric(boolean isnumeric)
    {
        _isnumeric = isnumeric;
    }


    public boolean getEnabled()
    {
        return _enabled;
    }


    public boolean isEnabled()
    {
        return _enabled;
    }


    public void setEnabled(boolean enabled)
    {
        _enabled = enabled;
    }


    public boolean getReadonly()
    {
        return _readonly;
    }


    public boolean isReadonly()
    {
        return _readonly;
    }


    public void setReadonly(boolean readonly)
    {
        _readonly = readonly;
    }


    public int getFieldLength()
    {
        return _fieldLength;
    }


    public void setFieldLength(int fieldLength)
    {
        _fieldLength = fieldLength;
    }


    public int getOrderNumber()
    {
        return _orderNumber;
    }


    public void setOrderNumber(int orderNumber)
    {
        _orderNumber = orderNumber;
    }

    private long _companyId;
    private String _entityName;
    private String _fieldName;
    private String _fieldlabel;
    private String _fieldvalues;
    private boolean _required;
    private String _validation;
    private String _expression;
    private String _fieldtype;
    private boolean _isnumeric;
    private boolean _enabled;
    private boolean _readonly;
    private int _fieldLength;
    private int _orderNumber;
}