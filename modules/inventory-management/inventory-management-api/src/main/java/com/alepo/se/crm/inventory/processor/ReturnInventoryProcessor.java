package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.DispatchOrderDetail;
import com.alepo.se.crm.inventory.model.SalesReturn;
import com.alepo.se.crm.inventory.model.SalesReturnDetail;
import com.alepo.se.crm.inventory.service.DispatchOrderDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesReturnDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.SalesReturnLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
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
            String[] dispatchItemIndexArray = GetterUtil.getString(ctx.getValue("dispatchItemIndexArray[]").toString()).split(",");
            String returnRemarks = (String) ctx.getValue("returnRemarks");
            String returnReasons = (String) ctx.getValue("returnReasons");
            int index = 0;
            double refundAmount = 0;
            long dispatchOrderIndex = 0;
            SalesReturn salesReturn = SalesReturnLocalServiceUtil.createSalesReturn(CounterLocalServiceUtil.increment(SalesReturn.class.getName()));
            for (index = 0; index < dispatchItemIndexArray.length; index++)
            {
                DispatchOrderDetail dispatchOrderDetail = DispatchOrderDetailLocalServiceUtil
                        .getDispatchOrderDetail(GetterUtil.getLong(dispatchItemIndexArray[index]));
                SalesReturnDetail salesReturnDetail = SalesReturnDetailLocalServiceUtil
                        .createSalesReturnDetail(CounterLocalServiceUtil.increment(SalesReturnDetail.class.getName()));
                salesReturnDetail.setReturnIndex(salesReturn.getReturnIndex());
                salesReturnDetail.setDispatchOrderItemIndex(dispatchOrderDetail.getDispatchOrderDetailIndex());
                salesReturnDetail.setRemark(returnRemarks);
                salesReturnDetail.setReason(returnReasons);
                salesReturnDetail.setRefund(dispatchOrderDetail.getItemTotal());
                SalesReturnDetailLocalServiceUtil.addSalesReturnDetail(salesReturnDetail);
                updateDispathDetails(dispatchOrderDetail);
                refundAmount += dispatchOrderDetail.getItemTotal();
                dispatchOrderIndex = dispatchOrderDetail.getDispatchOrderIndex();
            }
            salesReturn.setDispatchOrderIndex(dispatchOrderIndex);
            salesReturn.setRefundTotal(refundAmount);
            salesReturn.setDateOfReturn(ctx.getDateStamp());
            String downloadFilePath = setParametersForPdfGeneration(ctx, salesReturn);
            salesReturn.setDownloadFilePath(downloadFilePath);
            salesReturn.setPerformedBy(LiferayExtensionHelper.getLoggedInUserId());
            salesReturn = SalesReturnLocalServiceUtil.addSalesReturn(salesReturn);
            ctx.setValue("downloadFilePath", downloadFilePath);
            ctx.setValue("DispatchOrderIndex", dispatchOrderIndex);
            delegateResponse.setValue("downloadFilePath", downloadFilePath);
            if (refundAmount != 0)
            {
                JSONArray paymethodArray = JSONFactoryUtil.createJSONArray();
                JSONObject paymentMethod = JSONFactoryUtil.createJSONObject();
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
        return "salereturn_" + date + "_" + returnIndex + "." + CommonUtils.getRPTFileExtension();
    }
}