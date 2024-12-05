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
package com.alepo.se.crm.reseller.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link AffiliateCommission}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateCommission
 * @generated
 */
public class AffiliateCommissionWrapper extends BaseModelWrapper<AffiliateCommission>
        implements
            AffiliateCommission,
            ModelWrapper<AffiliateCommission>
{

    public AffiliateCommissionWrapper(AffiliateCommission affiliateCommission)
    {
        super(affiliateCommission);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("affiliateCommissionIndex", getAffiliateCommissionIndex());
        attributes.put("affiliateUserIndex", getAffiliateUserIndex());
        attributes.put("billIndex", getBillIndex());
        attributes.put("userIndex", getUserIndex());
        attributes.put("commissionAmount", getCommissionAmount());
        attributes.put("createDate", getCreateDate());
        attributes.put("commissionPer", getCommissionPer());
        attributes.put("locationId", getLocationId());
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
        Long affiliateCommissionIndex = (Long) attributes.get("affiliateCommissionIndex");
        if (affiliateCommissionIndex != null)
        {
            setAffiliateCommissionIndex(affiliateCommissionIndex);
        }
        Integer affiliateUserIndex = (Integer) attributes.get("affiliateUserIndex");
        if (affiliateUserIndex != null)
        {
            setAffiliateUserIndex(affiliateUserIndex);
        }
        Integer billIndex = (Integer) attributes.get("billIndex");
        if (billIndex != null)
        {
            setBillIndex(billIndex);
        }
        Integer userIndex = (Integer) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Float commissionAmount = (Float) attributes.get("commissionAmount");
        if (commissionAmount != null)
        {
            setCommissionAmount(commissionAmount);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Integer commissionPer = (Integer) attributes.get("commissionPer");
        if (commissionPer != null)
        {
            setCommissionPer(commissionPer);
        }
        Integer locationId = (Integer) attributes.get("locationId");
        if (locationId != null)
        {
            setLocationId(locationId);
        }
    }


    /**
     * Returns the affiliate commission index of this affiliate commission.
     *
     * @return the affiliate commission index of this affiliate commission
     */
    @Override
    public long getAffiliateCommissionIndex()
    {
        return model.getAffiliateCommissionIndex();
    }


    /**
     * Returns the affiliate user index of this affiliate commission.
     *
     * @return the affiliate user index of this affiliate commission
     */
    @Override
    public int getAffiliateUserIndex()
    {
        return model.getAffiliateUserIndex();
    }


    /**
     * Returns the bill index of this affiliate commission.
     *
     * @return the bill index of this affiliate commission
     */
    @Override
    public int getBillIndex()
    {
        return model.getBillIndex();
    }


    /**
     * Returns the commission amount of this affiliate commission.
     *
     * @return the commission amount of this affiliate commission
     */
    @Override
    public float getCommissionAmount()
    {
        return model.getCommissionAmount();
    }


    /**
     * Returns the commission per of this affiliate commission.
     *
     * @return the commission per of this affiliate commission
     */
    @Override
    public int getCommissionPer()
    {
        return model.getCommissionPer();
    }


    /**
     * Returns the company ID of this affiliate commission.
     *
     * @return the company ID of this affiliate commission
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this affiliate commission.
     *
     * @return the create date of this affiliate commission
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the location ID of this affiliate commission.
     *
     * @return the location ID of this affiliate commission
     */
    @Override
    public int getLocationId()
    {
        return model.getLocationId();
    }


    /**
     * Returns the primary key of this affiliate commission.
     *
     * @return the primary key of this affiliate commission
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the user index of this affiliate commission.
     *
     * @return the user index of this affiliate commission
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
     * Sets the affiliate commission index of this affiliate commission.
     *
     * @param affiliateCommissionIndex the affiliate commission index of this affiliate
     *            commission
     */
    @Override
    public void setAffiliateCommissionIndex(long affiliateCommissionIndex)
    {
        model.setAffiliateCommissionIndex(affiliateCommissionIndex);
    }


    /**
     * Sets the affiliate user index of this affiliate commission.
     *
     * @param affiliateUserIndex the affiliate user index of this affiliate commission
     */
    @Override
    public void setAffiliateUserIndex(int affiliateUserIndex)
    {
        model.setAffiliateUserIndex(affiliateUserIndex);
    }


    /**
     * Sets the bill index of this affiliate commission.
     *
     * @param billIndex the bill index of this affiliate commission
     */
    @Override
    public void setBillIndex(int billIndex)
    {
        model.setBillIndex(billIndex);
    }


    /**
     * Sets the commission amount of this affiliate commission.
     *
     * @param commissionAmount the commission amount of this affiliate commission
     */
    @Override
    public void setCommissionAmount(float commissionAmount)
    {
        model.setCommissionAmount(commissionAmount);
    }


    /**
     * Sets the commission per of this affiliate commission.
     *
     * @param commissionPer the commission per of this affiliate commission
     */
    @Override
    public void setCommissionPer(int commissionPer)
    {
        model.setCommissionPer(commissionPer);
    }


    /**
     * Sets the company ID of this affiliate commission.
     *
     * @param companyId the company ID of this affiliate commission
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this affiliate commission.
     *
     * @param createDate the create date of this affiliate commission
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the location ID of this affiliate commission.
     *
     * @param locationId the location ID of this affiliate commission
     */
    @Override
    public void setLocationId(int locationId)
    {
        model.setLocationId(locationId);
    }


    /**
     * Sets the primary key of this affiliate commission.
     *
     * @param primaryKey the primary key of this affiliate commission
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the user index of this affiliate commission.
     *
     * @param userIndex the user index of this affiliate commission
     */
    @Override
    public void setUserIndex(int userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected AffiliateCommissionWrapper wrap(AffiliateCommission affiliateCommission)
    {
        return new AffiliateCommissionWrapper(affiliateCommission);
    }
}