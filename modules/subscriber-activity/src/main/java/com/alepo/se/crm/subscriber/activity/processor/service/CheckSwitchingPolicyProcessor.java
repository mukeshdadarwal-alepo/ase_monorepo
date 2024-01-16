package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class CheckSwitchingPolicyProcessor extends RequestProcessorAbstract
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
