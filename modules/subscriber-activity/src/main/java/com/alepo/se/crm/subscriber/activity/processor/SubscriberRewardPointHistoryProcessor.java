package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory;
import com.alepo.se.crm.subscriber.service.SubscriberRewardPointHistoryLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


/**
 * The SubscriberRewardPointHistoryProcessor class is responsible for handling requests
 * related to subscriber reward points history. It extends the RequestProcessorAbstract
 * class to inherit common processing capabilities and implements specific logic for
 * reward points history operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberRewardPointHistoryProcessor extends RequestProcessorAbstract
{

    private final static Log LOGGER = LogFactoryUtil.getLog(SubscriberRewardPointHistoryProcessor.class);


    /**
     * Constructor for SubscriberRewardPointHistoryProcessor. Initializes the processor
     * and throws an AlepoCustomException if the initialization fails.
     *
     * @throws AlepoCustomException If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public SubscriberRewardPointHistoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes an incoming request related to subscriber reward points. This method
     * orchestrates the validation, logging, and any other required operations based on
     * the context of the request.
     *
     * @param ctx The context of the delegate request containing necessary information to
     *            process the request.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        Object pcOfferJSON = ctx.getKeyparamMap().get("pcOfferJSON");
        if (pcOfferJSON instanceof String && ((String) pcOfferJSON).contains("rewardPoints"))
        {
            try
            {
                JSONObject jsonObj = new JSONObject(ctx.getKeyparamMap().get("pcOfferJSON").toString());
                logRewardPointsHistory(jsonObj, ctx);
            }
            catch (JSONException e)
            {
                LOGGER.error("Error while adding subscriber reward point history to DB " + e.getMessage());
            }
        }
        return response;
    }


    /**
     * Logs the history of reward points transactions for a subscriber. Accepts a JSON
     * object containing the transaction details and the context of the delegate request.
     *
     * @param jsonObj The JSON object containing the details of the reward points
     *            transactions.
     * @param ctx The context of the delegate request, providing additional information
     *            required for logging.
     *
     * @AIGeneratedComment.
     */
    private void logRewardPointsHistory(JSONObject jsonObj, DelegateContext ctx)
    {
        JSONObject offerFeatures = jsonObj.optJSONObject("features");
        JSONArray rewardPointsArray = offerFeatures != null ? offerFeatures.optJSONArray("rewardPoints") : null;
        if (rewardPointsArray != null)
        {
            long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
            String operationCode = ctx.getOperationCode();
            LOGGER.debug("Parsing reward points for the subscriberIndex: " + subscriberIndex);
            for (int i = 0; i < rewardPointsArray.length(); i++)
            {
                JSONObject rewardPointObject = rewardPointsArray.optJSONObject(i);
                if (rewardPointObject != null)
                {
                    logSingleRewardPoint(rewardPointObject, subscriberIndex, jsonObj.optString("description"), operationCode);
                }
            }
        }
    }


    /**
     * Logs a single reward point entry into the system. This method takes a JSON object
     * representing a reward point, the subscriber's index, the offer name associated with
     * the reward point, and an operation code indicating the type of transaction.
     *
     * @param rewardPointObject The JSON object containing reward point data.
     * @param subscriberIndex The index of the subscriber to whom the reward point
     *            belongs.
     * @param pcOfferName The name of the offer associated with the reward point.
     * @param operationCode The code representing the operation type of the reward point
     *            transaction.
     *
     * @AIGeneratedComment.
     */
    private void logSingleRewardPoint(JSONObject rewardPointObject, long subscriberIndex, String pcOfferName, String operationCode)
    {
        long rewardPoints = rewardPointObject.optLong("points", 0L);
        if (rewardPoints > 0)
        {
            LOGGER.info("Logging reward point with value: " + rewardPoints + " for subscriberIndex: " + subscriberIndex);
            SubscriberRewardPointHistory subscriberRewardPointHistory = SubscriberRewardPointHistoryLocalServiceUtil
                    .createSubscriberRewardPointHistory(0L);
            subscriberRewardPointHistory.setUserIndex(subscriberIndex);
            subscriberRewardPointHistory.setPcOfferName(pcOfferName);
            subscriberRewardPointHistory.setOperationCode(operationCode);
            subscriberRewardPointHistory.setRewardPoints(rewardPoints);
            SubscriberRewardPointHistoryLocalServiceUtil.addSubscriberRewardPointHistory(subscriberRewardPointHistory);
        }
        else
        {
            LOGGER.debug("No reward points details available.");
        }
    }
}