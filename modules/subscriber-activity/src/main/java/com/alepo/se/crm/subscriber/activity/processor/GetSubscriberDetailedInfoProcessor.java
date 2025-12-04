package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;


@Component(service = RequestProcessorAbstract.class)
public class GetSubscriberDetailedInfoProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(GetSubscriberDetailedInfoProcessor.class.getName());


    public GetSubscriberDetailedInfoProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getSuccessResponse();
        DelegateContext newctx = ctx.deepClone();
        // Process SubscriberDetails
        DelegateResponse subscriberInfo = DelegateHandler.getInstance().process(ctx, "fetchSubscriber");
        response.setValue("SubscriberDetails", ResponseBuilder.createResponseObject(subscriberInfo));
        // Process SubscriberServices
        DelegateResponse listAllServicesOfSubscriber = DelegateHandler.getInstance().process(ctx, "listAllServicesOfSubscriber");
        response.setValue("SubscriberServicesDetails", ResponseBuilder.createResponseObject(listAllServicesOfSubscriber));
        // Process FinancialStatement
        DelegateResponse financialStatement = DelegateHandler.getInstance().process(newctx, "getFinancialStatement");
        response.setValue("FinancialStatementDetails", ResponseBuilder.createResponseObject(financialStatement));
        // Process LastPaymentInfo
        DelegateResponse fetchLastPayment = DelegateHandler.getInstance().process(newctx, "fetchLastPayment");
        response.setValue("LastPaymentDetails", ResponseBuilder.createResponseObject(fetchLastPayment));
        // Process lastInvoiceDetails
        // Process LastPaymentInfo
        DelegateResponse getBillsList = DelegateHandler.getInstance().process(newctx, "GetBillsList");
        response.setValue("GetSubscriberAllBillsDetails", ResponseBuilder.createResponseObject(getBillsList));
        // Process lastInvoiceDetails
        DelegateResponse lastInvoiceDetails = DelegateHandler.getInstance().process(newctx, "lastInvoiceDetails");
        response.setValue("LastInvoiceDetails", ResponseBuilder.createResponseObject(lastInvoiceDetails));
        // Process SubscriberTicketInfo
        DelegateResponse getTroubleTicketList = DelegateHandler.getInstance().process(newctx, "getTroubleTicketList");
        response.setValue("SubscriberTicketDetails", ResponseBuilder.createResponseObject(getTroubleTicketList));
        // Set the final JSON response
        return response;
    }
}

 