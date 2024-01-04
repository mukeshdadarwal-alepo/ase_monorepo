package com.alepo.se.crm.inventory.processor;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.common.utils.LiferayExtensionHelper;
import com.alepo.product.ase.model.DispatchOrderDetail;
import com.alepo.product.ase.model.SalesReturn;
import com.alepo.product.ase.model.SalesReturnDetail;
import com.alepo.product.ase.service.DispatchOrderDetailLocalServiceUtil;
import com.alepo.product.ase.service.SalesReturnDetailLocalServiceUtil;
import com.alepo.product.ase.service.SalesReturnLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.processor.base.RequestProcessorAbstract;
import com.liferay.counter.service.persistence.CounterUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.json.JSONArrayImpl;
import com.liferay.portal.json.JSONObjectImpl;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;


public class ReturnInventoryProcessor extends RequestProcessorAbstract
{

    public ReturnInventoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return returnInventory(ctx);
    }


    private DelegateResponse returnInventory(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        //
        try
        {
            String[] dispatchItemIndexArray = GetterUtil.getString(ctx.getValue("dispatchItemIndexArray").toString()).split(",");
            String returnRemarks = (String) ctx.getValue("returnRemarks");
            int index = 0;
            double refundAmount = 0;
            long dispatchOrderIndex = 0;
            SalesReturn salesReturn = SalesReturnLocalServiceUtil.createSalesReturn(CounterUtil.increment(SalesReturn.class.getName()));
            for (index = 0; index < dispatchItemIndexArray.length; index++)
            {
                DispatchOrderDetail dispatchOrderDetail = DispatchOrderDetailLocalServiceUtil
                        .getDispatchOrderDetail(GetterUtil.getLong(dispatchItemIndexArray[index]));
                SalesReturnDetail salesReturnDetail = SalesReturnDetailLocalServiceUtil
                        .createSalesReturnDetail(CounterUtil.increment(SalesReturnDetail.class.getName()));
                salesReturnDetail.setReturnIndex(salesReturn.getReturnIndex());
                salesReturnDetail.setDispatchOrderItemIndex(dispatchOrderDetail.getDispatchOrderDetailIndex());
                salesReturnDetail.setRemark(returnRemarks);
                salesReturnDetail.setRefund(dispatchOrderDetail.getItemTotal());
                SalesReturnDetailLocalServiceUtil.addSalesReturnDetail(salesReturnDetail);
                updateDispathDetails(dispatchOrderDetail);
                refundAmount += dispatchOrderDetail.getItemTotal();
                dispatchOrderIndex = dispatchOrderDetail.getDispatchOrderIndex();
            }
            salesReturn.setDispatchOrderIndex(dispatchOrderIndex);
            salesReturn.setRefundTotal(refundAmount);
            salesReturn.setDateOfReturn(ctx.getDateStamp());
            salesReturn.setPerformedBy(LiferayExtensionHelper.getLoggedInUserId());
            salesReturn = SalesReturnLocalServiceUtil.addSalesReturn(salesReturn);
            String downloadFilePath = setParametersForPdfGeneration(ctx, salesReturn);
            ctx.setValue("downloadFilePath", downloadFilePath);
            ctx.setValue("DispatchOrderIndex", dispatchOrderIndex);
            delegateResponse.setValue("downloadFilePath", downloadFilePath);
            if (refundAmount != 0)
            {
                JSONArray paymethodArray = new JSONArrayImpl();
                JSONObject paymentMethod = new JSONObjectImpl();
                paymentMethod.put("PaymentMethod", "0");
                paymentMethod.put("Amount", String.valueOf(refundAmount));
                paymethodArray.put(paymentMethod);
                ctx.setValue("paymentMethod", paymethodArray.toString());
            }
            logger_.debug("Request for inventory return for " + index + " item processed successfully.");
            ctx.setValue("transactionType", "Debit");
            ctx.setValue("operationComment",
                    " This debit payment is done against sale return with dispatch order index : " + dispatchOrderIndex + " for " + index + " items");
            logger_.debug("Request for inventory return for " + index + " item processed successfully.");
        }
        catch (SystemException | PortalException e)
        {
            delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_PROCESS_SALES_RETURN, e.getMessage());
        }
        catch (Exception e)
        {
            delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_FAILED_TO_PROCESS_SALES_RETURN, e.getMessage());
        }
        return delegateResponse;
    }


    private String setParametersForPdfGeneration(DelegateContext ctx, SalesReturn salesReturn)
    {
        String globalFilePath = ConfUtil.getInstance().getKeyValue("Misc", "GlobalFileBasePath", "Message.properties");
        String outputFilePath = globalFilePath + File.separator + "salereturn" + File.separator;
        String templateFileName = globalFilePath + File.separator + "salereturn.rptdesign";
        String fileName = getReturnOrderPath(salesReturn.getDateOfReturn(), salesReturn.getReturnIndex());
        ctx.setValue("design-file", templateFileName);
        ctx.setValue("outputfilePath", outputFilePath);
        ctx.setValue("outputfileName", fileName);
        ctx.setValue("index", salesReturn.getReturnIndex());
        return outputFilePath + File.separator + fileName;
    }


    private void updateDispathDetails(DispatchOrderDetail dispatchOrderDetail) throws SystemException
    {
        dispatchOrderDetail.setIsReturned(true);
        DispatchOrderDetailLocalServiceUtil.updateDispatchOrderDetail(dispatchOrderDetail);
    }


    private String getReturnOrderPath(Date returnDate, long returnIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(returnDate);
        return "salereturn_" + date + "_" + returnIndex + ".pdf";
    }
}
