package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.voucher.ListOfferFacade;
import com.alepo.se.crm.subscriber.activity.processor.voucher.ListPCOfferProcessor;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;

import org.osgi.service.component.annotations.Component;


/**
 * Represents a processor for handling the redemption of offers in a PC (Personal
 * Computer) environment.
 *
 * This class extends the functionality of the ListPCOfferProcessor to specifically cater
 * to offer redemption scenarios.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ListPCReedemOffersProcessor extends ListPCOfferProcessor
{

    /**
     * Constructs a new ListPCReedemOffersProcessor with the specified configuration
     * parameter.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws AlepoCustomException If there is an error during the construction of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ListPCReedemOffersProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes a delegate request using the provided context.
     *
     * @param ctx The context containing information and parameters needed to process the
     *            request.
     * @return A DelegateResponse object containing the result of the request processing.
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
            JSONArray jsonArray = validateAndConvertOfferPriceInPoint(subscriber, ctx.getOperationCode());
            List<Map<String, String>> mapObj = createRowMap(jsonArray, subscriber.getProductIndex(), "redemptionOffers");
            response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
        }
        catch (SystemException se)
        {
            logger_.error(se);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_ERROR_IN_CONVERTING_OFFER_COST_REWARD_POINT, se.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        catch (JSONException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_ERROR_IN_CONVERTING_OFFER_COST_REWARD_POINT, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }


    /**
     * Validates the offer price and converts it into points for the given subscriber and
     * operation.
     *
     * @param subscriber The subscriber object containing the subscriber details.
     * @param operation The operation to be performed that requires price validation and
     *            conversion.
     * @return A JSON array with the validated and converted offer prices.
     *
     * @AIGeneratedComment.
     */
    public JSONArray validateAndConvertOfferPriceInPoint(Subscriber subscriber, String operation)
            throws AlepoCustomException, SystemException, AlepoRollBackException, JSONException
    {
        ListOfferFacade facade = new ListOfferFacade(operation);
        JSONArray jsonArray = facade.listDataPassOffer(getConfigurationParamName());
        if (jsonArray.length() > 0)
        {
            facade.calculatePointCost(jsonArray, subscriber.getPIndex());
        }
        else
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND, getConfigurationParamName());
        }
        return jsonArray;
    }


    /**
     * Creates a list of maps, each representing a row of data, from a JSON array.
     *
     * @param jsonArray The JSON array containing the data to be mapped.
     * @param planIndex The index of the plan used to filter the data.
     * @param tagsKeys A string containing keys used for tagging the data.
     * @return A list of maps where each map represents a row of data.
     * @throws JSONException If there is an error parsing the JSON array.
     * @throws SystemException If there is a system-level error during the mapping
     *             process.
     *
     * @AIGeneratedComment.
     */
    private List<Map<String, String>> createRowMap(JSONArray jsonArray, long planIndex, String tagsKeys) throws JSONException, SystemException
    {
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        String planToken = getSubscriberPlansTokens(planIndex);
        logger_.debug("planToken configured for planIndex[" + planIndex + "] is [" + planToken + "]");
        String tags = GetterUtil.getString(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", tagsKeys));
        logger_.debug("offers size in jsonArray to filter:: " + jsonArray.length());
        for (int index = 0; index < jsonArray.length(); index++)
        {
            boolean flag = false;
            Map<String, String> parameterMap = createParameterMap();
            JSONObject jsonObject = jsonArray.getJSONObject(index);
            logger_.debug("jsonObject tags String :: " + jsonObject.getString("tags"));
            if (!planToken.isEmpty())
            {
                logger_.debug("plan token is not empty so filtering on basis of plan token:: " + planToken);
                String redeemOfferTagArray[] = jsonObject.getString("tags").replace("\"", "").replace("[", "").replace("]", "").split(",");
                for (int i = 0; i < redeemOfferTagArray.length; i++)
                {
                    logger_.debug("checking for planToken :: " + planToken + " and redeemOfferTag :: " + redeemOfferTagArray[i] + " --- result :: "
                            + planToken.contains(redeemOfferTagArray[i]));
                    if (planToken.contains(redeemOfferTagArray[i]))
                    {
                        flag = true;
                        break;
                    }
                    else
                    {
                        flag = false;
                    }
                }
                if (flag)
                {
                    mapObj = addOfferToParameterMap(mapObj, parameterMap, jsonObject);
                }
            }
            else
            {
                logger_.debug("planTags are not configured so filtering not required");
                mapObj = addOfferToParameterMap(mapObj, parameterMap, jsonObject);
            }
        }
        logger_.debug(mapObj.size() + " Redeem offers found!");
        return mapObj;
    }


    /**
     * Adds offer details from a JSON object to a parameter map and appends it to a list
     * of maps.
     *
     * @param mapObj The list of maps to which the offer details will be added.
     * @param parameterMap The map containing the parameters to be updated with offer
     *            details.
     * @param jsonObject The JSON object containing offer details.
     * @return The updated list of maps with the offer details added.
     * @throws JSONException If there is an error parsing the JSON object.
     *
     * @AIGeneratedComment.
     */
    private List<Map<String, String>> addOfferToParameterMap(List<Map<String, String>> mapObj, Map<String, String> parameterMap,
            JSONObject jsonObject) throws JSONException
    {
        parameterMap.put("offerId", jsonObject.getString("id"));
        parameterMap.put("name", jsonObject.getString("name"));
        parameterMap.put("price", jsonObject.getString("price"));
        parameterMap.put("description", jsonObject.getString("description"));
        parameterMap.put("pointCost", jsonObject.getString("pointCost"));
        mapObj.add(parameterMap);
        return mapObj;
    }


    /**
     * Retrieves a tokenized string representing the subscriber's plans based on the
     * provided index.
     *
     * @param planIndex The index of the plan for which tokens are to be retrieved.
     * @return A string containing the tokens related to the subscriber's plans.
     *
     * @AIGeneratedComment.
     */
    private String getSubscriberPlansTokens(long planIndex)
    {
        String planTag = "";
        try
        {
            List<TagsAndTokens> tagsList = TagsAndTokensLocalServiceUtil.getTagsAndTokensListByPlan(planIndex);
            if (tagsList.size() > 0)
            {
                planTag = tagsList.toString();
            }
        }
        catch (NoSuchTagsAndTokensException e)
        {
            logger_.warn("No such tags and tokens exist with given info: " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        return planTag;
    }


    /**
     * Creates a map of parameters for further processing.
     *
     * @return A new instance of a map with string keys and values.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }
}
