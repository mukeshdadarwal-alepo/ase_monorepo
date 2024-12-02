package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.RestHttpClient;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSON;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.servlet.HttpHeaders;
import com.liferay.portal.kernel.servlet.HttpMethods;
import com.liferay.portal.kernel.util.GetterUtil;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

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
    static Map<String, String> esimConfig = ConfUtil.getConfiguration("admin", "", "esim");
    ProvisioningTargets provisioningTarget = null;
    static String smdpServerURL = StringPool.BLANK;
    JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
    static String esimAPIKeys = esimConfig.get("esimAPIKeys");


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
        DelegateResponse response = getNewResponseObject();
        String configParameters = getConfigurationParamName();
        try
        {            
            boolean isEsimLoggingEnable = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyFromValue("admin", "esim", "enableEsimApisLogging"),
                    false);
            String apiURL = StringPool.BLANK;
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(StringPoolExt.SMDP_SERVER);
            smdpServerURL = provisioningTarget.getWebServiceEndPoint();
            if (configParameters.equalsIgnoreCase("downloadorder"))
            {
                apiURL = getApiUrl("downloadOrderApiURL");
            }
            else if (configParameters.equalsIgnoreCase("confirmorder"))
            {
                apiURL = getApiUrl("confirmOrderApiURL");
                jsonObject.put("releaseFlag", false);
            }
            else if (configParameters.equalsIgnoreCase("releaseprofile"))
            {
                apiURL = getApiUrl("releaseProfileApiURL");
            }
            else if (configParameters.equalsIgnoreCase("getprofileinfo"))
            {
                apiURL = getApiUrl("profileInfoApiURL");
            }
            else if (configParameters.equalsIgnoreCase("cancelorder"))
            {
                apiURL = getApiUrl("cancelOrderApiURL");
            }
            else if (configParameters.equalsIgnoreCase("handledownloadprogressinfo"))
            {
                apiURL = getApiUrl("handleDownloadProgressInfoApiURL");
                LocalDateTime localDateTime = LocalDateTime.ofInstant(new Date().toInstant(), ZoneId.systemDefault());
                ZonedDateTime zonedDateTime = ZonedDateTime.of(localDateTime, ZoneId.of("UTC"));
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");
                String formattedTimestamp = zonedDateTime.format(formatter);
                // Added the formatted timestamp representing the current date and time in
                // UTC with the key "timestamp"
                jsonObject.put("timestamp", formattedTimestamp);
            }
            else if (configParameters.equalsIgnoreCase("esimStateChange"))
            {
                return updateInventory(ctx);

            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.INVALID_ACTION);
                return response;
            }
            jsonObject = createJSONObjects(ctx);
            ctx.setValue("RequestBody", jsonObject);
            logger.info("Request Body sent to SMDP : " + jsonObject);
            if (isEsimLoggingEnable)
                EsimActivityLogProcessor.initiateEsimActivityLog(ctx, jsonObject.toJSONString(), configParameters);
            JSONObject apiResponse = RestHttpClient.invokeRestAPI(apiURL, jsonObject.toJSONString(), HttpMethods.POST, getAPIHeaders());
            response = extractAPIResponse(apiResponse, response, ctx);
            if (isEsimLoggingEnable)
                EsimActivityLogProcessor.updateEsimApiResponse(ctx, apiResponse);
        }
        catch (NoSuchProvisioningTargetsException | SystemException | IOException e)
        {
            e.printStackTrace();
        }
        return response;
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
        return smdpServerURL + esimConfig.get(apiPath);
    }


    /**
     * Creates JSON objects required for making an API request based on the provided
     * context. This method uses the DelegateContext to gather necessary data and prepares
     * the JSON payload for the API call.
     *
     * @param ctx The context containing data for the JSON object creation.
     * @return A JSONObject representing the API request payload.
     *
     * @AIGeneratedComment.
     */
    private JSONObject createJSONObjects(DelegateContext ctx)
    {
        for (String key : esimAPIKeys.split(","))
        {
            if (ctx.containsKey(key))
                jsonObject.put(key, ctx.getStringValue(key));
        }
        return jsonObject;
    }


    /**
     * Extracts relevant data from the API response and populates it into the
     * DelegateResponse object. It parses the JSONObject representing the API response,
     * extracts necessary information, and updates the response object.
     *
     * @param apiResponse The JSONObject containing the API response data.
     * @param response The DelegateResponse object to be populated with extracted data.
     * @param ctx The context holding additional information for processing.
     * @return The updated DelegateResponse object with data extracted from the API
     *         response.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse extractAPIResponse(JSONObject apiResponse, DelegateResponse response, DelegateContext ctx)
    {
        if (GetterUtil.getInteger(String.valueOf(apiResponse.get("responseCode"))) == HttpURLConnection.HTTP_OK)
        {
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
            response.setValue("ResponseBody", apiResponse.get("responseMessage"));
        }
        else
        {
            response.setStatusKey(apiResponse.get("responseCode").toString(), String.valueOf(apiResponse.get("responseMessage")));
            response.setValue("ResponseBody", apiResponse.get("responseMessage"));
        }
        return response;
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
        /**
         * Initializes a new HashMap to store API headers.
         *
         * @AIGeneratedComment.
         */
        Map<String, String> headers = new HashMap<String, String>();
        headers.put("functionRequesterIdentifier", "API Requester");
        headers.put("functionCallIdentifier", "UNIVERSAL SERVICE");
        String credentials = provisioningTarget.getWebServiceEndPointUser() + ":" + provisioningTarget.getWebServiceEndPointPassword();
        String encodedCredentials = Base64.getEncoder().encodeToString(credentials.getBytes());
        headers.put(HttpHeaders.AUTHORIZATION, "Basic " + encodedCredentials);
        headers.put(HttpHeaders.CONTENT_TYPE, "application/json");
        return headers;
    }

    /**
     * Updates the inventory status based on the notification status received from the API.
     *
     * @param ctx The delegate context containing the API request data
     * @return
     * @throws SystemException If there's an error during inventory update
     */
    private DelegateResponse updateInventory(DelegateContext ctx) throws SystemException {
        DelegateResponse response = getNewResponseObject();
        try {
            // Extract the notification status from the request
            String notificationJsonStr = ctx.getStringValue("notificationPointStatus");
            JSONObject notificationJson = JSONFactoryUtil.createJSONObject(notificationJsonStr);

            // Extract status from the notification JSON
            String notificationPointStatus = notificationJson.getString("status");
            logger_.info("notificationPointStatus: "+notificationPointStatus);
            if (notificationPointStatus != null) {
                String eid = ctx.getStringValue("eid");
                String iccid = ctx.getStringValue("iccid");
                InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccid);
                if (inventory != null) {
                    InventoryState inventoryState = InventoryState.valueOf(notificationPointStatus.toUpperCase());
                    inventory.setEsimStatus(inventoryState.getIntValue());
                    InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                    logger.info("Successfully updated inventory status for EID: " + eid +
                            " / ICCID: " + iccid + " to status: " + notificationPointStatus);
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);

                } else {
                    logger.error("No inventory found for EID: " + eid + " / ICCID: " + iccid);
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVENTORY_NOT_FOUND);
                }
            } else {
                logger.error("No notificationPointStatus found in the request");
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVENTORY_NOT_FOUND);
            }
        } catch (Exception e) {
            logger.error("Error updating inventory: " + e.getMessage());
            throw new SystemException("Failed to update inventory", e);
        }
        return response;
    }
}
