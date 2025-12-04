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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link SubscriberRewardPointHistory}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointHistory
 * @generated
 */
public class SubscriberRewardPointHistoryWrapper extends BaseModelWrapper<SubscriberRewardPointHistory>
        implements
            ModelWrapper<SubscriberRewardPointHistory>,
            SubscriberRewardPointHistory
{

    public SubscriberRewardPointHistoryWrapper(SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        super(subscriberRewardPointHistory);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("rewardPointHistoryIndex", getRewardPointHistoryIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("pcOfferName", getPcOfferName());
        attributes.put("operationCode", getOperationCode());
        attributes.put("rewardPoints", getRewardPoints());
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
        Long rewardPointHistoryIndex = (Long) attributes.get("rewardPointHistoryIndex");
        if (rewardPointHistoryIndex != null)
        {
            setRewardPointHistoryIndex(rewardPointHistoryIndex);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        String pcOfferName = (String) attributes.get("pcOfferName");
        if (pcOfferName != null)
        {
            setPcOfferName(pcOfferName);
        }
        String operationCode = (String) attributes.get("operationCode");
        if (operationCode != null)
        {
            setOperationCode(operationCode);
        }
        Long rewardPoints = (Long) attributes.get("rewardPoints");
        if (rewardPoints != null)
        {
            setRewardPoints(rewardPoints);
        }
    }


    /**
     * Returns the company ID of this subscriber reward point history.
     *
     * @return the company ID of this subscriber reward point history
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the operation code of this subscriber reward point history.
     *
     * @return the operation code of this subscriber reward point history
     */
    @Override
    public String getOperationCode()
    {
        return model.getOperationCode();
    }


    /**
     * Returns the pc offer name of this subscriber reward point history.
     *
     * @return the pc offer name of this subscriber reward point history
     */
    @Override
    public String getPcOfferName()
    {
        return model.getPcOfferName();
    }


    /**
     * Returns the primary key of this subscriber reward point history.
     *
     * @return the primary key of this subscriber reward point history
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the reward point history index of this subscriber reward point history.
     *
     * @return the reward point history index of this subscriber reward point history
     */
    @Override
    public long getRewardPointHistoryIndex()
    {
        return model.getRewardPointHistoryIndex();
    }


    /**
     * Returns the reward points of this subscriber reward point history.
     *
     * @return the reward points of this subscriber reward point history
     */
    @Override
    public Long getRewardPoints()
    {
        return model.getRewardPoints();
    }


    /**
     * Returns the service option index of this subscriber reward point history.
     *
     * @return the service option index of this subscriber reward point history
     */
    @Override
    public long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Returns the user index of this subscriber reward point history.
     *
     * @return the user index of this subscriber reward point history
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this subscriber reward point history.
     *
     * @param companyId the company ID of this subscriber reward point history
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the operation code of this subscriber reward point history.
     *
     * @param operationCode the operation code of this subscriber reward point history
     */
    @Override
    public void setOperationCode(String operationCode)
    {
        model.setOperationCode(operationCode);
    }


    /**
     * Sets the pc offer name of this subscriber reward point history.
     *
     * @param pcOfferName the pc offer name of this subscriber reward point history
     */
    @Override
    public void setPcOfferName(String pcOfferName)
    {
        model.setPcOfferName(pcOfferName);
    }


    /**
     * Sets the primary key of this subscriber reward point history.
     *
     * @param primaryKey the primary key of this subscriber reward point history
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the reward point history index of this subscriber reward point history.
     *
     * @param rewardPointHistoryIndex the reward point history index of this subscriber
     *            reward point history
     */
    @Override
    public void setRewardPointHistoryIndex(long rewardPointHistoryIndex)
    {
        model.setRewardPointHistoryIndex(rewardPointHistoryIndex);
    }


    /**
     * Sets the reward points of this subscriber reward point history.
     *
     * @param rewardPoints the reward points of this subscriber reward point history
     */
    @Override
    public void setRewardPoints(Long rewardPoints)
    {
        model.setRewardPoints(rewardPoints);
    }


    /**
     * Sets the service option index of this subscriber reward point history.
     *
     * @param serviceOptionIndex the service option index of this subscriber reward point
     *            history
     */
    @Override
    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the user index of this subscriber reward point history.
     *
     * @param userIndex the user index of this subscriber reward point history
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected SubscriberRewardPointHistoryWrapper wrap(SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        return new SubscriberRewardPointHistoryWrapper(subscriberRewardPointHistory);
    }
}