package com.alepo.se.crm.subscriber.activity.processor.freeze;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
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


/**
 * Handles the processing of freeze fees on subscriber accounts.
 *
 * This class extends RequestProcessorAbstract to implement the logic for applying
 * processing fees associated with freezing services for subscribers. It includes methods
 * to process requests, apply fees, and handle exceptions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ApplyFreezeProcessingFeeProcessor extends RequestProcessorAbstract
{

    private Log logger = LogFactoryUtil.getLog(ApplyFreezeProcessingFeeProcessor.class);


    /**
     * Constructor for ApplyFreezeProcessingFeeProcessor.
     *
     * Initializes the processor for applying freeze processing fees. It may throw an
     * exception if there is an issue during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to custom conditions
     *             defined by Alepo.
     *
     * @AIGeneratedComment.
     */
    public ApplyFreezeProcessingFeeProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request to apply a freeze processing fee.
     *
     * @param ctx The context containing the request details.
     * @return A DelegateResponse object encapsulating the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return applyFreezeProcessingFee(ctx);
    }


    /**
     * Applies a freeze processing fee based on the context provided.
     *
     * @param ctx The context containing necessary information to process the fee
     *            application.
     * @return A DelegateResponse object containing the result of the fee application
     *         process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse applyFreezeProcessingFee(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            FreezeAccountPolicy freezeAccountPolicy = BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriber.getBillingPolicyIndex());
            double oneTimeFreezeCharge = freezeAccountPolicy.getFixedFreezeFee();
            if (subscriber.isPrepaid())
            {
                logger.info("Apply Fixed one time fee for prepaid user.");
                logger.debug("Fixed one time freeze fee : " + oneTimeFreezeCharge);
                applyProcessingFee(subscriber, oneTimeFreezeCharge);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (PortalException | SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    /**
     * Applies a one-time processing fee to the given subscriber's account.
     *
     * @param subscriber The subscriber to whom the processing fee will be applied.
     * @param oneTimeFreezeCharge The amount of the one-time processing fee.
     * @throws PortalException If there is an issue with the portal's operation while
     *             applying the fee.
     * @throws SystemException If there is a system-level error during the fee application
     *             process.
     * @throws AlepoRollBackException If there is a need to rollback the transaction due
     *             to an error.
     *
     * @AIGeneratedComment.
     */
    private void applyProcessingFee(Subscriber subscriber, double oneTimeFreezeCharge) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriberLocalServiceUtil.debitAccount(subscriber, oneTimeFreezeCharge);
    }
}
