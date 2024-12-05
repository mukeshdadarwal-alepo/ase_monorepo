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

import com.alepo.se.crm.subscriber.model.QrCodeHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing QrCodeHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class QrCodeHistoryCacheModel implements CacheModel<QrCodeHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof QrCodeHistoryCacheModel))
        {
            return false;
        }
        QrCodeHistoryCacheModel qrCodeHistoryCacheModel = (QrCodeHistoryCacheModel) object;
        if (qrCodeHistoryIndex == qrCodeHistoryCacheModel.qrCodeHistoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, qrCodeHistoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(25);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", qrCodeHistoryIndex=");
        sb.append(qrCodeHistoryIndex);
        sb.append(", historyDate=");
        sb.append(historyDate);
        sb.append(", qrCodeIndex=");
        sb.append(qrCodeIndex);
        sb.append(", generateDate=");
        sb.append(generateDate);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", sentTime=");
        sb.append(sentTime);
        sb.append(", status=");
        sb.append(status);
        sb.append(", qrcodeString=");
        sb.append(qrcodeString);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", entity=");
        sb.append(entity);
        sb.append(", entityIndex=");
        sb.append(entityIndex);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public QrCodeHistory toEntityModel()
    {
        QrCodeHistoryImpl qrCodeHistoryImpl = new QrCodeHistoryImpl();
        qrCodeHistoryImpl.setCompanyId(companyId);
        qrCodeHistoryImpl.setQrCodeHistoryIndex(qrCodeHistoryIndex);
        if (historyDate == Long.MIN_VALUE)
        {
            qrCodeHistoryImpl.setHistoryDate(null);
        }
        else
        {
            qrCodeHistoryImpl.setHistoryDate(new Date(historyDate));
        }
        qrCodeHistoryImpl.setQrCodeIndex(qrCodeIndex);
        if (generateDate == Long.MIN_VALUE)
        {
            qrCodeHistoryImpl.setGenerateDate(null);
        }
        else
        {
            qrCodeHistoryImpl.setGenerateDate(new Date(generateDate));
        }
        if (expiryDate == Long.MIN_VALUE)
        {
            qrCodeHistoryImpl.setExpiryDate(null);
        }
        else
        {
            qrCodeHistoryImpl.setExpiryDate(new Date(expiryDate));
        }
        if (sentTime == Long.MIN_VALUE)
        {
            qrCodeHistoryImpl.setSentTime(null);
        }
        else
        {
            qrCodeHistoryImpl.setSentTime(new Date(sentTime));
        }
        qrCodeHistoryImpl.setStatus(status);
        if (qrcodeString == null)
        {
            qrCodeHistoryImpl.setQrcodeString("");
        }
        else
        {
            qrCodeHistoryImpl.setQrcodeString(qrcodeString);
        }
        qrCodeHistoryImpl.setSubscriberIndex(subscriberIndex);
        if (entity == null)
        {
            qrCodeHistoryImpl.setEntity("");
        }
        else
        {
            qrCodeHistoryImpl.setEntity(entity);
        }
        qrCodeHistoryImpl.setEntityIndex(entityIndex);
        qrCodeHistoryImpl.resetOriginalValues();
        return qrCodeHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        qrCodeHistoryIndex = objectInput.readLong();
        historyDate = objectInput.readLong();
        qrCodeIndex = objectInput.readLong();
        generateDate = objectInput.readLong();
        expiryDate = objectInput.readLong();
        sentTime = objectInput.readLong();
        status = objectInput.readInt();
        qrcodeString = objectInput.readUTF();
        subscriberIndex = objectInput.readLong();
        entity = objectInput.readUTF();
        entityIndex = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(qrCodeHistoryIndex);
        objectOutput.writeLong(historyDate);
        objectOutput.writeLong(qrCodeIndex);
        objectOutput.writeLong(generateDate);
        objectOutput.writeLong(expiryDate);
        objectOutput.writeLong(sentTime);
        objectOutput.writeInt(status);
        if (qrcodeString == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(qrcodeString);
        }
        objectOutput.writeLong(subscriberIndex);
        if (entity == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(entity);
        }
        objectOutput.writeLong(entityIndex);
    }

    public long companyId;
    public long qrCodeHistoryIndex;
    public long historyDate;
    public long qrCodeIndex;
    public long generateDate;
    public long expiryDate;
    public long sentTime;
    public int status;
    public String qrcodeString;
    public long subscriberIndex;
    public String entity;
    public long entityIndex;
}