package com.alepo.se.crm.subscriber.activity.processor.billing;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriberBalanceProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(ValidateSubscriberBalanceProcessor.class.getName());


    public ValidateSubscriberBalanceProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return ValidateSubscriberBalanceProcessor.checkSubscriberBalance(ctx);
    }


    protected static DelegateResponse checkSubscriberBalance(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        double chargeAmount = GetterUtil.getDouble(ctx.getStringValue("chargeAmount"));
        Subscriber subscriber = null;
        double totalBalance = 0d;
        double calculatedBalance = 0d;
        try
        {
            if (chargeAmount > 0)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(String.valueOf(ctx.getValue("subscriberId")));
                totalBalance = subscriber.fetchTotalBalanceWithMaxDebt();
                calculatedBalance = totalBalance - chargeAmount;
                logger.info("Balance with max before charge detection" + totalBalance + " after charge +" + chargeAmount + " detection "
                        + calculatedBalance);
                if (calculatedBalance <= 0)
                {
                    // insufficient balance
                    response.setStatusKey(ctx.getOperationCode(), SubscriberManagementErrorKeys.KEY_DO_NOT_HAVE_SUFFICIENT_BALANCE,
                            String.valueOf(chargeAmount));
                }
            }
        }
        catch (NoSuchSubscriberException e)
        {
            logger.trace(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        catch (PortalException e)
        {
            logger.error(e);
        }
        return response;
    }
}
