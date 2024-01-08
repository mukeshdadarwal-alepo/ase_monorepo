package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.AccountsSwitchFees;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class CheckSwitchingPolicyProcessor extends RequestProcessor
{

    public CheckSwitchingPolicyProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            int destProductIndex = GetterUtil.getInteger(ctx.getValue("ProductIndex").toString());
            AccountsSwitchFees accountSwitchFees = AccountsSwitchFeesLocalServiceUtil.getAccountSwithingFee(ctx.getKeyparamMap(),
                    (int) subscriber.getProductIndex(), destProductIndex, ctx.getOperationCode());
            if (accountSwitchFees == null)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_NO_SWITCHING_POLLICY_DEFINDED);
            }
            else
            {
                ctx.setValue("accountSwitchIndex", accountSwitchFees.getAccountsSwitchFeesIndex());
                ctx.setValue("accountSwitchFees", accountSwitchFees);
            }
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CALCULATE_ACCOUNT_SWITCHING_FEE);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CALCULATE_ACCOUNT_SWITCHING_FEE);
        }
        return response;
    }
}
