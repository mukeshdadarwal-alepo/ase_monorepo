/*
 * Alepo Copyright
 */
package com.alepo.se.crm.inventory.processor;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.StockTransferNoteDetail;
import com.alepo.product.ase.model.StockTransferNotes;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.StockTransferNoteDetailLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.product.ase.service.persistence.StockTransferNoteDetailUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.processor.base.RequestProcessor;
import com.alepo.se.crm.inventory.processor.base.ResellerErrorCode;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;


/**
 * The class CalculateChargesForTransferProcessor manages inventory transfer operation
 * from one location to another.
 */
public class CalculateChargesForTransferProcessor extends RequestProcessor
{

    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));


    /**
     * Instantiates a new CalculateChargesForTransferProcessor.
     * 
     * @throws Exception the exception
     */
    public CalculateChargesForTransferProcessor() throws Exception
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
        response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        long noteIndex = 0l;
        Affiliates affilites = null;
        double totalCharge = 0d, total;
        if (ctx.containsKey("transferCharge") && ctx.containsKey("transferTo"))
        {
            try
            {
                noteIndex = CounterLocalServiceUtil.increment(StockTransferNotes.class.getName());
                ctx.setValue("noteIndex", noteIndex);
                ctx.setValue("subscriberId", ctx.getStringValue("transferTo"));
                if (PropsUtil.get("ServiceProviderName").equalsIgnoreCase(ctx.getStringValue("transferTo")))
                {
                    logger_.info("skipping charges for Transfer to : warehouse" + ctx.getStringValue("transferTo"));
                    response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
                    return response;
                }
                else
                {
                    affilites = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("transferTo"));
                    if (affilites == null)
                    {
                        response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATEID_NOT_AVAILABLE);
                        return response;
                    }
                }
                Map<Long, InventoryTransferData> transferCharge = (Map<Long, InventoryTransferData>) ctx.getValue("transferCharge");
                for (Entry<Long, InventoryTransferData> entry : transferCharge.entrySet())
                {
                    InventoryTransferData data = entry.getValue();
                    data.total = (data.cost * data.count);
                    InventoryTransferHelper.calculateTaxExclusive(InventoryTransferHelper.getTaxPercent(data), data);
                    InventoryTransferHelper.calculateDiscountTotal(data);
                    InventoryTransferHelper.calculateTaxTotal(InventoryTransferHelper.getTaxPercent(data), data);
                    total = data.calculatedTax + data.total;
                    totalCharge += total;
                    StockTransferNoteDetail noteDetail = StockTransferNoteDetailUtil
                            .create(CounterLocalServiceUtil.increment(StockTransferNoteDetail.class.getName()));
                    noteDetail.setCost(GetterUtil.getDouble(df.format(data.cost), 0));
                    noteDetail.setDiscount(GetterUtil.getDouble(df.format(data.discount), 0));
                    noteDetail.setDiscountType(data.discountType);
                    noteDetail.setQuantity((long) data.count);
                    noteDetail.setCalculatedDiscount(GetterUtil.getDouble(df.format(data.calculatedDiscount), 0));
                    noteDetail.setTax(GetterUtil.getDouble(df.format(data.tax), 0));
                    noteDetail.setCalculatedTax(GetterUtil.getDouble(df.format(data.calculatedTax), 0));
                    noteDetail.setTotal(GetterUtil.getDouble(df.format(total), 0));
                    noteDetail.setNoteIndex(noteIndex);
                    noteDetail.setTaxExclusiveAmount(GetterUtil.getDouble(df.format(data.taxExclusiveAmount)));
                    noteDetail.setInventoryTypeIndex(data.inventoryTypeIndex);
                    logger_.debug("noteDetail" + noteDetail);
                    logger_.debug("totalCharge" + totalCharge);
                    StockTransferNoteDetailLocalServiceUtil.addStockTransferNoteDetail(noteDetail);
                }
                ctx.setValue("chargeAmount", totalCharge);
            }
            catch (Exception e)
            {
                logger_.info(e.getMessage());
                response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
            }
        }
        return response;
    }
}