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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.PinHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PinHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PinHistoryCacheModel implements CacheModel<PinHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PinHistoryCacheModel))
        {
            return false;
        }
        PinHistoryCacheModel pinHistoryCacheModel = (PinHistoryCacheModel) object;
        if (pinHistoryIndex == pinHistoryCacheModel.pinHistoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, pinHistoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", pinHistoryIndex=");
        sb.append(pinHistoryIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", pin=");
        sb.append(pin);
        sb.append(", updatedTimeStamp=");
        sb.append(updatedTimeStamp);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PinHistory toEntityModel()
    {
        PinHistoryImpl pinHistoryImpl = new PinHistoryImpl();
        pinHistoryImpl.setCompanyId(companyId);
        pinHistoryImpl.setPinHistoryIndex(pinHistoryIndex);
        pinHistoryImpl.setSubscriberIndex(subscriberIndex);
        if (pin == null)
        {
            pinHistoryImpl.setPin("");
        }
        else
        {
            pinHistoryImpl.setPin(pin);
        }
        if (updatedTimeStamp == Long.MIN_VALUE)
        {
            pinHistoryImpl.setUpdatedTimeStamp(null);
        }
        else
        {
            pinHistoryImpl.setUpdatedTimeStamp(new Date(updatedTimeStamp));
        }
        pinHistoryImpl.resetOriginalValues();
        return pinHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        pinHistoryIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        pin = objectInput.readUTF();
        updatedTimeStamp = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(pinHistoryIndex);
        objectOutput.writeLong(subscriberIndex);
        if (pin == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pin);
        }
        objectOutput.writeLong(updatedTimeStamp);
    }

    public long companyId;
    public long pinHistoryIndex;
    public long subscriberIndex;
    public String pin;
    public long updatedTimeStamp;
}