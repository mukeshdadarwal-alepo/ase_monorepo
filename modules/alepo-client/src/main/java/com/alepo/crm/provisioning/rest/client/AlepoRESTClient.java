package com.alepo.crm.provisioning.rest.client;

import com.alepo.crm.provisioning.client.threadlocal.TokenObjectThreadLocal;
import com.alepo.crm.provisioning.client.threadlocal.TokenThreadObject;
import com.alepo.websevice.generic.KeyParam;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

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
                TokenThreadObject tokenThreadObject = TokenObjectThreadLocal.getObject();
                if (tokenThreadObject != null)
                {
                    authorizationHeader = "Bearer " + tokenThreadObject.getAccessTokenResponse().getToken();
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
            HttpRequest request = HttpRequest.newBuilder()//
                    .header("Authorization", authorizationHeader).header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)
                    .header("Accept", MediaType.APPLICATION_JSON).uri(uri).GET().build();
            //
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            //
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
            //
            HttpRequest request = HttpRequest.newBuilder(new URI(url))//
                    .version(HttpClient.Version.HTTP_1_1)//
                    .header("Authorization", authorizationHeader)//
                    .header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)//
                    .header("Accept", MediaType.APPLICATION_JSON)//
                    .PUT(buildFormData()).build();
            //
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
            //
            //
            HttpRequest request = HttpRequest.newBuilder(new URI(url))//
                    .version(HttpClient.Version.HTTP_1_1)//
                    .header("Authorization", authorizationHeader)//
                    .header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)//
                    .header("Accept", MediaType.APPLICATION_JSON)//
                    .DELETE().build();
            //
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            //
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
            //
            logInput("POST : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url))//
                    .version(HttpClient.Version.HTTP_1_1)//
                    .header("Authorization", authorizationHeader)//
                    .header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)//
                    .header("Accept", MediaType.APPLICATION_JSON)//
                    .POST(buildFormData()).build();
            //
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
            //
            HttpRequest request = HttpRequest.newBuilder(new URI(url))//
                    .version(HttpClient.Version.HTTP_1_1)//
                    .header("Authorization", authorizationHeader)//
                    .header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED)//
                    .header("Accept", MediaType.APPLICATION_JSON)//
                    .POST(createFileBody(Path.of(fileToUpload.getAbsolutePath()))).build();
            //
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
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/shared/monthly/reset";
        return this.put(url);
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
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/monthly/deactivate";
        return this.put(url);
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
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/removeparentsubscription";
        logger.debug("removeParentSubscription url::" + url);
        return this.delete(url);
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
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID");
        return this.put(url);
    }


    public RestResponse addSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("TOKENS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/TOKENS is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens/" + this.getParameter("TOKENS");
        return this.put(url);
    }


    public RestResponse getSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens";
        return this.get(url);
    }


    public RestResponse deleteSubscriptions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) && StringUtils.isEmpty(this.getParameter("EXTERNAL_SYSTEM_IDENTIFIER")))
        {
            return new RestResponse(999, "SUBSCRIBERID/EXTERNAL_SYSTEM_IDENTIFIER  is missing");
        }
        String SubscriberId = this.getParameter("EXTERNAL_SYSTEM_IDENTIFIER");
        if (StringUtils.isEmpty(SubscriberId))
        {
            SubscriberId = this.getParameter("SUBSCRIBERID");
        }
        url = url + "subscriptions/" + SubscriberId;
        this.addParameter("", "");
        return this.delete(url);
    }


    public RestResponse setPreferedSpeed(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("PREFERREDSPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/PREFERREDSPEED is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/preferredspeed/" + this.getParameter("PREFERREDSPEED");
        logger.info("preffered speed url: " + url);
        return this.put(url);
    }


    public RestResponse removePreferedSpeed(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/preferredspeed/";
        return this.delete(url);
    }


    public RestResponse unsetSubscriptionSpeed(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        url = url + this.getParameter("SUBSCRIBERID") + "/speedprofile/";
        this.addParameter("", "");
        return this.delete(url);
    }


    public RestResponse getSubscriptionsUsageDetails(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators";
        return this.get(url);
    }


    public RestResponse overrideAccumulatedUsage(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("ASSETNAME")))
        {
            return new RestResponse(999, "SUBSCRIBERID/ASSETNAME is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/" + this.getParameter("ASSETNAME");
        return this.post(url);
    }


    public RestResponse updateSpecialDayToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SPECIALDAYTYPE"))
                || StringUtils.isEmpty(this.getParameter("SPECIALDAYVALUE")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPECIALDAYTYPE/SPECIALDAYVALUE is missing");
        }
        String specialDay = this.getParameter("SPECIALDAYVALUE");
        logger.debug("specialDay is :" + specialDay);
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/specialday/" + this.getParameter("SPECIALDAYTYPE") + "/" + specialDay;
        return this.put(url);
    }


    public RestResponse updateSubscriptionsPackage(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("PACKAGENAME")))
        {
            return new RestResponse(999, "SUBSCRIBERID/PACKAGENAME is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/package/" + this.getParameter("PACKAGENAME");
        return this.post(url);
    }


    public RestResponse updateBarringStatus(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("BARRINGSTATUS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/BARRINGSTATUS is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/barringstatus/" + this.getParameter("BARRINGSTATUS");
        return this.put(url);
    }


    public RestResponse activateTurboBoost(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) && StringUtils.isEmpty(this.getParameter("SPEED"))
                && StringUtils.isEmpty(this.getParameter("DURATION")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED/DURATION is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/turboboost/";
        return this.put(url);
    }


    public RestResponse deActivateTurboBoost(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) && StringUtils.isEmpty(this.getParameter("SPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/turboboost/" + this.getParameter("SPEED");
        return this.delete(url);
    }


    public RestResponse getTurboBoostRecord(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED is missing");
        }
        url = url + this.getParameter("SUBSCRIBERID") + "/turboboost/" + this.getParameter("SPEED");
        return this.get(url);
    }


    public RestResponse getSubscriptionsByIMSI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("IMSI")))
        {
            return new RestResponse(999, "IMSI is missing");
        }
        url = url + "identities/imsi/" + this.getParameter("IMSI") + "/subscriptionid";
        return this.get(url);
    }


    public RestResponse getPackageDetails(String url)
    {
        url = url + "packages/";
        return this.get(url);
    }


    public RestResponse getOnlineSessions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SubscriberId is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/activebeares";
        return this.get(url);
    }


    public RestResponse deleteSpecialDay(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SPECIALDAYTYPE")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPECIALDAYTYPE is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/specialday/" + this.getParameter("SPECIALDAYTYPE");
        this.addParameter("", "");
        return this.delete(url);
    }


    public RestResponse updateMSISDN(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("MSISDN")))
        {
            return new RestResponse(999, "SUBSCRIBERID/MSISDN is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/msisdn/" + this.getParameter("MSISDN");
        return this.put(url);
    }


    public RestResponse updateIMSI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("IMSI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/IMSI is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/imsi/" + this.getParameter("IMSI");
        return this.put(url);
    }


    public RestResponse updateSIPURI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SIPURI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/IMSI is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/sipuri/" + this.getParameter("SIPURI");
        return this.put(url);
    }


    public RestResponse updateUSERNAI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("USERNAI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/USERNAI is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/usernai/" + this.getParameter("USERNAI");
        return this.put(url);
    }


    public RestResponse manageSubscriptionsToken(String url)
    {
        String SERVICE_TOKENS = this.getParameter("SERVICE_TOKENS");
        String OLD_SERVICE_TOKENS = this.getParameter("OLD_SERVICE_TOKENS");
        // In case of add subscriber / purchase new service
        logger.debug("manageSubscriptionsToken SERVICE_TOKENS : " + SERVICE_TOKENS + ", OLD_SERVICE_TOKENS : " + OLD_SERVICE_TOKENS);
        if (StringUtils.isNotEmpty(SERVICE_TOKENS) && StringUtils.isEmpty(OLD_SERVICE_TOKENS))
        {
            logger.debug("Old tokens not found , will add token");
            RestResponse addServiceTokenResponse = new RestResponse(999, "failed to update token");
            // SER-6385
            String[] service_tokens = SERVICE_TOKENS.split(",");
            for (String service_token : service_tokens)
            {
                this.addParameter("TOKENS", service_token);
                addServiceTokenResponse = this.addSubscriptionsToken(url);
            }
            return addServiceTokenResponse;
        }
        // In case of service update
        else if (StringUtils.isNotEmpty(SERVICE_TOKENS) && StringUtils.isNotEmpty(OLD_SERVICE_TOKENS)
                && SERVICE_TOKENS.equalsIgnoreCase(OLD_SERVICE_TOKENS))
        {
            logger.debug("Old tokens and new tokens are same , will skip updating token");
            return new RestResponse(0, "TOKENS not updated skipping provisioning call !");
        }
        // In case of switch product / purchase service option under same service
        else if (StringUtils.isNotEmpty(SERVICE_TOKENS) && StringUtils.isNotEmpty(OLD_SERVICE_TOKENS)
                && !SERVICE_TOKENS.equalsIgnoreCase(OLD_SERVICE_TOKENS))
        {
            logger.debug("Old tokens and new tokens are different");
            RestResponse tokenRestResponse = new RestResponse(999, "failed to update token");
            String tokenToAdd = this.getTokenToAdd();
            String tokenToRemove = this.getTokenToRemove();
            if (StringUtils.isNotEmpty(tokenToAdd))
            {
                logger.debug("New token found will add " + tokenToAdd);
                // SER-6385
                String[] addTokens = tokenToAdd.split(",");
                for (String addToken : addTokens)
                {
                    this.addParameter("TOKENS", addToken);
                    tokenRestResponse = this.addSubscriptionsToken(url);
                }
            }
            if (StringUtils.isNotEmpty(tokenToRemove))
            {
                logger.debug("Pld token found will remove " + tokenToRemove);
                // SER-6385
                String[] tokenToRemoves = tokenToRemove.split(",");
                for (String tokenRemove : tokenToRemoves)
                {
                    tokenRemove = tokenRemove.split("=")[0];
                    this.addParameter("TOKENS", tokenRemove);
                    tokenRestResponse = this.removeSubscriptionsToken(url);
                }
            }
            return tokenRestResponse;
        }
        // In case of cancel service
        else if (StringUtils.isEmpty(SERVICE_TOKENS) && StringUtils.isNotEmpty(OLD_SERVICE_TOKENS))
        {
            logger.debug("In cancel service , will remove token " + OLD_SERVICE_TOKENS);
            // SER-6385
            String[] tokens = OLD_SERVICE_TOKENS.split(",");
            RestResponse rest = new RestResponse(999, "failed to update token");
            for (String token : tokens)
            {
                token = token.split("=")[0];
                this.addParameter("TOKENS", token);
                rest = this.removeSubscriptionsToken(url);
            }
            return rest;
        }
        return new RestResponse(0, "No condition matched for token provisioning !");
    }


    public RestResponse removeSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("TOKENS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/TOKENS is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens/" + this.getParameter("TOKENS");
        this.delete(url);
        RestResponse deleteResponse = new RestResponse(0, "Request Processed successfully");
        return deleteResponse;
    }


    private String getTokenToAdd()
    {
        logger.debug("Calculating token to be add");
        String tokenToAdd = "";
        String SERVICE_TOKENS = this.getParameter("SERVICE_TOKENS");
        String OLD_SERVICE_TOKENS = this.getParameter("OLD_SERVICE_TOKENS");
        if (StringUtils.isNotEmpty(SERVICE_TOKENS) && StringUtils.isNotEmpty(OLD_SERVICE_TOKENS))
        {
            StringBuilder tokenToRemoveBuffer = new StringBuilder();
            List<String> currentTokenList = Arrays.asList(SERVICE_TOKENS.split(","));
            List<String> oldTokenList = Arrays.asList(OLD_SERVICE_TOKENS.split(","));
            for (String currentToken : currentTokenList)
            {
                if (!oldTokenList.contains(currentToken))
                {
                    tokenToRemoveBuffer.append(",");
                    tokenToRemoveBuffer.append(currentToken);
                }
            }
            if (tokenToRemoveBuffer.length() > 0)
            {
                tokenToAdd = tokenToRemoveBuffer.deleteCharAt(0).toString();
            }
        }
        logger.debug("Found token to be add : " + tokenToAdd);
        return tokenToAdd;
    }


    private String getTokenToRemove()
    {
        logger.debug("Calculating token to be removed");
        String tokenToRemove = "";
        String SERVICE_TOKENS = this.getParameter("SERVICE_TOKENS");
        String OLD_SERVICE_TOKENS = this.getParameter("OLD_SERVICE_TOKENS");
        if (StringUtils.isNotEmpty(SERVICE_TOKENS) && StringUtils.isNotEmpty(OLD_SERVICE_TOKENS))
        {
            StringBuilder tokenToRemoveBuffer = new StringBuilder();
            List<String> currentTokenList = Arrays.asList(SERVICE_TOKENS.split(","));
            List<String> oldTokenList = Arrays.asList(OLD_SERVICE_TOKENS.split(","));
            for (String oldToken : oldTokenList)
            {
                if (!currentTokenList.contains(oldToken))
                {
                    tokenToRemoveBuffer.append(",");
                    tokenToRemoveBuffer.append(oldToken);
                }
            }
            if (tokenToRemoveBuffer.length() > 0)
            {
                tokenToRemove = tokenToRemoveBuffer.deleteCharAt(0).toString();
            }
        }
        logger.debug("Found token to be removed : " + tokenToRemove);
        return tokenToRemove;
    }


    public RestResponse getLimits(String url)
    {
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/limits";
        return this.get(url);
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
                try
                {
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
                                JSONArray josonArray = jsonObj.getJSONArray("limits");
                                jsonObj = josonArray.getJSONObject(0);
                            }
                            else
                            {
                                logger.error("json object do not have limits ");
                            }
                        }
                        long volume = jsonObj.getLong("limit");
                        logger.info("orignal volumne " + volume);
                        long proratedValue = (long) (volume * prorateCoefficient);
                        return setAccumulatorVolume(url, proratedValue);
                    }
                    else
                    {
                        logger.error("fail to get Limits " + restResponseForLimit.getStatusCode() + "and " + restResponseForLimit.getStatusMessage());
                        return restResponseForLimit;
                    }
                }
                catch (Exception e)
                {
                    logger.error(e);
                    return new RestResponse(999, e.getMessage());
                }
            }
            return new RestResponse(0, "Request Processed successfully");
        }
        else
        {
            logger.info("no service/ service option parameter found which is maped to pcrf PRORATECOEFFICIENT ");
            return new RestResponse(0, "Request Processed successfully");
        }
    }


    public RestResponse setAccumulatorVolume(String url, long proratedValue)
    {
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        logger.info("prorated volumne " + proratedValue);
        this.addParameter("volume", String.valueOf(proratedValue));
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/monthly/set";
        return this.put(url);
    }


    public RestResponse addUser(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("USERID")))
        {
            return new RestResponse(999, "USERID is missing");
        }
        url = url + "users/" + this.getParameter("USERID");
        return this.put(url);
    }


    public RestResponse deleteUser(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("USERID")))
        {
            return new RestResponse(999, "USERID is missing");
        }
        url = url + "users/" + this.getParameter("USERID");
        return this.delete(url);
    }


    public RestResponse postFFM(String url, JSONObject jsonObject)
    {
        try
        {
            logInput("CALLING POST OPERATION ON FFM : " + url);
            HttpRequest request = HttpRequest.newBuilder(new URI(url))//
                    .version(HttpClient.Version.HTTP_1_1)//
                    .header("Authorization", authorizationHeader)//
                    .header("Content-Type", MediaType.APPLICATION_JSON)//
                    .header("Accept", MediaType.APPLICATION_JSON)//
                    .POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString())).build();
            //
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
            logger.error(" PCRFClient.post()" + e);
            return new RestResponse(9999, e.getMessage());
        }
    }


    public String postPromotionruleAPI(String url, JSONObject jsonObject)
    {
        String responseEntity = "";
        try
        {
            logInput("CALLING postPromotionruleAPI : " + url);
            //
            HttpRequest request = HttpRequest.newBuilder(new URI(url))//
                    .version(HttpClient.Version.HTTP_1_1)//
                    .header("Authorization", authorizationHeader)//
                    .header("Content-Type", MediaType.APPLICATION_JSON)//
                    .header("Accept", MediaType.APPLICATION_JSON)//
                    .POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString())).build();
            //
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            RestResponse restResponse = new RestResponse(response);
            logOutPut(restResponse);
            return response.body();
        }
        catch (Exception e)
        {
            logger.error(" PCRFClient.post()" + e);
        }
        return responseEntity;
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
        }).collect(Collectors.joining("&")); // Join the components with "&" separator
        return queryString;
    }
}
