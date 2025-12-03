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
 * This class is a wrapper for {@link StockTransferPolicyDetail}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferPolicyDetail
 * @generated
 */
public class StockTransferPolicyDetailWrapper extends BaseModelWrapper<StockTransferPolicyDetail>
        implements
            ModelWrapper<StockTransferPolicyDetail>,
            StockTransferPolicyDetail
{

    public StockTransferPolicyDetailWrapper(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        super(stockTransferPolicyDetail);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("policyDetailIndex", getPolicyDetailIndex());
        attributes.put("policyIndex", getPolicyIndex());
        attributes.put("taxTypeIndex", getTaxTypeIndex());
        attributes.put("discountType", getDiscountType());
        attributes.put("discount", getDiscount());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("cost", getCost());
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
        Long policyDetailIndex = (Long) attributes.get("policyDetailIndex");
        if (policyDetailIndex != null)
        {
            setPolicyDetailIndex(policyDetailIndex);
        }
        Long policyIndex = (Long) attributes.get("policyIndex");
        if (policyIndex != null)
        {
            setPolicyIndex(policyIndex);
        }
        Long taxTypeIndex = (Long) attributes.get("taxTypeIndex");
        if (taxTypeIndex != null)
        {
            setTaxTypeIndex(taxTypeIndex);
        }
        Integer discountType = (Integer) attributes.get("discountType");
        if (discountType != null)
        {
            setDiscountType(discountType);
        }
        Double discount = (Double) attributes.get("discount");
        if (discount != null)
        {
            setDiscount(discount);
        }
        Long inventoryTypeIndex = (Long) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
        }
        Double cost = (Double) attributes.get("cost");
        if (cost != null)
        {
            setCost(cost);
        }
    }


    /**
     * Returns the company ID of this stock transfer policy detail.
     *
     * @return the company ID of this stock transfer policy detail
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost of this stock transfer policy detail.
     *
     * @return the cost of this stock transfer policy detail
     */
    @Override
    public double getCost()
    {
        return model.getCost();
    }


    /**
     * Returns the discount of this stock transfer policy detail.
     *
     * @return the discount of this stock transfer policy detail
     */
    @Override
    public double getDiscount()
    {
        return model.getDiscount();
    }


    /**
     * Returns the discount type of this stock transfer policy detail.
     *
     * @return the discount type of this stock transfer policy detail
     */
    @Override
    public int getDiscountType()
    {
        return model.getDiscountType();
    }


    /**
     * Returns the inventory type index of this stock transfer policy detail.
     *
     * @return the inventory type index of this stock transfer policy detail
     */
    @Override
    public long getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Returns the policy detail index of this stock transfer policy detail.
     *
     * @return the policy detail index of this stock transfer policy detail
     */
    @Override
    public long getPolicyDetailIndex()
    {
        return model.getPolicyDetailIndex();
    }


    /**
     * Returns the policy index of this stock transfer policy detail.
     *
     * @return the policy index of this stock transfer policy detail
     */
    @Override
    public long getPolicyIndex()
    {
        return model.getPolicyIndex();
    }


    /**
     * Returns the primary key of this stock transfer policy detail.
     *
     * @return the primary key of this stock transfer policy detail
     */
    @Override
    public com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tax type index of this stock transfer policy detail.
     *
     * @return the tax type index of this stock transfer policy detail
     */
    @Override
    public long getTaxTypeIndex()
    {
        return model.getTaxTypeIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this stock transfer policy detail.
     *
     * @param companyId the company ID of this stock transfer policy detail
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost of this stock transfer policy detail.
     *
     * @param cost the cost of this stock transfer policy detail
     */
    @Override
    public void setCost(double cost)
    {
        model.setCost(cost);
    }


    /**
     * Sets the discount of this stock transfer policy detail.
     *
     * @param discount the discount of this stock transfer policy detail
     */
    @Override
    public void setDiscount(double discount)
    {
        model.setDiscount(discount);
    }


    /**
     * Sets the discount type of this stock transfer policy detail.
     *
     * @param discountType the discount type of this stock transfer policy detail
     */
    @Override
    public void setDiscountType(int discountType)
    {
        model.setDiscountType(discountType);
    }


    /**
     * Sets the inventory type index of this stock transfer policy detail.
     *
     * @param inventoryTypeIndex the inventory type index of this stock transfer policy
     *            detail
     */
    @Override
    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the policy detail index of this stock transfer policy detail.
     *
     * @param policyDetailIndex the policy detail index of this stock transfer policy
     *            detail
     */
    @Override
    public void setPolicyDetailIndex(long policyDetailIndex)
    {
        model.setPolicyDetailIndex(policyDetailIndex);
    }


    /**
     * Sets the policy index of this stock transfer policy detail.
     *
     * @param policyIndex the policy index of this stock transfer policy detail
     */
    @Override
    public void setPolicyIndex(long policyIndex)
    {
        model.setPolicyIndex(policyIndex);
    }


    /**
     * Sets the primary key of this stock transfer policy detail.
     *
     * @param primaryKey the primary key of this stock transfer policy detail
     */
    @Override
    public void setPrimaryKey(com.alepo.se.crm.inventory.service.persistence.StockTransferPolicyDetailPK primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tax type index of this stock transfer policy detail.
     *
     * @param taxTypeIndex the tax type index of this stock transfer policy detail
     */
    @Override
    public void setTaxTypeIndex(long taxTypeIndex)
    {
        model.setTaxTypeIndex(taxTypeIndex);
    }


    @Override
    protected StockTransferPolicyDetailWrapper wrap(StockTransferPolicyDetail stockTransferPolicyDetail)
    {
        return new StockTransferPolicyDetailWrapper(stockTransferPolicyDetail);
    }
}