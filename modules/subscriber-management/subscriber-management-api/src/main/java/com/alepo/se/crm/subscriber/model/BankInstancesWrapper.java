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
 * This class is a wrapper for {@link BankInstances}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankInstances
 * @generated
 */
public class BankInstancesWrapper extends BaseModelWrapper<BankInstances> implements BankInstances, ModelWrapper<BankInstances>
{

    public BankInstancesWrapper(BankInstances bankInstances)
    {
        super(bankInstances);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("bankInstanceIndex", getBankInstanceIndex());
        attributes.put("subscriptionIndex", getSubscriptionIndex());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("crmSystemId", getCrmSystemId());
        attributes.put("balance", getBalance());
        attributes.put("accumulatedUsage", getAccumulatedUsage());
        attributes.put("startDate", getStartDate());
        attributes.put("validityDate", getValidityDate());
        attributes.put("associatedServices", getAssociatedServices());
        attributes.put("creditLimit", getCreditLimit());
        attributes.put("creditLine", getCreditLine());
        attributes.put("isUnlimitedBank", getIsUnlimitedBank());
        attributes.put("subscriptionIdentifierIndex", getSubscriptionIdentifierIndex());
        attributes.put("features", getFeatures());
        attributes.put("previousBalance", getPreviousBalance());
        attributes.put("recurringBalance", getRecurringBalance());
        attributes.put("reservedUnits", getReservedUnits());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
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
        Double accumulatedUsage = (Double) attributes.get("accumulatedUsage");
        if (accumulatedUsage != null)
        {
            setAccumulatedUsage(accumulatedUsage);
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
        String associatedServices = (String) attributes.get("associatedServices");
        if (associatedServices != null)
        {
            setAssociatedServices(associatedServices);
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
        Integer isUnlimitedBank = (Integer) attributes.get("isUnlimitedBank");
        if (isUnlimitedBank != null)
        {
            setIsUnlimitedBank(isUnlimitedBank);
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
        Double previousBalance = (Double) attributes.get("previousBalance");
        if (previousBalance != null)
        {
            setPreviousBalance(previousBalance);
        }
        Double recurringBalance = (Double) attributes.get("recurringBalance");
        if (recurringBalance != null)
        {
            setRecurringBalance(recurringBalance);
        }
        Double reservedUnits = (Double) attributes.get("reservedUnits");
        if (reservedUnits != null)
        {
            setReservedUnits(reservedUnits);
        }
    }


    /**
     * Returns the accumulated usage of this bank instances.
     *
     * @return the accumulated usage of this bank instances
     */
    @Override
    public double getAccumulatedUsage()
    {
        return model.getAccumulatedUsage();
    }


    @Override
    public String getActualUserBalanceWithUnit()
    {
        return model.getActualUserBalanceWithUnit();
    }


    /**
     * Returns the associated services of this bank instances.
     *
     * @return the associated services of this bank instances
     */
    @Override
    public String getAssociatedServices()
    {
        return model.getAssociatedServices();
    }


    /**
     * Returns the balance of this bank instances.
     *
     * @return the balance of this bank instances
     */
    @Override
    public Double getBalance()
    {
        return model.getBalance();
    }


    /**
     * Returns the bank instance index of this bank instances.
     *
     * @return the bank instance index of this bank instances
     */
    @Override
    public long getBankInstanceIndex()
    {
        return model.getBankInstanceIndex();
    }


    @Override
    public String getBankName() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getBankName();
    }


    @Override
    public String getBankType()
    {
        return model.getBankType();
    }


    /**
     * Returns the bank type index of this bank instances.
     *
     * @return the bank type index of this bank instances
     */
    @Override
    public long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the credit limit of this bank instances.
     *
     * @return the credit limit of this bank instances
     */
    @Override
    public Double getCreditLimit()
    {
        return model.getCreditLimit();
    }


    @Override
    public String getCreditLimitString()
    {
        return model.getCreditLimitString();
    }


    @Override
    public String getCreditLimitUsed()
    {
        return model.getCreditLimitUsed();
    }


    /**
     * Returns the credit line of this bank instances.
     *
     * @return the credit line of this bank instances
     */
    @Override
    public Double getCreditLine()
    {
        return model.getCreditLine();
    }


    /**
     * Returns the credit line validity for a subscriber.
     */
    @Override
    public String getCreditLineValidity()
    {
        return model.getCreditLineValidity();
    }


    /**
     * Returns the crm system ID of this bank instances.
     *
     * @return the crm system ID of this bank instances
     */
    @Override
    public String getCrmSystemId()
    {
        return model.getCrmSystemId();
    }


    /**
     * Returns the features of this bank instances.
     *
     * @return the features of this bank instances
     */
    @Override
    public String getFeatures()
    {
        return model.getFeatures();
    }


    @Override
    public boolean getIsCreditLimitUsed()
    {
        return model.getIsCreditLimitUsed();
    }


    /**
     * Returns the is unlimited bank of this bank instances.
     *
     * @return the is unlimited bank of this bank instances
     */
    @Override
    public int getIsUnlimitedBank()
    {
        return model.getIsUnlimitedBank();
    }


    @Override
    public String getPercentUsage()
    {
        return model.getPercentUsage();
    }


    /**
     * Returns the previous balance of this bank instances.
     *
     * @return the previous balance of this bank instances
     */
    @Override
    public Double getPreviousBalance()
    {
        return model.getPreviousBalance();
    }


    /**
     * Returns the primary key of this bank instances.
     *
     * @return the primary key of this bank instances
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the recurring balance of this bank instances.
     *
     * @return the recurring balance of this bank instances
     */
    @Override
    public Double getRecurringBalance()
    {
        return model.getRecurringBalance();
    }


    /**
     * Returns the reserved units of this bank instances.
     *
     * @return the reserved units of this bank instances
     */
    @Override
    public Double getReservedUnits()
    {
        return model.getReservedUnits();
    }


    /**
     * Returns the start date of this bank instances.
     *
     * @return the start date of this bank instances
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the bank instance state of a subscriber.
     *
     * @return subscriber state
     */
    @Override
    public com.alepo.se.crm.subscriber.enums.BankInstanceState getState()
    {
        return model.getState();
    }


    /**
     * Returns the subscription identifier index of this bank instances.
     *
     * @return the subscription identifier index of this bank instances
     */
    @Override
    public long getSubscriptionIdentifierIndex()
    {
        return model.getSubscriptionIdentifierIndex();
    }


    /**
     * Returns the subscription index of this bank instances.
     *
     * @return the subscription index of this bank instances
     */
    @Override
    public long getSubscriptionIndex()
    {
        return model.getSubscriptionIndex();
    }


    @Override
    public String getTotalWithUnit()
    {
        return model.getTotalWithUnit();
    }


    @Override
    public String getUsageWithUnit()
    {
        return model.getUsageWithUnit();
    }


    @Override
    public String getUsedBalancePercentage()
    {
        return model.getUsedBalancePercentage();
    }


    /**
     * Returns the validity date of this bank instances.
     *
     * @return the validity date of this bank instances
     */
    @Override
    public Date getValidityDate()
    {
        return model.getValidityDate();
    }


    @Override
    public String getValidityDateStringified()
    {
        return model.getValidityDateStringified();
    }


    @Override
    public boolean isMainWallet() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isMainWallet();
    }


    @Override
    public boolean isWalletBank() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isWalletBank();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the accumulated usage of this bank instances.
     *
     * @param accumulatedUsage the accumulated usage of this bank instances
     */
    @Override
    public void setAccumulatedUsage(double accumulatedUsage)
    {
        model.setAccumulatedUsage(accumulatedUsage);
    }


    /**
     * Sets the associated services of this bank instances.
     *
     * @param associatedServices the associated services of this bank instances
     */
    @Override
    public void setAssociatedServices(String associatedServices)
    {
        model.setAssociatedServices(associatedServices);
    }


    /**
     * Sets the balance of this bank instances.
     *
     * @param balance the balance of this bank instances
     */
    @Override
    public void setBalance(Double balance)
    {
        model.setBalance(balance);
    }


    /**
     * Sets the bank instance index of this bank instances.
     *
     * @param bankInstanceIndex the bank instance index of this bank instances
     */
    @Override
    public void setBankInstanceIndex(long bankInstanceIndex)
    {
        model.setBankInstanceIndex(bankInstanceIndex);
    }


    /**
     * Sets the bank type index of this bank instances.
     *
     * @param bankTypeIndex the bank type index of this bank instances
     */
    @Override
    public void setBankTypeIndex(long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the credit limit of this bank instances.
     *
     * @param creditLimit the credit limit of this bank instances
     */
    @Override
    public void setCreditLimit(Double creditLimit)
    {
        model.setCreditLimit(creditLimit);
    }


    /**
     * Sets the credit line of this bank instances.
     *
     * @param creditLine the credit line of this bank instances
     */
    @Override
    public void setCreditLine(Double creditLine)
    {
        model.setCreditLine(creditLine);
    }


    /**
     * Sets the crm system ID of this bank instances.
     *
     * @param crmSystemId the crm system ID of this bank instances
     */
    @Override
    public void setCrmSystemId(String crmSystemId)
    {
        model.setCrmSystemId(crmSystemId);
    }


    /**
     * Sets the features of this bank instances.
     *
     * @param features the features of this bank instances
     */
    @Override
    public void setFeatures(String features)
    {
        model.setFeatures(features);
    }


    /**
     * Sets the is unlimited bank of this bank instances.
     *
     * @param isUnlimitedBank the is unlimited bank of this bank instances
     */
    @Override
    public void setIsUnlimitedBank(int isUnlimitedBank)
    {
        model.setIsUnlimitedBank(isUnlimitedBank);
    }


    /**
     * Sets the previous balance of this bank instances.
     *
     * @param previousBalance the previous balance of this bank instances
     */
    @Override
    public void setPreviousBalance(Double previousBalance)
    {
        model.setPreviousBalance(previousBalance);
    }


    /**
     * Sets the primary key of this bank instances.
     *
     * @param primaryKey the primary key of this bank instances
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the recurring balance of this bank instances.
     *
     * @param recurringBalance the recurring balance of this bank instances
     */
    @Override
    public void setRecurringBalance(Double recurringBalance)
    {
        model.setRecurringBalance(recurringBalance);
    }


    /**
     * Sets the reserved units of this bank instances.
     *
     * @param reservedUnits the reserved units of this bank instances
     */
    @Override
    public void setReservedUnits(Double reservedUnits)
    {
        model.setReservedUnits(reservedUnits);
    }


    /**
     * Sets the start date of this bank instances.
     *
     * @param startDate the start date of this bank instances
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the subscription identifier index of this bank instances.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index of this bank
     *            instances
     */
    @Override
    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        model.setSubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    /**
     * Sets the subscription index of this bank instances.
     *
     * @param subscriptionIndex the subscription index of this bank instances
     */
    @Override
    public void setSubscriptionIndex(long subscriptionIndex)
    {
        model.setSubscriptionIndex(subscriptionIndex);
    }


    /**
     * Sets the validity date of this bank instances.
     *
     * @param validityDate the validity date of this bank instances
     */
    @Override
    public void setValidityDate(Date validityDate)
    {
        model.setValidityDate(validityDate);
    }


    @Override
    protected BankInstancesWrapper wrap(BankInstances bankInstances)
    {
        return new BankInstancesWrapper(bankInstances);
    }
}