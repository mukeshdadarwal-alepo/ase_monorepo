/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.porcessor.airtimetransfer;

import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.StockTransferPolicy;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.processor.InventoryTransferData;
import com.alepo.se.crm.inventory.processor.InventoryTransferHelper;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class FetchPolicyForTransferProcessor manages inventory transfer operation from one
 * location to another.
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirtimeTransferCharge extends RequestProcessorAbstract
{

    /**
     * Instantiates a new inventory transfer processor.
     * 
     * @throws Exception the exception
     */
    public GenerateAirtimeTransferCharge() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        double totalCharge = 0d;
        Affiliates transferFrom;
        try
        {
            double transactionValue = GetterUtil.getDouble(ctx.getStringValue("transactionValue"));
            transferFrom = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("transferFrom", "")));
            StockTransferPolicy stockTransferPolicy = StockTransferPolicyLocalServiceUtil
                    .getStockTransferPolicyWithAffiliateIndex(transferFrom.getAffiliateIndex());
            StockTransferPolicyDetail details = StockTransferPolicyDetailLocalServiceUtil
                    .getStockTransferPolicyDetailByPolicyAndInventory(stockTransferPolicy.getPolicyIndex(), 0l);
            InventoryTransferData data = new InventoryTransferData(details);
            data.count = transactionValue;
            data.total = (data.cost * data.count);
            InventoryTransferHelper.calculateTaxExclusive(InventoryTransferHelper.getTaxPercent(data), data);
            InventoryTransferHelper.calculateDiscountTotal(data);
            InventoryTransferHelper.calculateTaxTotal(InventoryTransferHelper.getTaxPercent(data), data);
            totalCharge = data.calculatedTax + data.total;
            ctx.setValue("calculatedData", data);
            ctx.setValue("chargeAmount", totalCharge);
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
        }
        return response;
    }
}