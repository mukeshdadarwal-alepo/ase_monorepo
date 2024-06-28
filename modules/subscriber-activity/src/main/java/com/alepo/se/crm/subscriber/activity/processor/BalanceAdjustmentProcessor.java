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


/**
 * Handles the processing of balance adjustment requests.
 *
 * BalanceAdjustmentProcessor extends the RequestProcessorAbstract to provide specific
 * implementations for handling balance adjustments in financial transactions. It includes
 * methods for processing requests, calculating adjustments, and updating account
 * balances.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BalanceAdjustmentProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for BalanceAdjustmentProcessor. Initializes the processor with
     * necessary configurations for balance adjustments.
     *
     * @throws Exception if there is an issue during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public BalanceAdjustmentProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated within the DelegateContext. This method
     * orchestrates the various steps required to perform a balance adjustment operation.
     *
     * @param ctx The DelegateContext containing all the necessary data for request
     *            processing.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the General Ledger (GL) code from the provided DelegateContext. The GL
     * code is used for financial transactions and accounting purposes.
     *
     * @param ctx The DelegateContext containing the necessary information to retrieve the
     *            GL code.
     * @return The GL code as an integer.
     * @throws AlepoCustomException if there is an error in retrieving the GL code from
     *             the context.
     *
     * @AIGeneratedComment.
     */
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