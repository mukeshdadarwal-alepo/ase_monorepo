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
package com.alepo.se.crm.archive.model.impl;

import com.alepo.se.crm.archive.model.SubscriberHistory;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SubscriberHistory in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriberHistoryCacheModel implements CacheModel<SubscriberHistory>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriberHistoryCacheModel))
        {
            return false;
        }
        SubscriberHistoryCacheModel subscriberHistoryCacheModel = (SubscriberHistoryCacheModel) object;
        if (userIndex == subscriberHistoryCacheModel.userIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, userIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(153);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", historyDate=");
        sb.append(historyDate);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", userId=");
        sb.append(userId);
        sb.append(", password=");
        sb.append(password);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", suspendDate=");
        sb.append(suspendDate);
        sb.append(", userActive=");
        sb.append(userActive);
        sb.append(", referralDiscountProcessed=");
        sb.append(referralDiscountProcessed);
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
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", depositPaid=");
        sb.append(depositPaid);
        sb.append(", oldPlanIndex=");
        sb.append(oldPlanIndex);
        sb.append(", passwordEncryptionMethod=");
        sb.append(passwordEncryptionMethod);
        sb.append(", usertokens=");
        sb.append(usertokens);
        sb.append(", enableSelfCare=");
        sb.append(enableSelfCare);
        sb.append(", forceChangePassword=");
        sb.append(forceChangePassword);
        sb.append(", suspensionEndDate=");
        sb.append(suspensionEndDate);
        sb.append(", hotLineStatus=");
        sb.append(hotLineStatus);
        sb.append(", barringStatus=");
        sb.append(barringStatus);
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
        sb.append(", lastLoginTime=");
        sb.append(lastLoginTime);
        sb.append(", firstLogon=");
        sb.append(firstLogon);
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
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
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
        sb.append(", location=");
        sb.append(location);
        sb.append(", prorateCoefficient=");
        sb.append(prorateCoefficient);
        sb.append(", paymentType=");
        sb.append(paymentType);
        sb.append(", maxDebt=");
        sb.append(maxDebt);
        sb.append(", lockOutReason=");
        sb.append(lockOutReason);
        sb.append(", contractIndex=");
        sb.append(contractIndex);
        sb.append(", purchaseContractDate=");
        sb.append(purchaseContractDate);
        sb.append(", dunningActionStatus=");
        sb.append(dunningActionStatus);
        sb.append(", pin=");
        sb.append(pin);
        sb.append(", deviceToken=");
        sb.append(deviceToken);
        sb.append(", pushNotificationToken=");
        sb.append(pushNotificationToken);
        sb.append(", itemizedBill=");
        sb.append(itemizedBill);
        sb.append(", mauticId=");
        sb.append(mauticId);
        sb.append(", referralBonusNotification=");
        sb.append(referralBonusNotification);
        sb.append(", AutoTopAssociatedServiceOption=");
        sb.append(AutoTopAssociatedServiceOption);
        sb.append(", AutoTopup=");
        sb.append(AutoTopup);
        sb.append(", frequencyPeriod=");
        sb.append(frequencyPeriod);
        sb.append(", frequency=");
        sb.append(frequency);
        sb.append(", nextUpcomingTopupDate=");
        sb.append(nextUpcomingTopupDate);
        sb.append(", isAffiliate=");
        sb.append(isAffiliate);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SubscriberHistory toEntityModel()
    {
        SubscriberHistoryImpl subscriberHistoryImpl = new SubscriberHistoryImpl();
        subscriberHistoryImpl.setCompanyId(companyId);
        if (historyDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setHistoryDate(null);
        }
        else
        {
            subscriberHistoryImpl.setHistoryDate(new Date(historyDate));
        }
        subscriberHistoryImpl.setUserIndex(userIndex);
        if (userId == null)
        {
            subscriberHistoryImpl.setUserId("");
        }
        else
        {
            subscriberHistoryImpl.setUserId(userId);
        }
        if (password == null)
        {
            subscriberHistoryImpl.setPassword("");
        }
        else
        {
            subscriberHistoryImpl.setPassword(password);
        }
        if (startDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setStartDate(null);
        }
        else
        {
            subscriberHistoryImpl.setStartDate(new Date(startDate));
        }
        if (expiryDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setExpiryDate(null);
        }
        else
        {
            subscriberHistoryImpl.setExpiryDate(new Date(expiryDate));
        }
        if (suspendDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setSuspendDate(null);
        }
        else
        {
            subscriberHistoryImpl.setSuspendDate(new Date(suspendDate));
        }
        subscriberHistoryImpl.setUserActive(userActive);
        subscriberHistoryImpl.setReferralDiscountProcessed(referralDiscountProcessed);
        subscriberHistoryImpl.setBillingPolicyIndex(billingPolicyIndex);
        subscriberHistoryImpl.setUserPaymentBalance(userPaymentBalance);
        subscriberHistoryImpl.setLockout(lockout);
        if (lockoutTime == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setLockoutTime(null);
        }
        else
        {
            subscriberHistoryImpl.setLockoutTime(new Date(lockoutTime));
        }
        subscriberHistoryImpl.setLockoutCount(lockoutCount);
        if (gracePeriodExpiration == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setGracePeriodExpiration(null);
        }
        else
        {
            subscriberHistoryImpl.setGracePeriodExpiration(new Date(gracePeriodExpiration));
        }
        subscriberHistoryImpl.setGracePeriodDays(gracePeriodDays);
        subscriberHistoryImpl.setReferralCount(referralCount);
        subscriberHistoryImpl.setReferredByUserIndex(referredByUserIndex);
        subscriberHistoryImpl.setBillingCycle(billingCycle);
        subscriberHistoryImpl.setPlanIndex(planIndex);
        subscriberHistoryImpl.setDepositPaid(depositPaid);
        subscriberHistoryImpl.setOldPlanIndex(oldPlanIndex);
        subscriberHistoryImpl.setPasswordEncryptionMethod(passwordEncryptionMethod);
        if (usertokens == null)
        {
            subscriberHistoryImpl.setUsertokens("");
        }
        else
        {
            subscriberHistoryImpl.setUsertokens(usertokens);
        }
        subscriberHistoryImpl.setEnableSelfCare(enableSelfCare);
        subscriberHistoryImpl.setForceChangePassword(forceChangePassword);
        if (suspensionEndDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setSuspensionEndDate(null);
        }
        else
        {
            subscriberHistoryImpl.setSuspensionEndDate(new Date(suspensionEndDate));
        }
        subscriberHistoryImpl.setHotLineStatus(hotLineStatus);
        subscriberHistoryImpl.setBarringStatus(barringStatus);
        if (balanceTriggerThresholdsDn == null)
        {
            subscriberHistoryImpl.setBalanceTriggerThresholdsDn("");
        }
        else
        {
            subscriberHistoryImpl.setBalanceTriggerThresholdsDn(balanceTriggerThresholdsDn);
        }
        if (customField1 == null)
        {
            subscriberHistoryImpl.setCustomField1("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            subscriberHistoryImpl.setCustomField2("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            subscriberHistoryImpl.setCustomField3("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            subscriberHistoryImpl.setCustomField4("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            subscriberHistoryImpl.setCustomField5("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField5(customField5);
        }
        subscriberHistoryImpl.setCustomNumField1(customNumField1);
        subscriberHistoryImpl.setCustomNumField2(customNumField2);
        subscriberHistoryImpl.setCustomNumField3(customNumField3);
        subscriberHistoryImpl.setCustomNumField4(customNumField4);
        subscriberHistoryImpl.setCustomNumField5(customNumField5);
        if (lastModify == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setLastModify(null);
        }
        else
        {
            subscriberHistoryImpl.setLastModify(new Date(lastModify));
        }
        if (lastLoginTime == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setLastLoginTime(null);
        }
        else
        {
            subscriberHistoryImpl.setLastLoginTime(new Date(lastLoginTime));
        }
        if (firstLogon == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setFirstLogon(null);
        }
        else
        {
            subscriberHistoryImpl.setFirstLogon(new Date(firstLogon));
        }
        if (customField6 == null)
        {
            subscriberHistoryImpl.setCustomField6("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField6(customField6);
        }
        if (customField7 == null)
        {
            subscriberHistoryImpl.setCustomField7("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField7(customField7);
        }
        if (customField8 == null)
        {
            subscriberHistoryImpl.setCustomField8("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField8(customField8);
        }
        if (customField9 == null)
        {
            subscriberHistoryImpl.setCustomField9("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField9(customField9);
        }
        if (customField10 == null)
        {
            subscriberHistoryImpl.setCustomField10("");
        }
        else
        {
            subscriberHistoryImpl.setCustomField10(customField10);
        }
        if (customDate1 == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setCustomDate1(null);
        }
        else
        {
            subscriberHistoryImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setCustomDate2(null);
        }
        else
        {
            subscriberHistoryImpl.setCustomDate2(new Date(customDate2));
        }
        if (ratingTokens == null)
        {
            subscriberHistoryImpl.setRatingTokens("");
        }
        else
        {
            subscriberHistoryImpl.setRatingTokens(ratingTokens);
        }
        subscriberHistoryImpl.setDiscountPolicyIndex(discountPolicyIndex);
        subscriberHistoryImpl.setAccountStatus(accountStatus);
        if (accountStatusDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setAccountStatusDate(null);
        }
        else
        {
            subscriberHistoryImpl.setAccountStatusDate(new Date(accountStatusDate));
        }
        if (firstActivationDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setFirstActivationDate(null);
        }
        else
        {
            subscriberHistoryImpl.setFirstActivationDate(new Date(firstActivationDate));
        }
        if (location == null)
        {
            subscriberHistoryImpl.setLocation("");
        }
        else
        {
            subscriberHistoryImpl.setLocation(location);
        }
        subscriberHistoryImpl.setProrateCoefficient(prorateCoefficient);
        subscriberHistoryImpl.setPaymentType(paymentType);
        subscriberHistoryImpl.setMaxDebt(maxDebt);
        if (lockOutReason == null)
        {
            subscriberHistoryImpl.setLockOutReason("");
        }
        else
        {
            subscriberHistoryImpl.setLockOutReason(lockOutReason);
        }
        subscriberHistoryImpl.setContractIndex(contractIndex);
        if (purchaseContractDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setPurchaseContractDate(null);
        }
        else
        {
            subscriberHistoryImpl.setPurchaseContractDate(new Date(purchaseContractDate));
        }
        subscriberHistoryImpl.setDunningActionStatus(dunningActionStatus);
        if (pin == null)
        {
            subscriberHistoryImpl.setPin("");
        }
        else
        {
            subscriberHistoryImpl.setPin(pin);
        }
        if (deviceToken == null)
        {
            subscriberHistoryImpl.setDeviceToken("");
        }
        else
        {
            subscriberHistoryImpl.setDeviceToken(deviceToken);
        }
        if (pushNotificationToken == null)
        {
            subscriberHistoryImpl.setPushNotificationToken("");
        }
        else
        {
            subscriberHistoryImpl.setPushNotificationToken(pushNotificationToken);
        }
        subscriberHistoryImpl.setItemizedBill(itemizedBill);
        subscriberHistoryImpl.setMauticId(mauticId);
        subscriberHistoryImpl.setReferralBonusNotification(referralBonusNotification);
        if (AutoTopAssociatedServiceOption == null)
        {
            subscriberHistoryImpl.setAutoTopAssociatedServiceOption("");
        }
        else
        {
            subscriberHistoryImpl.setAutoTopAssociatedServiceOption(AutoTopAssociatedServiceOption);
        }
        subscriberHistoryImpl.setAutoTopup(AutoTopup);
        subscriberHistoryImpl.setFrequencyPeriod(frequencyPeriod);
        subscriberHistoryImpl.setFrequency(frequency);
        if (nextUpcomingTopupDate == Long.MIN_VALUE)
        {
            subscriberHistoryImpl.setNextUpcomingTopupDate(null);
        }
        else
        {
            subscriberHistoryImpl.setNextUpcomingTopupDate(new Date(nextUpcomingTopupDate));
        }
        subscriberHistoryImpl.setIsAffiliate(isAffiliate);
        subscriberHistoryImpl.resetOriginalValues();
        return subscriberHistoryImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        historyDate = objectInput.readLong();
        userIndex = objectInput.readLong();
        userId = objectInput.readUTF();
        password = objectInput.readUTF();
        startDate = objectInput.readLong();
        expiryDate = objectInput.readLong();
        suspendDate = objectInput.readLong();
        userActive = objectInput.readBoolean();
        referralDiscountProcessed = objectInput.readInt();
        billingPolicyIndex = objectInput.readInt();
        userPaymentBalance = objectInput.readFloat();
        lockout = objectInput.readBoolean();
        lockoutTime = objectInput.readLong();
        lockoutCount = objectInput.readInt();
        gracePeriodExpiration = objectInput.readLong();
        gracePeriodDays = objectInput.readInt();
        referralCount = objectInput.readInt();
        referredByUserIndex = objectInput.readInt();
        billingCycle = objectInput.readInt();
        planIndex = objectInput.readInt();
        depositPaid = objectInput.readInt();
        oldPlanIndex = objectInput.readInt();
        passwordEncryptionMethod = objectInput.readInt();
        usertokens = objectInput.readUTF();
        enableSelfCare = objectInput.readBoolean();
        forceChangePassword = objectInput.readBoolean();
        suspensionEndDate = objectInput.readLong();
        hotLineStatus = objectInput.readInt();
        barringStatus = objectInput.readInt();
        balanceTriggerThresholdsDn = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readInt();
        customNumField2 = objectInput.readInt();
        customNumField3 = objectInput.readInt();
        customNumField4 = objectInput.readInt();
        customNumField5 = objectInput.readInt();
        lastModify = objectInput.readLong();
        lastLoginTime = objectInput.readLong();
        firstLogon = objectInput.readLong();
        customField6 = objectInput.readUTF();
        customField7 = objectInput.readUTF();
        customField8 = objectInput.readUTF();
        customField9 = objectInput.readUTF();
        customField10 = objectInput.readUTF();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        ratingTokens = objectInput.readUTF();
        discountPolicyIndex = objectInput.readUTF();
        accountStatus = objectInput.readInt();
        accountStatusDate = objectInput.readLong();
        firstActivationDate = objectInput.readLong();
        location = objectInput.readUTF();
        prorateCoefficient = objectInput.readDouble();
        paymentType = objectInput.readInt();
        maxDebt = objectInput.readLong();
        lockOutReason = objectInput.readUTF();
        contractIndex = objectInput.readLong();
        purchaseContractDate = objectInput.readLong();
        dunningActionStatus = objectInput.readLong();
        pin = objectInput.readUTF();
        deviceToken = objectInput.readUTF();
        pushNotificationToken = objectInput.readUTF();
        itemizedBill = objectInput.readBoolean();
        mauticId = objectInput.readLong();
        referralBonusNotification = objectInput.readInt();
        AutoTopAssociatedServiceOption = objectInput.readUTF();
        AutoTopup = objectInput.readInt();
        frequencyPeriod = objectInput.readInt();
        frequency = objectInput.readInt();
        nextUpcomingTopupDate = objectInput.readLong();
        isAffiliate = objectInput.readBoolean();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(historyDate);
        objectOutput.writeLong(userIndex);
        if (userId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(userId);
        }
        if (password == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(password);
        }
        objectOutput.writeLong(startDate);
        objectOutput.writeLong(expiryDate);
        objectOutput.writeLong(suspendDate);
        objectOutput.writeBoolean(userActive);
        objectOutput.writeInt(referralDiscountProcessed);
        objectOutput.writeInt(billingPolicyIndex);
        objectOutput.writeFloat(userPaymentBalance);
        objectOutput.writeBoolean(lockout);
        objectOutput.writeLong(lockoutTime);
        objectOutput.writeInt(lockoutCount);
        objectOutput.writeLong(gracePeriodExpiration);
        objectOutput.writeInt(gracePeriodDays);
        objectOutput.writeInt(referralCount);
        objectOutput.writeInt(referredByUserIndex);
        objectOutput.writeInt(billingCycle);
        objectOutput.writeInt(planIndex);
        objectOutput.writeInt(depositPaid);
        objectOutput.writeInt(oldPlanIndex);
        objectOutput.writeInt(passwordEncryptionMethod);
        if (usertokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(usertokens);
        }
        objectOutput.writeBoolean(enableSelfCare);
        objectOutput.writeBoolean(forceChangePassword);
        objectOutput.writeLong(suspensionEndDate);
        objectOutput.writeInt(hotLineStatus);
        objectOutput.writeInt(barringStatus);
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
        objectOutput.writeInt(customNumField1);
        objectOutput.writeInt(customNumField2);
        objectOutput.writeInt(customNumField3);
        objectOutput.writeInt(customNumField4);
        objectOutput.writeInt(customNumField5);
        objectOutput.writeLong(lastModify);
        objectOutput.writeLong(lastLoginTime);
        objectOutput.writeLong(firstLogon);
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
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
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
        if (location == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(location);
        }
        objectOutput.writeDouble(prorateCoefficient);
        objectOutput.writeInt(paymentType);
        objectOutput.writeLong(maxDebt);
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
        objectOutput.writeLong(dunningActionStatus);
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
        objectOutput.writeBoolean(itemizedBill);
        objectOutput.writeLong(mauticId);
        objectOutput.writeInt(referralBonusNotification);
        if (AutoTopAssociatedServiceOption == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(AutoTopAssociatedServiceOption);
        }
        objectOutput.writeInt(AutoTopup);
        objectOutput.writeInt(frequencyPeriod);
        objectOutput.writeInt(frequency);
        objectOutput.writeLong(nextUpcomingTopupDate);
        objectOutput.writeBoolean(isAffiliate);
    }

    public long companyId;
    public long historyDate;
    public long userIndex;
    public String userId;
    public String password;
    public long startDate;
    public long expiryDate;
    public long suspendDate;
    public boolean userActive;
    public int referralDiscountProcessed;
    public int billingPolicyIndex;
    public float userPaymentBalance;
    public boolean lockout;
    public long lockoutTime;
    public int lockoutCount;
    public long gracePeriodExpiration;
    public int gracePeriodDays;
    public int referralCount;
    public int referredByUserIndex;
    public int billingCycle;
    public int planIndex;
    public int depositPaid;
    public int oldPlanIndex;
    public int passwordEncryptionMethod;
    public String usertokens;
    public boolean enableSelfCare;
    public boolean forceChangePassword;
    public long suspensionEndDate;
    public int hotLineStatus;
    public int barringStatus;
    public String balanceTriggerThresholdsDn;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public int customNumField1;
    public int customNumField2;
    public int customNumField3;
    public int customNumField4;
    public int customNumField5;
    public long lastModify;
    public long lastLoginTime;
    public long firstLogon;
    public String customField6;
    public String customField7;
    public String customField8;
    public String customField9;
    public String customField10;
    public long customDate1;
    public long customDate2;
    public String ratingTokens;
    public String discountPolicyIndex;
    public int accountStatus;
    public long accountStatusDate;
    public long firstActivationDate;
    public String location;
    public double prorateCoefficient;
    public int paymentType;
    public long maxDebt;
    public String lockOutReason;
    public long contractIndex;
    public long purchaseContractDate;
    public long dunningActionStatus;
    public String pin;
    public String deviceToken;
    public String pushNotificationToken;
    public boolean itemizedBill;
    public long mauticId;
    public int referralBonusNotification;
    public String AutoTopAssociatedServiceOption;
    public int AutoTopup;
    public int frequencyPeriod;
    public int frequency;
    public long nextUpcomingTopupDate;
    public boolean isAffiliate;
}