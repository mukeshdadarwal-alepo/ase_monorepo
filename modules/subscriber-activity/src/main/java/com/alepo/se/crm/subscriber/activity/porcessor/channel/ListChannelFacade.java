package com.alepo.se.crm.subscriber.activity.porcessor.channel;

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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


// TODO: Auto-generated Javadoc
/**
 * The class ListChannelFacade list the channels
 */
public class ListChannelFacade
{

    /** The operation. */
    final private String operation;
    /** The rest client. */
    final private AlepoRESTClient restClient;
    /** The provisioning targets. */
    final private ProvisioningTargets provisioningTargets;
    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Instantiates a new list of channels facade.
     * 
     * @param operationCode the operation code
     * @throws AlepoCustomException the alepo custom exception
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
     * Lists the data pass channels.
     * 
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public JSONArray listChannel() throws AlepoCustomException
    {
        try
        {
            return getJSONArray();
        }
        catch (JSONException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred while parsing response " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_CHANNEL_LIST, e.getMessage());
        }
    }


    /**
     * Lists the data pass channels by offer.
     * 
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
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
     * Fetches the channels and returns a JSON Array.
     * 
     * @return JSONArray
     * @throws JSONException the JSON exception
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
     */
    public JSONArray getJSONArray() throws JSONException, SystemException, AlepoCustomException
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
     * Fetches the channels and returns a JSON Array.
     * 
     * @return JSONArray
     * @throws JSONException the JSON exception
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
     * @throws UnsupportedEncodingException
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
     * Creates the parameter map.
     * 
     * @return the map
     */
    private Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Adds the parameters to rest client.
     * 
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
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


    private boolean addingKey(Entry<String, Object> entry)
    {
        return entry.getValue().getClass().getName().equalsIgnoreCase(String.class.getName()) && StringUtils.isNotEmpty((String) entry.getValue())
                && ("name".equalsIgnoreCase(entry.getKey()) || "tags".equalsIgnoreCase(entry.getKey())
                        || "description".equalsIgnoreCase(entry.getKey()));
    }
}
