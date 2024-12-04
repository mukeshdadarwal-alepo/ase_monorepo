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
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.ChargeableEventServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ChargeableEventSoap implements Serializable
{

    public static ChargeableEventSoap toSoapModel(ChargeableEvent model)
    {
        ChargeableEventSoap soapModel = new ChargeableEventSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setChargeableEventIndex(model.getChargeableEventIndex());
        soapModel.setEventName(model.getEventName());
        soapModel.setApplicationInterface(model.getApplicationInterface());
        soapModel.setEventDescription(model.getEventDescription());
        soapModel.setIsActive(model.isIsActive());
        soapModel.setCommand(model.getCommand());
        soapModel.setPriority(model.getPriority());
        soapModel.setService(model.getService());
        soapModel.setMessageType(model.getMessageType());
        soapModel.setMessageClass(model.getMessageClass());
        soapModel.setDirection(model.getDirection());
        soapModel.setDestCategory(model.getDestCategory());
        soapModel.setSubscriberLocation(model.getSubscriberLocation());
        soapModel.setChargingEventLabel(model.getChargingEventLabel());
        soapModel.setConfiguredRequest(model.getConfiguredRequest());
        soapModel.setGeneratedRequestScript(model.getGeneratedRequestScript());
        soapModel.setGeneratedScriptHash(model.getGeneratedScriptHash());
        soapModel.setModifiedRequestScript(model.getModifiedRequestScript());
        soapModel.setRequestLuaUpdatedOn(model.getRequestLuaUpdatedOn());
        soapModel.setRequestLuaUpdatedby(model.getRequestLuaUpdatedby());
        soapModel.setCreatedOn(model.getCreatedOn());
        soapModel.setCreatedBy(model.getCreatedBy());
        soapModel.setLastUpdatedOn(model.getLastUpdatedOn());
        soapModel.setLastUpdatedBy(model.getLastUpdatedBy());
        return soapModel;
    }


    public static ChargeableEventSoap[] toSoapModels(ChargeableEvent[] models)
    {
        ChargeableEventSoap[] soapModels = new ChargeableEventSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ChargeableEventSoap[][] toSoapModels(ChargeableEvent[][] models)
    {
        ChargeableEventSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ChargeableEventSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ChargeableEventSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ChargeableEventSoap[] toSoapModels(List<ChargeableEvent> models)
    {
        List<ChargeableEventSoap> soapModels = new ArrayList<ChargeableEventSoap>(models.size());
        for (ChargeableEvent model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ChargeableEventSoap[soapModels.size()]);
    }


    public ChargeableEventSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _chargeableEventIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setChargeableEventIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getChargeableEventIndex()
    {
        return _chargeableEventIndex;
    }


    public void setChargeableEventIndex(long chargeableEventIndex)
    {
        _chargeableEventIndex = chargeableEventIndex;
    }


    public String getEventName()
    {
        return _eventName;
    }


    public void setEventName(String eventName)
    {
        _eventName = eventName;
    }


    public int getApplicationInterface()
    {
        return _applicationInterface;
    }


    public void setApplicationInterface(int applicationInterface)
    {
        _applicationInterface = applicationInterface;
    }


    public String getEventDescription()
    {
        return _eventDescription;
    }


    public void setEventDescription(String eventDescription)
    {
        _eventDescription = eventDescription;
    }


    public boolean getIsActive()
    {
        return _isActive;
    }


    public boolean isIsActive()
    {
        return _isActive;
    }


    public void setIsActive(boolean isActive)
    {
        _isActive = isActive;
    }


    public int getCommand()
    {
        return _command;
    }


    public void setCommand(int command)
    {
        _command = command;
    }


    public int getPriority()
    {
        return _priority;
    }


    public void setPriority(int priority)
    {
        _priority = priority;
    }


    public int getService()
    {
        return _service;
    }


    public void setService(int service)
    {
        _service = service;
    }


    public String getMessageType()
    {
        return _messageType;
    }


    public void setMessageType(String messageType)
    {
        _messageType = messageType;
    }


    public String getMessageClass()
    {
        return _messageClass;
    }


    public void setMessageClass(String messageClass)
    {
        _messageClass = messageClass;
    }


    public String getDirection()
    {
        return _direction;
    }


    public void setDirection(String direction)
    {
        _direction = direction;
    }


    public String getDestCategory()
    {
        return _destCategory;
    }


    public void setDestCategory(String destCategory)
    {
        _destCategory = destCategory;
    }


    public String getSubscriberLocation()
    {
        return _subscriberLocation;
    }


    public void setSubscriberLocation(String subscriberLocation)
    {
        _subscriberLocation = subscriberLocation;
    }


    public String getChargingEventLabel()
    {
        return _chargingEventLabel;
    }


    public void setChargingEventLabel(String chargingEventLabel)
    {
        _chargingEventLabel = chargingEventLabel;
    }


    public String getConfiguredRequest()
    {
        return _configuredRequest;
    }


    public void setConfiguredRequest(String configuredRequest)
    {
        _configuredRequest = configuredRequest;
    }


    public String getGeneratedRequestScript()
    {
        return _generatedRequestScript;
    }


    public void setGeneratedRequestScript(String generatedRequestScript)
    {
        _generatedRequestScript = generatedRequestScript;
    }


    public int getGeneratedScriptHash()
    {
        return _generatedScriptHash;
    }


    public void setGeneratedScriptHash(int generatedScriptHash)
    {
        _generatedScriptHash = generatedScriptHash;
    }


    public String getModifiedRequestScript()
    {
        return _modifiedRequestScript;
    }


    public void setModifiedRequestScript(String modifiedRequestScript)
    {
        _modifiedRequestScript = modifiedRequestScript;
    }


    public Date getRequestLuaUpdatedOn()
    {
        return _requestLuaUpdatedOn;
    }


    public void setRequestLuaUpdatedOn(Date requestLuaUpdatedOn)
    {
        _requestLuaUpdatedOn = requestLuaUpdatedOn;
    }


    public int getRequestLuaUpdatedby()
    {
        return _requestLuaUpdatedby;
    }


    public void setRequestLuaUpdatedby(int requestLuaUpdatedby)
    {
        _requestLuaUpdatedby = requestLuaUpdatedby;
    }


    public Date getCreatedOn()
    {
        return _createdOn;
    }


    public void setCreatedOn(Date createdOn)
    {
        _createdOn = createdOn;
    }


    public int getCreatedBy()
    {
        return _createdBy;
    }


    public void setCreatedBy(int createdBy)
    {
        _createdBy = createdBy;
    }


    public Date getLastUpdatedOn()
    {
        return _lastUpdatedOn;
    }


    public void setLastUpdatedOn(Date lastUpdatedOn)
    {
        _lastUpdatedOn = lastUpdatedOn;
    }


    public int getLastUpdatedBy()
    {
        return _lastUpdatedBy;
    }


    public void setLastUpdatedBy(int lastUpdatedBy)
    {
        _lastUpdatedBy = lastUpdatedBy;
    }

    private long _companyId;
    private long _chargeableEventIndex;
    private String _eventName;
    private int _applicationInterface;
    private String _eventDescription;
    private boolean _isActive;
    private int _command;
    private int _priority;
    private int _service;
    private String _messageType;
    private String _messageClass;
    private String _direction;
    private String _destCategory;
    private String _subscriberLocation;
    private String _chargingEventLabel;
    private String _configuredRequest;
    private String _generatedRequestScript;
    private int _generatedScriptHash;
    private String _modifiedRequestScript;
    private Date _requestLuaUpdatedOn;
    private int _requestLuaUpdatedby;
    private Date _createdOn;
    private int _createdBy;
    private Date _lastUpdatedOn;
    private int _lastUpdatedBy;
}