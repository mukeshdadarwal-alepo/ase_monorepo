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
import com.liferay.portal.kernel.util.GetterUtil;
import com.alepo.se.utils.constants.AdminConstants;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The RefundProcessor class is responsible for handling refund-related requests. It
 * extends the RequestProcessorAbstract class, inheriting its methods for request
 * processing and providing additional functionality specific to refund operations. This
 * class is designed to interact with financial systems to execute and record refunds.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RefundProcessor extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of the RefundProcessor class. This constructor may throw
     * an AlepoCustomException if there is a failure during the initialization process,
     * such as a failure to load necessary configuration or resources.
     *
     * @throws AlepoCustomException If initialization fails due to a custom exception
     *             condition.
     *
     * @AIGeneratedComment.
     */
    public RefundProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a generic request within the delegate context. This method serves as an
     * entry point for handling various types of requests and delegates the specific
     * processing to other methods based on the request type.
     *
     * @param ctx The delegate context containing information about the request.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return processRefund(ctx);
    }


    /**
     * Processes a refund request within the given delegate context. This method
     * encapsulates the business logic for handling refunds, including the calculation of
     * refund amounts, updating account balances, and generating necessary audit trails.
     *
     * @param ctx The delegate context containing information about the refund request.
     * @return A DelegateResponse object containing the outcome of the refund processing.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse processRefund(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESS);
        //
        try
        {
            String[] dispatchItemIndexArray = GetterUtil.getString(ctx.getValue("dispatchItemIndexArray[]").toString()).split(",");
            String[] returnReasonsArray = GetterUtil.getString(ctx.getValue("returnReasonsArray[]").toString()).split(",");
            String[] returnRemarksArray = GetterUtil.getString(ctx.getValue("returnRemarksArray[]").toString()).split(",");
            int index = 0;
            double refundAmount = 0;
            long dispatchOrderIndex = 0;
            SalesReturn salesReturn = SalesReturnLocalServiceUtil.createSalesReturn(CounterLocalServiceUtil.increment(SalesReturn.class.getName()));
            for (index = 0; index < dispatchItemIndexArray.length; index++)
            {
                DispatchOrderDetail dispatchOrderDetail = DispatchOrderDetailLocalServiceUtil
                        .getDispatchOrderDetail(GetterUtil.getLong(dispatchItemIndexArray[index]));
                String returnReason = GetterUtil.getString(returnReasonsArray[index], "");
                String returnRemark = GetterUtil.getString(returnRemarksArray[index], "");
                //
                SalesReturnDetail salesReturnDetail = SalesReturnDetailLocalServiceUtil
                        .createSalesReturnDetail(CounterLocalServiceUtil.increment(SalesReturnDetail.class.getName()));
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


    /**
     * Sets the necessary parameters in the delegate context for PDF generation of sales
     * return. This method prepares the context with all required data that will be used
     * by the PDF generation service to create a document for the sales return.
     *
     * @param ctx The delegate context holding processing information.
     * @param salesReturn The sales return object containing the data to be included in
     *            the PDF.
     * @return A string indicating the status or result of the parameter setting
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private String setParametersForPdfGeneration(DelegateContext ctx, SalesReturn salesReturn)
    {
        String globalFilePath = AdminConstants.getTemplatesFolderPath();
        String outputFilePath = globalFilePath + File.separator + "salereturn" + File.separator;
        String templateFileName = globalFilePath + File.separator + "salereturn.rptdesign";
        String fileName = getReturnOrderPath(salesReturn.getDateOfReturn(), salesReturn.getReturnIndex());
        ctx.setValue("design-file", templateFileName);
        ctx.setValue("outputfilePath", outputFilePath);
        ctx.setValue("outputfileName", fileName);
        ctx.setValue("index", salesReturn.getReturnIndex());
        return outputFilePath + File.separator + fileName;
    }


    /**
     * Updates the dispatch details for a given dispatch order. This method is responsible
     * for persisting changes to the dispatch order details to the system's database. It
     * may throw a SystemException if there are issues during the update process.
     *
     * @param dispatchOrderDetail The dispatch order detail object to be updated.
     * @throws SystemException If there is a failure during the update process.
     *
     * @AIGeneratedComment.
     */
    private void updateDispathDetails(DispatchOrderDetail dispatchOrderDetail) throws SystemException
    {
        dispatchOrderDetail.setIsReturned(true);
        DispatchOrderDetailLocalServiceUtil.updateDispatchOrderDetail(dispatchOrderDetail);
    }


    /**
     * Constructs the file path for a return order based on the given return date and
     * index. This method formats the path using a predefined directory structure and
     * naming convention that incorporates the return date and a unique return index.
     *
     * @param returnDate The date of the return order.
     * @param returnIndex The unique index of the return order.
     * @return A string representing the file path for the return order.
     *
     * @AIGeneratedComment.
     */
    private String getReturnOrderPath(Date returnDate, long returnIndex)
    {
        DateFormat df = new SimpleDateFormat("yyyyMMdd");
        String date = df.format(returnDate);
        return "salereturn_" + date + "_" + returnIndex + "." + CommonUtils.getRPTFileExtension();
    }
}