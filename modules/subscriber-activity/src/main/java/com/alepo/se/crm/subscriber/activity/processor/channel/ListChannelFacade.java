package com.alepo.se.crm.subscriber.activity.processor.channel;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang.StringUtils;


/**
 * The ListChannelFacade class provides a facade pattern implementation for managing
 * channel lists based on operation codes. It encapsulates the complexities of channel
 * list operations and provides a simplified interface to the clients.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ListChannelFacade
{

    final private String operation;
    final private AlepoRESTClient restClient;
    final private ProvisioningTargets provisioningTargets;
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructor for ListChannelFacade that initializes the facade with a specific
     * operation code. The operation code is used to determine the appropriate channel
     * list operations to perform.
     *
     * @param operationCode The operation code that defines the behavior of the channel
     *            list.
     * @throws AlepoCustomException if the operation code leads to an invalid
     *             configuration or operation.
     *
     * @AIGeneratedComment.
     */
    public ListChannelFacade(String operationCode) throws AlepoCustomException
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
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            logger_.error("End point URL is not configured in the provisioning target for restclient is " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e);
        }
    }


    /**
     * Lists all available channels without any specific filtering criteria. This method
     * is used to retrieve a complete list of channels from the data source.
     *
     * @return A JSONArray containing all available channels.
     * @throws AlepoCustomException If an error occurs during channel retrieval.
     *
     * @AIGeneratedComment.
     */
    public JSONArray listChannel() throws AlepoCustomException
    {
        try
        {
            return getJSONArray();
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e.getMessage());
        }
    }


    /**
     * Lists channel information for a specific offer within the given context. This
     * method processes the context to extract relevant offer details and retrieves
     * associated channel information.
     *
     * @param ctx The context containing the offer details.
     * @return A JSONArray of channels associated with the offer in the context.
     * @throws AlepoCustomException If an error occurs while retrieving channel
     *             information.
     *
     * @AIGeneratedComment.
     */
    public JSONArray listChannelByOffer(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            return getJSONData(ctx);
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
     * Retrieves a JSON array using predefined criteria or context. This method abstracts
     * the details of the data source and retrieval process.
     *
     * @return A JSONArray containing the data fetched based on predefined criteria.
     * @throws SystemException If a system-level error occurs during data retrieval.
     * @throws AlepoCustomException If a custom error occurs during processing.
     *
     * @AIGeneratedComment.
     */
    public JSONArray getJSONArray() throws SystemException, AlepoCustomException
    {
        String url = provisioningTargets.getWebServiceEndPoint() + "/item";
        url = addParametersToRestClient(url);
        logger_.debug("Rest URL for call :" + url);
        RestResponse restResponse = restClient.get(url);
        JSONObject responseObject = restResponse.getResponseObject();
        logger_.info("Rest URL after call  responseObject :" + responseObject);
        // JSONArray jsonArray = new JSONArray();
        // jsonArray = restResponse.getResponseArray();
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
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_NO_CHANNEL_FOUND);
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
     * Retrieves JSON data from a specific context, handling encoding and potential
     * exceptions. This method is responsible for fetching and processing JSON data based
     * on the provided context.
     *
     * @param ctx The context from which to retrieve JSON data.
     * @return A JSONArray containing the retrieved JSON data.
     * @throws JSONException If there is an error in processing the JSON data.
     * @throws SystemException If a system-level error occurs during data retrieval.
     * @throws AlepoCustomException If a custom exception occurs during processing.
     * @throws UnsupportedEncodingException If an unsupported encoding is encountered
     *             during data processing.
     *
     * @AIGeneratedComment.
     */
    public JSONArray getJSONData(DelegateContext ctx) throws JSONException, SystemException, AlepoCustomException, UnsupportedEncodingException
    {
        String offerName = ctx.getStringValue("offerName");
        String url = StringPool.BLANK;
        if (StringUtils.isEmpty(offerName))
            url = provisioningTargets.getWebServiceEndPoint() + "/offer";
        else
            url = provisioningTargets.getWebServiceEndPoint() + "/offer?name=" + URLEncoder.encode(offerName, StandardCharsets.UTF_8.toString());
        logger_.debug("Rest URL for call :" + url);
        RestResponse restResponse = restClient.get(url);
        JSONObject responseObject = restResponse.getResponseObject();
        logger_.info("Rest URL after call  responseObject :" + responseObject);
        // JSONArray jsonArray = new JSONArray();
        // jsonArray = restResponse.getResponseArray();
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
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_NO_CHANNEL_FOUND);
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
     * Converts a JSON array into a list of maps, with each map representing a row of
     * data. This method is typically used to convert JSON data into a format suitable for
     * tabular display or further processing.
     *
     * @param jsonArray The JSON array to be converted.
     * @return A list of maps, each representing a row of data derived from the JSON
     *         array.
     * @throws JSONException If there is an error in processing the JSON array.
     * @throws SystemException If a system-level error occurs during the conversion
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<Map<String, String>> convertJSONArrayInRowMap(JSONArray jsonArray) throws JSONException, SystemException
    {
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        logger_.debug("channel size in jsonArray:: " + jsonArray.length());
        for (int index = 0; index < jsonArray.length(); index++)
        {
            boolean flag = false;
            JSONObject jsonObject = jsonArray.getJSONObject(index);
            JSONArray itemListArray = (JSONArray) jsonObject.get("itemList");
            for (int itemindex = 0; itemindex < itemListArray.length(); itemindex++)
            {
                JSONObject itemObject = itemListArray.getJSONObject(itemindex);
                Map<String, String> parameterMap = createParameterMap();
                mapObj = addChannelToParameterMap(mapObj, parameterMap, itemObject);
            }
        }
        return mapObj;
    }


    /**
     * Converts a JSON array of offers into a list of channel data maps. Each offer in the
     * array is transformed into a map of strings representing channel data.
     *
     * @param jsonArray The JSON array containing offer information.
     * @return A list of maps, where each map represents channel data for an offer.
     * @throws JSONException If there is an error in processing the JSON array.
     * @throws SystemException If a system-level error occurs during the conversion
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<Map<String, String>> convertJSONOfferInChannelData(JSONArray jsonArray) throws JSONException, SystemException
    {
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        logger_.debug("offer size in jsonArray:: " + jsonArray.length());
        for (int index = 0; index < jsonArray.length(); index++)
        {
            boolean flag = false;
            JSONObject itemsObject = (JSONObject) jsonArray.getJSONObject(index).get("items");
            Iterator<String> keys = itemsObject.keys();
            while (keys.hasNext())
            {
                String key = keys.next();
                if (key != null)
                {
                    JSONArray itemValue = (JSONArray) itemsObject.get(key);
                    for (int channelindex = 0; channelindex < itemValue.length(); channelindex++)
                    {
                        JSONObject channelObject = itemValue.getJSONObject(channelindex);
                        JSONArray itemListArray = (JSONArray) channelObject.get("itemList");
                        for (int itemindex = 0; itemindex < itemListArray.length(); itemindex++)
                        {
                            JSONObject itemObject = itemListArray.getJSONObject(itemindex);
                            Map<String, String> parameterMap = createParameterMap();
                            mapObj = addChannelToParameterMap(mapObj, parameterMap, itemObject);
                        }
                    }
                }
            }
        }
        return mapObj;
    }


    /**
     * Adds channel information extracted from a JSON object into a list of parameter
     * maps. Each channel is represented by a map and this method enriches the list with
     * additional channel data.
     *
     * @param mapObj The list of parameter maps to which channel information will be
     *            added.
     * @param parameterMap The map representing the current channel's parameters.
     * @param jsonObject The JSON object containing channel data.
     * @return The updated list of parameter maps with added channel information.
     * @throws JSONException If there is an error in processing the JSON object.
     *
     * @AIGeneratedComment.
     */
    private List<Map<String, String>> addChannelToParameterMap(List<Map<String, String>> mapObj, Map<String, String> parameterMap,
            JSONObject jsonObject) throws JSONException
    {
        try
        {
            if (jsonObject.has("name"))
            {
                logger_.debug("Adding channel - " + jsonObject.getString("name") + " to map");
                parameterMap.put("name", jsonObject.getString("name"));
            }
            else
            {
                logger_.debug("Adding channel to map whose name is not configured in PC");
                parameterMap.put("name", "");
            }
            if (jsonObject.has("tags"))
            {
                JSONArray jsonArray = (JSONArray) jsonObject.get("tags");
                String[] array = new String[jsonArray.length()];
                for (int i = 0; i < jsonArray.length(); i++)
                {
                    array[i] = (String) jsonArray.get(i);
                }
                parameterMap.put("tags", String.join(", ", array));
            }
            else
            {
                parameterMap.put("tags", "");
            }
            if (jsonObject.has("imageData"))
            {
                parameterMap.put("imageData", jsonObject.getString("imageData"));
            }
            else
            {
                parameterMap.put("imageData", "");
            }
            if (jsonObject.has("description"))
            {
                parameterMap.put("description", jsonObject.getString("description"));
            }
            else
            {
                parameterMap.put("description", "");
            }
            mapObj.add(parameterMap);
            return mapObj;
        }
        catch (Exception e)
        {
            logger_.error(e);
            return mapObj;
        }
    }


    /**
     * Creates a map of query parameters to be used in a REST client request. This map is
     * constructed based on specific rules and may include default values.
     *
     * @return A map containing query parameters as key-value pairs.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Appends query parameters to the given URL for the REST client request. The method
     * constructs the final URL by encoding and attaching the parameters.
     *
     * @param url The base URL to which query parameters will be appended.
     * @return The final URL with query parameters.
     * @throws AlepoCustomException If there is an error during parameter encoding or URL
     *             construction.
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
                    if ((!modifiedUrl.toString().contains(StringPool.EQUAL)) && addingKey(entry) && entry.getValue() != null)
                    {
                        modifiedUrl.append(StringPool.QUESTION + (String) entry.getKey() + StringPool.EQUAL + (String) entry.getValue());
                    }
                    else if (addingKey(entry) && entry.getValue() != null)
                    {
                        modifiedUrl.append(StringPool.AMPERSAND + (String) entry.getKey() + StringPool.EQUAL + (String) entry.getValue());
                    }
                }
            }
        }
        return modifiedUrl.toString();
        // logger_.trace(restClient);
    }


    /**
     * Determines if a key-value pair should be added to a collection based on custom
     * logic.
     *
     * @param entry The key-value pair to be evaluated for addition.
     * @return True if the entry satisfies the criteria and should be added, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean addingKey(Entry<String, Object> entry)
    {
        return entry.getValue().getClass().getName().equalsIgnoreCase(String.class.getName()) && StringUtils.isNotEmpty((String) entry.getValue())
                && ("name".equalsIgnoreCase(entry.getKey()) || "tags".equalsIgnoreCase(entry.getKey())
                        || "description".equalsIgnoreCase(entry.getKey()));
    }
}
