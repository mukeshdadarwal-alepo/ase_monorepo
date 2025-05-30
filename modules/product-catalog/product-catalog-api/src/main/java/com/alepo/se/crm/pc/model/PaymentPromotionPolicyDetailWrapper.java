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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PaymentPromotionPolicyDetail}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyDetail
 * @generated
 */
public class PaymentPromotionPolicyDetailWrapper extends BaseModelWrapper<PaymentPromotionPolicyDetail>
        implements
            ModelWrapper<PaymentPromotionPolicyDetail>,
            PaymentPromotionPolicyDetail
{

    public PaymentPromotionPolicyDetailWrapper(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        super(paymentPromotionPolicyDetail);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("promotionDetailIndex", getPromotionDetailIndex());
        attributes.put("promotionIndex", getPromotionIndex());
        attributes.put("minAmount", getMinAmount());
        attributes.put("maxAmount", getMaxAmount());
        attributes.put("cashback", getCashback());
        attributes.put("cashbackType", getCashbackType());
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
        Long promotionDetailIndex = (Long) attributes.get("promotionDetailIndex");
        if (promotionDetailIndex != null)
        {
            setPromotionDetailIndex(promotionDetailIndex);
        }
        Long promotionIndex = (Long) attributes.get("promotionIndex");
        if (promotionIndex != null)
        {
            setPromotionIndex(promotionIndex);
        }
        Double minAmount = (Double) attributes.get("minAmount");
        if (minAmount != null)
        {
            setMinAmount(minAmount);
        }
        Double maxAmount = (Double) attributes.get("maxAmount");
        if (maxAmount != null)
        {
            setMaxAmount(maxAmount);
        }
        Double cashback = (Double) attributes.get("cashback");
        if (cashback != null)
        {
            setCashback(cashback);
        }
        Integer cashbackType = (Integer) attributes.get("cashbackType");
        if (cashbackType != null)
        {
            setCashbackType(cashbackType);
        }
        Integer rewardPoints = (Integer) attributes.get("rewardPoints");
        if (rewardPoints != null)
        {
            setRewardPoints(rewardPoints);
        }
    }


    /**
     * Returns the cashback of this payment promotion policy detail.
     *
     * @return the cashback of this payment promotion policy detail
     */
    @Override
    public Double getCashback()
    {
        return model.getCashback();
    }


    /**
     * Returns the cashback type of this payment promotion policy detail.
     *
     * @return the cashback type of this payment promotion policy detail
     */
    @Override
    public int getCashbackType()
    {
        return model.getCashbackType();
    }


    /**
     * Returns the company ID of this payment promotion policy detail.
     *
     * @return the company ID of this payment promotion policy detail
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the max amount of this payment promotion policy detail.
     *
     * @return the max amount of this payment promotion policy detail
     */
    @Override
    public Double getMaxAmount()
    {
        return model.getMaxAmount();
    }


    /**
     * Returns the min amount of this payment promotion policy detail.
     *
     * @return the min amount of this payment promotion policy detail
     */
    @Override
    public Double getMinAmount()
    {
        return model.getMinAmount();
    }


    /**
     * Returns the primary key of this payment promotion policy detail.
     *
     * @return the primary key of this payment promotion policy detail
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the promotion detail index of this payment promotion policy detail.
     *
     * @return the promotion detail index of this payment promotion policy detail
     */
    @Override
    public long getPromotionDetailIndex()
    {
        return model.getPromotionDetailIndex();
    }


    /**
     * Returns the promotion index of this payment promotion policy detail.
     *
     * @return the promotion index of this payment promotion policy detail
     */
    @Override
    public long getPromotionIndex()
    {
        return model.getPromotionIndex();
    }


    /**
     * Returns the reward points of this payment promotion policy detail.
     *
     * @return the reward points of this payment promotion policy detail
     */
    @Override
    public int getRewardPoints()
    {
        return model.getRewardPoints();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the cashback of this payment promotion policy detail.
     *
     * @param cashback the cashback of this payment promotion policy detail
     */
    @Override
    public void setCashback(Double cashback)
    {
        model.setCashback(cashback);
    }


    /**
     * Sets the cashback type of this payment promotion policy detail.
     *
     * @param cashbackType the cashback type of this payment promotion policy detail
     */
    @Override
    public void setCashbackType(int cashbackType)
    {
        model.setCashbackType(cashbackType);
    }


    /**
     * Sets the company ID of this payment promotion policy detail.
     *
     * @param companyId the company ID of this payment promotion policy detail
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the max amount of this payment promotion policy detail.
     *
     * @param maxAmount the max amount of this payment promotion policy detail
     */
    @Override
    public void setMaxAmount(Double maxAmount)
    {
        model.setMaxAmount(maxAmount);
    }


    /**
     * Sets the min amount of this payment promotion policy detail.
     *
     * @param minAmount the min amount of this payment promotion policy detail
     */
    @Override
    public void setMinAmount(Double minAmount)
    {
        model.setMinAmount(minAmount);
    }


    /**
     * Sets the primary key of this payment promotion policy detail.
     *
     * @param primaryKey the primary key of this payment promotion policy detail
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the promotion detail index of this payment promotion policy detail.
     *
     * @param promotionDetailIndex the promotion detail index of this payment promotion
     *            policy detail
     */
    @Override
    public void setPromotionDetailIndex(long promotionDetailIndex)
    {
        model.setPromotionDetailIndex(promotionDetailIndex);
    }


    /**
     * Sets the promotion index of this payment promotion policy detail.
     *
     * @param promotionIndex the promotion index of this payment promotion policy detail
     */
    @Override
    public void setPromotionIndex(long promotionIndex)
    {
        model.setPromotionIndex(promotionIndex);
    }


    /**
     * Sets the reward points of this payment promotion policy detail.
     *
     * @param rewardPoints the reward points of this payment promotion policy detail
     */
    @Override
    public void setRewardPoints(int rewardPoints)
    {
        model.setRewardPoints(rewardPoints);
    }


    @Override
    protected PaymentPromotionPolicyDetailWrapper wrap(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return new PaymentPromotionPolicyDetailWrapper(paymentPromotionPolicyDetail);
    }
}