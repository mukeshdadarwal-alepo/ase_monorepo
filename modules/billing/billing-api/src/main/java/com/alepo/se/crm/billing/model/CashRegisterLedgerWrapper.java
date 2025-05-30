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
package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link CashRegisterLedger}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLedger
 * @generated
 */
public class CashRegisterLedgerWrapper extends BaseModelWrapper<CashRegisterLedger> implements CashRegisterLedger, ModelWrapper<CashRegisterLedger>
{

    public CashRegisterLedgerWrapper(CashRegisterLedger cashRegisterLedger)
    {
        super(cashRegisterLedger);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ledgerIndex", getLedgerIndex());
        attributes.put("cashRegisterIndex", getCashRegisterIndex());
        attributes.put("cashTendered", getCashTendered());
        attributes.put("transactionValue", getTransactionValue());
        attributes.put("changeReturned", getChangeReturned());
        attributes.put("balance", getBalance());
        attributes.put("transactionType", getTransactionType());
        attributes.put("transactionBy", getTransactionBy());
        attributes.put("transactionDate", getTransactionDate());
        attributes.put("remarks", getRemarks());
        attributes.put("subscriberId", getSubscriberId());
        attributes.put("paymentMethod", getPaymentMethod());
        attributes.put("operation", getOperation());
        attributes.put("reference", getReference());
        attributes.put("adjustmentType", getAdjustmentType());
        attributes.put("number", getNumber());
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
        Long ledgerIndex = (Long) attributes.get("ledgerIndex");
        if (ledgerIndex != null)
        {
            setLedgerIndex(ledgerIndex);
        }
        Long cashRegisterIndex = (Long) attributes.get("cashRegisterIndex");
        if (cashRegisterIndex != null)
        {
            setCashRegisterIndex(cashRegisterIndex);
        }
        Double cashTendered = (Double) attributes.get("cashTendered");
        if (cashTendered != null)
        {
            setCashTendered(cashTendered);
        }
        Double transactionValue = (Double) attributes.get("transactionValue");
        if (transactionValue != null)
        {
            setTransactionValue(transactionValue);
        }
        Double changeReturned = (Double) attributes.get("changeReturned");
        if (changeReturned != null)
        {
            setChangeReturned(changeReturned);
        }
        Double balance = (Double) attributes.get("balance");
        if (balance != null)
        {
            setBalance(balance);
        }
        String transactionType = (String) attributes.get("transactionType");
        if (transactionType != null)
        {
            setTransactionType(transactionType);
        }
        String transactionBy = (String) attributes.get("transactionBy");
        if (transactionBy != null)
        {
            setTransactionBy(transactionBy);
        }
        Date transactionDate = (Date) attributes.get("transactionDate");
        if (transactionDate != null)
        {
            setTransactionDate(transactionDate);
        }
        String remarks = (String) attributes.get("remarks");
        if (remarks != null)
        {
            setRemarks(remarks);
        }
        String subscriberId = (String) attributes.get("subscriberId");
        if (subscriberId != null)
        {
            setSubscriberId(subscriberId);
        }
        Integer paymentMethod = (Integer) attributes.get("paymentMethod");
        if (paymentMethod != null)
        {
            setPaymentMethod(paymentMethod);
        }
        String operation = (String) attributes.get("operation");
        if (operation != null)
        {
            setOperation(operation);
        }
        Integer reference = (Integer) attributes.get("reference");
        if (reference != null)
        {
            setReference(reference);
        }
        String adjustmentType = (String) attributes.get("adjustmentType");
        if (adjustmentType != null)
        {
            setAdjustmentType(adjustmentType);
        }
        String number = (String) attributes.get("number");
        if (number != null)
        {
            setNumber(number);
        }
    }


    /**
     * Returns the adjustment type of this cash register ledger.
     *
     * @return the adjustment type of this cash register ledger
     */
    @Override
    public String getAdjustmentType()
    {
        return model.getAdjustmentType();
    }


    /**
     * Returns the balance of this cash register ledger.
     *
     * @return the balance of this cash register ledger
     */
    @Override
    public double getBalance()
    {
        return model.getBalance();
    }


    /**
     * Returns the cash register index of this cash register ledger.
     *
     * @return the cash register index of this cash register ledger
     */
    @Override
    public long getCashRegisterIndex()
    {
        return model.getCashRegisterIndex();
    }


    /**
     * Returns the cash tendered of this cash register ledger.
     *
     * @return the cash tendered of this cash register ledger
     */
    @Override
    public double getCashTendered()
    {
        return model.getCashTendered();
    }


    /**
     * Returns the change returned of this cash register ledger.
     *
     * @return the change returned of this cash register ledger
     */
    @Override
    public double getChangeReturned()
    {
        return model.getChangeReturned();
    }


    /**
     * Returns the company ID of this cash register ledger.
     *
     * @return the company ID of this cash register ledger
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the ledger index of this cash register ledger.
     *
     * @return the ledger index of this cash register ledger
     */
    @Override
    public long getLedgerIndex()
    {
        return model.getLedgerIndex();
    }


    /**
     * Returns the number of this cash register ledger.
     *
     * @return the number of this cash register ledger
     */
    @Override
    public String getNumber()
    {
        return model.getNumber();
    }


    /**
     * Returns the operation of this cash register ledger.
     *
     * @return the operation of this cash register ledger
     */
    @Override
    public String getOperation()
    {
        return model.getOperation();
    }


    /**
     * Returns the payment method of this cash register ledger.
     *
     * @return the payment method of this cash register ledger
     */
    @Override
    public int getPaymentMethod()
    {
        return model.getPaymentMethod();
    }


    /**
     * Returns the primary key of this cash register ledger.
     *
     * @return the primary key of this cash register ledger
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reference of this cash register ledger.
     *
     * @return the reference of this cash register ledger
     */
    @Override
    public int getReference()
    {
        return model.getReference();
    }


    /**
     * Returns the remarks of this cash register ledger.
     *
     * @return the remarks of this cash register ledger
     */
    @Override
    public String getRemarks()
    {
        return model.getRemarks();
    }


    /**
     * Returns the subscriber ID of this cash register ledger.
     *
     * @return the subscriber ID of this cash register ledger
     */
    @Override
    public String getSubscriberId()
    {
        return model.getSubscriberId();
    }


    /**
     * Returns the transaction by of this cash register ledger.
     *
     * @return the transaction by of this cash register ledger
     */
    @Override
    public String getTransactionBy()
    {
        return model.getTransactionBy();
    }


    /**
     * Returns the transaction date of this cash register ledger.
     *
     * @return the transaction date of this cash register ledger
     */
    @Override
    public Date getTransactionDate()
    {
        return model.getTransactionDate();
    }


    /**
     * Returns the transaction type of this cash register ledger.
     *
     * @return the transaction type of this cash register ledger
     */
    @Override
    public String getTransactionType()
    {
        return model.getTransactionType();
    }


    /**
     * Returns the transaction value of this cash register ledger.
     *
     * @return the transaction value of this cash register ledger
     */
    @Override
    public double getTransactionValue()
    {
        return model.getTransactionValue();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the adjustment type of this cash register ledger.
     *
     * @param adjustmentType the adjustment type of this cash register ledger
     */
    @Override
    public void setAdjustmentType(String adjustmentType)
    {
        model.setAdjustmentType(adjustmentType);
    }


    /**
     * Sets the balance of this cash register ledger.
     *
     * @param balance the balance of this cash register ledger
     */
    @Override
    public void setBalance(double balance)
    {
        model.setBalance(balance);
    }


    /**
     * Sets the cash register index of this cash register ledger.
     *
     * @param cashRegisterIndex the cash register index of this cash register ledger
     */
    @Override
    public void setCashRegisterIndex(long cashRegisterIndex)
    {
        model.setCashRegisterIndex(cashRegisterIndex);
    }


    /**
     * Sets the cash tendered of this cash register ledger.
     *
     * @param cashTendered the cash tendered of this cash register ledger
     */
    @Override
    public void setCashTendered(double cashTendered)
    {
        model.setCashTendered(cashTendered);
    }


    /**
     * Sets the change returned of this cash register ledger.
     *
     * @param changeReturned the change returned of this cash register ledger
     */
    @Override
    public void setChangeReturned(double changeReturned)
    {
        model.setChangeReturned(changeReturned);
    }


    /**
     * Sets the company ID of this cash register ledger.
     *
     * @param companyId the company ID of this cash register ledger
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the ledger index of this cash register ledger.
     *
     * @param ledgerIndex the ledger index of this cash register ledger
     */
    @Override
    public void setLedgerIndex(long ledgerIndex)
    {
        model.setLedgerIndex(ledgerIndex);
    }


    /**
     * Sets the number of this cash register ledger.
     *
     * @param number the number of this cash register ledger
     */
    @Override
    public void setNumber(String number)
    {
        model.setNumber(number);
    }


    /**
     * Sets the operation of this cash register ledger.
     *
     * @param operation the operation of this cash register ledger
     */
    @Override
    public void setOperation(String operation)
    {
        model.setOperation(operation);
    }


    /**
     * Sets the payment method of this cash register ledger.
     *
     * @param paymentMethod the payment method of this cash register ledger
     */
    @Override
    public void setPaymentMethod(int paymentMethod)
    {
        model.setPaymentMethod(paymentMethod);
    }


    /**
     * Sets the primary key of this cash register ledger.
     *
     * @param primaryKey the primary key of this cash register ledger
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reference of this cash register ledger.
     *
     * @param reference the reference of this cash register ledger
     */
    @Override
    public void setReference(int reference)
    {
        model.setReference(reference);
    }


    /**
     * Sets the remarks of this cash register ledger.
     *
     * @param remarks the remarks of this cash register ledger
     */
    @Override
    public void setRemarks(String remarks)
    {
        model.setRemarks(remarks);
    }


    /**
     * Sets the subscriber ID of this cash register ledger.
     *
     * @param subscriberId the subscriber ID of this cash register ledger
     */
    @Override
    public void setSubscriberId(String subscriberId)
    {
        model.setSubscriberId(subscriberId);
    }


    /**
     * Sets the transaction by of this cash register ledger.
     *
     * @param transactionBy the transaction by of this cash register ledger
     */
    @Override
    public void setTransactionBy(String transactionBy)
    {
        model.setTransactionBy(transactionBy);
    }


    /**
     * Sets the transaction date of this cash register ledger.
     *
     * @param transactionDate the transaction date of this cash register ledger
     */
    @Override
    public void setTransactionDate(Date transactionDate)
    {
        model.setTransactionDate(transactionDate);
    }


    /**
     * Sets the transaction type of this cash register ledger.
     *
     * @param transactionType the transaction type of this cash register ledger
     */
    @Override
    public void setTransactionType(String transactionType)
    {
        model.setTransactionType(transactionType);
    }


    /**
     * Sets the transaction value of this cash register ledger.
     *
     * @param transactionValue the transaction value of this cash register ledger
     */
    @Override
    public void setTransactionValue(double transactionValue)
    {
        model.setTransactionValue(transactionValue);
    }


    @Override
    protected CashRegisterLedgerWrapper wrap(CashRegisterLedger cashRegisterLedger)
    {
        return new CashRegisterLedgerWrapper(cashRegisterLedger);
    }
}