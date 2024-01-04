package com.alepo.se.crm.inventory.processor;

import com.alepo.product.ase.common.utils.LiferayExtensionHelper;
import com.alepo.product.ase.model.DiscountPolicies;
import com.alepo.product.ase.model.SalesOrderDetail;
import com.alepo.product.ase.model.TaxTypes;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.InventoryTypeConfigLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


public class InventorySalesHelper
{

    public static double calculateDiscountTotal(SalesOrderDetail salesOrderDetail, double totalAmount)
    {
        double discountTotal = 0;
        if (totalAmount > 0)
        {
            discountTotal = ((totalAmount * salesOrderDetail.getDiscountPercent()) / 100);
            discountTotal += salesOrderDetail.getDiscountFlat();
        }
        return discountTotal > totalAmount ? totalAmount : discountTotal;
    }


    public static double getDiscountPercent(Long inventoryTypeIndex, Double cost)
    {
        DiscountPolicies discountPolicy = InventoryTypeConfigLocalServiceUtil.getDiscountPolicyByInventoryTypeIndex(inventoryTypeIndex);
        if (discountPolicy != null && cost > 0)
        {
            return discountPolicy.getPercentDiscount();
        }
        return 0;
    }


    public static double getFlatDiscount(Long inventoryTypeIndex, Double cost)
    {
        DiscountPolicies discountPolicy = InventoryTypeConfigLocalServiceUtil.getDiscountPolicyByInventoryTypeIndex(inventoryTypeIndex);
        double discount = 0;
        if (discountPolicy != null && cost > 0)
        {
            discount = Double.valueOf(discountPolicy.getFixedDiscount());
        }
        return discount > cost ? cost : discount;
    }


    public static double calculateTaxExcusiveTotal(double taxPercent, Double cost, Long quantity, Long inventoryTypeIndex)
            throws PortalException, SystemException
    {
        double totalAmount = cost * quantity;
        if (isInclusive(inventoryTypeIndex))
        {
            totalAmount = totalAmount / (1 + (taxPercent / 100));
        }
        return totalAmount > 0 ? totalAmount : 0d ;
    }


    public static double calculateTaxTotal(double taxPercent, double totalAmount)
    {
        double taxTotal = ((totalAmount * taxPercent) / 100);
        return taxTotal;
    }


    /*
     * It calculates tax percentage that is applied on the products at the time of sale
     * according to the state of the affiliate
     */
    public static boolean isInclusive(Long inventoryTypeIndex) throws PortalException, SystemException
    {
        TaxTypes taxType = null;
        if (LiferayExtensionHelper.getLoggedInAffiliateIndex() > 0)
        {
            String stateAff = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getState();
            for (TaxTypes taxTypes : InventoryTypeConfigLocalServiceUtil.getStateTaxTypesByInventoryTypeIndex(inventoryTypeIndex))
            {
                if (taxTypes.getState().equals(stateAff))
                {
                    taxType = taxTypes;
                    break;
                }
            }
            if (taxType == null)
            {
                TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
                if (null != taxTypes)
                {
                    taxType = taxTypes;
                }
            }
        }
        else
        {
            TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
            if (null != taxTypes)
            {
                taxType = taxTypes;
            }
        }
        if (taxType != null)
        {
            return taxType.getInclusive();
        }
        return false;
    }


    /*
     * It calculates tax percentage that is applied on the products at the time of sale
     * according to the state of the affiliate
     */
    public static double getTaxPercent(Long inventoryTypeIndex) throws PortalException, SystemException
    {
        TaxTypes taxType = null;
        if (LiferayExtensionHelper.getLoggedInAffiliateIndex() > 0)
        {
            String stateAff = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getState();
            for (TaxTypes taxTypes : InventoryTypeConfigLocalServiceUtil.getStateTaxTypesByInventoryTypeIndex(inventoryTypeIndex))
            {
                if (taxTypes.getState().equals(stateAff))
                {
                    taxType = taxTypes;
                    break;
                }
            }
            if (taxType == null)
            {
                TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
                if (null != taxTypes)
                {
                    taxType = taxTypes;
                }
            }
        }
        else
        {
            TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
            if (null != taxTypes)
            {
                taxType = taxTypes;
            }
        }
        if (taxType != null)
        {
            return Double.valueOf(taxType.getTaxOneRate()) + Double.valueOf(taxType.getTaxTwoRate()) + Double.valueOf(taxType.getTaxThreeRate());
        }
        return 0;
    }
    
    /*
     * It calculates tax percentage that is applied on the products at the time of sale
     * according to the state of the affiliate
     */
    public static long getTaxType(Long inventoryTypeIndex) throws PortalException, SystemException
    {
        TaxTypes taxType = null;
        if (LiferayExtensionHelper.getLoggedInAffiliateIndex() > 0)
        {
            String stateAff = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getState();
            for (TaxTypes taxTypes : InventoryTypeConfigLocalServiceUtil.getStateTaxTypesByInventoryTypeIndex(inventoryTypeIndex))
            {
                if (taxTypes.getState().equals(stateAff))
                {
                    taxType = taxTypes;
                    break;
                }
            }
            if (taxType == null)
            {
                TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
                if (null != taxTypes)
                {
                    taxType = taxTypes;
                }
            }
        }
        else
        {
            TaxTypes taxTypes = InventoryTypeConfigLocalServiceUtil.getTaxTypesByInventoryTypeIndex(inventoryTypeIndex);
            if (null != taxTypes)
            {
                taxType = taxTypes;
            }
        }
        if (taxType != null)
        {
            return taxType.getTaxTypeIndex();
        }
        return 0;
    }
}
