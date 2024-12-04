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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link RatePlan}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RatePlan
 * @generated
 */
public class RatePlanWrapper extends BaseModelWrapper<RatePlan> implements ModelWrapper<RatePlan>, RatePlan
{

    public RatePlanWrapper(RatePlan ratePlan)
    {
        super(ratePlan);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ratePlanIndex", getRatePlanIndex());
        attributes.put("name", getName());
        attributes.put("ratingGroupIdentifier", getRatingGroupIdentifier());
        attributes.put("serviceIdentifier", getServiceIdentifier());
        attributes.put("serviceUnitType", getServiceUnitType());
        attributes.put("quota", getQuota());
        attributes.put("quotaUnit", getQuotaUnit());
        attributes.put("quotaThreshold", getQuotaThreshold());
        attributes.put("quotaThresholdUnit", getQuotaThresholdUnit());
        attributes.put("ratingMethod", getRatingMethod());
        attributes.put("isActive", getIsActive());
        attributes.put("balanceexpiryaction", getBalanceexpiryaction());
        attributes.put("redirectAddressType", getRedirectAddressType());
        attributes.put("redirectAddress", getRedirectAddress());
        attributes.put("restrictionFilterRule", getRestrictionFilterRule());
        attributes.put("restrictionFilterID", getRestrictionFilterID());
        attributes.put("description", getDescription());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("chargeChild", isChargeChild());
        attributes.put("chargeParent", isChargeParent());
        attributes.put("timeQuota", getTimeQuota());
        attributes.put("timeQuotaThreshold", getTimeQuotaThreshold());
        attributes.put("volumeQuotaThreshold", getVolumeQuotaThreshold());
        attributes.put("volumeQuota", getVolumeQuota());
        attributes.put("isPcrf", getIsPcrf());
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
        Long ratePlanIndex = (Long) attributes.get("ratePlanIndex");
        if (ratePlanIndex != null)
        {
            setRatePlanIndex(ratePlanIndex);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        Integer ratingGroupIdentifier = (Integer) attributes.get("ratingGroupIdentifier");
        if (ratingGroupIdentifier != null)
        {
            setRatingGroupIdentifier(ratingGroupIdentifier);
        }
        Integer serviceIdentifier = (Integer) attributes.get("serviceIdentifier");
        if (serviceIdentifier != null)
        {
            setServiceIdentifier(serviceIdentifier);
        }
        String serviceUnitType = (String) attributes.get("serviceUnitType");
        if (serviceUnitType != null)
        {
            setServiceUnitType(serviceUnitType);
        }
        Double quota = (Double) attributes.get("quota");
        if (quota != null)
        {
            setQuota(quota);
        }
        Integer quotaUnit = (Integer) attributes.get("quotaUnit");
        if (quotaUnit != null)
        {
            setQuotaUnit(quotaUnit);
        }
        Double quotaThreshold = (Double) attributes.get("quotaThreshold");
        if (quotaThreshold != null)
        {
            setQuotaThreshold(quotaThreshold);
        }
        Integer quotaThresholdUnit = (Integer) attributes.get("quotaThresholdUnit");
        if (quotaThresholdUnit != null)
        {
            setQuotaThresholdUnit(quotaThresholdUnit);
        }
        Integer ratingMethod = (Integer) attributes.get("ratingMethod");
        if (ratingMethod != null)
        {
            setRatingMethod(ratingMethod);
        }
        Integer isActive = (Integer) attributes.get("isActive");
        if (isActive != null)
        {
            setIsActive(isActive);
        }
        Integer balanceexpiryaction = (Integer) attributes.get("balanceexpiryaction");
        if (balanceexpiryaction != null)
        {
            setBalanceexpiryaction(balanceexpiryaction);
        }
        Integer redirectAddressType = (Integer) attributes.get("redirectAddressType");
        if (redirectAddressType != null)
        {
            setRedirectAddressType(redirectAddressType);
        }
        String redirectAddress = (String) attributes.get("redirectAddress");
        if (redirectAddress != null)
        {
            setRedirectAddress(redirectAddress);
        }
        String restrictionFilterRule = (String) attributes.get("restrictionFilterRule");
        if (restrictionFilterRule != null)
        {
            setRestrictionFilterRule(restrictionFilterRule);
        }
        String restrictionFilterID = (String) attributes.get("restrictionFilterID");
        if (restrictionFilterID != null)
        {
            setRestrictionFilterID(restrictionFilterID);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer affiliateIndex = (Integer) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Boolean chargeChild = (Boolean) attributes.get("chargeChild");
        if (chargeChild != null)
        {
            setChargeChild(chargeChild);
        }
        Boolean chargeParent = (Boolean) attributes.get("chargeParent");
        if (chargeParent != null)
        {
            setChargeParent(chargeParent);
        }
        Integer timeQuota = (Integer) attributes.get("timeQuota");
        if (timeQuota != null)
        {
            setTimeQuota(timeQuota);
        }
        Integer timeQuotaThreshold = (Integer) attributes.get("timeQuotaThreshold");
        if (timeQuotaThreshold != null)
        {
            setTimeQuotaThreshold(timeQuotaThreshold);
        }
        Integer volumeQuotaThreshold = (Integer) attributes.get("volumeQuotaThreshold");
        if (volumeQuotaThreshold != null)
        {
            setVolumeQuotaThreshold(volumeQuotaThreshold);
        }
        Integer volumeQuota = (Integer) attributes.get("volumeQuota");
        if (volumeQuota != null)
        {
            setVolumeQuota(volumeQuota);
        }
        Integer isPcrf = (Integer) attributes.get("isPcrf");
        if (isPcrf != null)
        {
            setIsPcrf(isPcrf);
        }
    }


    /**
     * Returns the affiliate index of this rate plan.
     *
     * @return the affiliate index of this rate plan
     */
    @Override
    public Integer getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the balanceexpiryaction of this rate plan.
     *
     * @return the balanceexpiryaction of this rate plan
     */
    @Override
    public int getBalanceexpiryaction()
    {
        return model.getBalanceexpiryaction();
    }


    /**
     * Returns the charge child of this rate plan.
     *
     * @return the charge child of this rate plan
     */
    @Override
    public boolean getChargeChild()
    {
        return model.getChargeChild();
    }


    /**
     * Returns the charge parent of this rate plan.
     *
     * @return the charge parent of this rate plan
     */
    @Override
    public boolean getChargeParent()
    {
        return model.getChargeParent();
    }


    /**
     * Returns the company ID of this rate plan.
     *
     * @return the company ID of this rate plan
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this rate plan.
     *
     * @return the description of this rate plan
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the is active of this rate plan.
     *
     * @return the is active of this rate plan
     */
    @Override
    public int getIsActive()
    {
        return model.getIsActive();
    }


    /**
     * Returns the is pcrf of this rate plan.
     *
     * @return the is pcrf of this rate plan
     */
    @Override
    public int getIsPcrf()
    {
        return model.getIsPcrf();
    }


    /**
     * Returns the name of this rate plan.
     *
     * @return the name of this rate plan
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the primary key of this rate plan.
     *
     * @return the primary key of this rate plan
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quota of this rate plan.
     *
     * @return the quota of this rate plan
     */
    @Override
    public double getQuota()
    {
        return model.getQuota();
    }


    /**
     * Returns the quota threshold of this rate plan.
     *
     * @return the quota threshold of this rate plan
     */
    @Override
    public double getQuotaThreshold()
    {
        return model.getQuotaThreshold();
    }


    /**
     * Returns the quota threshold unit of this rate plan.
     *
     * @return the quota threshold unit of this rate plan
     */
    @Override
    public int getQuotaThresholdUnit()
    {
        return model.getQuotaThresholdUnit();
    }


    /**
     * Returns the quota unit of this rate plan.
     *
     * @return the quota unit of this rate plan
     */
    @Override
    public int getQuotaUnit()
    {
        return model.getQuotaUnit();
    }


    /**
     * Returns the rate plan index of this rate plan.
     *
     * @return the rate plan index of this rate plan
     */
    @Override
    public long getRatePlanIndex()
    {
        return model.getRatePlanIndex();
    }


    /**
     * Returns the rating group identifier of this rate plan.
     *
     * @return the rating group identifier of this rate plan
     */
    @Override
    public Integer getRatingGroupIdentifier()
    {
        return model.getRatingGroupIdentifier();
    }


    /**
     * Returns the rating method of this rate plan.
     *
     * @return the rating method of this rate plan
     */
    @Override
    public int getRatingMethod()
    {
        return model.getRatingMethod();
    }


    /**
     * Returns the redirect address of this rate plan.
     *
     * @return the redirect address of this rate plan
     */
    @Override
    public String getRedirectAddress()
    {
        return model.getRedirectAddress();
    }


    /**
     * Returns the redirect address type of this rate plan.
     *
     * @return the redirect address type of this rate plan
     */
    @Override
    public int getRedirectAddressType()
    {
        return model.getRedirectAddressType();
    }


    /**
     * Returns the restriction filter ID of this rate plan.
     *
     * @return the restriction filter ID of this rate plan
     */
    @Override
    public String getRestrictionFilterID()
    {
        return model.getRestrictionFilterID();
    }


    /**
     * Returns the restriction filter rule of this rate plan.
     *
     * @return the restriction filter rule of this rate plan
     */
    @Override
    public String getRestrictionFilterRule()
    {
        return model.getRestrictionFilterRule();
    }


    /**
     * Returns the service identifier of this rate plan.
     *
     * @return the service identifier of this rate plan
     */
    @Override
    public Integer getServiceIdentifier()
    {
        return model.getServiceIdentifier();
    }


    /**
     * Returns the service unit type of this rate plan.
     *
     * @return the service unit type of this rate plan
     */
    @Override
    public String getServiceUnitType()
    {
        return model.getServiceUnitType();
    }


    /**
     * Returns the time quota of this rate plan.
     *
     * @return the time quota of this rate plan
     */
    @Override
    public int getTimeQuota()
    {
        return model.getTimeQuota();
    }


    /**
     * Returns the time quota threshold of this rate plan.
     *
     * @return the time quota threshold of this rate plan
     */
    @Override
    public int getTimeQuotaThreshold()
    {
        return model.getTimeQuotaThreshold();
    }


    /**
     * Returns the volume quota of this rate plan.
     *
     * @return the volume quota of this rate plan
     */
    @Override
    public int getVolumeQuota()
    {
        return model.getVolumeQuota();
    }


    /**
     * Returns the volume quota threshold of this rate plan.
     *
     * @return the volume quota threshold of this rate plan
     */
    @Override
    public int getVolumeQuotaThreshold()
    {
        return model.getVolumeQuotaThreshold();
    }


    /**
     * Returns <code>true</code> if this rate plan is charge child.
     *
     * @return <code>true</code> if this rate plan is charge child; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isChargeChild()
    {
        return model.isChargeChild();
    }


    /**
     * Returns <code>true</code> if this rate plan is charge parent.
     *
     * @return <code>true</code> if this rate plan is charge parent; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isChargeParent()
    {
        return model.isChargeParent();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this rate plan.
     *
     * @param affiliateIndex the affiliate index of this rate plan
     */
    @Override
    public void setAffiliateIndex(Integer affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the balanceexpiryaction of this rate plan.
     *
     * @param balanceexpiryaction the balanceexpiryaction of this rate plan
     */
    @Override
    public void setBalanceexpiryaction(int balanceexpiryaction)
    {
        model.setBalanceexpiryaction(balanceexpiryaction);
    }


    /**
     * Sets whether this rate plan is charge child.
     *
     * @param chargeChild the charge child of this rate plan
     */
    @Override
    public void setChargeChild(boolean chargeChild)
    {
        model.setChargeChild(chargeChild);
    }


    /**
     * Sets whether this rate plan is charge parent.
     *
     * @param chargeParent the charge parent of this rate plan
     */
    @Override
    public void setChargeParent(boolean chargeParent)
    {
        model.setChargeParent(chargeParent);
    }


    /**
     * Sets the company ID of this rate plan.
     *
     * @param companyId the company ID of this rate plan
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this rate plan.
     *
     * @param description the description of this rate plan
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the is active of this rate plan.
     *
     * @param isActive the is active of this rate plan
     */
    @Override
    public void setIsActive(int isActive)
    {
        model.setIsActive(isActive);
    }


    /**
     * Sets the is pcrf of this rate plan.
     *
     * @param isPcrf the is pcrf of this rate plan
     */
    @Override
    public void setIsPcrf(int isPcrf)
    {
        model.setIsPcrf(isPcrf);
    }


    /**
     * Sets the name of this rate plan.
     *
     * @param name the name of this rate plan
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets the primary key of this rate plan.
     *
     * @param primaryKey the primary key of this rate plan
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quota of this rate plan.
     *
     * @param quota the quota of this rate plan
     */
    @Override
    public void setQuota(double quota)
    {
        model.setQuota(quota);
    }


    /**
     * Sets the quota threshold of this rate plan.
     *
     * @param quotaThreshold the quota threshold of this rate plan
     */
    @Override
    public void setQuotaThreshold(double quotaThreshold)
    {
        model.setQuotaThreshold(quotaThreshold);
    }


    /**
     * Sets the quota threshold unit of this rate plan.
     *
     * @param quotaThresholdUnit the quota threshold unit of this rate plan
     */
    @Override
    public void setQuotaThresholdUnit(int quotaThresholdUnit)
    {
        model.setQuotaThresholdUnit(quotaThresholdUnit);
    }


    /**
     * Sets the quota unit of this rate plan.
     *
     * @param quotaUnit the quota unit of this rate plan
     */
    @Override
    public void setQuotaUnit(int quotaUnit)
    {
        model.setQuotaUnit(quotaUnit);
    }


    /**
     * Sets the rate plan index of this rate plan.
     *
     * @param ratePlanIndex the rate plan index of this rate plan
     */
    @Override
    public void setRatePlanIndex(long ratePlanIndex)
    {
        model.setRatePlanIndex(ratePlanIndex);
    }


    /**
     * Sets the rating group identifier of this rate plan.
     *
     * @param ratingGroupIdentifier the rating group identifier of this rate plan
     */
    @Override
    public void setRatingGroupIdentifier(Integer ratingGroupIdentifier)
    {
        model.setRatingGroupIdentifier(ratingGroupIdentifier);
    }


    /**
     * Sets the rating method of this rate plan.
     *
     * @param ratingMethod the rating method of this rate plan
     */
    @Override
    public void setRatingMethod(int ratingMethod)
    {
        model.setRatingMethod(ratingMethod);
    }


    /**
     * Sets the redirect address of this rate plan.
     *
     * @param redirectAddress the redirect address of this rate plan
     */
    @Override
    public void setRedirectAddress(String redirectAddress)
    {
        model.setRedirectAddress(redirectAddress);
    }


    /**
     * Sets the redirect address type of this rate plan.
     *
     * @param redirectAddressType the redirect address type of this rate plan
     */
    @Override
    public void setRedirectAddressType(int redirectAddressType)
    {
        model.setRedirectAddressType(redirectAddressType);
    }


    /**
     * Sets the restriction filter ID of this rate plan.
     *
     * @param restrictionFilterID the restriction filter ID of this rate plan
     */
    @Override
    public void setRestrictionFilterID(String restrictionFilterID)
    {
        model.setRestrictionFilterID(restrictionFilterID);
    }


    /**
     * Sets the restriction filter rule of this rate plan.
     *
     * @param restrictionFilterRule the restriction filter rule of this rate plan
     */
    @Override
    public void setRestrictionFilterRule(String restrictionFilterRule)
    {
        model.setRestrictionFilterRule(restrictionFilterRule);
    }


    /**
     * Sets the service identifier of this rate plan.
     *
     * @param serviceIdentifier the service identifier of this rate plan
     */
    @Override
    public void setServiceIdentifier(Integer serviceIdentifier)
    {
        model.setServiceIdentifier(serviceIdentifier);
    }


    /**
     * Sets the service unit type of this rate plan.
     *
     * @param serviceUnitType the service unit type of this rate plan
     */
    @Override
    public void setServiceUnitType(String serviceUnitType)
    {
        model.setServiceUnitType(serviceUnitType);
    }


    /**
     * Sets the time quota of this rate plan.
     *
     * @param timeQuota the time quota of this rate plan
     */
    @Override
    public void setTimeQuota(int timeQuota)
    {
        model.setTimeQuota(timeQuota);
    }


    /**
     * Sets the time quota threshold of this rate plan.
     *
     * @param timeQuotaThreshold the time quota threshold of this rate plan
     */
    @Override
    public void setTimeQuotaThreshold(int timeQuotaThreshold)
    {
        model.setTimeQuotaThreshold(timeQuotaThreshold);
    }


    /**
     * Sets the volume quota of this rate plan.
     *
     * @param volumeQuota the volume quota of this rate plan
     */
    @Override
    public void setVolumeQuota(int volumeQuota)
    {
        model.setVolumeQuota(volumeQuota);
    }


    /**
     * Sets the volume quota threshold of this rate plan.
     *
     * @param volumeQuotaThreshold the volume quota threshold of this rate plan
     */
    @Override
    public void setVolumeQuotaThreshold(int volumeQuotaThreshold)
    {
        model.setVolumeQuotaThreshold(volumeQuotaThreshold);
    }


    @Override
    protected RatePlanWrapper wrap(RatePlan ratePlan)
    {
        return new RatePlanWrapper(ratePlan);
    }
}