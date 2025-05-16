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
 * The extended model interface for the SubscriberAccount service. Represents a row in the
 * &quot;blogs&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberAccountModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.SubscriberAccountImpl")
@ProviderType
public interface SubscriberAccount extends PersistedModel, SubscriberAccountModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberAccountImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<SubscriberAccount, Long> ACCOUNT_INDEX_ACCESSOR = new Accessor<SubscriberAccount, Long>()
    {

        @Override
        public Long get(SubscriberAccount subscriberAccount)
        {
            return subscriberAccount.getAccountIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<SubscriberAccount> getTypeClass()
        {
            return SubscriberAccount.class;
        }
    };


    /**
     * Sets the name of the account holder. This method updates the account holder's name
     * property with the provided name.
     *
     * @param accountHoldersName_ The new name of the account holder to
     *            set. @AIGeneratedComment.
     */
    public void setAccountHoldersName(String accountHoldersName_);


    /**
     * Retrieves the name of the account holder. This method returns the stored name of
     * the individual or entity that holds the account.
     *
     * @return The account holder's name as a String. @AIGeneratedComment.
     */
    public String getAccountHoldersName();


    /**
     * Sets the account number associated with the bank account. This method updates the
     * account number property with the provided account number.
     *
     * @param accountNumber_ The new account number to set. @AIGeneratedComment.
     */
    public void setAccountNumber(String accountNumber_);


    /**
     * Retrieves the account number associated with the bank account. This method returns
     * the stored account number which is a unique identifier for the account.
     *
     * @return The account number as a String. @AIGeneratedComment.
     */
    public String getAccountNumber();


    /**
     * Sets the name of the bank where the account is held. This method updates the bank
     * name property with the provided name.
     *
     * @param bankName_ The new name of the bank to set. @AIGeneratedComment.
     */
    public void setBankName(String bankName_);


    /**
     * Retrieves the name of the bank where the account is held. This method returns the
     * stored name of the bank.
     *
     * @return The name of the bank as a String. @AIGeneratedComment.
     */
    public String getBankName();


    /**
     * Sets the branch code associated with the account. This method updates the branch
     * code property with the provided code.
     *
     * @param branchCode_ The new code of the branch to set. @AIGeneratedComment.
     */
    public void setBranchCode(String branchCode_);


    /**
     * Retrieves the branch code associated with the account. This method returns the
     * stored branch code which is a unique identifier for the branch of the bank.
     *
     * @return The code of the branch as a String. @AIGeneratedComment.
     */
    public String getBranchCode();


    /**
     * Sets the address of the branch associated with the account. This method updates the
     * branch address property with the provided address.
     *
     * @param branchAddress_ The new address of the branch to set. @AIGeneratedComment.
     */
    public void setBranchAddress(String branchAddress_);


    /**
     * Retrieves the address of the branch associated with the account. This method
     * returns the stored address value representing the physical location of the branch.
     *
     * @return The address of the branch as a String. @AIGeneratedComment.
     */
    public String getBranchAddress();


    /**
     * Sets the account type for the current instance. This method allows the
     * classification of the account which can be important for various business rules.
     *
     * @param accountType_ The new account type to be set. @AIGeneratedComment.
     */
    public void setAccountType(String accountType_);


    /**
     * Retrieves the account type of the current instance. The account type is used to
     * categorize the type of account for business logic differentiation.
     *
     * @return The account type of the instance, or null if not set. @AIGeneratedComment.
     */
    public String getAccountType();


    /**
     * Sets the value of the custom field 7 for the current instance. This custom field is
     * intended to capture extra information that may be needed for processing.
     *
     * @param customField7_ The new value for custom field 7. @AIGeneratedComment.
     */
    public void setCustomField7(String customField7_);


    /**
     * Retrieves the value of the custom field 7 from the current instance. Custom field 7
     * is designed to hold additional data that may be necessary for certain operations.
     *
     * @return The value of custom field 7, or null if not set. @AIGeneratedComment.
     */
    public String getCustomField7();


    /**
     * Sets the value of the custom field 8 for the current instance. The custom field 8
     * is a flexible attribute that can be used for extra information pertinent to the
     * object.
     *
     * @param customField8_ The new value for custom field 8. @AIGeneratedComment.
     */
    public void setCustomField8(String customField8_);


    /**
     * Retrieves the value of the custom field 8 from the current instance. The custom
     * field 8 is often used for additional information that needs to be associated with
     * an object.
     *
     * @return The value of custom field 8, or null if not set. @AIGeneratedComment.
     */
    public String getCustomField8();


    /**
     * Sets the value of the custom field 9 for the current instance. Custom field 9 can
     * be used to store extra data that may be required for specific use cases.
     *
     * @param customField9_ The new value for custom field 9. @AIGeneratedComment.
     */
    public void setCustomField9(String customField9_);


    /**
     * Retrieves the value of the custom field 9 from the current instance. This field is
     * intended for storing additional data that does not fit in predefined fields.
     *
     * @return The value of custom field 9, or null if not set. @AIGeneratedComment.
     */
    public String getCustomField9();


    /**
     * Sets the value of the custom field 10 for the current instance. Custom field 10 is
     * used to store additional, context-specific information.
     *
     * @param customField10_ The new value for custom field 10. @AIGeneratedComment.
     */
    public void setCustomField10(String customField10_);


    /**
     * Retrieves the value of the custom field 10 from the current instance. This field
     * typically holds additional, context-specific information.
     *
     * @return The value of custom field 10, or null if not set. @AIGeneratedComment.
     */
    public String getCustomField10();
}