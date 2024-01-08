package com.alepo.se.crm.subscriber.activity.porcessor.packageitem;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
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

import com.liferay.portal.kernel.exception.SystemException;


public class ListPCPackageItemFacade
{

    final private String operation;
    final private AlepoRESTClient restClient;
    final private ProvisioningTargets provisioningTargets;
    private Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public ListPCPackageItemFacade(String operationCode) throws AlepoCustomException
    {
        this.operation = operationCode;
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PCGateWay");
            // TODO: resolve compilaiton issues
            restClient = null;
            // ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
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
