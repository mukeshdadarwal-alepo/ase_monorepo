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


/**
 * The ValidateSubscriberBalanceProcessor class is responsible for processing balance
 * validation requests.
 *
 * This class extends RequestProcessorAbstract and implements the logic required to
 * validate subscriber balances as part of transaction processing. It provides methods for
 * initiating balance checks and handling the responses.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateSubscriberBalanceProcessor extends RequestProcessorAbstract
{

    protected final static Log logger = LogFactoryUtil.getLog(ValidateSubscriberBalanceProcessor.class.getName());


    /**
     * Constructor for ValidateSubscriberBalanceProcessor. Initializes a new instance of
     * the processor which is responsible for subscriber balance validation. It may throw
     * an exception if the initialization fails.
     *
     * @throws Exception if there is an error during the processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateSubscriberBalanceProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the balance validation request for a subscriber. This method orchestrates
     * the steps involved in checking a subscriber's balance and returns the appropriate
     * response.
     *
     * @param ctx The DelegateContext containing the request details.
     * @return A DelegateResponse representing the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return ValidateSubscriberBalanceProcessor.checkSubscriberBalance(ctx);
    }


    /**
     * Checks the balance of the subscriber identified in the context. This static method
     * is used to validate if the subscriber's account balance is sufficient for a
     * transaction.
     *
     * @param ctx The DelegateContext containing subscriber information.
     * @return A DelegateResponse indicating the result of the balance check.
     *
     * @AIGeneratedComment.
     */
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
