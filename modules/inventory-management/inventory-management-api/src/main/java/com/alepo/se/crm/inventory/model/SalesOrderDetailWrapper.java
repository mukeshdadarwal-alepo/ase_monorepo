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
 * This class is a wrapper for {@link SalesOrderDetail}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SalesOrderDetail
 * @generated
 */
public class SalesOrderDetailWrapper extends BaseModelWrapper<SalesOrderDetail> implements ModelWrapper<SalesOrderDetail>, SalesOrderDetail
{

    public SalesOrderDetailWrapper(SalesOrderDetail salesOrderDetail)
    {
        super(salesOrderDetail);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("salesOrderDetailIndex", getSalesOrderDetailIndex());
        attributes.put("salesOrderIndex", getSalesOrderIndex());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("deviceType", getDeviceType());
        attributes.put("quantity", getQuantity());
        attributes.put("cost", getCost());
        attributes.put("taxPercent", getTaxPercent());
        attributes.put("discountPercent", getDiscountPercent());
        attributes.put("serialNumber", getSerialNumber());
        attributes.put("discountFlat", getDiscountFlat());
        attributes.put("taxExclusiveAmount", getTaxExclusiveAmount());
        attributes.put("taxTypeIndex", getTaxTypeIndex());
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
        Long salesOrderDetailIndex = (Long) attributes.get("salesOrderDetailIndex");
        if (salesOrderDetailIndex != null)
        {
            setSalesOrderDetailIndex(salesOrderDetailIndex);
        }
        Long salesOrderIndex = (Long) attributes.get("salesOrderIndex");
        if (salesOrderIndex != null)
        {
            setSalesOrderIndex(salesOrderIndex);
        }
        Long inventoryTypeIndex = (Long) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
        }
        String deviceType = (String) attributes.get("deviceType");
        if (deviceType != null)
        {
            setDeviceType(deviceType);
        }
        Long quantity = (Long) attributes.get("quantity");
        if (quantity != null)
        {
            setQuantity(quantity);
        }
        Double cost = (Double) attributes.get("cost");
        if (cost != null)
        {
            setCost(cost);
        }
        Double taxPercent = (Double) attributes.get("taxPercent");
        if (taxPercent != null)
        {
            setTaxPercent(taxPercent);
        }
        Double discountPercent = (Double) attributes.get("discountPercent");
        if (discountPercent != null)
        {
            setDiscountPercent(discountPercent);
        }
        String serialNumber = (String) attributes.get("serialNumber");
        if (serialNumber != null)
        {
            setSerialNumber(serialNumber);
        }
        Double discountFlat = (Double) attributes.get("discountFlat");
        if (discountFlat != null)
        {
            setDiscountFlat(discountFlat);
        }
        Double taxExclusiveAmount = (Double) attributes.get("taxExclusiveAmount");
        if (taxExclusiveAmount != null)
        {
            setTaxExclusiveAmount(taxExclusiveAmount);
        }
        Long taxTypeIndex = (Long) attributes.get("taxTypeIndex");
        if (taxTypeIndex != null)
        {
            setTaxTypeIndex(taxTypeIndex);
        }
    }


    /**
     * Returns the company ID of this sales order detail.
     *
     * @return the company ID of this sales order detail
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost of this sales order detail.
     *
     * @return the cost of this sales order detail
     */
    @Override
    public double getCost()
    {
        return model.getCost();
    }


    /**
     * Returns the device type of this sales order detail.
     *
     * @return the device type of this sales order detail
     */
    @Override
    public String getDeviceType()
    {
        return model.getDeviceType();
    }


    /**
     * Returns the discount flat of this sales order detail.
     *
     * @return the discount flat of this sales order detail
     */
    @Override
    public double getDiscountFlat()
    {
        return model.getDiscountFlat();
    }


    /**
     * Returns the discount percent of this sales order detail.
     *
     * @return the discount percent of this sales order detail
     */
    @Override
    public double getDiscountPercent()
    {
        return model.getDiscountPercent();
    }


    /**
     * Returns the inventory type index of this sales order detail.
     *
     * @return the inventory type index of this sales order detail
     */
    @Override
    public long getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Retrieves the name of the inventory type for the current inventory item. This
     * method fetches the descriptive name of the inventory type, which can be used for
     * display purposes.
     *
     * @return The name of the inventory type as a String. @AIGeneratedComment.
     */
    @Override
    public String getInventoryTypeName()
    {
        return model.getInventoryTypeName();
    }


    /**
     * Returns the primary key of this sales order detail.
     *
     * @return the primary key of this sales order detail
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quantity of this sales order detail.
     *
     * @return the quantity of this sales order detail
     */
    @Override
    public long getQuantity()
    {
        return model.getQuantity();
    }


    /**
     * Returns the sales order detail index of this sales order detail.
     *
     * @return the sales order detail index of this sales order detail
     */
    @Override
    public long getSalesOrderDetailIndex()
    {
        return model.getSalesOrderDetailIndex();
    }


    /**
     * Returns the sales order index of this sales order detail.
     *
     * @return the sales order index of this sales order detail
     */
    @Override
    public long getSalesOrderIndex()
    {
        return model.getSalesOrderIndex();
    }


    /**
     * Returns the serial number of this sales order detail.
     *
     * @return the serial number of this sales order detail
     */
    @Override
    public String getSerialNumber()
    {
        return model.getSerialNumber();
    }


    /**
     * Returns the tax exclusive amount of this sales order detail.
     *
     * @return the tax exclusive amount of this sales order detail
     */
    @Override
    public double getTaxExclusiveAmount()
    {
        return model.getTaxExclusiveAmount();
    }


    /**
     * Returns the tax percent of this sales order detail.
     *
     * @return the tax percent of this sales order detail
     */
    @Override
    public double getTaxPercent()
    {
        return model.getTaxPercent();
    }


    /**
     * Returns the tax type index of this sales order detail.
     *
     * @return the tax type index of this sales order detail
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
     * Sets the company ID of this sales order detail.
     *
     * @param companyId the company ID of this sales order detail
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost of this sales order detail.
     *
     * @param cost the cost of this sales order detail
     */
    @Override
    public void setCost(double cost)
    {
        model.setCost(cost);
    }


    /**
     * Sets the device type of this sales order detail.
     *
     * @param deviceType the device type of this sales order detail
     */
    @Override
    public void setDeviceType(String deviceType)
    {
        model.setDeviceType(deviceType);
    }


    /**
     * Sets the discount flat of this sales order detail.
     *
     * @param discountFlat the discount flat of this sales order detail
     */
    @Override
    public void setDiscountFlat(double discountFlat)
    {
        model.setDiscountFlat(discountFlat);
    }


    /**
     * Sets the discount percent of this sales order detail.
     *
     * @param discountPercent the discount percent of this sales order detail
     */
    @Override
    public void setDiscountPercent(double discountPercent)
    {
        model.setDiscountPercent(discountPercent);
    }


    /**
     * Sets the inventory type index of this sales order detail.
     *
     * @param inventoryTypeIndex the inventory type index of this sales order detail
     */
    @Override
    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the primary key of this sales order detail.
     *
     * @param primaryKey the primary key of this sales order detail
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quantity of this sales order detail.
     *
     * @param quantity the quantity of this sales order detail
     */
    @Override
    public void setQuantity(long quantity)
    {
        model.setQuantity(quantity);
    }


    /**
     * Sets the sales order detail index of this sales order detail.
     *
     * @param salesOrderDetailIndex the sales order detail index of this sales order
     *            detail
     */
    @Override
    public void setSalesOrderDetailIndex(long salesOrderDetailIndex)
    {
        model.setSalesOrderDetailIndex(salesOrderDetailIndex);
    }


    /**
     * Sets the sales order index of this sales order detail.
     *
     * @param salesOrderIndex the sales order index of this sales order detail
     */
    @Override
    public void setSalesOrderIndex(long salesOrderIndex)
    {
        model.setSalesOrderIndex(salesOrderIndex);
    }


    /**
     * Sets the serial number of this sales order detail.
     *
     * @param serialNumber the serial number of this sales order detail
     */
    @Override
    public void setSerialNumber(String serialNumber)
    {
        model.setSerialNumber(serialNumber);
    }


    /**
     * Sets the tax exclusive amount of this sales order detail.
     *
     * @param taxExclusiveAmount the tax exclusive amount of this sales order detail
     */
    @Override
    public void setTaxExclusiveAmount(double taxExclusiveAmount)
    {
        model.setTaxExclusiveAmount(taxExclusiveAmount);
    }


    /**
     * Sets the tax percent of this sales order detail.
     *
     * @param taxPercent the tax percent of this sales order detail
     */
    @Override
    public void setTaxPercent(double taxPercent)
    {
        model.setTaxPercent(taxPercent);
    }


    /**
     * Sets the tax type index of this sales order detail.
     *
     * @param taxTypeIndex the tax type index of this sales order detail
     */
    @Override
    public void setTaxTypeIndex(long taxTypeIndex)
    {
        model.setTaxTypeIndex(taxTypeIndex);
    }


    @Override
    protected SalesOrderDetailWrapper wrap(SalesOrderDetail salesOrderDetail)
    {
        return new SalesOrderDetailWrapper(salesOrderDetail);
    }
}