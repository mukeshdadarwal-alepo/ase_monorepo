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


    @Override
    public void activateAccountAndSetDates(com.alepo.se.crm.pc.model.Plan plan)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        model.activateAccountAndSetDates(plan);
    }


    @Override
    public void appendUserTokens(java.util.Set<String> set)
    {
        model.appendUserTokens(set);
    }


    @Override
    public double balanceWithMaxDebt() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.balanceWithMaxDebt();
    }


    @Override
    public void blockSubscriber(Date blockDate)
    {
        model.blockSubscriber(blockDate);
    }


    @Override
    public void calculateAndSetSubscriberRatingTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
    {
        model.calculateAndSetSubscriberRatingTokens(serviceOption);
    }


    @Override
    public void calculateAndSetSubscriberRatingTokens(String ratingTokens)
    {
        model.calculateAndSetSubscriberRatingTokens(ratingTokens);
    }


    @Override
    public void calculateAndSetSubscriberTokens(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.calculateAndSetSubscriberTokens(serviceOption);
    }


    @Override
    public void calculateAndSetSubscriberTokens(String providesTokens, String creditLimitTokens)
    {
        model.calculateAndSetSubscriberTokens(providesTokens, creditLimitTokens);
    }


    @Override
    public boolean canBeUnSubspended() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.canBeUnSubspended();
    }


    /**
     * Checks whether the parent subscriber is unapproved.
     *
     * @throws AlepoCustomException
     * @throws PortalException
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    @Override
    public void checkForUnapprovedParent(String parentSubscriberId) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.checkForUnapprovedParent(parentSubscriberId);
    }


    /**
     * Checks the old provisioning status of a subscriber.
     *
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public void checkProvisioningStatusForSuccess()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        model.checkProvisioningStatusForSuccess();
    }


    /**
     * Checks whether the subscriber ID is in use.
     *
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    @Override
    public void checkSubscriberIdForDuplicate()
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        model.checkSubscriberIdForDuplicate();
    }


    @Override
    public void contractPurchaseDate()
    {
        model.contractPurchaseDate();
    }


    @Override
    public Subscriber deepClone()
    {
        return model.deepClone();
    }


    @Override
    public void enableSelfCareByDefault()
    {
        model.enableSelfCareByDefault();
    }


    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchAllocatedInventories()
    {
        return model.fetchAllocatedInventories();
    }


    /**
     * Method will fetch all the wallet bank to for a subscriber.
     *
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public java.util.List<BankInstances> fetchAllWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchAllWalletBanks();
    }


    @Override
    public double fetchBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchBalance();
    }


    @Override
    public com.alepo.se.crm.pc.model.BillingPolicy fetchBillingPolicy()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchBillingPolicy();
    }


    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.InventoryRepository> fetchBlockedInventories()
    {
        return model.fetchBlockedInventories();
    }


    @Override
    public java.util.List<SubscriberDetail> fetchChildSubscribersDetails() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchChildSubscribersDetails();
    }


    @Override
    public java.util.List<Subscriber> fetchChlidSubscribers()
    {
        return model.fetchChlidSubscribers();
    }


    @Override
    public String fetchDaysToExpire()
    {
        return model.fetchDaysToExpire();
    }


    /**
     * Fetch freeze account policy associated with subscriber
     *
     * Return if freeze policy is associated to billing policy than it will return
     * freezeAccountPolicyIndex otherwise 0
     *
     * @return
     */
    @Override
    public long fetchFreezeAccountPolicyIndex()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchFreezeAccountPolicyIndex();
    }


    @Override
    public Subscriber fetchParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchParentSubscriber();
    }


    @Override
    public com.alepo.se.crm.pc.model.Plan fetchPlan()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchPlan();
    }


    @Override
    public SubscriberDetail fetchSubscriberDetail()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchSubscriberDetail();
    }


    @Override
    public double fetchTotalBalanceWithMaxDebt()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchTotalBalanceWithMaxDebt();
    }


    /**
     * Returns the wallet balance.
     *
     * @return the wallet balance
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public float fetchWalletBalance() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchWalletBalance();
    }


    @Override
    public java.util.List<BankInstances> fetchWalletBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.fetchWalletBanks();
    }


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


    @Override
    public String getAccountStatusDateString()
    {
        return model.getAccountStatusDateString();
    }


    @Override
    public String getAgeOnNetwork()
    {
        return model.getAgeOnNetwork();
    }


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


    @Override
    public String getAutoTopupFrequency() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.getAutoTopupFrequency();
    }


    @Override
    public String getAutoTopupFrequencyPeriod() throws com.liferay.portal.kernel.exception.SystemException
    {
        return model.getAutoTopupFrequencyPeriod();
    }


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


    @Override
    public String[] getChildSubscribersForParentSubscriber()
    {
        return model.getChildSubscribersForParentSubscriber();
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


    @Override
    public boolean getIsPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.getIsPrepaid();
    }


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


    @Override
    public String getMaxDebtString()
    {
        return model.getMaxDebtString();
    }


    @Override
    public long getMaxPaymentDebt()
    {
        return model.getMaxPaymentDebt();
    }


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


    @Override
    public String getPasswordExpiry()
    {
        return model.getPasswordExpiry();
    }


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


    @Override
    public long getProductIndex()
    {
        return model.getProductIndex();
    }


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


    @Override
    public String getStartDateString()
    {
        return model.getStartDateString();
    }


    /**
     * Returns the subscriber state.
     *
     * @return subscriber state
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
     * Returns the subscriber type i.e cyclic or non cyclic.
     *
     * @return subscriber type
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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


    @Override
    public java.util.Set<String> getUserTokenSet()
    {
        return model.getUserTokenSet();
    }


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
     * Check billing policy associated with active freeze policy.
     *
     * Return True if freeze associated with billing policy, otherwise false.
     *
     * @return
     */
    @Override
    public boolean hasFreezePolicy() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.hasFreezePolicy();
    }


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


    @Override
    public boolean isParentSubscriber()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isParentSubscriber();
    }


    @Override
    public boolean isPrepaid() throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.isPrepaid();
    }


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
     * Set Barred / Unbarred on the basis of Plan Autoapprove or not
     *
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public void planBasedBarredUnbarred()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.planBasedBarredUnbarred();
    }


    @Override
    public String removeDuplicateToken(String s)
    {
        return model.removeDuplicateToken(s);
    }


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
     * Method objective to to store and provision only unique set of rating token
     * SER-4824:CRM Tables Columns Lengths are insufficient .
     *
     * @param ratingTokens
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


    @Override
    public void setUserTokenSet(java.util.Set<String> set)
    {
        model.setUserTokenSet(set);
    }


    @Override
    public java.util.List<BankInstances> subscriberAllBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.subscriberAllBanks();
    }


    @Override
    public java.util.List<BankInstances> subscriberBanks()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.subscriberBanks();
    }


    @Override
    public String toString()
    {
        return model.toString();
    }


    /**
     * Triggers the state machine event on subscriber entity.
     *
     * @param event the event
     * @return void
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.trigger(event);
    }


    /**
     * Triggers the state machine event on subscriber entity.
     *
     * @param event the event
     * @param context the context
     * @return void
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public void trigger(com.alepo.se.crm.subscriber.enums.SubscriberEvents event, com.alepo.stateful.context.StateFullContext context)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.trigger(event, context);
    }


    @Override
    public void unblockSubscriber()
    {
        model.unblockSubscriber();
    }


    @Override
    public void unFreezeSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.unFreezeSubscriber();
    }


    @Override
    public void unsuspendSubscriber() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.unsuspendSubscriber();
    }


    @Override
    public void updatePaymentStatus() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.updatePaymentStatus();
    }


    /**
     * Validates whether the referred subscriber exists in the system. If it exists, the
     * referral count is decrement for the referred subscriber.
     *
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
     */
    @Override
    public void validateAndDecreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.validateAndDecreaseReferralCount();
    }


    /**
     * Validates whether the referred subscriber exists in the system. If it exists, the
     * referral count is incremented for the referred subscriber.
     *
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
     */
    @Override
    public void validateAndIncreaseReferralCount() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.validateAndIncreaseReferralCount();
    }


    /**
     * Validates the discount policy and checks for discount type which can be referral or
     * flat.
     *
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public void validateDiscountPolicy() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        model.validateDiscountPolicy();
    }


    /**
     * Validates whether the product index is set in the request subscriber object.
     *
     * @throws AlepoRollBackException the alepo roll back exception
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