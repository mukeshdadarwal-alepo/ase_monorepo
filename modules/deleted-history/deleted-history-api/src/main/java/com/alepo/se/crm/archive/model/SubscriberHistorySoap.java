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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.archive.service.http.SubscriberHistoryServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriberHistorySoap implements Serializable
{

    public static SubscriberHistorySoap toSoapModel(SubscriberHistory model)
    {
        SubscriberHistorySoap soapModel = new SubscriberHistorySoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setHistoryDate(model.getHistoryDate());
        soapModel.setUserIndex(model.getUserIndex());
        soapModel.setUserId(model.getUserId());
        soapModel.setPassword(model.getPassword());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setExpiryDate(model.getExpiryDate());
        soapModel.setSuspendDate(model.getSuspendDate());
        soapModel.setUserActive(model.isUserActive());
        soapModel.setReferralDiscountProcessed(model.getReferralDiscountProcessed());
        soapModel.setBillingPolicyIndex(model.getBillingPolicyIndex());
        soapModel.setUserPaymentBalance(model.getUserPaymentBalance());
        soapModel.setLockout(model.isLockout());
        soapModel.setLockoutTime(model.getLockoutTime());
        soapModel.setLockoutCount(model.getLockoutCount());
        soapModel.setGracePeriodExpiration(model.getGracePeriodExpiration());
        soapModel.setGracePeriodDays(model.getGracePeriodDays());
        soapModel.setReferralCount(model.getReferralCount());
        soapModel.setReferredByUserIndex(model.getReferredByUserIndex());
        soapModel.setBillingCycle(model.getBillingCycle());
        soapModel.setPlanIndex(model.getPlanIndex());
        soapModel.setDepositPaid(model.getDepositPaid());
        soapModel.setOldPlanIndex(model.getOldPlanIndex());
        soapModel.setPasswordEncryptionMethod(model.getPasswordEncryptionMethod());
        soapModel.setUsertokens(model.getUsertokens());
        soapModel.setEnableSelfCare(model.isEnableSelfCare());
        soapModel.setForceChangePassword(model.isForceChangePassword());
        soapModel.setSuspensionEndDate(model.getSuspensionEndDate());
        soapModel.setHotLineStatus(model.getHotLineStatus());
        soapModel.setBarringStatus(model.getBarringStatus());
        soapModel.setBalanceTriggerThresholdsDn(model.getBalanceTriggerThresholdsDn());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setLastModify(model.getLastModify());
        soapModel.setLastLoginTime(model.getLastLoginTime());
        soapModel.setFirstLogon(model.getFirstLogon());
        soapModel.setCustomField6(model.getCustomField6());
        soapModel.setCustomField7(model.getCustomField7());
        soapModel.setCustomField8(model.getCustomField8());
        soapModel.setCustomField9(model.getCustomField9());
        soapModel.setCustomField10(model.getCustomField10());
        soapModel.setCustomDate1(model.getCustomDate1());
        soapModel.setCustomDate2(model.getCustomDate2());
        soapModel.setRatingTokens(model.getRatingTokens());
        soapModel.setDiscountPolicyIndex(model.getDiscountPolicyIndex());
        soapModel.setAccountStatus(model.getAccountStatus());
        soapModel.setAccountStatusDate(model.getAccountStatusDate());
        soapModel.setFirstActivationDate(model.getFirstActivationDate());
        soapModel.setLocation(model.getLocation());
        soapModel.setProrateCoefficient(model.getProrateCoefficient());
        soapModel.setPaymentType(model.getPaymentType());
        soapModel.setMaxDebt(model.getMaxDebt());
        soapModel.setLockOutReason(model.getLockOutReason());
        soapModel.setContractIndex(model.getContractIndex());
        soapModel.setPurchaseContractDate(model.getPurchaseContractDate());
        soapModel.setDunningActionStatus(model.getDunningActionStatus());
        soapModel.setPin(model.getPin());
        soapModel.setDeviceToken(model.getDeviceToken());
        soapModel.setPushNotificationToken(model.getPushNotificationToken());
        soapModel.setItemizedBill(model.isItemizedBill());
        soapModel.setMauticId(model.getMauticId());
        soapModel.setReferralBonusNotification(model.getReferralBonusNotification());
        soapModel.setAutoTopAssociatedServiceOption(model.getAutoTopAssociatedServiceOption());
        soapModel.setAutoTopup(model.getAutoTopup());
        soapModel.setFrequencyPeriod(model.getFrequencyPeriod());
        soapModel.setFrequency(model.getFrequency());
        soapModel.setNextUpcomingTopupDate(model.getNextUpcomingTopupDate());
        soapModel.setIsAffiliate(model.isIsAffiliate());
        return soapModel;
    }


    public static SubscriberHistorySoap[] toSoapModels(SubscriberHistory[] models)
    {
        SubscriberHistorySoap[] soapModels = new SubscriberHistorySoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriberHistorySoap[][] toSoapModels(SubscriberHistory[][] models)
    {
        SubscriberHistorySoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriberHistorySoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriberHistorySoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriberHistorySoap[] toSoapModels(List<SubscriberHistory> models)
    {
        List<SubscriberHistorySoap> soapModels = new ArrayList<SubscriberHistorySoap>(models.size());
        for (SubscriberHistory model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriberHistorySoap[soapModels.size()]);
    }


    public SubscriberHistorySoap()
    {
    }


    public long getPrimaryKey()
    {
        return _userIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setUserIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public Date getHistoryDate()
    {
        return _historyDate;
    }


    public void setHistoryDate(Date historyDate)
    {
        _historyDate = historyDate;
    }


    public long getUserIndex()
    {
        return _userIndex;
    }


    public void setUserIndex(long userIndex)
    {
        _userIndex = userIndex;
    }


    public String getUserId()
    {
        return _userId;
    }


    public void setUserId(String userId)
    {
        _userId = userId;
    }


    public String getPassword()
    {
        return _password;
    }


    public void setPassword(String password)
    {
        _password = password;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public Date getExpiryDate()
    {
        return _expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        _expiryDate = expiryDate;
    }


    public Date getSuspendDate()
    {
        return _suspendDate;
    }


    public void setSuspendDate(Date suspendDate)
    {
        _suspendDate = suspendDate;
    }


    public boolean getUserActive()
    {
        return _userActive;
    }


    public boolean isUserActive()
    {
        return _userActive;
    }


    public void setUserActive(boolean userActive)
    {
        _userActive = userActive;
    }


    public int getReferralDiscountProcessed()
    {
        return _referralDiscountProcessed;
    }


    public void setReferralDiscountProcessed(int referralDiscountProcessed)
    {
        _referralDiscountProcessed = referralDiscountProcessed;
    }


    public int getBillingPolicyIndex()
    {
        return _billingPolicyIndex;
    }


    public void setBillingPolicyIndex(int billingPolicyIndex)
    {
        _billingPolicyIndex = billingPolicyIndex;
    }


    public float getUserPaymentBalance()
    {
        return _userPaymentBalance;
    }


    public void setUserPaymentBalance(float userPaymentBalance)
    {
        _userPaymentBalance = userPaymentBalance;
    }


    public boolean getLockout()
    {
        return _lockout;
    }


    public boolean isLockout()
    {
        return _lockout;
    }


    public void setLockout(boolean lockout)
    {
        _lockout = lockout;
    }


    public Date getLockoutTime()
    {
        return _lockoutTime;
    }


    public void setLockoutTime(Date lockoutTime)
    {
        _lockoutTime = lockoutTime;
    }


    public int getLockoutCount()
    {
        return _lockoutCount;
    }


    public void setLockoutCount(int lockoutCount)
    {
        _lockoutCount = lockoutCount;
    }


    public Date getGracePeriodExpiration()
    {
        return _gracePeriodExpiration;
    }


    public void setGracePeriodExpiration(Date gracePeriodExpiration)
    {
        _gracePeriodExpiration = gracePeriodExpiration;
    }


    public int getGracePeriodDays()
    {
        return _gracePeriodDays;
    }


    public void setGracePeriodDays(int gracePeriodDays)
    {
        _gracePeriodDays = gracePeriodDays;
    }


    public Integer getReferralCount()
    {
        return _referralCount;
    }


    public void setReferralCount(Integer referralCount)
    {
        _referralCount = referralCount;
    }


    public Integer getReferredByUserIndex()
    {
        return _referredByUserIndex;
    }


    public void setReferredByUserIndex(Integer referredByUserIndex)
    {
        _referredByUserIndex = referredByUserIndex;
    }


    public int getBillingCycle()
    {
        return _billingCycle;
    }


    public void setBillingCycle(int billingCycle)
    {
        _billingCycle = billingCycle;
    }


    public int getPlanIndex()
    {
        return _planIndex;
    }


    public void setPlanIndex(int planIndex)
    {
        _planIndex = planIndex;
    }


    public int getDepositPaid()
    {
        return _depositPaid;
    }


    public void setDepositPaid(int depositPaid)
    {
        _depositPaid = depositPaid;
    }


    public int getOldPlanIndex()
    {
        return _oldPlanIndex;
    }


    public void setOldPlanIndex(int oldPlanIndex)
    {
        _oldPlanIndex = oldPlanIndex;
    }


    public int getPasswordEncryptionMethod()
    {
        return _passwordEncryptionMethod;
    }


    public void setPasswordEncryptionMethod(int passwordEncryptionMethod)
    {
        _passwordEncryptionMethod = passwordEncryptionMethod;
    }


    public String getUsertokens()
    {
        return _usertokens;
    }


    public void setUsertokens(String usertokens)
    {
        _usertokens = usertokens;
    }


    public boolean getEnableSelfCare()
    {
        return _enableSelfCare;
    }


    public boolean isEnableSelfCare()
    {
        return _enableSelfCare;
    }


    public void setEnableSelfCare(boolean enableSelfCare)
    {
        _enableSelfCare = enableSelfCare;
    }


    public boolean getForceChangePassword()
    {
        return _forceChangePassword;
    }


    public boolean isForceChangePassword()
    {
        return _forceChangePassword;
    }


    public void setForceChangePassword(boolean forceChangePassword)
    {
        _forceChangePassword = forceChangePassword;
    }


    public Date getSuspensionEndDate()
    {
        return _suspensionEndDate;
    }


    public void setSuspensionEndDate(Date suspensionEndDate)
    {
        _suspensionEndDate = suspensionEndDate;
    }


    public int getHotLineStatus()
    {
        return _hotLineStatus;
    }


    public void setHotLineStatus(int hotLineStatus)
    {
        _hotLineStatus = hotLineStatus;
    }


    public int getBarringStatus()
    {
        return _barringStatus;
    }


    public void setBarringStatus(int barringStatus)
    {
        _barringStatus = barringStatus;
    }


    public String getBalanceTriggerThresholdsDn()
    {
        return _balanceTriggerThresholdsDn;
    }


    public void setBalanceTriggerThresholdsDn(String balanceTriggerThresholdsDn)
    {
        _balanceTriggerThresholdsDn = balanceTriggerThresholdsDn;
    }


    public String getCustomField1()
    {
        return _customField1;
    }


    public void setCustomField1(String customField1)
    {
        _customField1 = customField1;
    }


    public String getCustomField2()
    {
        return _customField2;
    }


    public void setCustomField2(String customField2)
    {
        _customField2 = customField2;
    }


    public String getCustomField3()
    {
        return _customField3;
    }


    public void setCustomField3(String customField3)
    {
        _customField3 = customField3;
    }


    public String getCustomField4()
    {
        return _customField4;
    }


    public void setCustomField4(String customField4)
    {
        _customField4 = customField4;
    }


    public String getCustomField5()
    {
        return _customField5;
    }


    public void setCustomField5(String customField5)
    {
        _customField5 = customField5;
    }


    public int getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(int customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public int getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(int customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public int getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(int customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public int getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(int customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public int getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(int customNumField5)
    {
        _customNumField5 = customNumField5;
    }


    public Date getLastModify()
    {
        return _lastModify;
    }


    public void setLastModify(Date lastModify)
    {
        _lastModify = lastModify;
    }


    public Date getLastLoginTime()
    {
        return _lastLoginTime;
    }


    public void setLastLoginTime(Date lastLoginTime)
    {
        _lastLoginTime = lastLoginTime;
    }


    public Date getFirstLogon()
    {
        return _firstLogon;
    }


    public void setFirstLogon(Date firstLogon)
    {
        _firstLogon = firstLogon;
    }


    public String getCustomField6()
    {
        return _customField6;
    }


    public void setCustomField6(String customField6)
    {
        _customField6 = customField6;
    }


    public String getCustomField7()
    {
        return _customField7;
    }


    public void setCustomField7(String customField7)
    {
        _customField7 = customField7;
    }


    public String getCustomField8()
    {
        return _customField8;
    }


    public void setCustomField8(String customField8)
    {
        _customField8 = customField8;
    }


    public String getCustomField9()
    {
        return _customField9;
    }


    public void setCustomField9(String customField9)
    {
        _customField9 = customField9;
    }


    public String getCustomField10()
    {
        return _customField10;
    }


    public void setCustomField10(String customField10)
    {
        _customField10 = customField10;
    }


    public Date getCustomDate1()
    {
        return _customDate1;
    }


    public void setCustomDate1(Date customDate1)
    {
        _customDate1 = customDate1;
    }


    public Date getCustomDate2()
    {
        return _customDate2;
    }


    public void setCustomDate2(Date customDate2)
    {
        _customDate2 = customDate2;
    }


    public String getRatingTokens()
    {
        return _ratingTokens;
    }


    public void setRatingTokens(String ratingTokens)
    {
        _ratingTokens = ratingTokens;
    }


    public String getDiscountPolicyIndex()
    {
        return _discountPolicyIndex;
    }


    public void setDiscountPolicyIndex(String discountPolicyIndex)
    {
        _discountPolicyIndex = discountPolicyIndex;
    }


    public int getAccountStatus()
    {
        return _accountStatus;
    }


    public void setAccountStatus(int accountStatus)
    {
        _accountStatus = accountStatus;
    }


    public Date getAccountStatusDate()
    {
        return _accountStatusDate;
    }


    public void setAccountStatusDate(Date accountStatusDate)
    {
        _accountStatusDate = accountStatusDate;
    }


    public Date getFirstActivationDate()
    {
        return _firstActivationDate;
    }


    public void setFirstActivationDate(Date firstActivationDate)
    {
        _firstActivationDate = firstActivationDate;
    }


    public String getLocation()
    {
        return _location;
    }


    public void setLocation(String location)
    {
        _location = location;
    }


    public Double getProrateCoefficient()
    {
        return _prorateCoefficient;
    }


    public void setProrateCoefficient(Double prorateCoefficient)
    {
        _prorateCoefficient = prorateCoefficient;
    }


    public int getPaymentType()
    {
        return _paymentType;
    }


    public void setPaymentType(int paymentType)
    {
        _paymentType = paymentType;
    }


    public long getMaxDebt()
    {
        return _maxDebt;
    }


    public void setMaxDebt(long maxDebt)
    {
        _maxDebt = maxDebt;
    }


    public String getLockOutReason()
    {
        return _lockOutReason;
    }


    public void setLockOutReason(String lockOutReason)
    {
        _lockOutReason = lockOutReason;
    }


    public long getContractIndex()
    {
        return _contractIndex;
    }


    public void setContractIndex(long contractIndex)
    {
        _contractIndex = contractIndex;
    }


    public Date getPurchaseContractDate()
    {
        return _purchaseContractDate;
    }


    public void setPurchaseContractDate(Date purchaseContractDate)
    {
        _purchaseContractDate = purchaseContractDate;
    }


    public long getDunningActionStatus()
    {
        return _dunningActionStatus;
    }


    public void setDunningActionStatus(long dunningActionStatus)
    {
        _dunningActionStatus = dunningActionStatus;
    }


    public String getPin()
    {
        return _pin;
    }


    public void setPin(String pin)
    {
        _pin = pin;
    }


    public String getDeviceToken()
    {
        return _deviceToken;
    }


    public void setDeviceToken(String deviceToken)
    {
        _deviceToken = deviceToken;
    }


    public String getPushNotificationToken()
    {
        return _pushNotificationToken;
    }


    public void setPushNotificationToken(String pushNotificationToken)
    {
        _pushNotificationToken = pushNotificationToken;
    }


    public boolean getItemizedBill()
    {
        return _itemizedBill;
    }


    public boolean isItemizedBill()
    {
        return _itemizedBill;
    }


    public void setItemizedBill(boolean itemizedBill)
    {
        _itemizedBill = itemizedBill;
    }


    public long getMauticId()
    {
        return _mauticId;
    }


    public void setMauticId(long mauticId)
    {
        _mauticId = mauticId;
    }


    public int getReferralBonusNotification()
    {
        return _referralBonusNotification;
    }


    public void setReferralBonusNotification(int referralBonusNotification)
    {
        _referralBonusNotification = referralBonusNotification;
    }


    public String getAutoTopAssociatedServiceOption()
    {
        return _AutoTopAssociatedServiceOption;
    }


    public void setAutoTopAssociatedServiceOption(String AutoTopAssociatedServiceOption)
    {
        _AutoTopAssociatedServiceOption = AutoTopAssociatedServiceOption;
    }


    public int getAutoTopup()
    {
        return _AutoTopup;
    }


    public void setAutoTopup(int AutoTopup)
    {
        _AutoTopup = AutoTopup;
    }


    public int getFrequencyPeriod()
    {
        return _frequencyPeriod;
    }


    public void setFrequencyPeriod(int frequencyPeriod)
    {
        _frequencyPeriod = frequencyPeriod;
    }


    public int getFrequency()
    {
        return _frequency;
    }


    public void setFrequency(int frequency)
    {
        _frequency = frequency;
    }


    public Date getNextUpcomingTopupDate()
    {
        return _nextUpcomingTopupDate;
    }


    public void setNextUpcomingTopupDate(Date nextUpcomingTopupDate)
    {
        _nextUpcomingTopupDate = nextUpcomingTopupDate;
    }


    public boolean getIsAffiliate()
    {
        return _isAffiliate;
    }


    public boolean isIsAffiliate()
    {
        return _isAffiliate;
    }


    public void setIsAffiliate(boolean isAffiliate)
    {
        _isAffiliate = isAffiliate;
    }

    private long _companyId;
    private Date _historyDate;
    private long _userIndex;
    private String _userId;
    private String _password;
    private Date _startDate;
    private Date _expiryDate;
    private Date _suspendDate;
    private boolean _userActive;
    private int _referralDiscountProcessed;
    private int _billingPolicyIndex;
    private float _userPaymentBalance;
    private boolean _lockout;
    private Date _lockoutTime;
    private int _lockoutCount;
    private Date _gracePeriodExpiration;
    private int _gracePeriodDays;
    private Integer _referralCount;
    private Integer _referredByUserIndex;
    private int _billingCycle;
    private int _planIndex;
    private int _depositPaid;
    private int _oldPlanIndex;
    private int _passwordEncryptionMethod;
    private String _usertokens;
    private boolean _enableSelfCare;
    private boolean _forceChangePassword;
    private Date _suspensionEndDate;
    private int _hotLineStatus;
    private int _barringStatus;
    private String _balanceTriggerThresholdsDn;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private int _customNumField1;
    private int _customNumField2;
    private int _customNumField3;
    private int _customNumField4;
    private int _customNumField5;
    private Date _lastModify;
    private Date _lastLoginTime;
    private Date _firstLogon;
    private String _customField6;
    private String _customField7;
    private String _customField8;
    private String _customField9;
    private String _customField10;
    private Date _customDate1;
    private Date _customDate2;
    private String _ratingTokens;
    private String _discountPolicyIndex;
    private int _accountStatus;
    private Date _accountStatusDate;
    private Date _firstActivationDate;
    private String _location;
    private Double _prorateCoefficient;
    private int _paymentType;
    private long _maxDebt;
    private String _lockOutReason;
    private long _contractIndex;
    private Date _purchaseContractDate;
    private long _dunningActionStatus;
    private String _pin;
    private String _deviceToken;
    private String _pushNotificationToken;
    private boolean _itemizedBill;
    private long _mauticId;
    private int _referralBonusNotification;
    private String _AutoTopAssociatedServiceOption;
    private int _AutoTopup;
    private int _frequencyPeriod;
    private int _frequency;
    private Date _nextUpcomingTopupDate;
    private boolean _isAffiliate;
}