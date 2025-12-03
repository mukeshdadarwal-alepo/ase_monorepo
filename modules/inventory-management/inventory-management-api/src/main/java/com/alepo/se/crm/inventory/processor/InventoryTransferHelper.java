package com.alepo.se.crm.inventory.processor;

import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * Serves as a utility class providing methods to handle various calculations related to
 * inventory transfers. This includes calculating taxes, discounts, and total costs
 * associated with transferring inventory items. The class methods expect
 * InventoryTransferData objects as input and manipulate them according to business logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InventoryTransferHelper
{

    /**
     * Calculates the total discount amount for the inventory transfer. This method
     * determines the discount based on the items in the InventoryTransferData and updates
     * it with the total discount value. The calculation is based on the discount rules
     * applicable to the inventory items or categories.
     *
     * @param data The InventoryTransferData object to be updated with the total discount
     *            amount.
     *
     * @AIGeneratedComment.
     */
    public static void calculateDiscountTotal(InventoryTransferData data)
    {
        if (data.taxExclusiveAmount <= 0)
        {
            data.calculatedDiscount = 0;
        }
        else if (data.discountType == 0)
        {
            data.calculatedDiscount = data.discount;
        }
        else
        {
            data.calculatedDiscount = ((data.taxExclusiveAmount * data.discount) / 100);
        }
        data.total = (data.taxExclusiveAmount) - data.calculatedDiscount;
        if (data.total < 0)
        {
            data.total = 0;
        }
    }


    /**
     * Computes the total cost including tax for the inventory transfer data. This method
     * applies the provided taxPercent to the pre-tax total cost of the items, and then
     * adds it to obtain the final total cost. The InventoryTransferData object is updated
     * with the new total cost including tax.
     *
     * @param taxPercent The tax percentage to be applied to the inventory transfer.
     * @param data The InventoryTransferData object that will be updated with the total
     *            cost including tax.
     *
     * @AIGeneratedComment.
     */
    public static void calculateTaxTotal(double taxPercent, InventoryTransferData data)
    {
        data.calculatedTax = ((data.total * taxPercent) / 100);;
        data.tax = taxPercent;
    }


    /**
     * Calculates the tax amount for the inventory transfer data, excluding the tax from
     * the total cost. The tax amount is computed by applying the taxPercent to the net
     * cost of the items being transferred. This method updates the InventoryTransferData
     * object with the calculated tax.
     *
     * @param taxPercent The tax percentage to be applied to the inventory transfer.
     * @param data The InventoryTransferData object that will be updated with the
     *            calculated tax amount.
     *
     * @AIGeneratedComment.
     */
    public static void calculateTaxExclusive(double taxPercent, InventoryTransferData data)
    {
        if (data.isInclusive)
        {
            data.taxExclusiveAmount = data.total / (1 + (taxPercent / 100));
        }
        else
        {
            data.taxExclusiveAmount = data.total;
        }
    }


    /**
     * Retrieves the applicable tax percentage for the inventory transfer data provided.
     * This method looks up the tax percentage based on the inventory item's category or
     * other attributes. It may throw exceptions if the data is invalid or if there is an
     * issue accessing the necessary system resources.
     *
     * @param data The InventoryTransferData object containing details about the inventory
     *            transfer.
     * @return The tax percentage to be applied.
     * @throws PortalException If there are portal-specific errors during the retrieval
     *             process.
     * @throws SystemException If there are system-level errors encountered during the
     *             operation.
     *
     * @AIGeneratedComment.
     */
    public static double getTaxPercent(InventoryTransferData data) throws PortalException, SystemException
    {
        TaxTypes taxType = null;
        long taxtypeIndex = data.taxTypeIndex;
        boolean isState1 = true, isState2 = true, isState3 = true;
        double taxRate = 0d;
        if (taxtypeIndex == 0)
        {
            return taxRate;
        }
        taxType = TaxTypesLocalServiceUtil.getTaxTypes(taxtypeIndex);
        if (taxType == null)
        {
            return taxRate;
        }
        if (LiferayExtensionHelper.getLoggedInAffiliateIndex() > 0)
        {
            String stateAff = AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getState();
            if (!taxType.getState().equals(stateAff))
            {
                isState1 = taxType.isTaxOneApplyState() ? false : true;
                isState2 = taxType.isTaxTwoApplyState() ? false : true;
                isState3 = taxType.isTaxThreeApplyState() ? false : true;
            }
        }
        if (isState1)
        {
            taxRate += Double.valueOf(taxType.getTaxOneRate());
        }
        if (isState2)
        {
            taxRate += Double.valueOf(taxType.getTaxTwoRate());
        }
        if (isState3)
        {
            taxRate += Double.valueOf(taxType.getTaxThreeRate());
        }
        data.isInclusive = taxType.getInclusive();
        return taxRate;
    }
}