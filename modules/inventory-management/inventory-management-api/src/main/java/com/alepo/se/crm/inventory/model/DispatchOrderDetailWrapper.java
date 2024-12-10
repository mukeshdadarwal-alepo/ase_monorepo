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
 * This class is a wrapper for {@link DispatchOrderDetail}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DispatchOrderDetail
 * @generated
 */
public class DispatchOrderDetailWrapper extends BaseModelWrapper<DispatchOrderDetail>
        implements
            DispatchOrderDetail,
            ModelWrapper<DispatchOrderDetail>
{

    public DispatchOrderDetailWrapper(DispatchOrderDetail dispatchOrderDetail)
    {
        super(dispatchOrderDetail);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("dispatchOrderDetailIndex", getDispatchOrderDetailIndex());
        attributes.put("dispatchOrderIndex", getDispatchOrderIndex());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("deviceType", getDeviceType());
        attributes.put("quantity", getQuantity());
        attributes.put("cost", getCost());
        attributes.put("serialNumber", getSerialNumber());
        attributes.put("taxPercent", getTaxPercent());
        attributes.put("taxTotal", getTaxTotal());
        attributes.put("discountPercent", getDiscountPercent());
        attributes.put("discountTotal", getDiscountTotal());
        attributes.put("itemTotal", getItemTotal());
        attributes.put("isReturned", isIsReturned());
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
        Long dispatchOrderDetailIndex = (Long) attributes.get("dispatchOrderDetailIndex");
        if (dispatchOrderDetailIndex != null)
        {
            setDispatchOrderDetailIndex(dispatchOrderDetailIndex);
        }
        Long dispatchOrderIndex = (Long) attributes.get("dispatchOrderIndex");
        if (dispatchOrderIndex != null)
        {
            setDispatchOrderIndex(dispatchOrderIndex);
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
        String serialNumber = (String) attributes.get("serialNumber");
        if (serialNumber != null)
        {
            setSerialNumber(serialNumber);
        }
        Double taxPercent = (Double) attributes.get("taxPercent");
        if (taxPercent != null)
        {
            setTaxPercent(taxPercent);
        }
        Double taxTotal = (Double) attributes.get("taxTotal");
        if (taxTotal != null)
        {
            setTaxTotal(taxTotal);
        }
        Double discountPercent = (Double) attributes.get("discountPercent");
        if (discountPercent != null)
        {
            setDiscountPercent(discountPercent);
        }
        Double discountTotal = (Double) attributes.get("discountTotal");
        if (discountTotal != null)
        {
            setDiscountTotal(discountTotal);
        }
        Double itemTotal = (Double) attributes.get("itemTotal");
        if (itemTotal != null)
        {
            setItemTotal(itemTotal);
        }
        Boolean isReturned = (Boolean) attributes.get("isReturned");
        if (isReturned != null)
        {
            setIsReturned(isReturned);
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
     * Returns the company ID of this dispatch order detail.
     *
     * @return the company ID of this dispatch order detail
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost of this dispatch order detail.
     *
     * @return the cost of this dispatch order detail
     */
    @Override
    public double getCost()
    {
        return model.getCost();
    }


    /**
     * Returns the device type of this dispatch order detail.
     *
     * @return the device type of this dispatch order detail
     */
    @Override
    public String getDeviceType()
    {
        return model.getDeviceType();
    }


    /**
     * Returns the discount flat of this dispatch order detail.
     *
     * @return the discount flat of this dispatch order detail
     */
    @Override
    public double getDiscountFlat()
    {
        return model.getDiscountFlat();
    }


    /**
     * Returns the discount percent of this dispatch order detail.
     *
     * @return the discount percent of this dispatch order detail
     */
    @Override
    public double getDiscountPercent()
    {
        return model.getDiscountPercent();
    }


    /**
     * Returns the discount total of this dispatch order detail.
     *
     * @return the discount total of this dispatch order detail
     */
    @Override
    public double getDiscountTotal()
    {
        return model.getDiscountTotal();
    }


    /**
     * Returns the dispatch order detail index of this dispatch order detail.
     *
     * @return the dispatch order detail index of this dispatch order detail
     */
    @Override
    public long getDispatchOrderDetailIndex()
    {
        return model.getDispatchOrderDetailIndex();
    }


    /**
     * Returns the dispatch order index of this dispatch order detail.
     *
     * @return the dispatch order index of this dispatch order detail
     */
    @Override
    public long getDispatchOrderIndex()
    {
        return model.getDispatchOrderIndex();
    }


    /**
     * Returns the inventory type index of this dispatch order detail.
     *
     * @return the inventory type index of this dispatch order detail
     */
    @Override
    public long getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Retrieves the name of the inventory type associated with this dispatch order. The
     * inventory type name is typically used for display purposes and categorization.
     *
     * @return The name of the inventory type as a String. @AIGeneratedComment.
     */
    @Override
    public String getInventoryTypeName()
    {
        return model.getInventoryTypeName();
    }


    /**
     * Returns the is returned of this dispatch order detail.
     *
     * @return the is returned of this dispatch order detail
     */
    @Override
    public boolean getIsReturned()
    {
        return model.getIsReturned();
    }


    /**
     * Returns the item total of this dispatch order detail.
     *
     * @return the item total of this dispatch order detail
     */
    @Override
    public double getItemTotal()
    {
        return model.getItemTotal();
    }


    /**
     * Returns the primary key of this dispatch order detail.
     *
     * @return the primary key of this dispatch order detail
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quantity of this dispatch order detail.
     *
     * @return the quantity of this dispatch order detail
     */
    @Override
    public long getQuantity()
    {
        return model.getQuantity();
    }


    /**
     * Returns the serial number of this dispatch order detail.
     *
     * @return the serial number of this dispatch order detail
     */
    @Override
    public String getSerialNumber()
    {
        return model.getSerialNumber();
    }


    /**
     * Returns the tax exclusive amount of this dispatch order detail.
     *
     * @return the tax exclusive amount of this dispatch order detail
     */
    @Override
    public double getTaxExclusiveAmount()
    {
        return model.getTaxExclusiveAmount();
    }


    /**
     * Returns the tax percent of this dispatch order detail.
     *
     * @return the tax percent of this dispatch order detail
     */
    @Override
    public double getTaxPercent()
    {
        return model.getTaxPercent();
    }


    /**
     * Returns the tax total of this dispatch order detail.
     *
     * @return the tax total of this dispatch order detail
     */
    @Override
    public double getTaxTotal()
    {
        return model.getTaxTotal();
    }


    /**
     * Returns the tax type index of this dispatch order detail.
     *
     * @return the tax type index of this dispatch order detail
     */
    @Override
    public long getTaxTypeIndex()
    {
        return model.getTaxTypeIndex();
    }


    /**
     * Returns <code>true</code> if this dispatch order detail is is returned.
     *
     * @return <code>true</code> if this dispatch order detail is is returned;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsReturned()
    {
        return model.isIsReturned();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this dispatch order detail.
     *
     * @param companyId the company ID of this dispatch order detail
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost of this dispatch order detail.
     *
     * @param cost the cost of this dispatch order detail
     */
    @Override
    public void setCost(double cost)
    {
        model.setCost(cost);
    }


    /**
     * Sets the device type of this dispatch order detail.
     *
     * @param deviceType the device type of this dispatch order detail
     */
    @Override
    public void setDeviceType(String deviceType)
    {
        model.setDeviceType(deviceType);
    }


    /**
     * Sets the discount flat of this dispatch order detail.
     *
     * @param discountFlat the discount flat of this dispatch order detail
     */
    @Override
    public void setDiscountFlat(double discountFlat)
    {
        model.setDiscountFlat(discountFlat);
    }


    /**
     * Sets the discount percent of this dispatch order detail.
     *
     * @param discountPercent the discount percent of this dispatch order detail
     */
    @Override
    public void setDiscountPercent(double discountPercent)
    {
        model.setDiscountPercent(discountPercent);
    }


    /**
     * Sets the discount total of this dispatch order detail.
     *
     * @param discountTotal the discount total of this dispatch order detail
     */
    @Override
    public void setDiscountTotal(double discountTotal)
    {
        model.setDiscountTotal(discountTotal);
    }


    /**
     * Sets the dispatch order detail index of this dispatch order detail.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index of this dispatch
     *            order detail
     */
    @Override
    public void setDispatchOrderDetailIndex(long dispatchOrderDetailIndex)
    {
        model.setDispatchOrderDetailIndex(dispatchOrderDetailIndex);
    }


    /**
     * Sets the dispatch order index of this dispatch order detail.
     *
     * @param dispatchOrderIndex the dispatch order index of this dispatch order detail
     */
    @Override
    public void setDispatchOrderIndex(long dispatchOrderIndex)
    {
        model.setDispatchOrderIndex(dispatchOrderIndex);
    }


    /**
     * Sets the inventory type index of this dispatch order detail.
     *
     * @param inventoryTypeIndex the inventory type index of this dispatch order detail
     */
    @Override
    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets whether this dispatch order detail is is returned.
     *
     * @param isReturned the is returned of this dispatch order detail
     */
    @Override
    public void setIsReturned(boolean isReturned)
    {
        model.setIsReturned(isReturned);
    }


    /**
     * Sets the item total of this dispatch order detail.
     *
     * @param itemTotal the item total of this dispatch order detail
     */
    @Override
    public void setItemTotal(double itemTotal)
    {
        model.setItemTotal(itemTotal);
    }


    /**
     * Sets the primary key of this dispatch order detail.
     *
     * @param primaryKey the primary key of this dispatch order detail
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quantity of this dispatch order detail.
     *
     * @param quantity the quantity of this dispatch order detail
     */
    @Override
    public void setQuantity(long quantity)
    {
        model.setQuantity(quantity);
    }


    /**
     * Sets the serial number of this dispatch order detail.
     *
     * @param serialNumber the serial number of this dispatch order detail
     */
    @Override
    public void setSerialNumber(String serialNumber)
    {
        model.setSerialNumber(serialNumber);
    }


    /**
     * Sets the tax exclusive amount of this dispatch order detail.
     *
     * @param taxExclusiveAmount the tax exclusive amount of this dispatch order detail
     */
    @Override
    public void setTaxExclusiveAmount(double taxExclusiveAmount)
    {
        model.setTaxExclusiveAmount(taxExclusiveAmount);
    }


    /**
     * Sets the tax percent of this dispatch order detail.
     *
     * @param taxPercent the tax percent of this dispatch order detail
     */
    @Override
    public void setTaxPercent(double taxPercent)
    {
        model.setTaxPercent(taxPercent);
    }


    /**
     * Sets the tax total of this dispatch order detail.
     *
     * @param taxTotal the tax total of this dispatch order detail
     */
    @Override
    public void setTaxTotal(double taxTotal)
    {
        model.setTaxTotal(taxTotal);
    }


    /**
     * Sets the tax type index of this dispatch order detail.
     *
     * @param taxTypeIndex the tax type index of this dispatch order detail
     */
    @Override
    public void setTaxTypeIndex(long taxTypeIndex)
    {
        model.setTaxTypeIndex(taxTypeIndex);
    }


    @Override
    protected DispatchOrderDetailWrapper wrap(DispatchOrderDetail dispatchOrderDetail)
    {
        return new DispatchOrderDetailWrapper(dispatchOrderDetail);
    }
}