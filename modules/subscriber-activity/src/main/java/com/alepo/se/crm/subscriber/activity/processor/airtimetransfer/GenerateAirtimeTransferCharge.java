package com.alepo.se.crm.subscriber.activity.processor.airtimetransfer;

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
 * The GenerateAirtimeTransferCharge class handles the generation of charges for airtime
 * transfers.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * processing airtime transfer charge requests. It encapsulates the logic for determining
 * the charge amount, validating the transfer, and applying the charge to the user's
 * account.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAirtimeTransferCharge extends RequestProcessorAbstract
{

    /**
     * Constructor for GenerateAirtimeTransferCharge. It initializes the necessary
     * components and configurations required to process airtime transfer charge requests.
     * The constructor may throw an exception if there is an issue with initialization.
     *
     * @throws Exception if initialization fails due to configuration errors or other
     *             issues.
     *
     * @AIGeneratedComment.
     */
    public GenerateAirtimeTransferCharge() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns the appropriate response. This method
     * acts as a delegate for handling the specific logic required to process the request
     * within the given context.
     *
     * @param ctx The DelegateContext encapsulating the request details and any additional
     *            information required for processing.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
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