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


@Component(service = RequestProcessorAbstract.class)
public class UpdatePostpaidServiceProcessor extends RequestProcessorAbstract
{

    public UpdatePostpaidServiceProcessor(String configurationParam, boolean checkProperty) throws AlepoCustomException
    {
        super(null, false);
    }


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
