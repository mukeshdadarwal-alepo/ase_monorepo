package com.alepo.se.crm.inventory.processor;

import com.alepo.se.crm.inventory.model.SalesOrderDetail;
import com.alepo.se.crm.inventory.service.InventoryTypeConfigLocalServiceUtil;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The InventorySalesHelper class provides utility methods for calculating taxes and
 * discounts on inventory items. This class includes methods for determining tax rates,
 * discount rates, and calculating totals with or without taxes and discounts applied. It
 * is designed to assist with financial operations related to inventory sales
 * transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InventorySalesHelper
{

    /**
     * Calculates the total discount amount for a sales order detail and total amount.
     * This method takes into account various discount parameters within the sales order
     * detail to compute the total discount.
     *
     * @param salesOrderDetail The sales order detail containing discount information.
     * @param totalAmount The total amount of the order before discount.
     * @return The total discount amount.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates the discount percentage for a given inventory type index and cost. This
     * method looks up the applicable discount rate and applies it to the cost to
     * determine the percentage discount.
     *
     * @param inventoryTypeIndex The index of the inventory type for which the discount
     *            percentage is to be calculated.
     * @param cost The cost of the item before discount.
     * @return The discount percentage for the given inventory type index and cost.
     *
     * @AIGeneratedComment.
     */
    public static double getDiscountPercent(Long inventoryTypeIndex, Double cost)
    {
        DiscountPolicies discountPolicy = InventoryTypeConfigLocalServiceUtil.getDiscountPolicyByInventoryTypeIndex(inventoryTypeIndex);
        if (discountPolicy != null && cost > 0)
        {
            return discountPolicy.getPercentDiscount();
        }
        return 0;
    }


    /**
     * Retrieves the flat discount amount for a given inventory type index and cost. This
     * method looks up a predefined discount value based on the inventory type index and
     * applies it to the cost.
     *
     * @param inventoryTypeIndex The index of the inventory type for which the discount is
     *            to be retrieved.
     * @param cost The cost of the item before discount.
     * @return The flat discount amount to be applied.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates the total amount excluding tax, based on the tax percentage, cost per
     * item, quantity, and inventory type index. This method is typically used to
     * determine the pre-tax total when the tax is not included in the displayed cost of
     * items.
     *
     * @param taxPercent The tax rate to be applied, as a percentage.
     * @param cost The cost per individual item.
     * @param quantity The number of items being purchased.
     * @param inventoryTypeIndex The index of the inventory type, which may affect the tax
     *            calculation.
     * @return The total amount excluding tax.
     *
     * @AIGeneratedComment.
     */
    public static double calculateTaxExcusiveTotal(double taxPercent, Double cost, Long quantity, Long inventoryTypeIndex)
            throws PortalException, SystemException
    {
        double totalAmount = cost * quantity;
        if (isInclusive(inventoryTypeIndex))
        {
            totalAmount = totalAmount / (1 + (taxPercent / 100));
        }
        return totalAmount > 0 ? totalAmount : 0d;
    }


    /**
     * Calculates the total tax amount based on the tax percentage and the total amount of
     * an item or service. This method multiplies the tax percentage by the total amount
     * to find the total tax charge.
     *
     * @param taxPercent The tax rate to be applied, as a percentage.
     * @param totalAmount The total amount on which the tax is to be calculated.
     * @return The calculated total tax amount.
     *
     * @AIGeneratedComment.
     */
    public static double calculateTaxTotal(double taxPercent, double totalAmount)
    {
        double taxTotal = ((totalAmount * taxPercent) / 100);
        return taxTotal;
    }


    /**
     * Determines whether the tax for a given inventory type index is inclusive or
     * exclusive. The method checks a configuration or database to ascertain the tax
     * inclusivity status based on the inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type to check for tax
     *            inclusivity.
     * @return true if the tax is inclusive, false otherwise.
     * @throws PortalException If there is a failure in the portal framework during the
     *             check.
     * @throws SystemException If there is a system-level error during the inclusivity
     *             status retrieval.
     *
     * @AIGeneratedComment.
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


    /**
     * Calculates the tax percentage for a given inventory type index. This method
     * accesses a configuration or database to find the applicable tax rate based on the
     * inventory type index.
     *
     * @param inventoryTypeIndex The index of the inventory type for which the tax
     *            percentage is to be calculated.
     * @return The tax percentage for the given inventory type index.
     * @throws PortalException If there is a failure in the portal framework during the
     *             calculation.
     * @throws SystemException If there is a system-level error during the tax percentage
     *             retrieval.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the tax type identifier associated with a given inventory type index. The
     * method looks up the tax type in a predefined configuration or database based on the
     * inventory type index provided.
     *
     * @param inventoryTypeIndex The index of the inventory type for which the tax type is
     *            to be retrieved.
     * @return The tax type identifier corresponding to the inventory type index.
     * @throws PortalException If there is a failure in the portal framework during the
     *             lookup.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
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