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
 * This class is a wrapper for {@link UserPromotion}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserPromotion
 * @generated
 */
public class UserPromotionWrapper extends BaseModelWrapper<UserPromotion> implements ModelWrapper<UserPromotion>, UserPromotion
{

    public UserPromotionWrapper(UserPromotion userPromotion)
    {
        super(userPromotion);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("userPromotionIndex", getUserPromotionIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("promotionOfferedDate", getPromotionOfferedDate());
        attributes.put("promotionalOfferIndex", getPromotionalOfferIndex());
        attributes.put("priority", getPriority());
        attributes.put("purchased", getPurchased());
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
        Long userPromotionIndex = (Long) attributes.get("userPromotionIndex");
        if (userPromotionIndex != null)
        {
            setUserPromotionIndex(userPromotionIndex);
        }
        Integer userIndex = (Integer) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Date promotionOfferedDate = (Date) attributes.get("promotionOfferedDate");
        if (promotionOfferedDate != null)
        {
            setPromotionOfferedDate(promotionOfferedDate);
        }
        Integer promotionalOfferIndex = (Integer) attributes.get("promotionalOfferIndex");
        if (promotionalOfferIndex != null)
        {
            setPromotionalOfferIndex(promotionalOfferIndex);
        }
        Integer priority = (Integer) attributes.get("priority");
        if (priority != null)
        {
            setPriority(priority);
        }
        Integer purchased = (Integer) attributes.get("purchased");
        if (purchased != null)
        {
            setPurchased(purchased);
        }
    }


    /**
     * Returns the company ID of this user promotion.
     *
     * @return the company ID of this user promotion
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the primary key of this user promotion.
     *
     * @return the primary key of this user promotion
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority of this user promotion.
     *
     * @return the priority of this user promotion
     */
    @Override
    public int getPriority()
    {
        return model.getPriority();
    }


    /**
     * Returns the promotional offer index of this user promotion.
     *
     * @return the promotional offer index of this user promotion
     */
    @Override
    public int getPromotionalOfferIndex()
    {
        return model.getPromotionalOfferIndex();
    }


    /**
     * Returns the promotion offered date of this user promotion.
     *
     * @return the promotion offered date of this user promotion
     */
    @Override
    public Date getPromotionOfferedDate()
    {
        return model.getPromotionOfferedDate();
    }


    /**
     * Returns the purchased of this user promotion.
     *
     * @return the purchased of this user promotion
     */
    @Override
    public int getPurchased()
    {
        return model.getPurchased();
    }


    /**
     * Returns the user index of this user promotion.
     *
     * @return the user index of this user promotion
     */
    @Override
    public int getUserIndex()
    {
        return model.getUserIndex();
    }


    /**
     * Returns the user promotion index of this user promotion.
     *
     * @return the user promotion index of this user promotion
     */
    @Override
    public long getUserPromotionIndex()
    {
        return model.getUserPromotionIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this user promotion.
     *
     * @param companyId the company ID of this user promotion
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the primary key of this user promotion.
     *
     * @param primaryKey the primary key of this user promotion
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority of this user promotion.
     *
     * @param priority the priority of this user promotion
     */
    @Override
    public void setPriority(int priority)
    {
        model.setPriority(priority);
    }


    /**
     * Sets the promotional offer index of this user promotion.
     *
     * @param promotionalOfferIndex the promotional offer index of this user promotion
     */
    @Override
    public void setPromotionalOfferIndex(int promotionalOfferIndex)
    {
        model.setPromotionalOfferIndex(promotionalOfferIndex);
    }


    /**
     * Sets the promotion offered date of this user promotion.
     *
     * @param promotionOfferedDate the promotion offered date of this user promotion
     */
    @Override
    public void setPromotionOfferedDate(Date promotionOfferedDate)
    {
        model.setPromotionOfferedDate(promotionOfferedDate);
    }


    /**
     * Sets the purchased of this user promotion.
     *
     * @param purchased the purchased of this user promotion
     */
    @Override
    public void setPurchased(int purchased)
    {
        model.setPurchased(purchased);
    }


    /**
     * Sets the user index of this user promotion.
     *
     * @param userIndex the user index of this user promotion
     */
    @Override
    public void setUserIndex(int userIndex)
    {
        model.setUserIndex(userIndex);
    }


    /**
     * Sets the user promotion index of this user promotion.
     *
     * @param userPromotionIndex the user promotion index of this user promotion
     */
    @Override
    public void setUserPromotionIndex(long userPromotionIndex)
    {
        model.setUserPromotionIndex(userPromotionIndex);
    }


    @Override
    protected UserPromotionWrapper wrap(UserPromotion userPromotion)
    {
        return new UserPromotionWrapper(userPromotion);
    }
}