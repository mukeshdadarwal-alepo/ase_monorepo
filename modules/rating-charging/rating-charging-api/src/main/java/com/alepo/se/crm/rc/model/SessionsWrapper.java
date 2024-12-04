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
 * This class is a wrapper for {@link Sessions}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Sessions
 * @generated
 */
public class SessionsWrapper extends BaseModelWrapper<Sessions> implements ModelWrapper<Sessions>, Sessions
{

    public SessionsWrapper(Sessions sessions)
    {
        super(sessions);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("sessionId", getSessionId());
        attributes.put("originHost", getOriginHost());
        attributes.put("destinationHost", getDestinationHost());
        attributes.put("originRealm", getOriginRealm());
        attributes.put("framedIpAddress", getFramedIpAddress());
        attributes.put("startDateTime", getStartDateTime());
        attributes.put("lastUpdateTime", getLastUpdateTime());
        attributes.put("policyName", getPolicyName());
        attributes.put("subscriptionIndex", getSubscriptionIndex());
        attributes.put("destinationRealm", getDestinationRealm());
        attributes.put("chargeLabel", getChargeLabel());
        attributes.put("acculumulatedBanks", getAcculumulatedBanks());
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
        String sessionId = (String) attributes.get("sessionId");
        if (sessionId != null)
        {
            setSessionId(sessionId);
        }
        String originHost = (String) attributes.get("originHost");
        if (originHost != null)
        {
            setOriginHost(originHost);
        }
        String destinationHost = (String) attributes.get("destinationHost");
        if (destinationHost != null)
        {
            setDestinationHost(destinationHost);
        }
        String originRealm = (String) attributes.get("originRealm");
        if (originRealm != null)
        {
            setOriginRealm(originRealm);
        }
        Integer framedIpAddress = (Integer) attributes.get("framedIpAddress");
        if (framedIpAddress != null)
        {
            setFramedIpAddress(framedIpAddress);
        }
        Date startDateTime = (Date) attributes.get("startDateTime");
        if (startDateTime != null)
        {
            setStartDateTime(startDateTime);
        }
        Date lastUpdateTime = (Date) attributes.get("lastUpdateTime");
        if (lastUpdateTime != null)
        {
            setLastUpdateTime(lastUpdateTime);
        }
        String policyName = (String) attributes.get("policyName");
        if (policyName != null)
        {
            setPolicyName(policyName);
        }
        Long subscriptionIndex = (Long) attributes.get("subscriptionIndex");
        if (subscriptionIndex != null)
        {
            setSubscriptionIndex(subscriptionIndex);
        }
        String destinationRealm = (String) attributes.get("destinationRealm");
        if (destinationRealm != null)
        {
            setDestinationRealm(destinationRealm);
        }
        String chargeLabel = (String) attributes.get("chargeLabel");
        if (chargeLabel != null)
        {
            setChargeLabel(chargeLabel);
        }
        String acculumulatedBanks = (String) attributes.get("acculumulatedBanks");
        if (acculumulatedBanks != null)
        {
            setAcculumulatedBanks(acculumulatedBanks);
        }
    }


    /**
     * Returns the acculumulated banks of this sessions.
     *
     * @return the acculumulated banks of this sessions
     */
    @Override
    public String getAcculumulatedBanks()
    {
        return model.getAcculumulatedBanks();
    }


    /**
     * Returns the charge label of this sessions.
     *
     * @return the charge label of this sessions
     */
    @Override
    public String getChargeLabel()
    {
        return model.getChargeLabel();
    }


    /**
     * Returns the company ID of this sessions.
     *
     * @return the company ID of this sessions
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the destination host of this sessions.
     *
     * @return the destination host of this sessions
     */
    @Override
    public String getDestinationHost()
    {
        return model.getDestinationHost();
    }


    /**
     * Returns the destination realm of this sessions.
     *
     * @return the destination realm of this sessions
     */
    @Override
    public String getDestinationRealm()
    {
        return model.getDestinationRealm();
    }


    /**
     * Returns the framed ip address of this sessions.
     *
     * @return the framed ip address of this sessions
     */
    @Override
    public int getFramedIpAddress()
    {
        return model.getFramedIpAddress();
    }


    /**
     * Returns the last update time of this sessions.
     *
     * @return the last update time of this sessions
     */
    @Override
    public Date getLastUpdateTime()
    {
        return model.getLastUpdateTime();
    }


    /**
     * Returns the origin host of this sessions.
     *
     * @return the origin host of this sessions
     */
    @Override
    public String getOriginHost()
    {
        return model.getOriginHost();
    }


    /**
     * Returns the origin realm of this sessions.
     *
     * @return the origin realm of this sessions
     */
    @Override
    public String getOriginRealm()
    {
        return model.getOriginRealm();
    }


    /**
     * Returns the policy name of this sessions.
     *
     * @return the policy name of this sessions
     */
    @Override
    public String getPolicyName()
    {
        return model.getPolicyName();
    }


    /**
     * Returns the primary key of this sessions.
     *
     * @return the primary key of this sessions
     */
    @Override
    public String getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the session ID of this sessions.
     *
     * @return the session ID of this sessions
     */
    @Override
    public String getSessionId()
    {
        return model.getSessionId();
    }


    /**
     * Returns the start date time of this sessions.
     *
     * @return the start date time of this sessions
     */
    @Override
    public Date getStartDateTime()
    {
        return model.getStartDateTime();
    }


    /**
     * Returns the subscription index of this sessions.
     *
     * @return the subscription index of this sessions
     */
    @Override
    public long getSubscriptionIndex()
    {
        return model.getSubscriptionIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the acculumulated banks of this sessions.
     *
     * @param acculumulatedBanks the acculumulated banks of this sessions
     */
    @Override
    public void setAcculumulatedBanks(String acculumulatedBanks)
    {
        model.setAcculumulatedBanks(acculumulatedBanks);
    }


    /**
     * Sets the charge label of this sessions.
     *
     * @param chargeLabel the charge label of this sessions
     */
    @Override
    public void setChargeLabel(String chargeLabel)
    {
        model.setChargeLabel(chargeLabel);
    }


    /**
     * Sets the company ID of this sessions.
     *
     * @param companyId the company ID of this sessions
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the destination host of this sessions.
     *
     * @param destinationHost the destination host of this sessions
     */
    @Override
    public void setDestinationHost(String destinationHost)
    {
        model.setDestinationHost(destinationHost);
    }


    /**
     * Sets the destination realm of this sessions.
     *
     * @param destinationRealm the destination realm of this sessions
     */
    @Override
    public void setDestinationRealm(String destinationRealm)
    {
        model.setDestinationRealm(destinationRealm);
    }


    /**
     * Sets the framed ip address of this sessions.
     *
     * @param framedIpAddress the framed ip address of this sessions
     */
    @Override
    public void setFramedIpAddress(int framedIpAddress)
    {
        model.setFramedIpAddress(framedIpAddress);
    }


    /**
     * Sets the last update time of this sessions.
     *
     * @param lastUpdateTime the last update time of this sessions
     */
    @Override
    public void setLastUpdateTime(Date lastUpdateTime)
    {
        model.setLastUpdateTime(lastUpdateTime);
    }


    /**
     * Sets the origin host of this sessions.
     *
     * @param originHost the origin host of this sessions
     */
    @Override
    public void setOriginHost(String originHost)
    {
        model.setOriginHost(originHost);
    }


    /**
     * Sets the origin realm of this sessions.
     *
     * @param originRealm the origin realm of this sessions
     */
    @Override
    public void setOriginRealm(String originRealm)
    {
        model.setOriginRealm(originRealm);
    }


    /**
     * Sets the policy name of this sessions.
     *
     * @param policyName the policy name of this sessions
     */
    @Override
    public void setPolicyName(String policyName)
    {
        model.setPolicyName(policyName);
    }


    /**
     * Sets the primary key of this sessions.
     *
     * @param primaryKey the primary key of this sessions
     */
    @Override
    public void setPrimaryKey(String primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the session ID of this sessions.
     *
     * @param sessionId the session ID of this sessions
     */
    @Override
    public void setSessionId(String sessionId)
    {
        model.setSessionId(sessionId);
    }


    /**
     * Sets the start date time of this sessions.
     *
     * @param startDateTime the start date time of this sessions
     */
    @Override
    public void setStartDateTime(Date startDateTime)
    {
        model.setStartDateTime(startDateTime);
    }


    /**
     * Sets the subscription index of this sessions.
     *
     * @param subscriptionIndex the subscription index of this sessions
     */
    @Override
    public void setSubscriptionIndex(long subscriptionIndex)
    {
        model.setSubscriptionIndex(subscriptionIndex);
    }


    @Override
    protected SessionsWrapper wrap(Sessions sessions)
    {
        return new SessionsWrapper(sessions);
    }
}