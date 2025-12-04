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
package com.alepo.se.crm.inventory.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link InventoryDepletionThreshold}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryDepletionThreshold
 * @generated
 */
public class InventoryDepletionThresholdWrapper extends BaseModelWrapper<InventoryDepletionThreshold>
        implements
            InventoryDepletionThreshold,
            ModelWrapper<InventoryDepletionThreshold>
{

    public InventoryDepletionThresholdWrapper(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        super(inventoryDepletionThreshold);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("thresholdIndex", getThresholdIndex());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("affiliateIndex", getAffiliateIndex());
        attributes.put("depletionAlertThreshold", getDepletionAlertThreshold());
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
        Long thresholdIndex = (Long) attributes.get("thresholdIndex");
        if (thresholdIndex != null)
        {
            setThresholdIndex(thresholdIndex);
        }
        Long inventoryTypeIndex = (Long) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
        }
        Long affiliateIndex = (Long) attributes.get("affiliateIndex");
        if (affiliateIndex != null)
        {
            setAffiliateIndex(affiliateIndex);
        }
        Long depletionAlertThreshold = (Long) attributes.get("depletionAlertThreshold");
        if (depletionAlertThreshold != null)
        {
            setDepletionAlertThreshold(depletionAlertThreshold);
        }
    }


    /**
     * Returns the affiliate index of this inventory depletion threshold.
     *
     * @return the affiliate index of this inventory depletion threshold
     */
    @Override
    public long getAffiliateIndex()
    {
        return model.getAffiliateIndex();
    }


    /**
     * Returns the company ID of this inventory depletion threshold.
     *
     * @return the company ID of this inventory depletion threshold
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the depletion alert threshold of this inventory depletion threshold.
     *
     * @return the depletion alert threshold of this inventory depletion threshold
     */
    @Override
    public long getDepletionAlertThreshold()
    {
        return model.getDepletionAlertThreshold();
    }


    /**
     * Returns the inventory type index of this inventory depletion threshold.
     *
     * @return the inventory type index of this inventory depletion threshold
     */
    @Override
    public long getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Returns the primary key of this inventory depletion threshold.
     *
     * @return the primary key of this inventory depletion threshold
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the threshold index of this inventory depletion threshold.
     *
     * @return the threshold index of this inventory depletion threshold
     */
    @Override
    public long getThresholdIndex()
    {
        return model.getThresholdIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the affiliate index of this inventory depletion threshold.
     *
     * @param affiliateIndex the affiliate index of this inventory depletion threshold
     */
    @Override
    public void setAffiliateIndex(long affiliateIndex)
    {
        model.setAffiliateIndex(affiliateIndex);
    }


    /**
     * Sets the company ID of this inventory depletion threshold.
     *
     * @param companyId the company ID of this inventory depletion threshold
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the depletion alert threshold of this inventory depletion threshold.
     *
     * @param depletionAlertThreshold the depletion alert threshold of this inventory
     *            depletion threshold
     */
    @Override
    public void setDepletionAlertThreshold(long depletionAlertThreshold)
    {
        model.setDepletionAlertThreshold(depletionAlertThreshold);
    }


    /**
     * Sets the inventory type index of this inventory depletion threshold.
     *
     * @param inventoryTypeIndex the inventory type index of this inventory depletion
     *            threshold
     */
    @Override
    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the primary key of this inventory depletion threshold.
     *
     * @param primaryKey the primary key of this inventory depletion threshold
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the threshold index of this inventory depletion threshold.
     *
     * @param thresholdIndex the threshold index of this inventory depletion threshold
     */
    @Override
    public void setThresholdIndex(long thresholdIndex)
    {
        model.setThresholdIndex(thresholdIndex);
    }


    @Override
    protected InventoryDepletionThresholdWrapper wrap(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        return new InventoryDepletionThresholdWrapper(inventoryDepletionThreshold);
    }
}