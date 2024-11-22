package com.alepo.se.crm.provisioning.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.CorrelationIdsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;


/**
 * The ExternalRestCall class is responsible for facilitating RESTful communication with
 * external provisioning systems.
 *
 * It encapsulates the logic for authenticating, making REST calls, and processing
 * responses from external services. This class is typically used by provisioning
 * workflows to interact with systems outside of the Alepo ecosystem.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExternalRestCall
{

    SimpleDateFormat crmdateFormatter = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
    SimpleDateFormat crmTimeFormatter = new SimpleDateFormat("HH:mm:ss");
    SimpleDateFormat sessionDateFormatter = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat aaadateFormatter = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
    private final Log logger = LogFactoryUtil.getLog(this.getClass());
    private AlepoRESTClient alepoRest = null;
    Map<String, String> configMap = ConfUtil.getConfiguration("admin", "", "convertDateFormatAAACRM");
    String authType;


    /**
     * Constructs a new ExternalRestCall instance with the specified authentication type.
     * The authentication type is used to configure the REST client for secure
     * communication with external services.
     *
     * @param authType The type of authentication to use for the REST client.
     *
     * @AIGeneratedComment.
     */
    public ExternalRestCall(String authType)
    {
        this.authType = authType;
    }


    /**
     * Processes a request to provision targets within the delegate context. This method
     * orchestrates the overall provisioning flow, handling any necessary REST calls and
     * returning a DelegateResponse indicating the outcome.
     *
     * @param ctx The delegate context containing environmental data for the request.
     * @param provisioningTargets The provisioning targets to be provisioned.
     * @return A DelegateResponse object encapsulating the result of the provisioning
     *         process.
     * @throws AlepoCustomException If an error occurs during the provisioning process.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processRequest(DelegateContext ctx, ProvisioningTargets provisioningTargets) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        JSONObject jsonObj = JSONFactoryUtil.createJSONObject();
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        try
        {
            String resourceURL = ctx.getStringValue("resourceURL");
            logger.info("resourceURL:" + resourceURL);
            if (StringUtils.isNotBlank(resourceURL))
            {
                jsonObj = (JSONObject) processRestCall(ctx, provisioningTargets);
                String responseJson = jsonObj.getString("response");
                logger.info("responseJson:" + responseJson);
                if (StringUtils.isNotBlank(responseJson))
                {
                    JSONObject responseJsonObj = JSONFactoryUtil.createJSONObject();
                    try
                    {
                        responseJsonObj = JSONFactoryUtil.createJSONObject(responseJson);
                    }
                    catch (com.liferay.portal.kernel.json.JSONException e1)
                    {
                        e1.printStackTrace();
                    }
                    if (resourceURL.equalsIgnoreCase("sessions"))
                    {
                        responseJson = "onlinesessions";
                    }
                    else if (resourceURL.equalsIgnoreCase("accountingLogs"))
                    {
                        responseJson = "accountingLogs";
                    }
                    else if (resourceURL.equalsIgnoreCase("authenticationLogs"))
                    {
                        responseJson = "authenticationLogs";
                    }
                    else
                    {
                        responseJson = resourceURL;
                    }
                    JSONArray jsonArr = responseJsonObj.getJSONArray(responseJson);
                    logger.info("responseJsonResource:" + jsonArr);
                    if (jsonArr != null)
                    {
                        for (int jsonIndex = 0; jsonIndex < jsonArr.length(); jsonIndex++)
                        {
                            Map<String, String> parameterMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
                            JSONObject jsonSubObj = jsonArr.getJSONObject(jsonIndex);
                            Iterator<String> jsonSubObjIter = jsonSubObj.keys();
                            while (jsonSubObjIter.hasNext())
                            {
                                String key = jsonSubObjIter.next();
                                String Value = jsonSubObj.getString(key);
                                if (configMap.containsKey(key))
                                {
                                    try
                                    {
                                        if (configMap.get(key).equalsIgnoreCase("yyyy-MM-dd"))
                                        {
                                            Value = sessionDateFormatter.format(aaadateFormatter.parse(Value));
                                        }
                                        else if (configMap.get(key).equalsIgnoreCase("dd-MMM-yyyy HH:mm:ss"))
                                        {
                                            Value = crmdateFormatter.format(aaadateFormatter.parse(Value));
                                        }
                                        else if (configMap.get(key).equalsIgnoreCase("HH:mm:ss"))
                                        {
                                            Value = crmTimeFormatter.format(aaadateFormatter.parse(Value));
                                        }
                                    }
                                    catch (ParseException e)
                                    {
                                        logger.error(e);
                                    }
                                }
                                parameterMap.put(key, Value);
                            }
                            try
                            {
                                String subscriberID = parameterMap.get("userId");
                                long SubscriberIndex = SubscriberLocalServiceUtil.getSubscriber(subscriberID).getSubscriberIndex();
                                parameterMap.put("userIndex", String.valueOf(SubscriberIndex));
                            }
                            catch (Exception e1)
                            {
                                logger.error(e1);
                            }
                            Map<String, String> defaultValueconfigMap = ConfUtil.getConfiguration("admin", "", resourceURL);
                            for (Entry<String, String> defaultKeyValue : defaultValueconfigMap.entrySet())
                            {
                                String defaultKey = defaultKeyValue.getKey();
                                String defaultValue = defaultKeyValue.getValue();
                                if (defaultValue.startsWith("Param."))
                                {
                                    String defaultkey = defaultValue.replaceAll("Param.", "");
                                    defaultValue = parameterMap.get(defaultkey);
                                }
                                if (defaultKey.equalsIgnoreCase("productIndex"))
                                {
                                    try
                                    {
                                        String subscriberID = parameterMap.get("userId");
                                        long productIndex = SubscriberLocalServiceUtil.getSubscriber(subscriberID).getProductIndex();
                                        defaultValue = String.valueOf(productIndex);
                                    }
                                    catch (Exception e1)
                                    {
                                        logger.error(e1);
                                    }
                                }
                                if (defaultKey.equalsIgnoreCase("hotLineStatus"))
                                {
                                    try
                                    {
                                        String subscriberID = parameterMap.get("userId");
                                        int hotLineStatus = SubscriberLocalServiceUtil.getSubscriber(subscriberID).getHotLineStatus();
                                        defaultValue = String.valueOf(hotLineStatus);
                                    }
                                    catch (Exception e1)
                                    {
                                        logger.error(e1);
                                    }
                                }
                                if (defaultValue.startsWith("Formula."))
                                {
                                    String[] arg = defaultValue.replaceAll("Formula.", "").split(" ");
                                    String firstArgValue = parameterMap.get(arg[0]);
                                    String expression = arg[1];
                                    String secondArgValue = parameterMap.get(arg[2]);
                                    if (defaultKey.equalsIgnoreCase("from"))
                                    {
                                        try
                                        {
                                            java.util.Date acctdate = crmdateFormatter.parse(firstArgValue);
                                            Calendar acctdateCal = Calendar.getInstance();
                                            logger.info("acctdate=" + acctdate);
                                            acctdateCal.setTime(acctdate);
                                            logger.info("acctdateCal=" + acctdateCal.getTime());
                                            if (expression.equalsIgnoreCase("-"))
                                            {
                                                acctdateCal.add(Calendar.SECOND, -Integer.parseInt(secondArgValue));
                                            }
                                            else
                                            {
                                                acctdateCal.add(Calendar.SECOND, Integer.parseInt(secondArgValue));
                                            }
                                            logger.info("acctdateCal=" + acctdateCal.getTime());
                                            defaultValue = crmdateFormatter.format(acctdateCal.getTime());
                                        }
                                        catch (Exception e)
                                        {
                                            logger.error(e);
                                        }
                                    }
                                    else if (defaultKey.equalsIgnoreCase("sessionTime"))
                                    {
                                        try
                                        {
                                            Calendar acctdateCal = Calendar.getInstance();
                                            java.util.Date currentDate = acctdateCal.getTime();
                                            logger.info("currentDate=" + currentDate);
                                            if (!arg[0].equals("CurrentDate"))
                                            {
                                                currentDate = crmdateFormatter.parse(firstArgValue);
                                            }
                                            java.util.Date startdatetime = crmdateFormatter.parse(secondArgValue);
                                            logger.info("startdatetime=" + startdatetime);
                                            acctdateCal.setTimeInMillis(currentDate.getTime() - startdatetime.getTime());
                                            defaultValue = crmTimeFormatter.format(acctdateCal.getTime());
                                        }
                                        catch (Exception e)
                                        {
                                            logger.error(e);
                                        }
                                    }
                                }
                                parameterMap.put(defaultKey, defaultValue);
                            }
                            mapObj.add(parameterMap);
                        }
                    }
                    response.setValue("response", responseJsonObj);
                    response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
                }
            }
            else
            {
                throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING);
            }
        }
        catch (SecurityException secur)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, secur, secur.getMessage());
        }
        catch (IllegalArgumentException illArg)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), AdminErrorCodes.KEY_CONFIG_PARAM_MISSING, illArg, illArg.getMessage());
        }
        catch (AlepoCustomException oException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), oException.getErrorKey(), oException, oException.getMessage());
        }
        return response;
    }


    /**
     * Retrieves the current AlepoRESTClient instance used for making REST calls. This
     * method provides access to the REST client for other components that may need it.
     *
     * @return The current AlepoRESTClient instance.
     *
     * @AIGeneratedComment.
     */
    public AlepoRESTClient getAlepoRest()
    {
        return alepoRest;
    }


    /**
     * Sets the AlepoRESTClient instance to be used for making REST calls. This method
     * allows for the REST client to be swapped or updated at runtime.
     *
     * @param alepoRest The AlepoRESTClient instance to set.
     *
     * @AIGeneratedComment.
     */
    public void setAlepoRest(AlepoRESTClient alepoRest)
    {
        this.alepoRest = alepoRest;
    }


    /**
     * Retrieves an authenticated AlepoRESTClient instance for the given provisioning
     * targets. This method ensures that the client is properly authenticated to
     * communicate with the targets.
     *
     * @param provisioningTargets The provisioning targets to authenticate against.
     * @return An authenticated AlepoRESTClient instance.
     *
     * @AIGeneratedComment.
     */
    private AlepoRESTClient getAuthClient(ProvisioningTargets provisioningTargets)
    {
        alepoRest = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
        return alepoRest;
    }


    /**
     * Processes REST calls to the provisioning targets using the provided delegate
     * context. It handles the communication with external systems and returns the
     * response as a JSONObject.
     *
     * @param ctx The delegate context containing environmental data for the request.
     * @param provisioningTargets The provisioning targets to which the REST call will be
     *            made.
     * @return A JSONObject representing the response from the provisioning target.
     * @throws AlepoCustomException If there is an issue with processing the REST call.
     *
     * @AIGeneratedComment.
     */
    public JSONObject processRestCall(DelegateContext ctx, ProvisioningTargets provisioningTargets) throws AlepoCustomException
    {
        alepoRest = getAuthClient(provisioningTargets);
        JSONObject json = JSONFactoryUtil.createJSONObject();
        RestResponse response = new RestResponse(9001, "Status Not Set");
        String queryParameters = "";
        // http://172.16.101.106:8009/aaa-ems/v10.0/sessions/?externalSystem=AAA&FilterByUserId=Jack&methodType=get&process_dateStamp=09-Nov-2016
        // 18:23:23&resourceURL=sessions/&UserId=Jack
        String operation = ctx.getOperationCode();
        String methodType = ctx.getStringValue("methodType");
        logger.debug("methodType : " + methodType);
        if (methodType == null)
        {
            methodType = "";
            queryParameters = "/" + ctx.getStringValue("subscriberId");
        }
        String resourceURL = ctx.getStringValue("resourceURL");
        if (resourceURL.contains("{subscriberId}"))
        {
            resourceURL = resourceURL.replace("{subscriberId}", ctx.getStringValue("subscriberId"));
        }
        logger.debug("resourceURL : " + resourceURL);
        // resourceURL can be sessions/authenticationlog/ or sessions/authenticationlog/
        // or sessions/onlinesessions/ etc
        if (methodType.equalsIgnoreCase("get"))
        {
            queryParameters = StringPool.QUESTION;
            Map<String, Object> requestMap = ctx.getKeyparamMap();
            for (Entry<String, Object> entry : requestMap.entrySet())
            {
                if (!entry.getKey().equalsIgnoreCase("process_dateStamp") && !entry.getKey().equalsIgnoreCase("resourceURL")
                        && !entry.getKey().equalsIgnoreCase("externalSystem") && !entry.getKey().equalsIgnoreCase("entity")
                        && !entry.getKey().equalsIgnoreCase("methodType") && !entry.getKey().equalsIgnoreCase("newUserId"))
                {
                    String urlEncodedValue = (String) entry.getValue();
                    try
                    {
                        if (entry.getKey().equalsIgnoreCase("fromdate") || entry.getKey().equalsIgnoreCase("todate"))
                        {
                            urlEncodedValue = aaadateFormatter.format(crmdateFormatter.parse(urlEncodedValue));
                        }
                        urlEncodedValue = URLEncoder.encode(urlEncodedValue, "UTF-8");
                    }
                    catch (Exception e)
                    {
                        logger.error(e);
                        throw new AlepoCustomException(operation,
                                "Invalid Date Format: " + entry.getKey() + ".. Date Format allowed dd-MMM-yyyy HH:mm:ss",
                                "Invalid Date Format: " + entry.getKey() + ".. Date Format allowed dd-MMM-yyyy HH:mm:ss");
                    }
                    if (queryParameters.equals(StringPool.QUESTION))
                    {
                        queryParameters = queryParameters + entry.getKey() + StringPool.EQUAL + urlEncodedValue;
                    }
                    else
                    {
                        queryParameters = queryParameters + StringPool.AMPERSAND + entry.getKey() + StringPool.EQUAL + urlEncodedValue;
                    }
                }
            }
        }
        if (ctx.getOperationCode().equalsIgnoreCase("terminateSession") || ctx.getOperationCode().equalsIgnoreCase("dropSession"))
        {
            if (ctx.containsKey("subscriberId"))
            {
                queryParameters = "/userid/" + ctx.getStringValue("subscriberId");
            }
            else if (ctx.containsKey("aleposessionid"))
            {
                queryParameters = "/aleposessionid/" + ctx.getStringValue("aleposessionid");
            }
        }
        if (ctx.getOperationCode().equalsIgnoreCase("AccountInformationChanged") && ctx.containsKey("newUserId"))
        {
            String externalSystemId = ctx.getStringValue("subscriberId");
            logger.debug("ExternalSystemId  : " + externalSystemId);
            try
            {
                // TODO:CRM - List result to be checked
                List<Object> list = (List) CorrelationIdsLocalServiceUtil.dynamicQuery(
                        CorrelationIdsLocalServiceUtil.dynamicQuery().add(RestrictionsFactoryUtil.eq("externalSystemId", externalSystemId)));
                logger.debug("list of correlations Id : " + list);
                if (!list.isEmpty())
                {
                    CorrelationIds correlationIds = (CorrelationIds) list.get(0);
                    correlationIds.setExternalSystemId(ctx.getStringValue("newUserId"));
                    CorrelationIdsLocalServiceUtil.updateCorrelationIds(correlationIds);
                    logger.debug("Transaction Index : " + correlationIds.getServiceTransactionIndex());
                    logger.debug("updated ExternalSystemId  : " + correlationIds.getExternalSystemId());
                }
            }
            catch (SystemException e1)
            {
                logger.error(e1.getMessage());
                logger.debug(e1);
            }
            queryParameters = "/" + ctx.getStringValue("subscriberId");
            String getUserUrl = provisioningTargets.getWebServiceEndPoint() + "users" + queryParameters;
            response = alepoRest.get(getUserUrl);
            Integer userindex = 0;
            try
            {
                userindex = GetterUtil.getInteger(response.getResponseObject().get("userIndex"));
                resourceURL = resourceURL + "/userindex/" + userindex + "/userid";
            }
            catch (JSONException e)
            {
                logger.error(e.getMessage());
                logger.debug(e);
            }
            queryParameters = "/" + ctx.getStringValue("newUserId");
        }
        if (ctx.getOperationCode().equalsIgnoreCase("AccountInformationChanged") && !ctx.containsKey("newUserId"))
        {
            logger.debug("Operation successful.");
            response.setStatusCode(0);
            response.setStatusMessage("Operation successful.");
            json.put("response", response.getResponseObject().toString());
            return json;
        }
        String url = provisioningTargets.getWebServiceEndPoint() + resourceURL + queryParameters;
        logger.debug("Updated Rest URL : " + url);
        try
        {
            if (alepoRest != null)
            {
                alepoRest.addParameter("", "");
                if (methodType != null)
                {
                    if (methodType.equalsIgnoreCase("put"))
                    {
                        response = alepoRest.put(url);
                    }
                    else if (methodType.equalsIgnoreCase("post"))
                    {
                        response = alepoRest.post(url);
                    }
                    else if (methodType.equalsIgnoreCase("delete"))
                    {
                        response = alepoRest.delete(url);
                    }
                    else if (methodType.equalsIgnoreCase("get"))
                    {
                        response = alepoRest.get(url);
                    }
                    else
                    {
                        response = alepoRest.get(url);
                    }
                }
            }
            else
            {
                logger.info("Alepo Rest client obj is null.");
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
            logger.warn("Exception In Generic:" + e.getMessage());
        }
        int statusCode = response.getStatusCode();
        logger.debug("statusCode : " + statusCode);
        String statusMessage = "";
        statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK).replace("YYYYMMDD HH:MM:SS", "dd-MMM-yyyy HH:mm:ss");
        logger.debug("statusMessage : " + statusMessage);
        if (statusCode == 200 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
            logger.debug("Operation successful : " + statusMessage);
            response.setStatusCode(0);
            json.put("response", response.getResponseObject().toString());
        }
        else if (statusCode == 400)
        {
            throw new AlepoCustomException(operation, statusMessage, statusMessage);
        }
        else if (statusCode == 401)
        {
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_AUTHENTICATION_FAILURE, statusMessage);
        }
        else if (statusCode == 404)
        {
            throw new AlepoCustomException(operation, statusMessage, statusMessage);
        }
        else if (statusCode == 500)
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST, statusMessage);
        }
        else
        {
            logger.error("Failed to process rest call StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_FAILED, statusMessage);
        }
        return json;
    }
}