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
package com.alepo.se.crm.subscriber.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link RewardPointsStatement}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointsStatement
 * @generated
 */
public class RewardPointsStatementWrapper extends BaseModelWrapper<RewardPointsStatement>
        implements
            ModelWrapper<RewardPointsStatement>,
            RewardPointsStatement
{

    public RewardPointsStatementWrapper(RewardPointsStatement rewardPointsStatement)
    {
        super(rewardPointsStatement);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("historyIndex", getHistoryIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("transactionValue", getTransactionValue());
        attributes.put("transactionType", getTransactionType());
        attributes.put("operationsEventIndex", getOperationsEventIndex());
        attributes.put("offerName", getOfferName());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("performedBy", getPerformedBy());
        attributes.put("comments", getComments());
        attributes.put("paymentNumber", getPaymentNumber());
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
        Long historyIndex = (Long) attributes.get("historyIndex");
        if (historyIndex != null)
        {
            setHistoryIndex(historyIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Long transactionValue = (Long) attributes.get("transactionValue");
        if (transactionValue != null)
        {
            setTransactionValue(transactionValue);
        }
        String transactionType = (String) attributes.get("transactionType");
        if (transactionType != null)
        {
            setTransactionType(transactionType);
        }
        Long operationsEventIndex = (Long) attributes.get("operationsEventIndex");
        if (operationsEventIndex != null)
        {
            setOperationsEventIndex(operationsEventIndex);
        }
        String offerName = (String) attributes.get("offerName");
        if (offerName != null)
        {
            setOfferName(offerName);
        }
        Date transactionDate = (Date) attributes.get("transactionDate");
        if (transactionDate != null)
        {
            setTransactionDate(transactionDate);
        }
        Date expiryDate = (Date) attributes.get("expiryDate");
        if (expiryDate != null)
        {
            setExpiryDate(expiryDate);
        }
        String performedBy = (String) attributes.get("performedBy");
        if (performedBy != null)
        {
            setPerformedBy(performedBy);
        }
        String comments = (String) attributes.get("comments");
        if (comments != null)
        {
            setComments(comments);
        }
        Long paymentNumber = (Long) attributes.get("paymentNumber");
        if (paymentNumber != null)
        {
            setPaymentNumber(paymentNumber);
        }
    }


    /**
     * Returns the comments of this reward points statement.
     *
     * @return the comments of this reward points statement
     */
    @Override
    public String getComments()
    {
        return model.getComments();
    }


    /**
     * Returns the company ID of this reward points statement.
     *
     * @return the company ID of this reward points statement
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the expiry date of this reward points statement.
     *
     * @return the expiry date of this reward points statement
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Returns the history index of this reward points statement.
     *
     * @return the history index of this reward points statement
     */
    @Override
    public long getHistoryIndex()
    {
        return model.getHistoryIndex();
    }


    /**
     * Returns the offer name of this reward points statement.
     *
     * @return the offer name of this reward points statement
     */
    @Override
    public String getOfferName()
    {
        return model.getOfferName();
    }


    /**
     * Returns the operations event index of this reward points statement.
     *
     * @return the operations event index of this reward points statement
     */
    @Override
    public Long getOperationsEventIndex()
    {
        return model.getOperationsEventIndex();
    }


    /**
     * Returns the payment number of this reward points statement.
     *
     * @return the payment number of this reward points statement
     */
    @Override
    public Long getPaymentNumber()
    {
        return model.getPaymentNumber();
    }


    /**
     * Returns the performed by of this reward points statement.
     *
     * @return the performed by of this reward points statement
     */
    @Override
    public String getPerformedBy()
    {
        return model.getPerformedBy();
    }


    /**
     * Returns the primary key of this reward points statement.
     *
     * @return the primary key of this reward points statement
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the subscriber index of this reward points statement.
     *
     * @return the subscriber index of this reward points statement
     */
    @Override
    public Long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the transaction date of this reward points statement.
     *
     * @return the transaction date of this reward points statement
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    /**
     * Returns the transaction type of this reward points statement.
     *
     * @return the transaction type of this reward points statement
     */
    @Override
    public String getTransactionType()
    {
        return model.getTransactionType();
    }


    /**
     * Returns the transaction value of this reward points statement.
     *
     * @return the transaction value of this reward points statement
     */
    @Override
    public Long getTransactionValue()
    {
        return model.getTransactionValue();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the comments of this reward points statement.
     *
     * @param comments the comments of this reward points statement
     */
    @Override
    public void setComments(String comments)
    {
        model.setComments(comments);
    }


    /**
     * Sets the company ID of this reward points statement.
     *
     * @param companyId the company ID of this reward points statement
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the expiry date of this reward points statement.
     *
     * @param expiryDate the expiry date of this reward points statement
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets the history index of this reward points statement.
     *
     * @param historyIndex the history index of this reward points statement
     */
    @Override
    public void setHistoryIndex(long historyIndex)
    {
        model.setHistoryIndex(historyIndex);
    }


    /**
     * Sets the offer name of this reward points statement.
     *
     * @param offerName the offer name of this reward points statement
     */
    @Override
    public void setOfferName(String offerName)
    {
        model.setOfferName(offerName);
    }


    /**
     * Sets the operations event index of this reward points statement.
     *
     * @param operationsEventIndex the operations event index of this reward points
     *            statement
     */
    @Override
    public void setOperationsEventIndex(Long operationsEventIndex)
    {
        model.setOperationsEventIndex(operationsEventIndex);
    }


    /**
     * Sets the payment number of this reward points statement.
     *
     * @param paymentNumber the payment number of this reward points statement
     */
    @Override
    public void setPaymentNumber(Long paymentNumber)
    {
        model.setPaymentNumber(paymentNumber);
    }


    /**
     * Sets the performed by of this reward points statement.
     *
     * @param performedBy the performed by of this reward points statement
     */
    @Override
    public void setPerformedBy(String performedBy)
    {
        model.setPerformedBy(performedBy);
    }


    /**
     * Sets the primary key of this reward points statement.
     *
     * @param primaryKey the primary key of this reward points statement
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the subscriber index of this reward points statement.
     *
     * @param subscriberIndex the subscriber index of this reward points statement
     */
    @Override
    public void setSubscriberIndex(Long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the transaction date of this reward points statement.
     *
     * @param transactionDate the transaction date of this reward points statement
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    /**
     * Sets the transaction type of this reward points statement.
     *
     * @param transactionType the transaction type of this reward points statement
     */
    @Override
    public void setTransactionType(String transactionType)
    {
        model.setTransactionType(transactionType);
    }


    /**
     * Sets the transaction value of this reward points statement.
     *
     * @param transactionValue the transaction value of this reward points statement
     */
    @Override
    public void setTransactionValue(Long transactionValue)
    {
        model.setTransactionValue(transactionValue);
    }


    @Override
    protected RewardPointsStatementWrapper wrap(RewardPointsStatement rewardPointsStatement)
    {
        return new RewardPointsStatementWrapper(rewardPointsStatement);
    }
}