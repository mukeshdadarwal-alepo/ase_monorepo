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
package com.alepo.se.extension.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SystemUserExtended}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtended
 * @generated
 */
public class SystemUserExtendedWrapper extends BaseModelWrapper<SystemUserExtended> implements ModelWrapper<SystemUserExtended>, SystemUserExtended
{

    public SystemUserExtendedWrapper(SystemUserExtended systemUserExtended)
    {
        super(systemUserExtended);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("userId", getUserId());
        attributes.put("otpEnabled", isOtpEnabled());
        attributes.put("otpMethod", getOtpMethod());
        attributes.put("ipBindingOverrideGroup", isIpBindingOverrideGroup());
        attributes.put("otpOverrideGroup", isOtpOverrideGroup());
        attributes.put("ipBindingType", getIpBindingType());
        attributes.put("ipBindingFrom", getIpBindingFrom());
        attributes.put("ipBindingTo", getIpBindingTo());
        attributes.put("staticIps", getStaticIps());
        attributes.put("otp", getOtp());
        attributes.put("otpExpirationDate", getOtpExpirationDate());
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
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("pushNotificationToken", getPushNotificationToken());
        attributes.put("pin", getPin());
        attributes.put("mobile", getMobile());
        attributes.put("deviceToken", getDeviceToken());
        attributes.put("keycloakId", getKeycloakId());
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
        Long userId = (Long) attributes.get("userId");
        if (userId != null)
        {
            setUserId(userId);
        }
        Boolean otpEnabled = (Boolean) attributes.get("otpEnabled");
        if (otpEnabled != null)
        {
            setOtpEnabled(otpEnabled);
        }
        String otpMethod = (String) attributes.get("otpMethod");
        if (otpMethod != null)
        {
            setOtpMethod(otpMethod);
        }
        Boolean ipBindingOverrideGroup = (Boolean) attributes.get("ipBindingOverrideGroup");
        if (ipBindingOverrideGroup != null)
        {
            setIpBindingOverrideGroup(ipBindingOverrideGroup);
        }
        Boolean otpOverrideGroup = (Boolean) attributes.get("otpOverrideGroup");
        if (otpOverrideGroup != null)
        {
            setOtpOverrideGroup(otpOverrideGroup);
        }
        String ipBindingType = (String) attributes.get("ipBindingType");
        if (ipBindingType != null)
        {
            setIpBindingType(ipBindingType);
        }
        Long ipBindingFrom = (Long) attributes.get("ipBindingFrom");
        if (ipBindingFrom != null)
        {
            setIpBindingFrom(ipBindingFrom);
        }
        Long ipBindingTo = (Long) attributes.get("ipBindingTo");
        if (ipBindingTo != null)
        {
            setIpBindingTo(ipBindingTo);
        }
        String staticIps = (String) attributes.get("staticIps");
        if (staticIps != null)
        {
            setStaticIps(staticIps);
        }
        String otp = (String) attributes.get("otp");
        if (otp != null)
        {
            setOtp(otp);
        }
        Date otpExpirationDate = (Date) attributes.get("otpExpirationDate");
        if (otpExpirationDate != null)
        {
            setOtpExpirationDate(otpExpirationDate);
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
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        String pushNotificationToken = (String) attributes.get("pushNotificationToken");
        if (pushNotificationToken != null)
        {
            setPushNotificationToken(pushNotificationToken);
        }
        String pin = (String) attributes.get("pin");
        if (pin != null)
        {
            setPin(pin);
        }
        Long mobile = (Long) attributes.get("mobile");
        if (mobile != null)
        {
            setMobile(mobile);
        }
        String deviceToken = (String) attributes.get("deviceToken");
        if (deviceToken != null)
        {
            setDeviceToken(deviceToken);
        }
        String keycloakId = (String) attributes.get("keycloakId");
        if (keycloakId != null)
        {
            setKeycloakId(keycloakId);
        }
    }


    /**
     * Returns the affiliate index of this system user extended.
     *
     * @return the affiliate index of this system user extended
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the company ID of this system user extended.
     *
     * @return the company ID of this system user extended
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom field1 of this system user extended.
     *
     * @return the custom field1 of this system user extended
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field10 of this system user extended.
     *
     * @return the custom field10 of this system user extended
     */
    @Override
    public String getCustomField10()
    {
        return model.getCustomField10();
    }


    /**
     * Returns the custom field2 of this system user extended.
     *
     * @return the custom field2 of this system user extended
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this system user extended.
     *
     * @return the custom field3 of this system user extended
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this system user extended.
     *
     * @return the custom field4 of this system user extended
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this system user extended.
     *
     * @return the custom field5 of this system user extended
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom field6 of this system user extended.
     *
     * @return the custom field6 of this system user extended
     */
    @Override
    public String getCustomField6()
    {
        return model.getCustomField6();
    }


    /**
     * Returns the custom field7 of this system user extended.
     *
     * @return the custom field7 of this system user extended
     */
    @Override
    public String getCustomField7()
    {
        return model.getCustomField7();
    }


    /**
     * Returns the custom field8 of this system user extended.
     *
     * @return the custom field8 of this system user extended
     */
    @Override
    public String getCustomField8()
    {
        return model.getCustomField8();
    }


    /**
     * Returns the custom field9 of this system user extended.
     *
     * @return the custom field9 of this system user extended
     */
    @Override
    public String getCustomField9()
    {
        return model.getCustomField9();
    }


    /**
     * Returns the custom num field1 of this system user extended.
     *
     * @return the custom num field1 of this system user extended
     */
    @Override
    public int getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this system user extended.
     *
     * @return the custom num field2 of this system user extended
     */
    @Override
    public int getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this system user extended.
     *
     * @return the custom num field3 of this system user extended
     */
    @Override
    public int getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this system user extended.
     *
     * @return the custom num field4 of this system user extended
     */
    @Override
    public int getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this system user extended.
     *
     * @return the custom num field5 of this system user extended
     */
    @Override
    public int getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the device token of this system user extended.
     *
     * @return the device token of this system user extended
     */
    @Override
    public String getDeviceToken()
    {
        return model.getDeviceToken();
    }


    /**
     * Returns the ip binding from of this system user extended.
     *
     * @return the ip binding from of this system user extended
     */
    @Override
    public long getIpBindingFrom()
    {
        return model.getIpBindingFrom();
    }


    /**
     * Returns the ip binding override group of this system user extended.
     *
     * @return the ip binding override group of this system user extended
     */
    @Override
    public boolean getIpBindingOverrideGroup()
    {
        return model.getIpBindingOverrideGroup();
    }


    /**
     * Returns the ip binding to of this system user extended.
     *
     * @return the ip binding to of this system user extended
     */
    @Override
    public long getIpBindingTo()
    {
        return model.getIpBindingTo();
    }


    /**
     * Returns the ip binding type of this system user extended.
     *
     * @return the ip binding type of this system user extended
     */
    @Override
    public String getIpBindingType()
    {
        return model.getIpBindingType();
    }


    /**
     * Returns the keycloak ID of this system user extended.
     *
     * @return the keycloak ID of this system user extended
     */
    @Override
    public String getKeycloakId()
    {
        return model.getKeycloakId();
    }


    /**
     * Returns the mobile of this system user extended.
     *
     * @return the mobile of this system user extended
     */
    @Override
    public Long getMobile()
    {
        return model.getMobile();
    }


    /**
     * Returns the otp of this system user extended.
     *
     * @return the otp of this system user extended
     */
    @Override
    public String getOtp()
    {
        return model.getOtp();
    }


    /**
     * Returns the otp enabled of this system user extended.
     *
     * @return the otp enabled of this system user extended
     */
    @Override
    public boolean getOtpEnabled()
    {
        return model.getOtpEnabled();
    }


    /**
     * Returns the otp expiration date of this system user extended.
     *
     * @return the otp expiration date of this system user extended
     */
    @Override
    public Date getOtpExpirationDate()
    {
        return model.getOtpExpirationDate();
    }


    /**
     * Returns the otp method of this system user extended.
     *
     * @return the otp method of this system user extended
     */
    @Override
    public String getOtpMethod()
    {
        return model.getOtpMethod();
    }


    /**
     * Returns the otp override group of this system user extended.
     *
     * @return the otp override group of this system user extended
     */
    @Override
    public boolean getOtpOverrideGroup()
    {
        return model.getOtpOverrideGroup();
    }


    /**
     * Returns the pin of this system user extended.
     *
     * @return the pin of this system user extended
     */
    @Override
    public String getPin()
    {
        return model.getPin();
    }


    /**
     * Returns the primary key of this system user extended.
     *
     * @return the primary key of this system user extended
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the push notification token of this system user extended.
     *
     * @return the push notification token of this system user extended
     */
    @Override
    public String getPushNotificationToken()
    {
        return model.getPushNotificationToken();
    }


    /**
     * Returns the static ips of this system user extended.
     *
     * @return the static ips of this system user extended
     */
    @Override
    public String getStaticIps()
    {
        return model.getStaticIps();
    }


    /**
     * Returns the user ID of this system user extended.
     *
     * @return the user ID of this system user extended
     */
    @Override
    public long getUserId()
    {
        return model.getUserId();
    }


    /**
     * Returns the user uuid of this system user extended.
     *
     * @return the user uuid of this system user extended
     */
    @Override
    public String getUserUuid()
    {
        return model.getUserUuid();
    }


    /**
     * Returns <code>true</code> if this system user extended is ip binding override
     * group.
     *
     * @return <code>true</code> if this system user extended is ip binding override
     *         group; <code>false</code> otherwise
     */
    @Override
    public boolean isIpBindingOverrideGroup()
    {
        return model.isIpBindingOverrideGroup();
    }


    /**
     * Returns <code>true</code> if this system user extended is otp enabled.
     *
     * @return <code>true</code> if this system user extended is otp enabled;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isOtpEnabled()
    {
        return model.isOtpEnabled();
    }


    /**
     * Returns <code>true</code> if this system user extended is otp override group.
     *
     * @return <code>true</code> if this system user extended is otp override group;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isOtpOverrideGroup()
    {
        return model.isOtpOverrideGroup();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this system user extended.
     *
     * @param affiliateIndex the affiliate index of this system user extended
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the company ID of this system user extended.
     *
     * @param companyId the company ID of this system user extended
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom field1 of this system user extended.
     *
     * @param customField1 the custom field1 of this system user extended
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field10 of this system user extended.
     *
     * @param customField10 the custom field10 of this system user extended
     */
    @Override
    public void setCustomField10(String customField10)
    {
        model.setCustomField10(customField10);
    }


    /**
     * Sets the custom field2 of this system user extended.
     *
     * @param customField2 the custom field2 of this system user extended
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this system user extended.
     *
     * @param customField3 the custom field3 of this system user extended
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this system user extended.
     *
     * @param customField4 the custom field4 of this system user extended
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this system user extended.
     *
     * @param customField5 the custom field5 of this system user extended
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom field6 of this system user extended.
     *
     * @param customField6 the custom field6 of this system user extended
     */
    @Override
    public void setCustomField6(String customField6)
    {
        model.setCustomField6(customField6);
    }


    /**
     * Sets the custom field7 of this system user extended.
     *
     * @param customField7 the custom field7 of this system user extended
     */
    @Override
    public void setCustomField7(String customField7)
    {
        model.setCustomField7(customField7);
    }


    /**
     * Sets the custom field8 of this system user extended.
     *
     * @param customField8 the custom field8 of this system user extended
     */
    @Override
    public void setCustomField8(String customField8)
    {
        model.setCustomField8(customField8);
    }


    /**
     * Sets the custom field9 of this system user extended.
     *
     * @param customField9 the custom field9 of this system user extended
     */
    @Override
    public void setCustomField9(String customField9)
    {
        model.setCustomField9(customField9);
    }


    /**
     * Sets the custom num field1 of this system user extended.
     *
     * @param customNumField1 the custom num field1 of this system user extended
     */
    @Override
    public void setCustomNumField1(int customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this system user extended.
     *
     * @param customNumField2 the custom num field2 of this system user extended
     */
    @Override
    public void setCustomNumField2(int customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this system user extended.
     *
     * @param customNumField3 the custom num field3 of this system user extended
     */
    @Override
    public void setCustomNumField3(int customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this system user extended.
     *
     * @param customNumField4 the custom num field4 of this system user extended
     */
    @Override
    public void setCustomNumField4(int customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this system user extended.
     *
     * @param customNumField5 the custom num field5 of this system user extended
     */
    @Override
    public void setCustomNumField5(int customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the device token of this system user extended.
     *
     * @param deviceToken the device token of this system user extended
     */
    @Override
    public void setDeviceToken(String deviceToken)
    {
        model.setDeviceToken(deviceToken);
    }


    /**
     * Sets the ip binding from of this system user extended.
     *
     * @param ipBindingFrom the ip binding from of this system user extended
     */
    @Override
    public void setIpBindingFrom(long ipBindingFrom)
    {
        model.setIpBindingFrom(ipBindingFrom);
    }


    /**
     * Sets whether this system user extended is ip binding override group.
     *
     * @param ipBindingOverrideGroup the ip binding override group of this system user
     *            extended
     */
    @Override
    public void setIpBindingOverrideGroup(boolean ipBindingOverrideGroup)
    {
        model.setIpBindingOverrideGroup(ipBindingOverrideGroup);
    }


    /**
     * Sets the ip binding to of this system user extended.
     *
     * @param ipBindingTo the ip binding to of this system user extended
     */
    @Override
    public void setIpBindingTo(long ipBindingTo)
    {
        model.setIpBindingTo(ipBindingTo);
    }


    /**
     * Sets the ip binding type of this system user extended.
     *
     * @param ipBindingType the ip binding type of this system user extended
     */
    @Override
    public void setIpBindingType(String ipBindingType)
    {
        model.setIpBindingType(ipBindingType);
    }


    /**
     * Sets the keycloak ID of this system user extended.
     *
     * @param keycloakId the keycloak ID of this system user extended
     */
    @Override
    public void setKeycloakId(String keycloakId)
    {
        model.setKeycloakId(keycloakId);
    }


    /**
     * Sets the mobile of this system user extended.
     *
     * @param mobile the mobile of this system user extended
     */
    @Override
    public void setMobile(Long mobile)
    {
        model.setMobile(mobile);
    }


    /**
     * Sets the otp of this system user extended.
     *
     * @param otp the otp of this system user extended
     */
    @Override
    public void setOtp(String otp)
    {
        model.setOtp(otp);
    }


    /**
     * Sets whether this system user extended is otp enabled.
     *
     * @param otpEnabled the otp enabled of this system user extended
     */
    @Override
    public void setOtpEnabled(boolean otpEnabled)
    {
        model.setOtpEnabled(otpEnabled);
    }


    /**
     * Sets the otp expiration date of this system user extended.
     *
     * @param otpExpirationDate the otp expiration date of this system user extended
     */
    @Override
    public void setOtpExpirationDate(Date otpExpirationDate)
    {
        model.setOtpExpirationDate(otpExpirationDate);
    }


    /**
     * Sets the otp method of this system user extended.
     *
     * @param otpMethod the otp method of this system user extended
     */
    @Override
    public void setOtpMethod(String otpMethod)
    {
        model.setOtpMethod(otpMethod);
    }


    /**
     * Sets whether this system user extended is otp override group.
     *
     * @param otpOverrideGroup the otp override group of this system user extended
     */
    @Override
    public void setOtpOverrideGroup(boolean otpOverrideGroup)
    {
        model.setOtpOverrideGroup(otpOverrideGroup);
    }


    /**
     * Sets the pin of this system user extended.
     *
     * @param pin the pin of this system user extended
     */
    @Override
    public void setPin(String pin)
    {
        model.setPin(pin);
    }


    /**
     * Sets the primary key of this system user extended.
     *
     * @param primaryKey the primary key of this system user extended
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the push notification token of this system user extended.
     *
     * @param pushNotificationToken the push notification token of this system user
     *            extended
     */
    @Override
    public void setPushNotificationToken(String pushNotificationToken)
    {
        model.setPushNotificationToken(pushNotificationToken);
    }


    /**
     * Sets the static ips of this system user extended.
     *
     * @param staticIps the static ips of this system user extended
     */
    @Override
    public void setStaticIps(String staticIps)
    {
        model.setStaticIps(staticIps);
    }


    /**
     * Sets the user ID of this system user extended.
     *
     * @param userId the user ID of this system user extended
     */
    @Override
    public void setUserId(long userId)
    {
        model.setUserId(userId);
    }


    /**
     * Sets the user uuid of this system user extended.
     *
     * @param userUuid the user uuid of this system user extended
     */
    @Override
    public void setUserUuid(String userUuid)
    {
        model.setUserUuid(userUuid);
    }


    @Override
    protected SystemUserExtendedWrapper wrap(SystemUserExtended systemUserExtended)
    {
        return new SystemUserExtendedWrapper(systemUserExtended);
    }
}