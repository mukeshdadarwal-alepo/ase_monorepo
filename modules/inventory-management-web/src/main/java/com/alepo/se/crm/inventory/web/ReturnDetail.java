package com.alepo.se.crm.inventory.web;

import java.io.Serializable;

import com.alepo.product.ase.model.DispatchOrderDetail;
import com.alepo.product.ase.model.InventoryType;
import com.alepo.product.ase.model.SalesReturnDetail;


public class ReturnDetail implements Serializable
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private DispatchOrderDetail dispatchOrderDetail;
    private InventoryType inventoryType;
    private SalesReturnDetail salesReturnDetail;


    public SalesReturnDetail getSalesReturnDetail()
    {
        return salesReturnDetail;
    }


    public void setSalesReturnDetail(SalesReturnDetail salesReturnDetail)
    {
        this.salesReturnDetail = salesReturnDetail;
    }


    public ReturnDetail(DispatchOrderDetail dispatchOrderDetail, InventoryType inventoryType)
    {
        this.dispatchOrderDetail = dispatchOrderDetail;
        this.inventoryType = inventoryType;
    }


    public ReturnDetail(DispatchOrderDetail dispatchOrderDetail, InventoryType inventoryType, SalesReturnDetail salesReturnDetail)
    {
        this.dispatchOrderDetail = dispatchOrderDetail;
        this.inventoryType = inventoryType;
        this.salesReturnDetail = salesReturnDetail;
    }


    public DispatchOrderDetail getDispatchOrderDetail()
    {
        return dispatchOrderDetail;
    }


    public void setDispatchOrderDetail(DispatchOrderDetail dispatchOrderDetail)
    {
        this.dispatchOrderDetail = dispatchOrderDetail;
    }


    public InventoryType getInventoryType()
    {
        return inventoryType;
    }


    public void setInventoryType(InventoryType inventoryType)
    {
        this.inventoryType = inventoryType;
    }
}
