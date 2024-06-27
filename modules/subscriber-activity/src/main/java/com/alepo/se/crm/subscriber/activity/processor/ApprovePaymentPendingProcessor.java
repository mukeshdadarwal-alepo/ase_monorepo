package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The ApprovePaymentPendingProcessor class is responsible for processing payment approval
 * requests. It extends RequestProcessorAbstract to inherit common processing capabilities
 * and provides additional logic to handle approval of payments that are in a pending
 * state.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ApprovePaymentPendingProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ApprovePaymentPendingProcessor. Initializes a new instance of the
     * processor used for approving pending payments. It may throw an exception if
     * initialization fails due to misconfiguration or other issues.
     *
     * @throws Exception if there is an error during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public ApprovePaymentPendingProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Handles incoming requests and delegates them to the appropriate processing method.
     * This method is the entry point for processing payment approval requests. It may
     * perform preliminary checks or setup before invoking the internal
     * approvePaymentPending method.
     *
     * @param ctx The delegate context containing the necessary data for processing the
     *            request.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return approvePaymentPending(ctx);
    }


    /**
     * Processes the payment approval for a pending payment within the given delegate
     * context. This method is private and is typically called internally by the public
     * processing methods. It encapsulates the business logic specific to approving
     * pending payments.
     *
     * @param ctx The delegate context containing the necessary data for processing the
     *            payment approval.
     * @return A DelegateResponse object containing the outcome of the approval process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse approvePaymentPending(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            SubscriberLocalServiceUtil.revokePaymentPendingInCaseOfOnboarding(subscriber);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (PortalException | SystemException | AlepoRollBackException e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex/subscriberId");
        }
        return response;
    }
}
