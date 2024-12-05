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
 * This class is a wrapper for {@link SubscriberHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHistory
 * @generated
 */
public class SubscriberHistoryWrapper extends BaseModelWrapper<SubscriberHistory> implements ModelWrapper<SubscriberHistory>, SubscriberHistory
{

    public SubscriberHistoryWrapper(SubscriberHistory subscriberHistory)
    {
        super(subscriberHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("historyDate", getHistoryDate());
        attributes.put("userIndex", getUserIndex());
        attributes.put("userId", getUserId());
        attributes.put("password", getPassword());
        attributes.put("startDate", getStartDate());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("suspendDate", getSuspendDate());
        attributes.put("userActive", isUserActive());
        attributes.put("referralDiscountProcessed", getReferralDiscountProcessed());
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
        attributes.put("planIndex", getPlanIndex());
        attributes.put("depositPaid", getDepositPaid());
        attributes.put("oldPlanIndex", getOldPlanIndex());
        attributes.put("passwordEncryptionMethod", getPasswordEncryptionMethod());
        attributes.put("usertokens", getUsertokens());
        attributes.put("enableSelfCare", isEnableSelfCare());
        attributes.put("forceChangePassword", isForceChangePassword());
        attributes.put("suspensionEndDate", getSuspensionEndDate());
        attributes.put("hotLineStatus", getHotLineStatus());
        attributes.put("barringStatus", getBarringStatus());
        attributes.put("balanceTriggerThresholdsDn", getBalanceTriggerThresholdsDn());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("lastModify", getLastModify());
        attributes.put("lastLoginTime", getLastLoginTime());
        attributes.put("firstLogon", getFirstLogon());
        attributes.put("customField6", getCustomField6());
        attributes.put("customField7", getCustomField7());
        attributes.put("customField8", getCustomField8());
        attributes.put("customField9", getCustomField9());
        attributes.put("customField10", getCustomField10());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("ratingTokens", getRatingTokens());
        attributes.put("discountPolicyIndex", getDiscountPolicyIndex());
        attributes.put("accountStatus", getAccountStatus());
        attributes.put("accountStatusDate", getAccountStatusDate());
        attributes.put("firstActivationDate", getFirstActivationDate());
        attributes.put("location", getLocation());
        attributes.put("prorateCoefficient", getProrateCoefficient());
        attributes.put("paymentType", getPaymentType());
        attributes.put("maxDebt", getMaxDebt());
        attributes.put("lockOutReason", getLockOutReason());
        attributes.put("contractIndex", getContractIndex());
        attributes.put("purchaseContractDate", getPurchaseContractDate());
        attributes.put("dunningActionStatus", getDunningActionStatus());
        attributes.put("pin", getPin());
        attributes.put("deviceToken", getDeviceToken());
        attributes.put("pushNotificationToken", getPushNotificationToken());
        attributes.put("itemizedBill", isItemizedBill());
        attributes.put("mauticId", getMauticId());
        attributes.put("referralBonusNotification", getReferralBonusNotification());
        attributes.put("AutoTopAssociatedServiceOption", getAutoTopAssociatedServiceOption());
        attributes.put("AutoTopup", getAutoTopup());
        attributes.put("frequencyPeriod", getFrequencyPeriod());
        attributes.put("frequency", getFrequency());
        attributes.put("nextUpcomingTopupDate", getNextUpcomingTopupDate());
        attributes.put("isAffiliate", isIsAffiliate());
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
        Date historyDate = (Date) attributes.get("historyDate");
        if (historyDate != null)
        {
            setHistoryDate(historyDate);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        String userId = (String) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
        String password = (String) attributes.get("password");
        if (password != null)
        {
            setPassword(password);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date expiryDate = (Date) attributes.get("expiryDate");
        if (expiryDate != null)
        {
            setExpiryDate(expiryDate);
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
        Integer referralDiscountProcessed = (Integer) attributes.get("referralDiscountProcessed");
        if (referralDiscountProcessed != null)
        {
            setReferralDiscountProcessed(referralDiscountProcessed);
        }
        Integer billingPolicyIndex = (Integer) attributes.get("billingPolicyIndex");
        if (billingPolicyIndex != null)
        {
            setBillingPolicyIndex(billingPolicyIndex);
        }
        Float userPaymentBalance = (Float) attributes.get("userPaymentBalance");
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
        Integer planIndex = (Integer) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        Integer depositPaid = (Integer) attributes.get("depositPaid");
        if (depositPaid != null)
        {
            setDepositPaid(depositPaid);
        }
        Integer oldPlanIndex = (Integer) attributes.get("oldPlanIndex");
        if (oldPlanIndex != null)
        {
            setOldPlanIndex(oldPlanIndex);
        }
        Integer passwordEncryptionMethod = (Integer) attributes.get("passwordEncryptionMethod");
        if (passwordEncryptionMethod != null)
        {
            setPasswordEncryptionMethod(passwordEncryptionMethod);
        }
        String usertokens = (String) attributes.get("usertokens");
        if (usertokens != null)
        {
            setUsertokens(usertokens);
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
        Date suspensionEndDate = (Date) attributes.get("suspensionEndDate");
        if (suspensionEndDate != null)
        {
            setSuspensionEndDate(suspensionEndDate);
        }
        Integer hotLineStatus = (Integer) attributes.get("hotLineStatus");
        if (hotLineStatus != null)
        {
            setHotLineStatus(hotLineStatus);
        }
        Integer barringStatus = (Integer) attributes.get("barringStatus");
        if (barringStatus != null)
        {
            setBarringStatus(barringStatus);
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
        Integer customNumField1 = (Integer) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Integer customNumField2 = (Integer) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Integer customNumField3 = (Integer) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Integer customNumField4 = (Integer) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Integer customNumField5 = (Integer) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
        Date lastModify = (Date) attributes.get("lastModify");
        if (lastModify != null)
        {
            setLastModify(lastModify);
        }
        Date lastLoginTime = (Date) attributes.get("lastLoginTime");
        if (lastLoginTime != null)
        {
            setLastLoginTime(lastLoginTime);
        }
        Date firstLogon = (Date) attributes.get("firstLogon");
        if (firstLogon != null)
        {
            setFirstLogon(firstLogon);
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
        Date customDate1 = (Date) attributes.get("customDate1");
        if (customDate1 != null)
        {
            setCustomDate1(customDate1);
        }
        Date customDate2 = (Date) attributes.get("customDate2");
        if (customDate2 != null)
        {
            setCustomDate2(customDate2);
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
        String location = (String) attributes.get("location");
        if (location != null)
        {
            setLocation(location);
        }
        Double prorateCoefficient = (Double) attributes.get("prorateCoefficient");
        if (prorateCoefficient != null)
        {
            setProrateCoefficient(prorateCoefficient);
        }
        Integer paymentType = (Integer) attributes.get("paymentType");
        if (paymentType != null)
        {
            setPaymentType(paymentType);
        }
        Long maxDebt = (Long) attributes.get("maxDebt");
        if (maxDebt != null)
        {
            setMaxDebt(maxDebt);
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
        Long dunningActionStatus = (Long) attributes.get("dunningActionStatus");
        if (dunningActionStatus != null)
        {
            setDunningActionStatus(dunningActionStatus);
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
        Boolean itemizedBill = (Boolean) attributes.get("itemizedBill");
        if (itemizedBill != null)
        {
            setItemizedBill(itemizedBill);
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
        String AutoTopAssociatedServiceOption = (String) attributes.get("AutoTopAssociatedServiceOption");
        if (AutoTopAssociatedServiceOption != null)
        {
            setAutoTopAssociatedServiceOption(AutoTopAssociatedServiceOption);
        }
        Integer AutoTopup = (Integer) attributes.get("AutoTopup");
        if (AutoTopup != null)
        {
            setAutoTopup(AutoTopup);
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
    }


    /**
     * Returns the account status of this subscriber history.
     *
     * @return the account status of this subscriber history
     */
    @Override
    public int getAccountStatus()
    {
        return model.getAccountStatus();
    }


    /**
     * Returns the account status date of this subscriber history.
     *
     * @return the account status date of this subscriber history
     */
    @Override
    public Date getAccountStatusDate()
    {
        return model.getAccountStatusDate();
    }


    /**
     * Returns the auto top associated service option of this subscriber history.
     *
     * @return the auto top associated service option of this subscriber history
     */
    @Override
    public String getAutoTopAssociatedServiceOption()
    {
        return model.getAutoTopAssociatedServiceOption();
    }


    /**
     * Returns the auto topup of this subscriber history.
     *
     * @return the auto topup of this subscriber history
     */
    @Override
    public int getAutoTopup()
    {
        return model.getAutoTopup();
    }


    /**
     * Returns the balance trigger thresholds dn of this subscriber history.
     *
     * @return the balance trigger thresholds dn of this subscriber history
     */
    @Override
    public String getBalanceTriggerThresholdsDn()
    {
        return model.getBalanceTriggerThresholdsDn();
    }


    /**
     * Returns the barring status of this subscriber history.
     *
     * @return the barring status of this subscriber history
     */
    @Override
    public int getBarringStatus()
    {
        return model.getBarringStatus();
    }


    /**
     * Returns the billing cycle of this subscriber history.
     *
     * @return the billing cycle of this subscriber history
     */
    @Override
    public int getBillingCycle()
    {
        return model.getBillingCycle();
    }


    /**
     * Returns the billing policy index of this subscriber history.
     *
     * @return the billing policy index of this subscriber history
     */
    @Override
    public int getBillingPolicyIndex()
    {
        return model.getBillingPolicyIndex();
    }


    /**
     * Returns the company ID of this subscriber history.
     *
     * @return the company ID of this subscriber history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the contract index of this subscriber history.
     *
     * @return the contract index of this subscriber history
     */
    @Override
    public long getContractIndex()
    {
        return model.getContractIndex();
    }


    /**
     * Returns the custom date1 of this subscriber history.
     *
     * @return the custom date1 of this subscriber history
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this subscriber history.
     *
     * @return the custom date2 of this subscriber history
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom field1 of this subscriber history.
     *
     * @return the custom field1 of this subscriber history
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field10 of this subscriber history.
     *
     * @return the custom field10 of this subscriber history
     */
    @Override
    public String getCustomField10()
    {
        return model.getCustomField10();
    }


    /**
     * Returns the custom field2 of this subscriber history.
     *
     * @return the custom field2 of this subscriber history
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this subscriber history.
     *
     * @return the custom field3 of this subscriber history
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this subscriber history.
     *
     * @return the custom field4 of this subscriber history
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this subscriber history.
     *
     * @return the custom field5 of this subscriber history
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom field6 of this subscriber history.
     *
     * @return the custom field6 of this subscriber history
     */
    @Override
    public String getCustomField6()
    {
        return model.getCustomField6();
    }


    /**
     * Returns the custom field7 of this subscriber history.
     *
     * @return the custom field7 of this subscriber history
     */
    @Override
    public String getCustomField7()
    {
        return model.getCustomField7();
    }


    /**
     * Returns the custom field8 of this subscriber history.
     *
     * @return the custom field8 of this subscriber history
     */
    @Override
    public String getCustomField8()
    {
        return model.getCustomField8();
    }


    /**
     * Returns the custom field9 of this subscriber history.
     *
     * @return the custom field9 of this subscriber history
     */
    @Override
    public String getCustomField9()
    {
        return model.getCustomField9();
    }


    /**
     * Returns the custom num field1 of this subscriber history.
     *
     * @return the custom num field1 of this subscriber history
     */
    @Override
    public int getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this subscriber history.
     *
     * @return the custom num field2 of this subscriber history
     */
    @Override
    public int getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this subscriber history.
     *
     * @return the custom num field3 of this subscriber history
     */
    @Override
    public int getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this subscriber history.
     *
     * @return the custom num field4 of this subscriber history
     */
    @Override
    public int getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this subscriber history.
     *
     * @return the custom num field5 of this subscriber history
     */
    @Override
    public int getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the deposit paid of this subscriber history.
     *
     * @return the deposit paid of this subscriber history
     */
    @Override
    public int getDepositPaid()
    {
        return model.getDepositPaid();
    }


    /**
     * Returns the device token of this subscriber history.
     *
     * @return the device token of this subscriber history
     */
    @Override
    public String getDeviceToken()
    {
        return model.getDeviceToken();
    }


    /**
     * Returns the discount policy index of this subscriber history.
     *
     * @return the discount policy index of this subscriber history
     */
    @Override
    public String getDiscountPolicyIndex()
    {
        return model.getDiscountPolicyIndex();
    }


    /**
     * Returns the dunning action status of this subscriber history.
     *
     * @return the dunning action status of this subscriber history
     */
    @Override
    public long getDunningActionStatus()
    {
        return model.getDunningActionStatus();
    }


    /**
     * Returns the enable self care of this subscriber history.
     *
     * @return the enable self care of this subscriber history
     */
    @Override
    public boolean getEnableSelfCare()
    {
        return model.getEnableSelfCare();
    }


    /**
     * Returns the expiry date of this subscriber history.
     *
     * @return the expiry date of this subscriber history
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Returns the first activation date of this subscriber history.
     *
     * @return the first activation date of this subscriber history
     */
    @Override
    public Date getFirstActivationDate()
    {
        return model.getFirstActivationDate();
    }


    /**
     * Returns the first logon of this subscriber history.
     *
     * @return the first logon of this subscriber history
     */
    @Override
    public Date getFirstLogon()
    {
        return model.getFirstLogon();
    }


    /**
     * Returns the force change password of this subscriber history.
     *
     * @return the force change password of this subscriber history
     */
    @Override
    public boolean getForceChangePassword()
    {
        return model.getForceChangePassword();
    }


    /**
     * Returns the frequency of this subscriber history.
     *
     * @return the frequency of this subscriber history
     */
    @Override
    public int getFrequency()
    {
        return model.getFrequency();
    }


    /**
     * Returns the frequency period of this subscriber history.
     *
     * @return the frequency period of this subscriber history
     */
    @Override
    public int getFrequencyPeriod()
    {
        return model.getFrequencyPeriod();
    }


    /**
     * Returns the grace period days of this subscriber history.
     *
     * @return the grace period days of this subscriber history
     */
    @Override
    public int getGracePeriodDays()
    {
        return model.getGracePeriodDays();
    }


    /**
     * Returns the grace period expiration of this subscriber history.
     *
     * @return the grace period expiration of this subscriber history
     */
    @Override
    public Date getGracePeriodExpiration()
    {
        return model.getGracePeriodExpiration();
    }


    /**
     * Returns the history date of this subscriber history.
     *
     * @return the history date of this subscriber history
     */
    @Override
    public Date getHistoryDate()
    {
        return model.getHistoryDate();
    }


    /**
     * Returns the hot line status of this subscriber history.
     *
     * @return the hot line status of this subscriber history
     */
    @Override
    public int getHotLineStatus()
    {
        return model.getHotLineStatus();
    }


    /**
     * Returns the is affiliate of this subscriber history.
     *
     * @return the is affiliate of this subscriber history
     */
    @Override
    public boolean getIsAffiliate()
    {
        return model.getIsAffiliate();
    }


    /**
     * Returns the itemized bill of this subscriber history.
     *
     * @return the itemized bill of this subscriber history
     */
    @Override
    public boolean getItemizedBill()
    {
        return model.getItemizedBill();
    }


    /**
     * Returns the last login time of this subscriber history.
     *
     * @return the last login time of this subscriber history
     */
    @Override
    public Date getLastLoginTime()
    {
        return model.getLastLoginTime();
    }


    /**
     * Returns the last modify of this subscriber history.
     *
     * @return the last modify of this subscriber history
     */
    @Override
    public Date getLastModify()
    {
        return model.getLastModify();
    }


    /**
     * Returns the location of this subscriber history.
     *
     * @return the location of this subscriber history
     */
    @Override
    public String getLocation()
    {
        return model.getLocation();
    }


    /**
     * Returns the lockout of this subscriber history.
     *
     * @return the lockout of this subscriber history
     */
    @Override
    public boolean getLockout()
    {
        return model.getLockout();
    }


    /**
     * Returns the lockout count of this subscriber history.
     *
     * @return the lockout count of this subscriber history
     */
    @Override
    public int getLockoutCount()
    {
        return model.getLockoutCount();
    }


    /**
     * Returns the lock out reason of this subscriber history.
     *
     * @return the lock out reason of this subscriber history
     */
    @Override
    public String getLockOutReason()
    {
        return model.getLockOutReason();
    }


    /**
     * Returns the lockout time of this subscriber history.
     *
     * @return the lockout time of this subscriber history
     */
    @Override
    public Date getLockoutTime()
    {
        return model.getLockoutTime();
    }


    /**
     * Returns the mautic ID of this subscriber history.
     *
     * @return the mautic ID of this subscriber history
     */
    @Override
    public long getMauticId()
    {
        return model.getMauticId();
    }


    /**
     * Returns the max debt of this subscriber history.
     *
     * @return the max debt of this subscriber history
     */
    @Override
    public long getMaxDebt()
    {
        return model.getMaxDebt();
    }


    /**
     * Returns the next upcoming topup date of this subscriber history.
     *
     * @return the next upcoming topup date of this subscriber history
     */
    @Override
    public Date getNextUpcomingTopupDate()
    {
        return model.getNextUpcomingTopupDate();
    }


    /**
     * Returns the old plan index of this subscriber history.
     *
     * @return the old plan index of this subscriber history
     */
    @Override
    public int getOldPlanIndex()
    {
        return model.getOldPlanIndex();
    }


    /**
     * Returns the password of this subscriber history.
     *
     * @return the password of this subscriber history
     */
    @Override
    public String getPassword()
    {
        return model.getPassword();
    }


    /**
     * Returns the password encryption method of this subscriber history.
     *
     * @return the password encryption method of this subscriber history
     */
    @Override
    public int getPasswordEncryptionMethod()
    {
        return model.getPasswordEncryptionMethod();
    }


    /**
     * Returns the payment type of this subscriber history.
     *
     * @return the payment type of this subscriber history
     */
    @Override
    public int getPaymentType()
    {
        return model.getPaymentType();
    }


    /**
     * Returns the pin of this subscriber history.
     *
     * @return the pin of this subscriber history
     */
    @Override
    public String getPin()
    {
        return model.getPin();
    }


    /**
     * Returns the plan index of this subscriber history.
     *
     * @return the plan index of this subscriber history
     */
    @Override
    public int getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the primary key of this subscriber history.
     *
     * @return the primary key of this subscriber history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the prorate coefficient of this subscriber history.
     *
     * @return the prorate coefficient of this subscriber history
     */
    @Override
    public Double getProrateCoefficient()
    {
        return model.getProrateCoefficient();
    }


    /**
     * Returns the purchase contract date of this subscriber history.
     *
     * @return the purchase contract date of this subscriber history
     */
    @Override
    public Date getPurchaseContractDate()
    {
        return model.getPurchaseContractDate();
    }


    /**
     * Returns the push notification token of this subscriber history.
     *
     * @return the push notification token of this subscriber history
     */
    @Override
    public String getPushNotificationToken()
    {
        return model.getPushNotificationToken();
    }


    /**
     * Returns the rating tokens of this subscriber history.
     *
     * @return the rating tokens of this subscriber history
     */
    @Override
    public String getRatingTokens()
    {
        return model.getRatingTokens();
    }


    /**
     * Returns the referral bonus notification of this subscriber history.
     *
     * @return the referral bonus notification of this subscriber history
     */
    @Override
    public int getReferralBonusNotification()
    {
        return model.getReferralBonusNotification();
    }


    /**
     * Returns the referral count of this subscriber history.
     *
     * @return the referral count of this subscriber history
     */
    @Override
    public Integer getReferralCount()
    {
        return model.getReferralCount();
    }


    /**
     * Returns the referral discount processed of this subscriber history.
     *
     * @return the referral discount processed of this subscriber history
     */
    @Override
    public int getReferralDiscountProcessed()
    {
        return model.getReferralDiscountProcessed();
    }


    /**
     * Returns the referred by user index of this subscriber history.
     *
     * @return the referred by user index of this subscriber history
     */
    @Override
    public Integer getReferredByUserIndex()
    {
        return model.getReferredByUserIndex();
    }


    /**
     * Returns the start date of this subscriber history.
     *
     * @return the start date of this subscriber history
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the suspend date of this subscriber history.
     *
     * @return the suspend date of this subscriber history
     */
    @Override
    public Date getSuspendDate()
    {
        return model.getSuspendDate();
    }


    /**
     * Returns the suspension end date of this subscriber history.
     *
     * @return the suspension end date of this subscriber history
     */
    @Override
    public Date getSuspensionEndDate()
    {
        return model.getSuspensionEndDate();
    }


    /**
     * Returns the user active of this subscriber history.
     *
     * @return the user active of this subscriber history
     */
    @Override
    public boolean getUserActive()
    {
        return model.getUserActive();
    }


    /**
     * Returns the user ID of this subscriber history.
     *
     * @return the user ID of this subscriber history
     */
    @Override
    public String getUserId()
    {
        return model.getUserId();
    }


    /**
     * Returns the user index of this subscriber history.
     *
     * @return the user index of this subscriber history
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    /**
     * Returns the user payment balance of this subscriber history.
     *
     * @return the user payment balance of this subscriber history
     */
    @Override
    public float getUserPaymentBalance()
    {
        return model.getUserPaymentBalance();
    }


    /**
     * Returns the usertokens of this subscriber history.
     *
     * @return the usertokens of this subscriber history
     */
    @Override
    public String getUsertokens()
    {
        return model.getUsertokens();
    }


    /**
     * Returns <code>true</code> if this subscriber history is enable self care.
     *
     * @return <code>true</code> if this subscriber history is enable self care;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isEnableSelfCare()
    {
        return model.isEnableSelfCare();
    }


    /**
     * Returns <code>true</code> if this subscriber history is force change password.
     *
     * @return <code>true</code> if this subscriber history is force change password;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isForceChangePassword()
    {
        return model.isForceChangePassword();
    }


    /**
     * Returns <code>true</code> if this subscriber history is is affiliate.
     *
     * @return <code>true</code> if this subscriber history is is affiliate;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsAffiliate()
    {
        return model.isIsAffiliate();
    }


    /**
     * Returns <code>true</code> if this subscriber history is itemized bill.
     *
     * @return <code>true</code> if this subscriber history is itemized bill;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isItemizedBill()
    {
        return model.isItemizedBill();
    }


    /**
     * Returns <code>true</code> if this subscriber history is lockout.
     *
     * @return <code>true</code> if this subscriber history is lockout; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isLockout()
    {
        return model.isLockout();
    }


    /**
     * Returns <code>true</code> if this subscriber history is user active.
     *
     * @return <code>true</code> if this subscriber history is user active;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isUserActive()
    {
        return model.isUserActive();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the account status of this subscriber history.
     *
     * @param accountStatus the account status of this subscriber history
     */
    @Override
    public void setAccountStatus(int accountStatus)
    {
        model.setAccountStatus(accountStatus);
    }


    /**
     * Sets the account status date of this subscriber history.
     *
     * @param accountStatusDate the account status date of this subscriber history
     */
    @Override
    public void setAccountStatusDate(Date accountStatusDate)
    {
        model.setAccountStatusDate(accountStatusDate);
    }


    /**
     * Sets the auto top associated service option of this subscriber history.
     *
     * @param AutoTopAssociatedServiceOption the auto top associated service option of
     *            this subscriber history
     */
    @Override
    public void setAutoTopAssociatedServiceOption(String AutoTopAssociatedServiceOption)
    {
        model.setAutoTopAssociatedServiceOption(AutoTopAssociatedServiceOption);
    }


    /**
     * Sets the auto topup of this subscriber history.
     *
     * @param AutoTopup the auto topup of this subscriber history
     */
    @Override
    public void setAutoTopup(int AutoTopup)
    {
        model.setAutoTopup(AutoTopup);
    }


    /**
     * Sets the balance trigger thresholds dn of this subscriber history.
     *
     * @param balanceTriggerThresholdsDn the balance trigger thresholds dn of this
     *            subscriber history
     */
    @Override
    public void setBalanceTriggerThresholdsDn(String balanceTriggerThresholdsDn)
    {
        model.setBalanceTriggerThresholdsDn(balanceTriggerThresholdsDn);
    }


    /**
     * Sets the barring status of this subscriber history.
     *
     * @param barringStatus the barring status of this subscriber history
     */
    @Override
    public void setBarringStatus(int barringStatus)
    {
        model.setBarringStatus(barringStatus);
    }


    /**
     * Sets the billing cycle of this subscriber history.
     *
     * @param billingCycle the billing cycle of this subscriber history
     */
    @Override
    public void setBillingCycle(int billingCycle)
    {
        model.setBillingCycle(billingCycle);
    }


    /**
     * Sets the billing policy index of this subscriber history.
     *
     * @param billingPolicyIndex the billing policy index of this subscriber history
     */
    @Override
    public void setBillingPolicyIndex(int billingPolicyIndex)
    {
        model.setBillingPolicyIndex(billingPolicyIndex);
    }


    /**
     * Sets the company ID of this subscriber history.
     *
     * @param companyId the company ID of this subscriber history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the contract index of this subscriber history.
     *
     * @param contractIndex the contract index of this subscriber history
     */
    @Override
    public void setContractIndex(long contractIndex)
    {
        model.setContractIndex(contractIndex);
    }


    /**
     * Sets the custom date1 of this subscriber history.
     *
     * @param customDate1 the custom date1 of this subscriber history
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this subscriber history.
     *
     * @param customDate2 the custom date2 of this subscriber history
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom field1 of this subscriber history.
     *
     * @param customField1 the custom field1 of this subscriber history
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field10 of this subscriber history.
     *
     * @param customField10 the custom field10 of this subscriber history
     */
    @Override
    public void setCustomField10(String customField10)
    {
        model.setCustomField10(customField10);
    }


    /**
     * Sets the custom field2 of this subscriber history.
     *
     * @param customField2 the custom field2 of this subscriber history
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this subscriber history.
     *
     * @param customField3 the custom field3 of this subscriber history
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this subscriber history.
     *
     * @param customField4 the custom field4 of this subscriber history
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this subscriber history.
     *
     * @param customField5 the custom field5 of this subscriber history
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom field6 of this subscriber history.
     *
     * @param customField6 the custom field6 of this subscriber history
     */
    @Override
    public void setCustomField6(String customField6)
    {
        model.setCustomField6(customField6);
    }


    /**
     * Sets the custom field7 of this subscriber history.
     *
     * @param customField7 the custom field7 of this subscriber history
     */
    @Override
    public void setCustomField7(String customField7)
    {
        model.setCustomField7(customField7);
    }


    /**
     * Sets the custom field8 of this subscriber history.
     *
     * @param customField8 the custom field8 of this subscriber history
     */
    @Override
    public void setCustomField8(String customField8)
    {
        model.setCustomField8(customField8);
    }


    /**
     * Sets the custom field9 of this subscriber history.
     *
     * @param customField9 the custom field9 of this subscriber history
     */
    @Override
    public void setCustomField9(String customField9)
    {
        model.setCustomField9(customField9);
    }


    /**
     * Sets the custom num field1 of this subscriber history.
     *
     * @param customNumField1 the custom num field1 of this subscriber history
     */
    @Override
    public void setCustomNumField1(int customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this subscriber history.
     *
     * @param customNumField2 the custom num field2 of this subscriber history
     */
    @Override
    public void setCustomNumField2(int customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this subscriber history.
     *
     * @param customNumField3 the custom num field3 of this subscriber history
     */
    @Override
    public void setCustomNumField3(int customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this subscriber history.
     *
     * @param customNumField4 the custom num field4 of this subscriber history
     */
    @Override
    public void setCustomNumField4(int customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this subscriber history.
     *
     * @param customNumField5 the custom num field5 of this subscriber history
     */
    @Override
    public void setCustomNumField5(int customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the deposit paid of this subscriber history.
     *
     * @param depositPaid the deposit paid of this subscriber history
     */
    @Override
    public void setDepositPaid(int depositPaid)
    {
        model.setDepositPaid(depositPaid);
    }


    /**
     * Sets the device token of this subscriber history.
     *
     * @param deviceToken the device token of this subscriber history
     */
    @Override
    public void setDeviceToken(String deviceToken)
    {
        model.setDeviceToken(deviceToken);
    }


    /**
     * Sets the discount policy index of this subscriber history.
     *
     * @param discountPolicyIndex the discount policy index of this subscriber history
     */
    @Override
    public void setDiscountPolicyIndex(String discountPolicyIndex)
    {
        model.setDiscountPolicyIndex(discountPolicyIndex);
    }


    /**
     * Sets the dunning action status of this subscriber history.
     *
     * @param dunningActionStatus the dunning action status of this subscriber history
     */
    @Override
    public void setDunningActionStatus(long dunningActionStatus)
    {
        model.setDunningActionStatus(dunningActionStatus);
    }


    /**
     * Sets whether this subscriber history is enable self care.
     *
     * @param enableSelfCare the enable self care of this subscriber history
     */
    @Override
    public void setEnableSelfCare(boolean enableSelfCare)
    {
        model.setEnableSelfCare(enableSelfCare);
    }


    /**
     * Sets the expiry date of this subscriber history.
     *
     * @param expiryDate the expiry date of this subscriber history
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets the first activation date of this subscriber history.
     *
     * @param firstActivationDate the first activation date of this subscriber history
     */
    @Override
    public void setFirstActivationDate(Date firstActivationDate)
    {
        model.setFirstActivationDate(firstActivationDate);
    }


    /**
     * Sets the first logon of this subscriber history.
     *
     * @param firstLogon the first logon of this subscriber history
     */
    @Override
    public void setFirstLogon(Date firstLogon)
    {
        model.setFirstLogon(firstLogon);
    }


    /**
     * Sets whether this subscriber history is force change password.
     *
     * @param forceChangePassword the force change password of this subscriber history
     */
    @Override
    public void setForceChangePassword(boolean forceChangePassword)
    {
        model.setForceChangePassword(forceChangePassword);
    }


    /**
     * Sets the frequency of this subscriber history.
     *
     * @param frequency the frequency of this subscriber history
     */
    @Override
    public void setFrequency(int frequency)
    {
        model.setFrequency(frequency);
    }


    /**
     * Sets the frequency period of this subscriber history.
     *
     * @param frequencyPeriod the frequency period of this subscriber history
     */
    @Override
    public void setFrequencyPeriod(int frequencyPeriod)
    {
        model.setFrequencyPeriod(frequencyPeriod);
    }


    /**
     * Sets the grace period days of this subscriber history.
     *
     * @param gracePeriodDays the grace period days of this subscriber history
     */
    @Override
    public void setGracePeriodDays(int gracePeriodDays)
    {
        model.setGracePeriodDays(gracePeriodDays);
    }


    /**
     * Sets the grace period expiration of this subscriber history.
     *
     * @param gracePeriodExpiration the grace period expiration of this subscriber history
     */
    @Override
    public void setGracePeriodExpiration(Date gracePeriodExpiration)
    {
        model.setGracePeriodExpiration(gracePeriodExpiration);
    }


    /**
     * Sets the history date of this subscriber history.
     *
     * @param historyDate the history date of this subscriber history
     */
    @Override
    public void setHistoryDate(Date historyDate)
    {
        model.setHistoryDate(historyDate);
    }


    /**
     * Sets the hot line status of this subscriber history.
     *
     * @param hotLineStatus the hot line status of this subscriber history
     */
    @Override
    public void setHotLineStatus(int hotLineStatus)
    {
        model.setHotLineStatus(hotLineStatus);
    }


    /**
     * Sets whether this subscriber history is is affiliate.
     *
     * @param isAffiliate the is affiliate of this subscriber history
     */
    @Override
    public void setIsAffiliate(boolean isAffiliate)
    {
        model.setIsAffiliate(isAffiliate);
    }


    /**
     * Sets whether this subscriber history is itemized bill.
     *
     * @param itemizedBill the itemized bill of this subscriber history
     */
    @Override
    public void setItemizedBill(boolean itemizedBill)
    {
        model.setItemizedBill(itemizedBill);
    }


    /**
     * Sets the last login time of this subscriber history.
     *
     * @param lastLoginTime the last login time of this subscriber history
     */
    @Override
    public void setLastLoginTime(Date lastLoginTime)
    {
        model.setLastLoginTime(lastLoginTime);
    }


    /**
     * Sets the last modify of this subscriber history.
     *
     * @param lastModify the last modify of this subscriber history
     */
    @Override
    public void setLastModify(Date lastModify)
    {
        model.setLastModify(lastModify);
    }


    /**
     * Sets the location of this subscriber history.
     *
     * @param location the location of this subscriber history
     */
    @Override
    public void setLocation(String location)
    {
        model.setLocation(location);
    }


    /**
     * Sets whether this subscriber history is lockout.
     *
     * @param lockout the lockout of this subscriber history
     */
    @Override
    public void setLockout(boolean lockout)
    {
        model.setLockout(lockout);
    }


    /**
     * Sets the lockout count of this subscriber history.
     *
     * @param lockoutCount the lockout count of this subscriber history
     */
    @Override
    public void setLockoutCount(int lockoutCount)
    {
        model.setLockoutCount(lockoutCount);
    }


    /**
     * Sets the lock out reason of this subscriber history.
     *
     * @param lockOutReason the lock out reason of this subscriber history
     */
    @Override
    public void setLockOutReason(String lockOutReason)
    {
        model.setLockOutReason(lockOutReason);
    }


    /**
     * Sets the lockout time of this subscriber history.
     *
     * @param lockoutTime the lockout time of this subscriber history
     */
    @Override
    public void setLockoutTime(Date lockoutTime)
    {
        model.setLockoutTime(lockoutTime);
    }


    /**
     * Sets the mautic ID of this subscriber history.
     *
     * @param mauticId the mautic ID of this subscriber history
     */
    @Override
    public void setMauticId(long mauticId)
    {
        model.setMauticId(mauticId);
    }


    /**
     * Sets the max debt of this subscriber history.
     *
     * @param maxDebt the max debt of this subscriber history
     */
    @Override
    public void setMaxDebt(long maxDebt)
    {
        model.setMaxDebt(maxDebt);
    }


    /**
     * Sets the next upcoming topup date of this subscriber history.
     *
     * @param nextUpcomingTopupDate the next upcoming topup date of this subscriber
     *            history
     */
    @Override
    public void setNextUpcomingTopupDate(Date nextUpcomingTopupDate)
    {
        model.setNextUpcomingTopupDate(nextUpcomingTopupDate);
    }


    /**
     * Sets the old plan index of this subscriber history.
     *
     * @param oldPlanIndex the old plan index of this subscriber history
     */
    @Override
    public void setOldPlanIndex(int oldPlanIndex)
    {
        model.setOldPlanIndex(oldPlanIndex);
    }


    /**
     * Sets the password of this subscriber history.
     *
     * @param password the password of this subscriber history
     */
    @Override
    public void setPassword(String password)
    {
        model.setPassword(password);
    }


    /**
     * Sets the password encryption method of this subscriber history.
     *
     * @param passwordEncryptionMethod the password encryption method of this subscriber
     *            history
     */
    @Override
    public void setPasswordEncryptionMethod(int passwordEncryptionMethod)
    {
        model.setPasswordEncryptionMethod(passwordEncryptionMethod);
    }


    /**
     * Sets the payment type of this subscriber history.
     *
     * @param paymentType the payment type of this subscriber history
     */
    @Override
    public void setPaymentType(int paymentType)
    {
        model.setPaymentType(paymentType);
    }


    /**
     * Sets the pin of this subscriber history.
     *
     * @param pin the pin of this subscriber history
     */
    @Override
    public void setPin(String pin)
    {
        model.setPin(pin);
    }


    /**
     * Sets the plan index of this subscriber history.
     *
     * @param planIndex the plan index of this subscriber history
     */
    @Override
    public void setPlanIndex(int planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the primary key of this subscriber history.
     *
     * @param primaryKey the primary key of this subscriber history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the prorate coefficient of this subscriber history.
     *
     * @param prorateCoefficient the prorate coefficient of this subscriber history
     */
    @Override
    public void setProrateCoefficient(Double prorateCoefficient)
    {
        model.setProrateCoefficient(prorateCoefficient);
    }


    /**
     * Sets the purchase contract date of this subscriber history.
     *
     * @param purchaseContractDate the purchase contract date of this subscriber history
     */
    @Override
    public void setPurchaseContractDate(Date purchaseContractDate)
    {
        model.setPurchaseContractDate(purchaseContractDate);
    }


    /**
     * Sets the push notification token of this subscriber history.
     *
     * @param pushNotificationToken the push notification token of this subscriber history
     */
    @Override
    public void setPushNotificationToken(String pushNotificationToken)
    {
        model.setPushNotificationToken(pushNotificationToken);
    }


    /**
     * Sets the rating tokens of this subscriber history.
     *
     * @param ratingTokens the rating tokens of this subscriber history
     */
    @Override
    public void setRatingTokens(String ratingTokens)
    {
        model.setRatingTokens(ratingTokens);
    }


    /**
     * Sets the referral bonus notification of this subscriber history.
     *
     * @param referralBonusNotification the referral bonus notification of this subscriber
     *            history
     */
    @Override
    public void setReferralBonusNotification(int referralBonusNotification)
    {
        model.setReferralBonusNotification(referralBonusNotification);
    }


    /**
     * Sets the referral count of this subscriber history.
     *
     * @param referralCount the referral count of this subscriber history
     */
    @Override
    public void setReferralCount(Integer referralCount)
    {
        model.setReferralCount(referralCount);
    }


    /**
     * Sets the referral discount processed of this subscriber history.
     *
     * @param referralDiscountProcessed the referral discount processed of this subscriber
     *            history
     */
    @Override
    public void setReferralDiscountProcessed(int referralDiscountProcessed)
    {
        model.setReferralDiscountProcessed(referralDiscountProcessed);
    }


    /**
     * Sets the referred by user index of this subscriber history.
     *
     * @param referredByUserIndex the referred by user index of this subscriber history
     */
    @Override
    public void setReferredByUserIndex(Integer referredByUserIndex)
    {
        model.setReferredByUserIndex(referredByUserIndex);
    }


    /**
     * Sets the start date of this subscriber history.
     *
     * @param startDate the start date of this subscriber history
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the suspend date of this subscriber history.
     *
     * @param suspendDate the suspend date of this subscriber history
     */
    @Override
    public void setSuspendDate(Date suspendDate)
    {
        model.setSuspendDate(suspendDate);
    }


    /**
     * Sets the suspension end date of this subscriber history.
     *
     * @param suspensionEndDate the suspension end date of this subscriber history
     */
    @Override
    public void setSuspensionEndDate(Date suspensionEndDate)
    {
        model.setSuspensionEndDate(suspensionEndDate);
    }


    /**
     * Sets whether this subscriber history is user active.
     *
     * @param userActive the user active of this subscriber history
     */
    @Override
    public void setUserActive(boolean userActive)
    {
        model.setUserActive(userActive);
    }


    /**
     * Sets the user ID of this subscriber history.
     *
     * @param userId the user ID of this subscriber history
     */
    @Override
    public void setUserId(String userId)
    {
        model.setUserId(userId);
    }


    /**
     * Sets the user index of this subscriber history.
     *
     * @param userIndex the user index of this subscriber history
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    /**
     * Sets the user payment balance of this subscriber history.
     *
     * @param userPaymentBalance the user payment balance of this subscriber history
     */
    @Override
    public void setUserPaymentBalance(float userPaymentBalance)
    {
        model.setUserPaymentBalance(userPaymentBalance);
    }


    /**
     * Sets the usertokens of this subscriber history.
     *
     * @param usertokens the usertokens of this subscriber history
     */
    @Override
    public void setUsertokens(String usertokens)
    {
        model.setUsertokens(usertokens);
    }


    @Override
    protected SubscriberHistoryWrapper wrap(SubscriberHistory subscriberHistory)
    {
        return new SubscriberHistoryWrapper(subscriberHistory);
    }
}