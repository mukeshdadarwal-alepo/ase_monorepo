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


@Component(service = RequestProcessorAbstract.class)
public class SubscriberRewardPointHistoryProcessor extends RequestProcessorAbstract
{

    protected final static Log LOGGER = LogFactoryUtil.getLog(SubscriberRewardPointHistoryProcessor.class);


    /**
     * Default constructor which initializes the processor with null operation code
     * mappings and set deactivate to false.
     */
    public SubscriberRewardPointHistoryProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request by checking for reward points data and logging it.
     *
     * @param ctx The delegate context containing all necessary information about the
     *            current operation.
     * @return DelegateResponse with a status of success or error based on processing
     *         results.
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
     * Parses the offer JSON for reward points and logs each entry.
     *
     * @param jsonObj The parsed JSON object containing reward point details.
     * @param ctx The context of the delegate providing additional information.
     */
    private void logRewardPointsHistory(JSONObject jsonObj, DelegateContext ctx)
    {
        JSONObject offerFeatures = jsonObj.optJSONObject("features");
        JSONArray rewardPointsArray = offerFeatures != null ? offerFeatures.optJSONArray("rewardPoints") : null;
        if (rewardPointsArray != null)
        {
            LOGGER.debug("Parsing reward points for the subscriberIndex: " + ctx.getStringValue("subscriberIndex"));
            long subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
            String operationCode = ctx.getOperationCode();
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
     * Logs a single entry of reward points into the database.
     *
     * @param rewardPointObject The individual JSON object representing a set of reward
     *            points.
     * @param subscriberIndex The index or identifier for the subscriber.
     * @param pcOfferName The name of the PC offer associated with the reward points.
     * @param operationCode The operation code for the process being executed.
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