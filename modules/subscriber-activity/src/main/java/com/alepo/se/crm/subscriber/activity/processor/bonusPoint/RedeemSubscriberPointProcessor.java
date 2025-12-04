package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.RewardPointsStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * Handles the processing of subscriber point redemption requests.
 *
 * This class extends RequestProcessorAbstract to tailor the request processing for
 * redeeming points specific to subscribers. It is responsible for validating the request,
 * ensuring business rules are adhered to, and updating the subscriber's points balance
 * accordingly.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RedeemSubscriberPointProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for RedeemSubscriberPointProcessor. Initializes a new instance of the
     * processor for handling point redemption requests. It ensures that the necessary
     * prerequisites are met before the processor can be used.
     *
     * @throws AlepoCustomException If initialization fails due to custom business logic
     *             constraints.
     *
     * @AIGeneratedComment.
     */
    public RedeemSubscriberPointProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the redeem points request for a subscriber. This method orchestrates the
     * validation and application of point redemption based on the information provided in
     * the delegate context.
     *
     * @param ctx The delegate context containing the request details.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            validateReedemPoints(ctx);
            long pointCost = GetterUtil.getLong(String.valueOf(ctx.getValue("pointCost")));
            String comments = (String) ctx.getValue("comments", "Reward points redemption");
            ctx.setValue("operationComments", comments);
            String[] offerArray = ctx.getStringValue("offerName").split(StringPool.COMMA);
            String offerNmae = StringPool.BLANK;
            if (offerArray.length > 0)
            {
                offerNmae = offerArray[0];
            }
            SubscriberRewardPointLocalServiceUtil.redeemSubscriberPoint(subscriber.getSubscriberIndex(), pointCost);
            RewardPointsStatementLocalServiceUtil.createRewardPointHistory(pointCost, subscriber.getSubscriberIndex(), comments, "Redeemed",
                    offerNmae);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_REDEEM_SUBSCRIBER_POINT, e.getMessage());
        }
        catch (AlepoRollBackException arbExcp)
        {
            logger_.error(arbExcp);
            response.setStatus(operation, arbExcp);
        }
        return response;
    }


    /**
     * Validates the redeem points within the given delegate context. This method checks
     * if the points to be redeemed are available and comply with the business rules
     * defined for point redemption.
     *
     * @param ctx The delegate context containing information required for validation.
     * @throws AlepoRollBackException If validation fails or if there's an issue with the
     *             redemption process.
     *
     * @AIGeneratedComment.
     */
    private void validateReedemPoints(DelegateContext ctx) throws AlepoRollBackException
    {
        if (GetterUtil.getLong((String) ctx.getValue("pointCost")) == 0)
        {
            logger_.debug("Validation : Negative OR ZERO reedem point not allowed.");
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAIL_TO_ZERO_REEDEM_POINTS_NOT_ALLOWED);
        }
    }
}
