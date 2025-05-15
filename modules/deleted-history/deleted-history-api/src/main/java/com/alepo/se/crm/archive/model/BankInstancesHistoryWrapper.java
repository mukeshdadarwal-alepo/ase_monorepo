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
package com.alepo.se.crm.archive.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link BankInstancesHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesHistory
 * @generated
 */
public class BankInstancesHistoryWrapper extends BaseModelWrapper<BankInstancesHistory>
        implements
            BankInstancesHistory,
            ModelWrapper<BankInstancesHistory>
{

    public BankInstancesHistoryWrapper(BankInstancesHistory bankInstancesHistory)
    {
        super(bankInstancesHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("bankInstanceIndex", getBankInstanceIndex());
        attributes.put("subscriptionIndex", getSubscriptionIndex());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("crmSystemId", getCrmSystemId());
        attributes.put("balance", getBalance());
        attributes.put("startDate", getStartDate());
        attributes.put("validityDate", getValidityDate());
        attributes.put("accumulatedUsage", getAccumulatedUsage());
        attributes.put("creditLimit", getCreditLimit());
        attributes.put("creditLine", getCreditLine());
        attributes.put("associatedServices", getAssociatedServices());
        attributes.put("isUnlimitedBank", getIsUnlimitedBank());
        attributes.put("reservedUnits", getReservedUnits());
        attributes.put("subscriptionIdentifierIndex", getSubscriptionIdentifierIndex());
        attributes.put("features", getFeatures());
        attributes.put("previousBalance", getPreviousBalance());
        attributes.put("recurringBalance", getRecurringBalance());
        attributes.put("historyDate", getHistoryDate());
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
        Long bankInstanceIndex = (Long) attributes.get("bankInstanceIndex");
        if (bankInstanceIndex != null)
        {
            setBankInstanceIndex(bankInstanceIndex);
        }
        Long subscriptionIndex = (Long) attributes.get("subscriptionIndex");
        if (subscriptionIndex != null)
        {
            setSubscriptionIndex(subscriptionIndex);
        }
        Long bankTypeIndex = (Long) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
        }
        String crmSystemId = (String) attributes.get("crmSystemId");
        if (crmSystemId != null)
        {
            setCrmSystemId(crmSystemId);
        }
        Double balance = (Double) attributes.get("balance");
        if (balance != null)
        {
            setBalance(balance);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date validityDate = (Date) attributes.get("validityDate");
        if (validityDate != null)
        {
            setValidityDate(validityDate);
        }
        Double accumulatedUsage = (Double) attributes.get("accumulatedUsage");
        if (accumulatedUsage != null)
        {
            setAccumulatedUsage(accumulatedUsage);
        }
        Double creditLimit = (Double) attributes.get("creditLimit");
        if (creditLimit != null)
        {
            setCreditLimit(creditLimit);
        }
        Double creditLine = (Double) attributes.get("creditLine");
        if (creditLine != null)
        {
            setCreditLine(creditLine);
        }
        String associatedServices = (String) attributes.get("associatedServices");
        if (associatedServices != null)
        {
            setAssociatedServices(associatedServices);
        }
        Integer isUnlimitedBank = (Integer) attributes.get("isUnlimitedBank");
        if (isUnlimitedBank != null)
        {
            setIsUnlimitedBank(isUnlimitedBank);
        }
        Double reservedUnits = (Double) attributes.get("reservedUnits");
        if (reservedUnits != null)
        {
            setReservedUnits(reservedUnits);
        }
        Long subscriptionIdentifierIndex = (Long) attributes.get("subscriptionIdentifierIndex");
        if (subscriptionIdentifierIndex != null)
        {
            setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
        }
        String features = (String) attributes.get("features");
        if (features != null)
        {
            setFeatures(features);
        }
        Float previousBalance = (Float) attributes.get("previousBalance");
        if (previousBalance != null)
        {
            setPreviousBalance(previousBalance);
        }
        Float recurringBalance = (Float) attributes.get("recurringBalance");
        if (recurringBalance != null)
        {
            setRecurringBalance(recurringBalance);
        }
        Date historyDate = (Date) attributes.get("historyDate");
        if (historyDate != null)
        {
            setHistoryDate(historyDate);
        }
    }


    /**
     * Returns the accumulated usage of this bank instances history.
     *
     * @return the accumulated usage of this bank instances history
     */
    @Override
    public Double getAccumulatedUsage()
    {
        return model.getAccumulatedUsage();
    }


    /**
     * Returns the associated services of this bank instances history.
     *
     * @return the associated services of this bank instances history
     */
    @Override
    public String getAssociatedServices()
    {
        return model.getAssociatedServices();
    }


    /**
     * Returns the balance of this bank instances history.
     *
     * @return the balance of this bank instances history
     */
    @Override
    public Double getBalance()
    {
        return model.getBalance();
    }


    /**
     * Returns the bank instance index of this bank instances history.
     *
     * @return the bank instance index of this bank instances history
     */
    @Override
    public long getBankInstanceIndex()
    {
        return model.getBankInstanceIndex();
    }


    /**
     * Returns the bank type index of this bank instances history.
     *
     * @return the bank type index of this bank instances history
     */
    @Override
    public long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the company ID of this bank instances history.
     *
     * @return the company ID of this bank instances history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit limit of this bank instances history.
     *
     * @return the credit limit of this bank instances history
     */
    @Override
    public Double getCreditLimit()
    {
        return model.getCreditLimit();
    }


    /**
     * Returns the credit line of this bank instances history.
     *
     * @return the credit line of this bank instances history
     */
    @Override
    public Double getCreditLine()
    {
        return model.getCreditLine();
    }


    /**
     * Returns the crm system ID of this bank instances history.
     *
     * @return the crm system ID of this bank instances history
     */
    @Override
    public String getCrmSystemId()
    {
        return model.getCrmSystemId();
    }


    /**
     * Returns the features of this bank instances history.
     *
     * @return the features of this bank instances history
     */
    @Override
    public String getFeatures()
    {
        return model.getFeatures();
    }


    /**
     * Returns the history date of this bank instances history.
     *
     * @return the history date of this bank instances history
     */
    @Override
    public Date getHistoryDate()
    {
        return model.getHistoryDate();
    }


    /**
     * Returns the is unlimited bank of this bank instances history.
     *
     * @return the is unlimited bank of this bank instances history
     */
    @Override
    public int getIsUnlimitedBank()
    {
        return model.getIsUnlimitedBank();
    }


    /**
     * Returns the previous balance of this bank instances history.
     *
     * @return the previous balance of this bank instances history
     */
    @Override
    public float getPreviousBalance()
    {
        return model.getPreviousBalance();
    }


    /**
     * Returns the primary key of this bank instances history.
     *
     * @return the primary key of this bank instances history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the recurring balance of this bank instances history.
     *
     * @return the recurring balance of this bank instances history
     */
    @Override
    public float getRecurringBalance()
    {
        return model.getRecurringBalance();
    }


    /**
     * Returns the reserved units of this bank instances history.
     *
     * @return the reserved units of this bank instances history
     */
    @Override
    public Double getReservedUnits()
    {
        return model.getReservedUnits();
    }


    /**
     * Returns the start date of this bank instances history.
     *
     * @return the start date of this bank instances history
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the subscription identifier index of this bank instances history.
     *
     * @return the subscription identifier index of this bank instances history
     */
    @Override
    public long getSubscriptionIdentifierIndex()
    {
        return model.getSubscriptionIdentifierIndex();
    }


    /**
     * Returns the subscription index of this bank instances history.
     *
     * @return the subscription index of this bank instances history
     */
    @Override
    public long getSubscriptionIndex()
    {
        return model.getSubscriptionIndex();
    }


    /**
     * Returns the validity date of this bank instances history.
     *
     * @return the validity date of this bank instances history
     */
    @Override
    public Date getValidityDate()
    {
        return model.getValidityDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the accumulated usage of this bank instances history.
     *
     * @param accumulatedUsage the accumulated usage of this bank instances history
     */
    @Override
    public void setAccumulatedUsage(Double accumulatedUsage)
    {
        model.setAccumulatedUsage(accumulatedUsage);
    }


    /**
     * Sets the associated services of this bank instances history.
     *
     * @param associatedServices the associated services of this bank instances history
     */
    @Override
    public void setAssociatedServices(String associatedServices)
    {
        model.setAssociatedServices(associatedServices);
    }


    /**
     * Sets the balance of this bank instances history.
     *
     * @param balance the balance of this bank instances history
     */
    @Override
    public void setBalance(Double balance)
    {
        model.setBalance(balance);
    }


    /**
     * Sets the bank instance index of this bank instances history.
     *
     * @param bankInstanceIndex the bank instance index of this bank instances history
     */
    @Override
    public void setBankInstanceIndex(long bankInstanceIndex)
    {
        model.setBankInstanceIndex(bankInstanceIndex);
    }


    /**
     * Sets the bank type index of this bank instances history.
     *
     * @param bankTypeIndex the bank type index of this bank instances history
     */
    @Override
    public void setBankTypeIndex(long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the company ID of this bank instances history.
     *
     * @param companyId the company ID of this bank instances history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit limit of this bank instances history.
     *
     * @param creditLimit the credit limit of this bank instances history
     */
    @Override
    public void setCreditLimit(Double creditLimit)
    {
        model.setCreditLimit(creditLimit);
    }


    /**
     * Sets the credit line of this bank instances history.
     *
     * @param creditLine the credit line of this bank instances history
     */
    @Override
    public void setCreditLine(Double creditLine)
    {
        model.setCreditLine(creditLine);
    }


    /**
     * Sets the crm system ID of this bank instances history.
     *
     * @param crmSystemId the crm system ID of this bank instances history
     */
    @Override
    public void setCrmSystemId(String crmSystemId)
    {
        model.setCrmSystemId(crmSystemId);
    }


    /**
     * Sets the features of this bank instances history.
     *
     * @param features the features of this bank instances history
     */
    @Override
    public void setFeatures(String features)
    {
        model.setFeatures(features);
    }


    /**
     * Sets the history date of this bank instances history.
     *
     * @param historyDate the history date of this bank instances history
     */
    @Override
    public void setHistoryDate(Date historyDate)
    {
        model.setHistoryDate(historyDate);
    }


    /**
     * Sets the is unlimited bank of this bank instances history.
     *
     * @param isUnlimitedBank the is unlimited bank of this bank instances history
     */
    @Override
    public void setIsUnlimitedBank(int isUnlimitedBank)
    {
        model.setIsUnlimitedBank(isUnlimitedBank);
    }


    /**
     * Sets the previous balance of this bank instances history.
     *
     * @param previousBalance the previous balance of this bank instances history
     */
    @Override
    public void setPreviousBalance(float previousBalance)
    {
        model.setPreviousBalance(previousBalance);
    }


    /**
     * Sets the primary key of this bank instances history.
     *
     * @param primaryKey the primary key of this bank instances history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the recurring balance of this bank instances history.
     *
     * @param recurringBalance the recurring balance of this bank instances history
     */
    @Override
    public void setRecurringBalance(float recurringBalance)
    {
        model.setRecurringBalance(recurringBalance);
    }


    /**
     * Sets the reserved units of this bank instances history.
     *
     * @param reservedUnits the reserved units of this bank instances history
     */
    @Override
    public void setReservedUnits(Double reservedUnits)
    {
        model.setReservedUnits(reservedUnits);
    }


    /**
     * Sets the start date of this bank instances history.
     *
     * @param startDate the start date of this bank instances history
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the subscription identifier index of this bank instances history.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index of this bank
     *            instances history
     */
    @Override
    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        model.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    /**
     * Sets the subscription index of this bank instances history.
     *
     * @param subscriptionIndex the subscription index of this bank instances history
     */
    @Override
    public void setSubscriptionIndex(long subscriptionIndex)
    {
        model.setSubscriptionIndex(subscriptionIndex);
    }


    /**
     * Sets the validity date of this bank instances history.
     *
     * @param validityDate the validity date of this bank instances history
     */
    @Override
    public void setValidityDate(Date validityDate)
    {
        model.setValidityDate(validityDate);
    }


    @Override
    protected BankInstancesHistoryWrapper wrap(BankInstancesHistory bankInstancesHistory)
    {
        return new BankInstancesHistoryWrapper(bankInstancesHistory);
    }
}