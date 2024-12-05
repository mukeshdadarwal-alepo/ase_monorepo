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
 * This class is a wrapper for {@link SubscriberRewardPoint}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPoint
 * @generated
 */
public class SubscriberRewardPointWrapper extends BaseModelWrapper<SubscriberRewardPoint>
        implements
            ModelWrapper<SubscriberRewardPoint>,
            SubscriberRewardPoint
{

    public SubscriberRewardPointWrapper(SubscriberRewardPoint subscriberRewardPoint)
    {
        super(subscriberRewardPoint);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("rewardPointIndex", getRewardPointIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("earnedDate", getEarnedDate());
        attributes.put("expiryDate", getExpiryDate());
        attributes.put("rewardPoint", getRewardPoint());
        attributes.put("expired", isExpired());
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
        Long rewardPointIndex = (Long) attributes.get("rewardPointIndex");
        if (rewardPointIndex != null)
        {
            setRewardPointIndex(rewardPointIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        Date earnedDate = (Date) attributes.get("earnedDate");
        if (earnedDate != null)
        {
            setEarnedDate(earnedDate);
        }
        Date expiryDate = (Date) attributes.get("expiryDate");
        if (expiryDate != null)
        {
            setExpiryDate(expiryDate);
        }
        Long rewardPoint = (Long) attributes.get("rewardPoint");
        if (rewardPoint != null)
        {
            setRewardPoint(rewardPoint);
        }
        Boolean expired = (Boolean) attributes.get("expired");
        if (expired != null)
        {
            setExpired(expired);
        }
    }


    /**
     * Returns the company ID of this subscriber reward point.
     *
     * @return the company ID of this subscriber reward point
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the earned date of this subscriber reward point.
     *
     * @return the earned date of this subscriber reward point
     */
    @Override
    public Date getEarnedDate()
    {
        return model.getEarnedDate();
    }


    /**
     * Returns the expired of this subscriber reward point.
     *
     * @return the expired of this subscriber reward point
     */
    @Override
    public boolean getExpired()
    {
        return model.getExpired();
    }


    /**
     * Returns the expiry date of this subscriber reward point.
     *
     * @return the expiry date of this subscriber reward point
     */
    @Override
    public Date getExpiryDate()
    {
        return model.getExpiryDate();
    }


    /**
     * Retrieves the expiry date of the reward points as a formatted string. This method
     * formats the expiry date according to a predefined date format and returns it as a
     * string for display or logging purposes.
     *
     * @return A string representing the formatted expiry date of the reward
     *         points. @AIGeneratedComment.
     */
    @Override
    public String getExpiryDateString()
    {
        return model.getExpiryDateString();
    }


    /**
     * Returns the primary key of this subscriber reward point.
     *
     * @return the primary key of this subscriber reward point
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reward point of this subscriber reward point.
     *
     * @return the reward point of this subscriber reward point
     */
    @Override
    public long getRewardPoint()
    {
        return model.getRewardPoint();
    }


    /**
     * Returns the reward point index of this subscriber reward point.
     *
     * @return the reward point index of this subscriber reward point
     */
    @Override
    public long getRewardPointIndex()
    {
        return model.getRewardPointIndex();
    }


    /**
     * Returns the subscriber index of this subscriber reward point.
     *
     * @return the subscriber index of this subscriber reward point
     */
    @Override
    public long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns <code>true</code> if this subscriber reward point is expired.
     *
     * @return <code>true</code> if this subscriber reward point is expired;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isExpired()
    {
        return model.isExpired();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this subscriber reward point.
     *
     * @param companyId the company ID of this subscriber reward point
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the earned date of this subscriber reward point.
     *
     * @param earnedDate the earned date of this subscriber reward point
     */
    @Override
    public void setEarnedDate(Date earnedDate)
    {
        model.setEarnedDate(earnedDate);
    }


    /**
     * Sets whether this subscriber reward point is expired.
     *
     * @param expired the expired of this subscriber reward point
     */
    @Override
    public void setExpired(boolean expired)
    {
        model.setExpired(expired);
    }


    /**
     * Sets the expiry date of this subscriber reward point.
     *
     * @param expiryDate the expiry date of this subscriber reward point
     */
    @Override
    public void setExpiryDate(Date expiryDate)
    {
        model.setExpiryDate(expiryDate);
    }


    /**
     * Sets the primary key of this subscriber reward point.
     *
     * @param primaryKey the primary key of this subscriber reward point
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reward point of this subscriber reward point.
     *
     * @param rewardPoint the reward point of this subscriber reward point
     */
    @Override
    public void setRewardPoint(long rewardPoint)
    {
        model.setRewardPoint(rewardPoint);
    }


    /**
     * Sets the reward point index of this subscriber reward point.
     *
     * @param rewardPointIndex the reward point index of this subscriber reward point
     */
    @Override
    public void setRewardPointIndex(long rewardPointIndex)
    {
        model.setRewardPointIndex(rewardPointIndex);
    }


    /**
     * Sets the subscriber index of this subscriber reward point.
     *
     * @param subscriberIndex the subscriber index of this subscriber reward point
     */
    @Override
    public void setSubscriberIndex(long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected SubscriberRewardPointWrapper wrap(SubscriberRewardPoint subscriberRewardPoint)
    {
        return new SubscriberRewardPointWrapper(subscriberRewardPoint);
    }
}