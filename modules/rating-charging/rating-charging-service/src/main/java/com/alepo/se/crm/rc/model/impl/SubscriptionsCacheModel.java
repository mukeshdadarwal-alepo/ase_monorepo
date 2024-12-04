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
package com.alepo.se.crm.rc.model.impl;

import com.alepo.se.crm.rc.model.Subscriptions;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Subscriptions in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SubscriptionsCacheModel implements CacheModel<Subscriptions>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SubscriptionsCacheModel))
        {
            return false;
        }
        SubscriptionsCacheModel subscriptionsCacheModel = (SubscriptionsCacheModel) object;
        if (subscriptionIndex == subscriptionsCacheModel.subscriptionIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, subscriptionIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(81);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", subscriptionIndex=");
        sb.append(subscriptionIndex);
        sb.append(", msisdn=");
        sb.append(msisdn);
        sb.append(", imsi=");
        sb.append(imsi);
        sb.append(", sip_uri=");
        sb.append(sip_uri);
        sb.append(", user_nai=");
        sb.append(user_nai);
        sb.append(", subscriberId=");
        sb.append(subscriberId);
        sb.append(", parentAccountId=");
        sb.append(parentAccountId);
        sb.append(", subscriptionCategory=");
        sb.append(subscriptionCategory);
        sb.append(", subscriptionTokens=");
        sb.append(subscriptionTokens);
        sb.append(", ratingTokens=");
        sb.append(ratingTokens);
        sb.append(", priorityTokens=");
        sb.append(priorityTokens);
        sb.append(", emailAddress=");
        sb.append(emailAddress);
        sb.append(", mobile=");
        sb.append(mobile);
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
        sb.append(", customNumField6=");
        sb.append(customNumField6);
        sb.append(", customNumField7=");
        sb.append(customNumField7);
        sb.append(", customNumField8=");
        sb.append(customNumField8);
        sb.append(", customNumField9=");
        sb.append(customNumField9);
        sb.append(", customNumField10=");
        sb.append(customNumField10);
        sb.append(", expiryDate=");
        sb.append(expiryDate);
        sb.append(", gracePeriodExpiration=");
        sb.append(gracePeriodExpiration);
        sb.append(", startDate=");
        sb.append(startDate);
        sb.append(", barringStatus=");
        sb.append(barringStatus);
        sb.append(", upbCharge=");
        sb.append(upbCharge);
        sb.append(", subscriptionActive=");
        sb.append(subscriptionActive);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Subscriptions toEntityModel()
    {
        SubscriptionsImpl subscriptionsImpl = new SubscriptionsImpl();
        subscriptionsImpl.setCompanyId(companyId);
        subscriptionsImpl.setSubscriptionIndex(subscriptionIndex);
        subscriptionsImpl.setMsisdn(msisdn);
        subscriptionsImpl.setImsi(imsi);
        subscriptionsImpl.setSip_uri(sip_uri);
        subscriptionsImpl.setUser_nai(user_nai);
        if (subscriberId == null)
        {
            subscriptionsImpl.setSubscriberId("");
        }
        else
        {
            subscriptionsImpl.setSubscriberId(subscriberId);
        }
        subscriptionsImpl.setParentAccountId(parentAccountId);
        if (subscriptionCategory == null)
        {
            subscriptionsImpl.setSubscriptionCategory("");
        }
        else
        {
            subscriptionsImpl.setSubscriptionCategory(subscriptionCategory);
        }
        if (subscriptionTokens == null)
        {
            subscriptionsImpl.setSubscriptionTokens("");
        }
        else
        {
            subscriptionsImpl.setSubscriptionTokens(subscriptionTokens);
        }
        if (ratingTokens == null)
        {
            subscriptionsImpl.setRatingTokens("");
        }
        else
        {
            subscriptionsImpl.setRatingTokens(ratingTokens);
        }
        if (priorityTokens == null)
        {
            subscriptionsImpl.setPriorityTokens("");
        }
        else
        {
            subscriptionsImpl.setPriorityTokens(priorityTokens);
        }
        if (emailAddress == null)
        {
            subscriptionsImpl.setEmailAddress("");
        }
        else
        {
            subscriptionsImpl.setEmailAddress(emailAddress);
        }
        if (mobile == null)
        {
            subscriptionsImpl.setMobile("");
        }
        else
        {
            subscriptionsImpl.setMobile(mobile);
        }
        if (customField1 == null)
        {
            subscriptionsImpl.setCustomField1("");
        }
        else
        {
            subscriptionsImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            subscriptionsImpl.setCustomField2("");
        }
        else
        {
            subscriptionsImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            subscriptionsImpl.setCustomField3("");
        }
        else
        {
            subscriptionsImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            subscriptionsImpl.setCustomField4("");
        }
        else
        {
            subscriptionsImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            subscriptionsImpl.setCustomField5("");
        }
        else
        {
            subscriptionsImpl.setCustomField5(customField5);
        }
        if (customField6 == null)
        {
            subscriptionsImpl.setCustomField6("");
        }
        else
        {
            subscriptionsImpl.setCustomField6(customField6);
        }
        if (customField7 == null)
        {
            subscriptionsImpl.setCustomField7("");
        }
        else
        {
            subscriptionsImpl.setCustomField7(customField7);
        }
        if (customField8 == null)
        {
            subscriptionsImpl.setCustomField8("");
        }
        else
        {
            subscriptionsImpl.setCustomField8(customField8);
        }
        if (customField9 == null)
        {
            subscriptionsImpl.setCustomField9("");
        }
        else
        {
            subscriptionsImpl.setCustomField9(customField9);
        }
        if (customField10 == null)
        {
            subscriptionsImpl.setCustomField10("");
        }
        else
        {
            subscriptionsImpl.setCustomField10(customField10);
        }
        subscriptionsImpl.setCustomNumField1(customNumField1);
        subscriptionsImpl.setCustomNumField2(customNumField2);
        subscriptionsImpl.setCustomNumField3(customNumField3);
        subscriptionsImpl.setCustomNumField4(customNumField4);
        subscriptionsImpl.setCustomNumField5(customNumField5);
        subscriptionsImpl.setCustomNumField6(customNumField6);
        subscriptionsImpl.setCustomNumField7(customNumField7);
        subscriptionsImpl.setCustomNumField8(customNumField8);
        subscriptionsImpl.setCustomNumField9(customNumField9);
        subscriptionsImpl.setCustomNumField10(customNumField10);
        if (expiryDate == Long.MIN_VALUE)
        {
            subscriptionsImpl.setExpiryDate(null);
        }
        else
        {
            subscriptionsImpl.setExpiryDate(new Date(expiryDate));
        }
        if (gracePeriodExpiration == Long.MIN_VALUE)
        {
            subscriptionsImpl.setGracePeriodExpiration(null);
        }
        else
        {
            subscriptionsImpl.setGracePeriodExpiration(new Date(gracePeriodExpiration));
        }
        if (startDate == Long.MIN_VALUE)
        {
            subscriptionsImpl.setStartDate(null);
        }
        else
        {
            subscriptionsImpl.setStartDate(new Date(startDate));
        }
        subscriptionsImpl.setBarringStatus(barringStatus);
        subscriptionsImpl.setUpbCharge(upbCharge);
        subscriptionsImpl.setSubscriptionActive(subscriptionActive);
        subscriptionsImpl.resetOriginalValues();
        return subscriptionsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        subscriptionIndex = objectInput.readLong();
        msisdn = objectInput.readUTF();
        imsi = objectInput.readUTF();
        sip_uri = objectInput.readUTF();
        user_nai = objectInput.readUTF();
        subscriberId = objectInput.readUTF();
        parentAccountId = objectInput.readInt();
        subscriptionCategory = objectInput.readUTF();
        subscriptionTokens = objectInput.readUTF();
        ratingTokens = objectInput.readUTF();
        priorityTokens = objectInput.readUTF();
        emailAddress = objectInput.readUTF();
        mobile = objectInput.readUTF();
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
        customNumField6 = objectInput.readInt();
        customNumField7 = objectInput.readInt();
        customNumField8 = objectInput.readInt();
        customNumField9 = objectInput.readInt();
        customNumField10 = objectInput.readInt();
        expiryDate = objectInput.readLong();
        gracePeriodExpiration = objectInput.readLong();
        startDate = objectInput.readLong();
        barringStatus = objectInput.readInt();
        upbCharge = objectInput.readBoolean();
        subscriptionActive = objectInput.readInt();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(subscriptionIndex);
        if (msisdn == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(msisdn);
        }
        if (imsi == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(imsi);
        }
        if (sip_uri == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sip_uri);
        }
        if (user_nai == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(user_nai);
        }
        if (subscriberId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberId);
        }
        objectOutput.writeInt(parentAccountId);
        if (subscriptionCategory == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriptionCategory);
        }
        if (subscriptionTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriptionTokens);
        }
        if (ratingTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(ratingTokens);
        }
        if (priorityTokens == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(priorityTokens);
        }
        if (emailAddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(emailAddress);
        }
        if (mobile == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(mobile);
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
        objectOutput.writeInt(customNumField1);
        objectOutput.writeInt(customNumField2);
        objectOutput.writeInt(customNumField3);
        objectOutput.writeInt(customNumField4);
        objectOutput.writeInt(customNumField5);
        objectOutput.writeInt(customNumField6);
        objectOutput.writeInt(customNumField7);
        objectOutput.writeInt(customNumField8);
        objectOutput.writeInt(customNumField9);
        objectOutput.writeInt(customNumField10);
        objectOutput.writeLong(expiryDate);
        objectOutput.writeLong(gracePeriodExpiration);
        objectOutput.writeLong(startDate);
        objectOutput.writeInt(barringStatus);
        objectOutput.writeBoolean(upbCharge);
        objectOutput.writeInt(subscriptionActive);
    }

    public long companyId;
    public long subscriptionIndex;
    public String msisdn;
    public String imsi;
    public String sip_uri;
    public String user_nai;
    public String subscriberId;
    public int parentAccountId;
    public String subscriptionCategory;
    public String subscriptionTokens;
    public String ratingTokens;
    public String priorityTokens;
    public String emailAddress;
    public String mobile;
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
    public int customNumField6;
    public int customNumField7;
    public int customNumField8;
    public int customNumField9;
    public int customNumField10;
    public long expiryDate;
    public long gracePeriodExpiration;
    public long startDate;
    public int barringStatus;
    public boolean upbCharge;
    public int subscriptionActive;
}