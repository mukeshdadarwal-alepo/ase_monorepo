package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.RestHttpClient;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.servlet.HttpHeaders;
import com.liferay.portal.kernel.servlet.HttpMethods;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The EsimActivationProcessor class handles the activation process of eSIMs.
 *
 * It extends the RequestProcessorAbstract class, inheriting its methods for processing
 * requests. This class is responsible for coordinating the various steps involved in
 * activating an eSIM, such as validating the request, communicating with external APIs,
 * and updating system records.
 *
 * @AIGeneratedComment.
 *
 * @author lovish.kalra
 */
@Component(service = RequestProcessorAbstract.class)
public class EsimActivationProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(EsimActivationProcessor.class);
    private static Map<String, String> esimConfig = ConfUtil.getConfiguration("admin", "", "esim");
    private static ProvisioningTargets provisioningTarget;
    // SMDP Response Status
    private static final String STATUS_EXECUTED_SUCCESS = "Executed-Success";
    private static final String STATUS_EXECUTED_WARNING = "Executed-WithWarning";
    private static final String STATUS_FAILED = "Failed";
    private static final String STATUS_EXPIRED = "Expired";


    /**
     * Constructs an instance of EsimActivationProcessor with the given configuration
     * parameter. The constructor may initialize internal state or perform configuration
     * setup based on the parameter provided.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If an error occurs during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public EsimActivationProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request and returns a DelegateResponse. This method
     * orchestrates the request processing, including creating JSON payloads, setting up
     * API headers, making the API call, and extracting the response.
     *
     * @param ctx The context holding the necessary data for processing the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        JSONObject jsonRequestBody = JSONFactoryUtil.createJSONObject();
        DelegateResponse response = getNewResponseObject();
        String smdpAPI = getConfigurationParamName();
        try
        {
            String apiURL = StringPool.BLANK;
            boolean isEsimLoggingEnable = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("eSim", "enableEsimApisLogging", StringPool.BLANK),
                    false);
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(StringPoolExt.SMDP_SERVER);
            switch (smdpAPI.toLowerCase())
            {
                case "downloadorder" :
                    validateMandatoryParameter(ctx);
                    apiURL = getApiUrl("downloadOrderApiURL");
                    break;
                case "confirmorder" :
                    apiURL = getApiUrl("confirmOrderApiURL");
                    jsonRequestBody.put("matchingId", StringPool.BLANK);
                    break;
                case "releaseprofile" :
                    apiURL = getApiUrl("releaseProfileApiURL");
                    break;
                case "getprofileinfo" :
                    apiURL = getApiUrl("profileInfoApiURL");
                    break;
                case "cancelorder" :
                    apiURL = getApiUrl("cancelOrderApiURL");
                    break;
                case "handledownloadprogressinfo" :
                    apiURL = getApiUrl("handleDownloadProgressInfoApiURL");
                    jsonRequestBody.put("timestamp", getFormattedTimestamp());
                    break;
                case "esimstatechange" :
                    return updateInventory(ctx);
                default :
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.INVALID_ACTION);
                    return response;
            }
            createJSONRequestBody(ctx, jsonRequestBody);
            ctx.setValue("RequestBody", jsonRequestBody);
            logger.info("Request Body sent to SMDP : " + jsonRequestBody);
            if (isEsimLoggingEnable)
            {
                EsimActivityLogProcessor.initiateEsimActivityLog(ctx, jsonRequestBody.toJSONString(), smdpAPI);
            }
            JSONObject jsonResponse = RestHttpClient.invokeRestAPI(apiURL, jsonRequestBody.toJSONString(), HttpMethods.POST, getAPIHeaders());
            // Set response body or error message in delegate response
            createResponse(jsonResponse, response, ctx, smdpAPI);
            //
            if (isEsimLoggingEnable)
            {
                EsimActivityLogProcessor.updateEsimApiResponse(ctx, jsonResponse);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger.error("Failed to process operation " + smdpAPI, e);
            response.setStatus(operation, e);
        }
        catch (NoSuchProvisioningTargetsException | SystemException | IOException e)
        {
            logger.error("Failed to process operation " + smdpAPI, e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        return response;
    }


    /**
     * Validates the mandatory parameters for downloadOrder API required for eSIM
     * activation based on the local inventory configuration. If local inventory is
     * enabled, it checks for ICCID presence. If local inventory is disabled, it checks
     * for profile type presence.
     *
     * @param ctx The DelegateContext containing the request parameters
     * @throws AlepoRollBackException if mandatory parameters are missing: - When local
     *             inventory is enabled: if ICCID is missing or blank - When local
     *             inventory is disabled: if profile type is missing or blank
     */
    private void validateMandatoryParameter(DelegateContext ctx)
    {
        boolean localInventory = GetterUtil
                .getBoolean(ConfUtil.getInstance().getKeyValue("eSim Configurations", "enableLocalInventory", StringPool.BLANK), true);
        if (localInventory)
        {
            if (!ctx.containsKey("iccid") || StringUtils.isBlank(ctx.getStringValue("iccid")))
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, StringPoolExt.ICCID);
            }
        }
        else
        {
            if (!ctx.containsKey("profileType") || StringUtils.isBlank(ctx.getStringValue("profileType")))
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, StringPoolExt.PROFILE_TYPE);
            }
        }
    }


    private void createResponse(JSONObject jsonResponse, DelegateResponse response, DelegateContext ctx, String smdpAPI)
    {
        if (jsonResponse.getInt("statusCode") == HttpURLConnection.HTTP_OK)
        {
            try
            {
                JSONObject responseBody = JSONFactoryUtil.createJSONObject(jsonResponse.getString("responseBody"));
                String status = responseBody.getJSONObject("header").getJSONObject("functionExecutionStatus").getString("status");
                if (STATUS_EXECUTED_SUCCESS.equals(status) || STATUS_EXECUTED_WARNING.equals(status))
                {
                    response.setValue("responseBody", responseBody);
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
                }
                else if (STATUS_FAILED.equals(status) || STATUS_EXPIRED.equals(status))
                {
                    String errorMessage = responseBody.getJSONObject("header").getJSONObject("functionExecutionStatus")
                            .getJSONObject("statusCodeData").getString("message");
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SMDP_REQUEST_FAILED, smdpAPI, errorMessage);
                }
            }
            catch (JSONException e)
            {
                logger.error("Failed to create JSON from SM-DP+ response, " + e.getMessage(), e);
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_CREATE_JSON);
            }
        }
        else
        {
            String errorMessage = extractErrorMessage(jsonResponse);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SMDP_REQUEST_FAILED, smdpAPI, errorMessage);
        }
    }


    /**
     * Constructs the full API URL using the provided API path. This method may append the
     * API path to a base URL, handle URL encoding, and ensure the URL is correctly
     * formatted.
     *
     * @param apiPath The path to the API endpoint.
     * @return The fully constructed API URL.
     *
     * @AIGeneratedComment.
     */
    private String getApiUrl(String apiPath)
    {
        return provisioningTarget.getWebServiceEndPoint() + esimConfig.get(apiPath);
    }


    /**
     * Creates JSON objects required for making an API request based on the provided
     * context. This method uses the DelegateContext to gather necessary data and prepares
     * the JSON payload for the API call.
     *
     * @param ctx The context containing data for the JSON object creation.
     * @param jsonObject
     * @return A JSONObject representing the API request payload.
     *
     * @AIGeneratedComment.
     */
    private void createJSONRequestBody(DelegateContext ctx, JSONObject jsonRequestBody)
    {
        for (String key : esimConfig.get("esimAPIKeys").split(","))
        {
            if (ctx.containsKey(key))
                jsonRequestBody.put(key, ctx.getStringValue(key));
        }
    }


    /**
     * Retrieves the headers required for making API calls. This method typically includes
     * setting up authentication headers or other necessary headers for the API request.
     *
     * @return A map containing the API header key-value pairs.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> getAPIHeaders()
    {
        Map<String, String> headers = new HashMap<String, String>();
        headers.put("functionRequesterIdentifier", "API Requester");
        headers.put("functionCallIdentifier", "UNIVERSAL SERVICE");
        String credentials = provisioningTarget.getWebServiceEndPointUser() + ":" + provisioningTarget.getWebServiceEndPointPassword();
        String encodedCredentials = Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
        headers.put(HttpHeaders.AUTHORIZATION, "Basic " + encodedCredentials);
        headers.put(HttpHeaders.CONTENT_TYPE, "application/json");
        return headers;
    }


    /**
     * Updates the inventory status based on the notification status received from the
     * API.
     *
     * @param ctx The delegate context containing the API request data
     * @return
     * @throws SystemException If there's an error during inventory update
     */
    private DelegateResponse updateInventory(DelegateContext ctx) throws SystemException
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            // Extract the notification status from the request
            String notificationJsonStr = ctx.getStringValue("notificationPointStatus");
            JSONObject notificationJson = JSONFactoryUtil.createJSONObject(notificationJsonStr);
            // Extract status from the notification JSON
            String notificationPointStatus = notificationJson.getString("status");
            logger_.info("notificationPointStatus: " + notificationPointStatus);
            if (StringUtils.isNotEmpty(notificationPointStatus))
            {
                String eid = ctx.getStringValue("eid");
                String iccid = ctx.getStringValue("iccid");
                InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccid);
                if (inventory != null)
                {
                    InventoryState inventoryState = InventoryState.valueOf(notificationPointStatus.toUpperCase());
                    inventory.setEsimStatus(inventoryState.getIntValue());
                    InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                    logger.info("Successfully updated inventory status for EID: " + eid + " / ICCID: " + iccid + " to status: "
                            + notificationPointStatus);
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
                }
                else
                {
                    logger.error("No inventory found for EID: " + eid + " / ICCID: " + iccid);
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVENTORY_IS_UNAVAILABLE);
                }
            }
            else
            {
                logger.error("No notificationPointStatus found in the request");
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVENTORY_IS_UNAVAILABLE);
            }
        }
        catch (JSONException e)
        {
            logger.error("Error while updating esim profile status: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVENTORY_IS_UNAVAILABLE);
        }
        return response;
    }


    private String getFormattedTimestamp()
    {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(new Date().toInstant(), ZoneId.systemDefault());
        ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, ZoneId.of("UTC"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");
        String formattedTimestamp = zonedDateTime.format(formatter);
        return formattedTimestamp;
    }


    private String extractErrorMessage(JSONObject jsonResponse)
    {
        try
        {
            if (jsonResponse.has("responseBody"))
            {
                String responseBody = jsonResponse.getString("responseBody");
                if (StringUtils.isNotBlank(responseBody))
                {
                    JSONObject errorBody = JSONFactoryUtil.createJSONObject(responseBody);
                    if (errorBody.has("message"))
                    {
                        return errorBody.getString("message");
                    }
                    if (errorBody.has("error"))
                    {
                        JSONObject error = errorBody.getJSONObject("error");
                        if (error != null && error.has("message"))
                        {
                            return error.getString("message");
                        }
                        return errorBody.getString("error");
                    }
                    if (errorBody.has("errorMessage"))
                    {
                        return errorBody.getString("errorMessage");
                    }
                }
            }
        }
        catch (JSONException e)
        {
            logger.error("Failed to extract error message from response: " + e.getMessage(), e);
        }
        return StringPool.BLANK;
    }
}
