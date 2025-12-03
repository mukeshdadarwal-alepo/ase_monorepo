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
package com.alepo.se.crm.pg.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class WebPaymentLogsSoap implements Serializable
{

    public static WebPaymentLogsSoap toSoapModel(WebPaymentLogs model)
    {
        WebPaymentLogsSoap soapModel = new WebPaymentLogsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setPaymentLogIndex(model.getPaymentLogIndex());
        soapModel.setVersion(model.getVersion());
        soapModel.setGatewayIndex(model.getGatewayIndex());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setAmount(model.getAmount());
        soapModel.setRetryCount(model.getRetryCount());
        soapModel.setPaymentStatus(model.getPaymentStatus());
        soapModel.setPaymentDate(model.getPaymentDate());
        soapModel.setLastProcessingDate(model.getLastProcessingDate());
        soapModel.setTxn_ref(model.getTxn_ref());
        soapModel.setPaymentGatewayCode(model.getPaymentGatewayCode());
        soapModel.setPaymentGatewayMessage(model.getPaymentGatewayMessage());
        soapModel.setPostAmountStatusCode(model.getPostAmountStatusCode());
        soapModel.setPostAmountMessage(model.getPostAmountMessage());
        soapModel.setFailureReason(model.getFailureReason());
        soapModel.setUserIpAddress(model.getUserIpAddress());
        soapModel.setTransactionFee(model.getTransactionFee());
        soapModel.setInvoiceNumber(model.getInvoiceNumber());
        return soapModel;
    }


    public static WebPaymentLogsSoap[] toSoapModels(WebPaymentLogs[] models)
    {
        WebPaymentLogsSoap[] soapModels = new WebPaymentLogsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static WebPaymentLogsSoap[][] toSoapModels(WebPaymentLogs[][] models)
    {
        WebPaymentLogsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new WebPaymentLogsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new WebPaymentLogsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static WebPaymentLogsSoap[] toSoapModels(List<WebPaymentLogs> models)
    {
        List<WebPaymentLogsSoap> soapModels = new ArrayList<WebPaymentLogsSoap>(models.size());
        for (WebPaymentLogs model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new WebPaymentLogsSoap[soapModels.size()]);
    }


    public WebPaymentLogsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _paymentLogIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setPaymentLogIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getPaymentLogIndex()
    {
        return _paymentLogIndex;
    }


    public void setPaymentLogIndex(long paymentLogIndex)
    {
        _paymentLogIndex = paymentLogIndex;
    }


    public long getVersion()
    {
        return _version;
    }


    public void setVersion(long version)
    {
        _version = version;
    }


    public long getGatewayIndex()
    {
        return _gatewayIndex;
    }


    public void setGatewayIndex(long gatewayIndex)
    {
        _gatewayIndex = gatewayIndex;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public double getAmount()
    {
        return _amount;
    }


    public void setAmount(double amount)
    {
        _amount = amount;
    }


    public int getRetryCount()
    {
        return _retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        _retryCount = retryCount;
    }


    public int getPaymentStatus()
    {
        return _paymentStatus;
    }


    public void setPaymentStatus(int paymentStatus)
    {
        _paymentStatus = paymentStatus;
    }


    public Date getPaymentDate()
    {
        return _paymentDate;
    }


    public void setPaymentDate(Date paymentDate)
    {
        _paymentDate = paymentDate;
    }


    public Date getLastProcessingDate()
    {
        return _lastProcessingDate;
    }


    public void setLastProcessingDate(Date lastProcessingDate)
    {
        _lastProcessingDate = lastProcessingDate;
    }


    public String getTxn_ref()
    {
        return _txn_ref;
    }


    public void setTxn_ref(String txn_ref)
    {
        _txn_ref = txn_ref;
    }


    public String getPaymentGatewayCode()
    {
        return _paymentGatewayCode;
    }


    public void setPaymentGatewayCode(String paymentGatewayCode)
    {
        _paymentGatewayCode = paymentGatewayCode;
    }


    public String getPaymentGatewayMessage()
    {
        return _paymentGatewayMessage;
    }


    public void setPaymentGatewayMessage(String paymentGatewayMessage)
    {
        _paymentGatewayMessage = paymentGatewayMessage;
    }


    public String getPostAmountStatusCode()
    {
        return _postAmountStatusCode;
    }


    public void setPostAmountStatusCode(String postAmountStatusCode)
    {
        _postAmountStatusCode = postAmountStatusCode;
    }


    public String getPostAmountMessage()
    {
        return _postAmountMessage;
    }


    public void setPostAmountMessage(String postAmountMessage)
    {
        _postAmountMessage = postAmountMessage;
    }


    public String getFailureReason()
    {
        return _failureReason;
    }


    public void setFailureReason(String failureReason)
    {
        _failureReason = failureReason;
    }


    public String getUserIpAddress()
    {
        return _userIpAddress;
    }


    public void setUserIpAddress(String userIpAddress)
    {
        _userIpAddress = userIpAddress;
    }


    public float getTransactionFee()
    {
        return _transactionFee;
    }


    public void setTransactionFee(float transactionFee)
    {
        _transactionFee = transactionFee;
    }


    public String getInvoiceNumber()
    {
        return _invoiceNumber;
    }


    public void setInvoiceNumber(String invoiceNumber)
    {
        _invoiceNumber = invoiceNumber;
    }

    private long _companyId;
    private long _paymentLogIndex;
    private long _version;
    private long _gatewayIndex;
    private long _userIndex;
    private double _amount;
    private int _retryCount;
    private int _paymentStatus;
    private Date _paymentDate;
    private Date _lastProcessingDate;
    private String _txn_ref;
    private String _paymentGatewayCode;
    private String _paymentGatewayMessage;
    private String _postAmountStatusCode;
    private String _postAmountMessage;
    private String _failureReason;
    private String _userIpAddress;
    private float _transactionFee;
    private String _invoiceNumber;
}