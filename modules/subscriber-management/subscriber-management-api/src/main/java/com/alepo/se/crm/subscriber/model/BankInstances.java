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

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the BankInstances service. Represents a row in the
 * &quot;bankinstances&quot; database table, with each column mapped to a property of this
 * class.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.BankInstancesImpl")
@ProviderType
public interface BankInstances extends BankInstancesModel, PersistedModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<BankInstances, Long> BANK_INSTANCE_INDEX_ACCESSOR = new Accessor<BankInstances, Long>()
    {

        @Override
        public Long get(BankInstances bankInstances)
        {
            return bankInstances.getBankInstanceIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<BankInstances> getTypeClass()
        {
            return BankInstances.class;
        }
    };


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
    public boolean isWalletBank() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines if the current bank instance represents the main wallet. This method may
     * need to perform checks or queries that can throw exceptions if errors occur.
     *
     * @return true if the bank instance is the main wallet; false otherwise.
     * @throws PortalException If a portal-specific error occurs during the check.
     * @throws SystemException If a system-level error occurs that prevents determining if
     *             it's the main wallet. @AIGeneratedComment.
     */
    public boolean isMainWallet() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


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
    public String getBankName() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates and returns the percentage usage of the bank instance's resources. This
     * method computes the ratio of used resources to total resources and formats it as a
     * percentage string for display purposes.
     *
     * @return The usage percentage of the bank instance's resources as a formatted
     *         string. @AIGeneratedComment.
     */
    public String getPercentUsage();


    /**
     * Retrieves the total balance of the bank instance formatted with the appropriate
     * currency unit. This method uses the DecimalFormat instance 'df' to format the
     * numerical total balance value into a currency string representation.
     *
     * @return The formatted total balance string with the currency
     *         unit. @AIGeneratedComment.
     */
    public String getTotalWithUnit();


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
    public String getUsageWithUnit();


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
    public String getUsedBalancePercentage();


    /**
     * Gets the type of bank account.
     *
     * This method returns a string indicating the type of bank account, such as checking,
     * savings, corporate, etc. It is used to differentiate between various account types
     * that the bank may offer.
     *
     * @return The type of the bank account as a string. @AIGeneratedComment.
     */
    public String getBankType();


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
    public String getActualUserBalanceWithUnit();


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
    public boolean getIsCreditLimitUsed();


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
    public String getCreditLimitString();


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
    public String getValidityDateStringified();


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
    public String getCreditLimitUsed();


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
    public String getCreditLineValidity();


    /**
     * Retrieves the current state of the BankInstance.
     *
     * This method provides access to the state information of the bank instance, which
     * includes various statuses such as active, inactive, pending, etc.
     *
     * @return The current state of the BankInstance as a BankInstanceState enum
     *         value. @AIGeneratedComment.
     */
    public com.alepo.se.crm.subscriber.enums.BankInstanceState getState();
}