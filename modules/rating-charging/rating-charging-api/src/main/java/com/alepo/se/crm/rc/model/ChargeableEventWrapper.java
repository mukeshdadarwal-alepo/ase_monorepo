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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ChargeableEvent}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChargeableEvent
 * @generated
 */
public class ChargeableEventWrapper extends BaseModelWrapper<ChargeableEvent> implements ChargeableEvent, ModelWrapper<ChargeableEvent>
{

    public ChargeableEventWrapper(ChargeableEvent chargeableEvent)
    {
        super(chargeableEvent);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("chargeableEventIndex", getChargeableEventIndex());
        attributes.put("eventName", getEventName());
        attributes.put("applicationInterface", getApplicationInterface());
        attributes.put("eventDescription", getEventDescription());
        attributes.put("isActive", isIsActive());
        attributes.put("command", getCommand());
        attributes.put("priority", getPriority());
        attributes.put("service", getService());
        attributes.put("messageType", getMessageType());
        attributes.put("messageClass", getMessageClass());
        attributes.put("direction", getDirection());
        attributes.put("destCategory", getDestCategory());
        attributes.put("subscriberLocation", getSubscriberLocation());
        attributes.put("chargingEventLabel", getChargingEventLabel());
        attributes.put("configuredRequest", getConfiguredRequest());
        attributes.put("generatedRequestScript", getGeneratedRequestScript());
        attributes.put("generatedScriptHash", getGeneratedScriptHash());
        attributes.put("modifiedRequestScript", getModifiedRequestScript());
        attributes.put("requestLuaUpdatedOn", getRequestLuaUpdatedOn());
        attributes.put("requestLuaUpdatedby", getRequestLuaUpdatedby());
        attributes.put("createdOn", getCreatedOn());
        attributes.put("createdBy", getCreatedBy());
        attributes.put("lastUpdatedOn", getLastUpdatedOn());
        attributes.put("lastUpdatedBy", getLastUpdatedBy());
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
        Long chargeableEventIndex = (Long) attributes.get("chargeableEventIndex");
        if (chargeableEventIndex != null)
        {
            setChargeableEventIndex(chargeableEventIndex);
        }
        String eventName = (String) attributes.get("eventName");
        if (eventName != null)
        {
            setEventName(eventName);
        }
        Integer applicationInterface = (Integer) attributes.get("applicationInterface");
        if (applicationInterface != null)
        {
            setApplicationInterface(applicationInterface);
        }
        String eventDescription = (String) attributes.get("eventDescription");
        if (eventDescription != null)
        {
            setEventDescription(eventDescription);
        }
        Boolean isActive = (Boolean) attributes.get("isActive");
        if (isActive != null)
        {
            setIsActive(isActive);
        }
        Integer command = (Integer) attributes.get("command");
        if (command != null)
        {
            setCommand(command);
        }
        Integer priority = (Integer) attributes.get("priority");
        if (priority != null)
        {
            setPriority(priority);
        }
        Integer service = (Integer) attributes.get("service");
        if (service != null)
        {
            setService(service);
        }
        String messageType = (String) attributes.get("messageType");
        if (messageType != null)
        {
            setMessageType(messageType);
        }
        String messageClass = (String) attributes.get("messageClass");
        if (messageClass != null)
        {
            setMessageClass(messageClass);
        }
        String direction = (String) attributes.get("direction");
        if (direction != null)
        {
            setDirection(direction);
        }
        String destCategory = (String) attributes.get("destCategory");
        if (destCategory != null)
        {
            setDestCategory(destCategory);
        }
        String subscriberLocation = (String) attributes.get("subscriberLocation");
        if (subscriberLocation != null)
        {
            setSubscriberLocation(subscriberLocation);
        }
        String chargingEventLabel = (String) attributes.get("chargingEventLabel");
        if (chargingEventLabel != null)
        {
            setChargingEventLabel(chargingEventLabel);
        }
        String configuredRequest = (String) attributes.get("configuredRequest");
        if (configuredRequest != null)
        {
            setConfiguredRequest(configuredRequest);
        }
        String generatedRequestScript = (String) attributes.get("generatedRequestScript");
        if (generatedRequestScript != null)
        {
            setGeneratedRequestScript(generatedRequestScript);
        }
        Integer generatedScriptHash = (Integer) attributes.get("generatedScriptHash");
        if (generatedScriptHash != null)
        {
            setGeneratedScriptHash(generatedScriptHash);
        }
        String modifiedRequestScript = (String) attributes.get("modifiedRequestScript");
        if (modifiedRequestScript != null)
        {
            setModifiedRequestScript(modifiedRequestScript);
        }
        Date requestLuaUpdatedOn = (Date) attributes.get("requestLuaUpdatedOn");
        if (requestLuaUpdatedOn != null)
        {
            setRequestLuaUpdatedOn(requestLuaUpdatedOn);
        }
        Integer requestLuaUpdatedby = (Integer) attributes.get("requestLuaUpdatedby");
        if (requestLuaUpdatedby != null)
        {
            setRequestLuaUpdatedby(requestLuaUpdatedby);
        }
        Date createdOn = (Date) attributes.get("createdOn");
        if (createdOn != null)
        {
            setCreatedOn(createdOn);
        }
        Integer createdBy = (Integer) attributes.get("createdBy");
        if (createdBy != null)
        {
            setCreatedBy(createdBy);
        }
        Date lastUpdatedOn = (Date) attributes.get("lastUpdatedOn");
        if (lastUpdatedOn != null)
        {
            setLastUpdatedOn(lastUpdatedOn);
        }
        Integer lastUpdatedBy = (Integer) attributes.get("lastUpdatedBy");
        if (lastUpdatedBy != null)
        {
            setLastUpdatedBy(lastUpdatedBy);
        }
    }


    /**
     * Returns the application interface of this chargeable event.
     *
     * @return the application interface of this chargeable event
     */
    @Override
    public int getApplicationInterface()
    {
        return model.getApplicationInterface();
    }


    /**
     * Returns the chargeable event index of this chargeable event.
     *
     * @return the chargeable event index of this chargeable event
     */
    @Override
    public long getChargeableEventIndex()
    {
        return model.getChargeableEventIndex();
    }


    /**
     * Returns the charging event label of this chargeable event.
     *
     * @return the charging event label of this chargeable event
     */
    @Override
    public String getChargingEventLabel()
    {
        return model.getChargingEventLabel();
    }


    /**
     * Returns the command of this chargeable event.
     *
     * @return the command of this chargeable event
     */
    @Override
    public int getCommand()
    {
        return model.getCommand();
    }


    /**
     * Returns the company ID of this chargeable event.
     *
     * @return the company ID of this chargeable event
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the configured request of this chargeable event.
     *
     * @return the configured request of this chargeable event
     */
    @Override
    public String getConfiguredRequest()
    {
        return model.getConfiguredRequest();
    }


    /**
     * Returns the created by of this chargeable event.
     *
     * @return the created by of this chargeable event
     */
    @Override
    public int getCreatedBy()
    {
        return model.getCreatedBy();
    }


    /**
     * Returns the created on of this chargeable event.
     *
     * @return the created on of this chargeable event
     */
    @Override
    public Date getCreatedOn()
    {
        return model.getCreatedOn();
    }


    /**
     * Returns the dest category of this chargeable event.
     *
     * @return the dest category of this chargeable event
     */
    @Override
    public String getDestCategory()
    {
        return model.getDestCategory();
    }


    /**
     * Returns the direction of this chargeable event.
     *
     * @return the direction of this chargeable event
     */
    @Override
    public String getDirection()
    {
        return model.getDirection();
    }


    /**
     * Returns the event description of this chargeable event.
     *
     * @return the event description of this chargeable event
     */
    @Override
    public String getEventDescription()
    {
        return model.getEventDescription();
    }


    /**
     * Returns the event name of this chargeable event.
     *
     * @return the event name of this chargeable event
     */
    @Override
    public String getEventName()
    {
        return model.getEventName();
    }


    /**
     * Returns the generated request script of this chargeable event.
     *
     * @return the generated request script of this chargeable event
     */
    @Override
    public String getGeneratedRequestScript()
    {
        return model.getGeneratedRequestScript();
    }


    /**
     * Returns the generated script hash of this chargeable event.
     *
     * @return the generated script hash of this chargeable event
     */
    @Override
    public int getGeneratedScriptHash()
    {
        return model.getGeneratedScriptHash();
    }


    /**
     * Returns the is active of this chargeable event.
     *
     * @return the is active of this chargeable event
     */
    @Override
    public boolean getIsActive()
    {
        return model.getIsActive();
    }


    /**
     * Returns the last updated by of this chargeable event.
     *
     * @return the last updated by of this chargeable event
     */
    @Override
    public int getLastUpdatedBy()
    {
        return model.getLastUpdatedBy();
    }


    /**
     * Returns the last updated on of this chargeable event.
     *
     * @return the last updated on of this chargeable event
     */
    @Override
    public Date getLastUpdatedOn()
    {
        return model.getLastUpdatedOn();
    }


    /**
     * Returns the message class of this chargeable event.
     *
     * @return the message class of this chargeable event
     */
    @Override
    public String getMessageClass()
    {
        return model.getMessageClass();
    }


    /**
     * Returns the message type of this chargeable event.
     *
     * @return the message type of this chargeable event
     */
    @Override
    public String getMessageType()
    {
        return model.getMessageType();
    }


    /**
     * Returns the modified request script of this chargeable event.
     *
     * @return the modified request script of this chargeable event
     */
    @Override
    public String getModifiedRequestScript()
    {
        return model.getModifiedRequestScript();
    }


    /**
     * Returns the primary key of this chargeable event.
     *
     * @return the primary key of this chargeable event
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority of this chargeable event.
     *
     * @return the priority of this chargeable event
     */
    @Override
    public int getPriority()
    {
        return model.getPriority();
    }


    /**
     * Returns the request lua updatedby of this chargeable event.
     *
     * @return the request lua updatedby of this chargeable event
     */
    @Override
    public int getRequestLuaUpdatedby()
    {
        return model.getRequestLuaUpdatedby();
    }


    /**
     * Returns the request lua updated on of this chargeable event.
     *
     * @return the request lua updated on of this chargeable event
     */
    @Override
    public Date getRequestLuaUpdatedOn()
    {
        return model.getRequestLuaUpdatedOn();
    }


    /**
     * Returns the service of this chargeable event.
     *
     * @return the service of this chargeable event
     */
    @Override
    public int getService()
    {
        return model.getService();
    }


    /**
     * Returns the subscriber location of this chargeable event.
     *
     * @return the subscriber location of this chargeable event
     */
    @Override
    public String getSubscriberLocation()
    {
        return model.getSubscriberLocation();
    }


    /**
     * Returns <code>true</code> if this chargeable event is is active.
     *
     * @return <code>true</code> if this chargeable event is is active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsActive()
    {
        return model.isIsActive();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the application interface of this chargeable event.
     *
     * @param applicationInterface the application interface of this chargeable event
     */
    @Override
    public void setApplicationInterface(int applicationInterface)
    {
        model.setApplicationInterface(applicationInterface);
    }


    /**
     * Sets the chargeable event index of this chargeable event.
     *
     * @param chargeableEventIndex the chargeable event index of this chargeable event
     */
    @Override
    public void setChargeableEventIndex(long chargeableEventIndex)
    {
        model.setChargeableEventIndex(chargeableEventIndex);
    }


    /**
     * Sets the charging event label of this chargeable event.
     *
     * @param chargingEventLabel the charging event label of this chargeable event
     */
    @Override
    public void setChargingEventLabel(String chargingEventLabel)
    {
        model.setChargingEventLabel(chargingEventLabel);
    }


    /**
     * Sets the command of this chargeable event.
     *
     * @param command the command of this chargeable event
     */
    @Override
    public void setCommand(int command)
    {
        model.setCommand(command);
    }


    /**
     * Sets the company ID of this chargeable event.
     *
     * @param companyId the company ID of this chargeable event
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the configured request of this chargeable event.
     *
     * @param configuredRequest the configured request of this chargeable event
     */
    @Override
    public void setConfiguredRequest(String configuredRequest)
    {
        model.setConfiguredRequest(configuredRequest);
    }


    /**
     * Sets the created by of this chargeable event.
     *
     * @param createdBy the created by of this chargeable event
     */
    @Override
    public void setCreatedBy(int createdBy)
    {
        model.setCreatedBy(createdBy);
    }


    /**
     * Sets the created on of this chargeable event.
     *
     * @param createdOn the created on of this chargeable event
     */
    @Override
    public void setCreatedOn(Date createdOn)
    {
        model.setCreatedOn(createdOn);
    }


    /**
     * Sets the dest category of this chargeable event.
     *
     * @param destCategory the dest category of this chargeable event
     */
    @Override
    public void setDestCategory(String destCategory)
    {
        model.setDestCategory(destCategory);
    }


    /**
     * Sets the direction of this chargeable event.
     *
     * @param direction the direction of this chargeable event
     */
    @Override
    public void setDirection(String direction)
    {
        model.setDirection(direction);
    }


    /**
     * Sets the event description of this chargeable event.
     *
     * @param eventDescription the event description of this chargeable event
     */
    @Override
    public void setEventDescription(String eventDescription)
    {
        model.setEventDescription(eventDescription);
    }


    /**
     * Sets the event name of this chargeable event.
     *
     * @param eventName the event name of this chargeable event
     */
    @Override
    public void setEventName(String eventName)
    {
        model.setEventName(eventName);
    }


    /**
     * Sets the generated request script of this chargeable event.
     *
     * @param generatedRequestScript the generated request script of this chargeable event
     */
    @Override
    public void setGeneratedRequestScript(String generatedRequestScript)
    {
        model.setGeneratedRequestScript(generatedRequestScript);
    }


    /**
     * Sets the generated script hash of this chargeable event.
     *
     * @param generatedScriptHash the generated script hash of this chargeable event
     */
    @Override
    public void setGeneratedScriptHash(int generatedScriptHash)
    {
        model.setGeneratedScriptHash(generatedScriptHash);
    }


    /**
     * Sets whether this chargeable event is is active.
     *
     * @param isActive the is active of this chargeable event
     */
    @Override
    public void setIsActive(boolean isActive)
    {
        model.setIsActive(isActive);
    }


    /**
     * Sets the last updated by of this chargeable event.
     *
     * @param lastUpdatedBy the last updated by of this chargeable event
     */
    @Override
    public void setLastUpdatedBy(int lastUpdatedBy)
    {
        model.setLastUpdatedBy(lastUpdatedBy);
    }


    /**
     * Sets the last updated on of this chargeable event.
     *
     * @param lastUpdatedOn the last updated on of this chargeable event
     */
    @Override
    public void setLastUpdatedOn(Date lastUpdatedOn)
    {
        model.setLastUpdatedOn(lastUpdatedOn);
    }


    /**
     * Sets the message class of this chargeable event.
     *
     * @param messageClass the message class of this chargeable event
     */
    @Override
    public void setMessageClass(String messageClass)
    {
        model.setMessageClass(messageClass);
    }


    /**
     * Sets the message type of this chargeable event.
     *
     * @param messageType the message type of this chargeable event
     */
    @Override
    public void setMessageType(String messageType)
    {
        model.setMessageType(messageType);
    }


    /**
     * Sets the modified request script of this chargeable event.
     *
     * @param modifiedRequestScript the modified request script of this chargeable event
     */
    @Override
    public void setModifiedRequestScript(String modifiedRequestScript)
    {
        model.setModifiedRequestScript(modifiedRequestScript);
    }


    /**
     * Sets the primary key of this chargeable event.
     *
     * @param primaryKey the primary key of this chargeable event
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority of this chargeable event.
     *
     * @param priority the priority of this chargeable event
     */
    @Override
    public void setPriority(int priority)
    {
        model.setPriority(priority);
    }


    /**
     * Sets the request lua updatedby of this chargeable event.
     *
     * @param requestLuaUpdatedby the request lua updatedby of this chargeable event
     */
    @Override
    public void setRequestLuaUpdatedby(int requestLuaUpdatedby)
    {
        model.setRequestLuaUpdatedby(requestLuaUpdatedby);
    }


    /**
     * Sets the request lua updated on of this chargeable event.
     *
     * @param requestLuaUpdatedOn the request lua updated on of this chargeable event
     */
    @Override
    public void setRequestLuaUpdatedOn(Date requestLuaUpdatedOn)
    {
        model.setRequestLuaUpdatedOn(requestLuaUpdatedOn);
    }


    /**
     * Sets the service of this chargeable event.
     *
     * @param service the service of this chargeable event
     */
    @Override
    public void setService(int service)
    {
        model.setService(service);
    }


    /**
     * Sets the subscriber location of this chargeable event.
     *
     * @param subscriberLocation the subscriber location of this chargeable event
     */
    @Override
    public void setSubscriberLocation(String subscriberLocation)
    {
        model.setSubscriberLocation(subscriberLocation);
    }


    @Override
    protected ChargeableEventWrapper wrap(ChargeableEvent chargeableEvent)
    {
        return new ChargeableEventWrapper(chargeableEvent);
    }
}