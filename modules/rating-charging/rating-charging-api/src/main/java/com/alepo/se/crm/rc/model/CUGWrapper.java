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
 * This class is a wrapper for {@link CUG}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CUG
 * @generated
 */
public class CUGWrapper extends BaseModelWrapper<CUG> implements CUG, ModelWrapper<CUG>
{

    public CUGWrapper(CUG cug)
    {
        super(cug);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("cugIndex", getCugIndex());
        attributes.put("cugId", getCugId());
        attributes.put("ratingIdentifier", getRatingIdentifier());
        attributes.put("billingGroupId", getBillingGroupId());
        attributes.put("cugDescription", getCugDescription());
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
        Long cugIndex = (Long) attributes.get("cugIndex");
        if (cugIndex != null)
        {
            setCugIndex(cugIndex);
        }
        String cugId = (String) attributes.get("cugId");
        if (cugId != null)
        {
            setCugId(cugId);
        }
        String ratingIdentifier = (String) attributes.get("ratingIdentifier");
        if (ratingIdentifier != null)
        {
            setRatingIdentifier(ratingIdentifier);
        }
        Integer billingGroupId = (Integer) attributes.get("billingGroupId");
        if (billingGroupId != null)
        {
            setBillingGroupId(billingGroupId);
        }
        String cugDescription = (String) attributes.get("cugDescription");
        if (cugDescription != null)
        {
            setCugDescription(cugDescription);
        }
    }


    /**
     * Returns the billing group ID of this cug.
     *
     * @return the billing group ID of this cug
     */
    @Override
    public Integer getBillingGroupId()
    {
        return model.getBillingGroupId();
    }


    /**
     * Returns the company ID of this cug.
     *
     * @return the company ID of this cug
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cug description of this cug.
     *
     * @return the cug description of this cug
     */
    @Override
    public String getCugDescription()
    {
        return model.getCugDescription();
    }


    /**
     * Returns the cug ID of this cug.
     *
     * @return the cug ID of this cug
     */
    @Override
    public String getCugId()
    {
        return model.getCugId();
    }


    /**
     * Returns the cug index of this cug.
     *
     * @return the cug index of this cug
     */
    @Override
    public long getCugIndex()
    {
        return model.getCugIndex();
    }


    /**
     * Returns the primary key of this cug.
     *
     * @return the primary key of this cug
     */
    @Override
    public String getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rating identifier of this cug.
     *
     * @return the rating identifier of this cug
     */
    @Override
    public String getRatingIdentifier()
    {
        return model.getRatingIdentifier();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the billing group ID of this cug.
     *
     * @param billingGroupId the billing group ID of this cug
     */
    @Override
    public void setBillingGroupId(Integer billingGroupId)
    {
        model.setBillingGroupId(billingGroupId);
    }


    /**
     * Sets the company ID of this cug.
     *
     * @param companyId the company ID of this cug
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cug description of this cug.
     *
     * @param cugDescription the cug description of this cug
     */
    @Override
    public void setCugDescription(String cugDescription)
    {
        model.setCugDescription(cugDescription);
    }


    /**
     * Sets the cug ID of this cug.
     *
     * @param cugId the cug ID of this cug
     */
    @Override
    public void setCugId(String cugId)
    {
        model.setCugId(cugId);
    }


    /**
     * Sets the cug index of this cug.
     *
     * @param cugIndex the cug index of this cug
     */
    @Override
    public void setCugIndex(long cugIndex)
    {
        model.setCugIndex(cugIndex);
    }


    /**
     * Sets the primary key of this cug.
     *
     * @param primaryKey the primary key of this cug
     */
    @Override
    public void setPrimaryKey(String primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rating identifier of this cug.
     *
     * @param ratingIdentifier the rating identifier of this cug
     */
    @Override
    public void setRatingIdentifier(String ratingIdentifier)
    {
        model.setRatingIdentifier(ratingIdentifier);
    }


    @Override
    protected CUGWrapper wrap(CUG cug)
    {
        return new CUGWrapper(cug);
    }
}