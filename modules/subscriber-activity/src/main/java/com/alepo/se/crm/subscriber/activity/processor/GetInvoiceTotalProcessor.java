package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.service.BillsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;


/**
 * Handles the processing of requests to retrieve the total amount of an invoice.
 *
 * This class extends RequestProcessorAbstract and is specifically designed to calculate
 * and return the total amount of an invoice. It overrides necessary methods to implement
 * the business logic for invoice total calculation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetInvoiceTotalProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for GetInvoiceTotalProcessor that may throw an AlepoCustomException.
     *
     * This constructor initializes the GetInvoiceTotalProcessor instance and might throw
     * an exception if there are any issues during the initialization process that prevent
     * the processor from being used correctly.
     *
     * @throws AlepoCustomException if initialization fails due to custom conditions.
     *
     * @AIGeneratedComment.
     */
    public GetInvoiceTotalProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response.
     *
     * This method is responsible for handling the request encapsulated within the
     * DelegateContext and producing a DelegateResponse based on the business logic
     * defined for the request processing.
     *
     * @param ctx The context of the delegate request containing all necessary
     *            information.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("userIndex")));
            double paymentAmount = 0;
            List<Bills> billsList = BillsLocalServiceUtil.fetchBillsBySubscriberIndex((int) subscriberIndex);
            Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            if (!billsList.isEmpty() && billsList.get(0) != null && subscriberObj.getAccountStatus() == 7)
            {
                Bills bill = billsList.get(0);
                paymentAmount = bill.getTotal();
                ctx.setValue("paymentAmount", paymentAmount);
            }
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.debug("error in fetch invoice amount :" + e.getMessage());
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (SystemException e)
        {
            logger_.debug("error in fetch invoice amount :" + e.getMessage());
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        return response;
    }
}
