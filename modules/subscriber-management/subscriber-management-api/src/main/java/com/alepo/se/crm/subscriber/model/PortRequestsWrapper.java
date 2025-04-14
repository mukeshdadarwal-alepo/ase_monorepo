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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PortRequests}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortRequests
 * @generated
 */
public class PortRequestsWrapper extends BaseModelWrapper<PortRequests> implements ModelWrapper<PortRequests>, PortRequests
{

    public PortRequestsWrapper(PortRequests portRequests)
    {
        super(portRequests);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("portRequestId", getPortRequestId());
        attributes.put("transactionId", getTransactionId());
        attributes.put("portDirection", getPortDirection());
        attributes.put("portStatus", getPortStatus());
        attributes.put("requestedPortDate", getRequestedPortDate());
        attributes.put("lastModifiedDate", getLastModifiedDate());
        attributes.put("numberToPort", getNumberToPort());
        attributes.put("customerFirstname", getCustomerFirstname());
        attributes.put("customerLastname", getCustomerLastname());
        attributes.put("subscriberId", getSubscriberId());
        attributes.put("currentProviderId", getCurrentProviderId());
        attributes.put("currentProviderName", getCurrentProviderName());
        attributes.put("accountNumber", getAccountNumber());
        attributes.put("email", getEmail());
        attributes.put("contactNumber", getContactNumber());
        attributes.put("validationPIN", getValidationPIN());
        attributes.put("addressLine1", getAddressLine1());
        attributes.put("addressLine2", getAddressLine2());
        attributes.put("city", getCity());
        attributes.put("state", getState());
        attributes.put("postalCode", getPostalCode());
        attributes.put("country", getCountry());
        attributes.put("deviceId", getDeviceId());
        attributes.put("cancelDependencies", getCancelDependencies());
        attributes.put("preferredWindow", getPreferredWindow());
        attributes.put("dealerName", getDealerName());
        attributes.put("dealerContact", getDealerContact());
        attributes.put("dealerContactNo", getDealerContactNo());
        attributes.put("rejectionReason", getRejectionReason());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("customDateField1", getCustomDateField1());
        attributes.put("customDateField2", getCustomDateField2());
        attributes.put("customDateField3", getCustomDateField3());
        attributes.put("customDateField4", getCustomDateField4());
        attributes.put("customDateField5", getCustomDateField5());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long portRequestId = (Long) attributes.get("portRequestId");
        if (portRequestId != null)
        {
            setPortRequestId(portRequestId);
        }
        String transactionId = (String) attributes.get("transactionId");
        if (transactionId != null)
        {
            setTransactionId(transactionId);
        }
        String portDirection = (String) attributes.get("portDirection");
        if (portDirection != null)
        {
            setPortDirection(portDirection);
        }
        Integer portStatus = (Integer) attributes.get("portStatus");
        if (portStatus != null)
        {
            setPortStatus(portStatus);
        }
        Date requestedPortDate = (Date) attributes.get("requestedPortDate");
        if (requestedPortDate != null)
        {
            setRequestedPortDate(requestedPortDate);
        }
        Date lastModifiedDate = (Date) attributes.get("lastModifiedDate");
        if (lastModifiedDate != null)
        {
            setLastModifiedDate(lastModifiedDate);
        }
        String numberToPort = (String) attributes.get("numberToPort");
        if (numberToPort != null)
        {
            setNumberToPort(numberToPort);
        }
        String customerFirstname = (String) attributes.get("customerFirstname");
        if (customerFirstname != null)
        {
            setCustomerFirstname(customerFirstname);
        }
        String customerLastname = (String) attributes.get("customerLastname");
        if (customerLastname != null)
        {
            setCustomerLastname(customerLastname);
        }
        String subscriberId = (String) attributes.get("subscriberId");
        if (subscriberId != null)
        {
            setSubscriberId(subscriberId);
        }
        String currentProviderId = (String) attributes.get("currentProviderId");
        if (currentProviderId != null)
        {
            setCurrentProviderId(currentProviderId);
        }
        String currentProviderName = (String) attributes.get("currentProviderName");
        if (currentProviderName != null)
        {
            setCurrentProviderName(currentProviderName);
        }
        String accountNumber = (String) attributes.get("accountNumber");
        if (accountNumber != null)
        {
            setAccountNumber(accountNumber);
        }
        String email = (String) attributes.get("email");
        if (email != null)
        {
            setEmail(email);
        }
        String contactNumber = (String) attributes.get("contactNumber");
        if (contactNumber != null)
        {
            setContactNumber(contactNumber);
        }
        String validationPIN = (String) attributes.get("validationPIN");
        if (validationPIN != null)
        {
            setValidationPIN(validationPIN);
        }
        String addressLine1 = (String) attributes.get("addressLine1");
        if (addressLine1 != null)
        {
            setAddressLine1(addressLine1);
        }
        String addressLine2 = (String) attributes.get("addressLine2");
        if (addressLine2 != null)
        {
            setAddressLine2(addressLine2);
        }
        String city = (String) attributes.get("city");
        if (city != null)
        {
            setCity(city);
        }
        String state = (String) attributes.get("state");
        if (state != null)
        {
            setState(state);
        }
        String postalCode = (String) attributes.get("postalCode");
        if (postalCode != null)
        {
            setPostalCode(postalCode);
        }
        Long country = (Long) attributes.get("country");
        if (country != null)
        {
            setCountry(country);
        }
        String deviceId = (String) attributes.get("deviceId");
        if (deviceId != null)
        {
            setDeviceId(deviceId);
        }
        String cancelDependencies = (String) attributes.get("cancelDependencies");
        if (cancelDependencies != null)
        {
            setCancelDependencies(cancelDependencies);
        }
        String preferredWindow = (String) attributes.get("preferredWindow");
        if (preferredWindow != null)
        {
            setPreferredWindow(preferredWindow);
        }
        String dealerName = (String) attributes.get("dealerName");
        if (dealerName != null)
        {
            setDealerName(dealerName);
        }
        String dealerContact = (String) attributes.get("dealerContact");
        if (dealerContact != null)
        {
            setDealerContact(dealerContact);
        }
        String dealerContactNo = (String) attributes.get("dealerContactNo");
        if (dealerContactNo != null)
        {
            setDealerContactNo(dealerContactNo);
        }
        String rejectionReason = (String) attributes.get("rejectionReason");
        if (rejectionReason != null)
        {
            setRejectionReason(rejectionReason);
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
        Double customNumField1 = (Double) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Double customNumField2 = (Double) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Double customNumField3 = (Double) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Double customNumField4 = (Double) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Double customNumField5 = (Double) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
        Date customDateField1 = (Date) attributes.get("customDateField1");
        if (customDateField1 != null)
        {
            setCustomDateField1(customDateField1);
        }
        Date customDateField2 = (Date) attributes.get("customDateField2");
        if (customDateField2 != null)
        {
            setCustomDateField2(customDateField2);
        }
        Date customDateField3 = (Date) attributes.get("customDateField3");
        if (customDateField3 != null)
        {
            setCustomDateField3(customDateField3);
        }
        Date customDateField4 = (Date) attributes.get("customDateField4");
        if (customDateField4 != null)
        {
            setCustomDateField4(customDateField4);
        }
        Date customDateField5 = (Date) attributes.get("customDateField5");
        if (customDateField5 != null)
        {
            setCustomDateField5(customDateField5);
        }
    }


    /**
     * Returns the account number of this port requests.
     *
     * @return the account number of this port requests
     */
    @Override
    public String getAccountNumber()
    {
        return model.getAccountNumber();
    }


    /**
     * Returns the address line1 of this port requests.
     *
     * @return the address line1 of this port requests
     */
    @Override
    public String getAddressLine1()
    {
        return model.getAddressLine1();
    }


    /**
     * Returns the address line2 of this port requests.
     *
     * @return the address line2 of this port requests
     */
    @Override
    public String getAddressLine2()
    {
        return model.getAddressLine2();
    }


    /**
     * Returns the cancel dependencies of this port requests.
     *
     * @return the cancel dependencies of this port requests
     */
    @Override
    public String getCancelDependencies()
    {
        return model.getCancelDependencies();
    }


    /**
     * Returns the city of this port requests.
     *
     * @return the city of this port requests
     */
    @Override
    public String getCity()
    {
        return model.getCity();
    }


    /**
     * Returns the contact number of this port requests.
     *
     * @return the contact number of this port requests
     */
    @Override
    public String getContactNumber()
    {
        return model.getContactNumber();
    }


    /**
     * Returns the country of this port requests.
     *
     * @return the country of this port requests
     */
    @Override
    public long getCountry()
    {
        return model.getCountry();
    }


    /**
     * Returns the current provider ID of this port requests.
     *
     * @return the current provider ID of this port requests
     */
    @Override
    public String getCurrentProviderId()
    {
        return model.getCurrentProviderId();
    }


    /**
     * Returns the current provider name of this port requests.
     *
     * @return the current provider name of this port requests
     */
    @Override
    public String getCurrentProviderName()
    {
        return model.getCurrentProviderName();
    }


    /**
     * Returns the custom date field1 of this port requests.
     *
     * @return the custom date field1 of this port requests
     */
    @Override
    public Date getCustomDateField1()
    {
        return model.getCustomDateField1();
    }


    /**
     * Returns the custom date field2 of this port requests.
     *
     * @return the custom date field2 of this port requests
     */
    @Override
    public Date getCustomDateField2()
    {
        return model.getCustomDateField2();
    }


    /**
     * Returns the custom date field3 of this port requests.
     *
     * @return the custom date field3 of this port requests
     */
    @Override
    public Date getCustomDateField3()
    {
        return model.getCustomDateField3();
    }


    /**
     * Returns the custom date field4 of this port requests.
     *
     * @return the custom date field4 of this port requests
     */
    @Override
    public Date getCustomDateField4()
    {
        return model.getCustomDateField4();
    }


    /**
     * Returns the custom date field5 of this port requests.
     *
     * @return the custom date field5 of this port requests
     */
    @Override
    public Date getCustomDateField5()
    {
        return model.getCustomDateField5();
    }


    /**
     * Returns the customer firstname of this port requests.
     *
     * @return the customer firstname of this port requests
     */
    @Override
    public String getCustomerFirstname()
    {
        return model.getCustomerFirstname();
    }


    /**
     * Returns the customer lastname of this port requests.
     *
     * @return the customer lastname of this port requests
     */
    @Override
    public String getCustomerLastname()
    {
        return model.getCustomerLastname();
    }


    /**
     * Returns the custom field1 of this port requests.
     *
     * @return the custom field1 of this port requests
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this port requests.
     *
     * @return the custom field2 of this port requests
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this port requests.
     *
     * @return the custom field3 of this port requests
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this port requests.
     *
     * @return the custom field4 of this port requests
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this port requests.
     *
     * @return the custom field5 of this port requests
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this port requests.
     *
     * @return the custom num field1 of this port requests
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this port requests.
     *
     * @return the custom num field2 of this port requests
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this port requests.
     *
     * @return the custom num field3 of this port requests
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this port requests.
     *
     * @return the custom num field4 of this port requests
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this port requests.
     *
     * @return the custom num field5 of this port requests
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the dealer contact of this port requests.
     *
     * @return the dealer contact of this port requests
     */
    @Override
    public String getDealerContact()
    {
        return model.getDealerContact();
    }


    /**
     * Returns the dealer contact no of this port requests.
     *
     * @return the dealer contact no of this port requests
     */
    @Override
    public String getDealerContactNo()
    {
        return model.getDealerContactNo();
    }


    /**
     * Returns the dealer name of this port requests.
     *
     * @return the dealer name of this port requests
     */
    @Override
    public String getDealerName()
    {
        return model.getDealerName();
    }


    /**
     * Returns the device ID of this port requests.
     *
     * @return the device ID of this port requests
     */
    @Override
    public String getDeviceId()
    {
        return model.getDeviceId();
    }


    /**
     * Returns the email of this port requests.
     *
     * @return the email of this port requests
     */
    @Override
    public String getEmail()
    {
        return model.getEmail();
    }


    /**
     * Returns the last modified date of this port requests.
     *
     * @return the last modified date of this port requests
     */
    @Override
    public Date getLastModifiedDate()
    {
        return model.getLastModifiedDate();
    }


    /**
     * Returns the number to port of this port requests.
     *
     * @return the number to port of this port requests
     */
    @Override
    public String getNumberToPort()
    {
        return model.getNumberToPort();
    }


    /**
     * Returns the port direction of this port requests.
     *
     * @return the port direction of this port requests
     */
    @Override
    public String getPortDirection()
    {
        return model.getPortDirection();
    }


    /**
     * Returns the port request ID of this port requests.
     *
     * @return the port request ID of this port requests
     */
    @Override
    public long getPortRequestId()
    {
        return model.getPortRequestId();
    }


    /**
     * Returns the port status of this port requests.
     *
     * @return the port status of this port requests
     */
    @Override
    public int getPortStatus()
    {
        return model.getPortStatus();
    }


    /**
     * Returns the postal code of this port requests.
     *
     * @return the postal code of this port requests
     */
    @Override
    public String getPostalCode()
    {
        return model.getPostalCode();
    }


    /**
     * Returns the preferred window of this port requests.
     *
     * @return the preferred window of this port requests
     */
    @Override
    public String getPreferredWindow()
    {
        return model.getPreferredWindow();
    }


    /**
     * Returns the primary key of this port requests.
     *
     * @return the primary key of this port requests
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rejection reason of this port requests.
     *
     * @return the rejection reason of this port requests
     */
    @Override
    public String getRejectionReason()
    {
        return model.getRejectionReason();
    }


    /**
     * Returns the requested port date of this port requests.
     *
     * @return the requested port date of this port requests
     */
    @Override
    public Date getRequestedPortDate()
    {
        return model.getRequestedPortDate();
    }


    /**
     * Returns the state of this port requests.
     *
     * @return the state of this port requests
     */
    @Override
    public String getState()
    {
        return model.getState();
    }


    /**
     * Returns the subscriber ID of this port requests.
     *
     * @return the subscriber ID of this port requests
     */
    @Override
    public String getSubscriberId()
    {
        return model.getSubscriberId();
    }


    /**
     * Returns the transaction ID of this port requests.
     *
     * @return the transaction ID of this port requests
     */
    @Override
    public String getTransactionId()
    {
        return model.getTransactionId();
    }


    /**
     * Returns the validation pin of this port requests.
     *
     * @return the validation pin of this port requests
     */
    @Override
    public String getValidationPIN()
    {
        return model.getValidationPIN();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the account number of this port requests.
     *
     * @param accountNumber the account number of this port requests
     */
    @Override
    public void setAccountNumber(String accountNumber)
    {
        model.setAccountNumber(accountNumber);
    }


    /**
     * Sets the address line1 of this port requests.
     *
     * @param addressLine1 the address line1 of this port requests
     */
    @Override
    public void setAddressLine1(String addressLine1)
    {
        model.setAddressLine1(addressLine1);
    }


    /**
     * Sets the address line2 of this port requests.
     *
     * @param addressLine2 the address line2 of this port requests
     */
    @Override
    public void setAddressLine2(String addressLine2)
    {
        model.setAddressLine2(addressLine2);
    }


    /**
     * Sets the cancel dependencies of this port requests.
     *
     * @param cancelDependencies the cancel dependencies of this port requests
     */
    @Override
    public void setCancelDependencies(String cancelDependencies)
    {
        model.setCancelDependencies(cancelDependencies);
    }


    /**
     * Sets the city of this port requests.
     *
     * @param city the city of this port requests
     */
    @Override
    public void setCity(String city)
    {
        model.setCity(city);
    }


    /**
     * Sets the contact number of this port requests.
     *
     * @param contactNumber the contact number of this port requests
     */
    @Override
    public void setContactNumber(String contactNumber)
    {
        model.setContactNumber(contactNumber);
    }


    /**
     * Sets the country of this port requests.
     *
     * @param country the country of this port requests
     */
    @Override
    public void setCountry(long country)
    {
        model.setCountry(country);
    }


    /**
     * Sets the current provider ID of this port requests.
     *
     * @param currentProviderId the current provider ID of this port requests
     */
    @Override
    public void setCurrentProviderId(String currentProviderId)
    {
        model.setCurrentProviderId(currentProviderId);
    }


    /**
     * Sets the current provider name of this port requests.
     *
     * @param currentProviderName the current provider name of this port requests
     */
    @Override
    public void setCurrentProviderName(String currentProviderName)
    {
        model.setCurrentProviderName(currentProviderName);
    }


    /**
     * Sets the custom date field1 of this port requests.
     *
     * @param customDateField1 the custom date field1 of this port requests
     */
    @Override
    public void setCustomDateField1(Date customDateField1)
    {
        model.setCustomDateField1(customDateField1);
    }


    /**
     * Sets the custom date field2 of this port requests.
     *
     * @param customDateField2 the custom date field2 of this port requests
     */
    @Override
    public void setCustomDateField2(Date customDateField2)
    {
        model.setCustomDateField2(customDateField2);
    }


    /**
     * Sets the custom date field3 of this port requests.
     *
     * @param customDateField3 the custom date field3 of this port requests
     */
    @Override
    public void setCustomDateField3(Date customDateField3)
    {
        model.setCustomDateField3(customDateField3);
    }


    /**
     * Sets the custom date field4 of this port requests.
     *
     * @param customDateField4 the custom date field4 of this port requests
     */
    @Override
    public void setCustomDateField4(Date customDateField4)
    {
        model.setCustomDateField4(customDateField4);
    }


    /**
     * Sets the custom date field5 of this port requests.
     *
     * @param customDateField5 the custom date field5 of this port requests
     */
    @Override
    public void setCustomDateField5(Date customDateField5)
    {
        model.setCustomDateField5(customDateField5);
    }


    /**
     * Sets the customer firstname of this port requests.
     *
     * @param customerFirstname the customer firstname of this port requests
     */
    @Override
    public void setCustomerFirstname(String customerFirstname)
    {
        model.setCustomerFirstname(customerFirstname);
    }


    /**
     * Sets the customer lastname of this port requests.
     *
     * @param customerLastname the customer lastname of this port requests
     */
    @Override
    public void setCustomerLastname(String customerLastname)
    {
        model.setCustomerLastname(customerLastname);
    }


    /**
     * Sets the custom field1 of this port requests.
     *
     * @param customField1 the custom field1 of this port requests
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this port requests.
     *
     * @param customField2 the custom field2 of this port requests
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this port requests.
     *
     * @param customField3 the custom field3 of this port requests
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this port requests.
     *
     * @param customField4 the custom field4 of this port requests
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this port requests.
     *
     * @param customField5 the custom field5 of this port requests
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this port requests.
     *
     * @param customNumField1 the custom num field1 of this port requests
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this port requests.
     *
     * @param customNumField2 the custom num field2 of this port requests
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this port requests.
     *
     * @param customNumField3 the custom num field3 of this port requests
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this port requests.
     *
     * @param customNumField4 the custom num field4 of this port requests
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this port requests.
     *
     * @param customNumField5 the custom num field5 of this port requests
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the dealer contact of this port requests.
     *
     * @param dealerContact the dealer contact of this port requests
     */
    @Override
    public void setDealerContact(String dealerContact)
    {
        model.setDealerContact(dealerContact);
    }


    /**
     * Sets the dealer contact no of this port requests.
     *
     * @param dealerContactNo the dealer contact no of this port requests
     */
    @Override
    public void setDealerContactNo(String dealerContactNo)
    {
        model.setDealerContactNo(dealerContactNo);
    }


    /**
     * Sets the dealer name of this port requests.
     *
     * @param dealerName the dealer name of this port requests
     */
    @Override
    public void setDealerName(String dealerName)
    {
        model.setDealerName(dealerName);
    }


    /**
     * Sets the device ID of this port requests.
     *
     * @param deviceId the device ID of this port requests
     */
    @Override
    public void setDeviceId(String deviceId)
    {
        model.setDeviceId(deviceId);
    }


    /**
     * Sets the email of this port requests.
     *
     * @param email the email of this port requests
     */
    @Override
    public void setEmail(String email)
    {
        model.setEmail(email);
    }


    /**
     * Sets the last modified date of this port requests.
     *
     * @param lastModifiedDate the last modified date of this port requests
     */
    @Override
    public void setLastModifiedDate(Date lastModifiedDate)
    {
        model.setLastModifiedDate(lastModifiedDate);
    }


    /**
     * Sets the number to port of this port requests.
     *
     * @param numberToPort the number to port of this port requests
     */
    @Override
    public void setNumberToPort(String numberToPort)
    {
        model.setNumberToPort(numberToPort);
    }


    /**
     * Sets the port direction of this port requests.
     *
     * @param portDirection the port direction of this port requests
     */
    @Override
    public void setPortDirection(String portDirection)
    {
        model.setPortDirection(portDirection);
    }


    /**
     * Sets the port request ID of this port requests.
     *
     * @param portRequestId the port request ID of this port requests
     */
    @Override
    public void setPortRequestId(long portRequestId)
    {
        model.setPortRequestId(portRequestId);
    }


    /**
     * Sets the port status of this port requests.
     *
     * @param portStatus the port status of this port requests
     */
    @Override
    public void setPortStatus(int portStatus)
    {
        model.setPortStatus(portStatus);
    }


    /**
     * Sets the postal code of this port requests.
     *
     * @param postalCode the postal code of this port requests
     */
    @Override
    public void setPostalCode(String postalCode)
    {
        model.setPostalCode(postalCode);
    }


    /**
     * Sets the preferred window of this port requests.
     *
     * @param preferredWindow the preferred window of this port requests
     */
    @Override
    public void setPreferredWindow(String preferredWindow)
    {
        model.setPreferredWindow(preferredWindow);
    }


    /**
     * Sets the primary key of this port requests.
     *
     * @param primaryKey the primary key of this port requests
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rejection reason of this port requests.
     *
     * @param rejectionReason the rejection reason of this port requests
     */
    @Override
    public void setRejectionReason(String rejectionReason)
    {
        model.setRejectionReason(rejectionReason);
    }


    /**
     * Sets the requested port date of this port requests.
     *
     * @param requestedPortDate the requested port date of this port requests
     */
    @Override
    public void setRequestedPortDate(Date requestedPortDate)
    {
        model.setRequestedPortDate(requestedPortDate);
    }


    /**
     * Sets the state of this port requests.
     *
     * @param state the state of this port requests
     */
    @Override
    public void setState(String state)
    {
        model.setState(state);
    }


    /**
     * Sets the subscriber ID of this port requests.
     *
     * @param subscriberId the subscriber ID of this port requests
     */
    @Override
    public void setSubscriberId(String subscriberId)
    {
        model.setSubscriberId(subscriberId);
    }


    /**
     * Sets the transaction ID of this port requests.
     *
     * @param transactionId the transaction ID of this port requests
     */
    @Override
    public void setTransactionId(String transactionId)
    {
        model.setTransactionId(transactionId);
    }


    /**
     * Sets the validation pin of this port requests.
     *
     * @param validationPIN the validation pin of this port requests
     */
    @Override
    public void setValidationPIN(String validationPIN)
    {
        model.setValidationPIN(validationPIN);
    }


    @Override
    protected PortRequestsWrapper wrap(PortRequests portRequests)
    {
        return new PortRequestsWrapper(portRequests);
    }
}