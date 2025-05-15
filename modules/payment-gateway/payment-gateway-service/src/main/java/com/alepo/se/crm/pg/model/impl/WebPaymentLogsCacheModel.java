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

import com.alepo.se.crm.pg.model.WebPaymentLogs;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing WebPaymentLogs in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class WebPaymentLogsCacheModel implements CacheModel<WebPaymentLogs>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof WebPaymentLogsCacheModel))
        {
            return false;
        }
        WebPaymentLogsCacheModel webPaymentLogsCacheModel = (WebPaymentLogsCacheModel) object;
        if (paymentLogIndex == webPaymentLogsCacheModel.paymentLogIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, paymentLogIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(39);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", paymentLogIndex=");
        sb.append(paymentLogIndex);
        sb.append(", version=");
        sb.append(version);
        sb.append(", gatewayIndex=");
        sb.append(gatewayIndex);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", amount=");
        sb.append(amount);
        sb.append(", retryCount=");
        sb.append(retryCount);
        sb.append(", paymentStatus=");
        sb.append(paymentStatus);
        sb.append(", paymentDate=");
        sb.append(paymentDate);
        sb.append(", lastProcessingDate=");
        sb.append(lastProcessingDate);
        sb.append(", txn_ref=");
        sb.append(txn_ref);
        sb.append(", paymentGatewayCode=");
        sb.append(paymentGatewayCode);
        sb.append(", paymentGatewayMessage=");
        sb.append(paymentGatewayMessage);
        sb.append(", postAmountStatusCode=");
        sb.append(postAmountStatusCode);
        sb.append(", postAmountMessage=");
        sb.append(postAmountMessage);
        sb.append(", failureReason=");
        sb.append(failureReason);
        sb.append(", userIpAddress=");
        sb.append(userIpAddress);
        sb.append(", transactionFee=");
        sb.append(transactionFee);
        sb.append(", invoiceNumber=");
        sb.append(invoiceNumber);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public WebPaymentLogs toEntityModel()
    {
        WebPaymentLogsImpl webPaymentLogsImpl = new WebPaymentLogsImpl();
        webPaymentLogsImpl.setCompanyId(companyId);
        webPaymentLogsImpl.setPaymentLogIndex(paymentLogIndex);
        webPaymentLogsImpl.setVersion(version);
        webPaymentLogsImpl.setGatewayIndex(gatewayIndex);
        webPaymentLogsImpl.setUserIndex(userIndex);
        webPaymentLogsImpl.setAmount(amount);
        webPaymentLogsImpl.setRetryCount(retryCount);
        webPaymentLogsImpl.setPaymentStatus(paymentStatus);
        if (paymentDate == Long.MIN_VALUE)
        {
            webPaymentLogsImpl.setPaymentDate(null);
        }
        else
        {
            webPaymentLogsImpl.setPaymentDate(new Date(paymentDate));
        }
        if (lastProcessingDate == Long.MIN_VALUE)
        {
            webPaymentLogsImpl.setLastProcessingDate(null);
        }
        else
        {
            webPaymentLogsImpl.setLastProcessingDate(new Date(lastProcessingDate));
        }
        if (txn_ref == null)
        {
            webPaymentLogsImpl.setTxn_ref("");
        }
        else
        {
            webPaymentLogsImpl.setTxn_ref(txn_ref);
        }
        if (paymentGatewayCode == null)
        {
            webPaymentLogsImpl.setPaymentGatewayCode("");
        }
        else
        {
            webPaymentLogsImpl.setPaymentGatewayCode(paymentGatewayCode);
        }
        if (paymentGatewayMessage == null)
        {
            webPaymentLogsImpl.setPaymentGatewayMessage("");
        }
        else
        {
            webPaymentLogsImpl.setPaymentGatewayMessage(paymentGatewayMessage);
        }
        if (postAmountStatusCode == null)
        {
            webPaymentLogsImpl.setPostAmountStatusCode("");
        }
        else
        {
            webPaymentLogsImpl.setPostAmountStatusCode(postAmountStatusCode);
        }
        if (postAmountMessage == null)
        {
            webPaymentLogsImpl.setPostAmountMessage("");
        }
        else
        {
            webPaymentLogsImpl.setPostAmountMessage(postAmountMessage);
        }
        if (failureReason == null)
        {
            webPaymentLogsImpl.setFailureReason("");
        }
        else
        {
            webPaymentLogsImpl.setFailureReason(failureReason);
        }
        if (userIpAddress == null)
        {
            webPaymentLogsImpl.setUserIpAddress("");
        }
        else
        {
            webPaymentLogsImpl.setUserIpAddress(userIpAddress);
        }
        webPaymentLogsImpl.setTransactionFee(transactionFee);
        if (invoiceNumber == null)
        {
            webPaymentLogsImpl.setInvoiceNumber("");
        }
        else
        {
            webPaymentLogsImpl.setInvoiceNumber(invoiceNumber);
        }
        webPaymentLogsImpl.resetOriginalValues();
        return webPaymentLogsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        paymentLogIndex = objectInput.readLong();
        version = objectInput.readLong();
        gatewayIndex = objectInput.readLong();
        userIndex = objectInput.readLong();
        amount = objectInput.readDouble();
        retryCount = objectInput.readInt();
        paymentStatus = objectInput.readInt();
        paymentDate = objectInput.readLong();
        lastProcessingDate = objectInput.readLong();
        txn_ref = objectInput.readUTF();
        paymentGatewayCode = objectInput.readUTF();
        paymentGatewayMessage = objectInput.readUTF();
        postAmountStatusCode = objectInput.readUTF();
        postAmountMessage = objectInput.readUTF();
        failureReason = objectInput.readUTF();
        userIpAddress = objectInput.readUTF();
        transactionFee = objectInput.readFloat();
        invoiceNumber = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(paymentLogIndex);
        objectOutput.writeLong(version);
        objectOutput.writeLong(gatewayIndex);
        objectOutput.writeLong(userIndex);
        objectOutput.writeDouble(amount);
        objectOutput.writeInt(retryCount);
        objectOutput.writeInt(paymentStatus);
        objectOutput.writeLong(paymentDate);
        objectOutput.writeLong(lastProcessingDate);
        if (txn_ref == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(txn_ref);
        }
        if (paymentGatewayCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentGatewayCode);
        }
        if (paymentGatewayMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(paymentGatewayMessage);
        }
        if (postAmountStatusCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(postAmountStatusCode);
        }
        if (postAmountMessage == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(postAmountMessage);
        }
        if (failureReason == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(failureReason);
        }
        if (userIpAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userIpAddress);
        }
        objectOutput.writeFloat(transactionFee);
        if (invoiceNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(invoiceNumber);
        }
    }

    public long companyId;
    public long paymentLogIndex;
    public long version;
    public long gatewayIndex;
    public long userIndex;
    public double amount;
    public int retryCount;
    public int paymentStatus;
    public long paymentDate;
    public long lastProcessingDate;
    public String txn_ref;
    public String paymentGatewayCode;
    public String paymentGatewayMessage;
    public String postAmountStatusCode;
    public String postAmountMessage;
    public String failureReason;
    public String userIpAddress;
    public float transactionFee;
    public String invoiceNumber;
}