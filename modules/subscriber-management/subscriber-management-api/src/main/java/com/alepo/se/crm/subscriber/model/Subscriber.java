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

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the Subscriber service. Represents a row in the
 * &quot;users&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.subscriber.model.impl.SubscriberImpl")
@ProviderType
public interface Subscriber extends PersistedModel, SubscriberModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<Subscriber, Long> SUBSCRIBER_INDEX_ACCESSOR = new Accessor<Subscriber, Long>()
    {

        @Override
        public Long get(Subscriber subscriber)
        {
            return subscriber.getSubscriberIndex();
        }


        @Override
        public Class<Long> getAttributeClass()
        {
            return Long.class;
        }


        @Override
        public Class<Subscriber> getTypeClass()
        {
            return Subscriber.class;
        }
    };


    /**
     * Sets the user's password to the specified value. The password is expected to be
     * plain text and will be hashed internally by the system for security purposes.
     *
     * @param password_ The new password to set for the user in plain
     *            text. @AIGeneratedComment.
     */
    public void setPassword(String password_);


    /**
     * Retrieves the encrypted password of the subscriber. This method is used when the
     * system requires the encrypted form of the subscriber's password, such as for
     * verification or during a password change process.
     *
     * @return The encrypted password of the subscriber. @AIGeneratedComment.
     */
    public String getPassword();


    /**
     * Checks if the provided plain text password matches the encrypted password stored
     * for the subscriber. This method is used for authentication purposes during the
     * login process.
     *
     * @param plainPassword The plain text password to verify against the stored encrypted
     *            password.
     * @return true if the plain text password matches the encrypted password, false
     *         otherwise. @AIGeneratedComment.
     */
    public boolean matches(String plainPassword);


    /**
     * Retrieves the name of the product associated with this instance. This method is
     * often used to display product information in user interfaces or reports.
     *
     * @return The name of the product. @AIGeneratedComment.
     */
    public String getProductName();


    /**
     * Reinstates a previously suspended subscriber, allowing them to resume using
     * services. This method is called once the reasons for suspension, such as billing or
     * compliance issues, have been addressed.
     *
     * @throws PortalException If there are issues with lifting the suspension.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error during the transaction and
     *             changes need to be rolled back. @AIGeneratedComment.
     */
    public void unsuspendSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Blocks a subscriber from using services as of a specified date. This method is used
     * to enforce restrictions on an account, typically due to non-payment or fraudulent
     * activity.
     *
     * @param blockDate The date from which the subscriber will be
     *            blocked. @AIGeneratedComment.
     */
    public void blockSubscriber(java.util.Date blockDate);


    /**
     * Temporarily suspends all services for a subscriber without terminating the account.
     * This method is typically used in situations where an account may be in delinquency
     * or under investigation.
     *
     * @AIGeneratedComment.
     */
    public void freezeSubscriber();


    /**
     * Thaws a subscriber's account, restoring their services to an active state. This
     * method is called when a subscriber account needs to be reactivated from a frozen
     * state, often after account issues have been resolved.
     *
     * @throws PortalException If there are issues with unfreezing the subscriber.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error during the transaction and
     *             changes need to be rolled back. @AIGeneratedComment.
     */
    public void unFreezeSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Removes the block on a subscriber, allowing them to use services again. This method
     * should be used after a subscriber has resolved the reasons for being blocked, such
     * as bill payment.
     *
     * @AIGeneratedComment.
     */
    public void unblockSubscriber();


    /**
     * Retrieves the current balance of the subscriber's account. This method is typically
     * called to display the balance to the subscriber or for internal account management
     * processes.
     *
     * @return The current balance of the account.
     * @throws PortalException If there are issues retrieving the account information.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public double fetchBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates the total balance of an account by summing the account balance and the
     * maximum allowed debt. This method is useful for credit checks and account summaries
     * where the total potential balance is required.
     *
     * @return The total balance including the maximum debt that can be incurred.
     * @throws PortalException If there are issues retrieving the account information.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public double fetchTotalBalanceWithMaxDebt()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates the subscriber's balance considering the maximum allowable debt. This
     * method is important for credit management and risk assessment, as it ensures that
     * the subscriber's balance does not exceed a predefined debt threshold.
     *
     * @return The calculated balance as a double, factoring in the maximum permitted
     *         debt.
     * @throws PortalException If a portal-specific exception occurs during the
     *             calculation.
     * @throws SystemException If there is a system-level error affecting the balance
     *             computation. @AIGeneratedComment.
     */
    public double balanceWithMaxDebt()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the current balance of the user's wallet. This balance is the net amount
     * available for the user to spend or withdraw and is calculated after considering all
     * debits and credits to the wallet.
     *
     * @return The current wallet balance as a float value.
     * @throws PortalException If there is an issue with the portal's logic when accessing
     *             the wallet balance.
     * @throws SystemException If there is a system-level error in retrieving the balance
     *             information. @AIGeneratedComment.
     */
    public float fetchWalletBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves a list of bank instances that are currently active and associated with
     * the user's wallet. This method is typically used for operations like displaying
     * available payment methods or processing transactions.
     *
     * @return A list of BankInstances representing the active banks linked to the wallet.
     * @throws PortalException If a portal-related error occurs during the bank instances
     *             retrieval.
     * @throws SystemException If a system-level failure is encountered while fetching the
     *             data. @AIGeneratedComment.
     */
    public java.util.List<BankInstances> fetchWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Obtains a list of all bank instances linked to the user's wallet, including both
     * active and inactive banks. This is useful for providing a complete financial
     * picture associated with the wallet.
     *
     * @return A list of BankInstances detailing every bank connected to the wallet.
     * @throws PortalException If there is an issue with the portal logic when fetching
     *             the data.
     * @throws SystemException If a system error occurs while retrieving the bank
     *             instances. @AIGeneratedComment.
     */
    public java.util.List<BankInstances> fetchAllWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetches a list of bank instances that are actively associated with the subscriber.
     * This typically includes banks that the subscriber is currently using or has
     * recently used for transactions.
     *
     * @return A list of BankInstances objects representing the active banks for the
     *         subscriber.
     * @throws PortalException If a portal-specific issue occurs during the retrieval.
     * @throws SystemException If there is a system-level error that prevents fetching the
     *             bank instances. @AIGeneratedComment.
     */
    public java.util.List<BankInstances> subscriberBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves a list of all bank instances associated with the subscriber, regardless
     * of their status or type. This could be used for displaying all the banks a
     * subscriber has interacted with or for audit purposes.
     *
     * @return A list of BankInstances representing each bank associated with the
     *         subscriber.
     * @throws PortalException If there is a portal-related issue in fetching the bank
     *             instances.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process. @AIGeneratedComment.
     */
    public java.util.List<BankInstances> subscriberAllBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines if the current subscription can be unsuspended based on business rules
     * and system state. This might involve checks such as account standing, time of
     * suspension, or other policy constraints.
     *
     * @return true if the subscription can be unsuspended; false otherwise.
     * @throws PortalException If there is an issue specific to the portal's logic or
     *             state.
     * @throws SystemException If there is a system-level failure during the
     *             check. @AIGeneratedComment.
     */
    public boolean canBeUnSubspended()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Gathers details about all child subscribers associated with a parent account. This
     * is useful for operations that need to aggregate or report on data across a family
     * or group plan.
     *
     * @return A list of SubscriberDetail objects containing information about each child
     *         subscriber.
     * @throws SystemException If there is a failure in retrieving the subscriber details
     *             from the system. @AIGeneratedComment.
     */
    @SuppressWarnings(value = "unchecked")
    public java.util.List<SubscriberDetail> fetchChildSubscribersDetails() throws com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetches a list of inventory items that have been allocated for use. Allocation
     * typically means that the inventory is reserved for a specific purpose or customer
     * and is not available for general use until it is released or de-allocated.
     *
     * @return A list of InventoryRepository objects representing the allocated
     *         inventories. @AIGeneratedComment.
     */
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchAllocatedInventories();


    /**
     * Retrieves a list of inventory items that are currently marked as blocked in the
     * system. Blocked inventories are those that are not available for allocation or use,
     * typically due to administrative actions or system constraints.
     *
     * @return A list of InventoryRepository objects representing the blocked
     *         inventories. @AIGeneratedComment.
     */
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchBlockedInventories();


    /**
     * Checks the provisioning status of the subscriber's services for successful
     * completion. This method ensures that all services have been provisioned correctly
     * and are operational. It throws an exception if the provisioning is incomplete or if
     * any errors are detected during the status check.
     *
     * @throws SystemException if a system error occurs during the check.
     * @throws AlepoRollBackException if a rollback is required due to provisioning
     *             failure. @AIGeneratedComment.
     */
    public void checkProvisioningStatusForSuccess()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates the product associated with the subscriber. This method checks that the
     * product is valid for the subscriber's account and meets all necessary criteria and
     * conditions. It throws an exception if the product is invalid or if any errors occur
     * during validation.
     *
     * @throws AlepoRollBackException if a rollback is necessary due to a failed
     *             validation.
     * @throws SystemException if a system error occurs during the validation process.
     * @throws PortalException if a portal-specific business logic error
     *             occurs. @AIGeneratedComment.
     */
    @Deprecated
    public void validateProduct() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Toggles the barred or unbarred status of a subscriber based on their plan. This
     * method applies business rules to determine whether a subscriber should be barred or
     * unbarred from using services, typically based on payment status, plan expiry, or
     * other plan-specific conditions.
     *
     * @throws PortalException if a portal-specific business logic error occurs.
     * @throws SystemException if a system error occurs during the status
     *             update. @AIGeneratedComment.
     */
    public void planBasedBarredUnbarred()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates the referral count for the subscriber and increases it if valid. This
     * method is used to increment the referral count as part of a successful referral
     * process. It ensures that the increase does not violate any predefined constraints
     * or limits.
     *
     * @throws SystemException if a system error occurs during the operation.
     * @throws PortalException if a portal-specific business logic error occurs.
     * @throws AlepoRollBackException if a rollback is necessary due to a failed
     *             validation. @AIGeneratedComment.
     */
    public void validateAndIncreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates the referral count for the subscriber and decreases it if valid. This
     * method is used in referral programs to ensure that the subscriber's referral count
     * is not below the minimum required and then decrements the count as part of
     * processing a referral redemption or similar operation.
     *
     * @throws SystemException if a system error occurs during the operation.
     * @throws PortalException if a portal-specific business logic error occurs.
     * @throws AlepoRollBackException if a rollback is necessary due to a failed
     *             validation. @AIGeneratedComment.
     */
    public void validateAndDecreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates the discount policy applied to the subscriber's account. This method
     * ensures that the discount policy conforms to the defined rules and regulations. It
     * throws an exception if the policy is invalid or if any errors occur during
     * validation.
     *
     * @throws NumberFormatException if there is a format issue with the discount values.
     * @throws PortalException if there are issues specific to the portal's business
     *             logic.
     * @throws SystemException if a system error occurs during validation.
     * @throws AlepoRollBackException if a rollback is necessary due to validation
     *             failure. @AIGeneratedComment.
     */
    public void validateDiscountPolicy() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException;


    /**
     * Checks if the subscriber ID already exists in the system to prevent duplicates. If
     * a duplicate is found, an exception is thrown to indicate that the operation cannot
     * proceed. This helps maintain the integrity of subscriber records.
     *
     * @throws AlepoRollBackException if a rollback is required due to a duplicate ID.
     * @throws SystemException if a system error occurs during the
     *             check. @AIGeneratedComment.
     */
    public void checkSubscriberIdForDuplicate()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Enables the self-care feature for the subscriber by default. This method sets the
     * necessary flags or configurations to allow subscribers to manage certain aspects of
     * their account through a self-service portal or interface.
     *
     * @AIGeneratedComment.
     */
    public void enableSelfCareByDefault();


    /**
     * Retrieves the index of the product associated with the subscriber. The product
     * index is typically used to identify the product in various operations and
     * calculations related to the subscriber's services.
     *
     * @return The index of the product as a long value. @AIGeneratedComment.
     */
    public long getProductIndex();


    /**
     * Creates and returns a deep copy of the Subscriber object. This method is used to
     * create a completely separate copy of the Subscriber instance, with its own
     * references to ensure that the original object remains unchanged when the clone is
     * modified.
     *
     * @return A new Subscriber object that is a deep copy of the current
     *         instance. @AIGeneratedComment.
     */
    public Subscriber deepClone();


    /**
     * Retrieves the current set of tokens associated with the user. This method is used
     * to get the user's token set, which may be used for validating access, making
     * transactions, or other token-based operations.
     *
     * @return The set of tokens currently associated with the user. @AIGeneratedComment.
     */
    public java.util.Set<String> getUserTokenSet();


    /**
     * Sets the user's token set to the provided set of tokens. This method is used to
     * initialize or update the entire token set for a user, replacing any existing
     * tokens.
     *
     * @param set The new set of tokens for the user. @AIGeneratedComment.
     */
    public void setUserTokenSet(java.util.Set<String> set);


    /**
     * Appends a set of tokens to the user's current token set. This method is used to add
     * new tokens to a user's existing token balance, potentially as a result of a new
     * allocation or purchase.
     *
     * @param set The set of tokens to be added to the user's token
     *            set. @AIGeneratedComment.
     */
    public void appendUserTokens(java.util.Set<String> set);


    /**
     * Removes a set of tokens from the user's current token set. This method is typically
     * used to revoke or subtract tokens from a user's token balance.
     *
     * @param set The set of tokens to be removed from the user's token
     *            set. @AIGeneratedComment.
     */
    public void removeUserTokens(java.util.Set<String> set);


    /**
     * Calculates and sets the subscriber's rating tokens based on the provided service
     * options. This method uses the service options to determine the appropriate rating
     * tokens for a subscriber.
     *
     * @param serviceOption The service options that determine the rating
     *            tokens. @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberRatingTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption);


    /**
     * Calculates and sets the subscriber's rating tokens based on the input string. This
     * method updates the subscriber's rating tokens, typically used for service rating or
     * billing purposes.
     *
     * @param ratingTokens The string of rating tokens to be set for the
     *            subscriber. @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberRatingTokens(String ratingTokens);


    /**
     * Sets unique rating tokens after removing any duplicates from the input string. This
     * method is used to sanitize the rating tokens by ensuring that only unique tokens
     * are set.
     *
     * @param ratingTokens The string of rating tokens that may contain
     *            duplicates. @AIGeneratedComment.
     */
    public void setUniqueRatingToken(String ratingTokens);


    /**
     * Removes duplicate tokens from a given string of tokens. This method ensures that
     * the token string has unique tokens by eliminating any repetitions.
     *
     * @param s The string containing tokens that may have duplicates.
     * @return A string with duplicate tokens removed. @AIGeneratedComment.
     */
    public String removeDuplicateToken(String s);


    /**
     * Calculates and sets the subscriber's tokens based on the service options provided.
     * This method processes the service options to determine the token balance for a
     * subscriber and updates it accordingly. It may throw exceptions if service options
     * are invalid or if there are system-related issues.
     *
     * @param serviceOption The service options containing token information.
     * @throws PortalException If there is an issue specific to the portal's operation.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates the total available tokens for a subscriber by adding provided tokens
     * and credit limit tokens. This method is used to update the subscriber's token
     * balance based on the tokens provided and their credit limit.
     *
     * @param providesTokens The tokens provided to the subscriber.
     * @param creditLimitTokens The tokens available as part of the subscriber's credit
     *            limit. @AIGeneratedComment.
     */
    public void calculateAndSetSubscriberTokens(String providesTokens, String creditLimitTokens);


    /**
     * Provides a string representation of the subscriber object. This method overrides
     * the default toString implementation to provide a meaningful string representation
     * that includes key subscriber details, which can be used for logging or debugging
     * purposes.
     *
     * @return A string representation of the subscriber object. @AIGeneratedComment.
     */
    public String toString();


    /**
     * Retrieves the state of the subscriber. This method is a simple accessor for
     * obtaining the state of the subscriber, and it may be used in various parts of the
     * application where the subscriber's current state is required.
     *
     * @return The SubscriberState representing the current state of the
     *         subscriber. @AIGeneratedComment.
     */
    public com.alepo.se.crm.subscriber.enums.SubscriberState getState();


    /**
     * Determines the type of the subscriber. This method is used to identify the type or
     * category of the subscriber, which may be necessary for applying type-specific logic
     * or configurations.
     *
     * @return The SubscriberType enum value representing the type of the subscriber.
     * @throws PortalException If there is an issue accessing the portal configurations
     *             specific to subscriber types.
     * @throws SystemException If there is a system-level error encountered while
     *             determining the subscriber type. @AIGeneratedComment.
     */
    public com.alepo.se.crm.subscriber.enums.SubscriberType getType()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Triggers a subscriber event with additional context information. This overloaded
     * version of the trigger method accepts a context object that provides additional
     * information for event processing, allowing for more complex event handling
     * scenarios.
     *
     * @param event The SubscriberEvents enum value representing the event to trigger.
     * @param context The StateFullContext object containing additional information for
     *            the event.
     * @throws AlepoRollBackException If the event processing fails and necessitates a
     *             rollback. @AIGeneratedComment.
     */
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event, com.alepo.stateful.context.StateFullContext context)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Triggers a subscriber event within the system. This method allows for the signaling
     * of various subscriber-related events, such as activation or deactivation, which may
     * result in state transitions or other actions.
     *
     * @param event The SubscriberEvents enum value representing the event to trigger.
     * @throws AlepoRollBackException If the event cannot be processed and a rollback is
     *             required. @AIGeneratedComment.
     */
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Retrieves the current billing policy settings from the system. This method consults
     * the underlying configuration store to obtain the billing policy parameters that are
     * currently in effect.
     *
     * @return The BillingPolicy object representing the current billing settings.
     * @throws PortalException If there is an issue accessing the portal configurations.
     * @throws SystemException If there is a system-level error encountered while fetching
     *             the policy. @AIGeneratedComment.
     */
    public com.alepo.se.crm.pc.model.BillingPolicy fetchBillingPolicy()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines whether the subscriber's account is on a prepaid billing arrangement.
     * This method checks the billing type associated with the subscriber and returns a
     * boolean.
     *
     * @return true if the account is prepaid, false otherwise.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public boolean isPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the subscriber's current plan details. This method fetches the Plan
     * object associated with the subscriber, detailing the services and costs.
     *
     * @return The Plan object representing the subscriber's current plan.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public com.alepo.se.crm.pc.model.Plan fetchPlan()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Obtains the payment due date for the subscriber's current billing cycle. This
     * method calculates the due date based on the subscriber's billing cycle and payment
     * terms.
     *
     * @return The Date object representing the payment due date. @AIGeneratedComment.
     */
    public java.util.Date getPaymentDueDate();


    /**
     * Retrieves a list of child subscribers linked to the current subscriber account.
     * This method is used to obtain all the child accounts in a hierarchical subscriber
     * structure.
     *
     * @return A List of Subscriber objects representing the child subscribers, or an
     *         empty list if there are no child subscribers. @AIGeneratedComment.
     */
    public java.util.List<Subscriber> fetchChlidSubscribers();


    /**
     * Retrieves the parent subscriber associated with the current subscriber account.
     * This method is used in hierarchical subscriber models where accounts may have
     * parent-child relationships.
     *
     * @return The parent Subscriber object, or null if there is no parent subscriber.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public Subscriber fetchParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetches the detailed information of the subscriber. This method retrieves a
     * SubscriberDetail object containing personal and subscription information.
     *
     * @return An instance of SubscriberDetail with the subscriber's details.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    public SubscriberDetail fetchSubscriberDetail()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Calculates and retrieves the number of days until the user's account expires as a
     * string. The method determines the difference between the current date and the
     * account expiration date.
     *
     * @return The number of days to expiration as a String, or a message indicating
     *         'never' if the account does not expire. @AIGeneratedComment.
     */
    public String fetchDaysToExpire();


    /**
     * Fetches a string representation of the time when the user account was locked out.
     * This method provides a human-readable format of the lockout timestamp.
     *
     * @return A String representing the lockout time, or an empty string if the account
     *         is not locked out. @AIGeneratedComment.
     */
    public String getLockOutTimeString();


    /**
     * Obtains a string representation of the timestamp when the user first logged on. The
     * method converts the timestamp to a readable date and time format.
     *
     * @return The formatted first logon date and time as a String, or an empty string if
     *         not available. @AIGeneratedComment.
     */
    public String getFirstLogonString();


    /**
     * Retrieves a string representation of the last modification timestamp of the user's
     * account. This method formats the timestamp into a human-readable date and time
     * string.
     *
     * @return The formatted last modification date and time as a
     *         String. @AIGeneratedComment.
     */
    public String getLastModifyString();


    /**
     * Retrieves an array of identifiers for child subscribers associated with a parent
     * subscriber. This method is useful for operations that need to address all lines or
     * accounts under a primary account holder.
     *
     * @return An array of strings representing the identifiers of child
     *         subscribers. @AIGeneratedComment.
     */
    public String[] getChildSubscribersForParentSubscriber();


    /**
     * Gets the expiration date of a service or subscription as a string. This method is
     * typically used to display the date when a service or subscription is due to expire.
     *
     * @return The expiry date as a formatted string. @AIGeneratedComment.
     */
    public String getExpiryDateString();


    /**
     * Retrieves the expiration date of the grace period for an account or service as a
     * string. The grace period is the time allowed for certain conditions to be met
     * before consequences apply.
     *
     * @return A string representing the expiration date of the grace
     *         period. @AIGeneratedComment.
     */
    public String getGracePeriodExpirationString();


    /**
     * Obtains the date associated with the current status of an account, formatted as a
     * string. This could represent dates such as account creation, last status change, or
     * other significant events.
     *
     * @return The account status date as a formatted string. @AIGeneratedComment.
     */
    public String getAccountStatusDateString();


    /**
     * Fetches the suspension date of an account or service as a formatted string. This
     * date indicates when the account was or will be suspended and is formatted for
     * display purposes.
     *
     * @return A string representing the suspension date. @AIGeneratedComment.
     */
    public String getSuspendDateString();


    /**
     * Retrieves the total balance of a user's account as a string. This method formats
     * the balance for display purposes, making it readable and properly formatted for the
     * user.
     *
     * @return A string representation of the user's total account
     *         balance. @AIGeneratedComment.
     */
    public String getUserTotalBalanceString();


    /**
     * Provides a string representation of the maximum payment debt allowed. This is
     * useful for displaying the value in user interfaces or reports where a formatted
     * string is required.
     *
     * @return A string representing the maximum payment debt in a user-friendly
     *         format. @AIGeneratedComment.
     */
    public String getMaxPaymentDebtString();


    /**
     * Retrieves the maximum allowed debt as a long value, representing the highest debt
     * amount a user can incur before actions are taken (e.g., service suspension).
     *
     * @return The maximum payment debt as a long value. @AIGeneratedComment.
     */
    public long getMaxPaymentDebt();


    /**
     * Gets the maximum debt amount as a formatted string, suitable for display or
     * reporting. This method is typically used to represent monetary values in a
     * user-friendly format.
     *
     * @return A string representing the formatted maximum debt. @AIGeneratedComment.
     */
    public String getMaxDebtString();


    /**
     * Retrieves a string representation of the start date of a service or subscription.
     * The format of the date is typically defined by the system's locale or a predefined
     * standard.
     *
     * @return A formatted string representing the start date. @AIGeneratedComment.
     */
    public String getStartDateString();


    /**
     * Indicates whether the subscriber's account is prepaid. Prepaid accounts are
     * typically charged before services are used, as opposed to postpaid accounts which
     * are billed after use.
     *
     * @return true if the account is prepaid, false if it is postpaid.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean getIsPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Checks if the subscriber is set to be billed on the anniversary of their account
     * activation. This method is used to ensure billing cycles align with the
     * subscriber's start date.
     *
     * @return true if the subscriber is billed on their anniversary, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean isSubscriberBillingOnAnniversary()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines if the subscriber's billing cycle is based on the anniversary date.
     * Billing on the anniversary date means charges are applied on the same day of the
     * month as the activation date.
     *
     * @return true if billing occurs on the anniversary date, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean getIsSubscriberBillingOnAnniversary()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the text representation of the subscriber's hotline status. Hotline
     * status indicates special conditions or restrictions on the subscriber's account.
     *
     * @return A string describing the hotline status, or null if no status is set.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public String getHotlineStatusText()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Updates the payment status of the subscriber's account. This method should be
     * called after processing a payment to reflect the new status.
     *
     * @throws AlepoRollBackException if updating the payment status fails, triggering a
     *             rollback. @AIGeneratedComment.
     */
    public void updatePaymentStatus() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Checks if the current subscriber is marked as a parent subscriber. Parent
     * subscribers may have special roles or permissions within the system.
     *
     * @return true if the subscriber is a parent subscriber, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean isParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the duration for which the subscriber has been on the network. The age is
     * calculated from the activation date to the current date.
     *
     * @return A string representing the age of the subscriber on the
     *         network. @AIGeneratedComment.
     */
    public String getAgeOnNetwork();


    /**
     * Checks if the given parent subscriber ID corresponds to an approved parent account.
     * If the parent account is not approved, appropriate exceptions are thrown.
     *
     * @param parentSubscriberId The unique identifier of the parent subscriber to check.
     * @throws PortalException if the parent subscriber cannot be found or if a
     *             portal-related error occurs.
     * @throws SystemException if a system-level error occurs.
     * @throws AlepoRollBackException if the parent subscriber is not approved, triggering
     *             a rollback. @AIGeneratedComment.
     */
    public void checkForUnapprovedParent(String parentSubscriberId) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Updates the purchase date of the contract associated with the subscriber. This
     * method should be called to record the date of a new or renewed contract.
     *
     * @AIGeneratedComment.
     */
    public void contractPurchaseDate();


    /**
     * Determines if the subscriber has an active freeze policy. A freeze policy can
     * restrict certain operations when conditions are met.
     *
     * @return true if a freeze policy is present and active, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public boolean hasFreezePolicy() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetches the index of the freeze account policy applicable to the subscriber. This
     * method is used to retrieve the specific policy details that govern the conditions
     * and duration of account freezing. It throws a SystemException or PortalException if
     * there is an error accessing the system or portal configurations.
     *
     * @return The index of the freeze account policy.
     * @throws PortalException If there are issues within the portal during retrieval.
     * @throws SystemException If there is a system access error. @AIGeneratedComment.
     */
    public long fetchFreezeAccountPolicyIndex()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Determines whether the current subscriber is an affiliate subscriber. This method
     * is used to apply special business rules or privileges for subscribers that are part
     * of an affiliate program. It may throw exceptions if there are issues accessing the
     * portal or system, or if a rollback is necessary.
     *
     * @return true if the subscriber is an affiliate; false otherwise.
     * @throws PortalException If there are issues within the portal during the check.
     * @throws SystemException If there is a system access error.
     * @throws AlepoRollBackException If a rollback is required due to a failure in the
     *             checking process. @AIGeneratedComment.
     */
    public boolean isAffilaiteSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Activates an account with a given plan and sets the relevant dates such as
     * activation date and expiry date. This method is a critical part of the account
     * lifecycle management, and it ensures that all necessary records are updated upon
     * activation. It may throw exceptions if there are issues with the portal, system
     * access, or if a rollback is required due to a failure during the process.
     *
     * @param plan The plan to associate with the account upon activation.
     * @throws PortalException If there are issues within the portal during activation.
     * @throws SystemException If there is a system access error.
     * @throws AlepoRollBackException If a rollback is required due to a failure in the
     *             activation process. @AIGeneratedComment.
     */
    public void activateAccountAndSetDates(com.alepo.se.crm.pc.model.Plan plan)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the name of the event or condition that triggers the auto top-up for the
     * account. This method is essential for understanding the auto top-up mechanism and
     * for configuring or troubleshooting auto top-up issues. It throws a SystemException
     * if the configuration cannot be accessed.
     *
     * @return The name of the auto top-up trigger event as a string.
     * @throws SystemException If there is a system access error. @AIGeneratedComment.
     */
    public String getAutoTopupOnName() throws com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves the period associated with the auto top-up frequency for the account.
     * This method is used to determine the time period (e.g., days, weeks, months) for
     * auto top-up events. The method throws a SystemException if there is a problem
     * accessing the system configuration.
     *
     * @return The auto top-up frequency period as a string.
     * @throws SystemException If there is a system access error. @AIGeneratedComment.
     */
    public String getAutoTopupFrequencyPeriod() throws com.liferay.portal.kernel.exception.SystemException;


    /**
     * Obtains the frequency at which the auto top-up is scheduled to occur for the
     * account. The method throws a SystemException if there is an issue accessing the
     * system configuration or the account details.
     *
     * @return The auto top-up frequency as a string.
     * @throws SystemException If there is a system access error. @AIGeneratedComment.
     */
    public String getAutoTopupFrequency() throws com.liferay.portal.kernel.exception.SystemException;


    /**
     * Retrieves a list of all subscriber objects that are children of the current
     * subscriber in the hierarchy. This method is used to perform operations that require
     * knowledge of the entire subscriber family, such as billing or usage summaries.
     *
     * @return A list of Subscriber objects representing all children in the
     *         hierarchy. @AIGeneratedComment.
     */
    public java.util.List<Subscriber> getAllChildrenInHierarchy();


    /**
     * Fetches the expiry date of the user's password in a string format. This method is
     * typically used for informing users when their password will expire and prompt them
     * to change it in a timely manner.
     *
     * @return A string representing the password expiry date, or null if not set or
     *         applicable. @AIGeneratedComment.
     */
    public String getPasswordExpiry();


    /**
     * Retrieves the expiry date of the user's PIN in a string format. The method queries
     * the system for the specific user's PIN expiry setting and formats it for display or
     * further processing.
     *
     * @return A string representing the PIN expiry date, or null if not set or
     *         applicable. @AIGeneratedComment.
     */
    public String getPinExpiry();


    public boolean hasEsim();
}