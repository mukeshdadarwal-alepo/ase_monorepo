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

import com.alepo.se.crm.rc.model.Sessions;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Sessions in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SessionsCacheModel implements CacheModel<Sessions>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SessionsCacheModel))
        {
            return false;
        }
        SessionsCacheModel sessionsCacheModel = (SessionsCacheModel) object;
        if (sessionId.equals(sessionsCacheModel.sessionId))
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, sessionId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(27);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", sessionId=");
        sb.append(sessionId);
        sb.append(", originHost=");
        sb.append(originHost);
        sb.append(", destinationHost=");
        sb.append(destinationHost);
        sb.append(", originRealm=");
        sb.append(originRealm);
        sb.append(", framedIpAddress=");
        sb.append(framedIpAddress);
        sb.append(", startDateTime=");
        sb.append(startDateTime);
        sb.append(", lastUpdateTime=");
        sb.append(lastUpdateTime);
        sb.append(", policyName=");
        sb.append(policyName);
        sb.append(", subscriptionIndex=");
        sb.append(subscriptionIndex);
        sb.append(", destinationRealm=");
        sb.append(destinationRealm);
        sb.append(", chargeLabel=");
        sb.append(chargeLabel);
        sb.append(", acculumulatedBanks=");
        sb.append(acculumulatedBanks);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Sessions toEntityModel()
    {
        SessionsImpl sessionsImpl = new SessionsImpl();
        sessionsImpl.setCompanyId(companyId);
        if (sessionId == null)
        {
            sessionsImpl.setSessionId("");
        }
        else
        {
            sessionsImpl.setSessionId(sessionId);
        }
        if (originHost == null)
        {
            sessionsImpl.setOriginHost("");
        }
        else
        {
            sessionsImpl.setOriginHost(originHost);
        }
        if (destinationHost == null)
        {
            sessionsImpl.setDestinationHost("");
        }
        else
        {
            sessionsImpl.setDestinationHost(destinationHost);
        }
        if (originRealm == null)
        {
            sessionsImpl.setOriginRealm("");
        }
        else
        {
            sessionsImpl.setOriginRealm(originRealm);
        }
        sessionsImpl.setFramedIpAddress(framedIpAddress);
        if (startDateTime == Long.MIN_VALUE)
        {
            sessionsImpl.setStartDateTime(null);
        }
        else
        {
            sessionsImpl.setStartDateTime(new Date(startDateTime));
        }
        if (lastUpdateTime == Long.MIN_VALUE)
        {
            sessionsImpl.setLastUpdateTime(null);
        }
        else
        {
            sessionsImpl.setLastUpdateTime(new Date(lastUpdateTime));
        }
        if (policyName == null)
        {
            sessionsImpl.setPolicyName("");
        }
        else
        {
            sessionsImpl.setPolicyName(policyName);
        }
        sessionsImpl.setSubscriptionIndex(subscriptionIndex);
        if (destinationRealm == null)
        {
            sessionsImpl.setDestinationRealm("");
        }
        else
        {
            sessionsImpl.setDestinationRealm(destinationRealm);
        }
        if (chargeLabel == null)
        {
            sessionsImpl.setChargeLabel("");
        }
        else
        {
            sessionsImpl.setChargeLabel(chargeLabel);
        }
        if (acculumulatedBanks == null)
        {
            sessionsImpl.setAcculumulatedBanks("");
        }
        else
        {
            sessionsImpl.setAcculumulatedBanks(acculumulatedBanks);
        }
        sessionsImpl.resetOriginalValues();
        return sessionsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        sessionId = objectInput.readUTF();
        originHost = objectInput.readUTF();
        destinationHost = objectInput.readUTF();
        originRealm = objectInput.readUTF();
        framedIpAddress = objectInput.readInt();
        startDateTime = objectInput.readLong();
        lastUpdateTime = objectInput.readLong();
        policyName = objectInput.readUTF();
        subscriptionIndex = objectInput.readLong();
        destinationRealm = objectInput.readUTF();
        chargeLabel = objectInput.readUTF();
        acculumulatedBanks = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        if (sessionId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sessionId);
        }
        if (originHost == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(originHost);
        }
        if (destinationHost == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(destinationHost);
        }
        if (originRealm == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(originRealm);
        }
        objectOutput.writeInt(framedIpAddress);
        objectOutput.writeLong(startDateTime);
        objectOutput.writeLong(lastUpdateTime);
        if (policyName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(policyName);
        }
        objectOutput.writeLong(subscriptionIndex);
        if (destinationRealm == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(destinationRealm);
        }
        if (chargeLabel == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(chargeLabel);
        }
        if (acculumulatedBanks == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(acculumulatedBanks);
        }
    }

    public long companyId;
    public String sessionId;
    public String originHost;
    public String destinationHost;
    public String originRealm;
    public int framedIpAddress;
    public long startDateTime;
    public long lastUpdateTime;
    public String policyName;
    public long subscriptionIndex;
    public String destinationRealm;
    public String chargeLabel;
    public String acculumulatedBanks;
}