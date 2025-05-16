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
 * This class is a wrapper for {@link ManualPromotion}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ManualPromotion
 * @generated
 */
public class ManualPromotionWrapper extends BaseModelWrapper<ManualPromotion> implements ManualPromotion, ModelWrapper<ManualPromotion>
{

    public ManualPromotionWrapper(ManualPromotion manualPromotion)
    {
        super(manualPromotion);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("manualPromotionIndex", getManualPromotionIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("promotionalOfferIndex", getPromotionalOfferIndex());
        attributes.put("offerGivenBy", getOfferGivenBy());
        attributes.put("offerGivenDate", getOfferGivenDate());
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
        Long manualPromotionIndex = (Long) attributes.get("manualPromotionIndex");
        if (manualPromotionIndex != null)
        {
            setManualPromotionIndex(manualPromotionIndex);
        }
        Integer userIndex = (Integer) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Integer promotionalOfferIndex = (Integer) attributes.get("promotionalOfferIndex");
        if (promotionalOfferIndex != null)
        {
            setPromotionalOfferIndex(promotionalOfferIndex);
        }
        Integer offerGivenBy = (Integer) attributes.get("offerGivenBy");
        if (offerGivenBy != null)
        {
            setOfferGivenBy(offerGivenBy);
        }
        Date offerGivenDate = (Date) attributes.get("offerGivenDate");
        if (offerGivenDate != null)
        {
            setOfferGivenDate(offerGivenDate);
        }
    }


    /**
     * Returns the company ID of this manual promotion.
     *
     * @return the company ID of this manual promotion
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the manual promotion index of this manual promotion.
     *
     * @return the manual promotion index of this manual promotion
     */
    @Override
    public long getManualPromotionIndex()
    {
        return model.getManualPromotionIndex();
    }


    /**
     * Returns the offer given by of this manual promotion.
     *
     * @return the offer given by of this manual promotion
     */
    @Override
    public int getOfferGivenBy()
    {
        return model.getOfferGivenBy();
    }


    /**
     * Returns the offer given date of this manual promotion.
     *
     * @return the offer given date of this manual promotion
     */
    @Override
    public Date getOfferGivenDate()
    {
        return model.getOfferGivenDate();
    }


    /**
     * Returns the primary key of this manual promotion.
     *
     * @return the primary key of this manual promotion
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the promotional offer index of this manual promotion.
     *
     * @return the promotional offer index of this manual promotion
     */
    @Override
    public int getPromotionalOfferIndex()
    {
        return model.getPromotionalOfferIndex();
    }


    /**
     * Returns the user index of this manual promotion.
     *
     * @return the user index of this manual promotion
     */
    @Override
    public int getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this manual promotion.
     *
     * @param companyId the company ID of this manual promotion
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the manual promotion index of this manual promotion.
     *
     * @param manualPromotionIndex the manual promotion index of this manual promotion
     */
    @Override
    public void setManualPromotionIndex(long manualPromotionIndex)
    {
        model.setManualPromotionIndex(manualPromotionIndex);
    }


    /**
     * Sets the offer given by of this manual promotion.
     *
     * @param offerGivenBy the offer given by of this manual promotion
     */
    @Override
    public void setOfferGivenBy(int offerGivenBy)
    {
        model.setOfferGivenBy(offerGivenBy);
    }


    /**
     * Sets the offer given date of this manual promotion.
     *
     * @param offerGivenDate the offer given date of this manual promotion
     */
    @Override
    public void setOfferGivenDate(Date offerGivenDate)
    {
        model.setOfferGivenDate(offerGivenDate);
    }


    /**
     * Sets the primary key of this manual promotion.
     *
     * @param primaryKey the primary key of this manual promotion
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the promotional offer index of this manual promotion.
     *
     * @param promotionalOfferIndex the promotional offer index of this manual promotion
     */
    @Override
    public void setPromotionalOfferIndex(int promotionalOfferIndex)
    {
        model.setPromotionalOfferIndex(promotionalOfferIndex);
    }


    /**
     * Sets the user index of this manual promotion.
     *
     * @param userIndex the user index of this manual promotion
     */
    @Override
    public void setUserIndex(int userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected ManualPromotionWrapper wrap(ManualPromotion manualPromotion)
    {
        return new ManualPromotionWrapper(manualPromotion);
    }
}