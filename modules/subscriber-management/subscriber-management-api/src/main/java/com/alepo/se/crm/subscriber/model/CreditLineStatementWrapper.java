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
 * This class is a wrapper for {@link CreditLineStatement}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatement
 * @generated
 */
public class CreditLineStatementWrapper extends BaseModelWrapper<CreditLineStatement>
        implements
            CreditLineStatement,
            ModelWrapper<CreditLineStatement>
{

    public CreditLineStatementWrapper(CreditLineStatement creditLineStatement)
    {
        super(creditLineStatement);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("statementIndex", getStatementIndex());
        attributes.put("bankInstanceIndex", getBankInstanceIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("creditLine", getCreditLine());
        attributes.put("performedBy", getPerformedBy());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("transactionID", getTransactionID());
        attributes.put("charge", getCharge());
        attributes.put("reset", isReset());
        attributes.put("resetBy", getResetBy());
        attributes.put("feeRecovered", isFeeRecovered());
        attributes.put("chargeToRecover", getChargeToRecover());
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
        Long statementIndex = (Long) attributes.get("statementIndex");
        if (statementIndex != null)
        {
            setStatementIndex(statementIndex);
        }
        Long bankInstanceIndex = (Long) attributes.get("bankInstanceIndex");
        if (bankInstanceIndex != null)
        {
            setBankInstanceIndex(bankInstanceIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Double creditLine = (Double) attributes.get("creditLine");
        if (creditLine != null)
        {
            setCreditLine(creditLine);
        }
        String performedBy = (String) attributes.get("performedBy");
        if (performedBy != null)
        {
            setPerformedBy(performedBy);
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
        String transactionID = (String) attributes.get("transactionID");
        if (transactionID != null)
        {
            setTransactionID(transactionID);
        }
        Double charge = (Double) attributes.get("charge");
        if (charge != null)
        {
            setCharge(charge);
        }
        Boolean reset = (Boolean) attributes.get("reset");
        if (reset != null)
        {
            setReset(reset);
        }
        String resetBy = (String) attributes.get("resetBy");
        if (resetBy != null)
        {
            setResetBy(resetBy);
        }
        Boolean feeRecovered = (Boolean) attributes.get("feeRecovered");
        if (feeRecovered != null)
        {
            setFeeRecovered(feeRecovered);
        }
        Double chargeToRecover = (Double) attributes.get("chargeToRecover");
        if (chargeToRecover != null)
        {
            setChargeToRecover(chargeToRecover);
        }
    }


    /**
     * Returns the bank instance index of this credit line statement.
     *
     * @return the bank instance index of this credit line statement
     */
    @Override
    public Long getBankInstanceIndex()
    {
        return model.getBankInstanceIndex();
    }


    /**
     * Returns the charge of this credit line statement.
     *
     * @return the charge of this credit line statement
     */
    @Override
    public double getCharge()
    {
        return model.getCharge();
    }


    /**
     * Returns the charge to recover of this credit line statement.
     *
     * @return the charge to recover of this credit line statement
     */
    @Override
    public double getChargeToRecover()
    {
        return model.getChargeToRecover();
    }


    /**
     * Returns the company ID of this credit line statement.
     *
     * @return the company ID of this credit line statement
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit line of this credit line statement.
     *
     * @return the credit line of this credit line statement
     */
    @Override
    public double getCreditLine()
    {
        return model.getCreditLine();
    }


    /**
     * Returns the expiry date of this credit line statement.
     *
     * @return the expiry date of this credit line statement
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Returns the fee recovered of this credit line statement.
     *
     * @return the fee recovered of this credit line statement
     */
    @Override
    public boolean getFeeRecovered()
    {
        return model.getFeeRecovered();
    }


    /**
     * Returns the performed by of this credit line statement.
     *
     * @return the performed by of this credit line statement
     */
    @Override
    public String getPerformedBy()
    {
        return model.getPerformedBy();
    }


    /**
     * Returns the primary key of this credit line statement.
     *
     * @return the primary key of this credit line statement
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reset of this credit line statement.
     *
     * @return the reset of this credit line statement
     */
    @Override
    public boolean getReset()
    {
        return model.getReset();
    }


    /**
     * Returns the reset by of this credit line statement.
     *
     * @return the reset by of this credit line statement
     */
    @Override
    public String getResetBy()
    {
        return model.getResetBy();
    }


    /**
     * Returns the statement index of this credit line statement.
     *
     * @return the statement index of this credit line statement
     */
    @Override
    public long getStatementIndex()
    {
        return model.getStatementIndex();
    }


    /**
     * Returns the subscriber index of this credit line statement.
     *
     * @return the subscriber index of this credit line statement
     */
    @Override
    public Long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the transaction date of this credit line statement.
     *
     * @return the transaction date of this credit line statement
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    /**
     * Returns the transaction ID of this credit line statement.
     *
     * @return the transaction ID of this credit line statement
     */
    @Override
    public String getTransactionID()
    {
        return model.getTransactionID();
    }


    /**
     * Returns <code>true</code> if this credit line statement is fee recovered.
     *
     * @return <code>true</code> if this credit line statement is fee recovered;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isFeeRecovered()
    {
        return model.isFeeRecovered();
    }


    /**
     * Returns <code>true</code> if this credit line statement is reset.
     *
     * @return <code>true</code> if this credit line statement is reset;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isReset()
    {
        return model.isReset();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank instance index of this credit line statement.
     *
     * @param bankInstanceIndex the bank instance index of this credit line statement
     */
    @Override
    public void setBankInstanceIndex(Long bankInstanceIndex)
    {
        model.setBankInstanceIndex(bankInstanceIndex);
    }


    /**
     * Sets the charge of this credit line statement.
     *
     * @param charge the charge of this credit line statement
     */
    @Override
    public void setCharge(double charge)
    {
        model.setCharge(charge);
    }


    /**
     * Sets the charge to recover of this credit line statement.
     *
     * @param chargeToRecover the charge to recover of this credit line statement
     */
    @Override
    public void setChargeToRecover(double chargeToRecover)
    {
        model.setChargeToRecover(chargeToRecover);
    }


    /**
     * Sets the company ID of this credit line statement.
     *
     * @param companyId the company ID of this credit line statement
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit line of this credit line statement.
     *
     * @param creditLine the credit line of this credit line statement
     */
    @Override
    public void setCreditLine(double creditLine)
    {
        model.setCreditLine(creditLine);
    }


    /**
     * Sets the expiry date of this credit line statement.
     *
     * @param expiryDate the expiry date of this credit line statement
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets whether this credit line statement is fee recovered.
     *
     * @param feeRecovered the fee recovered of this credit line statement
     */
    @Override
    public void setFeeRecovered(boolean feeRecovered)
    {
        model.setFeeRecovered(feeRecovered);
    }


    /**
     * Sets the performed by of this credit line statement.
     *
     * @param performedBy the performed by of this credit line statement
     */
    @Override
    public void setPerformedBy(String performedBy)
    {
        model.setPerformedBy(performedBy);
    }


    /**
     * Sets the primary key of this credit line statement.
     *
     * @param primaryKey the primary key of this credit line statement
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this credit line statement is reset.
     *
     * @param reset the reset of this credit line statement
     */
    @Override
    public void setReset(boolean reset)
    {
        model.setReset(reset);
    }


    /**
     * Sets the reset by of this credit line statement.
     *
     * @param resetBy the reset by of this credit line statement
     */
    @Override
    public void setResetBy(String resetBy)
    {
        model.setResetBy(resetBy);
    }


    /**
     * Sets the statement index of this credit line statement.
     *
     * @param statementIndex the statement index of this credit line statement
     */
    @Override
    public void setStatementIndex(long statementIndex)
    {
        model.setStatementIndex(statementIndex);
    }


    /**
     * Sets the subscriber index of this credit line statement.
     *
     * @param subscriberIndex the subscriber index of this credit line statement
     */
    @Override
    public void setSubscriberIndex(Long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the transaction date of this credit line statement.
     *
     * @param transactionDate the transaction date of this credit line statement
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    /**
     * Sets the transaction ID of this credit line statement.
     *
     * @param transactionID the transaction ID of this credit line statement
     */
    @Override
    public void setTransactionID(String transactionID)
    {
        model.setTransactionID(transactionID);
    }


    @Override
    protected CreditLineStatementWrapper wrap(CreditLineStatement creditLineStatement)
    {
        return new CreditLineStatementWrapper(creditLineStatement);
    }
}