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


    public void setPassword(String password_);


    public String getPassword();


    public boolean matches(String plainPassword);


    public String getProductName();


    public void unsuspendSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public void blockSubscriber(java.util.Date blockDate);


    public void freezeSubscriber();


    public void unFreezeSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public void unblockSubscriber();


    public double fetchBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public double fetchTotalBalanceWithMaxDebt()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public double balanceWithMaxDebt()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Returns the wallet balance.
     *
     * @return the wallet balance
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public float fetchWalletBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public java.util.List<BankInstances> fetchWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Method will fetch all the wallet bank to for a subscriber.
     *
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    public java.util.List<BankInstances> fetchAllWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public java.util.List<BankInstances> subscriberBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public java.util.List<BankInstances> subscriberAllBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public boolean canBeUnSubspended()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    @SuppressWarnings(value = "unchecked")
    public java.util.List<SubscriberDetail> fetchChildSubscribersDetails() throws com.liferay.portal.kernel.exception.SystemException;


    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchAllocatedInventories();


    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchBlockedInventories();


    /**
     * Checks the old provisioning status of a subscriber.
     *
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void checkProvisioningStatusForSuccess()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates whether the product index is set in the request subscriber object.
     *
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Deprecated
    public void validateProduct() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Set Barred / Unbarred on the basis of Plan Autoapprove or not
     *
     * @throws PortalException
     * @throws SystemException
     */
    public void planBasedBarredUnbarred()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates whether the referred subscriber exists in the system. If it exists, the
     * referral count is incremented for the referred subscriber.
     *
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
     */
    public void validateAndIncreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates whether the referred subscriber exists in the system. If it exists, the
     * referral count is decrement for the referred subscriber.
     *
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
     */
    public void validateAndDecreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Validates the discount policy and checks for discount type which can be referral or
     * flat.
     *
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void validateDiscountPolicy() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException;


    /**
     * Checks whether the subscriber ID is in use.
     *
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public void checkSubscriberIdForDuplicate()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException;


    public void enableSelfCareByDefault();


    public long getProductIndex();


    public Subscriber deepClone();


    public java.util.Set<String> getUserTokenSet();


    public void setUserTokenSet(java.util.Set<String> set);


    public void appendUserTokens(java.util.Set<String> set);


    public void removeUserTokens(java.util.Set<String> set);


    public void calculateAndSetSubscriberRatingTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption);


    public void calculateAndSetSubscriberRatingTokens(String ratingTokens);


    /**
     * Method objective to to store and provision only unique set of rating token
     * SER-4824:CRM Tables Columns Lengths are insufficient .
     *
     * @param ratingTokens
     */
    public void setUniqueRatingToken(String ratingTokens);


    public String removeDuplicateToken(String s);


    public void calculateAndSetSubscriberTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public void calculateAndSetSubscriberTokens(String providesTokens, String creditLimitTokens);


    public String toString();


    /**
     * Returns the subscriber state.
     *
     * @return subscriber state
     */
    public com.alepo.se.crm.subscriber.enums.SubscriberState getState();


    /**
     * Returns the subscriber type i.e cyclic or non cyclic.
     *
     * @return subscriber type
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public com.alepo.se.crm.subscriber.enums.SubscriberType getType()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Triggers the state machine event on subscriber entity.
     *
     * @param event the event
     * @param context the context
     * @return void
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event, com.alepo.stateful.context.StateFullContext context)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    /**
     * Triggers the state machine event on subscriber entity.
     *
     * @param event the event
     * @return void
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    public com.alepo.se.crm.pc.model.BillingPolicy fetchBillingPolicy()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public boolean isPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public com.alepo.se.crm.pc.model.Plan fetchPlan()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public java.util.Date getPaymentDueDate();


    public java.util.List<Subscriber> fetchChlidSubscribers();


    public Subscriber fetchParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public SubscriberDetail fetchSubscriberDetail()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public String fetchDaysToExpire();


    public String getLockOutTimeString();


    public String getFirstLogonString();


    public String getLastModifyString();


    public String[] getChildSubscribersForParentSubscriber();


    public String getExpiryDateString();


    public String getGracePeriodExpirationString();


    public String getAccountStatusDateString();


    public String getSuspendDateString();


    public String getUserTotalBalanceString();


    public String getMaxPaymentDebtString();


    public long getMaxPaymentDebt();


    public String getMaxDebtString();


    public String getStartDateString();


    public boolean getIsPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public boolean isSubscriberBillingOnAnniversary()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public boolean getIsSubscriberBillingOnAnniversary()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public String getHotlineStatusText()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public void updatePaymentStatus() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException;


    public boolean isParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public String getAgeOnNetwork();


    /**
     * Checks whether the parent subscriber is unapproved.
     *
     * @throws AlepoCustomException
     * @throws PortalException
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public void checkForUnapprovedParent(String parentSubscriberId) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public void contractPurchaseDate();


    /**
     * Check billing policy associated with active freeze policy.
     *
     * Return True if freeze associated with billing policy, otherwise false.
     *
     * @return
     */
    public boolean hasFreezePolicy() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    /**
     * Fetch freeze account policy associated with subscriber
     *
     * Return if freeze policy is associated to billing policy than it will return
     * freezeAccountPolicyIndex otherwise 0
     *
     * @return
     */
    public long fetchFreezeAccountPolicyIndex()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public boolean isAffilaiteSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException;


    public void activateAccountAndSetDates(com.alepo.se.crm.pc.model.Plan plan)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException;


    public String getAutoTopupOnName() throws com.liferay.portal.kernel.exception.SystemException;


    public String getAutoTopupFrequencyPeriod() throws com.liferay.portal.kernel.exception.SystemException;


    public String getAutoTopupFrequency() throws com.liferay.portal.kernel.exception.SystemException;


    public java.util.List<Subscriber> getAllChildrenInHierarchy();


    public String getPasswordExpiry();


    public String getPinExpiry();


    public boolean hasEsim();
}