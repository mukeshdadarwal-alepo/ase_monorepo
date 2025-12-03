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
 * {@link com.alepo.se.crm.pc.service.http.ServiceParametersServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ServiceParametersSoap implements Serializable
{

    public static ServiceParametersSoap toSoapModel(ServiceParameters model)
    {
        ServiceParametersSoap soapModel = new ServiceParametersSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setServiceParameterIndex(model.getServiceParameterIndex());
        soapModel.setServiceIndex(model.getServiceIndex());
        soapModel.setServiceOptionIndex(model.getServiceOptionIndex());
        soapModel.setEventType(model.getEventType());
        soapModel.setParameterName(model.getParameterName());
        soapModel.setAccessMode(model.getAccessMode());
        soapModel.setValue(model.getValue());
        soapModel.setInventoryTypeIndex(model.getInventoryTypeIndex());
        soapModel.setActionLink(model.getActionLink());
        soapModel.setSubscriptionColumn(model.getSubscriptionColumn());
        soapModel.setServiceTransactionColumn(model.getServiceTransactionColumn());
        soapModel.setValueInputControl(model.getValueInputControl());
        soapModel.setMapstoUsersColumn(model.getMapstoUsersColumn());
        soapModel.setDisplayOrder(model.getDisplayOrder());
        soapModel.setDisplayType(model.getDisplayType());
        soapModel.setValidation(model.getValidation());
        soapModel.setExternalProcessor(model.getExternalProcessor());
        soapModel.setStoreValueIn(model.getStoreValueIn());
        soapModel.setRegex(model.getRegex());
        soapModel.setServiceIdentifier(model.isServiceIdentifier());
        soapModel.setPackageName(model.getPackageName());
        return soapModel;
    }


    public static ServiceParametersSoap[] toSoapModels(ServiceParameters[] models)
    {
        ServiceParametersSoap[] soapModels = new ServiceParametersSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ServiceParametersSoap[][] toSoapModels(ServiceParameters[][] models)
    {
        ServiceParametersSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ServiceParametersSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ServiceParametersSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ServiceParametersSoap[] toSoapModels(List<ServiceParameters> models)
    {
        List<ServiceParametersSoap> soapModels = new ArrayList<ServiceParametersSoap>(models.size());
        for (ServiceParameters model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ServiceParametersSoap[soapModels.size()]);
    }


    public ServiceParametersSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _serviceParameterIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setServiceParameterIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getServiceParameterIndex()
    {
        return _serviceParameterIndex;
    }


    public void setServiceParameterIndex(long serviceParameterIndex)
    {
        _serviceParameterIndex = serviceParameterIndex;
    }


    public int getServiceIndex()
    {
        return _serviceIndex;
    }


    public void setServiceIndex(int serviceIndex)
    {
        _serviceIndex = serviceIndex;
    }


    public int getServiceOptionIndex()
    {
        return _serviceOptionIndex;
    }


    public void setServiceOptionIndex(int serviceOptionIndex)
    {
        _serviceOptionIndex = serviceOptionIndex;
    }


    public int getEventType()
    {
        return _eventType;
    }


    public void setEventType(int eventType)
    {
        _eventType = eventType;
    }


    public String getParameterName()
    {
        return _parameterName;
    }


    public void setParameterName(String parameterName)
    {
        _parameterName = parameterName;
    }


    public String getAccessMode()
    {
        return _accessMode;
    }


    public void setAccessMode(String accessMode)
    {
        _accessMode = accessMode;
    }


    public String getValue()
    {
        return _value;
    }


    public void setValue(String value)
    {
        _value = value;
    }


    public int getInventoryTypeIndex()
    {
        return _inventoryTypeIndex;
    }


    public void setInventoryTypeIndex(int inventoryTypeIndex)
    {
        _inventoryTypeIndex = inventoryTypeIndex;
    }


    public String getActionLink()
    {
        return _actionLink;
    }


    public void setActionLink(String actionLink)
    {
        _actionLink = actionLink;
    }


    public String getSubscriptionColumn()
    {
        return _subscriptionColumn;
    }


    public void setSubscriptionColumn(String subscriptionColumn)
    {
        _subscriptionColumn = subscriptionColumn;
    }


    public String getServiceTransactionColumn()
    {
        return _serviceTransactionColumn;
    }


    public void setServiceTransactionColumn(String serviceTransactionColumn)
    {
        _serviceTransactionColumn = serviceTransactionColumn;
    }


    public int getValueInputControl()
    {
        return _valueInputControl;
    }


    public void setValueInputControl(int valueInputControl)
    {
        _valueInputControl = valueInputControl;
    }


    public String getMapstoUsersColumn()
    {
        return _mapstoUsersColumn;
    }


    public void setMapstoUsersColumn(String mapstoUsersColumn)
    {
        _mapstoUsersColumn = mapstoUsersColumn;
    }


    public int getDisplayOrder()
    {
        return _displayOrder;
    }


    public void setDisplayOrder(int displayOrder)
    {
        _displayOrder = displayOrder;
    }


    public int getDisplayType()
    {
        return _displayType;
    }


    public void setDisplayType(int displayType)
    {
        _displayType = displayType;
    }


    public String getValidation()
    {
        return _validation;
    }


    public void setValidation(String validation)
    {
        _validation = validation;
    }


    public String getExternalProcessor()
    {
        return _externalProcessor;
    }


    public void setExternalProcessor(String externalProcessor)
    {
        _externalProcessor = externalProcessor;
    }


    public String getStoreValueIn()
    {
        return _storeValueIn;
    }


    public void setStoreValueIn(String storeValueIn)
    {
        _storeValueIn = storeValueIn;
    }


    public String getRegex()
    {
        return _regex;
    }


    public void setRegex(String regex)
    {
        _regex = regex;
    }


    public boolean getServiceIdentifier()
    {
        return _serviceIdentifier;
    }


    public boolean isServiceIdentifier()
    {
        return _serviceIdentifier;
    }


    public void setServiceIdentifier(boolean serviceIdentifier)
    {
        _serviceIdentifier = serviceIdentifier;
    }


    public String getPackageName()
    {
        return _packageName;
    }


    public void setPackageName(String packageName)
    {
        _packageName = packageName;
    }

    private long _companyId;
    private long _serviceParameterIndex;
    private int _serviceIndex;
    private int _serviceOptionIndex;
    private int _eventType;
    private String _parameterName;
    private String _accessMode;
    private String _value;
    private int _inventoryTypeIndex;
    private String _actionLink;
    private String _subscriptionColumn;
    private String _serviceTransactionColumn;
    private int _valueInputControl;
    private String _mapstoUsersColumn;
    private int _displayOrder;
    private int _displayType;
    private String _validation;
    private String _externalProcessor;
    private String _storeValueIn;
    private String _regex;
    private boolean _serviceIdentifier;
    private String _packageName;
}