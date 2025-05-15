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

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link PaymentPromotionPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicy
 * @generated
 */
public class PaymentPromotionPolicyWrapper extends BaseModelWrapper<PaymentPromotionPolicy>
        implements
            ModelWrapper<PaymentPromotionPolicy>,
            PaymentPromotionPolicy
{

    public PaymentPromotionPolicyWrapper(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        super(paymentPromotionPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("promotionIndex", getPromotionIndex());
        attributes.put("paymentMethod", getPaymentMethod());
        attributes.put("description", getDescription());
        attributes.put("availableFrom", getAvailableFrom());
        attributes.put("availableUpto", getAvailableUpto());
        attributes.put("promotionType", getPromotionType());
        attributes.put("createDate", getCreateDate());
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
        Long paymentMethod = (Long) attributes.get("paymentMethod");
        if (paymentMethod != null)
        {
            setPaymentMethod(paymentMethod);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Date availableFrom = (Date) attributes.get("availableFrom");
        if (availableFrom != null)
        {
            setAvailableFrom(availableFrom);
        }
        Date availableUpto = (Date) attributes.get("availableUpto");
        if (availableUpto != null)
        {
            setAvailableUpto(availableUpto);
        }
        Integer promotionType = (Integer) attributes.get("promotionType");
        if (promotionType != null)
        {
            setPromotionType(promotionType);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
    }


    /**
     * Returns the available from of this payment promotion policy.
     *
     * @return the available from of this payment promotion policy
     */
    @Override
    public Date getAvailableFrom()
    {
        return model.getAvailableFrom();
    }


    /**
     * Returns the available upto of this payment promotion policy.
     *
     * @return the available upto of this payment promotion policy
     */
    @Override
    public Date getAvailableUpto()
    {
        return model.getAvailableUpto();
    }


    /**
     * Returns the company ID of this payment promotion policy.
     *
     * @return the company ID of this payment promotion policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this payment promotion policy.
     *
     * @return the create date of this payment promotion policy
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the description of this payment promotion policy.
     *
     * @return the description of this payment promotion policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the payment method of this payment promotion policy.
     *
     * @return the payment method of this payment promotion policy
     */
    @Override
    public long getPaymentMethod()
    {
        return model.getPaymentMethod();
    }


    /**
     * Returns the primary key of this payment promotion policy.
     *
     * @return the primary key of this payment promotion policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the promotion index of this payment promotion policy.
     *
     * @return the promotion index of this payment promotion policy
     */
    @Override
    public long getPromotionIndex()
    {
        return model.getPromotionIndex();
    }


    /**
     * Returns the promotion type of this payment promotion policy.
     *
     * @return the promotion type of this payment promotion policy
     */
    @Override
    public int getPromotionType()
    {
        return model.getPromotionType();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the available from of this payment promotion policy.
     *
     * @param availableFrom the available from of this payment promotion policy
     */
    @Override
    public void setAvailableFrom(Date availableFrom)
    {
        model.setAvailableFrom(availableFrom);
    }


    /**
     * Sets the available upto of this payment promotion policy.
     *
     * @param availableUpto the available upto of this payment promotion policy
     */
    @Override
    public void setAvailableUpto(Date availableUpto)
    {
        model.setAvailableUpto(availableUpto);
    }


    /**
     * Sets the company ID of this payment promotion policy.
     *
     * @param companyId the company ID of this payment promotion policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this payment promotion policy.
     *
     * @param createDate the create date of this payment promotion policy
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the description of this payment promotion policy.
     *
     * @param description the description of this payment promotion policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the payment method of this payment promotion policy.
     *
     * @param paymentMethod the payment method of this payment promotion policy
     */
    @Override
    public void setPaymentMethod(long paymentMethod)
    {
        model.setPaymentMethod(paymentMethod);
    }


    /**
     * Sets the primary key of this payment promotion policy.
     *
     * @param primaryKey the primary key of this payment promotion policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the promotion index of this payment promotion policy.
     *
     * @param promotionIndex the promotion index of this payment promotion policy
     */
    @Override
    public void setPromotionIndex(long promotionIndex)
    {
        model.setPromotionIndex(promotionIndex);
    }


    /**
     * Sets the promotion type of this payment promotion policy.
     *
     * @param promotionType the promotion type of this payment promotion policy
     */
    @Override
    public void setPromotionType(int promotionType)
    {
        model.setPromotionType(promotionType);
    }


    @Override
    protected PaymentPromotionPolicyWrapper wrap(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return new PaymentPromotionPolicyWrapper(paymentPromotionPolicy);
    }
}