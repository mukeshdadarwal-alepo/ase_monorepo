package com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The RevokeRequestEOPProcessor class is responsible for processing end-of-period revoke
 * requests.
 *
 * This class extends RequestProcessorAbstract and provides a concrete implementation for
 * handling revoke operations at the end of a billing period. It is tasked with executing
 * the business logic associated with revoking services or products from users.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RevokeRequestEOPProcessor extends RequestProcessorAbstract
{

    public static final String operationProductEOPName = "revokeSwitchProductEOP";
    public static final String operationFinalizeEOPName = "revokeFinalizeEOP";


    /**
     * Constructor for RevokeRequestEOPProcessor. This constructor initializes the
     * processor for handling revoke requests. It may perform setup operations required
     * for the processor to function correctly.
     *
     * @throws AlepoCustomException if an error occurs during the initialization.
     *
     * @AIGeneratedComment.
     */
    public RevokeRequestEOPProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request and produces a response. This method is an override
     * from the abstract RequestProcessorAbstract class and is tailored to handle revoke
     * requests specifically. It utilizes the performAction method to execute the revoke
     * logic and returns the corresponding delegate response.
     *
     * @param ctx The delegate context containing the request to be processed.
     * @return The DelegateResponse indicating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            performAction(ctx);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException | AlepoRollBackException e)
        {
            logger_.error("Error occurred while processing revoke eop request :" + e.getErrorMessage());
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Executes the action defined within a delegate context. This method is specific to
     * the internal workflow of the RevokeRequestEOPProcessor. It performs the necessary
     * steps to process a revoke request and may modify the state of the context.
     *
     * @param ctx The delegate context containing data and state for the current
     *            processing action.
     * @throws AlepoCustomException if an error occurs during the action execution.
     *
     * @AIGeneratedComment.
     */
    private void performAction(DelegateContext ctx) throws AlepoCustomException
    {
        Long UserIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        String operation = ctx.getOperationCode();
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
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }
}
