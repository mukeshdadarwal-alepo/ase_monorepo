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
package com.alepo.se.crm.pg.model.impl;

import com.alepo.se.crm.pg.model.WebPaymentRetryResponse;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing WebPaymentRetryResponse in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class WebPaymentRetryResponseCacheModel implements CacheModel<WebPaymentRetryResponse>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof WebPaymentRetryResponseCacheModel))
        {
            return false;
        }
        WebPaymentRetryResponseCacheModel webPaymentRetryResponseCacheModel = (WebPaymentRetryResponseCacheModel) object;
        if (responseLogIndex == webPaymentRetryResponseCacheModel.responseLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, responseLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(11);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", responseLogIndex=");
        sb.append(responseLogIndex);
        sb.append(", paymentLogIndex=");
        sb.append(paymentLogIndex);
        sb.append(", responseString=");
        sb.append(responseString);
        sb.append(", processingDate=");
        sb.append(processingDate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public WebPaymentRetryResponse toEntityModel()
    {
        WebPaymentRetryResponseImpl webPaymentRetryResponseImpl = new WebPaymentRetryResponseImpl();
        webPaymentRetryResponseImpl.setCompanyId(companyId);
        webPaymentRetryResponseImpl.setResponseLogIndex(responseLogIndex);
        webPaymentRetryResponseImpl.setPaymentLogIndex(paymentLogIndex);
        if (responseString == null)
        {
            webPaymentRetryResponseImpl.setResponseString("");
        }
        else
        {
            webPaymentRetryResponseImpl.setResponseString(responseString);
        }
        if (processingDate == Long.MIN_VALUE)
        {
            webPaymentRetryResponseImpl.setProcessingDate(null);
        }
        else
        {
            webPaymentRetryResponseImpl.setProcessingDate(new Date(processingDate));
        }
        webPaymentRetryResponseImpl.resetOriginalValues();
        return webPaymentRetryResponseImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        responseLogIndex = objectInput.readLong();
        paymentLogIndex = objectInput.readLong();
        responseString = objectInput.readUTF();
        processingDate = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(responseLogIndex);
        objectOutput.writeLong(paymentLogIndex);
        if (responseString == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(responseString);
        }
        objectOutput.writeLong(processingDate);
    }

    public long companyId;
    public long responseLogIndex;
    public long paymentLogIndex;
    public String responseString;
    public long processingDate;
}