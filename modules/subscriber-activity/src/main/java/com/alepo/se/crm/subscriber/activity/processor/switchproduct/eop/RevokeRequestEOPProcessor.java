package com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class RevokeRequestEOPProcessor extends RequestProcessorAbstract
{

    public static final String operationProductEOPName = "revokeSwitchProductEOP";
    public static final String operationFinalizeEOPName = "revokeFinalizeEOP";


    public RevokeRequestEOPProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            performAction(ctx);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
            logger_.error(e.getErrorMessage());
            response.setStatus(e);
        }
        return response;
    }


    private void performAction(DelegateContext ctx) throws AlepoRollBackException
    {
        Long UserIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        String operation = ctx.getOperationCode();
        try
        {
            int onExpiredAction = GetterUtil.getInteger(String.valueOf(ctx.getValue("onExpireAction")));
            int newPlanIndex = 0;
            if (operation.equals(operationProductEOPName))
            {
                logger_.error("User Requested to revoke change Plan EOP with userIndex: " + UserIndex);
                subscriberDetail.setOnExpireAction(onExpiredAction);
                subscriberDetail.setNewPlanIndex(newPlanIndex);
            }
            else if (operation.equals(operationFinalizeEOPName))
            {
                logger_.error("User Requested to revoke Finalize EOP with userIndex: " + UserIndex);
                subscriberDetail.setOnExpireAction(onExpiredAction);
            }
            else
            {
                throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_INVALID_OPERATION);
            }
        }
        catch (AlepoCustomException e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
            logger_.error(e.getErrorMessage());
        }
    }
}
