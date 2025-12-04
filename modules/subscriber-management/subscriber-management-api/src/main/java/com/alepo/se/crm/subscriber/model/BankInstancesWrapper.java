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
        attributes.put("companyId", getCompanyId());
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
        attributes.put("priorityLevel", getPriorityLevel());
        attributes.put("activationStatus", getActivationStatus());
        attributes.put("validityDays", getValidityDays());
        attributes.put("originalBal", getOriginalBal());
        attributes.put("pcOfferName", getPcOfferName());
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
		Integer priorityLevel = (Integer) attributes.get("priorityLevel");
		if (priorityLevel != null) {
			setPriorityLevel(priorityLevel);
		}
		Integer activationStatus = (Integer) attributes.get("activationStatus");
		if (activationStatus != null) {
			setActivationStatus(activationStatus);
		}
		Integer validityDays = (Integer) attributes.get("validityDays");
		if (validityDays != null) {
			setValidityDays(validityDays);
		}
		Double originalBal = (Double) attributes.get("originalBal");
		if (originalBal != null) {
			setOriginalBal(originalBal);
		}
		String pcOfferName = (String) attributes.get("pcOfferName");
		if (pcOfferName != null) {
			setPcOfferName(pcOfferName);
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

	/**
	 * Returns the activation status of this bank instances.
	 *
	 * @return the activation status of this bank instances
	 */
	@Override
	public int getActivationStatus() {
		return model.getActivationStatus();
	}

    /**
     * Retrieves the user's actual balance including the unit of currency.
     *
     * This method provides the actual balance available to the user, formatted as a
     * string with the appropriate currency unit. It is useful for display purposes and
     * for user-facing interfaces where understanding the balance in terms of the currency
     * is important.
     *
     * @return A string representing the user's actual balance with the currency
     *         unit. @AIGeneratedComment.
     */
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


    /**
     * Retrieves the name of the bank instance. This method may interact with external
     * systems or databases, hence it can throw PortalException or SystemException if
     * issues occur during the retrieval process.
     *
     * @return The name of the bank instance.
     * @throws PortalException If there is an issue specific to the portal's operation.
     * @throws SystemException If there is a system-level issue preventing retrieval of
     *             the bank name. @AIGeneratedComment.
     */
    @Override
    public String getBankName() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getBankName();
    }


    /**
     * Gets the type of bank account.
     *
     * This method returns a string indicating the type of bank account, such as checking,
     * savings, corporate, etc. It is used to differentiate between various account types
     * that the bank may offer.
     *
     * @return The type of the bank account as a string. @AIGeneratedComment.
     */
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
     * Returns the company ID of this bank instances.
     *
     * @return the company ID of this bank instances
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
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


    /**
     * Returns a string representation of the credit limit.
     *
     * This method is used to fetch the credit limit of the bank account in a string
     * format, which may include formatting for currency or other local preferences. It is
     * typically used for display on user interfaces or in communications to the account
     * holder.
     *
     * @return The credit limit as a formatted string. @AIGeneratedComment.
     */
    @Override
    public String getCreditLimitString()
    {
        return model.getCreditLimitString();
    }


    /**
     * Retrieves the amount of credit limit that has been used.
     *
     * This method calculates and returns the used portion of the credit limit as a
     * string. It is useful for generating statements and for users to keep track of their
     * credit usage against their total credit limit.
     *
     * @return A string representing the used amount of the credit
     *         limit. @AIGeneratedComment.
     */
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
     * Gets the validity period of the credit line associated with the bank account.
     *
     * This method returns a string representation of the time period during which the
     * credit line remains valid. It is typically used for displaying to the end user or
     * for record-keeping purposes.
     *
     * @return A string representing the validity period of the credit
     *         line. @AIGeneratedComment.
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


    /**
     * Checks if the credit limit has been utilized.
     *
     * This method is a boolean check to determine whether any portion of the credit limit
     * has been used. It is useful for quickly ascertaining the credit usage status
     * without needing to know the exact amount used.
     *
     * @return true if the credit limit has been used, false
     *         otherwise. @AIGeneratedComment.
     */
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

	/**
	 * Returns the original bal of this bank instances.
	 *
	 * @return the original bal of this bank instances
	 */
	@Override
	public Double getOriginalBal() {
		return model.getOriginalBal();
	}

	/**
	 * Returns the pc offer name of this bank instances.
	 *
	 * @return the pc offer name of this bank instances
	 */
	@Override
	public String getPcOfferName() {
		return model.getPcOfferName();
	}

	/**
	 * Calculates and returns the percentage usage of the bank instance's resources.
	 * This method computes the ratio of used resources to total resources and
	 * formats it as a percentage string for display purposes.
	 *
	 * @return The usage percentage of the bank instance's resources as a formatted
	 *         string. @AIGeneratedComment.
	 */
	@Override
	public String getPercentUsage() {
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
	 * Returns the priority level of this bank instances.
	 *
	 * @return the priority level of this bank instances
	 */
	@Override
	public int getPriorityLevel() {
		return model.getPriorityLevel();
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
     * Retrieves the current state of the BankInstance.
     *
     * This method provides access to the state information of the bank instance, which
     * includes various statuses such as active, inactive, pending, etc.
     *
     * @return The current state of the BankInstance as a BankInstanceState enum
     *         value. @AIGeneratedComment.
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


    /**
     * Retrieves the total balance of the bank instance formatted with the appropriate
     * currency unit. This method uses the DecimalFormat instance 'df' to format the
     * numerical total balance value into a currency string representation.
     *
     * @return The formatted total balance string with the currency
     *         unit. @AIGeneratedComment.
     */
    @Override
    public String getTotalWithUnit()
    {
        return model.getTotalWithUnit();
    }


    /**
     * Obtains the account usage with the appropriate unit of measure.
     *
     * This method provides the amount of the account that has been used, including the
     * unit of measure, such as dollars, euros, etc. It is useful for creating clear and
     * understandable account statements or notifications.
     *
     * @return A string representing the account usage with its unit of
     *         measure. @AIGeneratedComment.
     */
    @Override
    public String getUsageWithUnit()
    {
        return model.getUsageWithUnit();
    }


    /**
     * Calculates and returns the percentage of the balance that has been used.
     *
     * This method is responsible for determining what fraction of the total account
     * balance has been spent and returns it as a percentage in string format. This is
     * particularly useful for visual representations such as progress bars or pie charts
     * in user interfaces.
     *
     * @return A string representing the used balance percentage. @AIGeneratedComment.
     */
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


    /**
     * Gets the stringified version of the account validity date.
     *
     * This method is responsible for converting the validity date of the bank account
     * into a human-readable string format, which can be used for display or reporting
     * purposes.
     *
     * @return A string representation of the account's validity
     *         date. @AIGeneratedComment.
     */
    @Override
    public String getValidityDateStringified()
    {
        return model.getValidityDateStringified();
    }

	/**
	 * Returns the validity days of this bank instances.
	 *
	 * @return the validity days of this bank instances
	 */
	@Override
	public int getValidityDays() {
		return model.getValidityDays();
	}

    /**
     * Determines if the current bank instance represents the main wallet. This method may
     * need to perform checks or queries that can throw exceptions if errors occur.
     *
     * @return true if the bank instance is the main wallet; false otherwise.
     * @throws PortalException If a portal-specific error occurs during the check.
     * @throws SystemException If a system-level error occurs that prevents determining if
     *             it's the main wallet. @AIGeneratedComment.
     */
    @Override
    public boolean isMainWallet() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isMainWallet();
    }


    /**
     * Checks whether the bank instance is a wallet bank. The method performs necessary
     * logic to determine the type of bank instance and may throw exceptions if it
     * encounters any issues during the process.
     *
     * @return true if the bank instance is a wallet bank; false otherwise.
     * @throws PortalException If there is an issue specific to the portal's operation.
     * @throws SystemException If there is a system-level issue preventing the
     *             determination. @AIGeneratedComment.
     */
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
	 * Sets the activation status of this bank instances.
	 *
	 * @param activationStatus the activation status of this bank instances
	 */
	@Override
	public void setActivationStatus(int activationStatus) {
		model.setActivationStatus(activationStatus);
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
     * Sets the company ID of this bank instances.
     *
     * @param companyId the company ID of this bank instances
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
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
	 * Sets the original bal of this bank instances.
	 *
	 * @param originalBal the original bal of this bank instances
	 */
	@Override
	public void setOriginalBal(Double originalBal) {
		model.setOriginalBal(originalBal);
	}

	/**
	 * Sets the pc offer name of this bank instances.
	 *
	 * @param pcOfferName the pc offer name of this bank instances
	 */
	@Override
	public void setPcOfferName(String pcOfferName) {
		model.setPcOfferName(pcOfferName);
	}

	/**
	 * Sets the previous balance of this bank instances.
	 *
	 * @param previousBalance the previous balance of this bank instances
	 */
	@Override
	public void setPreviousBalance(Double previousBalance) {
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
	 * Sets the priority level of this bank instances.
	 *
	 * @param priorityLevel the priority level of this bank instances
	 */
	@Override
	public void setPriorityLevel(int priorityLevel) {
		model.setPriorityLevel(priorityLevel);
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

	/**
	 * Sets the validity days of this bank instances.
	 *
	 * @param validityDays the validity days of this bank instances
	 */
	@Override
	public void setValidityDays(int validityDays) {
		model.setValidityDays(validityDays);
	}

    @Override
    protected BankInstancesWrapper wrap(BankInstances bankInstances)
    {
        return new BankInstancesWrapper(bankInstances);
    }
}