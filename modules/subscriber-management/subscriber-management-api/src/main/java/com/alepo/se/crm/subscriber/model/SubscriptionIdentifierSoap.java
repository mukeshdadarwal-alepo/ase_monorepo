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
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.subscriber.service.http.SubscriptionIdentifierServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SubscriptionIdentifierSoap implements Serializable
{

    public static SubscriptionIdentifierSoap toSoapModel(SubscriptionIdentifier model)
    {
        SubscriptionIdentifierSoap soapModel = new SubscriptionIdentifierSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSubscriptionIdentifierIndex(model.getSubscriptionIdentifierIndex());
        soapModel.setSubscriberIndex(model.getSubscriberIndex());
        soapModel.setIdentifierKey(model.getIdentifierKey());
        soapModel.setIdentifierValue(model.getIdentifierValue());
        soapModel.setSubscriptionType(model.getSubscriptionType());
        return soapModel;
    }


    public static SubscriptionIdentifierSoap[] toSoapModels(SubscriptionIdentifier[] models)
    {
        SubscriptionIdentifierSoap[] soapModels = new SubscriptionIdentifierSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SubscriptionIdentifierSoap[][] toSoapModels(SubscriptionIdentifier[][] models)
    {
        SubscriptionIdentifierSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SubscriptionIdentifierSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SubscriptionIdentifierSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SubscriptionIdentifierSoap[] toSoapModels(List<SubscriptionIdentifier> models)
    {
        List<SubscriptionIdentifierSoap> soapModels = new ArrayList<SubscriptionIdentifierSoap>(models.size());
        for (SubscriptionIdentifier model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SubscriptionIdentifierSoap[soapModels.size()]);
    }


    public SubscriptionIdentifierSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _subscriptionIdentifierIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setSubscriptionIdentifierIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getSubscriptionIdentifierIndex()
    {
        return _subscriptionIdentifierIndex;
    }


    public void setSubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
    {
        _subscriptionIdentifierIndex = subscriptionIdentifierIndex;
    }


    public long getSubscriberIndex()
    {
        return _subscriberIndex;
    }


    public void setSubscriberIndex(long subscriberIndex)
    {
        _subscriberIndex = subscriberIndex;
    }


    public String getIdentifierKey()
    {
        return _identifierKey;
    }


    public void setIdentifierKey(String identifierKey)
    {
        _identifierKey = identifierKey;
    }


    public String getIdentifierValue()
    {
        return _identifierValue;
    }


    public void setIdentifierValue(String identifierValue)
    {
        _identifierValue = identifierValue;
    }


    public String getSubscriptionType()
    {
        return _subscriptionType;
    }


    public void setSubscriptionType(String subscriptionType)
    {
        _subscriptionType = subscriptionType;
    }

    private long _companyId;
    private long _subscriptionIdentifierIndex;
    private long _subscriberIndex;
    private String _identifierKey;
    private String _identifierValue;
    private String _subscriptionType;
}