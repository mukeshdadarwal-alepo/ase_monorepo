package com.alepo.se.crm.inventory.processor;

import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;


/**
 * The InventoryTransferData class represents the data structure for transferring
 * inventory items according to a specific set of stock transfer policies.
 *
 * This class encapsulates all the necessary details required for performing inventory
 * transfers, such as quantities, source and destination locations, and the applicable
 * transfer policies.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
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


    /**
     * Default constructor for the InventoryTransferData class. This constructor
     * initializes a new instance of InventoryTransferData with default values. It is
     * typically used when the details of the stock transfer policy are set separately.
     *
     * @AIGeneratedComment.
     */
    public InventoryTransferData()
    {
    }


    /**
     * Provides the string representation of the InventoryTransferData object. This method
     * overrides the default toString method to provide a detailed string that represents
     * the state of the InventoryTransferData object, including its relevant attributes.
     *
     * @return A string representation of the InventoryTransferData instance.
     *
     * @AIGeneratedComment.
     */
    @Override
    public String toString()
    {
        return "InventoryTransferData [taxTypeIndex=" + taxTypeIndex + ", discountType=" + discountType + ", discount=" + discount
                + ", calculatedDiscount=" + calculatedDiscount + ", calculatedTax=" + calculatedTax + ", tax=" + tax + ", taxExclusiveAmount="
                + taxExclusiveAmount + ", inventoryTypeIndex=" + inventoryTypeIndex + ", cost=" + cost + ", count=" + count + ", isInclusive="
                + isInclusive + ", total=" + total + ", totalWaiverAmount=" + totalWaiverAmount + "]";
    }


    /**
     * Constructs an InventoryTransferData object with the specified stock transfer policy
     * details. This constructor is used to create an instance of InventoryTransferData
     * with predefined policy details which include rules and conditions for stock
     * transfer between inventories.
     *
     * @param details The stock transfer policy details to be associated with this
     *            inventory transfer data.
     *
     * @AIGeneratedComment.
     */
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