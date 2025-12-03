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
 * This class is a wrapper for {@link DiscountPolicies}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DiscountPolicies
 * @generated
 */
public class DiscountPoliciesWrapper extends BaseModelWrapper<DiscountPolicies> implements DiscountPolicies, ModelWrapper<DiscountPolicies>
{

    public DiscountPoliciesWrapper(DiscountPolicies discountPolicies)
    {
        super(discountPolicies);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("discountPolicyIndex", getDiscountPolicyIndex());
        attributes.put("discountPolicyName", getDiscountPolicyName());
        attributes.put("active", isActive());
        attributes.put("description", getDescription());
        attributes.put("referralCount", getReferralCount());
        attributes.put("percentDiscount", getPercentDiscount());
        attributes.put("fixedDiscount", getFixedDiscount());
        attributes.put("minReferralRevenue", getMinReferralRevenue());
        attributes.put("creditGlCode", getCreditGlCode());
        attributes.put("promotionOfferId", getPromotionOfferId());
        attributes.put("rule", getRule());
        attributes.put("ignoreInvoiceTotal", isIgnoreInvoiceTotal());
        attributes.put("type", getType());
        attributes.put("noOfRentals", getNoOfRentals());
        attributes.put("offerDetails", getOfferDetails());
        attributes.put("prorateFlatDiscount", isProrateFlatDiscount());
        attributes.put("priority", getPriority());
        attributes.put("cap", getCap());
        attributes.put("startDate", getStartDate());
        attributes.put("endDate", getEndDate());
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
        Long discountPolicyIndex = (Long) attributes.get("discountPolicyIndex");
        if (discountPolicyIndex != null)
        {
            setDiscountPolicyIndex(discountPolicyIndex);
        }
        String discountPolicyName = (String) attributes.get("discountPolicyName");
        if (discountPolicyName != null)
        {
            setDiscountPolicyName(discountPolicyName);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer referralCount = (Integer) attributes.get("referralCount");
        if (referralCount != null)
        {
            setReferralCount(referralCount);
        }
        Double percentDiscount = (Double) attributes.get("percentDiscount");
        if (percentDiscount != null)
        {
            setPercentDiscount(percentDiscount);
        }
        Double fixedDiscount = (Double) attributes.get("fixedDiscount");
        if (fixedDiscount != null)
        {
            setFixedDiscount(fixedDiscount);
        }
        Integer minReferralRevenue = (Integer) attributes.get("minReferralRevenue");
        if (minReferralRevenue != null)
        {
            setMinReferralRevenue(minReferralRevenue);
        }
        Integer creditGlCode = (Integer) attributes.get("creditGlCode");
        if (creditGlCode != null)
        {
            setCreditGlCode(creditGlCode);
        }
        String promotionOfferId = (String) attributes.get("promotionOfferId");
        if (promotionOfferId != null)
        {
            setPromotionOfferId(promotionOfferId);
        }
        String rule = (String) attributes.get("rule");
        if (rule != null)
        {
            setRule(rule);
        }
        Boolean ignoreInvoiceTotal = (Boolean) attributes.get("ignoreInvoiceTotal");
        if (ignoreInvoiceTotal != null)
        {
            setIgnoreInvoiceTotal(ignoreInvoiceTotal);
        }
        Integer type = (Integer) attributes.get("type");
        if (type != null)
        {
            setType(type);
        }
        Integer noOfRentals = (Integer) attributes.get("noOfRentals");
        if (noOfRentals != null)
        {
            setNoOfRentals(noOfRentals);
        }
        String offerDetails = (String) attributes.get("offerDetails");
        if (offerDetails != null)
        {
            setOfferDetails(offerDetails);
        }
        Boolean prorateFlatDiscount = (Boolean) attributes.get("prorateFlatDiscount");
        if (prorateFlatDiscount != null)
        {
            setProrateFlatDiscount(prorateFlatDiscount);
        }
        Integer priority = (Integer) attributes.get("priority");
        if (priority != null)
        {
            setPriority(priority);
        }
        Double cap = (Double) attributes.get("cap");
        if (cap != null)
        {
            setCap(cap);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date endDate = (Date) attributes.get("endDate");
        if (endDate != null)
        {
            setEndDate(endDate);
        }
    }


    /**
     * Returns the active of this discount policies.
     *
     * @return the active of this discount policies
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the cap of this discount policies.
     *
     * @return the cap of this discount policies
     */
    @Override
    public double getCap()
    {
        return model.getCap();
    }


    /**
     * Returns the company ID of this discount policies.
     *
     * @return the company ID of this discount policies
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit gl code of this discount policies.
     *
     * @return the credit gl code of this discount policies
     */
    @Override
    public int getCreditGlCode()
    {
        return model.getCreditGlCode();
    }


    /**
     * Returns the description of this discount policies.
     *
     * @return the description of this discount policies
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the discount policy index of this discount policies.
     *
     * @return the discount policy index of this discount policies
     */
    @Override
    public long getDiscountPolicyIndex()
    {
        return model.getDiscountPolicyIndex();
    }


    /**
     * Returns the discount policy name of this discount policies.
     *
     * @return the discount policy name of this discount policies
     */
    @Override
    public String getDiscountPolicyName()
    {
        return model.getDiscountPolicyName();
    }


    /**
     * Returns the end date of this discount policies.
     *
     * @return the end date of this discount policies
     */
    @Override
    public Date getEndDate()
    {
        return model.getEndDate();
    }


    /**
     * Returns the fixed discount of this discount policies.
     *
     * @return the fixed discount of this discount policies
     */
    @Override
    public double getFixedDiscount()
    {
        return model.getFixedDiscount();
    }


    /**
     * Returns the ignore invoice total of this discount policies.
     *
     * @return the ignore invoice total of this discount policies
     */
    @Override
    public boolean getIgnoreInvoiceTotal()
    {
        return model.getIgnoreInvoiceTotal();
    }


    /**
     * Returns the min referral revenue of this discount policies.
     *
     * @return the min referral revenue of this discount policies
     */
    @Override
    public int getMinReferralRevenue()
    {
        return model.getMinReferralRevenue();
    }


    /**
     * Returns the no of rentals of this discount policies.
     *
     * @return the no of rentals of this discount policies
     */
    @Override
    public int getNoOfRentals()
    {
        return model.getNoOfRentals();
    }


    /**
     * Returns the offer details of this discount policies.
     *
     * @return the offer details of this discount policies
     */
    @Override
    public String getOfferDetails()
    {
        return model.getOfferDetails();
    }


    /**
     * Returns the percent discount of this discount policies.
     *
     * @return the percent discount of this discount policies
     */
    @Override
    public double getPercentDiscount()
    {
        return model.getPercentDiscount();
    }


    /**
     * Returns the primary key of this discount policies.
     *
     * @return the primary key of this discount policies
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the priority of this discount policies.
     *
     * @return the priority of this discount policies
     */
    @Override
    public int getPriority()
    {
        return model.getPriority();
    }


    /**
     * Returns the promotion offer ID of this discount policies.
     *
     * @return the promotion offer ID of this discount policies
     */
    @Override
    public String getPromotionOfferId()
    {
        return model.getPromotionOfferId();
    }


    /**
     * Returns the prorate flat discount of this discount policies.
     *
     * @return the prorate flat discount of this discount policies
     */
    @Override
    public boolean getProrateFlatDiscount()
    {
        return model.getProrateFlatDiscount();
    }


    /**
     * Returns the referral count of this discount policies.
     *
     * @return the referral count of this discount policies
     */
    @Override
    public int getReferralCount()
    {
        return model.getReferralCount();
    }


    /**
     * Returns the rule of this discount policies.
     *
     * @return the rule of this discount policies
     */
    @Override
    public String getRule()
    {
        return model.getRule();
    }


    /**
     * Returns the start date of this discount policies.
     *
     * @return the start date of this discount policies
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns the type of this discount policies.
     *
     * @return the type of this discount policies
     */
    @Override
    public int getType()
    {
        return model.getType();
    }


    /**
     * Returns <code>true</code> if this discount policies is active.
     *
     * @return <code>true</code> if this discount policies is active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    /**
     * Returns <code>true</code> if this discount policies is ignore invoice total.
     *
     * @return <code>true</code> if this discount policies is ignore invoice total;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIgnoreInvoiceTotal()
    {
        return model.isIgnoreInvoiceTotal();
    }


    /**
     * Returns <code>true</code> if this discount policies is prorate flat discount.
     *
     * @return <code>true</code> if this discount policies is prorate flat discount;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isProrateFlatDiscount()
    {
        return model.isProrateFlatDiscount();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this discount policies is active.
     *
     * @param active the active of this discount policies
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets the cap of this discount policies.
     *
     * @param cap the cap of this discount policies
     */
    @Override
    public void setCap(double cap)
    {
        model.setCap(cap);
    }


    /**
     * Sets the company ID of this discount policies.
     *
     * @param companyId the company ID of this discount policies
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit gl code of this discount policies.
     *
     * @param creditGlCode the credit gl code of this discount policies
     */
    @Override
    public void setCreditGlCode(int creditGlCode)
    {
        model.setCreditGlCode(creditGlCode);
    }


    /**
     * Sets the description of this discount policies.
     *
     * @param description the description of this discount policies
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the discount policy index of this discount policies.
     *
     * @param discountPolicyIndex the discount policy index of this discount policies
     */
    @Override
    public void setDiscountPolicyIndex(long discountPolicyIndex)
    {
        model.setDiscountPolicyIndex(discountPolicyIndex);
    }


    /**
     * Sets the discount policy name of this discount policies.
     *
     * @param discountPolicyName the discount policy name of this discount policies
     */
    @Override
    public void setDiscountPolicyName(String discountPolicyName)
    {
        model.setDiscountPolicyName(discountPolicyName);
    }


    /**
     * Sets the end date of this discount policies.
     *
     * @param endDate the end date of this discount policies
     */
    @Override
    public void setEndDate(Date endDate)
    {
        model.setEndDate(endDate);
    }


    /**
     * Sets the fixed discount of this discount policies.
     *
     * @param fixedDiscount the fixed discount of this discount policies
     */
    @Override
    public void setFixedDiscount(double fixedDiscount)
    {
        model.setFixedDiscount(fixedDiscount);
    }


    /**
     * Sets whether this discount policies is ignore invoice total.
     *
     * @param ignoreInvoiceTotal the ignore invoice total of this discount policies
     */
    @Override
    public void setIgnoreInvoiceTotal(boolean ignoreInvoiceTotal)
    {
        model.setIgnoreInvoiceTotal(ignoreInvoiceTotal);
    }


    /**
     * Sets the min referral revenue of this discount policies.
     *
     * @param minReferralRevenue the min referral revenue of this discount policies
     */
    @Override
    public void setMinReferralRevenue(int minReferralRevenue)
    {
        model.setMinReferralRevenue(minReferralRevenue);
    }


    /**
     * Sets the no of rentals of this discount policies.
     *
     * @param noOfRentals the no of rentals of this discount policies
     */
    @Override
    public void setNoOfRentals(int noOfRentals)
    {
        model.setNoOfRentals(noOfRentals);
    }


    /**
     * Sets the offer details of this discount policies.
     *
     * @param offerDetails the offer details of this discount policies
     */
    @Override
    public void setOfferDetails(String offerDetails)
    {
        model.setOfferDetails(offerDetails);
    }


    /**
     * Sets the percent discount of this discount policies.
     *
     * @param percentDiscount the percent discount of this discount policies
     */
    @Override
    public void setPercentDiscount(double percentDiscount)
    {
        model.setPercentDiscount(percentDiscount);
    }


    /**
     * Sets the primary key of this discount policies.
     *
     * @param primaryKey the primary key of this discount policies
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the priority of this discount policies.
     *
     * @param priority the priority of this discount policies
     */
    @Override
    public void setPriority(int priority)
    {
        model.setPriority(priority);
    }


    /**
     * Sets the promotion offer ID of this discount policies.
     *
     * @param promotionOfferId the promotion offer ID of this discount policies
     */
    @Override
    public void setPromotionOfferId(String promotionOfferId)
    {
        model.setPromotionOfferId(promotionOfferId);
    }


    /**
     * Sets whether this discount policies is prorate flat discount.
     *
     * @param prorateFlatDiscount the prorate flat discount of this discount policies
     */
    @Override
    public void setProrateFlatDiscount(boolean prorateFlatDiscount)
    {
        model.setProrateFlatDiscount(prorateFlatDiscount);
    }


    /**
     * Sets the referral count of this discount policies.
     *
     * @param referralCount the referral count of this discount policies
     */
    @Override
    public void setReferralCount(int referralCount)
    {
        model.setReferralCount(referralCount);
    }


    /**
     * Sets the rule of this discount policies.
     *
     * @param rule the rule of this discount policies
     */
    @Override
    public void setRule(String rule)
    {
        model.setRule(rule);
    }


    /**
     * Sets the start date of this discount policies.
     *
     * @param startDate the start date of this discount policies
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Sets the type of this discount policies.
     *
     * @param type the type of this discount policies
     */
    @Override
    public void setType(int type)
    {
        model.setType(type);
    }


    @Override
    protected DiscountPoliciesWrapper wrap(DiscountPolicies discountPolicies)
    {
        return new DiscountPoliciesWrapper(discountPolicies);
    }
}