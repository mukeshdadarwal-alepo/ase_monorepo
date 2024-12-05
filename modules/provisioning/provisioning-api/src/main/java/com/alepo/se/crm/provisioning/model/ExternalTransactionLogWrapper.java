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
package com.alepo.se.crm.provisioning.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ExternalTransactionLog}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ExternalTransactionLog
 * @generated
 */
public class ExternalTransactionLogWrapper extends BaseModelWrapper<ExternalTransactionLog>
        implements
            ExternalTransactionLog,
            ModelWrapper<ExternalTransactionLog>
{

    public ExternalTransactionLogWrapper(ExternalTransactionLog externalTransactionLog)
    {
        super(externalTransactionLog);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("transactionLogIndex", getTransactionLogIndex());
        attributes.put("transactionTime", getTransactionTime());
        attributes.put("userId", getUserId());
        attributes.put("transactionType", getTransactionType());
        attributes.put("transactionData", getTransactionData());
        attributes.put("externalSystem", getExternalSystem());
        attributes.put("transactionResult", getTransactionResult());
        attributes.put("responseCode", getResponseCode());
        attributes.put("requestType", getRequestType());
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
        Integer transactionLogIndex = (Integer) attributes.get("transactionLogIndex");
        if (transactionLogIndex != null)
        {
            setTransactionLogIndex(transactionLogIndex);
        }
        Date transactionTime = (Date) attributes.get("transactionTime");
        if (transactionTime != null)
        {
            setTransactionTime(transactionTime);
        }
        String userId = (String) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
        Integer transactionType = (Integer) attributes.get("transactionType");
        if (transactionType != null)
        {
            setTransactionType(transactionType);
        }
        String transactionData = (String) attributes.get("transactionData");
        if (transactionData != null)
        {
            setTransactionData(transactionData);
        }
        Integer externalSystem = (Integer) attributes.get("externalSystem");
        if (externalSystem != null)
        {
            setExternalSystem(externalSystem);
        }
        Integer transactionResult = (Integer) attributes.get("transactionResult");
        if (transactionResult != null)
        {
            setTransactionResult(transactionResult);
        }
        Integer responseCode = (Integer) attributes.get("responseCode");
        if (responseCode != null)
        {
            setResponseCode(responseCode);
        }
        Integer requestType = (Integer) attributes.get("requestType");
        if (requestType != null)
        {
            setRequestType(requestType);
        }
    }


    /**
     * Returns the company ID of this external transaction log.
     *
     * @return the company ID of this external transaction log
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the external system of this external transaction log.
     *
     * @return the external system of this external transaction log
     */
    @Override
    public int getExternalSystem()
    {
        return model.getExternalSystem();
    }


    /**
     * Returns the primary key of this external transaction log.
     *
     * @return the primary key of this external transaction log
     */
    @Override
    public int getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the request type of this external transaction log.
     *
     * @return the request type of this external transaction log
     */
    @Override
    public int getRequestType()
    {
        return model.getRequestType();
    }


    /**
     * Returns the response code of this external transaction log.
     *
     * @return the response code of this external transaction log
     */
    @Override
    public int getResponseCode()
    {
        return model.getResponseCode();
    }


    /**
     * Returns the transaction data of this external transaction log.
     *
     * @return the transaction data of this external transaction log
     */
    @Override
    public String getTransactionData()
    {
        return model.getTransactionData();
    }


    /**
     * Returns the transaction log index of this external transaction log.
     *
     * @return the transaction log index of this external transaction log
     */
    @Override
    public int getTransactionLogIndex()
    {
        return model.getTransactionLogIndex();
    }


    /**
     * Returns the transaction result of this external transaction log.
     *
     * @return the transaction result of this external transaction log
     */
    @Override
    public int getTransactionResult()
    {
        return model.getTransactionResult();
    }


    /**
     * Returns the transaction time of this external transaction log.
     *
     * @return the transaction time of this external transaction log
     */
    @Override
    public Date getTransactionTime()
    {
        return model.getTransactionTime();
    }


    /**
     * Returns the transaction type of this external transaction log.
     *
     * @return the transaction type of this external transaction log
     */
    @Override
    public int getTransactionType()
    {
        return model.getTransactionType();
    }


    /**
     * Returns the user ID of this external transaction log.
     *
     * @return the user ID of this external transaction log
     */
    @Override
    public String getUserId()
    {
        return model.getUserId();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this external transaction log.
     *
     * @param companyId the company ID of this external transaction log
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the external system of this external transaction log.
     *
     * @param externalSystem the external system of this external transaction log
     */
    @Override
    public void setExternalSystem(int externalSystem)
    {
        model.setExternalSystem(externalSystem);
    }


    /**
     * Sets the primary key of this external transaction log.
     *
     * @param primaryKey the primary key of this external transaction log
     */
    @Override
    public void setPrimaryKey(int primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the request type of this external transaction log.
     *
     * @param requestType the request type of this external transaction log
     */
    @Override
    public void setRequestType(int requestType)
    {
        model.setRequestType(requestType);
    }


    /**
     * Sets the response code of this external transaction log.
     *
     * @param responseCode the response code of this external transaction log
     */
    @Override
    public void setResponseCode(int responseCode)
    {
        model.setResponseCode(responseCode);
    }


    /**
     * Sets the transaction data of this external transaction log.
     *
     * @param transactionData the transaction data of this external transaction log
     */
    @Override
    public void setTransactionData(String transactionData)
    {
        model.setTransactionData(transactionData);
    }


    /**
     * Sets the transaction log index of this external transaction log.
     *
     * @param transactionLogIndex the transaction log index of this external transaction
     *            log
     */
    @Override
    public void setTransactionLogIndex(int transactionLogIndex)
    {
        model.setTransactionLogIndex(transactionLogIndex);
    }


    /**
     * Sets the transaction result of this external transaction log.
     *
     * @param transactionResult the transaction result of this external transaction log
     */
    @Override
    public void setTransactionResult(int transactionResult)
    {
        model.setTransactionResult(transactionResult);
    }


    /**
     * Sets the transaction time of this external transaction log.
     *
     * @param transactionTime the transaction time of this external transaction log
     */
    @Override
    public void setTransactionTime(Date transactionTime)
    {
        model.setTransactionTime(transactionTime);
    }


    /**
     * Sets the transaction type of this external transaction log.
     *
     * @param transactionType the transaction type of this external transaction log
     */
    @Override
    public void setTransactionType(int transactionType)
    {
        model.setTransactionType(transactionType);
    }


    /**
     * Sets the user ID of this external transaction log.
     *
     * @param userId the user ID of this external transaction log
     */
    @Override
    public void setUserId(String userId)
    {
        model.setUserId(userId);
    }


    @Override
    protected ExternalTransactionLogWrapper wrap(ExternalTransactionLog externalTransactionLog)
    {
        return new ExternalTransactionLogWrapper(externalTransactionLog);
    }
}