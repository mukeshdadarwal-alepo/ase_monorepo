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
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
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
import org.apache.log4j.MDC;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;

// TODO: Auto-generated Javadoc
/**
 * The class ListOfferFacade lists the offers and allows to process the offers for a
 * subscriber.
 */
public class ListOfferFacade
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
     * Instantiates a new list of offer facade.
     * 
     * @param operationCode the operation code
     * @throws AlepoCustomException the alepo custom exception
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
     * Lists the data pass offers.
     * 
     * @param tagsKey the tags key
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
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
     * Lists the PC offer features by offer id.
     * 
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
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


    private JSONObject getDataJSONData(String offerIdStrings)
            throws JSONException, SystemException, AlepoCustomException, UnsupportedEncodingException
    {
        String offerId = offerIdStrings.replace(" ", "%20");
        String getOfferURL = StringPool.BLANK;
        getOfferURL = provisioningTargets.getWebServiceEndPoint() + "/offer/id/" + offerId + StringPool.QUESTION + "childOffer" + StringPool.EQUAL
                + "active" + StringPool.AMPERSAND + "transactionId" + StringPool.EQUAL + UIHelper.getNonNullStringValue(MDC.get("RequestId"));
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
     * Fetches the offer according to defined tags and returns a JSON Array.
     * 
     * @param tagsKey the tags key
     * @return JSONArray
     * @throws JSONException the JSON exception
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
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
     * Converts and returns the list of row map.
     * 
     * @param jsonArray the json array
     * @return the list row map
     * @throws JSONException the JSON exception
     * @throws SystemException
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
     * Creates the parameter map.
     * 
     * @return the map
     */
    private Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }


    /**
     * Calculates and adds point cost in JSON array.
     * 
     * @param jsonArray the json array
     * @param planIndex the plan index
     * @return the JSON array
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws JSONException the JSON exception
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
