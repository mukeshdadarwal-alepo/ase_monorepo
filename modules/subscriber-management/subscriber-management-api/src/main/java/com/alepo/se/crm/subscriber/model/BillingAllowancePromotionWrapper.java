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
 * This class is a wrapper for {@link BillingAllowancePromotion}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingAllowancePromotion
 * @generated
 */
public class BillingAllowancePromotionWrapper extends BaseModelWrapper<BillingAllowancePromotion>
        implements
            BillingAllowancePromotion,
            ModelWrapper<BillingAllowancePromotion>
{

    public BillingAllowancePromotionWrapper(BillingAllowancePromotion billingAllowancePromotion)
    {
        super(billingAllowancePromotion);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("promotionIndex", getPromotionIndex());
        attributes.put("subscriberIndex", getSubscriberIndex());
        attributes.put("offerId", getOfferId());
        attributes.put("promotionDate", getPromotionDate());
        attributes.put("promotionApplied", isPromotionApplied());
        attributes.put("promotionappliedDate", getPromotionappliedDate());
        attributes.put("retryCount", getRetryCount());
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
        Long promotionIndex = (Long) attributes.get("promotionIndex");
        if (promotionIndex != null)
        {
            setPromotionIndex(promotionIndex);
        }
        Long subscriberIndex = (Long) attributes.get("subscriberIndex");
        if (subscriberIndex != null)
        {
            setSubscriberIndex(subscriberIndex);
        }
        String offerId = (String) attributes.get("offerId");
        if (offerId != null)
        {
            setOfferId(offerId);
        }
        Date promotionDate = (Date) attributes.get("promotionDate");
        if (promotionDate != null)
        {
            setPromotionDate(promotionDate);
        }
        Boolean promotionApplied = (Boolean) attributes.get("promotionApplied");
        if (promotionApplied != null)
        {
            setPromotionApplied(promotionApplied);
        }
        Date promotionappliedDate = (Date) attributes.get("promotionappliedDate");
        if (promotionappliedDate != null)
        {
            setPromotionappliedDate(promotionappliedDate);
        }
        Integer retryCount = (Integer) attributes.get("retryCount");
        if (retryCount != null)
        {
            setRetryCount(retryCount);
        }
    }


    /**
     * Returns the company ID of this billing allowance promotion.
     *
     * @return the company ID of this billing allowance promotion
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the offer ID of this billing allowance promotion.
     *
     * @return the offer ID of this billing allowance promotion
     */
    @Override
    public String getOfferId()
    {
        return model.getOfferId();
    }


    /**
     * Returns the primary key of this billing allowance promotion.
     *
     * @return the primary key of this billing allowance promotion
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the promotion applied of this billing allowance promotion.
     *
     * @return the promotion applied of this billing allowance promotion
     */
    @Override
    public boolean getPromotionApplied()
    {
        return model.getPromotionApplied();
    }


    /**
     * Returns the promotionapplied date of this billing allowance promotion.
     *
     * @return the promotionapplied date of this billing allowance promotion
     */
    @Override
    public Date getPromotionappliedDate()
    {
        return model.getPromotionappliedDate();
    }


    /**
     * Returns the promotion date of this billing allowance promotion.
     *
     * @return the promotion date of this billing allowance promotion
     */
    @Override
    public Date getPromotionDate()
    {
        return model.getPromotionDate();
    }


    /**
     * Returns the promotion index of this billing allowance promotion.
     *
     * @return the promotion index of this billing allowance promotion
     */
    @Override
    public long getPromotionIndex()
    {
        return model.getPromotionIndex();
    }


    /**
     * Returns the retry count of this billing allowance promotion.
     *
     * @return the retry count of this billing allowance promotion
     */
    @Override
    public int getRetryCount()
    {
        return model.getRetryCount();
    }


    /**
     * Returns the subscriber index of this billing allowance promotion.
     *
     * @return the subscriber index of this billing allowance promotion
     */
    @Override
    public Long getSubscriberIndex()
    {
        return model.getSubscriberIndex();
    }


    /**
     * Returns <code>true</code> if this billing allowance promotion is promotion applied.
     *
     * @return <code>true</code> if this billing allowance promotion is promotion applied;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isPromotionApplied()
    {
        return model.isPromotionApplied();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this billing allowance promotion.
     *
     * @param companyId the company ID of this billing allowance promotion
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the offer ID of this billing allowance promotion.
     *
     * @param offerId the offer ID of this billing allowance promotion
     */
    @Override
    public void setOfferId(String offerId)
    {
        model.setOfferId(offerId);
    }


    /**
     * Sets the primary key of this billing allowance promotion.
     *
     * @param primaryKey the primary key of this billing allowance promotion
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets whether this billing allowance promotion is promotion applied.
     *
     * @param promotionApplied the promotion applied of this billing allowance promotion
     */
    @Override
    public void setPromotionApplied(boolean promotionApplied)
    {
        model.setPromotionApplied(promotionApplied);
    }


    /**
     * Sets the promotionapplied date of this billing allowance promotion.
     *
     * @param promotionappliedDate the promotionapplied date of this billing allowance
     *            promotion
     */
    @Override
    public void setPromotionappliedDate(Date promotionappliedDate)
    {
        model.setPromotionappliedDate(promotionappliedDate);
    }


    /**
     * Sets the promotion date of this billing allowance promotion.
     *
     * @param promotionDate the promotion date of this billing allowance promotion
     */
    @Override
    public void setPromotionDate(Date promotionDate)
    {
        model.setPromotionDate(promotionDate);
    }


    /**
     * Sets the promotion index of this billing allowance promotion.
     *
     * @param promotionIndex the promotion index of this billing allowance promotion
     */
    @Override
    public void setPromotionIndex(long promotionIndex)
    {
        model.setPromotionIndex(promotionIndex);
    }


    /**
     * Sets the retry count of this billing allowance promotion.
     *
     * @param retryCount the retry count of this billing allowance promotion
     */
    @Override
    public void setRetryCount(int retryCount)
    {
        model.setRetryCount(retryCount);
    }


    /**
     * Sets the subscriber index of this billing allowance promotion.
     *
     * @param subscriberIndex the subscriber index of this billing allowance promotion
     */
    @Override
    public void setSubscriberIndex(Long subscriberIndex)
    {
        model.setSubscriberIndex(subscriberIndex);
    }


    @Override
    protected BillingAllowancePromotionWrapper wrap(BillingAllowancePromotion billingAllowancePromotion)
    {
        return new BillingAllowancePromotionWrapper(billingAllowancePromotion);
    }
}