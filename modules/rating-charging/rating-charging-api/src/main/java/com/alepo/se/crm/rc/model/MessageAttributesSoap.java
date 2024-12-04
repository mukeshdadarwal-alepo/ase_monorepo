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
package com.alepo.se.crm.rc.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.MessageAttributesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class MessageAttributesSoap implements Serializable
{

    public static MessageAttributesSoap toSoapModel(MessageAttributes model)
    {
        MessageAttributesSoap soapModel = new MessageAttributesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setMessageAttributeIndex(model.getMessageAttributeIndex());
        soapModel.setApplicationInterface(model.getApplicationInterface());
        soapModel.setAttributeName(model.getAttributeName());
        soapModel.setAttributeCode(model.getAttributeCode());
        soapModel.setAttributeType(model.getAttributeType());
        soapModel.setVendorId(model.getVendorId());
        soapModel.setParentAttributeId(model.getParentAttributeId());
        soapModel.setIsParent(model.isIsParent());
        soapModel.setFormId(model.getFormId());
        soapModel.setValueInputControl(model.getValueInputControl());
        return soapModel;
    }


    public static MessageAttributesSoap[] toSoapModels(MessageAttributes[] models)
    {
        MessageAttributesSoap[] soapModels = new MessageAttributesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static MessageAttributesSoap[][] toSoapModels(MessageAttributes[][] models)
    {
        MessageAttributesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new MessageAttributesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new MessageAttributesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static MessageAttributesSoap[] toSoapModels(List<MessageAttributes> models)
    {
        List<MessageAttributesSoap> soapModels = new ArrayList<MessageAttributesSoap>(models.size());
        for (MessageAttributes model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new MessageAttributesSoap[soapModels.size()]);
    }


    public MessageAttributesSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _messageAttributeIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setMessageAttributeIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getMessageAttributeIndex()
    {
        return _messageAttributeIndex;
    }


    public void setMessageAttributeIndex(long messageAttributeIndex)
    {
        _messageAttributeIndex = messageAttributeIndex;
    }


    public String getApplicationInterface()
    {
        return _applicationInterface;
    }


    public void setApplicationInterface(String applicationInterface)
    {
        _applicationInterface = applicationInterface;
    }


    public String getAttributeName()
    {
        return _attributeName;
    }


    public void setAttributeName(String attributeName)
    {
        _attributeName = attributeName;
    }


    public String getAttributeCode()
    {
        return _attributeCode;
    }


    public void setAttributeCode(String attributeCode)
    {
        _attributeCode = attributeCode;
    }


    public String getAttributeType()
    {
        return _attributeType;
    }


    public void setAttributeType(String attributeType)
    {
        _attributeType = attributeType;
    }


    public String getVendorId()
    {
        return _vendorId;
    }


    public void setVendorId(String vendorId)
    {
        _vendorId = vendorId;
    }


    public long getParentAttributeId()
    {
        return _parentAttributeId;
    }


    public void setParentAttributeId(long parentAttributeId)
    {
        _parentAttributeId = parentAttributeId;
    }


    public boolean getIsParent()
    {
        return _isParent;
    }


    public boolean isIsParent()
    {
        return _isParent;
    }


    public void setIsParent(boolean isParent)
    {
        _isParent = isParent;
    }


    public int getFormId()
    {
        return _formId;
    }


    public void setFormId(int formId)
    {
        _formId = formId;
    }


    public int getValueInputControl()
    {
        return _valueInputControl;
    }


    public void setValueInputControl(int valueInputControl)
    {
        _valueInputControl = valueInputControl;
    }

    private long _companyId;
    private long _messageAttributeIndex;
    private String _applicationInterface;
    private String _attributeName;
    private String _attributeCode;
    private String _attributeType;
    private String _vendorId;
    private long _parentAttributeId;
    private boolean _isParent;
    private int _formId;
    private int _valueInputControl;
}