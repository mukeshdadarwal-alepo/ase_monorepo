package com.alepo.crm.provisioning.rest.client;

import com.alepo.websevice.generic.KeyParam;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.util.PropsUtil;

import java.io.File;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpConnectTimeoutException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.Base64;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.ws.rs.core.MediaType;

import org.apache.commons.lang.StringUtils;


//
/*
 * 
 * The class AlepoRESTClient is used to perform and manage the rest client operations and
 * represent the rest response.
 */
public class AlepoRESTClient
{

    private Map<String, String> keyParamsMap;
    private static Log logger = LogFactoryUtil.getLog(AlepoRESTClient.class);
    private HttpClient client;
    AccessTokenObject accessTokenObject = null;
    String authorizationHeader = "";


    protected AlepoRESTClient(String userId, String password, String clientName)
    {
        this(userId, password, clientName, GetterUtil.getInteger(PropsUtil.get("com.liferay.portal.util.HttpImpl.timeout"), 10000), "auth2");
    }


    protected AlepoRESTClient(String userId, String password, String clientName, String authType)
    {
        this(userId, password, clientName, GetterUtil.getInteger(PropsUtil.get("com.liferay.portal.util.HttpImpl.timeout"), 10000), authType);
    }


    protected AlepoRESTClient(String userId, String password, String clientName, int timeout, String authType)
    {
        try
        {
            keyParamsMap = new HashMap<String, String>();
            client = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).connectTimeout(Duration.ofMillis(timeout)).build();
            if ("Basic".equalsIgnoreCase(authType))
            {
                authorizationHeader = getBasicAuthorizationHeader(userId, password);
            }
            else
            {
                // TODO: need to handle bearer token case in more optimal way
                String accessToken = getBearerToken();
                if (accessToken != null)
                {
                    authorizationHeader = "Bearer " + accessToken;
                }
                else
                {
                    authorizationHeader = getBasicAuthorizationHeader(userId, password);
                }
            }
        }
        catch (IllegalArgumentException e)
        {
            logger.error("Error constructing BearerTokenStore class : " + e);
        }
        catch (Exception e)
        {
            logger.error("Error constructing : " + e);
        }
    }


    private String getBearerToken()
    {
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        if (serviceContext != null)
        {
            HttpServletRequest request = serviceContext.getRequest();
            if (request != null)
            {
                HttpSession session = request.getSession(false);
                if (session != null)
                {
                    String accessToken = (String) session.getAttribute("accessToken");
                    if (accessToken != null)
                    {
                        return accessToken;
                    }
                }
            }
        }
        return null;
    }


    private String getBasicAuthorizationHeader(String userId, String password)
    {
        String auth = userId + ":" + password;
        String encodedAuth = Base64.getEncoder().encodeToString((auth).getBytes(StandardCharsets.UTF_8));
        return "Basic " + new String(encodedAuth);
    }


    @SuppressWarnings("unused")
    public void addParameter(String key, String value)
    {
        KeyParam keyParam = new KeyParam(key, value);
        keyParamsMap.put(key, value);
    }


    public void addAllParameter(Map<String, String> map)
    {
        logger.info("added all parameters ");
        keyParamsMap.putAll(map);
    }


    public void removeParameter(String key)
    {
        if (keyParamsMap.containsKey(key))
        {
            logger.info("removed " + key);
            keyParamsMap.remove(key);
        }
    }


    public String getParameter(String key)
    {
        return keyParamsMap.get(key);
    }


    public RestResponse get(String url)
    {
        try
        {
            logInput("GET : " + url);
            URI uri = URI.create(getQueryString() == "" ? url : url + "?" + getQueryString());
            HttpRequest request = HttpRequest.newBuilder().header("Authorization", authorizationHeader)
                    .header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED).header("Accept", MediaType.APPLICATION_JSON).uri(uri).GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return restResponse;
        }
        catch (HttpConnectTimeoutException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (JSONException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (Exception e)
        {
            logger.error(" RESTClient.get()");
            logger.error(e);
            return new RestResponse(9999, e.getMessage());
        }
    }


    public RestResponse put(String url)
    {
        try
        {
            logInput("PUT : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).version(HttpClient.Version.HTTP_1_1)
                    .header("Authorization", authorizationHeader).header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)
                    .header("Accept", MediaType.APPLICATION_JSON).PUT(buildFormData()).build();
            CompletableFuture<HttpResponse<String>> responseFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            HttpResponse<String> response = responseFuture.get(10, TimeUnit.SECONDS);
            logger.debug("AlepoRESRTClient.put() .clientResponse : " + response);
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return restResponse;
        }
        catch (JSONException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (TimeoutException e)
        {
            return new RestResponse(500, e.getMessage());
        }
        catch (Exception e)
        {
            logger.error(" RESTClient.put()");
            logger.error("Error occurred: " + e.getMessage());
            return new RestResponse(9999, e.getMessage());
        }
    }


    public RestResponse delete(String url)
    {
        try
        {
            logInput("DELETE : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).version(HttpClient.Version.HTTP_1_1)
                    .header("Authorization", authorizationHeader).header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)
                    .header("Accept", MediaType.APPLICATION_JSON).DELETE().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return restResponse;
        }
        catch (HttpConnectTimeoutException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (JSONException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (Exception e)
        {
            logger.error(" RESTClient.delete()");
            logger.error(e);
            return new RestResponse(9999, e.getMessage());
        }
    }


    public RestResponse post(String url)
    {
        try
        {
            logInput("POST : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).version(HttpClient.Version.HTTP_1_1)
                    .header("Authorization", authorizationHeader).header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)
                    .header("Accept", MediaType.APPLICATION_JSON).POST(buildFormData()).build();
            CompletableFuture<HttpResponse<String>> responseFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            HttpResponse<String> response = responseFuture.get(10, TimeUnit.SECONDS);
            logger.debug("AlepoRESRTClient.put() .clientResponse : " + response);
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return restResponse;
        }
        catch (JSONException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (Exception e)
        {
            logger.error(" RESTClient.post()");
            logger.error(e);
            return new RestResponse(9999, e.getMessage());
        }
    }


    /**
     * Send File to the server. Server can be DMS server or any third party client.
     * 
     * 
     * @param url - End Point server URL to send file. ex:
     *            http://localhost:1338/DMS/v1.0/subscriber/upload
     * @param key - Parameter name to send with file.
     * @param fileToUpload - FileToUpload is the object of File contains actual file data.
     * @return
     */
    // TODO:CRM check if the postDocument works as expected
    public RestResponse postDocument(String url, String key, File fileToUpload)
    {
        try
        {
            logInput("POST Document : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).version(HttpClient.Version.HTTP_1_1)
                    .header("Authorization", authorizationHeader).header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)
                    .header("Accept", MediaType.APPLICATION_JSON).POST(createFileBody(Path.of(fileToUpload.getAbsolutePath()))).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return restResponse;
        }
        catch (HttpConnectTimeoutException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (JSONException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (Exception e)
        {
            logger.error(" RESTClient.post()");
            logger.error(e);
            return new RestResponse(9999, e.getMessage());
        }
    }


    private static HttpRequest.BodyPublisher createFileBody(Path path) throws Exception
    {
        return HttpRequest.BodyPublishers.ofFile(path);
    }


    private void logInput(String url)
    {
        StringBuffer buffer = new StringBuffer("\n------------------------------- REST REQUEST FOR THREAD : " + Thread.currentThread().getName()
                + "--------------------------------\n");
        buffer.append("REST URL :" + url + "\n");
        Iterator<Entry<String, String>> iterator = keyParamsMap.entrySet().iterator();
        while (iterator.hasNext())
        {
            Entry<String, String> next = iterator.next();
            buffer.append("KeyValue : " + next.getKey() + ":" + next.getValue() + "\n");
        }
        buffer.append("\n--------------------------------------------------------------------------------");
        logger.debug(buffer.toString());
    }


    private void logOutPut(RestResponse restResponse) throws JSONException
    {
        StringBuffer buffer = new StringBuffer("\n------------------------------- REST RESPONSE FOR THREAD : " + Thread.currentThread().getName()
                + "--------------------------------\n");
        buffer.append("[Return Code:" + restResponse.getStatusCode() + ", Error Message:" + restResponse.getStatusMessage() + ", subscriberId:"
                + restResponse.getSubscriberId() + "]\n");
        buffer.append("[ ResponseObject : " + restResponse.getResponseObject() + "]\n");
        buffer.append("]\n--------------------------------------------------------------------------------");
        logger.debug(buffer.toString());
    }


    /**
     * This API will deactivate a monthly shared accumulator instance for the subscriber
     * and its child subscribers and reset if "START DATE" is passed in the argument.
     * 
     * @param url
     * @return
     */
    public RestResponse resetMonthlySharedAccumulator(String url)
    {
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID/ASSETNAME is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/shared/monthly/reset";
        return this.put(modifiedUrl);
    }


    /**
     * Deactivates the subscriber accumulator.
     * 
     * @param url
     * @return
     */
    public RestResponse deActivateAccumulator(String url)
    {
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID/ASSETNAME is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/monthly/deactivate";
        return this.put(modifiedUrl);
    }


    /**
     * Deactivates the parent association with child user.
     * 
     * @param url
     * @return
     */
    public RestResponse removeParentSubscription(String url)
    {
        logger.info("removeParentSubscription called:");
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/removeparentsubscription";
        logger.debug("removeParentSubscription url::" + modifiedUrl);
        return this.delete(modifiedUrl);
    }


    public RestResponse getSubscriptions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID");
        return this.get(url);
    }


    public RestResponse addSubscriptions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID");
        return this.put(modifiedUrl);
    }


    public RestResponse addSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("TOKENS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/TOKENS is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens/" + this.getParameter("TOKENS");
        return this.put(modifiedUrl);
    }


    public RestResponse getSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens";
        return this.get(modifiedUrl);
    }


    public RestResponse deleteSubscriptions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) && StringUtils.isEmpty(this.getParameter("EXTERNAL_SYSTEM_IDENTIFIER")))
        {
            return new RestResponse(999, "SUBSCRIBERID/EXTERNAL_SYSTEM_IDENTIFIER is missing");
        }
        String subscriberId = this.getParameter("EXTERNAL_SYSTEM_IDENTIFIER");
        if (StringUtils.isEmpty(subscriberId))
        {
            subscriberId = this.getParameter("SUBSCRIBERID");
        }
        String modifiedUrl = url + "subscriptions/" + subscriberId;
        this.addParameter("", "");
        return this.delete(modifiedUrl);
    }


    public RestResponse setPreferedSpeed(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("PREFERREDSPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/PREFERREDSPEED is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/preferredspeed/" + this.getParameter("PREFERREDSPEED");
        logger.info("preferred speed url: " + modifiedUrl);
        return this.put(modifiedUrl);
    }


    public RestResponse removePreferedSpeed(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/preferredspeed/";
        return this.delete(modifiedUrl);
    }


    public RestResponse unsetSubscriptionSpeed(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + this.getParameter("SUBSCRIBERID") + "/speedprofile/";
        this.addParameter("", "");
        return this.delete(modifiedUrl);
    }


    public RestResponse getSubscriptionsUsageDetails(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators";
        return this.get(modifiedUrl);
    }


    public RestResponse overrideAccumulatedUsage(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("ASSETNAME")))
        {
            return new RestResponse(999, "SUBSCRIBERID/ASSETNAME is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/" + this.getParameter("ASSETNAME");
        return this.post(modifiedUrl);
    }


    @SuppressWarnings("deprecation")
    public RestResponse updateSpecialDayToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SPECIALDAYTYPE"))
                || StringUtils.isEmpty(this.getParameter("SPECIALDAYVALUE")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPECIALDAYTYPE/SPECIALDAYVALUE is missing");
        }
        String specialDay = this.getParameter("SPECIALDAYVALUE");
        logger.debug("specialDay is :" + specialDay);
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/specialday/" + this.getParameter("SPECIALDAYTYPE") + "/"
                + specialDay;
        return this.put(modifiedUrl);
    }


    public RestResponse updateSubscriptionsPackage(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("PACKAGENAME")))
        {
            return new RestResponse(999, "SUBSCRIBERID/PACKAGENAME is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/package/" + this.getParameter("PACKAGENAME");
        return this.post(modifiedUrl);
    }


    public RestResponse updateBarringStatus(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("BARRINGSTATUS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/BARRINGSTATUS is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/barringstatus/" + this.getParameter("BARRINGSTATUS");
        return this.put(modifiedUrl);
    }


    public RestResponse activateTurboBoost(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) && StringUtils.isEmpty(this.getParameter("SPEED"))
                && StringUtils.isEmpty(this.getParameter("DURATION")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED/DURATION is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/turboboost/";
        return this.put(modifiedUrl);
    }


    public RestResponse deActivateTurboBoost(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) && StringUtils.isEmpty(this.getParameter("SPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/turboboost/" + this.getParameter("SPEED");
        return this.delete(modifiedUrl);
    }


    public RestResponse getTurboBoostRecord(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED is missing");
        }
        String modifiedUrl = url + this.getParameter("SUBSCRIBERID") + "/turboboost/" + this.getParameter("SPEED");
        return this.get(modifiedUrl);
    }


    public RestResponse getSubscriptionsByIMSI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("IMSI")))
        {
            return new RestResponse(999, "IMSI is missing");
        }
        String modifiedUrl = url + "identities/imsi/" + this.getParameter("IMSI") + "/subscriptionid";
        return this.get(modifiedUrl);
    }


    public RestResponse getPackageDetails(String url)
    {
        String modifiedUrl = url + "packages/";
        return this.get(modifiedUrl);
    }


    public RestResponse getOnlineSessions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SubscriberId is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/activebeares";
        return this.get(modifiedUrl);
    }


    public RestResponse deleteSpecialDay(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SPECIALDAYTYPE")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPECIALDAYTYPE is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/specialday/" + this.getParameter("SPECIALDAYTYPE");
        this.addParameter("", "");
        return this.delete(modifiedUrl);
    }


    public RestResponse updateMSISDN(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("MSISDN")))
        {
            return new RestResponse(999, "SUBSCRIBERID/MSISDN is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/msisdn/" + this.getParameter("MSISDN");
        return this.put(modifiedUrl);
    }


    public RestResponse updateIMSI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("IMSI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/IMSI is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/imsi/" + this.getParameter("IMSI");
        return this.put(modifiedUrl);
    }


    public RestResponse updateSIPURI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SIPURI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/IMSI is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/sipuri/" + this.getParameter("SIPURI");
        return this.put(modifiedUrl);
    }


    public RestResponse updateUSERNAI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("USERNAI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/USERNAI is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/usernai/" + this.getParameter("USERNAI");
        return this.put(modifiedUrl);
    }


    public RestResponse manageSubscriptionsToken(String url)
    {
        String serviceTokens = this.getParameter("SERVICE_TOKENS");
        String oldServiceTokens = this.getParameter("OLD_SERVICE_TOKENS");
        // In case of adding a subscriber or purchasing a new service
        logger.debug("manageSubscriptionsToken SERVICE_TOKENS : " + serviceTokens + ", OLD_SERVICE_TOKENS : " + oldServiceTokens);
        if (StringUtils.isNotEmpty(serviceTokens) && StringUtils.isEmpty(oldServiceTokens))
        {
            logger.debug("Old tokens not found, will add token");
            RestResponse addServiceTokenResponse = new RestResponse(999, "failed to update token");
            String[] tokens = serviceTokens.split(",");
            for (String token : tokens)
            {
                this.addParameter("TOKENS", token);
                addServiceTokenResponse = this.addSubscriptionsToken(url);
            }
            return addServiceTokenResponse;
        }
        // In case of service update
        else if (StringUtils.isNotEmpty(serviceTokens) && StringUtils.isNotEmpty(oldServiceTokens)
                && serviceTokens.equalsIgnoreCase(oldServiceTokens))
        {
            logger.debug("Old tokens and new tokens are the same, will skip updating token");
            return new RestResponse(0, "TOKENS not updated, skipping provisioning call!");
        }
        // In case of switching product or purchasing a service option under the same
        // service
        else if (StringUtils.isNotEmpty(serviceTokens) && StringUtils.isNotEmpty(oldServiceTokens)
                && !serviceTokens.equalsIgnoreCase(oldServiceTokens))
        {
            logger.debug("Old tokens and new tokens are different");
            RestResponse tokenRestResponse = new RestResponse(999, "failed to update token");
            String tokenToAdd = this.getTokenToAdd();
            String tokenToRemove = this.getTokenToRemove();
            if (StringUtils.isNotEmpty(tokenToAdd))
            {
                logger.debug("New token found, will add " + tokenToAdd);
                String[] addTokens = tokenToAdd.split(",");
                for (String addToken : addTokens)
                {
                    this.addParameter("TOKENS", addToken);
                    tokenRestResponse = this.addSubscriptionsToken(url);
                }
            }
            if (StringUtils.isNotEmpty(tokenToRemove))
            {
                logger.debug("Old token found, will remove " + tokenToRemove);
                String[] tokensToRemove = tokenToRemove.split(",");
                for (String removeToken : tokensToRemove)
                {
                    removeToken = removeToken.split("=")[0];
                    this.addParameter("TOKENS", removeToken);
                    tokenRestResponse = this.removeSubscriptionsToken(url);
                }
            }
            return tokenRestResponse;
        }
        // In case of canceling service
        else if (StringUtils.isEmpty(serviceTokens) && StringUtils.isNotEmpty(oldServiceTokens))
        {
            logger.debug("In cancel service, will remove token " + oldServiceTokens);
            String[] tokens = oldServiceTokens.split(",");
            RestResponse restResponse = new RestResponse(999, "failed to update token");
            for (String token : tokens)
            {
                token = token.split("=")[0];
                this.addParameter("TOKENS", token);
                restResponse = this.removeSubscriptionsToken(url);
            }
            return restResponse;
        }
        return new RestResponse(0, "No condition matched for token provisioning!");
    }


    public RestResponse removeSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("TOKENS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/TOKENS is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens/" + this.getParameter("TOKENS");
        this.delete(modifiedUrl);
        return new RestResponse(0, "Request Processed successfully");
    }


    // Helper method that computes both tokens to add and remove
    private TokensChange computeTokensChange()
    {
        logger.debug("Calculating tokens change");
        String serviceTokens = this.getParameter("SERVICE_TOKENS");
        String oldServiceTokens = this.getParameter("OLD_SERVICE_TOKENS");
        Set<String> currentTokenSet = new HashSet<>(Arrays.asList(serviceTokens.split(",")));
        Set<String> oldTokenSet = new HashSet<>(Arrays.asList(oldServiceTokens.split(",")));
        String tokensToAdd = currentTokenSet.stream().filter(token -> !oldTokenSet.contains(token)).collect(Collectors.joining(","));
        String tokensToRemove = oldTokenSet.stream().filter(token -> !currentTokenSet.contains(token)).collect(Collectors.joining(","));
        return new TokensChange(tokensToAdd, tokensToRemove);
    }


    // Public method to get tokens to add
    private String getTokenToAdd()
    {
        TokensChange tokensChange = computeTokensChange();
        logger.debug("Found token to be added: " + tokensChange.getTokensToAdd());
        return tokensChange.getTokensToAdd();
    }


    // Public method to get tokens to remove
    private String getTokenToRemove()
    {
        TokensChange tokensChange = computeTokensChange();
        logger.debug("Found token to be removed: " + tokensChange.getTokensToRemove());
        return tokensChange.getTokensToRemove();
    }

    private static class TokensChange
    {

        private final String tokensToAdd;
        private final String tokensToRemove;


        public TokensChange(String tokensToAdd, String tokensToRemove)
        {
            this.tokensToAdd = tokensToAdd;
            this.tokensToRemove = tokensToRemove;
        }


        public String getTokensToAdd()
        {
            return tokensToAdd;
        }


        public String getTokensToRemove()
        {
            return tokensToRemove;
        }
    }


    public RestResponse getLimits(String url)
    {
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String urlValue = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/limits";
        return this.get(urlValue);
    }


    public RestResponse setProratedAccumulatorVolume(String url)
    {
        if (this.getParameter("PRORATECOEFFICIENT") != null && !this.getParameter("PRORATECOEFFICIENT").isEmpty())
        {
            if (this.getParameter("SUBSCRIBERID").isEmpty())
            {
                return new RestResponse(999, "SUBSCRIBERID is missing");
            }
            double prorateCoefficient = Double.parseDouble(this.getParameter("PRORATECOEFFICIENT"));
            logger.info("prorateCoefficient ...." + prorateCoefficient + " value " + (prorateCoefficient != 1d));
            if (prorateCoefficient != 1d)
            {
                RestResponse restResponseForLimit = getLimits(url);
                if (restResponseForLimit.getStatusCode() == 200)
                {
                    logger.info("get limit pcrf api return json object " + restResponseForLimit.getResponseObject());
                    JSONObject jsonObj = restResponseForLimit.getResponseObject();
                    if (jsonObj.has("monthly"))
                    {
                        jsonObj = jsonObj.getJSONObject("monthly");
                    }
                    if (jsonObj.has("data"))
                    {
                        jsonObj = jsonObj.getJSONObject("data");
                    }
                    Calendar cal = Calendar.getInstance();
                    String currentMonth = new SimpleDateFormat("MMMM").format(cal.getTime());
                    logger.info("looking for month in json object " + currentMonth.toLowerCase());
                    if (jsonObj.has(currentMonth.toLowerCase()))
                    {
                        jsonObj = jsonObj.getJSONObject(currentMonth.toLowerCase());
                    }
                    if (jsonObj.has("limits"))
                    {
                        if (jsonObj.has("limits"))
                        {
                            JSONArray jsonArray = jsonObj.getJSONArray("limits");
                            jsonObj = jsonArray.getJSONObject(0);
                        }
                        else
                        {
                            logger.error("json object do not have limits ");
                        }
                    }
                    long volume = jsonObj.getLong("limit");
                    logger.info("original volume " + volume);
                    long proratedValue = (long) (volume * prorateCoefficient);
                    return setAccumulatorVolume(url, proratedValue);
                }
                else
                {
                    logger.error("fail to get Limits " + restResponseForLimit.getStatusCode() + " and " + restResponseForLimit.getStatusMessage());
                    return restResponseForLimit;
                }
            }
            return new RestResponse(0, "Request Processed successfully");
        }
        else
        {
            logger.info("no service/service option parameter found which is mapped to pcrf PRORATECOEFFICIENT");
            return new RestResponse(0, "Request Processed successfully");
        }
    }


    public RestResponse setAccumulatorVolume(String url, long proratedValue)
    {
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String urlValue = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/monthly/set";
        logger.info("prorated volume " + proratedValue);
        this.addParameter("volume", String.valueOf(proratedValue));
        return this.put(urlValue);
    }


    public RestResponse addUser(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("USERID")))
        {
            return new RestResponse(999, "USERID is missing");
        }
        String userUrl = url + "users/" + this.getParameter("USERID");
        return this.put(userUrl);
    }


    public RestResponse deleteUser(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("USERID")))
        {
            return new RestResponse(999, "USERID is missing");
        }
        String userUrl = url + "users/" + this.getParameter("USERID");
        return this.delete(userUrl);
    }


    public RestResponse postFFM(String url, JSONObject jsonObject)
    {
        try
        {
            logInput("CALLING POST OPERATION ON FFM : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).version(HttpClient.Version.HTTP_1_1)
                    .header("Authorization", authorizationHeader).header("Content-Type", MediaType.APPLICATION_JSON)
                    .header("Accept", MediaType.APPLICATION_JSON).POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString())).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return restResponse;
        }
        catch (HttpConnectTimeoutException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (JSONException e)
        {
            return new RestResponse(550, e.getMessage());
        }
        catch (Exception e)
        {
            logger.error("PCRFClient.postFFM() " + e);
            return new RestResponse(9999, e.getMessage());
        }
    }


    public String postPromotionruleAPI(String url, JSONObject jsonObject)
    {
        try
        {
            logInput("CALLING postPromotionruleAPI : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url)).version(HttpClient.Version.HTTP_1_1)
                    .header("Authorization", authorizationHeader).header("Content-Type", MediaType.APPLICATION_JSON)
                    .header("Accept", MediaType.APPLICATION_JSON).POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString())).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return response.body();
        }
        catch (Exception e)
        {
            logger.error("PCRFClient.postPromotionruleAPI() " + e);
        }
        return "";
    }


    private HttpRequest.BodyPublisher buildFormData()
    {
        StringBuilder builder = new StringBuilder();
        for (Map.Entry<String, String> entry : keyParamsMap.entrySet())
        {
            if (builder.length() > 0)
            {
                builder.append("&");
            }
            builder.append(entry.getKey()).append("=").append(entry.getValue());
        }
        return HttpRequest.BodyPublishers.ofString(builder.toString());
    }


    public String getQueryString()
    {
        String queryString = keyParamsMap.entrySet().stream().map(entry -> {
            String encodedKey = URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8);
            String encodedValue = URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8);
            return encodedKey + "=" + encodedValue;
        }).collect(Collectors.joining("&"));
        // Join the components with "&" separator
        return queryString;
    }
}
