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
package com.alepo.se.crm.subscriber.model.impl;

import com.alepo.se.crm.subscriber.model.Subscriber;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Subscriber in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberCacheModel implements CacheModel<Subscriber>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberCacheModel))
        {
            return false;
        }
        SubscriberCacheModel subscriberCacheModel = (SubscriberCacheModel) object;
        if (subscriberIndex == subscriberCacheModel.subscriberIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, subscriberIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(151);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", subscriberId=");
        sb.append(subscriberId);
        sb.append(", location=");
        sb.append(location);
        sb.append(", encryptedPassword=");
        sb.append(encryptedPassword);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", suspendDate=");
        sb.append(suspendDate);
        sb.append(", userActive=");
        sb.append(userActive);
        sb.append(", billingPolicyIndex=");
        sb.append(billingPolicyIndex);
        sb.append(", userPaymentBalance=");
        sb.append(userPaymentBalance);
        sb.append(", lockout=");
        sb.append(lockout);
        sb.append(", lockoutTime=");
        sb.append(lockoutTime);
        sb.append(", lockoutCount=");
        sb.append(lockoutCount);
        sb.append(", gracePeriodExpiration=");
        sb.append(gracePeriodExpiration);
        sb.append(", gracePeriodDays=");
        sb.append(gracePeriodDays);
        sb.append(", referralCount=");
        sb.append(referralCount);
        sb.append(", referredByUserIndex=");
        sb.append(referredByUserIndex);
        sb.append(", billingCycle=");
        sb.append(billingCycle);
        sb.append(", PIndex=");
        sb.append(PIndex);
        sb.append(", depositPaid=");
        sb.append(depositPaid);
        sb.append(", oldPlanIndex=");
        sb.append(oldPlanIndex);
        sb.append(", passwordEncryptionMethod=");
        sb.append(passwordEncryptionMethod);
        sb.append(", enableSelfCare=");
        sb.append(enableSelfCare);
        sb.append(", forceChangePassword=");
        sb.append(forceChangePassword);
        sb.append(", itemizedBill=");
        sb.append(itemizedBill);
        sb.append(", barringStatus=");
        sb.append(barringStatus);
        sb.append(", suspensionEnd=");
        sb.append(suspensionEnd);
        sb.append(", usertokens=");
        sb.append(usertokens);
        sb.append(", hotLineStatus=");
        sb.append(hotLineStatus);
        sb.append(", dunningActionStatus=");
        sb.append(dunningActionStatus);
        sb.append(", balanceTriggerThresholdsDn=");
        sb.append(balanceTriggerThresholdsDn);
        sb.append(", customField1=");
        sb.append(customField1);
        sb.append(", customField2=");
        sb.append(customField2);
        sb.append(", customField3=");
        sb.append(customField3);
        sb.append(", customField4=");
        sb.append(customField4);
        sb.append(", customField5=");
        sb.append(customField5);
        sb.append(", customField6=");
        sb.append(customField6);
        sb.append(", customField7=");
        sb.append(customField7);
        sb.append(", customField8=");
        sb.append(customField8);
        sb.append(", customField9=");
        sb.append(customField9);
        sb.append(", customField10=");
        sb.append(customField10);
        sb.append(", customNumField1=");
        sb.append(customNumField1);
        sb.append(", customNumField2=");
        sb.append(customNumField2);
        sb.append(", customNumField3=");
        sb.append(customNumField3);
        sb.append(", customNumField4=");
        sb.append(customNumField4);
        sb.append(", customNumField5=");
        sb.append(customNumField5);
        sb.append(", lastModify=");
        sb.append(lastModify);
        sb.append(", firstLogon=");
        sb.append(firstLogon);
        sb.append(", lastLoginTime=");
        sb.append(lastLoginTime);
        sb.append(", ratingTokens=");
        sb.append(ratingTokens);
        sb.append(", discountPolicyIndex=");
        sb.append(discountPolicyIndex);
        sb.append(", accountStatus=");
        sb.append(accountStatus);
        sb.append(", accountStatusDate=");
        sb.append(accountStatusDate);
        sb.append(", firstActivationDate=");
        sb.append(firstActivationDate);
        sb.append(", prorateCoefficient=");
        sb.append(prorateCoefficient);
        sb.append(", maxDebt=");
        sb.append(maxDebt);
        sb.append(", paymentType=");
        sb.append(paymentType);
        sb.append(", lockOutReason=");
        sb.append(lockOutReason);
        sb.append(", contractIndex=");
        sb.append(contractIndex);
        sb.append(", purchaseContractDate=");
        sb.append(purchaseContractDate);
        sb.append(", pin=");
        sb.append(pin);
        sb.append(", deviceToken=");
        sb.append(deviceToken);
        sb.append(", pushNotificationToken=");
        sb.append(pushNotificationToken);
        sb.append(", mauticId=");
        sb.append(mauticId);
        sb.append(", referralBonusNotification=");
        sb.append(referralBonusNotification);
        sb.append(", AutoTopup=");
        sb.append(AutoTopup);
        sb.append(", AutoTopAssociatedServiceOption=");
        sb.append(AutoTopAssociatedServiceOption);
        sb.append(", frequencyPeriod=");
        sb.append(frequencyPeriod);
        sb.append(", frequency=");
        sb.append(frequency);
        sb.append(", nextUpcomingTopupDate=");
        sb.append(nextUpcomingTopupDate);
        sb.append(", isAffiliate=");
        sb.append(isAffiliate);
        sb.append(", CustomDate1=");
        sb.append(CustomDate1);
        sb.append(", CustomDate2=");
        sb.append(CustomDate2);
        sb.append(", referralDiscountProcessed=");
        sb.append(referralDiscountProcessed);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Subscriber toEntityModel()
    {
        SubscriberImpl subscriberImpl = new SubscriberImpl();
        subscriberImpl.setCompanyId(companyId);
        subscriberImpl.setSubscriberIndex(subscriberIndex);
        if (subscriberId == null)
        {
            subscriberImpl.setSubscriberId("");
        }
        else
        {
            subscriberImpl.setSubscriberId(subscriberId);
        }
        if (location == null)
        {
            subscriberImpl.setLocation("");
        }
        else
        {
            subscriberImpl.setLocation(location);
        }
        subscriberImpl.setEncryptedPassword(encryptedPassword);
        if (expiryDate == Long.MIN_VALUE)
        {
            subscriberImpl.setExpiryDate(null);
        }
        else
        {
            subscriberImpl.setExpiryDate(new Date(expiryDate));
        }
        if (startDate == Long.MIN_VALUE)
        {
            subscriberImpl.setStartDate(null);
        }
        else
        {
            subscriberImpl.setStartDate(new Date(startDate));
        }
        if (suspendDate == Long.MIN_VALUE)
        {
            subscriberImpl.setSuspendDate(null);
        }
        else
        {
            subscriberImpl.setSuspendDate(new Date(suspendDate));
        }
        subscriberImpl.setUserActive(userActive);
        subscriberImpl.setBillingPolicyIndex(billingPolicyIndex);
        subscriberImpl.setUserPaymentBalance(userPaymentBalance);
        subscriberImpl.setLockout(lockout);
        if (lockoutTime == Long.MIN_VALUE)
        {
            subscriberImpl.setLockoutTime(null);
        }
        else
        {
            subscriberImpl.setLockoutTime(new Date(lockoutTime));
        }
        subscriberImpl.setLockoutCount(lockoutCount);
        if (gracePeriodExpiration == Long.MIN_VALUE)
        {
            subscriberImpl.setGracePeriodExpiration(null);
        }
        else
        {
            subscriberImpl.setGracePeriodExpiration(new Date(gracePeriodExpiration));
        }
        subscriberImpl.setGracePeriodDays(gracePeriodDays);
        subscriberImpl.setReferralCount(referralCount);
        subscriberImpl.setReferredByUserIndex(referredByUserIndex);
        subscriberImpl.setBillingCycle(billingCycle);
        subscriberImpl.setPIndex(PIndex);
        subscriberImpl.setDepositPaid(depositPaid);
        subscriberImpl.setOldPlanIndex(oldPlanIndex);
        subscriberImpl.setPasswordEncryptionMethod(passwordEncryptionMethod);
        subscriberImpl.setEnableSelfCare(enableSelfCare);
        subscriberImpl.setForceChangePassword(forceChangePassword);
        subscriberImpl.setItemizedBill(itemizedBill);
        subscriberImpl.setBarringStatus(barringStatus);
        if (suspensionEnd == Long.MIN_VALUE)
        {
            subscriberImpl.setSuspensionEnd(null);
        }
        else
        {
            subscriberImpl.setSuspensionEnd(new Date(suspensionEnd));
        }
        if (usertokens == null)
        {
            subscriberImpl.setUsertokens("");
        }
        else
        {
            subscriberImpl.setUsertokens(usertokens);
        }
        subscriberImpl.setHotLineStatus(hotLineStatus);
        subscriberImpl.setDunningActionStatus(dunningActionStatus);
        if (balanceTriggerThresholdsDn == null)
        {
            subscriberImpl.setBalanceTriggerThresholdsDn("");
        }
        else
        {
            subscriberImpl.setBalanceTriggerThresholdsDn(balanceTriggerThresholdsDn);
        }
        if (customField1 == null)
        {
            subscriberImpl.setCustomField1("");
        }
        else
        {
            subscriberImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            subscriberImpl.setCustomField2("");
        }
        else
        {
            subscriberImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            subscriberImpl.setCustomField3("");
        }
        else
        {
            subscriberImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            subscriberImpl.setCustomField4("");
        }
        else
        {
            subscriberImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            subscriberImpl.setCustomField5("");
        }
        else
        {
            subscriberImpl.setCustomField5(customField5);
        }
        if (customField6 == null)
        {
            subscriberImpl.setCustomField6("");
        }
        else
        {
            subscriberImpl.setCustomField6(customField6);
        }
        if (customField7 == null)
        {
            subscriberImpl.setCustomField7("");
        }
        else
        {
            subscriberImpl.setCustomField7(customField7);
        }
        if (customField8 == null)
        {
            subscriberImpl.setCustomField8("");
        }
        else
        {
            subscriberImpl.setCustomField8(customField8);
        }
        if (customField9 == null)
        {
            subscriberImpl.setCustomField9("");
        }
        else
        {
            subscriberImpl.setCustomField9(customField9);
        }
        if (customField10 == null)
        {
            subscriberImpl.setCustomField10("");
        }
        else
        {
            subscriberImpl.setCustomField10(customField10);
        }
        subscriberImpl.setCustomNumField1(customNumField1);
        subscriberImpl.setCustomNumField2(customNumField2);
        subscriberImpl.setCustomNumField3(customNumField3);
        subscriberImpl.setCustomNumField4(customNumField4);
        subscriberImpl.setCustomNumField5(customNumField5);
        if (lastModify == Long.MIN_VALUE)
        {
            subscriberImpl.setLastModify(null);
        }
        else
        {
            subscriberImpl.setLastModify(new Date(lastModify));
        }
        if (firstLogon == Long.MIN_VALUE)
        {
            subscriberImpl.setFirstLogon(null);
        }
        else
        {
            subscriberImpl.setFirstLogon(new Date(firstLogon));
        }
        if (lastLoginTime == Long.MIN_VALUE)
        {
            subscriberImpl.setLastLoginTime(null);
        }
        else
        {
            subscriberImpl.setLastLoginTime(new Date(lastLoginTime));
        }
        if (ratingTokens == null)
        {
            subscriberImpl.setRatingTokens("");
        }
        else
        {
            subscriberImpl.setRatingTokens(ratingTokens);
        }
        subscriberImpl.setDiscountPolicyIndex(discountPolicyIndex);
        subscriberImpl.setAccountStatus(accountStatus);
        if (accountStatusDate == Long.MIN_VALUE)
        {
            subscriberImpl.setAccountStatusDate(null);
        }
        else
        {
            subscriberImpl.setAccountStatusDate(new Date(accountStatusDate));
        }
        if (firstActivationDate == Long.MIN_VALUE)
        {
            subscriberImpl.setFirstActivationDate(null);
        }
        else
        {
            subscriberImpl.setFirstActivationDate(new Date(firstActivationDate));
        }
        subscriberImpl.setProrateCoefficient(prorateCoefficient);
        subscriberImpl.setMaxDebt(maxDebt);
        subscriberImpl.setPaymentType(paymentType);
        if (lockOutReason == null)
        {
            subscriberImpl.setLockOutReason("");
        }
        else
        {
            subscriberImpl.setLockOutReason(lockOutReason);
        }
        subscriberImpl.setContractIndex(contractIndex);
        if (purchaseContractDate == Long.MIN_VALUE)
        {
            subscriberImpl.setPurchaseContractDate(null);
        }
        else
        {
            subscriberImpl.setPurchaseContractDate(new Date(purchaseContractDate));
        }
        if (pin == null)
        {
            subscriberImpl.setPin("");
        }
        else
        {
            subscriberImpl.setPin(pin);
        }
        if (deviceToken == null)
        {
            subscriberImpl.setDeviceToken("");
        }
        else
        {
            subscriberImpl.setDeviceToken(deviceToken);
        }
        if (pushNotificationToken == null)
        {
            subscriberImpl.setPushNotificationToken("");
        }
        else
        {
            subscriberImpl.setPushNotificationToken(pushNotificationToken);
        }
        subscriberImpl.setMauticId(mauticId);
        subscriberImpl.setReferralBonusNotification(referralBonusNotification);
        subscriberImpl.setAutoTopup(AutoTopup);
        if (AutoTopAssociatedServiceOption == null)
        {
            subscriberImpl.setAutoTopAssociatedServiceOption("");
        }
        else
        {
            subscriberImpl.setAutoTopAssociatedServiceOption(AutoTopAssociatedServiceOption);
        }
        subscriberImpl.setFrequencyPeriod(frequencyPeriod);
        subscriberImpl.setFrequency(frequency);
        if (nextUpcomingTopupDate == Long.MIN_VALUE)
        {
            subscriberImpl.setNextUpcomingTopupDate(null);
        }
        else
        {
            subscriberImpl.setNextUpcomingTopupDate(new Date(nextUpcomingTopupDate));
        }
        subscriberImpl.setIsAffiliate(isAffiliate);
        if (CustomDate1 == Long.MIN_VALUE)
        {
            subscriberImpl.setCustomDate1(null);
        }
        else
        {
            subscriberImpl.setCustomDate1(new Date(CustomDate1));
        }
        if (CustomDate2 == Long.MIN_VALUE)
        {
            subscriberImpl.setCustomDate2(null);
        }
        else
        {
            subscriberImpl.setCustomDate2(new Date(CustomDate2));
        }
        subscriberImpl.setReferralDiscountProcessed(referralDiscountProcessed);
        subscriberImpl.resetOriginalValues();
        return subscriberImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        subscriberIndex = objectInput.readLong();
        subscriberId = objectInput.readUTF();
        location = objectInput.readUTF();
        encryptedPassword = objectInput.readUTF();
        expiryDate = objectInput.readLong();
        startDate = objectInput.readLong();
        suspendDate = objectInput.readLong();
        userActive = objectInput.readBoolean();
        billingPolicyIndex = objectInput.readLong();
        userPaymentBalance = objectInput.readDouble();
        lockout = objectInput.readBoolean();
        lockoutTime = objectInput.readLong();
        lockoutCount = objectInput.readInt();
        gracePeriodExpiration = objectInput.readLong();
        gracePeriodDays = objectInput.readInt();
        referralCount = objectInput.readInt();
        referredByUserIndex = objectInput.readInt();
        billingCycle = objectInput.readInt();
        PIndex = objectInput.readLong();
        depositPaid = objectInput.readDouble();
        oldPlanIndex = objectInput.readLong();
        passwordEncryptionMethod = objectInput.readInt();
        enableSelfCare = objectInput.readBoolean();
        forceChangePassword = objectInput.readBoolean();
        itemizedBill = objectInput.readBoolean();
        barringStatus = objectInput.readInt();
        suspensionEnd = objectInput.readLong();
        usertokens = objectInput.readUTF();
        hotLineStatus = objectInput.readInt();
        dunningActionStatus = objectInput.readInt();
        balanceTriggerThresholdsDn = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customField6 = objectInput.readUTF();
        customField7 = objectInput.readUTF();
        customField8 = objectInput.readUTF();
        customField9 = objectInput.readUTF();
        customField10 = objectInput.readUTF();
        customNumField1 = objectInput.readDouble();
        customNumField2 = objectInput.readDouble();
        customNumField3 = objectInput.readDouble();
        customNumField4 = objectInput.readDouble();
        customNumField5 = objectInput.readDouble();
        lastModify = objectInput.readLong();
        firstLogon = objectInput.readLong();
        lastLoginTime = objectInput.readLong();
        ratingTokens = objectInput.readUTF();
        discountPolicyIndex = objectInput.readUTF();
        accountStatus = objectInput.readInt();
        accountStatusDate = objectInput.readLong();
        firstActivationDate = objectInput.readLong();
        prorateCoefficient = objectInput.readDouble();
        maxDebt = objectInput.readLong();
        paymentType = objectInput.readInt();
        lockOutReason = objectInput.readUTF();
        contractIndex = objectInput.readLong();
        purchaseContractDate = objectInput.readLong();
        pin = objectInput.readUTF();
        deviceToken = objectInput.readUTF();
        pushNotificationToken = objectInput.readUTF();
        mauticId = objectInput.readLong();
        referralBonusNotification = objectInput.readInt();
        AutoTopup = objectInput.readInt();
        AutoTopAssociatedServiceOption = objectInput.readUTF();
        frequencyPeriod = objectInput.readInt();
        frequency = objectInput.readInt();
        nextUpcomingTopupDate = objectInput.readLong();
        isAffiliate = objectInput.readBoolean();
        CustomDate1 = objectInput.readLong();
        CustomDate2 = objectInput.readLong();
        referralDiscountProcessed = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(subscriberIndex);
        if (subscriberId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberId);
        }
        if (location == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(location);
        }
        if (encryptedPassword == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(encryptedPassword);
        }
        objectOutput.writeLong(expiryDate);
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(suspendDate);
        objectOutput.writeBoolean(userActive);
        objectOutput.writeLong(billingPolicyIndex);
        objectOutput.writeDouble(userPaymentBalance);
        objectOutput.writeBoolean(lockout);
        objectOutput.writeLong(lockoutTime);
        objectOutput.writeInt(lockoutCount);
        objectOutput.writeLong(gracePeriodExpiration);
        objectOutput.writeInt(gracePeriodDays);
        objectOutput.writeInt(referralCount);
        objectOutput.writeInt(referredByUserIndex);
        objectOutput.writeInt(billingCycle);
        objectOutput.writeLong(PIndex);
        objectOutput.writeDouble(depositPaid);
        objectOutput.writeLong(oldPlanIndex);
        objectOutput.writeInt(passwordEncryptionMethod);
        objectOutput.writeBoolean(enableSelfCare);
        objectOutput.writeBoolean(forceChangePassword);
        objectOutput.writeBoolean(itemizedBill);
        objectOutput.writeInt(barringStatus);
        objectOutput.writeLong(suspensionEnd);
        if (usertokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(usertokens);
        }
        objectOutput.writeInt(hotLineStatus);
        objectOutput.writeInt(dunningActionStatus);
        if (balanceTriggerThresholdsDn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(balanceTriggerThresholdsDn);
        }
        if (customField1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField1);
        }
        if (customField2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField2);
        }
        if (customField3 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField3);
        }
        if (customField4 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField4);
        }
        if (customField5 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField5);
        }
        if (customField6 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField6);
        }
        if (customField7 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField7);
        }
        if (customField8 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField8);
        }
        if (customField9 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField9);
        }
        if (customField10 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customField10);
        }
        objectOutput.writeDouble(customNumField1);
        objectOutput.writeDouble(customNumField2);
        objectOutput.writeDouble(customNumField3);
        objectOutput.writeDouble(customNumField4);
        objectOutput.writeDouble(customNumField5);
        objectOutput.writeLong(lastModify);
        objectOutput.writeLong(firstLogon);
        objectOutput.writeLong(lastLoginTime);
        if (ratingTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ratingTokens);
        }
        if (discountPolicyIndex == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(discountPolicyIndex);
        }
        objectOutput.writeInt(accountStatus);
        objectOutput.writeLong(accountStatusDate);
        objectOutput.writeLong(firstActivationDate);
        objectOutput.writeDouble(prorateCoefficient);
        objectOutput.writeLong(maxDebt);
        objectOutput.writeInt(paymentType);
        if (lockOutReason == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(lockOutReason);
        }
        objectOutput.writeLong(contractIndex);
        objectOutput.writeLong(purchaseContractDate);
        if (pin == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pin);
        }
        if (deviceToken == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(deviceToken);
        }
        if (pushNotificationToken == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pushNotificationToken);
        }
        objectOutput.writeLong(mauticId);
        objectOutput.writeInt(referralBonusNotification);
        objectOutput.writeInt(AutoTopup);
        if (AutoTopAssociatedServiceOption == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(AutoTopAssociatedServiceOption);
        }
        objectOutput.writeInt(frequencyPeriod);
        objectOutput.writeInt(frequency);
        objectOutput.writeLong(nextUpcomingTopupDate);
        objectOutput.writeBoolean(isAffiliate);
        objectOutput.writeLong(CustomDate1);
        objectOutput.writeLong(CustomDate2);
        objectOutput.writeInt(referralDiscountProcessed);
    }

    public long companyId;
    public long subscriberIndex;
    public String subscriberId;
    public String location;
    public String encryptedPassword;
    public long expiryDate;
    public long startDate;
    public long suspendDate;
    public boolean userActive;
    public long billingPolicyIndex;
    public double userPaymentBalance;
    public boolean lockout;
    public long lockoutTime;
    public int lockoutCount;
    public long gracePeriodExpiration;
    public int gracePeriodDays;
    public int referralCount;
    public int referredByUserIndex;
    public int billingCycle;
    public long PIndex;
    public double depositPaid;
    public long oldPlanIndex;
    public int passwordEncryptionMethod;
    public boolean enableSelfCare;
    public boolean forceChangePassword;
    public boolean itemizedBill;
    public int barringStatus;
    public long suspensionEnd;
    public String usertokens;
    public int hotLineStatus;
    public int dunningActionStatus;
    public String balanceTriggerThresholdsDn;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public String customField6;
    public String customField7;
    public String customField8;
    public String customField9;
    public String customField10;
    public double customNumField1;
    public double customNumField2;
    public double customNumField3;
    public double customNumField4;
    public double customNumField5;
    public long lastModify;
    public long firstLogon;
    public long lastLoginTime;
    public String ratingTokens;
    public String discountPolicyIndex;
    public int accountStatus;
    public long accountStatusDate;
    public long firstActivationDate;
    public double prorateCoefficient;
    public long maxDebt;
    public int paymentType;
    public String lockOutReason;
    public long contractIndex;
    public long purchaseContractDate;
    public String pin;
    public String deviceToken;
    public String pushNotificationToken;
    public long mauticId;
    public int referralBonusNotification;
    public int AutoTopup;
    public String AutoTopAssociatedServiceOption;
    public int frequencyPeriod;
    public int frequency;
    public long nextUpcomingTopupDate;
    public boolean isAffiliate;
    public long CustomDate1;
    public long CustomDate2;
    public int referralDiscountProcessed;
}