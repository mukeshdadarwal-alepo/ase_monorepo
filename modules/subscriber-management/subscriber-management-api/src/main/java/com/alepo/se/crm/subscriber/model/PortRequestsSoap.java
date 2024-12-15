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
package com.alepo.se.crm.subscriber.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.PortRequestsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class PortRequestsSoap implements Serializable
{

    public static PortRequestsSoap toSoapModel(PortRequests model)
    {
        PortRequestsSoap soapModel = new PortRequestsSoap();
        soapModel.setPortRequestId(model.getPortRequestId());
        soapModel.setTransactionId(model.getTransactionId());
        soapModel.setPortDirection(model.getPortDirection());
        soapModel.setPortStatus(model.getPortStatus());
        soapModel.setRequestedPortDate(model.getRequestedPortDate());
        soapModel.setLastModifiedDate(model.getLastModifiedDate());
        soapModel.setNumbertoPort(model.getNumbertoPort());
        soapModel.setCustomerFirstname(model.getCustomerFirstname());
        soapModel.setCustomerLastname(model.getCustomerLastname());
        soapModel.setSubscriberId(model.getSubscriberId());
        soapModel.setCurrentProviderId(model.getCurrentProviderId());
        soapModel.setCurrentProviderName(model.getCurrentProviderName());
        soapModel.setAccountNumber(model.getAccountNumber());
        soapModel.setEmail(model.getEmail());
        soapModel.setContactNumber(model.getContactNumber());
        soapModel.setValidationPIN(model.getValidationPIN());
        soapModel.setAddressLine1(model.getAddressLine1());
        soapModel.setAddressLine2(model.getAddressLine2());
        soapModel.setCity(model.getCity());
        soapModel.setState(model.getState());
        soapModel.setPostalCode(model.getPostalCode());
        soapModel.setCountry(model.getCountry());
        soapModel.setDeviceId(model.getDeviceId());
        soapModel.setCancelDependencies(model.getCancelDependencies());
        soapModel.setPreferredWindow(model.getPreferredWindow());
        soapModel.setDealerName(model.getDealerName());
        soapModel.setDealerContact(model.getDealerContact());
        soapModel.setDealerContactNo(model.getDealerContactNo());
        soapModel.setRejectionReason(model.getRejectionReason());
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
        soapModel.setCustomDateField1(model.getCustomDateField1());
        soapModel.setCustomDateField2(model.getCustomDateField2());
        soapModel.setCustomDateField3(model.getCustomDateField3());
        soapModel.setCustomDateField4(model.getCustomDateField4());
        soapModel.setCustomDateField5(model.getCustomDateField5());
        return soapModel;
    }


    public static PortRequestsSoap[] toSoapModels(PortRequests[] models)
    {
        PortRequestsSoap[] soapModels = new PortRequestsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static PortRequestsSoap[][] toSoapModels(PortRequests[][] models)
    {
        PortRequestsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new PortRequestsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new PortRequestsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static PortRequestsSoap[] toSoapModels(List<PortRequests> models)
    {
        List<PortRequestsSoap> soapModels = new ArrayList<PortRequestsSoap>(models.size());
        for (PortRequests model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new PortRequestsSoap[soapModels.size()]);
    }


    public PortRequestsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _portRequestId;
    }


    public void setPrimaryKey(long pk)
    {
        setPortRequestId(pk);
    }


    public long getPortRequestId()
    {
        return _portRequestId;
    }


    public void setPortRequestId(long portRequestId)
    {
        _portRequestId = portRequestId;
    }


    public String getTransactionId()
    {
        return _transactionId;
    }


    public void setTransactionId(String transactionId)
    {
        _transactionId = transactionId;
    }


    public String getPortDirection()
    {
        return _portDirection;
    }


    public void setPortDirection(String portDirection)
    {
        _portDirection = portDirection;
    }


    public int getPortStatus()
    {
        return _portStatus;
    }


    public void setPortStatus(int portStatus)
    {
        _portStatus = portStatus;
    }


    public Date getRequestedPortDate()
    {
        return _requestedPortDate;
    }


    public void setRequestedPortDate(Date requestedPortDate)
    {
        _requestedPortDate = requestedPortDate;
    }


    public Date getLastModifiedDate()
    {
        return _lastModifiedDate;
    }


    public void setLastModifiedDate(Date lastModifiedDate)
    {
        _lastModifiedDate = lastModifiedDate;
    }


    public String getNumbertoPort()
    {
        return _numbertoPort;
    }


    public void setNumbertoPort(String numbertoPort)
    {
        _numbertoPort = numbertoPort;
    }


    public String getCustomerFirstname()
    {
        return _customerFirstname;
    }


    public void setCustomerFirstname(String customerFirstname)
    {
        _customerFirstname = customerFirstname;
    }


    public String getCustomerLastname()
    {
        return _customerLastname;
    }


    public void setCustomerLastname(String customerLastname)
    {
        _customerLastname = customerLastname;
    }


    public String getSubscriberId()
    {
        return _subscriberId;
    }


    public void setSubscriberId(String subscriberId)
    {
        _subscriberId = subscriberId;
    }


    public String getCurrentProviderId()
    {
        return _currentProviderId;
    }


    public void setCurrentProviderId(String currentProviderId)
    {
        _currentProviderId = currentProviderId;
    }


    public String getCurrentProviderName()
    {
        return _currentProviderName;
    }


    public void setCurrentProviderName(String currentProviderName)
    {
        _currentProviderName = currentProviderName;
    }


    public String getAccountNumber()
    {
        return _accountNumber;
    }


    public void setAccountNumber(String accountNumber)
    {
        _accountNumber = accountNumber;
    }


    public String getEmail()
    {
        return _email;
    }


    public void setEmail(String email)
    {
        _email = email;
    }


    public String getContactNumber()
    {
        return _contactNumber;
    }


    public void setContactNumber(String contactNumber)
    {
        _contactNumber = contactNumber;
    }


    public String getValidationPIN()
    {
        return _validationPIN;
    }


    public void setValidationPIN(String validationPIN)
    {
        _validationPIN = validationPIN;
    }


    public String getAddressLine1()
    {
        return _addressLine1;
    }


    public void setAddressLine1(String addressLine1)
    {
        _addressLine1 = addressLine1;
    }


    public String getAddressLine2()
    {
        return _addressLine2;
    }


    public void setAddressLine2(String addressLine2)
    {
        _addressLine2 = addressLine2;
    }


    public String getCity()
    {
        return _city;
    }


    public void setCity(String city)
    {
        _city = city;
    }


    public String getState()
    {
        return _state;
    }


    public void setState(String state)
    {
        _state = state;
    }


    public String getPostalCode()
    {
        return _postalCode;
    }


    public void setPostalCode(String postalCode)
    {
        _postalCode = postalCode;
    }


    public long getCountry()
    {
        return _country;
    }


    public void setCountry(long country)
    {
        _country = country;
    }


    public String getDeviceId()
    {
        return _deviceId;
    }


    public void setDeviceId(String deviceId)
    {
        _deviceId = deviceId;
    }


    public String getCancelDependencies()
    {
        return _cancelDependencies;
    }


    public void setCancelDependencies(String cancelDependencies)
    {
        _cancelDependencies = cancelDependencies;
    }


    public String getPreferredWindow()
    {
        return _preferredWindow;
    }


    public void setPreferredWindow(String preferredWindow)
    {
        _preferredWindow = preferredWindow;
    }


    public String getDealerName()
    {
        return _dealerName;
    }


    public void setDealerName(String dealerName)
    {
        _dealerName = dealerName;
    }


    public String getDealerContact()
    {
        return _dealerContact;
    }


    public void setDealerContact(String dealerContact)
    {
        _dealerContact = dealerContact;
    }


    public String getDealerContactNo()
    {
        return _dealerContactNo;
    }


    public void setDealerContactNo(String dealerContactNo)
    {
        _dealerContactNo = dealerContactNo;
    }


    public String getRejectionReason()
    {
        return _rejectionReason;
    }


    public void setRejectionReason(String rejectionReason)
    {
        _rejectionReason = rejectionReason;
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


    public double getCustomNumField1()
    {
        return _customNumField1;
    }


    public void setCustomNumField1(double customNumField1)
    {
        _customNumField1 = customNumField1;
    }


    public double getCustomNumField2()
    {
        return _customNumField2;
    }


    public void setCustomNumField2(double customNumField2)
    {
        _customNumField2 = customNumField2;
    }


    public double getCustomNumField3()
    {
        return _customNumField3;
    }


    public void setCustomNumField3(double customNumField3)
    {
        _customNumField3 = customNumField3;
    }


    public double getCustomNumField4()
    {
        return _customNumField4;
    }


    public void setCustomNumField4(double customNumField4)
    {
        _customNumField4 = customNumField4;
    }


    public double getCustomNumField5()
    {
        return _customNumField5;
    }


    public void setCustomNumField5(double customNumField5)
    {
        _customNumField5 = customNumField5;
    }


    public Date getCustomDateField1()
    {
        return _customDateField1;
    }


    public void setCustomDateField1(Date customDateField1)
    {
        _customDateField1 = customDateField1;
    }


    public Date getCustomDateField2()
    {
        return _customDateField2;
    }


    public void setCustomDateField2(Date customDateField2)
    {
        _customDateField2 = customDateField2;
    }


    public Date getCustomDateField3()
    {
        return _customDateField3;
    }


    public void setCustomDateField3(Date customDateField3)
    {
        _customDateField3 = customDateField3;
    }


    public Date getCustomDateField4()
    {
        return _customDateField4;
    }


    public void setCustomDateField4(Date customDateField4)
    {
        _customDateField4 = customDateField4;
    }


    public Date getCustomDateField5()
    {
        return _customDateField5;
    }


    public void setCustomDateField5(Date customDateField5)
    {
        _customDateField5 = customDateField5;
    }

    private long _portRequestId;
    private String _transactionId;
    private String _portDirection;
    private int _portStatus;
    private Date _requestedPortDate;
    private Date _lastModifiedDate;
    private String _numbertoPort;
    private String _customerFirstname;
    private String _customerLastname;
    private String _subscriberId;
    private String _currentProviderId;
    private String _currentProviderName;
    private String _accountNumber;
    private String _email;
    private String _contactNumber;
    private String _validationPIN;
    private String _addressLine1;
    private String _addressLine2;
    private String _city;
    private String _state;
    private String _postalCode;
    private long _country;
    private String _deviceId;
    private String _cancelDependencies;
    private String _preferredWindow;
    private String _dealerName;
    private String _dealerContact;
    private String _dealerContactNo;
    private String _rejectionReason;
    private String _customField1;
    private String _customField2;
    private String _customField3;
    private String _customField4;
    private String _customField5;
    private double _customNumField1;
    private double _customNumField2;
    private double _customNumField3;
    private double _customNumField4;
    private double _customNumField5;
    private Date _customDateField1;
    private Date _customDateField2;
    private Date _customDateField3;
    private Date _customDateField4;
    private Date _customDateField5;
}