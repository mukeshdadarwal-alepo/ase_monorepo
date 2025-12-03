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
 * This class is a wrapper for {@link StockTransferNoteDetail}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see StockTransferNoteDetail
 * @generated
 */
public class StockTransferNoteDetailWrapper extends BaseModelWrapper<StockTransferNoteDetail>
        implements
            ModelWrapper<StockTransferNoteDetail>,
            StockTransferNoteDetail
{

    public StockTransferNoteDetailWrapper(StockTransferNoteDetail stockTransferNoteDetail)
    {
        super(stockTransferNoteDetail);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("stockTransferNoteDetailIndex", getStockTransferNoteDetailIndex());
        attributes.put("noteIndex", getNoteIndex());
        attributes.put("inventoryTypeIndex", getInventoryTypeIndex());
        attributes.put("quantity", getQuantity());
        attributes.put("cost", getCost());
        attributes.put("tax", getTax());
        attributes.put("calculatedTax", getCalculatedTax());
        attributes.put("discount", getDiscount());
        attributes.put("calculatedDiscount", getCalculatedDiscount());
        attributes.put("taxExclusiveAmount", getTaxExclusiveAmount());
        attributes.put("discountType", getDiscountType());
        attributes.put("total", getTotal());
        attributes.put("totalWaiverAmount", getTotalWaiverAmount());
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
        Long stockTransferNoteDetailIndex = (Long) attributes.get("stockTransferNoteDetailIndex");
        if (stockTransferNoteDetailIndex != null)
        {
            setStockTransferNoteDetailIndex(stockTransferNoteDetailIndex);
        }
        Long noteIndex = (Long) attributes.get("noteIndex");
        if (noteIndex != null)
        {
            setNoteIndex(noteIndex);
        }
        Long inventoryTypeIndex = (Long) attributes.get("inventoryTypeIndex");
        if (inventoryTypeIndex != null)
        {
            setInventoryTypeIndex(inventoryTypeIndex);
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
        Double tax = (Double) attributes.get("tax");
        if (tax != null)
        {
            setTax(tax);
        }
        Double calculatedTax = (Double) attributes.get("calculatedTax");
        if (calculatedTax != null)
        {
            setCalculatedTax(calculatedTax);
        }
        Double discount = (Double) attributes.get("discount");
        if (discount != null)
        {
            setDiscount(discount);
        }
        Double calculatedDiscount = (Double) attributes.get("calculatedDiscount");
        if (calculatedDiscount != null)
        {
            setCalculatedDiscount(calculatedDiscount);
        }
        Double taxExclusiveAmount = (Double) attributes.get("taxExclusiveAmount");
        if (taxExclusiveAmount != null)
        {
            setTaxExclusiveAmount(taxExclusiveAmount);
        }
        Integer discountType = (Integer) attributes.get("discountType");
        if (discountType != null)
        {
            setDiscountType(discountType);
        }
        Double total = (Double) attributes.get("total");
        if (total != null)
        {
            setTotal(total);
        }
        Double totalWaiverAmount = (Double) attributes.get("totalWaiverAmount");
        if (totalWaiverAmount != null)
        {
            setTotalWaiverAmount(totalWaiverAmount);
        }
        Long taxTypeIndex = (Long) attributes.get("taxTypeIndex");
        if (taxTypeIndex != null)
        {
            setTaxTypeIndex(taxTypeIndex);
        }
    }


    /**
     * Returns the calculated discount of this stock transfer note detail.
     *
     * @return the calculated discount of this stock transfer note detail
     */
    @Override
    public double getCalculatedDiscount()
    {
        return model.getCalculatedDiscount();
    }


    /**
     * Returns the calculated tax of this stock transfer note detail.
     *
     * @return the calculated tax of this stock transfer note detail
     */
    @Override
    public double getCalculatedTax()
    {
        return model.getCalculatedTax();
    }


    /**
     * Returns the company ID of this stock transfer note detail.
     *
     * @return the company ID of this stock transfer note detail
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the cost of this stock transfer note detail.
     *
     * @return the cost of this stock transfer note detail
     */
    @Override
    public double getCost()
    {
        return model.getCost();
    }


    /**
     * Returns the discount of this stock transfer note detail.
     *
     * @return the discount of this stock transfer note detail
     */
    @Override
    public double getDiscount()
    {
        return model.getDiscount();
    }


    /**
     * Returns the discount type of this stock transfer note detail.
     *
     * @return the discount type of this stock transfer note detail
     */
    @Override
    public int getDiscountType()
    {
        return model.getDiscountType();
    }


    /**
     * Returns the inventory type index of this stock transfer note detail.
     *
     * @return the inventory type index of this stock transfer note detail
     */
    @Override
    public long getInventoryTypeIndex()
    {
        return model.getInventoryTypeIndex();
    }


    /**
     * Returns the note index of this stock transfer note detail.
     *
     * @return the note index of this stock transfer note detail
     */
    @Override
    public long getNoteIndex()
    {
        return model.getNoteIndex();
    }


    /**
     * Returns the primary key of this stock transfer note detail.
     *
     * @return the primary key of this stock transfer note detail
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the quantity of this stock transfer note detail.
     *
     * @return the quantity of this stock transfer note detail
     */
    @Override
    public long getQuantity()
    {
        return model.getQuantity();
    }


    /**
     * Returns the stock transfer note detail index of this stock transfer note detail.
     *
     * @return the stock transfer note detail index of this stock transfer note detail
     */
    @Override
    public long getStockTransferNoteDetailIndex()
    {
        return model.getStockTransferNoteDetailIndex();
    }


    /**
     * Returns the tax of this stock transfer note detail.
     *
     * @return the tax of this stock transfer note detail
     */
    @Override
    public double getTax()
    {
        return model.getTax();
    }


    /**
     * Returns the tax exclusive amount of this stock transfer note detail.
     *
     * @return the tax exclusive amount of this stock transfer note detail
     */
    @Override
    public double getTaxExclusiveAmount()
    {
        return model.getTaxExclusiveAmount();
    }


    /**
     * Returns the tax type index of this stock transfer note detail.
     *
     * @return the tax type index of this stock transfer note detail
     */
    @Override
    public long getTaxTypeIndex()
    {
        return model.getTaxTypeIndex();
    }


    /**
     * Returns the total of this stock transfer note detail.
     *
     * @return the total of this stock transfer note detail
     */
    @Override
    public double getTotal()
    {
        return model.getTotal();
    }


    /**
     * Returns the total waiver amount of this stock transfer note detail.
     *
     * @return the total waiver amount of this stock transfer note detail
     */
    @Override
    public double getTotalWaiverAmount()
    {
        return model.getTotalWaiverAmount();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the calculated discount of this stock transfer note detail.
     *
     * @param calculatedDiscount the calculated discount of this stock transfer note
     *            detail
     */
    @Override
    public void setCalculatedDiscount(double calculatedDiscount)
    {
        model.setCalculatedDiscount(calculatedDiscount);
    }


    /**
     * Sets the calculated tax of this stock transfer note detail.
     *
     * @param calculatedTax the calculated tax of this stock transfer note detail
     */
    @Override
    public void setCalculatedTax(double calculatedTax)
    {
        model.setCalculatedTax(calculatedTax);
    }


    /**
     * Sets the company ID of this stock transfer note detail.
     *
     * @param companyId the company ID of this stock transfer note detail
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the cost of this stock transfer note detail.
     *
     * @param cost the cost of this stock transfer note detail
     */
    @Override
    public void setCost(double cost)
    {
        model.setCost(cost);
    }


    /**
     * Sets the discount of this stock transfer note detail.
     *
     * @param discount the discount of this stock transfer note detail
     */
    @Override
    public void setDiscount(double discount)
    {
        model.setDiscount(discount);
    }


    /**
     * Sets the discount type of this stock transfer note detail.
     *
     * @param discountType the discount type of this stock transfer note detail
     */
    @Override
    public void setDiscountType(int discountType)
    {
        model.setDiscountType(discountType);
    }


    /**
     * Sets the inventory type index of this stock transfer note detail.
     *
     * @param inventoryTypeIndex the inventory type index of this stock transfer note
     *            detail
     */
    @Override
    public void setInventoryTypeIndex(long inventoryTypeIndex)
    {
        model.setInventoryTypeIndex(inventoryTypeIndex);
    }


    /**
     * Sets the note index of this stock transfer note detail.
     *
     * @param noteIndex the note index of this stock transfer note detail
     */
    @Override
    public void setNoteIndex(long noteIndex)
    {
        model.setNoteIndex(noteIndex);
    }


    /**
     * Sets the primary key of this stock transfer note detail.
     *
     * @param primaryKey the primary key of this stock transfer note detail
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the quantity of this stock transfer note detail.
     *
     * @param quantity the quantity of this stock transfer note detail
     */
    @Override
    public void setQuantity(long quantity)
    {
        model.setQuantity(quantity);
    }


    /**
     * Sets the stock transfer note detail index of this stock transfer note detail.
     *
     * @param stockTransferNoteDetailIndex the stock transfer note detail index of this
     *            stock transfer note detail
     */
    @Override
    public void setStockTransferNoteDetailIndex(long stockTransferNoteDetailIndex)
    {
        model.setStockTransferNoteDetailIndex(stockTransferNoteDetailIndex);
    }


    /**
     * Sets the tax of this stock transfer note detail.
     *
     * @param tax the tax of this stock transfer note detail
     */
    @Override
    public void setTax(double tax)
    {
        model.setTax(tax);
    }


    /**
     * Sets the tax exclusive amount of this stock transfer note detail.
     *
     * @param taxExclusiveAmount the tax exclusive amount of this stock transfer note
     *            detail
     */
    @Override
    public void setTaxExclusiveAmount(double taxExclusiveAmount)
    {
        model.setTaxExclusiveAmount(taxExclusiveAmount);
    }


    /**
     * Sets the tax type index of this stock transfer note detail.
     *
     * @param taxTypeIndex the tax type index of this stock transfer note detail
     */
    @Override
    public void setTaxTypeIndex(long taxTypeIndex)
    {
        model.setTaxTypeIndex(taxTypeIndex);
    }


    /**
     * Sets the total of this stock transfer note detail.
     *
     * @param total the total of this stock transfer note detail
     */
    @Override
    public void setTotal(double total)
    {
        model.setTotal(total);
    }


    /**
     * Sets the total waiver amount of this stock transfer note detail.
     *
     * @param totalWaiverAmount the total waiver amount of this stock transfer note detail
     */
    @Override
    public void setTotalWaiverAmount(double totalWaiverAmount)
    {
        model.setTotalWaiverAmount(totalWaiverAmount);
    }


    @Override
    protected StockTransferNoteDetailWrapper wrap(StockTransferNoteDetail stockTransferNoteDetail)
    {
        return new StockTransferNoteDetailWrapper(stockTransferNoteDetail);
    }
}