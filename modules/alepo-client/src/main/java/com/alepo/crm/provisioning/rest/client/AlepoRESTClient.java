package com.alepo.crm.provisioning.rest.client;

import com.alepo.crm.provisioning.client.threadlocal.TokenObjectThreadLocal;
import com.alepo.websevice.generic.KeyParam;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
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
/**
 * The AlepoRESTClient class provides functionality to interact with Alepo's RESTful
 * services.
 *
 * It encapsulates the details of HTTP communication, authentication, and request handling
 * specific to Alepo's API. Clients of this class can make REST calls to the Alepo service
 * endpoints by providing the necessary credentials and request parameters. This class is
 * designed to be extended with constructors that accommodate various authentication
 * methods.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AlepoRESTClient
{

    private Map<String, String> keyParamsMap;
    private static Log logger = LogFactoryUtil.getLog(AlepoRESTClient.class);
    private HttpClient client;
    AccessTokenObject accessTokenObject = null;
    String authorizationHeader = "";
    private long companyId;
    private String domainName;
    private static final String COMPANY_ID_HEADER = "x-company-id";
    private static final String COMPANY_DOMAIN_HEADER = "x-domain-name";


    /**
     * Constructs an instance of AlepoRESTClient with basic authentication options. This
     * constructor initializes the client with user credentials and client name, assuming
     * default authentication. It is used for simple authentication scenarios where only
     * username and password are required.
     *
     * @param userId The user ID for authentication.
     * @param password The password for authentication.
     * @param clientName The name of the client application using this client.
     *
     * @AIGeneratedComment.
     */
    protected AlepoRESTClient(String userId, String password, String clientName)
    {
        this(userId, password, clientName, GetterUtil.getInteger(PropsUtil.get("com.liferay.portal.util.HttpImpl.timeout"), 10000), "auth2");
    }


    /**
     * Constructs an instance of AlepoRESTClient with extended authentication options.
     * This constructor allows the specification of the authentication type in addition to
     * the user credentials and client name. It is typically used when different
     * authentication methods are supported and need to be explicitly stated.
     *
     * @param userId The user ID for authentication.
     * @param password The password for authentication.
     * @param clientName The name of the client application using this client.
     * @param authType The type of authentication to be used.
     *
     * @AIGeneratedComment.
     */
    protected AlepoRESTClient(String userId, String password, String clientName, String authType)
    {
        this(userId, password, clientName, GetterUtil.getInteger(PropsUtil.get("com.liferay.portal.util.HttpImpl.timeout"), 10000), authType);
    }


    /**
     * Constructs an instance of AlepoRESTClient with the provided user credentials,
     * client name, timeout, and authentication type. This client is used to interact with
     * RESTful services requiring authentication.
     *
     * @param userId The user ID for authentication.
     * @param password The password for authentication.
     * @param clientName The name of the client using this instance.
     * @param timeout The timeout in milliseconds for HTTP requests.
     * @param authType The type of authentication to use (e.g., Basic, Bearer).
     *
     * @AIGeneratedComment.
     */
    protected AlepoRESTClient(String userId, String password, String clientName, int timeout, String authType)
    {
        try
        {
            companyId = CompanyThreadLocal.getCompanyId();
            if (companyId == 0)
            {
                throw new Exception("Invalid company ID. Company ID cannot be 0.");
            }
            domainName = CompanyLocalServiceUtil.getCompany(this.companyId).getVirtualHostname();
            keyParamsMap = new HashMap<String, String>();
            client = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).connectTimeout(Duration.ofMillis(timeout)).build();
            if ("Basic".equalsIgnoreCase(authType))
            {
                authorizationHeader = getBasicAuthorizationHeader(userId, password);
            }
            else
            {
                String accessToken = TokenObjectThreadLocal.getObject() != null
                        ? TokenObjectThreadLocal.getObject().getAccessTokenResponse()
                        : StringPool.BLANK;
                if (StringUtils.isEmpty(accessToken))
                {
                    accessToken = getBearerToken();
                }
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


    /**
     * Retrieves a bearer token for authorization. This method is typically used to obtain
     * an authentication token required for accessing protected resources.
     *
     * @return The bearer token for authorization.
     *
     * @AIGeneratedComment.
     */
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
                    accessToken = (String) serviceContext.getAttribute("accessToken");
                    if (accessToken != null)
                    {
                        return accessToken;
                    }
                }
            }
        }
        return null;
    }


    /**
     * Constructs a Basic Authorization header using the provided user ID and password.
     * This header is used for HTTP authentication.
     *
     * @param userId The user ID to encode in the header.
     * @param password The password to encode in the header.
     * @return The Basic Authorization header value.
     *
     * @AIGeneratedComment.
     */
    private String getBasicAuthorizationHeader(String userId, String password)
    {
        String auth = userId + ":" + password;
        String encodedAuth = Base64.getEncoder().encodeToString((auth).getBytes(StandardCharsets.UTF_8));
        return "Basic " + new String(encodedAuth);
    }


    /**
     * Adds a new parameter to the parameter map with the specified key and value. If a
     * parameter with the same key already exists, its value is updated.
     *
     * @param key The key of the parameter to be added.
     * @param value The value of the parameter to be added.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unused")
    public void addParameter(String key, String value)
    {
        KeyParam keyParam = new KeyParam(key, value);
        keyParamsMap.put(key, value);
    }


    /**
     * Adds all the entries from the specified map to the parameter map. Existing
     * parameters with the same keys will be overwritten.
     *
     * @param map The map containing parameters to add.
     *
     * @AIGeneratedComment.
     */
    public void addAllParameter(Map<String, String> map)
    {
        logger.info("added all parameters ");
        keyParamsMap.putAll(map);
    }


    /**
     * Removes the parameter identified by the specified key from the parameter map. If
     * the key is not found, no action is taken.
     *
     * @param key The key of the parameter to be removed.
     *
     * @AIGeneratedComment.
     */
    public void removeParameter(String key)
    {
        if (keyParamsMap.containsKey(key))
        {
            logger.info("removed " + key);
            keyParamsMap.remove(key);
        }
    }


    /**
     * Retrieves the value of the parameter identified by the specified key. If the key
     * does not exist in the parameter map, null is returned.
     *
     * @param key The key whose associated value is to be returned.
     * @return The value corresponding to the specified key, or null if the key is not
     *         found.
     *
     * @AIGeneratedComment.
     */
    public String getParameter(String key)
    {
        return keyParamsMap.get(key);
    }


    /**
     * Sends an HTTP GET request to the specified URL and returns the server's response.
     * This method is used to retrieve data from a server at the specified URL.
     *
     * @param url The URL to which the GET request is sent.
     * @return The response from the server containing the requested data.
     *
     * @AIGeneratedComment.
     */
    public RestResponse get(String url)
    {
        try
        {
            logInput("GET : " + url);
            URI uri = URI.create(getQueryString() == "" ? url : url + "?" + getQueryString());
            HttpRequest request = addOrganizationHeaders(HttpRequest.newBuilder()).header("Authorization", authorizationHeader)
                    .header("Content-Type", MediaType.APPLICATION_FORM_URLENCODED).header("Accept", MediaType.APPLICATION_JSON).uri(uri).GET()
                    .build();
            logRequestHeaders(request);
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


    /**
     * Sends an HTTP PUT request to the specified URL and returns the server's response.
     * This method is used to update a resource at the specified URL with new data.
     *
     * @param url The URL to which the PUT request is sent.
     * @return The response from the server after the PUT operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse put(String url)
    {
        try
        {
            logInput("PUT : " + url);
            HttpRequest request = addOrganizationHeaders(HttpRequest.newBuilder(new URI(url))).version(HttpClient.Version.HTTP_1_1)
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


    /**
     * Sends an HTTP DELETE request to the specified URL and returns the server's
     * response. This method is typically used to delete a resource from a server.
     *
     * @param url The URL to which the DELETE request is sent.
     * @return The response from the server after the DELETE operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse delete(String url)
    {
        try
        {
            logInput("DELETE : " + url);
            HttpRequest request = addOrganizationHeaders(HttpRequest.newBuilder(new URI(url))).version(HttpClient.Version.HTTP_1_1)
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


    /**
     * The method post sends a POST request to the specified URL without any additional
     * data. It is typically used to trigger an action on the service endpoint and expects
     * a response encapsulated in a RestResponse object.
     *
     * @param url The endpoint URL to which the POST request is to be sent.
     * @return A RestResponse object containing the response data from the service.
     *
     * @AIGeneratedComment.
     */
    public RestResponse post(String url)
    {
        try
        {
            logInput("POST : " + url);
            HttpRequest request = addOrganizationHeaders(HttpRequest.newBuilder(new URI(url))).version(HttpClient.Version.HTTP_1_1)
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
     * The method postDocument sends a file to a service endpoint as part of a POST
     * request. It constructs a multi-part request with the file content and associated
     * key, and sends it to the specified URL. The response from the service is
     * encapsulated in a RestResponse object.
     *
     * @param url The endpoint URL to which the document is to be posted.
     * @param key The form key under which the file content is to be associated in the
     *            multi-part request.
     * @param fileToUpload The file to be uploaded to the service.
     * @return A RestResponse object containing the response data from the service.
     *
     * @AIGeneratedComment.
     */
    // TODO:CRM check if the postDocument works as expected
    public RestResponse postDocument(String url, String key, File fileToUpload)
    {
        try
        {
            logInput("POST Document : " + url);
            HttpRequest request = addOrganizationHeaders(HttpRequest.newBuilder(new URI(url))).version(HttpClient.Version.HTTP_1_1)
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


    private JSONObject buildJsonData()
    {
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
        for (Map.Entry<String, String> entry : keyParamsMap.entrySet())
        {
            jsonObject.put(entry.getKey(), entry.getValue());
        }
        return jsonObject;
    }


    /**
     * The method createFileBody prepares a HttpRequest.BodyPublisher for a file located
     * at the given path. It is used to create a body publisher that can be attached to an
     * HTTP request for uploading a file. This method can throw an Exception if the file
     * cannot be read or other IO issues occur.
     *
     * @param path The file system path to the file to be uploaded.
     * @return A BodyPublisher representing the file's content for HTTP transmission.
     * @throws Exception If there is an error reading the file or creating the body
     *             publisher.
     *
     * @AIGeneratedComment.
     */
    private static HttpRequest.BodyPublisher createFileBody(Path path) throws Exception
    {
        return HttpRequest.BodyPublishers.ofFile(path);
    }


    /**
     * The method logInput logs the input URL of a RESTful request. It is used to keep
     * track of the endpoint URLs being requested for monitoring or debugging purposes.
     *
     * @param url The URL to be logged before sending the request.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * The method logOutPut logs the output of a RestResponse object. It is used to record
     * the details of the response for debugging or auditing purposes. This method may
     * throw a JSONException if the response content cannot be properly logged.
     *
     * @param restResponse The RestResponse object to log.
     * @throws JSONException If there is an error in processing the JSON content for
     *             logging.
     *
     * @AIGeneratedComment.
     */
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
     * The method resetMonthlySharedAccumulator sends a request to reset a monthly shared
     * accumulator using the given URL. It issues a command to the service endpoint to
     * reset the accumulator's data for the new month and returns the outcome in a
     * RestResponse.
     *
     * @param url The endpoint URL where the reset request for the monthly shared
     *            accumulator is to be sent.
     * @return A RestResponse object containing the response data from the service.
     *
     * @AIGeneratedComment.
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
     * The method deActivateAccumulator sends a request to deactivate an accumulator using
     * the provided URL. It performs a specific action on the service endpoint to change
     * the status of an accumulator and returns the result in a RestResponse.
     *
     * @param url The endpoint URL where the accumulator deactivation request is to be
     *            sent.
     * @return A RestResponse object containing the response data from the service.
     *
     * @AIGeneratedComment.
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
     * The method removeParentSubscription sends a request to remove a parent subscription
     * from a service using the given URL. The request is made to the service endpoint
     * specified by the URL and the response is encapsulated in a RestResponse object.
     *
     * @param url The endpoint URL where the parent subscription removal request is to be
     *            sent.
     * @return A RestResponse object containing the response data indicating the success
     *         or failure of the removal.
     *
     * @AIGeneratedComment.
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


    /**
     * The method getSubscriptions retrieves a list of current subscriptions from a
     * service using the given URL. It sends a GET request to the service endpoint and
     * returns the subscriptions data in a RestResponse object.
     *
     * @param url The endpoint URL from which the subscription data is to be retrieved.
     * @return A RestResponse object containing the list of subscriptions.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getSubscriptions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        url = url + "subscriptions/" + this.getParameter("SUBSCRIBERID");
        return this.get(url);
    }


    /**
     * The method addSubscriptions sends a request to add new subscriptions to a service
     * using the given URL. It constructs a RESTful request to the service endpoint and
     * expects a response encapsulating the result.
     *
     * @param url The endpoint URL where the subscription request is to be sent.
     * @return A RestResponse object containing the response data from the service.
     *
     * @AIGeneratedComment.
     */
    public RestResponse addSubscriptions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID");
        return this.put(modifiedUrl);
    }


    /**
     * Sends a request to add a token to a subscription. This method can be used to
     * initiate a new session or to refresh an existing one.
     *
     * @param url The endpoint URL where the token add request is sent.
     * @return A RestResponse object containing the response details from the token
     *         addition operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse addSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("TOKENS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/TOKENS is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens/" + this.getParameter("TOKENS");
        return this.put(modifiedUrl);
    }


    /**
     * Retrieves the current token associated with a subscription. This token may be used
     * for authentication or as part of a session management system.
     *
     * @param url The endpoint URL where the token retrieval request is sent.
     * @return A RestResponse object containing the token information.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getSubscriptionsToken(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/tokens";
        return this.get(modifiedUrl);
    }


    /**
     * Sends a request to delete a subscription from the system. This method is used when
     * a user cancels their service or when a subscription is otherwise terminated.
     *
     * @param url The endpoint URL where the subscription deletion request is sent.
     * @return A RestResponse object containing the response details from the deletion
     *         operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sends a request to set a preferred speed for a user's subscription. This method is
     * used to apply speed enhancements, often as part of a promotion or upgrade.
     *
     * @param url The endpoint URL where the preferred speed set request is sent.
     * @return A RestResponse object containing the response details from the set
     *         operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sends a request to remove a preferred speed setting from a subscription. This could
     * be part of a downgrade process or when special speed privileges expire.
     *
     * @param url The endpoint URL where the preferred speed removal request is sent.
     * @return A RestResponse object containing the response details from the removal
     *         operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse removePreferedSpeed(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/preferredspeed/";
        return this.delete(modifiedUrl);
    }


    /**
     * Sends a request to remove any speed restrictions on a user's subscription. This
     * method is used when the speed limiting period ends or when a user's service level
     * is changed to one without speed restrictions.
     *
     * @param url The endpoint URL where the speed unset request is sent.
     * @return A RestResponse object containing the response details from the speed unset
     *         operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves the usage details for a specific subscription. This method is used to
     * fetch current usage statistics like data consumed, voice minutes used, etc., which
     * may be displayed to the user or used for billing.
     *
     * @param url The endpoint URL where the subscription usage details request is sent.
     * @return A RestResponse object containing the usage details.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getSubscriptionsUsageDetails(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators";
        return this.get(modifiedUrl);
    }


    /**
     * Sends a request to override the accumulated usage statistics for a subscription.
     * This is typically used for correcting discrepancies or resetting usage counters.
     *
     * @param url The endpoint URL where the accumulated usage override request is sent.
     * @return A RestResponse object containing the response details from the override
     *         operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse overrideAccumulatedUsage(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("ASSETNAME")))
        {
            return new RestResponse(999, "SUBSCRIBERID/ASSETNAME is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/accumulators/" + this.getParameter("ASSETNAME");
        return this.post(modifiedUrl);
    }


    /**
     * Initiates a request to update the special day token for a subscription. This method
     * may be used during promotions or special events to apply temporary benefits or
     * changes to user subscriptions.
     *
     * @param url The endpoint URL where the special day token update request is sent.
     * @return A RestResponse object containing the response details from the update
     *         operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sends a request to update the subscription package details at the given URL. This
     * method is typically used when a subscription package needs to be modified, such as
     * upgrading or downgrading a user's service package.
     *
     * @param url The endpoint URL where the subscription package update request is sent.
     * @return A RestResponse object containing the response details from the update
     *         operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse updateSubscriptionsPackage(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("PACKAGENAME")))
        {
            return new RestResponse(999, "SUBSCRIBERID/PACKAGENAME is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/package/" + this.getParameter("PACKAGENAME");
        return this.post(modifiedUrl);
    }


    /**
     * Executes a request to update the barring status of a subscriber. Barring status is
     * used to restrict or allow the subscriber's ability to make or receive calls and use
     * data services.
     *
     * @param url The endpoint URL where the barring status update request should be sent.
     * @return A RestResponse object containing the result of the barring status update.
     *
     * @AIGeneratedComment.
     */
    public RestResponse updateBarringStatus(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("BARRINGSTATUS")))
        {
            return new RestResponse(999, "SUBSCRIBERID/BARRINGSTATUS is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/barringstatus/" + this.getParameter("BARRINGSTATUS");
        return this.put(modifiedUrl);
    }


    /**
     * Initiates a request to activate a Turbo Boost for a subscriber. This method allows
     * for on-demand enhancement of data speed or volume for a limited time period.
     *
     * @param url The endpoint URL where the Turbo Boost activation request should be
     *            sent.
     * @return A RestResponse object indicating the activation status.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sends a request to deactivate an active Turbo Boost for a subscriber. This method
     * is used to manually stop a Turbo Boost event before its scheduled end time.
     *
     * @param url The endpoint URL where the Turbo Boost deactivation request should be
     *            sent.
     * @return A RestResponse object indicating the success or failure of the
     *         deactivation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse deActivateTurboBoost(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) && StringUtils.isEmpty(this.getParameter("SPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/turboboost/" + this.getParameter("SPEED");
        return this.delete(modifiedUrl);
    }


    /**
     * Retrieves the record of a Turbo Boost event for a subscriber. Turbo Boost is a
     * temporary enhancement of user's data speed or volume, and this method allows
     * checking the status or existence of such an event.
     *
     * @param url The endpoint URL where the Turbo Boost record request should be sent.
     * @return A RestResponse object with the details of the Turbo Boost event.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getTurboBoostRecord(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SPEED")))
        {
            return new RestResponse(999, "SUBSCRIBERID/SPEED is missing");
        }
        String modifiedUrl = url + this.getParameter("SUBSCRIBERID") + "/turboboost/" + this.getParameter("SPEED");
        return this.get(modifiedUrl);
    }


    /**
     * Fetches subscription details associated with a given IMSI. This method is
     * particularly useful for operations that need to verify or manage subscriptions
     * based on subscriber identity.
     *
     * @param url The endpoint URL where the subscription information request should be
     *            sent.
     * @return A RestResponse object containing subscription details for the specified
     *         IMSI.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getSubscriptionsByIMSI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("IMSI")))
        {
            return new RestResponse(999, "IMSI is missing");
        }
        String modifiedUrl = url + "identities/imsi/" + this.getParameter("IMSI") + "/subscriptionid";
        return this.get(modifiedUrl);
    }


    /**
     * Requests detailed information about a specific package or plan. This is useful for
     * customer support and management operations that require insight into package
     * attributes.
     *
     * @param url The endpoint URL where the package details request should be sent.
     * @return A RestResponse object containing detailed information about the package.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getPackageDetails(String url)
    {
        String modifiedUrl = url + "packages/";
        return this.get(modifiedUrl);
    }


    /**
     * Retrieves a list of online sessions from the system. This can be used for
     * monitoring active user sessions and potentially for session management.
     *
     * @param url The endpoint URL where the online sessions query request should be sent.
     * @return A RestResponse object containing the list of online sessions.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getOnlineSessions(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")))
        {
            return new RestResponse(999, "SubscriberId is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/activebeares";
        return this.get(modifiedUrl);
    }


    /**
     * Sends a request to remove a special day configuration from the system. Special days
     * are typically used for applying different billing rates or rules.
     *
     * @param url The endpoint URL where the special day deletion request should be sent.
     * @return A RestResponse object indicating the success or failure of the deletion.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Initiates a request to update the MSISDN (Mobile Station International Subscriber
     * Directory Number) for a subscriber. This is used when changing the phone number
     * associated with a SIM card.
     *
     * @param url The endpoint URL where the MSISDN update request should be sent.
     * @return A RestResponse object containing the response status and any relevant data.
     *
     * @AIGeneratedComment.
     */
    public RestResponse updateMSISDN(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("MSISDN")))
        {
            return new RestResponse(999, "SUBSCRIBERID/MSISDN is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/msisdn/" + this.getParameter("MSISDN");
        return this.put(modifiedUrl);
    }


    /**
     * Sends a request to update the IMSI (International Mobile Subscriber Identity)
     * information for a subscriber. This operation is typically used when the
     * subscriber's SIM card has been changed, and the new IMSI needs to be associated.
     *
     * @param url The endpoint URL where the IMSI update request should be sent.
     * @return A RestResponse object containing the result of the update operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse updateIMSI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("IMSI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/IMSI is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/imsi/" + this.getParameter("IMSI");
        return this.put(modifiedUrl);
    }


    /**
     * Updates the SIPURI (Session Initiation Protocol Uniform Resource Identifier) by
     * making a RESTful call to the given URL. This method is used to update the user's
     * SIP address, which is necessary for initiating and receiving communications in VoIP
     * services.
     *
     * @param url The URL where the SIPURI should be updated.
     * @return A RestResponse object containing the result of the update operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse updateSIPURI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("SIPURI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/IMSI is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/sipuri/" + this.getParameter("SIPURI");
        return this.put(modifiedUrl);
    }


    /**
     * Updates the USERNAI (User Network Access Identifier) by making a RESTful call to
     * the given URL. This method is used to update the identification information of the
     * user in the network, typically after some change in the user's profile or service.
     *
     * @param url The URL where the USERNAI should be updated.
     * @return A RestResponse object containing the result of the update operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse updateUSERNAI(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("SUBSCRIBERID")) || StringUtils.isEmpty(this.getParameter("USERNAI")))
        {
            return new RestResponse(999, "SUBSCRIBERID/USERNAI is missing");
        }
        String modifiedUrl = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/usernai/" + this.getParameter("USERNAI");
        return this.put(modifiedUrl);
    }


    /**
     * Manages subscription tokens by making a RESTful call to the given URL. This method
     * is responsible for adding or removing subscription tokens as needed, based on the
     * computed token changes.
     *
     * @param url The URL where the subscription tokens should be managed.
     * @return A RestResponse object containing the result of the manage operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse manageSubscriptionsToken(String url)
    {
        String serviceTokens = this.getParameter("SERVICE_TOKENS");
        String oldServiceTokens = this.getParameter("OLD_SERVICE_TOKENS");
        logger.info("Managing subscription tokens. Current service tokens: " + serviceTokens + ", Previous service tokens: " + oldServiceTokens);
        // In case of adding a subscriber or purchasing a new service
        if (StringUtils.isNotEmpty(serviceTokens) && StringUtils.isEmpty(oldServiceTokens))
        {
            logger.debug("Old tokens not found, adding new tokens");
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
            logger.debug("Old tokens and new tokens are the same, skipping token update");
            return new RestResponse(0, "TOKENS not updated, skipping provisioning call!");
        }
        // In case of switching product or purchasing a service option under the same
        // service
        else if (StringUtils.isNotEmpty(serviceTokens) && StringUtils.isNotEmpty(oldServiceTokens)
                && !serviceTokens.equalsIgnoreCase(oldServiceTokens))
        {
            logger.debug("Old tokens and new tokens are different, updating tokens");
            RestResponse tokenRestResponse = new RestResponse(999, "failed to update token");
            String tokenToAdd = this.getTokenToAdd();
            String tokenToRemove = this.getTokenToRemove();
            if (StringUtils.isNotEmpty(tokenToAdd))
            {
                logger.debug("New tokens to add: " + tokenToAdd);
                String[] addTokens = tokenToAdd.split(",");
                for (String addToken : addTokens)
                {
                    this.addParameter("TOKENS", addToken);
                    tokenRestResponse = this.addSubscriptionsToken(url);
                }
            }
            if (StringUtils.isNotEmpty(tokenToRemove))
            {
                logger.debug("Old tokens to remove: " + tokenToRemove);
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
            logger.debug("Canceling service, removing old tokens: " + oldServiceTokens);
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
        logger.warn("No condition matched for token provisioning!");
        return new RestResponse(0, "No condition matched for token provisioning!");
    }


    /**
     * Makes a RESTful call to remove subscription tokens from a given URL. This method
     * handles the communication with a remote service to remove tokens associated with
     * subscriptions.
     *
     * @param url The URL where the subscription tokens should be removed.
     * @return A RestResponse object containing the result of the removal operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Computes the necessary changes in tokens, determining which tokens need to be added
     * or removed. This method analyzes the current state and the desired state to
     * calculate the differences, resulting in a TokensChange object.
     *
     * @return A TokensChange object encapsulating the tokens to add and remove.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves a string representation of tokens that are to be added. This method is
     * typically used internally to access the tokens to be added from the TokensChange
     * instance.
     *
     * @return A string containing tokens to add, or an empty string if no tokens need to
     *         be added.
     *
     * @AIGeneratedComment.
     */
    // Public method to get tokens to add
    private String getTokenToAdd()
    {
        TokensChange tokensChange = computeTokensChange();
        logger.debug("Found token to be added: " + tokensChange.getTokensToAdd());
        return tokensChange.getTokensToAdd();
    }


    /**
     * Retrieves a string representation of tokens that are to be removed. This method is
     * typically used after computing the token changes to get the list of tokens that
     * need to be removed.
     *
     * @return A string containing tokens to remove, or an empty string if no tokens need
     *         to be removed.
     *
     * @AIGeneratedComment.
     */
    // Public method to get tokens to remove
    private String getTokenToRemove()
    {
        TokensChange tokensChange = computeTokensChange();
        logger.debug("Found token to be removed: " + tokensChange.getTokensToRemove());
        return tokensChange.getTokensToRemove();
    }

    /**
     * The TokensChange class represents the changes required in the tokens, including
     * both additions and removals.
     *
     * This class holds the information about which tokens need to be added or removed,
     * encapsulating the state of token changes as a result of some operation.
     *
     * @AIGeneratedComment.
     */
    private static class TokensChange
    {

        private final String tokensToAdd;
        private final String tokensToRemove;


        /**
         * Constructs a new TokensChange object with specified tokens to add and remove.
         * This constructor initializes the TokensChange with the provided tokens, setting
         * up the state for further processing.
         *
         * @param tokensToAdd A string representing the tokens to be added.
         * @param tokensToRemove A string representing the tokens to be removed.
         *
         * @AIGeneratedComment.
         */
        public TokensChange(String tokensToAdd, String tokensToRemove)
        {
            this.tokensToAdd = tokensToAdd;
            this.tokensToRemove = tokensToRemove;
        }


        /**
         * Retrieves a string representation of tokens that are to be added. This method
         * is typically used after computing the token changes to get the list of tokens
         * that need to be added.
         *
         * @return A string containing tokens to add, or an empty string if no tokens need
         *         to be added.
         *
         * @AIGeneratedComment.
         */
        public String getTokensToAdd()
        {
            return tokensToAdd;
        }


        /**
         * Identifies the tokens that need to be removed from a particular context or
         * session. This method is likely used in session management or security contexts
         * where certain tokens (e.g., authentication tokens) need to be invalidated or
         * removed.
         *
         * @return A string containing the tokens to be removed, formatted in a way
         *         suitable for the application's needs.
         *
         * @AIGeneratedComment.
         */
        public String getTokensToRemove()
        {
            return tokensToRemove;
        }
    }


    /**
     * Retrieves the limits for a specific service or user from the API specified by the
     * URL. This method sends a GET request to the API and expects a response containing
     * limit details, wrapped in a RestResponse object.
     *
     * @param url The URL of the API endpoint for retrieving limits.
     * @return A RestResponse object containing the limits data from the API response.
     *
     * @AIGeneratedComment.
     */
    public RestResponse getLimits(String url)
    {
        if (this.getParameter("SUBSCRIBERID").isEmpty())
        {
            return new RestResponse(999, "SUBSCRIBERID is missing");
        }
        String urlValue = url + "subscriptions/" + this.getParameter("SUBSCRIBERID") + "/limits";
        return this.get(urlValue);
    }


    /**
     * Sets the accumulator volume to a prorated value based on internal logic. This
     * method is used to calculate and set a prorated accumulator volume without
     * explicitly providing the value. It likely involves internal calculations to
     * determine the appropriate prorated value.
     *
     * @param url The URL of the API endpoint for setting the prorated accumulator volume.
     * @return A RestResponse object representing the result of the operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sets the accumulator volume to a prorated value through the API specified by the
     * URL. This method sends a request to update the accumulator volume for a user or
     * service with a prorated value.
     *
     * @param url The URL of the API endpoint for setting the accumulator volume.
     * @param proratedValue The prorated value to set the accumulator volume to.
     * @return A RestResponse object encapsulating the response from the API.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sends a request to add a new user to the system using the specified URL. This
     * method is used to create a new user record via the server's API. The response is
     * captured in a RestResponse object.
     *
     * @param url The URL endpoint for adding a new user.
     * @return A RestResponse object containing the server's response to the add user
     *         request.
     *
     * @AIGeneratedComment.
     */
    public RestResponse addUser(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("USERID")))
        {
            return new RestResponse(999, "USERID is missing");
        }
        String userUrl = url + "users/" + this.getParameter("USERID");
        return this.put(userUrl);
    }


    /**
     * Sends a request to delete a user from the system using the specified URL. This
     * method communicates with the server to remove a user record. The result of the
     * operation is returned as a RestResponse.
     *
     * @param url The URL endpoint for deleting a user.
     * @return A RestResponse object containing the outcome of the delete operation.
     *
     * @AIGeneratedComment.
     */
    public RestResponse deleteUser(String url)
    {
        if (StringUtils.isEmpty(this.getParameter("USERID")))
        {
            return new RestResponse(999, "USERID is missing");
        }
        String userUrl = url + "users/" + this.getParameter("USERID");
        return this.delete(userUrl);
    }


    /**
     * Submits a request to the FFM (Feature, Function, and Module) endpoint with the
     * given JSON data. This method is responsible for posting data to the FFM API and
     * retrieving the response wrapped in a RestResponse object.
     *
     * @param url The URL of the FFM API endpoint.
     * @param jsonObject The JSON object containing data to be sent to the FFM endpoint.
     * @return A RestResponse object encapsulating the response from the FFM API.
     *
     * @AIGeneratedComment.
     */
    public RestResponse postFFM(String url, JSONObject jsonObject)
    {
        try
        {
            if (null == jsonObject)
            {
                jsonObject = buildJsonData();
            }
            logInput("CALLING POST OPERATION ON FFM : " + url);
            HttpRequest request = addOrganizationHeaders(HttpRequest.newBuilder(new URI(url))).version(HttpClient.Version.HTTP_1_1)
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


    /**
     * Posts the promotion rule to the API specified by the URL. This method sends a JSON
     * object containing the promotion rule details to the server and expects a string
     * response, typically a confirmation or result of the operation.
     *
     * @param url The URL of the promotion rule API endpoint.
     * @param jsonObject The JSON object containing promotion rule data.
     * @return A string response from the server after posting the promotion rule.
     *
     * @AIGeneratedComment.
     */
    public String postPromotionruleAPI(String url, JSONObject jsonObject)
    {
        try
        {
            logInput("CALLING postPromotionruleAPI : " + url);
            HttpRequest request = addOrganizationHeaders(HttpRequest.newBuilder(new URI(url))).version(HttpClient.Version.HTTP_1_1)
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


    /**
     * Builds the form data for the HTTP request body. This private method constructs a
     * BodyPublisher which is used to send form data in an HTTP POST request. It typically
     * handles URL encoding and ensures the correct content-type is set for the request.
     *
     * @return A BodyPublisher with the encoded form data for the HTTP request.
     *
     * @AIGeneratedComment.
     */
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


    private HttpRequest.Builder addOrganizationHeaders(HttpRequest.Builder builder)
    {
        logger.debug("Adding multi-tenancy headers - Company ID: " + companyId + ", Domain: " + domainName);
        return builder.header(COMPANY_ID_HEADER, Long.toString(companyId)).header(COMPANY_DOMAIN_HEADER, domainName);
    }


    private void logRequestHeaders(HttpRequest request)
    {
        if (logger.isDebugEnabled())
        {
            logger.debug("\nFinal Request Headers being sent:");
            request.headers().map().forEach((key, values) -> {
                logger.debug("  " + key + ": " + String.join(", ", values));
            });
        }
    }


    /**
     * Constructs the query string to be appended to the URL for a GET request. This
     * method typically converts a set of parameters into a URL-encoded query string
     * format.
     *
     * @return A string representing the query part of a URL, based on the current state
     *         of the object.
     *
     * @AIGeneratedComment.
     */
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
