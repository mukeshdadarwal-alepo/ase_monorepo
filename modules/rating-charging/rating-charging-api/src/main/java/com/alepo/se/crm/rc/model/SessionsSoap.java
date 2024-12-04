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
 * {@link com.alepo.se.crm.rc.service.http.SessionsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class SessionsSoap implements Serializable
{

    public static SessionsSoap toSoapModel(Sessions model)
    {
        SessionsSoap soapModel = new SessionsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setSessionId(model.getSessionId());
        soapModel.setOriginHost(model.getOriginHost());
        soapModel.setDestinationHost(model.getDestinationHost());
        soapModel.setOriginRealm(model.getOriginRealm());
        soapModel.setFramedIpAddress(model.getFramedIpAddress());
        soapModel.setStartDateTime(model.getStartDateTime());
        soapModel.setLastUpdateTime(model.getLastUpdateTime());
        soapModel.setPolicyName(model.getPolicyName());
        soapModel.setSubscriptionIndex(model.getSubscriptionIndex());
        soapModel.setDestinationRealm(model.getDestinationRealm());
        soapModel.setChargeLabel(model.getChargeLabel());
        soapModel.setAcculumulatedBanks(model.getAcculumulatedBanks());
        return soapModel;
    }


    public static SessionsSoap[] toSoapModels(Sessions[] models)
    {
        SessionsSoap[] soapModels = new SessionsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static SessionsSoap[][] toSoapModels(Sessions[][] models)
    {
        SessionsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new SessionsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new SessionsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static SessionsSoap[] toSoapModels(List<Sessions> models)
    {
        List<SessionsSoap> soapModels = new ArrayList<SessionsSoap>(models.size());
        for (Sessions model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new SessionsSoap[soapModels.size()]);
    }


    public SessionsSoap()
    {
    }


    public String getPrimaryKey()
    {
        return _sessionId;
    }


    public void setPrimaryKey(String pk)
    {
        setSessionId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getSessionId()
    {
        return _sessionId;
    }


    public void setSessionId(String sessionId)
    {
        _sessionId = sessionId;
    }


    public String getOriginHost()
    {
        return _originHost;
    }


    public void setOriginHost(String originHost)
    {
        _originHost = originHost;
    }


    public String getDestinationHost()
    {
        return _destinationHost;
    }


    public void setDestinationHost(String destinationHost)
    {
        _destinationHost = destinationHost;
    }


    public String getOriginRealm()
    {
        return _originRealm;
    }


    public void setOriginRealm(String originRealm)
    {
        _originRealm = originRealm;
    }


    public int getFramedIpAddress()
    {
        return _framedIpAddress;
    }


    public void setFramedIpAddress(int framedIpAddress)
    {
        _framedIpAddress = framedIpAddress;
    }


    public Date getStartDateTime()
    {
        return _startDateTime;
    }


    public void setStartDateTime(Date startDateTime)
    {
        _startDateTime = startDateTime;
    }


    public Date getLastUpdateTime()
    {
        return _lastUpdateTime;
    }


    public void setLastUpdateTime(Date lastUpdateTime)
    {
        _lastUpdateTime = lastUpdateTime;
    }


    public String getPolicyName()
    {
        return _policyName;
    }


    public void setPolicyName(String policyName)
    {
        _policyName = policyName;
    }


    public long getSubscriptionIndex()
    {
        return _subscriptionIndex;
    }


    public void setSubscriptionIndex(long subscriptionIndex)
    {
        _subscriptionIndex = subscriptionIndex;
    }


    public String getDestinationRealm()
    {
        return _destinationRealm;
    }


    public void setDestinationRealm(String destinationRealm)
    {
        _destinationRealm = destinationRealm;
    }


    public String getChargeLabel()
    {
        return _chargeLabel;
    }


    public void setChargeLabel(String chargeLabel)
    {
        _chargeLabel = chargeLabel;
    }


    public String getAcculumulatedBanks()
    {
        return _acculumulatedBanks;
    }


    public void setAcculumulatedBanks(String acculumulatedBanks)
    {
        _acculumulatedBanks = acculumulatedBanks;
    }

    private long _companyId;
    private String _sessionId;
    private String _originHost;
    private String _destinationHost;
    private String _originRealm;
    private int _framedIpAddress;
    private Date _startDateTime;
    private Date _lastUpdateTime;
    private String _policyName;
    private long _subscriptionIndex;
    private String _destinationRealm;
    private String _chargeLabel;
    private String _acculumulatedBanks;
}