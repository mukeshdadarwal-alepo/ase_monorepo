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
 * This class is a wrapper for {@link PromotionalOffer}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalOffer
 * @generated
 */
public class PromotionalOfferWrapper extends BaseModelWrapper<PromotionalOffer> implements ModelWrapper<PromotionalOffer>, PromotionalOffer
{

    public PromotionalOfferWrapper(PromotionalOffer promotionalOffer)
    {
        super(promotionalOffer);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("promotionalOfferIndex", getPromotionalOfferIndex());
        attributes.put("promotionalOfferName", getPromotionalOfferName());
        attributes.put("offerDescription", getOfferDescription());
        attributes.put("offerStartDate", getOfferStartDate());
        attributes.put("offerEndDate", getOfferEndDate());
        attributes.put("sqlQuery", getSqlQuery());
        attributes.put("imageName", getImageName());
        attributes.put("priority", getPriority());
        attributes.put("products", getProducts());
        attributes.put("promotionType", getPromotionType());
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
        Long promotionalOfferIndex = (Long) attributes.get("promotionalOfferIndex");
        if (promotionalOfferIndex != null)
        {
            setPromotionalOfferIndex(promotionalOfferIndex);
        }
        String promotionalOfferName = (String) attributes.get("promotionalOfferName");
        if (promotionalOfferName != null)
        {
            setPromotionalOfferName(promotionalOfferName);
        }
        String offerDescription = (String) attributes.get("offerDescription");
        if (offerDescription != null)
        {
            setOfferDescription(offerDescription);
        }
        Date offerStartDate = (Date) attributes.get("offerStartDate");
        if (offerStartDate != null)
        {
            setOfferStartDate(offerStartDate);
        }
        Date offerEndDate = (Date) attributes.get("offerEndDate");
        if (offerEndDate != null)
        {
            setOfferEndDate(offerEndDate);
        }
        String sqlQuery = (String) attributes.get("sqlQuery");
        if (sqlQuery != null)
        {
            setSqlQuery(sqlQuery);
        }
        String imageName = (String) attributes.get("imageName");
        if (imageName != null)
        {
            setImageName(imageName);
        }
        Integer priority = (Integer) attributes.get("priority");
        if (priority != null)
        {
            setPriority(priority);
        }
        String products = (String) attributes.get("products");
        if (products != null)
        {
            setProducts(products);
        }
        Integer promotionType = (Integer) attributes.get("promotionType");
        if (promotionType != null)
        {
            setPromotionType(promotionType);
        }
    }


    /**
     * Returns the company ID of this promotional offer.
     *
     * @return the company ID of this promotional offer
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the image name of this promotional offer.
     *
     * @return the image name of this promotional offer
     */
    @Override
    public String getImageName()
    {
        return model.getImageName();
    }


    /**
     * Returns the offer description of this promotional offer.
     *
     * @return the offer description of this promotional offer
     */
    @Override
    public String getOfferDescription()
    {
        return model.getOfferDescription();
    }


    /**
     * Returns the offer end date of this promotional offer.
     *
     * @return the offer end date of this promotional offer
     */
    @Override
    public Date getOfferEndDate()
    {
        return model.getOfferEndDate();
    }


    /**
     * Returns the offer start date of this promotional offer.
     *
     * @return the offer start date of this promotional offer
     */
    @Override
    public Date getOfferStartDate()
    {
        return model.getOfferStartDate();
    }


    /**
     * Returns the primary key of this promotional offer.
     *
     * @return the primary key of this promotional offer
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority of this promotional offer.
     *
     * @return the priority of this promotional offer
     */
    @Override
    public int getPriority()
    {
        return model.getPriority();
    }


    /**
     * Returns the products of this promotional offer.
     *
     * @return the products of this promotional offer
     */
    @Override
    public String getProducts()
    {
        return model.getProducts();
    }


    /**
     * Returns the promotional offer index of this promotional offer.
     *
     * @return the promotional offer index of this promotional offer
     */
    @Override
    public long getPromotionalOfferIndex()
    {
        return model.getPromotionalOfferIndex();
    }


    /**
     * Returns the promotional offer name of this promotional offer.
     *
     * @return the promotional offer name of this promotional offer
     */
    @Override
    public String getPromotionalOfferName()
    {
        return model.getPromotionalOfferName();
    }


    /**
     * Returns the promotion type of this promotional offer.
     *
     * @return the promotion type of this promotional offer
     */
    @Override
    public int getPromotionType()
    {
        return model.getPromotionType();
    }


    /**
     * Returns the sql query of this promotional offer.
     *
     * @return the sql query of this promotional offer
     */
    @Override
    public String getSqlQuery()
    {
        return model.getSqlQuery();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this promotional offer.
     *
     * @param companyId the company ID of this promotional offer
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the image name of this promotional offer.
     *
     * @param imageName the image name of this promotional offer
     */
    @Override
    public void setImageName(String imageName)
    {
        model.setImageName(imageName);
    }


    /**
     * Sets the offer description of this promotional offer.
     *
     * @param offerDescription the offer description of this promotional offer
     */
    @Override
    public void setOfferDescription(String offerDescription)
    {
        model.setOfferDescription(offerDescription);
    }


    /**
     * Sets the offer end date of this promotional offer.
     *
     * @param offerEndDate the offer end date of this promotional offer
     */
    @Override
    public void setOfferEndDate(Date offerEndDate)
    {
        model.setOfferEndDate(offerEndDate);
    }


    /**
     * Sets the offer start date of this promotional offer.
     *
     * @param offerStartDate the offer start date of this promotional offer
     */
    @Override
    public void setOfferStartDate(Date offerStartDate)
    {
        model.setOfferStartDate(offerStartDate);
    }


    /**
     * Sets the primary key of this promotional offer.
     *
     * @param primaryKey the primary key of this promotional offer
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority of this promotional offer.
     *
     * @param priority the priority of this promotional offer
     */
    @Override
    public void setPriority(int priority)
    {
        model.setPriority(priority);
    }


    /**
     * Sets the products of this promotional offer.
     *
     * @param products the products of this promotional offer
     */
    @Override
    public void setProducts(String products)
    {
        model.setProducts(products);
    }


    /**
     * Sets the promotional offer index of this promotional offer.
     *
     * @param promotionalOfferIndex the promotional offer index of this promotional offer
     */
    @Override
    public void setPromotionalOfferIndex(long promotionalOfferIndex)
    {
        model.setPromotionalOfferIndex(promotionalOfferIndex);
    }


    /**
     * Sets the promotional offer name of this promotional offer.
     *
     * @param promotionalOfferName the promotional offer name of this promotional offer
     */
    @Override
    public void setPromotionalOfferName(String promotionalOfferName)
    {
        model.setPromotionalOfferName(promotionalOfferName);
    }


    /**
     * Sets the promotion type of this promotional offer.
     *
     * @param promotionType the promotion type of this promotional offer
     */
    @Override
    public void setPromotionType(int promotionType)
    {
        model.setPromotionType(promotionType);
    }


    /**
     * Sets the sql query of this promotional offer.
     *
     * @param sqlQuery the sql query of this promotional offer
     */
    @Override
    public void setSqlQuery(String sqlQuery)
    {
        model.setSqlQuery(sqlQuery);
    }


    @Override
    protected PromotionalOfferWrapper wrap(PromotionalOffer promotionalOffer)
    {
        return new PromotionalOfferWrapper(promotionalOffer);
    }
}