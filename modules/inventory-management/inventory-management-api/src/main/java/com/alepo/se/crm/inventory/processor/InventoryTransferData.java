package com.alepo.se.crm.inventory.processor;

import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;


public class InventoryTransferData
{

    public long taxTypeIndex;
    public int discountType;
    public double discount;
    public double calculatedDiscount;
    public double calculatedTax;
    public double tax;
    public double taxExclusiveAmount;
    public long inventoryTypeIndex;
    public double cost;
    public double count;
    public boolean isInclusive;
    public double total;
    public double totalWaiverAmount;


    public InventoryTransferData()
    {
    }


    @Override
    public String toString()
    {
        return "InventoryTransferData [taxTypeIndex=" + taxTypeIndex + ", discountType=" + discountType + ", discount=" + discount
                + ", calculatedDiscount=" + calculatedDiscount + ", calculatedTax=" + calculatedTax + ", tax=" + tax + ", taxExclusiveAmount="
                + taxExclusiveAmount + ", inventoryTypeIndex=" + inventoryTypeIndex + ", cost=" + cost + ", count=" + count + ", isInclusive="
                + isInclusive + ", total=" + total + ", totalWaiverAmount=" + totalWaiverAmount + "]";
    }


    public InventoryTransferData(StockTransferPolicyDetail details)
    {
        this.cost = details.getCost();
        this.count = 0;
        this.discount = details.getDiscount();
        this.discountType = details.getDiscountType();
        this.taxTypeIndex = details.getTaxTypeIndex();
        this.inventoryTypeIndex = details.getInventoryTypeIndex();
        this.cost = details.getCost();
        this.totalWaiverAmount = 0d;
    }
}
