package com.alepo.se.crm.inventory.processor;

import com.alepo.se.crm.pc.model.TaxTypes;
import com.alepo.se.crm.pc.service.TaxTypesLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


public class InventoryTransferHelper
{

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


    public static void calculateTaxTotal(double taxPercent, InventoryTransferData data)
    {
        data.calculatedTax = ((data.total * taxPercent) / 100);;
        data.tax = taxPercent;
    }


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


    /*
     * It calculates tax percentage that is applied on the products at the time of sale
     * according to the state of the affiliate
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
