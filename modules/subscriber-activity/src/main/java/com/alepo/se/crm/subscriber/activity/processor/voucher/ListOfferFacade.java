package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang.StringUtils;


/**
 * The ListOfferFacade class provides a facade pattern for listing offers and their
 * associated data.
 *
 * It encapsulates the complexities of the underlying system interactions and provides a
 * simplified interface for retrieving offer-related data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ListOfferFacade
{

    final private String operation;
    final private AlepoRESTClient restClient;
    final private ProvisioningTargets provisioningTargets;
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructs a new instance of ListOfferFacade with the specified operation code.
     *
     * @param operationCode The operation code that defines the behavior of the facade.
     * @throws AlepoCustomException if there is an issue initializing the facade with the
     *             given operation code.
     *
     * @AIGeneratedComment.
     */
    public ListOfferFacade(String operationCode) throws AlepoCustomException
    {
        this.operation = operationCode;
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PCGateWay");
            restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
            logger_.debug("Detected the configured rest server." + provisioningTargets.getWebServiceEndPoint());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred while instantiating restclient " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_INITIATE_RECHARGE_CLIENT, e);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            logger_.error("End point URL is not configured in the provisioning target for restclient is " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_INITIATE_RECHARGE_CLIENT, e);
        }
    }


    /**
     * Retrieves an array of data passes associated with a given tags key in JSON format.
     *
     * @param tagsKey The key used to filter data passes.
     * @return A JSONArray containing the data passes that match the specified tags key.
     * @throws AlepoCustomException if there is an issue retrieving the data passes from
     *             the backend systems.
     *
     * @AIGeneratedComment.
     */
    public JSONArray listDataPassOffer(String tagsKey) throws AlepoCustomException
    {
        try
        {
            return getJSONArray(tagsKey);
        }
        catch (JSONException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST, e.getMessage());
        }
    }


    /**
     * Retrieves data associated with a specific offer ID in JSON format.
     *
     * @param offerId The unique identifier of the offer for which data is to be
     *            retrieved.
     * @return A JSONObject containing the data related to the specified offer ID.
     * @throws AlepoCustomException if there is an issue retrieving the data from the
     *             backend systems.
     *
     * @AIGeneratedComment.
     */
    public JSONObject listDataByOfferId(String offerId) throws AlepoCustomException
    {
        try
        {
            return getDataJSONData(offerId);
        }
        catch (JSONException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e.getMessage());
        }
        catch (UnsupportedEncodingException | SystemException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e.getMessage());
        }
    }


    /**
     * Retrieves JSON data associated with the given offer ID strings.
     *
     * @param offerIdStrings A string containing offer IDs used to fetch the corresponding
     *            JSON data.
     * @return A JSONObject containing data for the specified offer IDs.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getDataJSONData(String offerIdStrings)
            throws JSONException, SystemException, AlepoCustomException, UnsupportedEncodingException
    {
        String offerId = offerIdStrings.replace(" ", "%20");
        String getOfferURL = StringPool.BLANK;
        getOfferURL = provisioningTargets.getWebServiceEndPoint() + "/offer/id/" + offerId + StringPool.QUESTION + "childOffer" + StringPool.EQUAL
                + "active" + StringPool.AMPERSAND + "transactionId" + StringPool.EQUAL + UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
        logger_.debug("Rest URL for call :" + getOfferURL);
        RestResponse restResponse = restClient.get(getOfferURL);
        com.liferay.portal.kernel.json.JSONObject responseObject = restResponse.getResponseObject();
        logger_.info("Rest URL after call  responseObject :" + responseObject);
        if (restResponse.getStatusCode() == 200 || restResponse.getStatusCode() == 0)
        {
            logger_.debug("List successful : " + restResponse.getStatusMessage());
            return (JSONObject) responseObject.get("data");
        }
        else if (restResponse.getStatusCode() == 400)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING);
        }
        else if (restResponse.getStatusCode() == 401)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE);
        }
        else if (restResponse.getStatusCode() == 404)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_NO_OFFER_FOUND);
        }
        else if (restResponse.getStatusCode() == 500)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_ERROR);
        }
        else
        {
            logger_.error("Failed to list offer,  StatusCode : " + restResponse.getStatusCode());
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, restResponse.getStatusMessage());
        }
    }


    /**
     * Retrieves a JSON array from a data source based on the specified tags key.
     *
     * @param tagsKey The key used to identify the JSON array to retrieve.
     * @return The JSON array associated with the given tags key.
     * @throws JSONException if there is an error in processing the JSON data.
     * @throws SystemException if a system error occurs during retrieval.
     * @throws AlepoCustomException if there is a custom exception while processing.
     *
     * @AIGeneratedComment.
     */
    public JSONArray getJSONArray(String tagsKey) throws JSONException, SystemException, AlepoCustomException
    {
        String tags = GetterUtil.getString(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", tagsKey));
        logger_.debug("Key received for offers is " + tagsKey);
        logger_.debug("Tags configured for offers : " + tags);
        String url = null;
        if (operation.equalsIgnoreCase("getAllPCOffers"))
        {
            url = provisioningTargets.getWebServiceEndPoint() + "/offer";
        }
        else
        {
            url = provisioningTargets.getWebServiceEndPoint() + "/offer?tags=" + tags;
        }
        url = addParametersToRestClient(url);
        logger_.debug("Rest URL for call :" + url);
        RestResponse restResponse = restClient.get(url);
        com.liferay.portal.kernel.json.JSONObject responseObject = restResponse.getResponseObject();
        if (restResponse.getStatusCode() == 200 || restResponse.getStatusCode() == 0)
        {
            logger_.debug("List successful : " + restResponse.getStatusMessage());
            return (JSONArray) responseObject.get("data");
        }
        else if (restResponse.getStatusCode() == 400)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING);
        }
        else if (restResponse.getStatusCode() == 401)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE);
        }
        else if (restResponse.getStatusCode() == 404)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_NO_OFFER_FOUND);
        }
        else if (restResponse.getStatusCode() == 500)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_ERROR);
        }
        else
        {
            logger_.error("Failed to list offer,  StatusCode : " + restResponse.getStatusCode());
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST, restResponse.getStatusMessage());
        }
    }


    /**
     * Converts a JSON array into a list of maps based on the given plan index and tag
     * keys. Each map in the list represents a row with key-value pairs relevant to the
     * specified tags.
     *
     * @param jsonArray The JSON array to be converted.
     * @param planIndex The plan index used to filter the data.
     * @param tagsKeys The keys used to extract values from the JSON array.
     * @return A list of maps representing the filtered rows of the JSON array.
     *
     * @AIGeneratedComment.
     */
    public List<Map<String, String>> convertJSONArrayInRowMap(JSONArray jsonArray, long planIndex, String tagsKeys)
            throws JSONException, SystemException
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
                String pcOfferTagArray[] = jsonObject.getString("tags").replace("\"", "").replace("[", "").replace("]", "").split(",");
                for (int i = 0; i < pcOfferTagArray.length; i++)
                {
                    logger_.debug("checking for planToken :: " + planToken + " and pcOfferTag :: " + pcOfferTagArray[i] + " --- result :: "
                            + planToken.contains(pcOfferTagArray[i]));
                    if (planToken.contains(pcOfferTagArray[i]))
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
        logger_.debug(mapObj.size() + " PC offers found!");
        return mapObj;
    }


    /**
     * Converts a JSON array into a list of maps, where each map represents a row with
     * key-value pairs.
     *
     * @param jsonArray The JSON array to be converted into a list of maps.
     * @return A list of maps representing rows of the JSON array.
     * @throws JSONException if there is an error in processing the JSON data.
     * @throws SystemException if a system error occurs during conversion.
     *
     * @AIGeneratedComment.
     */
    public List<Map<String, String>> convertJSONArrayInRowMap(JSONArray jsonArray) throws JSONException, SystemException
    {
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        logger_.debug("offers size in jsonArray:: " + jsonArray.length());
        for (int index = 0; index < jsonArray.length(); index++)
        {
            boolean flag = false;
            Map<String, String> parameterMap = createParameterMap();
            JSONObject jsonObject = jsonArray.getJSONObject(index);
            mapObj = addOfferToParameterMap(mapObj, parameterMap, jsonObject);
        }
        return mapObj;
    }


    /**
     * Adds offer details from a JSON object to a list of parameter maps.
     *
     * @param mapObj The list of parameter maps to which the offer details will be added.
     * @param parameterMap The parameter map that contains the offer details.
     * @param jsonObject The JSON object containing offer data.
     * @return The updated list of parameter maps with the offer details added.
     * @throws JSONException if there is an error in processing the JSON data.
     *
     * @AIGeneratedComment.
     */
    private List<Map<String, String>> addOfferToParameterMap(List<Map<String, String>> mapObj, Map<String, String> parameterMap,
            JSONObject jsonObject) throws JSONException
    {
        logger_.debug("Adding offer - " + jsonObject.getString("name") + " to map");
        parameterMap.put("id", jsonObject.getString("id"));
        parameterMap.put("name", jsonObject.getString("name"));
        parameterMap.put("price", jsonObject.getString("price"));
        parameterMap.put("description", jsonObject.getString("description"));
        parameterMap.put("category", jsonObject.getString("category"));
        parameterMap.put("startDate", jsonObject.getString("startDate"));
        parameterMap.put("endDate", jsonObject.getString("endDate"));
        parameterMap.put("createdAt", jsonObject.getString("createdAt"));
        parameterMap.put("updatedAt", jsonObject.getString("updatedAt"));
        parameterMap.put("features", jsonObject.getString("features"));
        if (jsonObject.getString("tags") != null)
        {
            JSONArray jsonArray = (JSONArray) jsonObject.get("tags");
            logger_.debug("tags - " + jsonArray);
            String[] array = new String[jsonArray.length()];
            for (int i = 0; i < jsonArray.length(); i++)
            {
                array[i] = (String) jsonArray.get(i);
            }
            parameterMap.put("tags", String.join(", ", array));
        }
        mapObj.add(parameterMap);
        return mapObj;
    }


    /**
     * Retrieves a token string associated with the subscriber's plan at the specified
     * index.
     *
     * @param planIndex The index of the subscriber's plan for which to retrieve the
     *            token.
     * @return The token string for the specified plan index.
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
            logger_.error(e.getMessage());
            logger_.error(e.getCause());
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            logger_.error(e.getCause());
        }
        return planTag;
    }


    /**
     * Creates and initializes a map to store parameter key-value pairs.
     *
     * @return A new map instance for storing parameters.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Calculates the cost of points for each item in the provided JSON array based on the
     * specified plan index.
     *
     * @param jsonArray The JSON array containing items for which to calculate point
     *            costs.
     * @param planIndex The index of the plan used for cost calculation.
     * @return A JSON array with updated point costs.
     * @throws SystemException if a system error occurs during calculation.
     * @throws AlepoRollBackException if the calculation must be rolled back due to an
     *             error.
     * @throws JSONException if there is an error in processing the JSON data.
     *
     * @AIGeneratedComment.
     */
    public JSONArray calculatePointCost(JSONArray jsonArray, long planIndex) throws SystemException, AlepoRollBackException, JSONException
    {
        if (RewardPointPoliciesLocalServiceUtil.isRewardPointPolicyDefine(planIndex))
        {
            for (int index = 0; index < jsonArray.length(); index++)
            {
                JSONObject jsonObject = jsonArray.getJSONObject(index);
                Integer pointCost = RewardPointPoliciesLocalServiceUtil.getRewardPointCost(jsonObject.getDouble("price"), planIndex);
                jsonObject.put("pointCost", pointCost.toString());
            }
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_NO_REWARD_POINT_POLICY_DEFINE);
        }
        return jsonArray;
    }


    /**
     * Appends query parameters to the provided URL for the REST client request.
     *
     * @param url The base URL to which query parameters will be added.
     * @return The URL with query parameters appended.
     * @throws AlepoCustomException if there is an issue in processing the URL.
     *
     * @AIGeneratedComment.
     */
    private String addParametersToRestClient(String url) throws AlepoCustomException
    {
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        StringBuilder modifiedUrl = new StringBuilder(url);
        if (ctx != null)
        {
            if (ctx.getKeyparamMap().isEmpty())
            {
                throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_INVALID_DATA_RECEIVED);
            }
            else
            {
                Map<String, Object> keyparamMap = ctx.getKeyparamMap();
                Set<Entry<String, Object>> entrySet = keyparamMap.entrySet();
                for (Entry<String, Object> entry : entrySet)
                {
                    try
                    {
                        if ((!modifiedUrl.toString().contains(StringPool.EQUAL)) && addingKey(entry) && entry.getValue() != null)
                        {
                            modifiedUrl.append(StringPool.QUESTION + (String) entry.getKey() + StringPool.EQUAL
                                    + URLEncoder.encode((String) entry.getValue(), StandardCharsets.UTF_8.toString()));
                        }
                        else if (addingKey(entry) && entry.getValue() != null)
                        {
                            modifiedUrl.append(StringPool.AMPERSAND + (String) entry.getKey() + StringPool.EQUAL
                                    + URLEncoder.encode((String) entry.getValue(), StandardCharsets.UTF_8.toString()));
                        }
                    }
                    catch (Exception e)
                    {
                        logger_.error(e);
                    }
                }
            }
        }
        return modifiedUrl.toString();
        // logger_.trace(restClient);
    }


    /**
     * Determines if the provided entry should be added to the key set.
     *
     * @param entry The entry to evaluate for inclusion.
     * @return True if the entry meets the criteria to be added, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean addingKey(Entry<String, Object> entry)
    {
        return entry.getValue().getClass().getName().equalsIgnoreCase(String.class.getName()) && StringUtils.isNotEmpty((String) entry.getValue())
                && ("name".equalsIgnoreCase(entry.getKey()) || "category".equalsIgnoreCase(entry.getKey())
                        || "createdBy".equalsIgnoreCase(entry.getKey()) || "status".equalsIgnoreCase(entry.getKey())
                        || "startDate".equalsIgnoreCase(entry.getKey()) || "endDate".equalsIgnoreCase(entry.getKey())
                        || "updatedOn".equalsIgnoreCase(entry.getKey()) || "features".equalsIgnoreCase(entry.getKey())
                        || "tags".equalsIgnoreCase(entry.getKey()) || "items".equalsIgnoreCase(entry.getKey())
                        || "price".equalsIgnoreCase(entry.getKey()));
    }
}
