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
package com.alepo.se.extension.model.impl;

import com.alepo.se.extension.model.SystemUserExtended;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing SystemUserExtended in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SystemUserExtendedCacheModel implements CacheModel<SystemUserExtended>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SystemUserExtendedCacheModel))
        {
            return false;
        }
        SystemUserExtendedCacheModel systemUserExtendedCacheModel = (SystemUserExtendedCacheModel) object;
        if (userId == systemUserExtendedCacheModel.userId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, userId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(67);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", userId=");
        sb.append(userId);
        sb.append(", otpEnabled=");
        sb.append(otpEnabled);
        sb.append(", otpMethod=");
        sb.append(otpMethod);
        sb.append(", ipBindingOverrideGroup=");
        sb.append(ipBindingOverrideGroup);
        sb.append(", otpOverrideGroup=");
        sb.append(otpOverrideGroup);
        sb.append(", ipBindingType=");
        sb.append(ipBindingType);
        sb.append(", ipBindingFrom=");
        sb.append(ipBindingFrom);
        sb.append(", ipBindingTo=");
        sb.append(ipBindingTo);
        sb.append(", staticIps=");
        sb.append(staticIps);
        sb.append(", otp=");
        sb.append(otp);
        sb.append(", otpExpirationDate=");
        sb.append(otpExpirationDate);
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
        sb.append(", affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", pushNotificationToken=");
        sb.append(pushNotificationToken);
        sb.append(", pin=");
        sb.append(pin);
        sb.append(", mobile=");
        sb.append(mobile);
        sb.append(", deviceToken=");
        sb.append(deviceToken);
        sb.append(", keycloakId=");
        sb.append(keycloakId);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SystemUserExtended toEntityModel()
    {
        SystemUserExtendedImpl systemUserExtendedImpl = new SystemUserExtendedImpl();
        systemUserExtendedImpl.setCompanyId(companyId);
        systemUserExtendedImpl.setUserId(userId);
        systemUserExtendedImpl.setOtpEnabled(otpEnabled);
        if (otpMethod == null)
        {
            systemUserExtendedImpl.setOtpMethod("");
        }
        else
        {
            systemUserExtendedImpl.setOtpMethod(otpMethod);
        }
        systemUserExtendedImpl.setIpBindingOverrideGroup(ipBindingOverrideGroup);
        systemUserExtendedImpl.setOtpOverrideGroup(otpOverrideGroup);
        if (ipBindingType == null)
        {
            systemUserExtendedImpl.setIpBindingType("");
        }
        else
        {
            systemUserExtendedImpl.setIpBindingType(ipBindingType);
        }
        systemUserExtendedImpl.setIpBindingFrom(ipBindingFrom);
        systemUserExtendedImpl.setIpBindingTo(ipBindingTo);
        if (staticIps == null)
        {
            systemUserExtendedImpl.setStaticIps("");
        }
        else
        {
            systemUserExtendedImpl.setStaticIps(staticIps);
        }
        if (otp == null)
        {
            systemUserExtendedImpl.setOtp("");
        }
        else
        {
            systemUserExtendedImpl.setOtp(otp);
        }
        if (otpExpirationDate == Long.MIN_VALUE)
        {
            systemUserExtendedImpl.setOtpExpirationDate(null);
        }
        else
        {
            systemUserExtendedImpl.setOtpExpirationDate(new Date(otpExpirationDate));
        }
        if (customField1 == null)
        {
            systemUserExtendedImpl.setCustomField1("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            systemUserExtendedImpl.setCustomField2("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            systemUserExtendedImpl.setCustomField3("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            systemUserExtendedImpl.setCustomField4("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            systemUserExtendedImpl.setCustomField5("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField5(customField5);
        }
        if (customField6 == null)
        {
            systemUserExtendedImpl.setCustomField6("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField6(customField6);
        }
        if (customField7 == null)
        {
            systemUserExtendedImpl.setCustomField7("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField7(customField7);
        }
        if (customField8 == null)
        {
            systemUserExtendedImpl.setCustomField8("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField8(customField8);
        }
        if (customField9 == null)
        {
            systemUserExtendedImpl.setCustomField9("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField9(customField9);
        }
        if (customField10 == null)
        {
            systemUserExtendedImpl.setCustomField10("");
        }
        else
        {
            systemUserExtendedImpl.setCustomField10(customField10);
        }
        systemUserExtendedImpl.setCustomNumField1(customNumField1);
        systemUserExtendedImpl.setCustomNumField2(customNumField2);
        systemUserExtendedImpl.setCustomNumField3(customNumField3);
        systemUserExtendedImpl.setCustomNumField4(customNumField4);
        systemUserExtendedImpl.setCustomNumField5(customNumField5);
        systemUserExtendedImpl.setAffiliateIndex(affiliateIndex);
        if (pushNotificationToken == null)
        {
            systemUserExtendedImpl.setPushNotificationToken("");
        }
        else
        {
            systemUserExtendedImpl.setPushNotificationToken(pushNotificationToken);
        }
        if (pin == null)
        {
            systemUserExtendedImpl.setPin("");
        }
        else
        {
            systemUserExtendedImpl.setPin(pin);
        }
        systemUserExtendedImpl.setMobile(mobile);
        if (deviceToken == null)
        {
            systemUserExtendedImpl.setDeviceToken("");
        }
        else
        {
            systemUserExtendedImpl.setDeviceToken(deviceToken);
        }
        if (keycloakId == null)
        {
            systemUserExtendedImpl.setKeycloakId("");
        }
        else
        {
            systemUserExtendedImpl.setKeycloakId(keycloakId);
        }
        systemUserExtendedImpl.resetOriginalValues();
        return systemUserExtendedImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        userId = objectInput.readLong();
        otpEnabled = objectInput.readBoolean();
        otpMethod = objectInput.readUTF();
        ipBindingOverrideGroup = objectInput.readBoolean();
        otpOverrideGroup = objectInput.readBoolean();
        ipBindingType = objectInput.readUTF();
        ipBindingFrom = objectInput.readLong();
        ipBindingTo = objectInput.readLong();
        staticIps = objectInput.readUTF();
        otp = objectInput.readUTF();
        otpExpirationDate = objectInput.readLong();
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
        customNumField1 = objectInput.readInt();
        customNumField2 = objectInput.readInt();
        customNumField3 = objectInput.readInt();
        customNumField4 = objectInput.readInt();
        customNumField5 = objectInput.readInt();
        affiliateIndex = objectInput.readLong();
        pushNotificationToken = objectInput.readUTF();
        pin = objectInput.readUTF();
        mobile = objectInput.readLong();
        deviceToken = objectInput.readUTF();
        keycloakId = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(userId);
        objectOutput.writeBoolean(otpEnabled);
        if (otpMethod == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(otpMethod);
        }
        objectOutput.writeBoolean(ipBindingOverrideGroup);
        objectOutput.writeBoolean(otpOverrideGroup);
        if (ipBindingType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ipBindingType);
        }
        objectOutput.writeLong(ipBindingFrom);
        objectOutput.writeLong(ipBindingTo);
        if (staticIps == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(staticIps);
        }
        if (otp == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(otp);
        }
        objectOutput.writeLong(otpExpirationDate);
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
        objectOutput.writeInt(customNumField1);
        objectOutput.writeInt(customNumField2);
        objectOutput.writeInt(customNumField3);
        objectOutput.writeInt(customNumField4);
        objectOutput.writeInt(customNumField5);
        objectOutput.writeLong(affiliateIndex);
        if (pushNotificationToken == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pushNotificationToken);
        }
        if (pin == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(pin);
        }
        objectOutput.writeLong(mobile);
        if (deviceToken == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(deviceToken);
        }
        if (keycloakId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(keycloakId);
        }
    }

    public long companyId;
    public long userId;
    public boolean otpEnabled;
    public String otpMethod;
    public boolean ipBindingOverrideGroup;
    public boolean otpOverrideGroup;
    public String ipBindingType;
    public long ipBindingFrom;
    public long ipBindingTo;
    public String staticIps;
    public String otp;
    public long otpExpirationDate;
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
    public int customNumField1;
    public int customNumField2;
    public int customNumField3;
    public int customNumField4;
    public int customNumField5;
    public long affiliateIndex;
    public String pushNotificationToken;
    public String pin;
    public long mobile;
    public String deviceToken;
    public String keycloakId;
}