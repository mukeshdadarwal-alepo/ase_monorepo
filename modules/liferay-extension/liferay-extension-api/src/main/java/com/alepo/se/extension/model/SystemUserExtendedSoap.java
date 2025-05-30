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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SystemUserExtendedSoap implements Serializable
{

    public static SystemUserExtendedSoap toSoapModel(SystemUserExtended model)
    {
        SystemUserExtendedSoap soapModel = new SystemUserExtendedSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setUserId(model.getUserId());
        soapModel.setOtpEnabled(model.isOtpEnabled());
        soapModel.setOtpMethod(model.getOtpMethod());
        soapModel.setIpBindingOverrideGroup(model.isIpBindingOverrideGroup());
        soapModel.setOtpOverrideGroup(model.isOtpOverrideGroup());
        soapModel.setIpBindingType(model.getIpBindingType());
        soapModel.setIpBindingFrom(model.getIpBindingFrom());
        soapModel.setIpBindingTo(model.getIpBindingTo());
        soapModel.setStaticIps(model.getStaticIps());
        soapModel.setOtp(model.getOtp());
        soapModel.setOtpExpirationDate(model.getOtpExpirationDate());
        soapModel.setCustomField1(model.getCustomField1());
        soapModel.setCustomField2(model.getCustomField2());
        soapModel.setCustomField3(model.getCustomField3());
        soapModel.setCustomField4(model.getCustomField4());
        soapModel.setCustomField5(model.getCustomField5());
        soapModel.setCustomField6(model.getCustomField6());
        soapModel.setCustomField7(model.getCustomField7());
        soapModel.setCustomField8(model.getCustomField8());
        soapModel.setCustomField9(model.getCustomField9());
        soapModel.setCustomField10(model.getCustomField10());
        soapModel.setCustomNumField1(model.getCustomNumField1());
        soapModel.setCustomNumField2(model.getCustomNumField2());
        soapModel.setCustomNumField3(model.getCustomNumField3());
        soapModel.setCustomNumField4(model.getCustomNumField4());
        soapModel.setCustomNumField5(model.getCustomNumField5());
        soapModel.setAffiliateIndex(model.getAffiliateIndex());
        soapModel.setPushNotificationToken(model.getPushNotificationToken());
        soapModel.setPin(model.getPin());
        soapModel.setMobile(model.getMobile());
        soapModel.setDeviceToken(model.getDeviceToken());
        soapModel.setKeycloakId(model.getKeycloakId());
        return soapModel;
    }


    public static SystemUserExtendedSoap[] toSoapModels(SystemUserExtended[] models)
    {
        SystemUserExtendedSoap[] soapModels = new SystemUserExtendedSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SystemUserExtendedSoap[][] toSoapModels(SystemUserExtended[][] models)
    {
        SystemUserExtendedSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SystemUserExtendedSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SystemUserExtendedSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SystemUserExtendedSoap[] toSoapModels(List<SystemUserExtended> models)
    {
        List<SystemUserExtendedSoap> soapModels = new ArrayList<SystemUserExtendedSoap>(models.size());
        for (SystemUserExtended model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SystemUserExtendedSoap[soapModels.size()]);
    }


    public SystemUserExtendedSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _userId;
    }


    public void setPrimaryKey(long pk)
    {
        setUserId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getUserId()
    {
        return _userId;
    }


    public void setUserId(long userId)
    {
        _userId = userId;
    }


    public boolean getOtpEnabled()
    {
        return _otpEnabled;
    }


    public boolean isOtpEnabled()
    {
        return _otpEnabled;
    }


    public void setOtpEnabled(boolean otpEnabled)
    {
        _otpEnabled = otpEnabled;
    }


    public String getOtpMethod()
    {
        return _otpMethod;
    }


    public void setOtpMethod(String otpMethod)
    {
        _otpMethod = otpMethod;
    }


    public boolean getIpBindingOverrideGroup()
    {
        return _ipBindingOverrideGroup;
    }


    public boolean isIpBindingOverrideGroup()
    {
        return _ipBindingOverrideGroup;
    }


    public void setIpBindingOverrideGroup(boolean ipBindingOverrideGroup)
    {
        _ipBindingOverrideGroup = ipBindingOverrideGroup;
    }


    public boolean getOtpOverrideGroup()
    {
        return _otpOverrideGroup;
    }


    public boolean isOtpOverrideGroup()
    {
        return _otpOverrideGroup;
    }


    public void setOtpOverrideGroup(boolean otpOverrideGroup)
    {
        _otpOverrideGroup = otpOverrideGroup;
    }


    public String getIpBindingType()
    {
        return _ipBindingType;
    }


    public void setIpBindingType(String ipBindingType)
    {
        _ipBindingType = ipBindingType;
    }


    public long getIpBindingFrom()
    {
        return _ipBindingFrom;
    }


    public void setIpBindingFrom(long ipBindingFrom)
    {
        _ipBindingFrom = ipBindingFrom;
    }


    public long getIpBindingTo()
    {
        return _ipBindingTo;
    }


    public void setIpBindingTo(long ipBindingTo)
    {
        _ipBindingTo = ipBindingTo;
    }


    public String getStaticIps()
    {
        return _staticIps;
    }


    public void setStaticIps(String staticIps)
    {
        _staticIps = staticIps;
    }


    public String getOtp()
    {
        return _otp;
    }


    public void setOtp(String otp)
    {
        _otp = otp;
    }


    public Date getOtpExpirationDate()
    {
        return _otpExpirationDate;
    }


    public void setOtpExpirationDate(Date otpExpirationDate)
    {
        _otpExpirationDate = otpExpirationDate;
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


    public long getAffiliateIndex()
    {
        return _affiliateIndex;
    }


    public void setAffiliateIndex(long affiliateIndex)
    {
        _affiliateIndex = affiliateIndex;
    }


    public String getPushNotificationToken()
    {
        return _pushNotificationToken;
    }


    public void setPushNotificationToken(String pushNotificationToken)
    {
        _pushNotificationToken = pushNotificationToken;
    }


    public String getPin()
    {
        return _pin;
    }


    public void setPin(String pin)
    {
        _pin = pin;
    }


    public Long getMobile()
    {
        return _mobile;
    }


    public void setMobile(Long mobile)
    {
        _mobile = mobile;
    }


    public String getDeviceToken()
    {
        return _deviceToken;
    }


    public void setDeviceToken(String deviceToken)
    {
        _deviceToken = deviceToken;
    }


    public String getKeycloakId()
    {
        return _keycloakId;
    }


    public void setKeycloakId(String keycloakId)
    {
        _keycloakId = keycloakId;
    }

    private long _companyId;
    private long _userId;
    private boolean _otpEnabled;
    private String _otpMethod;
    private boolean _ipBindingOverrideGroup;
    private boolean _otpOverrideGroup;
    private String _ipBindingType;
    private long _ipBindingFrom;
    private long _ipBindingTo;
    private String _staticIps;
    private String _otp;
    private Date _otpExpirationDate;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private String _customField6;
    private String _customField7;
    private String _customField8;
    private String _customField9;
    private String _customField10;
    private int _customNumField1;
    private int _customNumField2;
    private int _customNumField3;
    private int _customNumField4;
    private int _customNumField5;
    private long _affiliateIndex;
    private String _pushNotificationToken;
    private String _pin;
    private Long _mobile;
    private String _deviceToken;
    private String _keycloakId;
}