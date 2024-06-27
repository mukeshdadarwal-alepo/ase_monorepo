package com.alepo.se.crm.subscriber.activity.processor.packageitem;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;


/**
 * The ListPCPackageItemFacade class provides functionality to list package items within
 * the Alepo system. It serves as a facade to abstract the complexities involved in
 * retrieving and formatting package-related data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ListPCPackageItemFacade
{

    final private String operation;
    final private AlepoRESTClient restClient;
    final private ProvisioningTargets provisioningTargets;
    private Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructs a new ListPCPackageItemFacade with the specified operation code. This
     * constructor initializes the facade object for handling package item listing
     * operations, throwing an AlepoCustomException if initialization fails.
     *
     * @param operationCode The operation code to initialize the facade with.
     * @throws AlepoCustomException If a custom exception related to Alepo systems occurs
     *             during initialization.
     *
     * @AIGeneratedComment.
     */
    public ListPCPackageItemFacade(String operationCode) throws AlepoCustomException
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
     * Lists channels associated with a given offer by package name. This method queries
     * the system for channels related to the specified offer package and returns them as
     * a JSONArray.
     *
     * @param packagename The name of the package whose associated channels are to be
     *            listed.
     * @return A JSONArray containing the channels associated with the specified offer
     *         package.
     * @throws AlepoCustomException If a custom exception related to Alepo systems occurs.
     *
     * @AIGeneratedComment.
     */
    public JSONArray listChannelByOffer(String packagename) throws AlepoCustomException
    {
        try
        {
            return getJSONData(packagename);
        }
        catch (JSONException | UnsupportedEncodingException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e.getMessage());
        }
    }


    /**
     * Retrieves JSON data for a given package name. This method fetches and formats the
     * JSON data associated with the specified package, throwing relevant exceptions if
     * issues occur.
     *
     * @param packagename The name of the package for which JSON data is requested.
     * @return A JSONArray containing the JSON data for the specified package.
     * @throws AlepoCustomException If a custom exception related to Alepo systems occurs.
     * @throws UnsupportedEncodingException If the character encoding is not supported.
     * @throws JSONException If there is an error processing the JSON data.
     *
     * @AIGeneratedComment.
     */
    public JSONArray getJSONData(String packagename) throws AlepoCustomException, UnsupportedEncodingException, JSONException
    {
        String url = provisioningTargets.getWebServiceEndPoint() + "/offer?name=" + URLEncoder.encode(packagename, StandardCharsets.UTF_8.toString());
        logger_.debug("Rest URL for call :" + url);
        RestResponse restResponse = restClient.get(url);
        JSONObject responseObject = restResponse.getResponseObject();
        logger_.info("Rest URL after call  responseObject :" + responseObject);
        if (restResponse.getStatusCode() == 200 || restResponse.getStatusCode() == 0)
        {
            logger_.debug("List successful : " + restResponse.getStatusMessage());
            return responseObject.getJSONArray("data");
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
     * Converts a JSON array of offer data into a JSON object formatted for channel data.
     * This method processes the input JSON array and structures it into a JSON object
     * that is compatible with the expected channel data format.
     *
     * @param jsonArray The JSON array containing offer data to be converted.
     * @return The JSON object representing channel data after conversion.
     *
     * @AIGeneratedComment.
     */
    public JSONObject convertJSONOfferInChannelData(JSONArray jsonArray)
    {
        logger_.debug("JSONArray size : " + jsonArray.length());
        JSONObject itemsObjectRes = JSONFactoryUtil.createJSONObject();
        try
        {
            for (int index = 0; index < jsonArray.length(); index++)
            {
                JSONObject itemsObject = (JSONObject) jsonArray.getJSONObject(index).get("items");
                Iterator<String> keys = itemsObject.keys();
                while (keys.hasNext())
                {
                    String key = keys.next();
                    if (key != null)
                    {
                        JSONArray itemValue = (JSONArray) itemsObject.get(key);
                        JSONArray itemValueRes = JSONFactoryUtil.createJSONArray();
                        for (int itemListIndex = 0; itemListIndex < itemValue.length(); itemListIndex++)
                        {
                            JSONObject itemListObj = itemValue.getJSONObject(itemListIndex);
                            JSONObject itemListObjRes = JSONFactoryUtil.createJSONObject();
                            JSONArray itemListArray = (JSONArray) itemListObj.get("itemList");
                            JSONArray itemListArrayRes = JSONFactoryUtil.createJSONArray();
                            for (int channelIndex = 0; channelIndex < itemListArray.length(); channelIndex++)
                            {
                                JSONObject channelObj = itemListArray.getJSONObject(channelIndex);
                                JSONObject channelObjRes = addKeyValues(channelObj);
                                itemListArrayRes.put(channelObjRes);
                            }
                            itemListObjRes.put("itemList", itemListArrayRes);
                            itemListObjRes.put("label", itemListObj.get("label"));
                            itemValueRes.put(itemListObjRes);
                        }
                        itemsObjectRes.put(key, itemValueRes);
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger_.error("ERROR while creating JSONObject " + e);
        }
        return itemsObjectRes;
    }


    /**
     * Adds key-value pairs to the provided JSON object representing a channel. This
     * method is typically used to enrich the channel object with additional data before
     * it is processed or sent to another system component.
     *
     * @param channelObj The JSON object to which key-value pairs will be added.
     * @return The enriched JSON object with the added key-value pairs.
     *
     * @AIGeneratedComment.
     */
    private JSONObject addKeyValues(JSONObject channelObj)
    {
        JSONObject channelObjRes = JSONFactoryUtil.createJSONObject();
        try
        {
            if (channelObj.has("name"))
            {
                channelObjRes.put("name", channelObj.getString("name"));
            }
            else
            {
                channelObjRes.put("name", "");
            }
            if (channelObj.has("imageData"))
            {
                channelObjRes.put("imageData", channelObj.getString("imageData"));
            }
            else
            {
                channelObjRes.put("imageData", "");
            }
            if (channelObj.has("unitprice"))
            {
                channelObjRes.put("unitprice", channelObj.getString("unitprice"));
            }
            else
            {
                channelObjRes.put("unitprice", "");
            }
            if (channelObj.has("tags"))
            {
                JSONArray jsonArray = (JSONArray) channelObj.get("tags");
                String[] array = new String[jsonArray.length()];
                for (int i = 0; i < jsonArray.length(); i++)
                {
                    array[i] = (String) jsonArray.get(i);
                }
                channelObjRes.put("tags", String.join(", ", array));
            }
            else
            {
                channelObjRes.put("tags", "");
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        return channelObjRes;
    }
}
