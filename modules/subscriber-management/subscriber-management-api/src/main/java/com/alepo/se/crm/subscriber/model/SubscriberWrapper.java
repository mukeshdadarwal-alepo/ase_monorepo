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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Subscriber}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Subscriber
 * @generated
 */
public class SubscriberWrapper extends BaseModelWrapper<Subscriber> implements ModelWrapper<Subscriber>, Subscriber
{

    public SubscriberWrapper(Subscriber subscriber)
    {
        super(subscriber);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("subscriberId", getSubscriberId());
        attributes.put("location", getLocation());
        attributes.put("encryptedPassword", getEncryptedPassword());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("startDate", getStartDate());
        attributes.put("suspendDate", getSuspendDate());
        attributes.put("userActive", isUserActive());
        attributes.put("billingPolicyIndex", getBillingPolicyIndex());
        attributes.put("userPaymentBalance", getUserPaymentBalance());
        attributes.put("lockout", isLockout());
        attributes.put("lockoutTime", getLockoutTime());
        attributes.put("lockoutCount", getLockoutCount());
        attributes.put("gracePeriodExpiration", getGracePeriodExpiration());
        attributes.put("gracePeriodDays", getGracePeriodDays());
        attributes.put("referralCount", getReferralCount());
        attributes.put("referredByUserIndex", getReferredByUserIndex());
        attributes.put("billingCycle", getBillingCycle());
        attributes.put("PIndex", getPIndex());
        attributes.put("depositPaid", getDepositPaid());
        attributes.put("oldPlanIndex", getOldPlanIndex());
        attributes.put("passwordEncryptionMethod", getPasswordEncryptionMethod());
        attributes.put("enableSelfCare", getEnableSelfCare());
        attributes.put("forceChangePassword", isForceChangePassword());
        attributes.put("itemizedBill", isItemizedBill());
        attributes.put("barringStatus", getBarringStatus());
        attributes.put("suspensionEnd", getSuspensionEnd());
        attributes.put("usertokens", getUsertokens());
        attributes.put("hotLineStatus", getHotLineStatus());
        attributes.put("dunningActionStatus", getDunningActionStatus());
        attributes.put("balanceTriggerThresholdsDn", getBalanceTriggerThresholdsDn());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customField6", getCustomField6());
        attributes.put("customField7", getCustomField7());
        attributes.put("customField8", getCustomField8());
        attributes.put("customField9", getCustomField9());
        attributes.put("customField10", getCustomField10());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("lastModify", getLastModify());
        attributes.put("firstLogon", getFirstLogon());
        attributes.put("lastLoginTime", getLastLoginTime());
        attributes.put("ratingTokens", getRatingTokens());
        attributes.put("discountPolicyIndex", getDiscountPolicyIndex());
        attributes.put("accountStatus", getAccountStatus());
        attributes.put("accountStatusDate", getAccountStatusDate());
        attributes.put("firstActivationDate", getFirstActivationDate());
        attributes.put("prorateCoefficient", getProrateCoefficient());
        attributes.put("maxDebt", getMaxDebt());
        attributes.put("paymentType", getPaymentType());
        attributes.put("lockOutReason", getLockOutReason());
        attributes.put("contractIndex", getContractIndex());
        attributes.put("purchaseContractDate", getPurchaseContractDate());
        attributes.put("pin", getPin());
        attributes.put("deviceToken", getDeviceToken());
        attributes.put("pushNotificationToken", getPushNotificationToken());
        attributes.put("mauticId", getMauticId());
        attributes.put("referralBonusNotification", getReferralBonusNotification());
        attributes.put("AutoTopup", getAutoTopup());
        attributes.put("AutoTopAssociatedServiceOption", getAutoTopAssociatedServiceOption());
        attributes.put("frequencyPeriod", getFrequencyPeriod());
        attributes.put("frequency", getFrequency());
        attributes.put("nextUpcomingTopupDate", getNextUpcomingTopupDate());
        attributes.put("isAffiliate", isIsAffiliate());
        attributes.put("CustomDate1", getCustomDate1());
        attributes.put("CustomDate2", getCustomDate2());
        attributes.put("referralDiscountProcessed", getReferralDiscountProcessed());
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
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String subscriberId = (String) attributes.get("subscriberId");
        if (subscriberId != null)
        {
            setSubscriberId(subscriberId);
        }
        String location = (String) attributes.get("location");
        if (location != null)
        {
            setLocation(location);
        }
        String encryptedPassword = (String) attributes.get("encryptedPassword");
        if (encryptedPassword != null)
        {
            setEncryptedPassword(encryptedPassword);
        }
        Date expiryDate = (Date) attributes.get("expiryDate");
        if (expiryDate != null)
        {
            setExpiryDate(expiryDate);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date suspendDate = (Date) attributes.get("suspendDate");
        if (suspendDate != null)
        {
            setSuspendDate(suspendDate);
        }
        Boolean userActive = (Boolean) attributes.get("userActive");
        if (userActive != null)
        {
            setUserActive(userActive);
        }
        Long billingPolicyIndex = (Long) attributes.get("billingPolicyIndex");
        if (billingPolicyIndex != null)
        {
            setBillingPolicyIndex(billingPolicyIndex);
        }
        Double userPaymentBalance = (Double) attributes.get("userPaymentBalance");
        if (userPaymentBalance != null)
        {
            setUserPaymentBalance(userPaymentBalance);
        }
        Boolean lockout = (Boolean) attributes.get("lockout");
        if (lockout != null)
        {
            setLockout(lockout);
        }
        Date lockoutTime = (Date) attributes.get("lockoutTime");
        if (lockoutTime != null)
        {
            setLockoutTime(lockoutTime);
        }
        Integer lockoutCount = (Integer) attributes.get("lockoutCount");
        if (lockoutCount != null)
        {
            setLockoutCount(lockoutCount);
        }
        Date gracePeriodExpiration = (Date) attributes.get("gracePeriodExpiration");
        if (gracePeriodExpiration != null)
        {
            setGracePeriodExpiration(gracePeriodExpiration);
        }
        Integer gracePeriodDays = (Integer) attributes.get("gracePeriodDays");
        if (gracePeriodDays != null)
        {
            setGracePeriodDays(gracePeriodDays);
        }
        Integer referralCount = (Integer) attributes.get("referralCount");
        if (referralCount != null)
        {
            setReferralCount(referralCount);
        }
        Integer referredByUserIndex = (Integer) attributes.get("referredByUserIndex");
        if (referredByUserIndex != null)
        {
            setReferredByUserIndex(referredByUserIndex);
        }
        Integer billingCycle = (Integer) attributes.get("billingCycle");
        if (billingCycle != null)
        {
            setBillingCycle(billingCycle);
        }
        Long PIndex = (Long) attributes.get("PIndex");
        if (PIndex != null)
        {
            setPIndex(PIndex);
        }
        Double depositPaid = (Double) attributes.get("depositPaid");
        if (depositPaid != null)
        {
            setDepositPaid(depositPaid);
        }
        Long oldPlanIndex = (Long) attributes.get("oldPlanIndex");
        if (oldPlanIndex != null)
        {
            setOldPlanIndex(oldPlanIndex);
        }
        Integer passwordEncryptionMethod = (Integer) attributes.get("passwordEncryptionMethod");
        if (passwordEncryptionMethod != null)
        {
            setPasswordEncryptionMethod(passwordEncryptionMethod);
        }
        Boolean enableSelfCare = (Boolean) attributes.get("enableSelfCare");
        if (enableSelfCare != null)
        {
            setEnableSelfCare(enableSelfCare);
        }
        Boolean forceChangePassword = (Boolean) attributes.get("forceChangePassword");
        if (forceChangePassword != null)
        {
            setForceChangePassword(forceChangePassword);
        }
        Boolean itemizedBill = (Boolean) attributes.get("itemizedBill");
        if (itemizedBill != null)
        {
            setItemizedBill(itemizedBill);
        }
        Integer barringStatus = (Integer) attributes.get("barringStatus");
        if (barringStatus != null)
        {
            setBarringStatus(barringStatus);
        }
        Date suspensionEnd = (Date) attributes.get("suspensionEnd");
        if (suspensionEnd != null)
        {
            setSuspensionEnd(suspensionEnd);
        }
        String usertokens = (String) attributes.get("usertokens");
        if (usertokens != null)
        {
            setUsertokens(usertokens);
        }
        Integer hotLineStatus = (Integer) attributes.get("hotLineStatus");
        if (hotLineStatus != null)
        {
            setHotLineStatus(hotLineStatus);
        }
        Integer dunningActionStatus = (Integer) attributes.get("dunningActionStatus");
        if (dunningActionStatus != null)
        {
            setDunningActionStatus(dunningActionStatus);
        }
        String balanceTriggerThresholdsDn = (String) attributes.get("balanceTriggerThresholdsDn");
        if (balanceTriggerThresholdsDn != null)
        {
            setBalanceTriggerThresholdsDn(balanceTriggerThresholdsDn);
        }
        String customField1 = (String) attributes.get("customField1");
        if (customField1 != null)
        {
            setCustomField1(customField1);
        }
        String customField2 = (String) attributes.get("customField2");
        if (customField2 != null)
        {
            setCustomField2(customField2);
        }
        String customField3 = (String) attributes.get("customField3");
        if (customField3 != null)
        {
            setCustomField3(customField3);
        }
        String customField4 = (String) attributes.get("customField4");
        if (customField4 != null)
        {
            setCustomField4(customField4);
        }
        String customField5 = (String) attributes.get("customField5");
        if (customField5 != null)
        {
            setCustomField5(customField5);
        }
        String customField6 = (String) attributes.get("customField6");
        if (customField6 != null)
        {
            setCustomField6(customField6);
        }
        String customField7 = (String) attributes.get("customField7");
        if (customField7 != null)
        {
            setCustomField7(customField7);
        }
        String customField8 = (String) attributes.get("customField8");
        if (customField8 != null)
        {
            setCustomField8(customField8);
        }
        String customField9 = (String) attributes.get("customField9");
        if (customField9 != null)
        {
            setCustomField9(customField9);
        }
        String customField10 = (String) attributes.get("customField10");
        if (customField10 != null)
        {
            setCustomField10(customField10);
        }
        Double customNumField1 = (Double) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Double customNumField2 = (Double) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Double customNumField3 = (Double) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Double customNumField4 = (Double) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Double customNumField5 = (Double) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
        Date lastModify = (Date) attributes.get("lastModify");
        if (lastModify != null)
        {
            setLastModify(lastModify);
        }
        Date firstLogon = (Date) attributes.get("firstLogon");
        if (firstLogon != null)
        {
            setFirstLogon(firstLogon);
        }
        Date lastLoginTime = (Date) attributes.get("lastLoginTime");
        if (lastLoginTime != null)
        {
            setLastLoginTime(lastLoginTime);
        }
        String ratingTokens = (String) attributes.get("ratingTokens");
        if (ratingTokens != null)
        {
            setRatingTokens(ratingTokens);
        }
        String discountPolicyIndex = (String) attributes.get("discountPolicyIndex");
        if (discountPolicyIndex != null)
        {
            setDiscountPolicyIndex(discountPolicyIndex);
        }
        Integer accountStatus = (Integer) attributes.get("accountStatus");
        if (accountStatus != null)
        {
            setAccountStatus(accountStatus);
        }
        Date accountStatusDate = (Date) attributes.get("accountStatusDate");
        if (accountStatusDate != null)
        {
            setAccountStatusDate(accountStatusDate);
        }
        Date firstActivationDate = (Date) attributes.get("firstActivationDate");
        if (firstActivationDate != null)
        {
            setFirstActivationDate(firstActivationDate);
        }
        Double prorateCoefficient = (Double) attributes.get("prorateCoefficient");
        if (prorateCoefficient != null)
        {
            setProrateCoefficient(prorateCoefficient);
        }
        Long maxDebt = (Long) attributes.get("maxDebt");
        if (maxDebt != null)
        {
            setMaxDebt(maxDebt);
        }
        Integer paymentType = (Integer) attributes.get("paymentType");
        if (paymentType != null)
        {
            setPaymentType(paymentType);
        }
        String lockOutReason = (String) attributes.get("lockOutReason");
        if (lockOutReason != null)
        {
            setLockOutReason(lockOutReason);
        }
        Long contractIndex = (Long) attributes.get("contractIndex");
        if (contractIndex != null)
        {
            setContractIndex(contractIndex);
        }
        Date purchaseContractDate = (Date) attributes.get("purchaseContractDate");
        if (purchaseContractDate != null)
        {
            setPurchaseContractDate(purchaseContractDate);
        }
        String pin = (String) attributes.get("pin");
        if (pin != null)
        {
            setPin(pin);
        }
        String deviceToken = (String) attributes.get("deviceToken");
        if (deviceToken != null)
        {
            setDeviceToken(deviceToken);
        }
        String pushNotificationToken = (String) attributes.get("pushNotificationToken");
        if (pushNotificationToken != null)
        {
            setPushNotificationToken(pushNotificationToken);
        }
        Long mauticId = (Long) attributes.get("mauticId");
        if (mauticId != null)
        {
            setMauticId(mauticId);
        }
        Integer referralBonusNotification = (Integer) attributes.get("referralBonusNotification");
        if (referralBonusNotification != null)
        {
            setReferralBonusNotification(referralBonusNotification);
        }
        Integer AutoTopup = (Integer) attributes.get("AutoTopup");
        if (AutoTopup != null)
        {
            setAutoTopup(AutoTopup);
        }
        String AutoTopAssociatedServiceOption = (String) attributes.get("AutoTopAssociatedServiceOption");
        if (AutoTopAssociatedServiceOption != null)
        {
            setAutoTopAssociatedServiceOption(AutoTopAssociatedServiceOption);
        }
        Integer frequencyPeriod = (Integer) attributes.get("frequencyPeriod");
        if (frequencyPeriod != null)
        {
            setFrequencyPeriod(frequencyPeriod);
        }
        Integer frequency = (Integer) attributes.get("frequency");
        if (frequency != null)
        {
            setFrequency(frequency);
        }
        Date nextUpcomingTopupDate = (Date) attributes.get("nextUpcomingTopupDate");
        if (nextUpcomingTopupDate != null)
        {
            setNextUpcomingTopupDate(nextUpcomingTopupDate);
        }
        Boolean isAffiliate = (Boolean) attributes.get("isAffiliate");
        if (isAffiliate != null)
        {
            setIsAffiliate(isAffiliate);
        }
        Date CustomDate1 = (Date) attributes.get("CustomDate1");
        if (CustomDate1 != null)
        {
            setCustomDate1(CustomDate1);
        }
        Date CustomDate2 = (Date) attributes.get("CustomDate2");
        if (CustomDate2 != null)
        {
            setCustomDate2(CustomDate2);
        }
        Integer referralDiscountProcessed = (Integer) attributes.get("referralDiscountProcessed");
        if (referralDiscountProcessed != null)
        {
            setReferralDiscountProcessed(referralDiscountProcessed);
        }
    }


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
    @Override
    public void activateAccountAndSetDates(com.alepo.se.crm.pc.model.Plan plan)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        model.activateAccountAndSetDates(plan);
    }


    /**
     * Appends a set of tokens to the user's current token set. This method is used to add
     * new tokens to a user's existing token balance, potentially as a result of a new
     * allocation or purchase.
     *
     * @param set The set of tokens to be added to the user's token
     *            set. @AIGeneratedComment.
     */
    @Override
    public void appendUserTokens(java.util.Set<String> set)
    {
        model.appendUserTokens(set);
    }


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
    @Override
    public double balanceWithMaxDebt() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.balanceWithMaxDebt();
    }


    /**
     * Blocks a subscriber from using services as of a specified date. This method is used
     * to enforce restrictions on an account, typically due to non-payment or fraudulent
     * activity.
     *
     * @param blockDate The date from which the subscriber will be
     *            blocked. @AIGeneratedComment.
     */
    @Override
    public void blockSubscriber(Date blockDate)
    {
        model.blockSubscriber(blockDate);
    }


    /**
     * Calculates and sets the subscriber's rating tokens based on the provided service
     * options. This method uses the service options to determine the appropriate rating
     * tokens for a subscriber.
     *
     * @param serviceOption The service options that determine the rating
     *            tokens. @AIGeneratedComment.
     */
    @Override
    public void calculateAndSetSubscriberRatingTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
    {
        model.calculateAndSetSubscriberRatingTokens(serviceOption);
    }


    /**
     * Calculates and sets the subscriber's rating tokens based on the input string. This
     * method updates the subscriber's rating tokens, typically used for service rating or
     * billing purposes.
     *
     * @param ratingTokens The string of rating tokens to be set for the
     *            subscriber. @AIGeneratedComment.
     */
    @Override
    public void calculateAndSetSubscriberRatingTokens(String ratingTokens)
    {
        model.calculateAndSetSubscriberRatingTokens(ratingTokens);
    }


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
    @Override
    public void calculateAndSetSubscriberTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.calculateAndSetSubscriberTokens(serviceOption);
    }


    /**
     * Calculates the total available tokens for a subscriber by adding provided tokens
     * and credit limit tokens. This method is used to update the subscriber's token
     * balance based on the tokens provided and their credit limit.
     *
     * @param providesTokens The tokens provided to the subscriber.
     * @param creditLimitTokens The tokens available as part of the subscriber's credit
     *            limit. @AIGeneratedComment.
     */
    @Override
    public void calculateAndSetSubscriberTokens(String providesTokens, String creditLimitTokens)
    {
        model.calculateAndSetSubscriberTokens(providesTokens, creditLimitTokens);
    }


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
    @Override
    public boolean canBeUnSubspended() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.canBeUnSubspended();
    }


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
    @Override
    public void checkForUnapprovedParent(String parentSubscriberId) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.checkForUnapprovedParent(parentSubscriberId);
    }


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
    @Override
    public void checkProvisioningStatusForSuccess()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        model.checkProvisioningStatusForSuccess();
    }


    /**
     * Checks if the subscriber ID already exists in the system to prevent duplicates. If
     * a duplicate is found, an exception is thrown to indicate that the operation cannot
     * proceed. This helps maintain the integrity of subscriber records.
     *
     * @throws AlepoRollBackException if a rollback is required due to a duplicate ID.
     * @throws SystemException if a system error occurs during the
     *             check. @AIGeneratedComment.
     */
    @Override
    public void checkSubscriberIdForDuplicate()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        model.checkSubscriberIdForDuplicate();
    }


    /**
     * Updates the purchase date of the contract associated with the subscriber. This
     * method should be called to record the date of a new or renewed contract.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void contractPurchaseDate()
    {
        model.contractPurchaseDate();
    }


    /**
     * Creates and returns a deep copy of the Subscriber object. This method is used to
     * create a completely separate copy of the Subscriber instance, with its own
     * references to ensure that the original object remains unchanged when the clone is
     * modified.
     *
     * @return A new Subscriber object that is a deep copy of the current
     *         instance. @AIGeneratedComment.
     */
    @Override
    public Subscriber deepClone()
    {
        return model.deepClone();
    }


    /**
     * Enables the self-care feature for the subscriber by default. This method sets the
     * necessary flags or configurations to allow subscribers to manage certain aspects of
     * their account through a self-service portal or interface.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void enableSelfCareByDefault()
    {
        model.enableSelfCareByDefault();
    }


    /**
     * Fetches a list of inventory items that have been allocated for use. Allocation
     * typically means that the inventory is reserved for a specific purpose or customer
     * and is not available for general use until it is released or de-allocated.
     *
     * @return A list of InventoryRepository objects representing the allocated
     *         inventories. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchAllocatedInventories()
    {
        return model.fetchAllocatedInventories();
    }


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
    @Override
    public java.util.List<BankInstances> fetchAllWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchAllWalletBanks();
    }


    /**
     * Retrieves the current balance of the subscriber's account. This method is typically
     * called to display the balance to the subscriber or for internal account management
     * processes.
     *
     * @return The current balance of the account.
     * @throws PortalException If there are issues retrieving the account information.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public double fetchBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchBalance();
    }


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
    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy fetchBillingPolicy()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchBillingPolicy();
    }


    /**
     * Retrieves a list of inventory items that are currently marked as blocked in the
     * system. Blocked inventories are those that are not available for allocation or use,
     * typically due to administrative actions or system constraints.
     *
     * @return A list of InventoryRepository objects representing the blocked
     *         inventories. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchBlockedInventories()
    {
        return model.fetchBlockedInventories();
    }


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
    @Override
    public java.util.List<SubscriberDetail> fetchChildSubscribersDetails() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchChildSubscribersDetails();
    }


    /**
     * Retrieves a list of child subscribers linked to the current subscriber account.
     * This method is used to obtain all the child accounts in a hierarchical subscriber
     * structure.
     *
     * @return A List of Subscriber objects representing the child subscribers, or an
     *         empty list if there are no child subscribers. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Subscriber> fetchChlidSubscribers()
    {
        return model.fetchChlidSubscribers();
    }


    /**
     * Calculates and retrieves the number of days until the user's account expires as a
     * string. The method determines the difference between the current date and the
     * account expiration date.
     *
     * @return The number of days to expiration as a String, or a message indicating
     *         'never' if the account does not expire. @AIGeneratedComment.
     */
    @Override
    public String fetchDaysToExpire()
    {
        return model.fetchDaysToExpire();
    }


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
    @Override
    public long fetchFreezeAccountPolicyIndex()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchFreezeAccountPolicyIndex();
    }


    /**
     * Retrieves the parent subscriber associated with the current subscriber account.
     * This method is used in hierarchical subscriber models where accounts may have
     * parent-child relationships.
     *
     * @return The parent Subscriber object, or null if there is no parent subscriber.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public Subscriber fetchParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchParentSubscriber();
    }


    /**
     * Retrieves the subscriber's current plan details. This method fetches the Plan
     * object associated with the subscriber, detailing the services and costs.
     *
     * @return The Plan object representing the subscriber's current plan.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.pc.model.Plan fetchPlan()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchPlan();
    }


    /**
     * Fetches the detailed information of the subscriber. This method retrieves a
     * SubscriberDetail object containing personal and subscription information.
     *
     * @return An instance of SubscriberDetail with the subscriber's details.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public SubscriberDetail fetchSubscriberDetail()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchSubscriberDetail();
    }


    /**
     * Calculates the total balance of an account by summing the account balance and the
     * maximum allowed debt. This method is useful for credit checks and account summaries
     * where the total potential balance is required.
     *
     * @return The total balance including the maximum debt that can be incurred.
     * @throws PortalException If there are issues retrieving the account information.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public double fetchTotalBalanceWithMaxDebt()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchTotalBalanceWithMaxDebt();
    }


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
    @Override
    public float fetchWalletBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchWalletBalance();
    }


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
    @Override
    public java.util.List<BankInstances> fetchWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchWalletBanks();
    }


    /**
     * Temporarily suspends all services for a subscriber without terminating the account.
     * This method is typically used in situations where an account may be in delinquency
     * or under investigation.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void freezeSubscriber()
    {
        model.freezeSubscriber();
    }


    /**
     * Returns the account status of this subscriber.
     *
     * @return the account status of this subscriber
     */
    @Override
    public int getAccountStatus()
    {
        return model.getAccountStatus();
    }


    /**
     * Returns the account status date of this subscriber.
     *
     * @return the account status date of this subscriber
     */
    @Override
    public Date getAccountStatusDate()
    {
        return model.getAccountStatusDate();
    }


    /**
     * Obtains the date associated with the current status of an account, formatted as a
     * string. This could represent dates such as account creation, last status change, or
     * other significant events.
     *
     * @return The account status date as a formatted string. @AIGeneratedComment.
     */
    @Override
    public String getAccountStatusDateString()
    {
        return model.getAccountStatusDateString();
    }


    /**
     * Retrieves the duration for which the subscriber has been on the network. The age is
     * calculated from the activation date to the current date.
     *
     * @return A string representing the age of the subscriber on the
     *         network. @AIGeneratedComment.
     */
    @Override
    public String getAgeOnNetwork()
    {
        return model.getAgeOnNetwork();
    }


    /**
     * Retrieves a list of all subscriber objects that are children of the current
     * subscriber in the hierarchy. This method is used to perform operations that require
     * knowledge of the entire subscriber family, such as billing or usage summaries.
     *
     * @return A list of Subscriber objects representing all children in the
     *         hierarchy. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Subscriber> getAllChildrenInHierarchy()
    {
        return model.getAllChildrenInHierarchy();
    }


    /**
     * Returns the auto top associated service option of this subscriber.
     *
     * @return the auto top associated service option of this subscriber
     */
    @Override
    public String getAutoTopAssociatedServiceOption()
    {
        return model.getAutoTopAssociatedServiceOption();
    }


    /**
     * Returns the auto topup of this subscriber.
     *
     * @return the auto topup of this subscriber
     */
    @Override
    public int getAutoTopup()
    {
        return model.getAutoTopup();
    }


    /**
     * Obtains the frequency at which the auto top-up is scheduled to occur for the
     * account. The method throws a SystemException if there is an issue accessing the
     * system configuration or the account details.
     *
     * @return The auto top-up frequency as a string.
     * @throws SystemException If there is a system access error. @AIGeneratedComment.
     */
    @Override
    public String getAutoTopupFrequency() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.getAutoTopupFrequency();
    }


    /**
     * Retrieves the period associated with the auto top-up frequency for the account.
     * This method is used to determine the time period (e.g., days, weeks, months) for
     * auto top-up events. The method throws a SystemException if there is a problem
     * accessing the system configuration.
     *
     * @return The auto top-up frequency period as a string.
     * @throws SystemException If there is a system access error. @AIGeneratedComment.
     */
    @Override
    public String getAutoTopupFrequencyPeriod() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.getAutoTopupFrequencyPeriod();
    }


    /**
     * Retrieves the name of the event or condition that triggers the auto top-up for the
     * account. This method is essential for understanding the auto top-up mechanism and
     * for configuring or troubleshooting auto top-up issues. It throws a SystemException
     * if the configuration cannot be accessed.
     *
     * @return The name of the auto top-up trigger event as a string.
     * @throws SystemException If there is a system access error. @AIGeneratedComment.
     */
    @Override
    public String getAutoTopupOnName() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.getAutoTopupOnName();
    }


    /**
     * Returns the balance trigger thresholds dn of this subscriber.
     *
     * @return the balance trigger thresholds dn of this subscriber
     */
    @Override
    public String getBalanceTriggerThresholdsDn()
    {
        return model.getBalanceTriggerThresholdsDn();
    }


    /**
     * Returns the barring status of this subscriber.
     *
     * @return the barring status of this subscriber
     */
    @Override
    public int getBarringStatus()
    {
        return model.getBarringStatus();
    }


    /**
     * Returns the billing cycle of this subscriber.
     *
     * @return the billing cycle of this subscriber
     */
    @Override
    public int getBillingCycle()
    {
        return model.getBillingCycle();
    }


    /**
     * Returns the billing policy index of this subscriber.
     *
     * @return the billing policy index of this subscriber
     */
    @Override
    public long getBillingPolicyIndex()
    {
        return model.getBillingPolicyIndex();
    }


    /**
     * Retrieves an array of identifiers for child subscribers associated with a parent
     * subscriber. This method is useful for operations that need to address all lines or
     * accounts under a primary account holder.
     *
     * @return An array of strings representing the identifiers of child
     *         subscribers. @AIGeneratedComment.
     */
    @Override
    public String[] getChildSubscribersForParentSubscriber()
    {
        return model.getChildSubscribersForParentSubscriber();
    }


    /**
     * Returns the company ID of this subscriber.
     *
     * @return the company ID of this subscriber
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contract index of this subscriber.
     *
     * @return the contract index of this subscriber
     */
    @Override
    public long getContractIndex()
    {
        return model.getContractIndex();
    }


    /**
     * Returns the custom date1 of this subscriber.
     *
     * @return the custom date1 of this subscriber
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this subscriber.
     *
     * @return the custom date2 of this subscriber
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom field1 of this subscriber.
     *
     * @return the custom field1 of this subscriber
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field10 of this subscriber.
     *
     * @return the custom field10 of this subscriber
     */
    @Override
    public String getCustomField10()
    {
        return model.getCustomField10();
    }


    /**
     * Returns the custom field2 of this subscriber.
     *
     * @return the custom field2 of this subscriber
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this subscriber.
     *
     * @return the custom field3 of this subscriber
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this subscriber.
     *
     * @return the custom field4 of this subscriber
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this subscriber.
     *
     * @return the custom field5 of this subscriber
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom field6 of this subscriber.
     *
     * @return the custom field6 of this subscriber
     */
    @Override
    public String getCustomField6()
    {
        return model.getCustomField6();
    }


    /**
     * Returns the custom field7 of this subscriber.
     *
     * @return the custom field7 of this subscriber
     */
    @Override
    public String getCustomField7()
    {
        return model.getCustomField7();
    }


    /**
     * Returns the custom field8 of this subscriber.
     *
     * @return the custom field8 of this subscriber
     */
    @Override
    public String getCustomField8()
    {
        return model.getCustomField8();
    }


    /**
     * Returns the custom field9 of this subscriber.
     *
     * @return the custom field9 of this subscriber
     */
    @Override
    public String getCustomField9()
    {
        return model.getCustomField9();
    }


    /**
     * Returns the custom num field1 of this subscriber.
     *
     * @return the custom num field1 of this subscriber
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this subscriber.
     *
     * @return the custom num field2 of this subscriber
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this subscriber.
     *
     * @return the custom num field3 of this subscriber
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this subscriber.
     *
     * @return the custom num field4 of this subscriber
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this subscriber.
     *
     * @return the custom num field5 of this subscriber
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the deposit paid of this subscriber.
     *
     * @return the deposit paid of this subscriber
     */
    @Override
    public double getDepositPaid()
    {
        return model.getDepositPaid();
    }


    /**
     * Returns the device token of this subscriber.
     *
     * @return the device token of this subscriber
     */
    @Override
    public String getDeviceToken()
    {
        return model.getDeviceToken();
    }


    /**
     * Returns the discount policy index of this subscriber.
     *
     * @return the discount policy index of this subscriber
     */
    @Override
    public String getDiscountPolicyIndex()
    {
        return model.getDiscountPolicyIndex();
    }


    /**
     * Returns the dunning action status of this subscriber.
     *
     * @return the dunning action status of this subscriber
     */
    @Override
    public int getDunningActionStatus()
    {
        return model.getDunningActionStatus();
    }


    /**
     * Returns the enable self care of this subscriber.
     *
     * @return the enable self care of this subscriber
     */
    @Override
    public Boolean getEnableSelfCare()
    {
        return model.getEnableSelfCare();
    }


    /**
     * Returns the encrypted password of this subscriber.
     *
     * @return the encrypted password of this subscriber
     */
    @Override
    public String getEncryptedPassword()
    {
        return model.getEncryptedPassword();
    }


    /**
     * Returns the expiry date of this subscriber.
     *
     * @return the expiry date of this subscriber
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Gets the expiration date of a service or subscription as a string. This method is
     * typically used to display the date when a service or subscription is due to expire.
     *
     * @return The expiry date as a formatted string. @AIGeneratedComment.
     */
    @Override
    public String getExpiryDateString()
    {
        return model.getExpiryDateString();
    }


    /**
     * Returns the first activation date of this subscriber.
     *
     * @return the first activation date of this subscriber
     */
    @Override
    public Date getFirstActivationDate()
    {
        return model.getFirstActivationDate();
    }


    /**
     * Returns the first logon of this subscriber.
     *
     * @return the first logon of this subscriber
     */
    @Override
    public Date getFirstLogon()
    {
        return model.getFirstLogon();
    }


    /**
     * Obtains a string representation of the timestamp when the user first logged on. The
     * method converts the timestamp to a readable date and time format.
     *
     * @return The formatted first logon date and time as a String, or an empty string if
     *         not available. @AIGeneratedComment.
     */
    @Override
    public String getFirstLogonString()
    {
        return model.getFirstLogonString();
    }


    /**
     * Returns the force change password of this subscriber.
     *
     * @return the force change password of this subscriber
     */
    @Override
    public boolean getForceChangePassword()
    {
        return model.getForceChangePassword();
    }


    /**
     * Returns the frequency of this subscriber.
     *
     * @return the frequency of this subscriber
     */
    @Override
    public int getFrequency()
    {
        return model.getFrequency();
    }


    /**
     * Returns the frequency period of this subscriber.
     *
     * @return the frequency period of this subscriber
     */
    @Override
    public int getFrequencyPeriod()
    {
        return model.getFrequencyPeriod();
    }


    /**
     * Returns the grace period days of this subscriber.
     *
     * @return the grace period days of this subscriber
     */
    @Override
    public int getGracePeriodDays()
    {
        return model.getGracePeriodDays();
    }


    /**
     * Returns the grace period expiration of this subscriber.
     *
     * @return the grace period expiration of this subscriber
     */
    @Override
    public Date getGracePeriodExpiration()
    {
        return model.getGracePeriodExpiration();
    }


    /**
     * Retrieves the expiration date of the grace period for an account or service as a
     * string. The grace period is the time allowed for certain conditions to be met
     * before consequences apply.
     *
     * @return A string representing the expiration date of the grace
     *         period. @AIGeneratedComment.
     */
    @Override
    public String getGracePeriodExpirationString()
    {
        return model.getGracePeriodExpirationString();
    }


    /**
     * Returns the hot line status of this subscriber.
     *
     * @return the hot line status of this subscriber
     */
    @Override
    public int getHotLineStatus()
    {
        return model.getHotLineStatus();
    }


    /**
     * Retrieves the text representation of the subscriber's hotline status. Hotline
     * status indicates special conditions or restrictions on the subscriber's account.
     *
     * @return A string describing the hotline status, or null if no status is set.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public String getHotlineStatusText()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getHotlineStatusText();
    }


    /**
     * Returns the is affiliate of this subscriber.
     *
     * @return the is affiliate of this subscriber
     */
    @Override
    public boolean getIsAffiliate()
    {
        return model.getIsAffiliate();
    }


    /**
     * Indicates whether the subscriber's account is prepaid. Prepaid accounts are
     * typically charged before services are used, as opposed to postpaid accounts which
     * are billed after use.
     *
     * @return true if the account is prepaid, false if it is postpaid.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean getIsPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getIsPrepaid();
    }


    /**
     * Determines if the subscriber's billing cycle is based on the anniversary date.
     * Billing on the anniversary date means charges are applied on the same day of the
     * month as the activation date.
     *
     * @return true if billing occurs on the anniversary date, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean getIsSubscriberBillingOnAnniversary()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getIsSubscriberBillingOnAnniversary();
    }


    /**
     * Returns the itemized bill of this subscriber.
     *
     * @return the itemized bill of this subscriber
     */
    @Override
    public boolean getItemizedBill()
    {
        return model.getItemizedBill();
    }


    /**
     * Returns the last login time of this subscriber.
     *
     * @return the last login time of this subscriber
     */
    @Override
    public Date getLastLoginTime()
    {
        return model.getLastLoginTime();
    }


    /**
     * Returns the last modify of this subscriber.
     *
     * @return the last modify of this subscriber
     */
    @Override
    public Date getLastModify()
    {
        return model.getLastModify();
    }


    /**
     * Retrieves a string representation of the last modification timestamp of the user's
     * account. This method formats the timestamp into a human-readable date and time
     * string.
     *
     * @return The formatted last modification date and time as a
     *         String. @AIGeneratedComment.
     */
    @Override
    public String getLastModifyString()
    {
        return model.getLastModifyString();
    }


    /**
     * Returns the location of this subscriber.
     *
     * @return the location of this subscriber
     */
    @Override
    public String getLocation()
    {
        return model.getLocation();
    }


    /**
     * Returns the lockout of this subscriber.
     *
     * @return the lockout of this subscriber
     */
    @Override
    public boolean getLockout()
    {
        return model.getLockout();
    }


    /**
     * Returns the lockout count of this subscriber.
     *
     * @return the lockout count of this subscriber
     */
    @Override
    public int getLockoutCount()
    {
        return model.getLockoutCount();
    }


    /**
     * Returns the lock out reason of this subscriber.
     *
     * @return the lock out reason of this subscriber
     */
    @Override
    public String getLockOutReason()
    {
        return model.getLockOutReason();
    }


    /**
     * Returns the lockout time of this subscriber.
     *
     * @return the lockout time of this subscriber
     */
    @Override
    public Date getLockoutTime()
    {
        return model.getLockoutTime();
    }


    /**
     * Fetches a string representation of the time when the user account was locked out.
     * This method provides a human-readable format of the lockout timestamp.
     *
     * @return A String representing the lockout time, or an empty string if the account
     *         is not locked out. @AIGeneratedComment.
     */
    @Override
    public String getLockOutTimeString()
    {
        return model.getLockOutTimeString();
    }


    /**
     * Returns the mautic ID of this subscriber.
     *
     * @return the mautic ID of this subscriber
     */
    @Override
    public Long getMauticId()
    {
        return model.getMauticId();
    }


    /**
     * Returns the max debt of this subscriber.
     *
     * @return the max debt of this subscriber
     */
    @Override
    public long getMaxDebt()
    {
        return model.getMaxDebt();
    }


    /**
     * Gets the maximum debt amount as a formatted string, suitable for display or
     * reporting. This method is typically used to represent monetary values in a
     * user-friendly format.
     *
     * @return A string representing the formatted maximum debt. @AIGeneratedComment.
     */
    @Override
    public String getMaxDebtString()
    {
        return model.getMaxDebtString();
    }


    /**
     * Retrieves the maximum allowed debt as a long value, representing the highest debt
     * amount a user can incur before actions are taken (e.g., service suspension).
     *
     * @return The maximum payment debt as a long value. @AIGeneratedComment.
     */
    @Override
    public long getMaxPaymentDebt()
    {
        return model.getMaxPaymentDebt();
    }


    /**
     * Provides a string representation of the maximum payment debt allowed. This is
     * useful for displaying the value in user interfaces or reports where a formatted
     * string is required.
     *
     * @return A string representing the maximum payment debt in a user-friendly
     *         format. @AIGeneratedComment.
     */
    @Override
    public String getMaxPaymentDebtString()
    {
        return model.getMaxPaymentDebtString();
    }


    /**
     * Returns the next upcoming topup date of this subscriber.
     *
     * @return the next upcoming topup date of this subscriber
     */
    @Override
    public Date getNextUpcomingTopupDate()
    {
        return model.getNextUpcomingTopupDate();
    }


    /**
     * Returns the old plan index of this subscriber.
     *
     * @return the old plan index of this subscriber
     */
    @Override
    public long getOldPlanIndex()
    {
        return model.getOldPlanIndex();
    }


    /**
     * Retrieves the encrypted password of the subscriber. This method is used when the
     * system requires the encrypted form of the subscriber's password, such as for
     * verification or during a password change process.
     *
     * @return The encrypted password of the subscriber. @AIGeneratedComment.
     */
    @Override
    public String getPassword()
    {
        return model.getPassword();
    }


    /**
     * Returns the password encryption method of this subscriber.
     *
     * @return the password encryption method of this subscriber
     */
    @Override
    public int getPasswordEncryptionMethod()
    {
        return model.getPasswordEncryptionMethod();
    }


    /**
     * Fetches the expiry date of the user's password in a string format. This method is
     * typically used for informing users when their password will expire and prompt them
     * to change it in a timely manner.
     *
     * @return A string representing the password expiry date, or null if not set or
     *         applicable. @AIGeneratedComment.
     */
    @Override
    public String getPasswordExpiry()
    {
        return model.getPasswordExpiry();
    }


    /**
     * Obtains the payment due date for the subscriber's current billing cycle. This
     * method calculates the due date based on the subscriber's billing cycle and payment
     * terms.
     *
     * @return The Date object representing the payment due date. @AIGeneratedComment.
     */
    @Override
    public Date getPaymentDueDate()
    {
        return model.getPaymentDueDate();
    }


    /**
     * Returns the payment type of this subscriber.
     *
     * @return the payment type of this subscriber
     */
    @Override
    public int getPaymentType()
    {
        return model.getPaymentType();
    }


    /**
     * Returns the pin of this subscriber.
     *
     * @return the pin of this subscriber
     */
    @Override
    public String getPin()
    {
        return model.getPin();
    }


    /**
     * Returns the p index of this subscriber.
     *
     * @return the p index of this subscriber
     */
    @Override
    public long getPIndex()
    {
        return model.getPIndex();
    }


    /**
     * Retrieves the expiry date of the user's PIN in a string format. The method queries
     * the system for the specific user's PIN expiry setting and formats it for display or
     * further processing.
     *
     * @return A string representing the PIN expiry date, or null if not set or
     *         applicable. @AIGeneratedComment.
     */
    @Override
    public String getPinExpiry()
    {
        return model.getPinExpiry();
    }


    /**
     * Returns the primary key of this subscriber.
     *
     * @return the primary key of this subscriber
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Retrieves the index of the product associated with the subscriber. The product
     * index is typically used to identify the product in various operations and
     * calculations related to the subscriber's services.
     *
     * @return The index of the product as a long value. @AIGeneratedComment.
     */
    @Override
    public long getProductIndex()
    {
        return model.getProductIndex();
    }


    /**
     * Retrieves the name of the product associated with this instance. This method is
     * often used to display product information in user interfaces or reports.
     *
     * @return The name of the product. @AIGeneratedComment.
     */
    @Override
    public String getProductName()
    {
        return model.getProductName();
    }


    /**
     * Returns the prorate coefficient of this subscriber.
     *
     * @return the prorate coefficient of this subscriber
     */
    @Override
    public double getProrateCoefficient()
    {
        return model.getProrateCoefficient();
    }


    /**
     * Returns the purchase contract date of this subscriber.
     *
     * @return the purchase contract date of this subscriber
     */
    @Override
    public Date getPurchaseContractDate()
    {
        return model.getPurchaseContractDate();
    }


    /**
     * Returns the push notification token of this subscriber.
     *
     * @return the push notification token of this subscriber
     */
    @Override
    public String getPushNotificationToken()
    {
        return model.getPushNotificationToken();
    }


    /**
     * Returns the rating tokens of this subscriber.
     *
     * @return the rating tokens of this subscriber
     */
    @Override
    public String getRatingTokens()
    {
        return model.getRatingTokens();
    }


    /**
     * Returns the referral bonus notification of this subscriber.
     *
     * @return the referral bonus notification of this subscriber
     */
    @Override
    public int getReferralBonusNotification()
    {
        return model.getReferralBonusNotification();
    }


    /**
     * Returns the referral count of this subscriber.
     *
     * @return the referral count of this subscriber
     */
    @Override
    public Integer getReferralCount()
    {
        return model.getReferralCount();
    }


    /**
     * Returns the referral discount processed of this subscriber.
     *
     * @return the referral discount processed of this subscriber
     */
    @Override
    public int getReferralDiscountProcessed()
    {
        return model.getReferralDiscountProcessed();
    }


    /**
     * Returns the referred by user index of this subscriber.
     *
     * @return the referred by user index of this subscriber
     */
    @Override
    public Integer getReferredByUserIndex()
    {
        return model.getReferredByUserIndex();
    }


    /**
     * Returns the start date of this subscriber.
     *
     * @return the start date of this subscriber
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Retrieves a string representation of the start date of a service or subscription.
     * The format of the date is typically defined by the system's locale or a predefined
     * standard.
     *
     * @return A formatted string representing the start date. @AIGeneratedComment.
     */
    @Override
    public String getStartDateString()
    {
        return model.getStartDateString();
    }


    /**
     * Retrieves the state of the subscriber. This method is a simple accessor for
     * obtaining the state of the subscriber, and it may be used in various parts of the
     * application where the subscriber's current state is required.
     *
     * @return The SubscriberState representing the current state of the
     *         subscriber. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.enums.SubscriberState getState()
    {
        return model.getState();
    }


    /**
     * Returns the subscriber ID of this subscriber.
     *
     * @return the subscriber ID of this subscriber
     */
    @Override
    public String getSubscriberId()
    {
        return model.getSubscriberId();
    }


    /**
     * Returns the subscriber index of this subscriber.
     *
     * @return the subscriber index of this subscriber
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns the suspend date of this subscriber.
     *
     * @return the suspend date of this subscriber
     */
    @Override
    public Date getSuspendDate()
    {
        return model.getSuspendDate();
    }


    /**
     * Fetches the suspension date of an account or service as a formatted string. This
     * date indicates when the account was or will be suspended and is formatted for
     * display purposes.
     *
     * @return A string representing the suspension date. @AIGeneratedComment.
     */
    @Override
    public String getSuspendDateString()
    {
        return model.getSuspendDateString();
    }


    /**
     * Returns the suspension end of this subscriber.
     *
     * @return the suspension end of this subscriber
     */
    @Override
    public Date getSuspensionEnd()
    {
        return model.getSuspensionEnd();
    }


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
    @Override
    public com.alepo.se.crm.subscriber.enums.SubscriberType getType()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getType();
    }


    /**
     * Returns the user active of this subscriber.
     *
     * @return the user active of this subscriber
     */
    @Override
    public boolean getUserActive()
    {
        return model.getUserActive();
    }


    /**
     * Returns the user payment balance of this subscriber.
     *
     * @return the user payment balance of this subscriber
     */
    @Override
    public double getUserPaymentBalance()
    {
        return model.getUserPaymentBalance();
    }


    /**
     * Returns the usertokens of this subscriber.
     *
     * @return the usertokens of this subscriber
     */
    @Override
    public String getUsertokens()
    {
        return model.getUsertokens();
    }


    /**
     * Retrieves the current set of tokens associated with the user. This method is used
     * to get the user's token set, which may be used for validating access, making
     * transactions, or other token-based operations.
     *
     * @return The set of tokens currently associated with the user. @AIGeneratedComment.
     */
    @Override
    public java.util.Set<String> getUserTokenSet()
    {
        return model.getUserTokenSet();
    }


    /**
     * Retrieves the total balance of a user's account as a string. This method formats
     * the balance for display purposes, making it readable and properly formatted for the
     * user.
     *
     * @return A string representation of the user's total account
     *         balance. @AIGeneratedComment.
     */
    @Override
    public String getUserTotalBalanceString()
    {
        return model.getUserTotalBalanceString();
    }


    @Override
    public boolean hasEsim()
    {
        return model.hasEsim();
    }


    /**
     * Determines if the subscriber has an active freeze policy. A freeze policy can
     * restrict certain operations when conditions are met.
     *
     * @return true if a freeze policy is present and active, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean hasFreezePolicy() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.hasFreezePolicy();
    }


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
    @Override
    public boolean isAffilaiteSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isAffilaiteSubscriber();
    }


    /**
     * Returns <code>true</code> if this subscriber is force change password.
     *
     * @return <code>true</code> if this subscriber is force change password;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isForceChangePassword()
    {
        return model.isForceChangePassword();
    }


    /**
     * Returns <code>true</code> if this subscriber is is affiliate.
     *
     * @return <code>true</code> if this subscriber is is affiliate; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isIsAffiliate()
    {
        return model.isIsAffiliate();
    }


    /**
     * Returns <code>true</code> if this subscriber is itemized bill.
     *
     * @return <code>true</code> if this subscriber is itemized bill; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isItemizedBill()
    {
        return model.isItemizedBill();
    }


    /**
     * Returns <code>true</code> if this subscriber is lockout.
     *
     * @return <code>true</code> if this subscriber is lockout; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isLockout()
    {
        return model.isLockout();
    }


    /**
     * Checks if the current subscriber is marked as a parent subscriber. Parent
     * subscribers may have special roles or permissions within the system.
     *
     * @return true if the subscriber is a parent subscriber, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean isParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isParentSubscriber();
    }


    /**
     * Determines whether the subscriber's account is on a prepaid billing arrangement.
     * This method checks the billing type associated with the subscriber and returns a
     * boolean.
     *
     * @return true if the account is prepaid, false otherwise.
     * @throws PortalException If there is an issue within the portal framework.
     * @throws SystemException If there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public boolean isPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isPrepaid();
    }


    /**
     * Checks if the subscriber is set to be billed on the anniversary of their account
     * activation. This method is used to ensure billing cycles align with the
     * subscriber's start date.
     *
     * @return true if the subscriber is billed on their anniversary, false otherwise.
     * @throws PortalException if a portal-related error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public boolean isSubscriberBillingOnAnniversary()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isSubscriberBillingOnAnniversary();
    }


    /**
     * Returns <code>true</code> if this subscriber is user active.
     *
     * @return <code>true</code> if this subscriber is user active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isUserActive()
    {
        return model.isUserActive();
    }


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
    @Override
    public boolean matches(String plainPassword)
    {
        return model.matches(plainPassword);
    }


    @Override
    public void persist()
    {
        model.persist();
    }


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
    @Override
    public void planBasedBarredUnbarred()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.planBasedBarredUnbarred();
    }


    /**
     * Removes duplicate tokens from a given string of tokens. This method ensures that
     * the token string has unique tokens by eliminating any repetitions.
     *
     * @param s The string containing tokens that may have duplicates.
     * @return A string with duplicate tokens removed. @AIGeneratedComment.
     */
    @Override
    public String removeDuplicateToken(String s)
    {
        return model.removeDuplicateToken(s);
    }


    /**
     * Removes a set of tokens from the user's current token set. This method is typically
     * used to revoke or subtract tokens from a user's token balance.
     *
     * @param set The set of tokens to be removed from the user's token
     *            set. @AIGeneratedComment.
     */
    @Override
    public void removeUserTokens(java.util.Set<String> set)
    {
        model.removeUserTokens(set);
    }


    /**
     * Sets the account status of this subscriber.
     *
     * @param accountStatus the account status of this subscriber
     */
    @Override
    public void setAccountStatus(int accountStatus)
    {
        model.setAccountStatus(accountStatus);
    }


    /**
     * Sets the account status date of this subscriber.
     *
     * @param accountStatusDate the account status date of this subscriber
     */
    @Override
    public void setAccountStatusDate(Date accountStatusDate)
    {
        model.setAccountStatusDate(accountStatusDate);
    }


    /**
     * Sets the auto top associated service option of this subscriber.
     *
     * @param AutoTopAssociatedServiceOption the auto top associated service option of
     *            this subscriber
     */
    @Override
    public void setAutoTopAssociatedServiceOption(String AutoTopAssociatedServiceOption)
    {
        model.setAutoTopAssociatedServiceOption(AutoTopAssociatedServiceOption);
    }


    /**
     * Sets the auto topup of this subscriber.
     *
     * @param AutoTopup the auto topup of this subscriber
     */
    @Override
    public void setAutoTopup(int AutoTopup)
    {
        model.setAutoTopup(AutoTopup);
    }


    /**
     * Sets the balance trigger thresholds dn of this subscriber.
     *
     * @param balanceTriggerThresholdsDn the balance trigger thresholds dn of this
     *            subscriber
     */
    @Override
    public void setBalanceTriggerThresholdsDn(String balanceTriggerThresholdsDn)
    {
        model.setBalanceTriggerThresholdsDn(balanceTriggerThresholdsDn);
    }


    /**
     * Sets the barring status of this subscriber.
     *
     * @param barringStatus the barring status of this subscriber
     */
    @Override
    public void setBarringStatus(int barringStatus)
    {
        model.setBarringStatus(barringStatus);
    }


    /**
     * Sets the billing cycle of this subscriber.
     *
     * @param billingCycle the billing cycle of this subscriber
     */
    @Override
    public void setBillingCycle(int billingCycle)
    {
        model.setBillingCycle(billingCycle);
    }


    /**
     * Sets the billing policy index of this subscriber.
     *
     * @param billingPolicyIndex the billing policy index of this subscriber
     */
    @Override
    public void setBillingPolicyIndex(long billingPolicyIndex)
    {
        model.setBillingPolicyIndex(billingPolicyIndex);
    }


    /**
     * Sets the company ID of this subscriber.
     *
     * @param companyId the company ID of this subscriber
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contract index of this subscriber.
     *
     * @param contractIndex the contract index of this subscriber
     */
    @Override
    public void setContractIndex(long contractIndex)
    {
        model.setContractIndex(contractIndex);
    }


    /**
     * Sets the custom date1 of this subscriber.
     *
     * @param CustomDate1 the custom date1 of this subscriber
     */
    @Override
    public void setCustomDate1(Date CustomDate1)
    {
        model.setCustomDate1(CustomDate1);
    }


    /**
     * Sets the custom date2 of this subscriber.
     *
     * @param CustomDate2 the custom date2 of this subscriber
     */
    @Override
    public void setCustomDate2(Date CustomDate2)
    {
        model.setCustomDate2(CustomDate2);
    }


    /**
     * Sets the custom field1 of this subscriber.
     *
     * @param customField1 the custom field1 of this subscriber
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field10 of this subscriber.
     *
     * @param customField10 the custom field10 of this subscriber
     */
    @Override
    public void setCustomField10(String customField10)
    {
        model.setCustomField10(customField10);
    }


    /**
     * Sets the custom field2 of this subscriber.
     *
     * @param customField2 the custom field2 of this subscriber
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this subscriber.
     *
     * @param customField3 the custom field3 of this subscriber
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this subscriber.
     *
     * @param customField4 the custom field4 of this subscriber
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this subscriber.
     *
     * @param customField5 the custom field5 of this subscriber
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom field6 of this subscriber.
     *
     * @param customField6 the custom field6 of this subscriber
     */
    @Override
    public void setCustomField6(String customField6)
    {
        model.setCustomField6(customField6);
    }


    /**
     * Sets the custom field7 of this subscriber.
     *
     * @param customField7 the custom field7 of this subscriber
     */
    @Override
    public void setCustomField7(String customField7)
    {
        model.setCustomField7(customField7);
    }


    /**
     * Sets the custom field8 of this subscriber.
     *
     * @param customField8 the custom field8 of this subscriber
     */
    @Override
    public void setCustomField8(String customField8)
    {
        model.setCustomField8(customField8);
    }


    /**
     * Sets the custom field9 of this subscriber.
     *
     * @param customField9 the custom field9 of this subscriber
     */
    @Override
    public void setCustomField9(String customField9)
    {
        model.setCustomField9(customField9);
    }


    /**
     * Sets the custom num field1 of this subscriber.
     *
     * @param customNumField1 the custom num field1 of this subscriber
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this subscriber.
     *
     * @param customNumField2 the custom num field2 of this subscriber
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this subscriber.
     *
     * @param customNumField3 the custom num field3 of this subscriber
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this subscriber.
     *
     * @param customNumField4 the custom num field4 of this subscriber
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this subscriber.
     *
     * @param customNumField5 the custom num field5 of this subscriber
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the deposit paid of this subscriber.
     *
     * @param depositPaid the deposit paid of this subscriber
     */
    @Override
    public void setDepositPaid(double depositPaid)
    {
        model.setDepositPaid(depositPaid);
    }


    /**
     * Sets the device token of this subscriber.
     *
     * @param deviceToken the device token of this subscriber
     */
    @Override
    public void setDeviceToken(String deviceToken)
    {
        model.setDeviceToken(deviceToken);
    }


    /**
     * Sets the discount policy index of this subscriber.
     *
     * @param discountPolicyIndex the discount policy index of this subscriber
     */
    @Override
    public void setDiscountPolicyIndex(String discountPolicyIndex)
    {
        model.setDiscountPolicyIndex(discountPolicyIndex);
    }


    /**
     * Sets the dunning action status of this subscriber.
     *
     * @param dunningActionStatus the dunning action status of this subscriber
     */
    @Override
    public void setDunningActionStatus(int dunningActionStatus)
    {
        model.setDunningActionStatus(dunningActionStatus);
    }


    /**
     * Sets the enable self care of this subscriber.
     *
     * @param enableSelfCare the enable self care of this subscriber
     */
    @Override
    public void setEnableSelfCare(Boolean enableSelfCare)
    {
        model.setEnableSelfCare(enableSelfCare);
    }


    /**
     * Sets the encrypted password of this subscriber.
     *
     * @param encryptedPassword the encrypted password of this subscriber
     */
    @Override
    public void setEncryptedPassword(String encryptedPassword)
    {
        model.setEncryptedPassword(encryptedPassword);
    }


    /**
     * Sets the expiry date of this subscriber.
     *
     * @param expiryDate the expiry date of this subscriber
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets the first activation date of this subscriber.
     *
     * @param firstActivationDate the first activation date of this subscriber
     */
    @Override
    public void setFirstActivationDate(Date firstActivationDate)
    {
        model.setFirstActivationDate(firstActivationDate);
    }


    /**
     * Sets the first logon of this subscriber.
     *
     * @param firstLogon the first logon of this subscriber
     */
    @Override
    public void setFirstLogon(Date firstLogon)
    {
        model.setFirstLogon(firstLogon);
    }


    /**
     * Sets whether this subscriber is force change password.
     *
     * @param forceChangePassword the force change password of this subscriber
     */
    @Override
    public void setForceChangePassword(boolean forceChangePassword)
    {
        model.setForceChangePassword(forceChangePassword);
    }


    /**
     * Sets the frequency of this subscriber.
     *
     * @param frequency the frequency of this subscriber
     */
    @Override
    public void setFrequency(int frequency)
    {
        model.setFrequency(frequency);
    }


    /**
     * Sets the frequency period of this subscriber.
     *
     * @param frequencyPeriod the frequency period of this subscriber
     */
    @Override
    public void setFrequencyPeriod(int frequencyPeriod)
    {
        model.setFrequencyPeriod(frequencyPeriod);
    }


    /**
     * Sets the grace period days of this subscriber.
     *
     * @param gracePeriodDays the grace period days of this subscriber
     */
    @Override
    public void setGracePeriodDays(int gracePeriodDays)
    {
        model.setGracePeriodDays(gracePeriodDays);
    }


    /**
     * Sets the grace period expiration of this subscriber.
     *
     * @param gracePeriodExpiration the grace period expiration of this subscriber
     */
    @Override
    public void setGracePeriodExpiration(Date gracePeriodExpiration)
    {
        model.setGracePeriodExpiration(gracePeriodExpiration);
    }


    /**
     * Sets the hot line status of this subscriber.
     *
     * @param hotLineStatus the hot line status of this subscriber
     */
    @Override
    public void setHotLineStatus(int hotLineStatus)
    {
        model.setHotLineStatus(hotLineStatus);
    }


    /**
     * Sets whether this subscriber is is affiliate.
     *
     * @param isAffiliate the is affiliate of this subscriber
     */
    @Override
    public void setIsAffiliate(boolean isAffiliate)
    {
        model.setIsAffiliate(isAffiliate);
    }


    /**
     * Sets whether this subscriber is itemized bill.
     *
     * @param itemizedBill the itemized bill of this subscriber
     */
    @Override
    public void setItemizedBill(boolean itemizedBill)
    {
        model.setItemizedBill(itemizedBill);
    }


    /**
     * Sets the last login time of this subscriber.
     *
     * @param lastLoginTime the last login time of this subscriber
     */
    @Override
    public void setLastLoginTime(Date lastLoginTime)
    {
        model.setLastLoginTime(lastLoginTime);
    }


    /**
     * Sets the last modify of this subscriber.
     *
     * @param lastModify the last modify of this subscriber
     */
    @Override
    public void setLastModify(Date lastModify)
    {
        model.setLastModify(lastModify);
    }


    /**
     * Sets the location of this subscriber.
     *
     * @param location the location of this subscriber
     */
    @Override
    public void setLocation(String location)
    {
        model.setLocation(location);
    }


    /**
     * Sets whether this subscriber is lockout.
     *
     * @param lockout the lockout of this subscriber
     */
    @Override
    public void setLockout(boolean lockout)
    {
        model.setLockout(lockout);
    }


    /**
     * Sets the lockout count of this subscriber.
     *
     * @param lockoutCount the lockout count of this subscriber
     */
    @Override
    public void setLockoutCount(int lockoutCount)
    {
        model.setLockoutCount(lockoutCount);
    }


    /**
     * Sets the lock out reason of this subscriber.
     *
     * @param lockOutReason the lock out reason of this subscriber
     */
    @Override
    public void setLockOutReason(String lockOutReason)
    {
        model.setLockOutReason(lockOutReason);
    }


    /**
     * Sets the lockout time of this subscriber.
     *
     * @param lockoutTime the lockout time of this subscriber
     */
    @Override
    public void setLockoutTime(Date lockoutTime)
    {
        model.setLockoutTime(lockoutTime);
    }


    /**
     * Sets the mautic ID of this subscriber.
     *
     * @param mauticId the mautic ID of this subscriber
     */
    @Override
    public void setMauticId(Long mauticId)
    {
        model.setMauticId(mauticId);
    }


    /**
     * Sets the max debt of this subscriber.
     *
     * @param maxDebt the max debt of this subscriber
     */
    @Override
    public void setMaxDebt(long maxDebt)
    {
        model.setMaxDebt(maxDebt);
    }


    /**
     * Sets the next upcoming topup date of this subscriber.
     *
     * @param nextUpcomingTopupDate the next upcoming topup date of this subscriber
     */
    @Override
    public void setNextUpcomingTopupDate(Date nextUpcomingTopupDate)
    {
        model.setNextUpcomingTopupDate(nextUpcomingTopupDate);
    }


    /**
     * Sets the old plan index of this subscriber.
     *
     * @param oldPlanIndex the old plan index of this subscriber
     */
    @Override
    public void setOldPlanIndex(long oldPlanIndex)
    {
        model.setOldPlanIndex(oldPlanIndex);
    }


    /**
     * Sets the user's password to the specified value. The password is expected to be
     * plain text and will be hashed internally by the system for security purposes.
     *
     * @param password_ The new password to set for the user in plain
     *            text. @AIGeneratedComment.
     */
    @Override
    public void setPassword(String password_)
    {
        model.setPassword(password_);
    }


    /**
     * Sets the password encryption method of this subscriber.
     *
     * @param passwordEncryptionMethod the password encryption method of this subscriber
     */
    @Override
    public void setPasswordEncryptionMethod(int passwordEncryptionMethod)
    {
        model.setPasswordEncryptionMethod(passwordEncryptionMethod);
    }


    /**
     * Sets the payment type of this subscriber.
     *
     * @param paymentType the payment type of this subscriber
     */
    @Override
    public void setPaymentType(int paymentType)
    {
        model.setPaymentType(paymentType);
    }


    /**
     * Sets the pin of this subscriber.
     *
     * @param pin the pin of this subscriber
     */
    @Override
    public void setPin(String pin)
    {
        model.setPin(pin);
    }


    /**
     * Sets the p index of this subscriber.
     *
     * @param PIndex the p index of this subscriber
     */
    @Override
    public void setPIndex(long PIndex)
    {
        model.setPIndex(PIndex);
    }


    /**
     * Sets the primary key of this subscriber.
     *
     * @param primaryKey the primary key of this subscriber
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the prorate coefficient of this subscriber.
     *
     * @param prorateCoefficient the prorate coefficient of this subscriber
     */
    @Override
    public void setProrateCoefficient(double prorateCoefficient)
    {
        model.setProrateCoefficient(prorateCoefficient);
    }


    /**
     * Sets the purchase contract date of this subscriber.
     *
     * @param purchaseContractDate the purchase contract date of this subscriber
     */
    @Override
    public void setPurchaseContractDate(Date purchaseContractDate)
    {
        model.setPurchaseContractDate(purchaseContractDate);
    }


    /**
     * Sets the push notification token of this subscriber.
     *
     * @param pushNotificationToken the push notification token of this subscriber
     */
    @Override
    public void setPushNotificationToken(String pushNotificationToken)
    {
        model.setPushNotificationToken(pushNotificationToken);
    }


    /**
     * Sets the rating tokens of this subscriber.
     *
     * @param ratingTokens the rating tokens of this subscriber
     */
    @Override
    public void setRatingTokens(String ratingTokens)
    {
        model.setRatingTokens(ratingTokens);
    }


    /**
     * Sets the referral bonus notification of this subscriber.
     *
     * @param referralBonusNotification the referral bonus notification of this subscriber
     */
    @Override
    public void setReferralBonusNotification(int referralBonusNotification)
    {
        model.setReferralBonusNotification(referralBonusNotification);
    }


    /**
     * Sets the referral count of this subscriber.
     *
     * @param referralCount the referral count of this subscriber
     */
    @Override
    public void setReferralCount(Integer referralCount)
    {
        model.setReferralCount(referralCount);
    }


    /**
     * Sets the referral discount processed of this subscriber.
     *
     * @param referralDiscountProcessed the referral discount processed of this subscriber
     */
    @Override
    public void setReferralDiscountProcessed(int referralDiscountProcessed)
    {
        model.setReferralDiscountProcessed(referralDiscountProcessed);
    }


    /**
     * Sets the referred by user index of this subscriber.
     *
     * @param referredByUserIndex the referred by user index of this subscriber
     */
    @Override
    public void setReferredByUserIndex(Integer referredByUserIndex)
    {
        model.setReferredByUserIndex(referredByUserIndex);
    }


    /**
     * Sets the start date of this subscriber.
     *
     * @param startDate the start date of this subscriber
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the subscriber ID of this subscriber.
     *
     * @param subscriberId the subscriber ID of this subscriber
     */
    @Override
    public void setSubscriberId(String subscriberId)
    {
        model.setSubscriberId(subscriberId);
    }


    /**
     * Sets the subscriber index of this subscriber.
     *
     * @param subscriberIndex the subscriber index of this subscriber
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    /**
     * Sets the suspend date of this subscriber.
     *
     * @param suspendDate the suspend date of this subscriber
     */
    @Override
    public void setSuspendDate(Date suspendDate)
    {
        model.setSuspendDate(suspendDate);
    }


    /**
     * Sets the suspension end of this subscriber.
     *
     * @param suspensionEnd the suspension end of this subscriber
     */
    @Override
    public void setSuspensionEnd(Date suspensionEnd)
    {
        model.setSuspensionEnd(suspensionEnd);
    }


    /**
     * Sets unique rating tokens after removing any duplicates from the input string. This
     * method is used to sanitize the rating tokens by ensuring that only unique tokens
     * are set.
     *
     * @param ratingTokens The string of rating tokens that may contain
     *            duplicates. @AIGeneratedComment.
     */
    @Override
    public void setUniqueRatingToken(String ratingTokens)
    {
        model.setUniqueRatingToken(ratingTokens);
    }


    /**
     * Sets whether this subscriber is user active.
     *
     * @param userActive the user active of this subscriber
     */
    @Override
    public void setUserActive(boolean userActive)
    {
        model.setUserActive(userActive);
    }


    /**
     * Sets the user payment balance of this subscriber.
     *
     * @param userPaymentBalance the user payment balance of this subscriber
     */
    @Override
    public void setUserPaymentBalance(double userPaymentBalance)
    {
        model.setUserPaymentBalance(userPaymentBalance);
    }


    /**
     * Sets the usertokens of this subscriber.
     *
     * @param usertokens the usertokens of this subscriber
     */
    @Override
    public void setUsertokens(String usertokens)
    {
        model.setUsertokens(usertokens);
    }


    /**
     * Sets the user's token set to the provided set of tokens. This method is used to
     * initialize or update the entire token set for a user, replacing any existing
     * tokens.
     *
     * @param set The new set of tokens for the user. @AIGeneratedComment.
     */
    @Override
    public void setUserTokenSet(java.util.Set<String> set)
    {
        model.setUserTokenSet(set);
    }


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
    @Override
    public java.util.List<BankInstances> subscriberAllBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.subscriberAllBanks();
    }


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
    @Override
    public java.util.List<BankInstances> subscriberBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.subscriberBanks();
    }


    /**
     * Provides a string representation of the subscriber object. This method overrides
     * the default toString implementation to provide a meaningful string representation
     * that includes key subscriber details, which can be used for logging or debugging
     * purposes.
     *
     * @return A string representation of the subscriber object. @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return model.toString();
    }


    /**
     * Triggers a subscriber event within the system. This method allows for the signaling
     * of various subscriber-related events, such as activation or deactivation, which may
     * result in state transitions or other actions.
     *
     * @param event The SubscriberEvents enum value representing the event to trigger.
     * @throws AlepoRollBackException If the event cannot be processed and a rollback is
     *             required. @AIGeneratedComment.
     */
    @Override
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.trigger(event);
    }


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
    @Override
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event, com.alepo.stateful.context.StateFullContext context)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.trigger(event, context);
    }


    /**
     * Removes the block on a subscriber, allowing them to use services again. This method
     * should be used after a subscriber has resolved the reasons for being blocked, such
     * as bill payment.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void unblockSubscriber()
    {
        model.unblockSubscriber();
    }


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
    @Override
    public void unFreezeSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.unFreezeSubscriber();
    }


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
    @Override
    public void unsuspendSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.unsuspendSubscriber();
    }


    /**
     * Updates the payment status of the subscriber's account. This method should be
     * called after processing a payment to reflect the new status.
     *
     * @throws AlepoRollBackException if updating the payment status fails, triggering a
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public void updatePaymentStatus() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.updatePaymentStatus();
    }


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
    @Override
    public void validateAndDecreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.validateAndDecreaseReferralCount();
    }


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
    @Override
    public void validateAndIncreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.validateAndIncreaseReferralCount();
    }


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
    @Override
    public void validateDiscountPolicy() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        model.validateDiscountPolicy();
    }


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
    @Override
    public void validateProduct() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.validateProduct();
    }


    @Override
    protected SubscriberWrapper wrap(Subscriber subscriber)
    {
        return new SubscriberWrapper(subscriber);
    }
}