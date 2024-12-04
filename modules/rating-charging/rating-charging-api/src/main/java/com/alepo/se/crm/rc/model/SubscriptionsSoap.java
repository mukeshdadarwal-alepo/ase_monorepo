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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.rc.service.http.SubscriptionsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriptionsSoap implements Serializable
{

    public static SubscriptionsSoap toSoapModel(Subscriptions model)
    {
        SubscriptionsSoap soapModel = new SubscriptionsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSubscriptionIndex(model.getSubscriptionIndex());
        soapModel.setMsisdn(model.getMsisdn());
        soapModel.setImsi(model.getImsi());
        soapModel.setSip_uri(model.getSip_uri());
        soapModel.setUser_nai(model.getUser_nai());
        soapModel.setSubscriberId(model.getSubscriberId());
        soapModel.setParentAccountId(model.getParentAccountId());
        soapModel.setSubscriptionCategory(model.getSubscriptionCategory());
        soapModel.setSubscriptionTokens(model.getSubscriptionTokens());
        soapModel.setRatingTokens(model.getRatingTokens());
        soapModel.setPriorityTokens(model.getPriorityTokens());
        soapModel.setEmailAddress(model.getEmailAddress());
        soapModel.setMobile(model.getMobile());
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
        soapModel.setCustomNumField6(model.getCustomNumField6());
        soapModel.setCustomNumField7(model.getCustomNumField7());
        soapModel.setCustomNumField8(model.getCustomNumField8());
        soapModel.setCustomNumField9(model.getCustomNumField9());
        soapModel.setCustomNumField10(model.getCustomNumField10());
        soapModel.setExpiryDate(model.getExpiryDate());
        soapModel.setGracePeriodExpiration(model.getGracePeriodExpiration());
        soapModel.setStartDate(model.getStartDate());
        soapModel.setBarringStatus(model.getBarringStatus());
        soapModel.setUpbCharge(model.isUpbCharge());
        soapModel.setSubscriptionActive(model.getSubscriptionActive());
        return soapModel;
    }


    public static SubscriptionsSoap[] toSoapModels(Subscriptions[] models)
    {
        SubscriptionsSoap[] soapModels = new SubscriptionsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriptionsSoap[][] toSoapModels(Subscriptions[][] models)
    {
        SubscriptionsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriptionsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriptionsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriptionsSoap[] toSoapModels(List<Subscriptions> models)
    {
        List<SubscriptionsSoap> soapModels = new ArrayList<SubscriptionsSoap>(models.size());
        for (Subscriptions model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriptionsSoap[soapModels.size()]);
    }


    public SubscriptionsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _subscriptionIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setSubscriptionIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSubscriptionIndex()
    {
        return _subscriptionIndex;
    }


    public void setSubscriptionIndex(long subscriptionIndex)
    {
        _subscriptionIndex = subscriptionIndex;
    }


    public String getMsisdn()
    {
        return _msisdn;
    }


    public void setMsisdn(String msisdn)
    {
        _msisdn = msisdn;
    }


    public String getImsi()
    {
        return _imsi;
    }


    public void setImsi(String imsi)
    {
        _imsi = imsi;
    }


    public String getSip_uri()
    {
        return _sip_uri;
    }


    public void setSip_uri(String sip_uri)
    {
        _sip_uri = sip_uri;
    }


    public String getUser_nai()
    {
        return _user_nai;
    }


    public void setUser_nai(String user_nai)
    {
        _user_nai = user_nai;
    }


    public String getSubscriberId()
    {
        return _subscriberId;
    }


    public void setSubscriberId(String subscriberId)
    {
        _subscriberId = subscriberId;
    }


    public int getParentAccountId()
    {
        return _parentAccountId;
    }


    public void setParentAccountId(int parentAccountId)
    {
        _parentAccountId = parentAccountId;
    }


    public String getSubscriptionCategory()
    {
        return _subscriptionCategory;
    }


    public void setSubscriptionCategory(String subscriptionCategory)
    {
        _subscriptionCategory = subscriptionCategory;
    }


    public String getSubscriptionTokens()
    {
        return _subscriptionTokens;
    }


    public void setSubscriptionTokens(String subscriptionTokens)
    {
        _subscriptionTokens = subscriptionTokens;
    }


    public String getRatingTokens()
    {
        return _ratingTokens;
    }


    public void setRatingTokens(String ratingTokens)
    {
        _ratingTokens = ratingTokens;
    }


    public String getPriorityTokens()
    {
        return _priorityTokens;
    }


    public void setPriorityTokens(String priorityTokens)
    {
        _priorityTokens = priorityTokens;
    }


    public String getEmailAddress()
    {
        return _emailAddress;
    }


    public void setEmailAddress(String emailAddress)
    {
        _emailAddress = emailAddress;
    }


    public String getMobile()
    {
        return _mobile;
    }


    public void setMobile(String mobile)
    {
        _mobile = mobile;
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


    public int getCustomNumField6()
    {
        return _customNumField6;
    }


    public void setCustomNumField6(int customNumField6)
    {
        _customNumField6 = customNumField6;
    }


    public int getCustomNumField7()
    {
        return _customNumField7;
    }


    public void setCustomNumField7(int customNumField7)
    {
        _customNumField7 = customNumField7;
    }


    public int getCustomNumField8()
    {
        return _customNumField8;
    }


    public void setCustomNumField8(int customNumField8)
    {
        _customNumField8 = customNumField8;
    }


    public int getCustomNumField9()
    {
        return _customNumField9;
    }


    public void setCustomNumField9(int customNumField9)
    {
        _customNumField9 = customNumField9;
    }


    public int getCustomNumField10()
    {
        return _customNumField10;
    }


    public void setCustomNumField10(int customNumField10)
    {
        _customNumField10 = customNumField10;
    }


    public Date getExpiryDate()
    {
        return _expiryDate;
    }


    public void setExpiryDate(Date expiryDate)
    {
        _expiryDate = expiryDate;
    }


    public Date getGracePeriodExpiration()
    {
        return _gracePeriodExpiration;
    }


    public void setGracePeriodExpiration(Date gracePeriodExpiration)
    {
        _gracePeriodExpiration = gracePeriodExpiration;
    }


    public Date getStartDate()
    {
        return _startDate;
    }


    public void setStartDate(Date startDate)
    {
        _startDate = startDate;
    }


    public int getBarringStatus()
    {
        return _barringStatus;
    }


    public void setBarringStatus(int barringStatus)
    {
        _barringStatus = barringStatus;
    }


    public boolean getUpbCharge()
    {
        return _upbCharge;
    }


    public boolean isUpbCharge()
    {
        return _upbCharge;
    }


    public void setUpbCharge(boolean upbCharge)
    {
        _upbCharge = upbCharge;
    }


    public int getSubscriptionActive()
    {
        return _subscriptionActive;
    }


    public void setSubscriptionActive(int subscriptionActive)
    {
        _subscriptionActive = subscriptionActive;
    }

    private long _companyId;
    private long _subscriptionIndex;
    private String _msisdn;
    private String _imsi;
    private String _sip_uri;
    private String _user_nai;
    private String _subscriberId;
    private int _parentAccountId;
    private String _subscriptionCategory;
    private String _subscriptionTokens;
    private String _ratingTokens;
    private String _priorityTokens;
    private String _emailAddress;
    private String _mobile;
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
    private int _customNumField6;
    private int _customNumField7;
    private int _customNumField8;
    private int _customNumField9;
    private int _customNumField10;
    private Date _expiryDate;
    private Date _gracePeriodExpiration;
    private Date _startDate;
    private int _barringStatus;
    private boolean _upbCharge;
    private int _subscriptionActive;
}