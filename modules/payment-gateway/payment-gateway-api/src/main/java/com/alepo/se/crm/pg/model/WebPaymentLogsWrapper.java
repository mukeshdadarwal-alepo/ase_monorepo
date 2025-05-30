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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link WebPaymentLogs}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentLogs
 * @generated
 */
public class WebPaymentLogsWrapper extends BaseModelWrapper<WebPaymentLogs> implements ModelWrapper<WebPaymentLogs>, WebPaymentLogs
{

    public WebPaymentLogsWrapper(WebPaymentLogs webPaymentLogs)
    {
        super(webPaymentLogs);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("paymentLogIndex", getPaymentLogIndex());
        attributes.put("version", getVersion());
        attributes.put("gatewayIndex", getGatewayIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("amount", getAmount());
        attributes.put("retryCount", getRetryCount());
        attributes.put("paymentStatus", getPaymentStatus());
        attributes.put("paymentDate", getPaymentDate());
        attributes.put("lastProcessingDate", getLastProcessingDate());
        attributes.put("txn_ref", getTxn_ref());
        attributes.put("paymentGatewayCode", getPaymentGatewayCode());
        attributes.put("paymentGatewayMessage", getPaymentGatewayMessage());
        attributes.put("postAmountStatusCode", getPostAmountStatusCode());
        attributes.put("postAmountMessage", getPostAmountMessage());
        attributes.put("failureReason", getFailureReason());
        attributes.put("userIpAddress", getUserIpAddress());
        attributes.put("transactionFee", getTransactionFee());
        attributes.put("invoiceNumber", getInvoiceNumber());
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
        Long paymentLogIndex = (Long) attributes.get("paymentLogIndex");
        if (paymentLogIndex != null)
        {
            setPaymentLogIndex(paymentLogIndex);
        }
        Long version = (Long) attributes.get("version");
        if (version != null)
        {
            setVersion(version);
        }
        Long gatewayIndex = (Long) attributes.get("gatewayIndex");
        if (gatewayIndex != null)
        {
            setGatewayIndex(gatewayIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Double amount = (Double) attributes.get("amount");
        if (amount != null)
        {
            setAmount(amount);
        }
        Integer retryCount = (Integer) attributes.get("retryCount");
        if (retryCount != null)
        {
            setRetryCount(retryCount);
        }
        Integer paymentStatus = (Integer) attributes.get("paymentStatus");
        if (paymentStatus != null)
        {
            setPaymentStatus(paymentStatus);
        }
        Date paymentDate = (Date) attributes.get("paymentDate");
        if (paymentDate != null)
        {
            setPaymentDate(paymentDate);
        }
        Date lastProcessingDate = (Date) attributes.get("lastProcessingDate");
        if (lastProcessingDate != null)
        {
            setLastProcessingDate(lastProcessingDate);
        }
        String txn_ref = (String) attributes.get("txn_ref");
        if (txn_ref != null)
        {
            setTxn_ref(txn_ref);
        }
        String paymentGatewayCode = (String) attributes.get("paymentGatewayCode");
        if (paymentGatewayCode != null)
        {
            setPaymentGatewayCode(paymentGatewayCode);
        }
        String paymentGatewayMessage = (String) attributes.get("paymentGatewayMessage");
        if (paymentGatewayMessage != null)
        {
            setPaymentGatewayMessage(paymentGatewayMessage);
        }
        String postAmountStatusCode = (String) attributes.get("postAmountStatusCode");
        if (postAmountStatusCode != null)
        {
            setPostAmountStatusCode(postAmountStatusCode);
        }
        String postAmountMessage = (String) attributes.get("postAmountMessage");
        if (postAmountMessage != null)
        {
            setPostAmountMessage(postAmountMessage);
        }
        String failureReason = (String) attributes.get("failureReason");
        if (failureReason != null)
        {
            setFailureReason(failureReason);
        }
        String userIpAddress = (String) attributes.get("userIpAddress");
        if (userIpAddress != null)
        {
            setUserIpAddress(userIpAddress);
        }
        Float transactionFee = (Float) attributes.get("transactionFee");
        if (transactionFee != null)
        {
            setTransactionFee(transactionFee);
        }
        String invoiceNumber = (String) attributes.get("invoiceNumber");
        if (invoiceNumber != null)
        {
            setInvoiceNumber(invoiceNumber);
        }
    }


    /**
     * Returns the amount of this web payment logs.
     *
     * @return the amount of this web payment logs
     */
    @Override
    public double getAmount()
    {
        return model.getAmount();
    }


    /**
     * Returns the company ID of this web payment logs.
     *
     * @return the company ID of this web payment logs
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the failure reason of this web payment logs.
     *
     * @return the failure reason of this web payment logs
     */
    @Override
    public String getFailureReason()
    {
        return model.getFailureReason();
    }


    /**
     * Returns the gateway index of this web payment logs.
     *
     * @return the gateway index of this web payment logs
     */
    @Override
    public long getGatewayIndex()
    {
        return model.getGatewayIndex();
    }


    /**
     * Returns the invoice number of this web payment logs.
     *
     * @return the invoice number of this web payment logs
     */
    @Override
    public String getInvoiceNumber()
    {
        return model.getInvoiceNumber();
    }


    /**
     * Returns the last processing date of this web payment logs.
     *
     * @return the last processing date of this web payment logs
     */
    @Override
    public Date getLastProcessingDate()
    {
        return model.getLastProcessingDate();
    }


    /**
     * Returns the payment date of this web payment logs.
     *
     * @return the payment date of this web payment logs
     */
    @Override
    public Date getPaymentDate()
    {
        return model.getPaymentDate();
    }


    /**
     * Returns the payment gateway code of this web payment logs.
     *
     * @return the payment gateway code of this web payment logs
     */
    @Override
    public String getPaymentGatewayCode()
    {
        return model.getPaymentGatewayCode();
    }


    /**
     * Returns the payment gateway message of this web payment logs.
     *
     * @return the payment gateway message of this web payment logs
     */
    @Override
    public String getPaymentGatewayMessage()
    {
        return model.getPaymentGatewayMessage();
    }


    /**
     * Returns the payment log index of this web payment logs.
     *
     * @return the payment log index of this web payment logs
     */
    @Override
    public long getPaymentLogIndex()
    {
        return model.getPaymentLogIndex();
    }


    /**
     * Returns the payment status of this web payment logs.
     *
     * @return the payment status of this web payment logs
     */
    @Override
    public int getPaymentStatus()
    {
        return model.getPaymentStatus();
    }


    /**
     * Returns the post amount message of this web payment logs.
     *
     * @return the post amount message of this web payment logs
     */
    @Override
    public String getPostAmountMessage()
    {
        return model.getPostAmountMessage();
    }


    /**
     * Returns the post amount status code of this web payment logs.
     *
     * @return the post amount status code of this web payment logs
     */
    @Override
    public String getPostAmountStatusCode()
    {
        return model.getPostAmountStatusCode();
    }


    /**
     * Returns the primary key of this web payment logs.
     *
     * @return the primary key of this web payment logs
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the retry count of this web payment logs.
     *
     * @return the retry count of this web payment logs
     */
    @Override
    public int getRetryCount()
    {
        return model.getRetryCount();
    }


    /**
     * Returns the transaction fee of this web payment logs.
     *
     * @return the transaction fee of this web payment logs
     */
    @Override
    public float getTransactionFee()
    {
        return model.getTransactionFee();
    }


    /**
     * Returns the txn_ref of this web payment logs.
     *
     * @return the txn_ref of this web payment logs
     */
    @Override
    public String getTxn_ref()
    {
        return model.getTxn_ref();
    }


    /**
     * Returns the user index of this web payment logs.
     *
     * @return the user index of this web payment logs
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    /**
     * Returns the user ip address of this web payment logs.
     *
     * @return the user ip address of this web payment logs
     */
    @Override
    public String getUserIpAddress()
    {
        return model.getUserIpAddress();
    }


    /**
     * Returns the version of this web payment logs.
     *
     * @return the version of this web payment logs
     */
    @Override
    public long getVersion()
    {
        return model.getVersion();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the amount of this web payment logs.
     *
     * @param amount the amount of this web payment logs
     */
    @Override
    public void setAmount(double amount)
    {
        model.setAmount(amount);
    }


    /**
     * Sets the company ID of this web payment logs.
     *
     * @param companyId the company ID of this web payment logs
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the failure reason of this web payment logs.
     *
     * @param failureReason the failure reason of this web payment logs
     */
    @Override
    public void setFailureReason(String failureReason)
    {
        model.setFailureReason(failureReason);
    }


    /**
     * Sets the gateway index of this web payment logs.
     *
     * @param gatewayIndex the gateway index of this web payment logs
     */
    @Override
    public void setGatewayIndex(long gatewayIndex)
    {
        model.setGatewayIndex(gatewayIndex);
    }


    /**
     * Sets the invoice number of this web payment logs.
     *
     * @param invoiceNumber the invoice number of this web payment logs
     */
    @Override
    public void setInvoiceNumber(String invoiceNumber)
    {
        model.setInvoiceNumber(invoiceNumber);
    }


    /**
     * Sets the last processing date of this web payment logs.
     *
     * @param lastProcessingDate the last processing date of this web payment logs
     */
    @Override
    public void setLastProcessingDate(Date lastProcessingDate)
    {
        model.setLastProcessingDate(lastProcessingDate);
    }


    /**
     * Sets the payment date of this web payment logs.
     *
     * @param paymentDate the payment date of this web payment logs
     */
    @Override
    public void setPaymentDate(Date paymentDate)
    {
        model.setPaymentDate(paymentDate);
    }


    /**
     * Sets the payment gateway code of this web payment logs.
     *
     * @param paymentGatewayCode the payment gateway code of this web payment logs
     */
    @Override
    public void setPaymentGatewayCode(String paymentGatewayCode)
    {
        model.setPaymentGatewayCode(paymentGatewayCode);
    }


    /**
     * Sets the payment gateway message of this web payment logs.
     *
     * @param paymentGatewayMessage the payment gateway message of this web payment logs
     */
    @Override
    public void setPaymentGatewayMessage(String paymentGatewayMessage)
    {
        model.setPaymentGatewayMessage(paymentGatewayMessage);
    }


    /**
     * Sets the payment log index of this web payment logs.
     *
     * @param paymentLogIndex the payment log index of this web payment logs
     */
    @Override
    public void setPaymentLogIndex(long paymentLogIndex)
    {
        model.setPaymentLogIndex(paymentLogIndex);
    }


    /**
     * Sets the payment status of this web payment logs.
     *
     * @param paymentStatus the payment status of this web payment logs
     */
    @Override
    public void setPaymentStatus(int paymentStatus)
    {
        model.setPaymentStatus(paymentStatus);
    }


    /**
     * Sets the post amount message of this web payment logs.
     *
     * @param postAmountMessage the post amount message of this web payment logs
     */
    @Override
    public void setPostAmountMessage(String postAmountMessage)
    {
        model.setPostAmountMessage(postAmountMessage);
    }


    /**
     * Sets the post amount status code of this web payment logs.
     *
     * @param postAmountStatusCode the post amount status code of this web payment logs
     */
    @Override
    public void setPostAmountStatusCode(String postAmountStatusCode)
    {
        model.setPostAmountStatusCode(postAmountStatusCode);
    }


    /**
     * Sets the primary key of this web payment logs.
     *
     * @param primaryKey the primary key of this web payment logs
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the retry count of this web payment logs.
     *
     * @param retryCount the retry count of this web payment logs
     */
    @Override
    public void setRetryCount(int retryCount)
    {
        model.setRetryCount(retryCount);
    }


    /**
     * Sets the transaction fee of this web payment logs.
     *
     * @param transactionFee the transaction fee of this web payment logs
     */
    @Override
    public void setTransactionFee(float transactionFee)
    {
        model.setTransactionFee(transactionFee);
    }


    /**
     * Sets the txn_ref of this web payment logs.
     *
     * @param txn_ref the txn_ref of this web payment logs
     */
    @Override
    public void setTxn_ref(String txn_ref)
    {
        model.setTxn_ref(txn_ref);
    }


    /**
     * Sets the user index of this web payment logs.
     *
     * @param userIndex the user index of this web payment logs
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    /**
     * Sets the user ip address of this web payment logs.
     *
     * @param userIpAddress the user ip address of this web payment logs
     */
    @Override
    public void setUserIpAddress(String userIpAddress)
    {
        model.setUserIpAddress(userIpAddress);
    }


    /**
     * Sets the version of this web payment logs.
     *
     * @param version the version of this web payment logs
     */
    @Override
    public void setVersion(long version)
    {
        model.setVersion(version);
    }


    @Override
    protected WebPaymentLogsWrapper wrap(WebPaymentLogs webPaymentLogs)
    {
        return new WebPaymentLogsWrapper(webPaymentLogs);
    }
}