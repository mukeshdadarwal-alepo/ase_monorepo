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
package com.alepo.se.crm.reseller.model.impl;

import com.alepo.se.crm.reseller.model.Affiliates;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing Affiliates in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AffiliatesCacheModel implements CacheModel<Affiliates>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof AffiliatesCacheModel))
        {
            return false;
        }
        AffiliatesCacheModel affiliatesCacheModel = (AffiliatesCacheModel) object;
        if (affiliateIndex == affiliatesCacheModel.affiliateIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, affiliateIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(75);
        sb.append("{affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", affiliateName=");
        sb.append(affiliateName);
        sb.append(", address=");
        sb.append(address);
        sb.append(", city=");
        sb.append(city);
        sb.append(", phone=");
        sb.append(phone);
        sb.append(", affiliateCommission=");
        sb.append(affiliateCommission);
        sb.append(", userIndex=");
        sb.append(userIndex);
        sb.append(", partnerType=");
        sb.append(partnerType);
        sb.append(", partnerSubType=");
        sb.append(partnerSubType);
        sb.append(", zip=");
        sb.append(zip);
        sb.append(", state=");
        sb.append(state);
        sb.append(", country=");
        sb.append(country);
        sb.append(", email=");
        sb.append(email);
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
        sb.append(", customDate1=");
        sb.append(customDate1);
        sb.append(", customDate2=");
        sb.append(customDate2);
        sb.append(", customDate3=");
        sb.append(customDate3);
        sb.append(", customDate4=");
        sb.append(customDate4);
        sb.append(", customDate5=");
        sb.append(customDate5);
        sb.append(", policyIndex=");
        sb.append(policyIndex);
        sb.append(", accountStatus=");
        sb.append(accountStatus);
        sb.append(", serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", airtimeReversalPolicyIndex=");
        sb.append(airtimeReversalPolicyIndex);
        sb.append(", userPaymentBalance=");
        sb.append(userPaymentBalance);
        sb.append(", creditLimit=");
        sb.append(creditLimit);
        sb.append(", creationDate=");
        sb.append(creationDate);
        sb.append(", lastUpdateDate=");
        sb.append(lastUpdateDate);
        sb.append(", assignTicketOnEscalationTo=");
        sb.append(assignTicketOnEscalationTo);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public Affiliates toEntityModel()
    {
        AffiliatesImpl affiliatesImpl = new AffiliatesImpl();
        affiliatesImpl.setAffiliateIndex(affiliateIndex);
        if (affiliateName == null)
        {
            affiliatesImpl.setAffiliateName("");
        }
        else
        {
            affiliatesImpl.setAffiliateName(affiliateName);
        }
        if (address == null)
        {
            affiliatesImpl.setAddress("");
        }
        else
        {
            affiliatesImpl.setAddress(address);
        }
        if (city == null)
        {
            affiliatesImpl.setCity("");
        }
        else
        {
            affiliatesImpl.setCity(city);
        }
        if (phone == null)
        {
            affiliatesImpl.setPhone("");
        }
        else
        {
            affiliatesImpl.setPhone(phone);
        }
        affiliatesImpl.setAffiliateCommission(affiliateCommission);
        affiliatesImpl.setUserIndex(userIndex);
        affiliatesImpl.setPartnerType(partnerType);
        if (partnerSubType == null)
        {
            affiliatesImpl.setPartnerSubType("");
        }
        else
        {
            affiliatesImpl.setPartnerSubType(partnerSubType);
        }
        if (zip == null)
        {
            affiliatesImpl.setZip("");
        }
        else
        {
            affiliatesImpl.setZip(zip);
        }
        if (state == null)
        {
            affiliatesImpl.setState("");
        }
        else
        {
            affiliatesImpl.setState(state);
        }
        if (country == null)
        {
            affiliatesImpl.setCountry("");
        }
        else
        {
            affiliatesImpl.setCountry(country);
        }
        if (email == null)
        {
            affiliatesImpl.setEmail("");
        }
        else
        {
            affiliatesImpl.setEmail(email);
        }
        if (customField1 == null)
        {
            affiliatesImpl.setCustomField1("");
        }
        else
        {
            affiliatesImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            affiliatesImpl.setCustomField2("");
        }
        else
        {
            affiliatesImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            affiliatesImpl.setCustomField3("");
        }
        else
        {
            affiliatesImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            affiliatesImpl.setCustomField4("");
        }
        else
        {
            affiliatesImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            affiliatesImpl.setCustomField5("");
        }
        else
        {
            affiliatesImpl.setCustomField5(customField5);
        }
        affiliatesImpl.setCustomNumField1(customNumField1);
        affiliatesImpl.setCustomNumField2(customNumField2);
        affiliatesImpl.setCustomNumField3(customNumField3);
        affiliatesImpl.setCustomNumField4(customNumField4);
        affiliatesImpl.setCustomNumField5(customNumField5);
        if (customDate1 == Long.MIN_VALUE)
        {
            affiliatesImpl.setCustomDate1(null);
        }
        else
        {
            affiliatesImpl.setCustomDate1(new Date(customDate1));
        }
        if (customDate2 == Long.MIN_VALUE)
        {
            affiliatesImpl.setCustomDate2(null);
        }
        else
        {
            affiliatesImpl.setCustomDate2(new Date(customDate2));
        }
        if (customDate3 == Long.MIN_VALUE)
        {
            affiliatesImpl.setCustomDate3(null);
        }
        else
        {
            affiliatesImpl.setCustomDate3(new Date(customDate3));
        }
        if (customDate4 == Long.MIN_VALUE)
        {
            affiliatesImpl.setCustomDate4(null);
        }
        else
        {
            affiliatesImpl.setCustomDate4(new Date(customDate4));
        }
        if (customDate5 == Long.MIN_VALUE)
        {
            affiliatesImpl.setCustomDate5(null);
        }
        else
        {
            affiliatesImpl.setCustomDate5(new Date(customDate5));
        }
        affiliatesImpl.setPolicyIndex(policyIndex);
        affiliatesImpl.setAccountStatus(accountStatus);
        if (serviceIdentifier == null)
        {
            affiliatesImpl.setServiceIdentifier("");
        }
        else
        {
            affiliatesImpl.setServiceIdentifier(serviceIdentifier);
        }
        affiliatesImpl.setAirtimeReversalPolicyIndex(airtimeReversalPolicyIndex);
        affiliatesImpl.setUserPaymentBalance(userPaymentBalance);
        affiliatesImpl.setCreditLimit(creditLimit);
        if (creationDate == Long.MIN_VALUE)
        {
            affiliatesImpl.setCreationDate(null);
        }
        else
        {
            affiliatesImpl.setCreationDate(new Date(creationDate));
        }
        if (lastUpdateDate == Long.MIN_VALUE)
        {
            affiliatesImpl.setLastUpdateDate(null);
        }
        else
        {
            affiliatesImpl.setLastUpdateDate(new Date(lastUpdateDate));
        }
        affiliatesImpl.setAssignTicketOnEscalationTo(assignTicketOnEscalationTo);
        affiliatesImpl.resetOriginalValues();
        return affiliatesImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        affiliateIndex = objectInput.readLong();
        affiliateName = objectInput.readUTF();
        address = objectInput.readUTF();
        city = objectInput.readUTF();
        phone = objectInput.readUTF();
        affiliateCommission = objectInput.readFloat();
        userIndex = objectInput.readLong();
        partnerType = objectInput.readInt();
        partnerSubType = objectInput.readUTF();
        zip = objectInput.readUTF();
        state = objectInput.readUTF();
        country = objectInput.readUTF();
        email = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readLong();
        customNumField2 = objectInput.readLong();
        customNumField3 = objectInput.readLong();
        customNumField4 = objectInput.readLong();
        customNumField5 = objectInput.readLong();
        customDate1 = objectInput.readLong();
        customDate2 = objectInput.readLong();
        customDate3 = objectInput.readLong();
        customDate4 = objectInput.readLong();
        customDate5 = objectInput.readLong();
        policyIndex = objectInput.readLong();
        accountStatus = objectInput.readInt();
        serviceIdentifier = objectInput.readUTF();
        airtimeReversalPolicyIndex = objectInput.readLong();
        userPaymentBalance = objectInput.readDouble();
        creditLimit = objectInput.readDouble();
        creationDate = objectInput.readLong();
        lastUpdateDate = objectInput.readLong();
        assignTicketOnEscalationTo = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(affiliateIndex);
        if (affiliateName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(affiliateName);
        }
        if (address == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(address);
        }
        if (city == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(city);
        }
        if (phone == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(phone);
        }
        objectOutput.writeFloat(affiliateCommission);
        objectOutput.writeLong(userIndex);
        objectOutput.writeInt(partnerType);
        if (partnerSubType == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(partnerSubType);
        }
        if (zip == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(zip);
        }
        if (state == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(state);
        }
        if (country == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(country);
        }
        if (email == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(email);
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
        objectOutput.writeLong(customNumField1);
        objectOutput.writeLong(customNumField2);
        objectOutput.writeLong(customNumField3);
        objectOutput.writeLong(customNumField4);
        objectOutput.writeLong(customNumField5);
        objectOutput.writeLong(customDate1);
        objectOutput.writeLong(customDate2);
        objectOutput.writeLong(customDate3);
        objectOutput.writeLong(customDate4);
        objectOutput.writeLong(customDate5);
        objectOutput.writeLong(policyIndex);
        objectOutput.writeInt(accountStatus);
        if (serviceIdentifier == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(serviceIdentifier);
        }
        objectOutput.writeLong(airtimeReversalPolicyIndex);
        objectOutput.writeDouble(userPaymentBalance);
        objectOutput.writeDouble(creditLimit);
        objectOutput.writeLong(creationDate);
        objectOutput.writeLong(lastUpdateDate);
        objectOutput.writeLong(assignTicketOnEscalationTo);
    }

    public long affiliateIndex;
    public String affiliateName;
    public String address;
    public String city;
    public String phone;
    public float affiliateCommission;
    public long userIndex;
    public int partnerType;
    public String partnerSubType;
    public String zip;
    public String state;
    public String country;
    public String email;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public long customNumField1;
    public long customNumField2;
    public long customNumField3;
    public long customNumField4;
    public long customNumField5;
    public long customDate1;
    public long customDate2;
    public long customDate3;
    public long customDate4;
    public long customDate5;
    public long policyIndex;
    public int accountStatus;
    public String serviceIdentifier;
    public long airtimeReversalPolicyIndex;
    public double userPaymentBalance;
    public double creditLimit;
    public long creationDate;
    public long lastUpdateDate;
    public long assignTicketOnEscalationTo;
}