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

import com.alepo.se.crm.subscriber.model.ServiceStatusHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing ServiceStatusHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class ServiceStatusHistoryCacheModel implements CacheModel<ServiceStatusHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof ServiceStatusHistoryCacheModel))
        {
            return false;
        }
        ServiceStatusHistoryCacheModel serviceStatusHistoryCacheModel = (ServiceStatusHistoryCacheModel) object;
        if (serviceStatusHistoryIndex == serviceStatusHistoryCacheModel.serviceStatusHistoryIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, serviceStatusHistoryIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(45);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", serviceStatusHistoryIndex=");
        sb.append(serviceStatusHistoryIndex);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", oldStatus=");
        sb.append(oldStatus);
        sb.append(", newStatus=");
        sb.append(newStatus);
        sb.append(", eventDate=");
        sb.append(eventDate);
        sb.append(", customField1=");
        sb.append(customField1);
        sb.append(", customField2=");
        sb.append(customField2);
        sb.append(", customField3=");
        sb.append(customField3);
        sb.append(", customField4=");
        sb.append(customField4);
        sb.append(", customField5=");
        sb.append(customField5);
        sb.append(", customNumField1=");
        sb.append(customNumField1);
        sb.append(", customNumField2=");
        sb.append(customNumField2);
        sb.append(", customNumField3=");
        sb.append(customNumField3);
        sb.append(", customNumField4=");
        sb.append(customNumField4);
        sb.append(", customNumField5=");
        sb.append(customNumField5);
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", customDate3=");
        sb.append(customDate3);
        sb.append(", customDate4=");
        sb.append(customDate4);
        sb.append(", customDate5=");
        sb.append(customDate5);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public ServiceStatusHistory toEntityModel()
    {
        ServiceStatusHistoryImpl serviceStatusHistoryImpl = new ServiceStatusHistoryImpl();
        serviceStatusHistoryImpl.setCompanyId(companyId);
        serviceStatusHistoryImpl.setServiceStatusHistoryIndex(serviceStatusHistoryIndex);
        serviceStatusHistoryImpl.setSubscriberIndex(subscriberIndex);
        serviceStatusHistoryImpl.setServiceTransactionIndex(serviceTransactionIndex);
        serviceStatusHistoryImpl.setOldStatus(oldStatus);
        serviceStatusHistoryImpl.setNewStatus(newStatus);
        if (eventDate == Long.MIN_VALUE)
        {
            serviceStatusHistoryImpl.setEventDate(null);
        }
        else
        {
            serviceStatusHistoryImpl.setEventDate(new Date(eventDate));
        }
        if (customField1 == null)
        {
            serviceStatusHistoryImpl.setCustomField1("");
        }
        else
        {
            serviceStatusHistoryImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            serviceStatusHistoryImpl.setCustomField2("");
        }
        else
        {
            serviceStatusHistoryImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            serviceStatusHistoryImpl.setCustomField3("");
        }
        else
        {
            serviceStatusHistoryImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            serviceStatusHistoryImpl.setCustomField4("");
        }
        else
        {
            serviceStatusHistoryImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            serviceStatusHistoryImpl.setCustomField5("");
        }
        else
        {
            serviceStatusHistoryImpl.setCustomField5(customField5);
        }
        serviceStatusHistoryImpl.setCustomNumField1(customNumField1);
        serviceStatusHistoryImpl.setCustomNumField2(customNumField2);
        serviceStatusHistoryImpl.setCustomNumField3(customNumField3);
        serviceStatusHistoryImpl.setCustomNumField4(customNumField4);
        serviceStatusHistoryImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            serviceStatusHistoryImpl.setCustomDate1(null);
        }
        else
        {
            serviceStatusHistoryImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            serviceStatusHistoryImpl.setCustomDate2(null);
        }
        else
        {
            serviceStatusHistoryImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            serviceStatusHistoryImpl.setCustomDate3(null);
        }
        else
        {
            serviceStatusHistoryImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            serviceStatusHistoryImpl.setCustomDate4(null);
        }
        else
        {
            serviceStatusHistoryImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            serviceStatusHistoryImpl.setCustomDate5(null);
        }
        else
        {
            serviceStatusHistoryImpl.setCustomDate5(new Date(customDate5));
        }
        serviceStatusHistoryImpl.resetOriginalValues();
        return serviceStatusHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        serviceStatusHistoryIndex = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        serviceTransactionIndex = objectInput.readLong();
        oldStatus = objectInput.readInt();
        newStatus = objectInput.readInt();
        eventDate = objectInput.readLong();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readLong();
        customNumField2 = objectInput.readLong();
        customNumField3 = objectInput.readLong();
        customNumField4 = objectInput.readLong();
        customNumField5 = objectInput.readLong();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(serviceStatusHistoryIndex);
        objectOutput.writeLong(subscriberIndex);
        objectOutput.writeLong(serviceTransactionIndex);
        objectOutput.writeInt(oldStatus);
        objectOutput.writeInt(newStatus);
        objectOutput.writeLong(eventDate);
        if (customField1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField1);
        }
        if (customField2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField2);
        }
        if (customField3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField3);
        }
        if (customField4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField4);
        }
        if (customField5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField5);
        }
        objectOutput.writeLong(customNumField1);
        objectOutput.writeLong(customNumField2);
        objectOutput.writeLong(customNumField3);
        objectOutput.writeLong(customNumField4);
        objectOutput.writeLong(customNumField5);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
    }

    public long companyId;
    public long serviceStatusHistoryIndex;
    public long subscriberIndex;
    public long serviceTransactionIndex;
    public int oldStatus;
    public int newStatus;
    public long eventDate;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public long customNumField1;
    public long customNumField2;
    public long customNumField3;
    public long customNumField4;
    public long customNumField5;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
}