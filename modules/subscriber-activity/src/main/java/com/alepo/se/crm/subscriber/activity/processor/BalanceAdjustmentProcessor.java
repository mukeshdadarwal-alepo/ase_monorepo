/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.billing.model.ManualBilling;
import com.alepo.se.crm.billing.service.ManualBillingLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import org.osgi.service.component.annotations.Component;

import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The class BalanceAdjustmentProcessor maintains the credit and debit balance of users.
 */
@Component(service = RequestProcessorAbstract.class)
public class BalanceAdjustmentProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new balance adjustment processor.
     *
     * @throws Exception the exception
     */
    public BalanceAdjustmentProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            float amount = Float.parseFloat((String) ctx.getValue("amount"));
            if ("Credit".equalsIgnoreCase(ctx.getStringValue("transactionType")))
            {
                logger_.info("Transaction type is credit");
                amount = -amount;
            }
            int GLCode = getGLCode(ctx);
            ManualBilling manualBilling = ManualBillingLocalServiceUtil.addManualBilling(subscriber.getSubscriberIndex(),
                    (ctx.getStringValue("transactionType")), ctx.getUser().getUserId(), ctx.getStringValue("description"), amount, GLCode);
            logger_.info("added manualBilling index " + manualBilling.getManualBillingIndex());
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            ctx.overRideOldObjectValue("glCode", GLCode);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_ADJUST_BALANCE);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, e.getErrorKey());
        }
        return response;
    }


    private int getGLCode(DelegateContext ctx) throws AlepoCustomException
    {
        String glcode = ctx.getStringValue("glCode");
        Map<String, String> GLCodeMap = ConfUtil.getInstance().getKeyValues("GLCode", "");
        if (GLCodeMap.containsKey(glcode))
        {
            return Integer.parseInt(glcode);
        }
        else if (GLCodeMap.containsValue(glcode))
        {
            return Integer.parseInt(ConfUtil.getInstance().getKeyFromValue("GLCode", glcode, ""));
        }
        else
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_INVALID_GLCODE);
        }
    }
}