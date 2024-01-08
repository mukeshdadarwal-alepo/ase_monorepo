package com.alepo.se.crm.subscriber.activity.processor.service;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.BankInstances;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.BankInstancesLocalServiceUtil;
import com.alepo.product.ase.service.BankTypesLocalServiceUtil;
import com.alepo.product.ase.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


public class CheckForActiveCreditLineProcessor extends RequestProcessor
{

    public CheckForActiveCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            CreditLineStatementLocalServiceUtil.isActiveCreditLineExist(subscriber.getSubscriberIndex());
            List<BankInstances> activeBanksSubscriber = BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriber.getSubscriberIndex());
            for (BankInstances bankInstance : activeBanksSubscriber)
            {
                ServiceBankFacade.getInstance().isOldCreditLineIsSetteled(bankInstance,
                        BankTypesLocalServiceUtil.getBankTypes(bankInstance.getBankTypeIndex()).getBankName());
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CHECK_SUBSCRIBER_ACTIVE_CREDIT_LINE);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }
}
