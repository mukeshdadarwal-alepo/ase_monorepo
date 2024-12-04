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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.ChargeableEvent;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ChargeableEvent in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ChargeableEventCacheModel implements CacheModel<ChargeableEvent>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ChargeableEventCacheModel))
        {
            return false;
        }
        ChargeableEventCacheModel chargeableEventCacheModel = (ChargeableEventCacheModel) object;
        if (chargeableEventIndex == chargeableEventCacheModel.chargeableEventIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, chargeableEventIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(51);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", chargeableEventIndex=");
        sb.append(chargeableEventIndex);
        sb.append(", eventName=");
        sb.append(eventName);
        sb.append(", applicationInterface=");
        sb.append(applicationInterface);
        sb.append(", eventDescription=");
        sb.append(eventDescription);
        sb.append(", isActive=");
        sb.append(isActive);
        sb.append(", command=");
        sb.append(command);
        sb.append(", priority=");
        sb.append(priority);
        sb.append(", service=");
        sb.append(service);
        sb.append(", messageType=");
        sb.append(messageType);
        sb.append(", messageClass=");
        sb.append(messageClass);
        sb.append(", direction=");
        sb.append(direction);
        sb.append(", destCategory=");
        sb.append(destCategory);
        sb.append(", subscriberLocation=");
        sb.append(subscriberLocation);
        sb.append(", chargingEventLabel=");
        sb.append(chargingEventLabel);
        sb.append(", configuredRequest=");
        sb.append(configuredRequest);
        sb.append(", generatedRequestScript=");
        sb.append(generatedRequestScript);
        sb.append(", generatedScriptHash=");
        sb.append(generatedScriptHash);
        sb.append(", modifiedRequestScript=");
        sb.append(modifiedRequestScript);
        sb.append(", requestLuaUpdatedOn=");
        sb.append(requestLuaUpdatedOn);
        sb.append(", requestLuaUpdatedby=");
        sb.append(requestLuaUpdatedby);
        sb.append(", createdOn=");
        sb.append(createdOn);
        sb.append(", createdBy=");
        sb.append(createdBy);
        sb.append(", lastUpdatedOn=");
        sb.append(lastUpdatedOn);
        sb.append(", lastUpdatedBy=");
        sb.append(lastUpdatedBy);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ChargeableEvent toEntityModel()
    {
        ChargeableEventImpl chargeableEventImpl = new ChargeableEventImpl();
        chargeableEventImpl.setCompanyId(companyId);
        chargeableEventImpl.setChargeableEventIndex(chargeableEventIndex);
        if (eventName == null)
        {
            chargeableEventImpl.setEventName("");
        }
        else
        {
            chargeableEventImpl.setEventName(eventName);
        }
        chargeableEventImpl.setApplicationInterface(applicationInterface);
        if (eventDescription == null)
        {
            chargeableEventImpl.setEventDescription("");
        }
        else
        {
            chargeableEventImpl.setEventDescription(eventDescription);
        }
        chargeableEventImpl.setIsActive(isActive);
        chargeableEventImpl.setCommand(command);
        chargeableEventImpl.setPriority(priority);
        chargeableEventImpl.setService(service);
        if (messageType == null)
        {
            chargeableEventImpl.setMessageType("");
        }
        else
        {
            chargeableEventImpl.setMessageType(messageType);
        }
        if (messageClass == null)
        {
            chargeableEventImpl.setMessageClass("");
        }
        else
        {
            chargeableEventImpl.setMessageClass(messageClass);
        }
        if (direction == null)
        {
            chargeableEventImpl.setDirection("");
        }
        else
        {
            chargeableEventImpl.setDirection(direction);
        }
        if (destCategory == null)
        {
            chargeableEventImpl.setDestCategory("");
        }
        else
        {
            chargeableEventImpl.setDestCategory(destCategory);
        }
        if (subscriberLocation == null)
        {
            chargeableEventImpl.setSubscriberLocation("");
        }
        else
        {
            chargeableEventImpl.setSubscriberLocation(subscriberLocation);
        }
        if (chargingEventLabel == null)
        {
            chargeableEventImpl.setChargingEventLabel("");
        }
        else
        {
            chargeableEventImpl.setChargingEventLabel(chargingEventLabel);
        }
        if (configuredRequest == null)
        {
            chargeableEventImpl.setConfiguredRequest("");
        }
        else
        {
            chargeableEventImpl.setConfiguredRequest(configuredRequest);
        }
        if (generatedRequestScript == null)
        {
            chargeableEventImpl.setGeneratedRequestScript("");
        }
        else
        {
            chargeableEventImpl.setGeneratedRequestScript(generatedRequestScript);
        }
        chargeableEventImpl.setGeneratedScriptHash(generatedScriptHash);
        if (modifiedRequestScript == null)
        {
            chargeableEventImpl.setModifiedRequestScript("");
        }
        else
        {
            chargeableEventImpl.setModifiedRequestScript(modifiedRequestScript);
        }
        if (requestLuaUpdatedOn == Long.MIN_VALUE)
        {
            chargeableEventImpl.setRequestLuaUpdatedOn(null);
        }
        else
        {
            chargeableEventImpl.setRequestLuaUpdatedOn(new Date(requestLuaUpdatedOn));
        }
        chargeableEventImpl.setRequestLuaUpdatedby(requestLuaUpdatedby);
        if (createdOn == Long.MIN_VALUE)
        {
            chargeableEventImpl.setCreatedOn(null);
        }
        else
        {
            chargeableEventImpl.setCreatedOn(new Date(createdOn));
        }
        chargeableEventImpl.setCreatedBy(createdBy);
        if (lastUpdatedOn == Long.MIN_VALUE)
        {
            chargeableEventImpl.setLastUpdatedOn(null);
        }
        else
        {
            chargeableEventImpl.setLastUpdatedOn(new Date(lastUpdatedOn));
        }
        chargeableEventImpl.setLastUpdatedBy(lastUpdatedBy);
        chargeableEventImpl.resetOriginalValues();
        return chargeableEventImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        chargeableEventIndex = objectInput.readLong();
        eventName = objectInput.readUTF();
        applicationInterface = objectInput.readInt();
        eventDescription = objectInput.readUTF();
        isActive = objectInput.readBoolean();
        command = objectInput.readInt();
        priority = objectInput.readInt();
        service = objectInput.readInt();
        messageType = objectInput.readUTF();
        messageClass = objectInput.readUTF();
        direction = objectInput.readUTF();
        destCategory = objectInput.readUTF();
        subscriberLocation = objectInput.readUTF();
        chargingEventLabel = objectInput.readUTF();
        configuredRequest = objectInput.readUTF();
        generatedRequestScript = objectInput.readUTF();
        generatedScriptHash = objectInput.readInt();
        modifiedRequestScript = objectInput.readUTF();
        requestLuaUpdatedOn = objectInput.readLong();
        requestLuaUpdatedby = objectInput.readInt();
        createdOn = objectInput.readLong();
        createdBy = objectInput.readInt();
        lastUpdatedOn = objectInput.readLong();
        lastUpdatedBy = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(chargeableEventIndex);
        if (eventName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventName);
        }
        objectOutput.writeInt(applicationInterface);
        if (eventDescription == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(eventDescription);
        }
        objectOutput.writeBoolean(isActive);
        objectOutput.writeInt(command);
        objectOutput.writeInt(priority);
        objectOutput.writeInt(service);
        if (messageType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(messageType);
        }
        if (messageClass == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(messageClass);
        }
        if (direction == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(direction);
        }
        if (destCategory == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(destCategory);
        }
        if (subscriberLocation == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberLocation);
        }
        if (chargingEventLabel == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(chargingEventLabel);
        }
        if (configuredRequest == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(configuredRequest);
        }
        if (generatedRequestScript == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(generatedRequestScript);
        }
        objectOutput.writeInt(generatedScriptHash);
        if (modifiedRequestScript == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(modifiedRequestScript);
        }
        objectOutput.writeLong(requestLuaUpdatedOn);
        objectOutput.writeInt(requestLuaUpdatedby);
        objectOutput.writeLong(createdOn);
        objectOutput.writeInt(createdBy);
        objectOutput.writeLong(lastUpdatedOn);
        objectOutput.writeInt(lastUpdatedBy);
    }

    public long companyId;
    public long chargeableEventIndex;
    public String eventName;
    public int applicationInterface;
    public String eventDescription;
    public boolean isActive;
    public int command;
    public int priority;
    public int service;
    public String messageType;
    public String messageClass;
    public String direction;
    public String destCategory;
    public String subscriberLocation;
    public String chargingEventLabel;
    public String configuredRequest;
    public String generatedRequestScript;
    public int generatedScriptHash;
    public String modifiedRequestScript;
    public long requestLuaUpdatedOn;
    public int requestLuaUpdatedby;
    public long createdOn;
    public int createdBy;
    public long lastUpdatedOn;
    public int lastUpdatedBy;
}