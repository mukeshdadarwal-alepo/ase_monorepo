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
import com.liferay.portal.kernel.util.GetterUtil;


public class RefundProcessor extends RequestProcessorAbstract
{

    public RefundProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return processRefund(ctx);
    }


    private DelegateResponse processRefund(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        //
        try
        {
            String[] dispatchItemIndexArray = GetterUtil.getString(ctx.getValue("dispatchItemIndexArray").toString()).split(",");
            String[] returnReasonsArray = GetterUtil.getString(ctx.getValue("returnReasonsArray").toString()).split(",");
            String[] returnRemarksArray = GetterUtil.getString(ctx.getValue("returnRemarksArray").toString()).split(",");
            int index = 0;
            double refundAmount = 0;
            long dispatchOrderIndex = 0;
            SalesReturn salesReturn = SalesReturnLocalServiceUtil.createSalesReturn(CounterUtil.increment(SalesReturn.class.getName()));
            for (index = 0; index < dispatchItemIndexArray.length; index++)
            {
                DispatchOrderDetail dispatchOrderDetail = DispatchOrderDetailLocalServiceUtil
                        .getDispatchOrderDetail(GetterUtil.getLong(dispatchItemIndexArray[index]));
                String returnReason = GetterUtil.getString(returnReasonsArray[index], "");
                String returnRemark = GetterUtil.getString(returnRemarksArray[index], "");
                //
                SalesReturnDetail salesReturnDetail = SalesReturnDetailLocalServiceUtil
                        .createSalesReturnDetail(CounterUtil.increment(SalesReturnDetail.class.getName()));
                salesReturnDetail.setReturnIndex(salesReturn.getReturnIndex());
                salesReturnDetail.setDispatchOrderItemIndex(dispatchOrderDetail.getDispatchOrderDetailIndex());
                salesReturnDetail.setReason(returnReason);
                salesReturnDetail.setRemark(returnRemark);
                salesReturnDetail.setRefund(dispatchOrderDetail.getItemTotal());
                SalesReturnDetailLocalServiceUtil.addSalesReturnDetail(salesReturnDetail);
                updateDispathDetails(dispatchOrderDetail);
                //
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
            delegateResponse.setValue("downloadFilePath", downloadFilePath);
            ctx.setValue("paymentMethod", "0");
            ctx.setValue("amount", String.valueOf(refundAmount));
            ctx.setValue("transactionType", "Debit");
            ctx.setValue("operationComment",
                    " This debit payment is done against sale return with dispatch order index : " + dispatchOrderIndex + " for " + index + " items");
            logger_.debug("Request for inventory return for " + index + " item processed successfully.");
        }
        catch (SystemException | PortalException e)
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
