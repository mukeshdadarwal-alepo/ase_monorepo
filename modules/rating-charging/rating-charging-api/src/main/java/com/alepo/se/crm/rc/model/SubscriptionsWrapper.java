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
package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Subscriptions}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Subscriptions
 * @generated
 */
public class SubscriptionsWrapper extends BaseModelWrapper<Subscriptions> implements ModelWrapper<Subscriptions>, Subscriptions
{

    public SubscriptionsWrapper(Subscriptions subscriptions)
    {
        super(subscriptions);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("subscriptionIndex", getSubscriptionIndex());
        attributes.put("msisdn", getMsisdn());
        attributes.put("imsi", getImsi());
        attributes.put("sip_uri", getSip_uri());
        attributes.put("user_nai", getUser_nai());
        attributes.put("subscriberId", getSubscriberId());
        attributes.put("parentAccountId", getParentAccountId());
        attributes.put("subscriptionCategory", getSubscriptionCategory());
        attributes.put("subscriptionTokens", getSubscriptionTokens());
        attributes.put("ratingTokens", getRatingTokens());
        attributes.put("priorityTokens", getPriorityTokens());
        attributes.put("emailAddress", getEmailAddress());
        attributes.put("mobile", getMobile());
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
        attributes.put("customNumField6", getCustomNumField6());
        attributes.put("customNumField7", getCustomNumField7());
        attributes.put("customNumField8", getCustomNumField8());
        attributes.put("customNumField9", getCustomNumField9());
        attributes.put("customNumField10", getCustomNumField10());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("gracePeriodExpiration", getGracePeriodExpiration());
        attributes.put("startDate", getStartDate());
        attributes.put("barringStatus", getBarringStatus());
        attributes.put("upbCharge", isUpbCharge());
        attributes.put("subscriptionActive", getSubscriptionActive());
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
        Long subscriptionIndex = (Long) attributes.get("subscriptionIndex");
        if (subscriptionIndex != null)
        {
            setSubscriptionIndex(subscriptionIndex);
        }
        String msisdn = (String) attributes.get("msisdn");
        if (msisdn != null)
        {
            setMsisdn(msisdn);
        }
        String imsi = (String) attributes.get("imsi");
        if (imsi != null)
        {
            setImsi(imsi);
        }
        String sip_uri = (String) attributes.get("sip_uri");
        if (sip_uri != null)
        {
            setSip_uri(sip_uri);
        }
        String user_nai = (String) attributes.get("user_nai");
        if (user_nai != null)
        {
            setUser_nai(user_nai);
        }
        String subscriberId = (String) attributes.get("subscriberId");
        if (subscriberId != null)
        {
            setSubscriberId(subscriberId);
        }
        Integer parentAccountId = (Integer) attributes.get("parentAccountId");
        if (parentAccountId != null)
        {
            setParentAccountId(parentAccountId);
        }
        String subscriptionCategory = (String) attributes.get("subscriptionCategory");
        if (subscriptionCategory != null)
        {
            setSubscriptionCategory(subscriptionCategory);
        }
        String subscriptionTokens = (String) attributes.get("subscriptionTokens");
        if (subscriptionTokens != null)
        {
            setSubscriptionTokens(subscriptionTokens);
        }
        String ratingTokens = (String) attributes.get("ratingTokens");
        if (ratingTokens != null)
        {
            setRatingTokens(ratingTokens);
        }
        String priorityTokens = (String) attributes.get("priorityTokens");
        if (priorityTokens != null)
        {
            setPriorityTokens(priorityTokens);
        }
        String emailAddress = (String) attributes.get("emailAddress");
        if (emailAddress != null)
        {
            setEmailAddress(emailAddress);
        }
        String mobile = (String) attributes.get("mobile");
        if (mobile != null)
        {
            setMobile(mobile);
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
        Integer customNumField6 = (Integer) attributes.get("customNumField6");
        if (customNumField6 != null)
        {
            setCustomNumField6(customNumField6);
        }
        Integer customNumField7 = (Integer) attributes.get("customNumField7");
        if (customNumField7 != null)
        {
            setCustomNumField7(customNumField7);
        }
        Integer customNumField8 = (Integer) attributes.get("customNumField8");
        if (customNumField8 != null)
        {
            setCustomNumField8(customNumField8);
        }
        Integer customNumField9 = (Integer) attributes.get("customNumField9");
        if (customNumField9 != null)
        {
            setCustomNumField9(customNumField9);
        }
        Integer customNumField10 = (Integer) attributes.get("customNumField10");
        if (customNumField10 != null)
        {
            setCustomNumField10(customNumField10);
        }
        Date expiryDate = (Date) attributes.get("expiryDate");
        if (expiryDate != null)
        {
            setExpiryDate(expiryDate);
        }
        Date gracePeriodExpiration = (Date) attributes.get("gracePeriodExpiration");
        if (gracePeriodExpiration != null)
        {
            setGracePeriodExpiration(gracePeriodExpiration);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Integer barringStatus = (Integer) attributes.get("barringStatus");
        if (barringStatus != null)
        {
            setBarringStatus(barringStatus);
        }
        Boolean upbCharge = (Boolean) attributes.get("upbCharge");
        if (upbCharge != null)
        {
            setUpbCharge(upbCharge);
        }
        Integer subscriptionActive = (Integer) attributes.get("subscriptionActive");
        if (subscriptionActive != null)
        {
            setSubscriptionActive(subscriptionActive);
        }
    }


    /**
     * Returns the barring status of this subscriptions.
     *
     * @return the barring status of this subscriptions
     */
    @Override
    public int getBarringStatus()
    {
        return model.getBarringStatus();
    }


    /**
     * Returns the company ID of this subscriptions.
     *
     * @return the company ID of this subscriptions
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom field1 of this subscriptions.
     *
     * @return the custom field1 of this subscriptions
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field10 of this subscriptions.
     *
     * @return the custom field10 of this subscriptions
     */
    @Override
    public String getCustomField10()
    {
        return model.getCustomField10();
    }


    /**
     * Returns the custom field2 of this subscriptions.
     *
     * @return the custom field2 of this subscriptions
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this subscriptions.
     *
     * @return the custom field3 of this subscriptions
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this subscriptions.
     *
     * @return the custom field4 of this subscriptions
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this subscriptions.
     *
     * @return the custom field5 of this subscriptions
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom field6 of this subscriptions.
     *
     * @return the custom field6 of this subscriptions
     */
    @Override
    public String getCustomField6()
    {
        return model.getCustomField6();
    }


    /**
     * Returns the custom field7 of this subscriptions.
     *
     * @return the custom field7 of this subscriptions
     */
    @Override
    public String getCustomField7()
    {
        return model.getCustomField7();
    }


    /**
     * Returns the custom field8 of this subscriptions.
     *
     * @return the custom field8 of this subscriptions
     */
    @Override
    public String getCustomField8()
    {
        return model.getCustomField8();
    }


    /**
     * Returns the custom field9 of this subscriptions.
     *
     * @return the custom field9 of this subscriptions
     */
    @Override
    public String getCustomField9()
    {
        return model.getCustomField9();
    }


    /**
     * Returns the custom num field1 of this subscriptions.
     *
     * @return the custom num field1 of this subscriptions
     */
    @Override
    public int getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field10 of this subscriptions.
     *
     * @return the custom num field10 of this subscriptions
     */
    @Override
    public int getCustomNumField10()
    {
        return model.getCustomNumField10();
    }


    /**
     * Returns the custom num field2 of this subscriptions.
     *
     * @return the custom num field2 of this subscriptions
     */
    @Override
    public int getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this subscriptions.
     *
     * @return the custom num field3 of this subscriptions
     */
    @Override
    public int getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this subscriptions.
     *
     * @return the custom num field4 of this subscriptions
     */
    @Override
    public int getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this subscriptions.
     *
     * @return the custom num field5 of this subscriptions
     */
    @Override
    public int getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the custom num field6 of this subscriptions.
     *
     * @return the custom num field6 of this subscriptions
     */
    @Override
    public int getCustomNumField6()
    {
        return model.getCustomNumField6();
    }


    /**
     * Returns the custom num field7 of this subscriptions.
     *
     * @return the custom num field7 of this subscriptions
     */
    @Override
    public int getCustomNumField7()
    {
        return model.getCustomNumField7();
    }


    /**
     * Returns the custom num field8 of this subscriptions.
     *
     * @return the custom num field8 of this subscriptions
     */
    @Override
    public int getCustomNumField8()
    {
        return model.getCustomNumField8();
    }


    /**
     * Returns the custom num field9 of this subscriptions.
     *
     * @return the custom num field9 of this subscriptions
     */
    @Override
    public int getCustomNumField9()
    {
        return model.getCustomNumField9();
    }


    /**
     * Returns the email address of this subscriptions.
     *
     * @return the email address of this subscriptions
     */
    @Override
    public String getEmailAddress()
    {
        return model.getEmailAddress();
    }


    /**
     * Returns the expiry date of this subscriptions.
     *
     * @return the expiry date of this subscriptions
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Returns the grace period expiration of this subscriptions.
     *
     * @return the grace period expiration of this subscriptions
     */
    @Override
    public Date getGracePeriodExpiration()
    {
        return model.getGracePeriodExpiration();
    }


    /**
     * Returns the imsi of this subscriptions.
     *
     * @return the imsi of this subscriptions
     */
    @Override
    public String getImsi()
    {
        return model.getImsi();
    }


    /**
     * Returns the mobile of this subscriptions.
     *
     * @return the mobile of this subscriptions
     */
    @Override
    public String getMobile()
    {
        return model.getMobile();
    }


    /**
     * Returns the msisdn of this subscriptions.
     *
     * @return the msisdn of this subscriptions
     */
    @Override
    public String getMsisdn()
    {
        return model.getMsisdn();
    }


    /**
     * Returns the parent account ID of this subscriptions.
     *
     * @return the parent account ID of this subscriptions
     */
    @Override
    public int getParentAccountId()
    {
        return model.getParentAccountId();
    }


    /**
     * Returns the primary key of this subscriptions.
     *
     * @return the primary key of this subscriptions
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority tokens of this subscriptions.
     *
     * @return the priority tokens of this subscriptions
     */
    @Override
    public String getPriorityTokens()
    {
        return model.getPriorityTokens();
    }


    /**
     * Returns the rating tokens of this subscriptions.
     *
     * @return the rating tokens of this subscriptions
     */
    @Override
    public String getRatingTokens()
    {
        return model.getRatingTokens();
    }


    /**
     * Returns the sip_uri of this subscriptions.
     *
     * @return the sip_uri of this subscriptions
     */
    @Override
    public String getSip_uri()
    {
        return model.getSip_uri();
    }


    /**
     * Returns the start date of this subscriptions.
     *
     * @return the start date of this subscriptions
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the subscriber ID of this subscriptions.
     *
     * @return the subscriber ID of this subscriptions
     */
    @Override
    public String getSubscriberId()
    {
        return model.getSubscriberId();
    }


    /**
     * Returns the subscription active of this subscriptions.
     *
     * @return the subscription active of this subscriptions
     */
    @Override
    public int getSubscriptionActive()
    {
        return model.getSubscriptionActive();
    }


    /**
     * Returns the subscription category of this subscriptions.
     *
     * @return the subscription category of this subscriptions
     */
    @Override
    public String getSubscriptionCategory()
    {
        return model.getSubscriptionCategory();
    }


    /**
     * Returns the subscription index of this subscriptions.
     *
     * @return the subscription index of this subscriptions
     */
    @Override
    public long getSubscriptionIndex()
    {
        return model.getSubscriptionIndex();
    }


    /**
     * Returns the subscription tokens of this subscriptions.
     *
     * @return the subscription tokens of this subscriptions
     */
    @Override
    public String getSubscriptionTokens()
    {
        return model.getSubscriptionTokens();
    }


    /**
     * Returns the upb charge of this subscriptions.
     *
     * @return the upb charge of this subscriptions
     */
    @Override
    public boolean getUpbCharge()
    {
        return model.getUpbCharge();
    }


    /**
     * Returns the user_nai of this subscriptions.
     *
     * @return the user_nai of this subscriptions
     */
    @Override
    public String getUser_nai()
    {
        return model.getUser_nai();
    }


    /**
     * Returns <code>true</code> if this subscriptions is upb charge.
     *
     * @return <code>true</code> if this subscriptions is upb charge; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isUpbCharge()
    {
        return model.isUpbCharge();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the barring status of this subscriptions.
     *
     * @param barringStatus the barring status of this subscriptions
     */
    @Override
    public void setBarringStatus(int barringStatus)
    {
        model.setBarringStatus(barringStatus);
    }


    /**
     * Sets the company ID of this subscriptions.
     *
     * @param companyId the company ID of this subscriptions
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom field1 of this subscriptions.
     *
     * @param customField1 the custom field1 of this subscriptions
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field10 of this subscriptions.
     *
     * @param customField10 the custom field10 of this subscriptions
     */
    @Override
    public void setCustomField10(String customField10)
    {
        model.setCustomField10(customField10);
    }


    /**
     * Sets the custom field2 of this subscriptions.
     *
     * @param customField2 the custom field2 of this subscriptions
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this subscriptions.
     *
     * @param customField3 the custom field3 of this subscriptions
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this subscriptions.
     *
     * @param customField4 the custom field4 of this subscriptions
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this subscriptions.
     *
     * @param customField5 the custom field5 of this subscriptions
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom field6 of this subscriptions.
     *
     * @param customField6 the custom field6 of this subscriptions
     */
    @Override
    public void setCustomField6(String customField6)
    {
        model.setCustomField6(customField6);
    }


    /**
     * Sets the custom field7 of this subscriptions.
     *
     * @param customField7 the custom field7 of this subscriptions
     */
    @Override
    public void setCustomField7(String customField7)
    {
        model.setCustomField7(customField7);
    }


    /**
     * Sets the custom field8 of this subscriptions.
     *
     * @param customField8 the custom field8 of this subscriptions
     */
    @Override
    public void setCustomField8(String customField8)
    {
        model.setCustomField8(customField8);
    }


    /**
     * Sets the custom field9 of this subscriptions.
     *
     * @param customField9 the custom field9 of this subscriptions
     */
    @Override
    public void setCustomField9(String customField9)
    {
        model.setCustomField9(customField9);
    }


    /**
     * Sets the custom num field1 of this subscriptions.
     *
     * @param customNumField1 the custom num field1 of this subscriptions
     */
    @Override
    public void setCustomNumField1(int customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field10 of this subscriptions.
     *
     * @param customNumField10 the custom num field10 of this subscriptions
     */
    @Override
    public void setCustomNumField10(int customNumField10)
    {
        model.setCustomNumField10(customNumField10);
    }


    /**
     * Sets the custom num field2 of this subscriptions.
     *
     * @param customNumField2 the custom num field2 of this subscriptions
     */
    @Override
    public void setCustomNumField2(int customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this subscriptions.
     *
     * @param customNumField3 the custom num field3 of this subscriptions
     */
    @Override
    public void setCustomNumField3(int customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this subscriptions.
     *
     * @param customNumField4 the custom num field4 of this subscriptions
     */
    @Override
    public void setCustomNumField4(int customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this subscriptions.
     *
     * @param customNumField5 the custom num field5 of this subscriptions
     */
    @Override
    public void setCustomNumField5(int customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the custom num field6 of this subscriptions.
     *
     * @param customNumField6 the custom num field6 of this subscriptions
     */
    @Override
    public void setCustomNumField6(int customNumField6)
    {
        model.setCustomNumField6(customNumField6);
    }


    /**
     * Sets the custom num field7 of this subscriptions.
     *
     * @param customNumField7 the custom num field7 of this subscriptions
     */
    @Override
    public void setCustomNumField7(int customNumField7)
    {
        model.setCustomNumField7(customNumField7);
    }


    /**
     * Sets the custom num field8 of this subscriptions.
     *
     * @param customNumField8 the custom num field8 of this subscriptions
     */
    @Override
    public void setCustomNumField8(int customNumField8)
    {
        model.setCustomNumField8(customNumField8);
    }


    /**
     * Sets the custom num field9 of this subscriptions.
     *
     * @param customNumField9 the custom num field9 of this subscriptions
     */
    @Override
    public void setCustomNumField9(int customNumField9)
    {
        model.setCustomNumField9(customNumField9);
    }


    /**
     * Sets the email address of this subscriptions.
     *
     * @param emailAddress the email address of this subscriptions
     */
    @Override
    public void setEmailAddress(String emailAddress)
    {
        model.setEmailAddress(emailAddress);
    }


    /**
     * Sets the expiry date of this subscriptions.
     *
     * @param expiryDate the expiry date of this subscriptions
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets the grace period expiration of this subscriptions.
     *
     * @param gracePeriodExpiration the grace period expiration of this subscriptions
     */
    @Override
    public void setGracePeriodExpiration(Date gracePeriodExpiration)
    {
        model.setGracePeriodExpiration(gracePeriodExpiration);
    }


    /**
     * Sets the imsi of this subscriptions.
     *
     * @param imsi the imsi of this subscriptions
     */
    @Override
    public void setImsi(String imsi)
    {
        model.setImsi(imsi);
    }


    /**
     * Sets the mobile of this subscriptions.
     *
     * @param mobile the mobile of this subscriptions
     */
    @Override
    public void setMobile(String mobile)
    {
        model.setMobile(mobile);
    }


    /**
     * Sets the msisdn of this subscriptions.
     *
     * @param msisdn the msisdn of this subscriptions
     */
    @Override
    public void setMsisdn(String msisdn)
    {
        model.setMsisdn(msisdn);
    }


    /**
     * Sets the parent account ID of this subscriptions.
     *
     * @param parentAccountId the parent account ID of this subscriptions
     */
    @Override
    public void setParentAccountId(int parentAccountId)
    {
        model.setParentAccountId(parentAccountId);
    }


    /**
     * Sets the primary key of this subscriptions.
     *
     * @param primaryKey the primary key of this subscriptions
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority tokens of this subscriptions.
     *
     * @param priorityTokens the priority tokens of this subscriptions
     */
    @Override
    public void setPriorityTokens(String priorityTokens)
    {
        model.setPriorityTokens(priorityTokens);
    }


    /**
     * Sets the rating tokens of this subscriptions.
     *
     * @param ratingTokens the rating tokens of this subscriptions
     */
    @Override
    public void setRatingTokens(String ratingTokens)
    {
        model.setRatingTokens(ratingTokens);
    }


    /**
     * Sets the sip_uri of this subscriptions.
     *
     * @param sip_uri the sip_uri of this subscriptions
     */
    @Override
    public void setSip_uri(String sip_uri)
    {
        model.setSip_uri(sip_uri);
    }


    /**
     * Sets the start date of this subscriptions.
     *
     * @param startDate the start date of this subscriptions
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the subscriber ID of this subscriptions.
     *
     * @param subscriberId the subscriber ID of this subscriptions
     */
    @Override
    public void setSubscriberId(String subscriberId)
    {
        model.setSubscriberId(subscriberId);
    }


    /**
     * Sets the subscription active of this subscriptions.
     *
     * @param subscriptionActive the subscription active of this subscriptions
     */
    @Override
    public void setSubscriptionActive(int subscriptionActive)
    {
        model.setSubscriptionActive(subscriptionActive);
    }


    /**
     * Sets the subscription category of this subscriptions.
     *
     * @param subscriptionCategory the subscription category of this subscriptions
     */
    @Override
    public void setSubscriptionCategory(String subscriptionCategory)
    {
        model.setSubscriptionCategory(subscriptionCategory);
    }


    /**
     * Sets the subscription index of this subscriptions.
     *
     * @param subscriptionIndex the subscription index of this subscriptions
     */
    @Override
    public void setSubscriptionIndex(long subscriptionIndex)
    {
        model.setSubscriptionIndex(subscriptionIndex);
    }


    /**
     * Sets the subscription tokens of this subscriptions.
     *
     * @param subscriptionTokens the subscription tokens of this subscriptions
     */
    @Override
    public void setSubscriptionTokens(String subscriptionTokens)
    {
        model.setSubscriptionTokens(subscriptionTokens);
    }


    /**
     * Sets whether this subscriptions is upb charge.
     *
     * @param upbCharge the upb charge of this subscriptions
     */
    @Override
    public void setUpbCharge(boolean upbCharge)
    {
        model.setUpbCharge(upbCharge);
    }


    /**
     * Sets the user_nai of this subscriptions.
     *
     * @param user_nai the user_nai of this subscriptions
     */
    @Override
    public void setUser_nai(String user_nai)
    {
        model.setUser_nai(user_nai);
    }


    @Override
    protected SubscriptionsWrapper wrap(Subscriptions subscriptions)
    {
        return new SubscriptionsWrapper(subscriptions);
    }
}