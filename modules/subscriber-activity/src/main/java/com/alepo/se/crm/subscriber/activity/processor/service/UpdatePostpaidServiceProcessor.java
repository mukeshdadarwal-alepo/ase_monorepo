package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.ServicesTransactions;


/**
 * The UpdatePostpaidServiceProcessor class handles requests to update postpaid services.
 * It extends RequestProcessorAbstract to inherit common request processing capabilities.
 * This class is specifically tailored to deal with postpaid service updates including
 * validation, business logic execution, and persistence operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class UpdatePostpaidServiceProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for UpdatePostpaidServiceProcessor. Initializes a new instance of the
     * processor which is responsible for updating postpaid services. It may throw an
     * AlepoCustomException if initialization fails due to system-specific issues.
     *
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public UpdatePostpaidServiceProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is protected and
     * is intended to be invoked within the class hierarchy. It handles the business logic
     * associated with the request contained in the DelegateContext.
     *
     * @param ctx The context of the delegate request.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            ServicesTransactions servicesTxn = (ServicesTransactions) ctx.getValue("servicesTxn");
            int type = servicesTxn.fetchService().getServiceType();
            if (type == 3)
            {
                logger_.info("rate cutter service so updating tokens");
                ServicesTransactionsLocalServiceUtil.updateEndateInPriorityTokens(servicesTxn);
            }
            servicesTxn.setBillingActionCode(0);
            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTxn);
            logger_.info("servicesTxn updated with index:" + servicesTxn.getServiceTransactionIndex());
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        catch (SystemException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }
}
