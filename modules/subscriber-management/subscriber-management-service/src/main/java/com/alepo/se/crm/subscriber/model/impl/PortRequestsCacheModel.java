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

import com.alepo.se.crm.subscriber.model.PortRequests;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing PortRequests in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class PortRequestsCacheModel implements CacheModel<PortRequests>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof PortRequestsCacheModel))
        {
            return false;
        }
        PortRequestsCacheModel portRequestsCacheModel = (PortRequestsCacheModel) object;
        if (portRequestId == portRequestsCacheModel.portRequestId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, portRequestId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(89);
        sb.append("{portRequestId=");
        sb.append(portRequestId);
        sb.append(", transactionId=");
        sb.append(transactionId);
        sb.append(", portDirection=");
        sb.append(portDirection);
        sb.append(", portStatus=");
        sb.append(portStatus);
        sb.append(", requestedPortDate=");
        sb.append(requestedPortDate);
        sb.append(", lastModifiedDate=");
        sb.append(lastModifiedDate);
        sb.append(", numberToPort=");
        sb.append(numberToPort);
        sb.append(", customerFirstname=");
        sb.append(customerFirstname);
        sb.append(", customerLastname=");
        sb.append(customerLastname);
        sb.append(", subscriberId=");
        sb.append(subscriberId);
        sb.append(", currentProviderId=");
        sb.append(currentProviderId);
        sb.append(", currentProviderName=");
        sb.append(currentProviderName);
        sb.append(", accountNumber=");
        sb.append(accountNumber);
        sb.append(", email=");
        sb.append(email);
        sb.append(", contactNumber=");
        sb.append(contactNumber);
        sb.append(", validationPIN=");
        sb.append(validationPIN);
        sb.append(", addressLine1=");
        sb.append(addressLine1);
        sb.append(", addressLine2=");
        sb.append(addressLine2);
        sb.append(", city=");
        sb.append(city);
        sb.append(", state=");
        sb.append(state);
        sb.append(", postalCode=");
        sb.append(postalCode);
        sb.append(", country=");
        sb.append(country);
        sb.append(", deviceId=");
        sb.append(deviceId);
        sb.append(", cancelDependencies=");
        sb.append(cancelDependencies);
        sb.append(", preferredWindow=");
        sb.append(preferredWindow);
        sb.append(", dealerName=");
        sb.append(dealerName);
        sb.append(", dealerContact=");
        sb.append(dealerContact);
        sb.append(", dealerContactNo=");
        sb.append(dealerContactNo);
        sb.append(", rejectionReason=");
        sb.append(rejectionReason);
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
        sb.append(", customDateField1=");
        sb.append(customDateField1);
        sb.append(", customDateField2=");
        sb.append(customDateField2);
        sb.append(", customDateField3=");
        sb.append(customDateField3);
        sb.append(", customDateField4=");
        sb.append(customDateField4);
        sb.append(", customDateField5=");
        sb.append(customDateField5);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public PortRequests toEntityModel()
    {
        PortRequestsImpl portRequestsImpl = new PortRequestsImpl();
        portRequestsImpl.setPortRequestId(portRequestId);
        if (transactionId == null)
        {
            portRequestsImpl.setTransactionId("");
        }
        else
        {
            portRequestsImpl.setTransactionId(transactionId);
        }
        if (portDirection == null)
        {
            portRequestsImpl.setPortDirection("");
        }
        else
        {
            portRequestsImpl.setPortDirection(portDirection);
        }
        portRequestsImpl.setPortStatus(portStatus);
        if (requestedPortDate == Long.MIN_VALUE)
        {
            portRequestsImpl.setRequestedPortDate(null);
        }
        else
        {
            portRequestsImpl.setRequestedPortDate(new Date(requestedPortDate));
        }
        if (lastModifiedDate == Long.MIN_VALUE)
        {
            portRequestsImpl.setLastModifiedDate(null);
        }
        else
        {
            portRequestsImpl.setLastModifiedDate(new Date(lastModifiedDate));
        }
        if (numberToPort == null)
        {
            portRequestsImpl.setNumberToPort("");
        }
        else
        {
            portRequestsImpl.setNumberToPort(numberToPort);
        }
        if (customerFirstname == null)
        {
            portRequestsImpl.setCustomerFirstname("");
        }
        else
        {
            portRequestsImpl.setCustomerFirstname(customerFirstname);
        }
        if (customerLastname == null)
        {
            portRequestsImpl.setCustomerLastname("");
        }
        else
        {
            portRequestsImpl.setCustomerLastname(customerLastname);
        }
        if (subscriberId == null)
        {
            portRequestsImpl.setSubscriberId("");
        }
        else
        {
            portRequestsImpl.setSubscriberId(subscriberId);
        }
        if (currentProviderId == null)
        {
            portRequestsImpl.setCurrentProviderId("");
        }
        else
        {
            portRequestsImpl.setCurrentProviderId(currentProviderId);
        }
        if (currentProviderName == null)
        {
            portRequestsImpl.setCurrentProviderName("");
        }
        else
        {
            portRequestsImpl.setCurrentProviderName(currentProviderName);
        }
        if (accountNumber == null)
        {
            portRequestsImpl.setAccountNumber("");
        }
        else
        {
            portRequestsImpl.setAccountNumber(accountNumber);
        }
        if (email == null)
        {
            portRequestsImpl.setEmail("");
        }
        else
        {
            portRequestsImpl.setEmail(email);
        }
        if (contactNumber == null)
        {
            portRequestsImpl.setContactNumber("");
        }
        else
        {
            portRequestsImpl.setContactNumber(contactNumber);
        }
        if (validationPIN == null)
        {
            portRequestsImpl.setValidationPIN("");
        }
        else
        {
            portRequestsImpl.setValidationPIN(validationPIN);
        }
        if (addressLine1 == null)
        {
            portRequestsImpl.setAddressLine1("");
        }
        else
        {
            portRequestsImpl.setAddressLine1(addressLine1);
        }
        if (addressLine2 == null)
        {
            portRequestsImpl.setAddressLine2("");
        }
        else
        {
            portRequestsImpl.setAddressLine2(addressLine2);
        }
        if (city == null)
        {
            portRequestsImpl.setCity("");
        }
        else
        {
            portRequestsImpl.setCity(city);
        }
        if (state == null)
        {
            portRequestsImpl.setState("");
        }
        else
        {
            portRequestsImpl.setState(state);
        }
        if (postalCode == null)
        {
            portRequestsImpl.setPostalCode("");
        }
        else
        {
            portRequestsImpl.setPostalCode(postalCode);
        }
        portRequestsImpl.setCountry(country);
        if (deviceId == null)
        {
            portRequestsImpl.setDeviceId("");
        }
        else
        {
            portRequestsImpl.setDeviceId(deviceId);
        }
        if (cancelDependencies == null)
        {
            portRequestsImpl.setCancelDependencies("");
        }
        else
        {
            portRequestsImpl.setCancelDependencies(cancelDependencies);
        }
        if (preferredWindow == null)
        {
            portRequestsImpl.setPreferredWindow("");
        }
        else
        {
            portRequestsImpl.setPreferredWindow(preferredWindow);
        }
        if (dealerName == null)
        {
            portRequestsImpl.setDealerName("");
        }
        else
        {
            portRequestsImpl.setDealerName(dealerName);
        }
        if (dealerContact == null)
        {
            portRequestsImpl.setDealerContact("");
        }
        else
        {
            portRequestsImpl.setDealerContact(dealerContact);
        }
        if (dealerContactNo == null)
        {
            portRequestsImpl.setDealerContactNo("");
        }
        else
        {
            portRequestsImpl.setDealerContactNo(dealerContactNo);
        }
        if (rejectionReason == null)
        {
            portRequestsImpl.setRejectionReason("");
        }
        else
        {
            portRequestsImpl.setRejectionReason(rejectionReason);
        }
        if (customField1 == null)
        {
            portRequestsImpl.setCustomField1("");
        }
        else
        {
            portRequestsImpl.setCustomField1(customField1);
        }
        if (customField2 == null)
        {
            portRequestsImpl.setCustomField2("");
        }
        else
        {
            portRequestsImpl.setCustomField2(customField2);
        }
        if (customField3 == null)
        {
            portRequestsImpl.setCustomField3("");
        }
        else
        {
            portRequestsImpl.setCustomField3(customField3);
        }
        if (customField4 == null)
        {
            portRequestsImpl.setCustomField4("");
        }
        else
        {
            portRequestsImpl.setCustomField4(customField4);
        }
        if (customField5 == null)
        {
            portRequestsImpl.setCustomField5("");
        }
        else
        {
            portRequestsImpl.setCustomField5(customField5);
        }
        portRequestsImpl.setCustomNumField1(customNumField1);
        portRequestsImpl.setCustomNumField2(customNumField2);
        portRequestsImpl.setCustomNumField3(customNumField3);
        portRequestsImpl.setCustomNumField4(customNumField4);
        portRequestsImpl.setCustomNumField5(customNumField5);
        if (customDateField1 == Long.MIN_VALUE)
        {
            portRequestsImpl.setCustomDateField1(null);
        }
        else
        {
            portRequestsImpl.setCustomDateField1(new Date(customDateField1));
        }
        if (customDateField2 == Long.MIN_VALUE)
        {
            portRequestsImpl.setCustomDateField2(null);
        }
        else
        {
            portRequestsImpl.setCustomDateField2(new Date(customDateField2));
        }
        if (customDateField3 == Long.MIN_VALUE)
        {
            portRequestsImpl.setCustomDateField3(null);
        }
        else
        {
            portRequestsImpl.setCustomDateField3(new Date(customDateField3));
        }
        if (customDateField4 == Long.MIN_VALUE)
        {
            portRequestsImpl.setCustomDateField4(null);
        }
        else
        {
            portRequestsImpl.setCustomDateField4(new Date(customDateField4));
        }
        if (customDateField5 == Long.MIN_VALUE)
        {
            portRequestsImpl.setCustomDateField5(null);
        }
        else
        {
            portRequestsImpl.setCustomDateField5(new Date(customDateField5));
        }
        portRequestsImpl.resetOriginalValues();
        return portRequestsImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        portRequestId = objectInput.readLong();
        transactionId = objectInput.readUTF();
        portDirection = objectInput.readUTF();
        portStatus = objectInput.readInt();
        requestedPortDate = objectInput.readLong();
        lastModifiedDate = objectInput.readLong();
        numberToPort = objectInput.readUTF();
        customerFirstname = objectInput.readUTF();
        customerLastname = objectInput.readUTF();
        subscriberId = objectInput.readUTF();
        currentProviderId = objectInput.readUTF();
        currentProviderName = objectInput.readUTF();
        accountNumber = objectInput.readUTF();
        email = objectInput.readUTF();
        contactNumber = objectInput.readUTF();
        validationPIN = objectInput.readUTF();
        addressLine1 = objectInput.readUTF();
        addressLine2 = objectInput.readUTF();
        city = objectInput.readUTF();
        state = objectInput.readUTF();
        postalCode = objectInput.readUTF();
        country = objectInput.readLong();
        deviceId = objectInput.readUTF();
        cancelDependencies = objectInput.readUTF();
        preferredWindow = objectInput.readUTF();
        dealerName = objectInput.readUTF();
        dealerContact = objectInput.readUTF();
        dealerContactNo = objectInput.readUTF();
        rejectionReason = objectInput.readUTF();
        customField1 = objectInput.readUTF();
        customField2 = objectInput.readUTF();
        customField3 = objectInput.readUTF();
        customField4 = objectInput.readUTF();
        customField5 = objectInput.readUTF();
        customNumField1 = objectInput.readDouble();
        customNumField2 = objectInput.readDouble();
        customNumField3 = objectInput.readDouble();
        customNumField4 = objectInput.readDouble();
        customNumField5 = objectInput.readDouble();
        customDateField1 = objectInput.readLong();
        customDateField2 = objectInput.readLong();
        customDateField3 = objectInput.readLong();
        customDateField4 = objectInput.readLong();
        customDateField5 = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(portRequestId);
        if (transactionId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(transactionId);
        }
        if (portDirection == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(portDirection);
        }
        objectOutput.writeInt(portStatus);
        objectOutput.writeLong(requestedPortDate);
        objectOutput.writeLong(lastModifiedDate);
        if (numberToPort == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(numberToPort);
        }
        if (customerFirstname == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customerFirstname);
        }
        if (customerLastname == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(customerLastname);
        }
        if (subscriberId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(subscriberId);
        }
        if (currentProviderId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(currentProviderId);
        }
        if (currentProviderName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(currentProviderName);
        }
        if (accountNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(accountNumber);
        }
        if (email == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(email);
        }
        if (contactNumber == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(contactNumber);
        }
        if (validationPIN == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(validationPIN);
        }
        if (addressLine1 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(addressLine1);
        }
        if (addressLine2 == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(addressLine2);
        }
        if (city == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(city);
        }
        if (state == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(state);
        }
        if (postalCode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(postalCode);
        }
        objectOutput.writeLong(country);
        if (deviceId == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(deviceId);
        }
        if (cancelDependencies == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(cancelDependencies);
        }
        if (preferredWindow == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(preferredWindow);
        }
        if (dealerName == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(dealerName);
        }
        if (dealerContact == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(dealerContact);
        }
        if (dealerContactNo == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(dealerContactNo);
        }
        if (rejectionReason == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(rejectionReason);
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
        objectOutput.writeDouble(customNumField1);
        objectOutput.writeDouble(customNumField2);
        objectOutput.writeDouble(customNumField3);
        objectOutput.writeDouble(customNumField4);
        objectOutput.writeDouble(customNumField5);
        objectOutput.writeLong(customDateField1);
        objectOutput.writeLong(customDateField2);
        objectOutput.writeLong(customDateField3);
        objectOutput.writeLong(customDateField4);
        objectOutput.writeLong(customDateField5);
    }

    public long portRequestId;
    public String transactionId;
    public String portDirection;
    public int portStatus;
    public long requestedPortDate;
    public long lastModifiedDate;
    public String numberToPort;
    public String customerFirstname;
    public String customerLastname;
    public String subscriberId;
    public String currentProviderId;
    public String currentProviderName;
    public String accountNumber;
    public String email;
    public String contactNumber;
    public String validationPIN;
    public String addressLine1;
    public String addressLine2;
    public String city;
    public String state;
    public String postalCode;
    public long country;
    public String deviceId;
    public String cancelDependencies;
    public String preferredWindow;
    public String dealerName;
    public String dealerContact;
    public String dealerContactNo;
    public String rejectionReason;
    public String customField1;
    public String customField2;
    public String customField3;
    public String customField4;
    public String customField5;
    public double customNumField1;
    public double customNumField2;
    public double customNumField3;
    public double customNumField4;
    public double customNumField5;
    public long customDateField1;
    public long customDateField2;
    public long customDateField3;
    public long customDateField4;
    public long customDateField5;
}