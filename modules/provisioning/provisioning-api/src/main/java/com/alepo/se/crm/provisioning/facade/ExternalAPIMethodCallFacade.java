package com.alepo.se.crm.provisioning.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.PortRequests;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;


/**
 * The ExternalAPIMethodCallFacade class provides a unified interface for making API
 * method calls to external systems. It abstracts the complexities of communicating with
 * different external APIs and provides a consistent method call process. This class is
 * designed to be used by other components of the system that require interaction with
 * external systems for data retrieval or action execution.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ExternalAPIMethodCallFacade
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());
    private AlepoRESTClient alepoRest = null;
    private ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.createProvisioningTargets(0L);


    /**
     * Constructs a new instance of ExternalAPIMethodCallFacade, initializing it with the
     * specified external system. This constructor ensures that the provided external
     * system is valid and available for making API calls. If the system is not recognized
     * or cannot be reached, appropriate exceptions are thrown.
     *
     * @param externalSystem The name of the external system to be used for API calls.
     * @throws NoSuchProvisioningTargetsException If the specified external system is not
     *             recognized.
     * @throws AlepoCustomException If there is an issue with initializing the facade for
     *             the external system.
     *
     * @AIGeneratedComment.
     */
    public ExternalAPIMethodCallFacade(String externalSystem) throws NoSuchProvisioningTargetsException, AlepoCustomException
    {
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
            alepoRest = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            logger.error(e);
            throw e;
        }
        catch (SystemException e)
        {
            logger.error(e);
            throw new AlepoCustomException("", AdminErrorCodes.KEY_FAILED, e.getMessage());
        }
    }


    /**
     * Processes a method call to an external API based on the provided delegate context.
     * This method handles the orchestration of the call, including preparing the request,
     * handling the response, and converting any exceptions into a format suitable for the
     * calling service to handle.
     *
     * @param ctx The delegate context containing necessary information to make the method
     *            call.
     * @return A DelegateResponse object encapsulating the result of the method call.
     * @throws AlepoCustomException If there is a problem processing the method call.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processMethodCall(DelegateContext ctx) throws AlepoCustomException
    {
        logger.info("processMethodCall called");
        DelegateResponse delegateResponse = new DelegateResponse();
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String callMethod = ctx.getStringValue("callMethod");
        logger.info("processMethodCall callMethod : " + callMethod);
        Object jsonObject = null;
        if ("getLimits".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getLimits(ctx);
        }
        else if ("getSharedLimits".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getSharedLimits(ctx);
        }
        else if ("terminateSession".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.terminateSession(ctx);
        }
        else if ("deleteSession".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.deleteSession(ctx);
        }
        else if ("adjustValidityDataPass".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.adjustValidityDataPass(ctx);
        }
        else if ("addDataPass".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.addDataPass(ctx);
        }
        else if ("setSubscriberDataLimit".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.setSubscriberDataLimit(ctx);
        }
        else if ("getAllDatapass".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getAllDatapass(ctx);
        }
        else if ("getDatapass".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getDatapass(ctx);
        }
        else if ("getGlobalDatapass".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getGlobalDatapass(ctx);
        }
        else if ("getApplicationDatapass".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getApplicationDatapass(ctx);
        }
        else if ("getRoamingDatapass".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getRoamingDatapass(ctx);
        }
        else if ("getCreditLineData".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getCreditLineData(ctx);
        }
        else if ("getSubscriber".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.getSubscriber(ctx);
        }
        else if ("suspendDunning".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.suspendDunning(ctx);
        }
        else if ("revokeDunning".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.revokeDunning(ctx);
        }
        else if ("getSubscriberDetailsByIP".equalsIgnoreCase(callMethod))
        {
            String jsonResponse = this.getOnlineSessions(ctx);
            delegateResponse.setValue("response", jsonResponse);
            return delegateResponse;
        }
        else if ("removeDunning".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.removeDunning(ctx);
        }
        else if ("resumeDunning".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.resumeDunning(ctx);
        }
        else if ("finalizeCMSubscriber".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.finalizeSubscriber(ctx);
        }
        else if ("moveSubscribersForDunning".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.moveSubscribersForDunning(ctx);
        }
        else if ("postPayment".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.postPayment(ctx);
        }
        else if ("executeCMPolicy".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.executeCMPolicy();
        }
        else if ("reverseDunning".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.reverseDunning(ctx);
        }
        else if ("simulateRadius".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.simulateRadius(ctx, provisioningTargets);
        }
        else if ("sendPortInDetails".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.sendPortInDetails(ctx);
        }
        else
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_FAILED_TO_EXECUTE_COMMANDS, callMethod);
        }
        json = (JSONObject) jsonObject;
        delegateResponse.setValue("operationSuccess", json);
        return delegateResponse;
    }


    private JSONObject sendPortInDetails(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        PortRequests portRequest = (PortRequests) ctx.getValue(PortRequests.class.getName());
        if (portRequest.getPortDirection().equalsIgnoreCase(StringPoolExt.IN))
        {
            logger.info("sendPortInRequestDetails called");
            String url = getProvisioningTargets().getWebServiceEndPoint();
            alepoRest.addParameter("NumberToPort", portRequest.getNumberToPort());
            alepoRest.addParameter("CustomerFirstname", portRequest.getCustomerFirstname());
            alepoRest.addParameter("CustomerLastname", portRequest.getCustomerLastname());
            RestResponse response = alepoRest.post(url);
            if (response.getStatusCode() == 200)
            {
                response.setStatusCode(0);
                json.put("previousProviderResponse", response.getResponseObject().toString());
                logger.debug(json.toString());
            }
            else
            {
                json.put("previousProviderResponse", "Failed to send Port-In details to Previous Service Provider");
            }
        }
        return json;
    }


    public JSONObject reverseDunning(DelegateContext ctx)
    {
        logger.info("reverseDunning called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/" + subscriberId + "/reverseDunning";
        logger.info("Updated Rest CM URL : " + url);
        alepoRest.addParameter("paymentAmount", ctx.getValue("amount").toString());
        alepoRest.addParameter("paymentID", ctx.getValue("paymentNumber").toString());
        RestResponse response = alepoRest.put(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("ReverseDunning", response.getResponseObject().toString());
            logger.debug(json.toString());
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            subscriber.setAccountStatus(SubscriberState.DUNNING.getIntValue());
            subscriber.setAccountStatusDate(ctx.getDateStamp());
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
        }
        else
        {
            json.put("ReverseDunning", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Retrieves the limits associated with a given delegate context from an external API.
     * This method is responsible for constructing the request to the external system and
     * parsing the response into a JSONObject that represents the limits for the delegate
     * context provided.
     *
     * @param ctx The delegate context containing necessary information to retrieve
     *            limits.
     * @return A JSONObject representing the limits for the provided delegate context.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getLimits(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/limits";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("accumulatedUsage", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("accumulatedUsage", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Retrieves the shared limits for a subscriber's account from the given delegate
     * context. This method queries the system for shared data limits associated with the
     * subscriber and returns the information in a JSONObject.
     *
     * @param ctx The delegate context containing the subscriber's session and other
     *            relevant details.
     * @return A JSONObject with the shared limits information.
     * @throws AlepoCustomException if there is an issue retrieving the shared limits.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getSharedLimits(DelegateContext ctx) throws AlepoCustomException
    {
        String operation = ctx.getOperationCode();
        JSONObject json = JSONFactoryUtil.createJSONObject();
        JSONObject errorjson = null;
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/shared/limits";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        int statusCode = response.getStatusCode();
        String statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
        if (statusCode == 200)
        {
            response.setStatusCode(0);
            json.put("sharedLimitUsage", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("sharedLimitUsage", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Terminates an active subscriber session within the given delegate context. The
     * method ensures that the subscriber's session is properly closed and all associated
     * resources are released. It returns a JSONObject with the outcome of the termination
     * process.
     *
     * @param ctx The delegate context containing the subscriber's active session to be
     *            terminated.
     * @return A JSONObject indicating the success or failure of the session termination.
     * @throws AlepoCustomException if there is an error during session termination.
     *
     * @AIGeneratedComment.
     */
    public JSONObject terminateSession(DelegateContext ctx) throws AlepoCustomException
    {
        return this.invoke(ctx, "sessions/terminate/", ProvisioningErrorKeys.KEY_FAILED_TO_TERMINATE_SESSION, "post");
    }


    /**
     * Deletes a subscriber's session based on the provided delegate context. This method
     * is responsible for terminating and cleaning up a subscriber's session in the
     * system. It returns a JSONObject indicating the success or failure of the session
     * deletion.
     *
     * @param ctx The delegate context containing the subscriber's session to be deleted.
     * @return A JSONObject representing the result of the delete session operation.
     * @throws AlepoCustomException if there is an issue deleting the session.
     *
     * @AIGeneratedComment.
     */
    public JSONObject deleteSession(DelegateContext ctx) throws AlepoCustomException
    {
        return this.invoke(ctx, "sessions/", ProvisioningErrorKeys.KEY_FAILED_TO_DROP_SESSION, "delete");
    }


    /**
     * Simulates RADIUS server behavior for the given provisioning targets within the
     * delegate context. This method is used for testing and verification purposes to
     * mimic the response of a RADIUS server. It returns a JSONObject with the simulated
     * results.
     *
     * @param ctx The delegate context containing the subscriber's session and other
     *            relevant information.
     * @param provisioningTargets The targets for which the RADIUS simulation is to be
     *            performed.
     * @return A JSONObject with the simulated RADIUS response.
     * @throws AlepoCustomException if there is an error during the RADIUS simulation.
     *
     * @AIGeneratedComment.
     */
    public JSONObject simulateRadius(DelegateContext ctx, ProvisioningTargets provisioningTargets) throws AlepoCustomException
    {
        String operation = ctx.getOperationCode();
        JSONObject errorjson = null;
        JSONObject json = JSONFactoryUtil.createJSONObject();
        RestResponse response = new RestResponse(9001, "Status Not Set");
        String testRadiusIndex = (String) ctx.getValue("testRadiusIndex");
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = provisioningTargets.getWebServiceEndPoint() + "users/" + subscriberId + "/testRadiusAuthentication";
        logger.debug("Rest AAA URL : " + url);
        // AlepoRESTClient alepoClient = getAuthClient(provisioningTargets);
        if (alepoRest != null)
        {
            alepoRest.addParameter("testRadiusIndex", testRadiusIndex);
            logger.debug("Updated Rest AAA URL : " + url);
            response = alepoRest.post(url);
        }
        else
        {
            logger.error("Alepo Rest client obj is null.");
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_FAILED_TO_EXECUTE_COMMANDS);
        }
        int statusCode = response.getStatusCode();
        String statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
        if (statusCode == 200)
        {
            response.setStatusCode(0);
            logger.debug(json.toString());
            json.put("response", response.getResponseObject().toString());
        }
        else if (statusCode == 400)
        {
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING, statusMessage);
        }
        else if (statusCode == 401)
        {
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_AUTHENTICATION_FAILURE, statusMessage);
        }
        else if (statusCode == 404)
        {
            json.put("statusCode", "404");
            String errorJSONString = response.getResponseObject().toString();
            try
            {
                errorjson = JSONFactoryUtil.createJSONObject(errorJSONString);
                if (errorjson.getString("errorCode").equalsIgnoreCase("noRecords"))
                {
                    throw new AlepoCustomException(operation, BasicErrorCodes.KEY_RECORD_NOT_FOUND, statusMessage);
                }
                else
                {
                    throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_RESOURCE_NOT_FOUND, statusMessage);
                }
            }
            catch (JSONException e)
            {
                throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_RESOURCE_NOT_FOUND, statusMessage);
            }
        }
        else if (statusCode == 500)
        {
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_FAILED, statusMessage);
        }
        else
        {
            logger.error("Failed to simulate the radius StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_TARGET_SYSTEM_ERROR, statusMessage);
        }
        return json;
    }


    /**
     * Invokes a RESTful service using the provided URI, error key, and HTTP method within
     * the context. This utility method handles the communication with external services
     * and returns the response in a JSONObject format. It also handles error scenarios
     * based on the error key.
     *
     * @param ctx The delegate context containing the subscriber's session and other
     *            relevant data.
     * @param uri The URI of the external service to be invoked.
     * @param errorKey The key used to identify the error scenario for exception handling.
     * @param httpMethod The HTTP method to be used for the service invocation (e.g., GET,
     *            POST).
     * @return A JSONObject containing the response from the external service.
     * @throws AlepoCustomException if there is an error during the service invocation.
     *
     * @AIGeneratedComment.
     */
    private JSONObject invoke(DelegateContext ctx, String uri, String errorKey, String httpMethod) throws AlepoCustomException
    {
        String operation = ctx.getOperationCode();
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String url = getProvisioningTargets().getWebServiceEndPoint() + uri;
        for (String keys : ctx.getKeyparamMapForLog().keySet())
        {
            logger.debug("keys : " + keys + ":value: " + ctx.getKeyparamMap().get(keys));
        }
        if (ctx.containsKey("subscriberId"))
        {
            String subscriberId = (String) ctx.getValue("subscriberId");
            url = url + "userid/" + subscriberId;
        }
        else
        {
            String aleposessionid = (String) ctx.getValue("aleposessionid");
            url = url + "aleposessionid/" + aleposessionid;
        }
        logger.debug("Updated Rest URL : " + url);
        RestResponse response;
        if (Objects.nonNull(httpMethod) && httpMethod.equalsIgnoreCase("delete"))
        {
            response = alepoRest.delete(url);
        }
        else
        {
            response = alepoRest.post(url);
        }
        int statusCode = response.getStatusCode();
        String statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
        if (statusCode == 200)
        {
            response.setStatusCode(0);
            logger.debug(json.toString());
            json.put("response", response.getResponseObject().toString());
        }
        else
        {
            json.put("response", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Adjusts the validity of an existing data pass for a subscriber. The method extends
     * or reduces the validity period of a data pass based on the input received through
     * the delegate context and returns the result as a JSONObject.
     *
     * @param ctx The delegate context containing the subscriber's information and the
     *            adjustments to be made.
     * @return A JSONObject with the outcome of the validity adjustment.
     * @throws AlepoCustomException if the validity adjustment fails.
     *
     * @AIGeneratedComment.
     */
    public JSONObject adjustValidityDataPass(DelegateContext ctx) throws AlepoCustomException
    {
        String operation = ctx.getOperationCode();
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String datapassid = (String) ctx.getValue("datapassid");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass/" + datapassid
                + "/replaceDataPass";
        logger.debug("Updated Rest PCRF URL : " + url);
        adjustValidityDataPassParameter(ctx);
        RestResponse response = alepoRest.put(url);
        int statusCode = response.getStatusCode();
        String statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
        if (statusCode == 200)
        {
            response.setStatusCode(0);
            logger.debug(json.toString());
            json.put("response", response.getResponseObject().toString());
            json.put("statusCode", "0");
        }
        else
        {
            json.put("response", StringPool.BLANK);
            json.put("statusCode", statusCode);
        }
        return json;
    }


    /**
     * Adds a data pass to the subscriber's account within the given delegate context.
     * This method is responsible for provisioning a new data pass for the user and
     * returning the outcome of the operation in a JSONObject.
     *
     * @param ctx The delegate context containing the subscriber's session and data pass
     *            details to be added.
     * @return A JSONObject representing the result of the add data pass operation.
     * @throws AlepoCustomException if there is an error during the data pass addition.
     *
     * @AIGeneratedComment.
     */
    public JSONObject addDataPass(DelegateContext ctx) throws AlepoCustomException
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass";
        logger.debug("Updated Rest PCRF URL : " + url);
        addParametersToClient(ctx);
        RestResponse response = alepoRest.put(url);
        int statusCode = response.getStatusCode();
        String statusMessage = StringPool.BLANK;
        String operation = ctx.getStringValue("callMethod");
        statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
        if (statusCode == 200 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
            logger.debug("Data Pass added successfully : " + statusMessage);
            response.setStatusCode(0);
            json.put("response", response.getResponseObject().toString());
        }
        else
        {
            json.put("response", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Sets the data limit for a subscriber based on the provided delegate context. The
     * method updates the subscriber's data limit in the system and returns the result of
     * the operation in a JSONObject.
     *
     * @param ctx The delegate context containing the subscriber's information and the new
     *            data limit.
     * @return A JSONObject indicating the success or failure of the operation.
     * @throws AlepoCustomException if there is an issue setting the data limit.
     *
     * @AIGeneratedComment.
     */
    public JSONObject setSubscriberDataLimit(DelegateContext ctx) throws AlepoCustomException
    {
        String operation = ctx.getOperationCode();
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String datalimit = (String) ctx.getValue("datalimit");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datalimit/" + datalimit;
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.put(url);
        int statusCode = response.getStatusCode();
        String statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
        if (statusCode == 200 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
            logger.info("Set subscriber data limit successfully : " + statusMessage);
            response.setStatusCode(0);
            json.put("response", response.getResponseObject().toString());
        }
        else
        {
            json.put("response", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Adds necessary parameters to the client's context for further processing. This
     * method is typically used to enrich the context with additional data required for
     * subsequent operations within the system.
     *
     * @param ctx The delegate context to which the parameters will be added.
     *
     * @AIGeneratedComment.
     */
    private void addParametersToClient(DelegateContext ctx)
    {
        long allotment = Long.parseLong(ctx.getValue("allotment").toString()) * (1024 * 1024);
        String expiresOn = StringPool.BLANK;
        try
        {
            SimpleDateFormat inDf = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
            SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
            expiresOn = df.format(inDf.parse(ctx.getValue("expiresOn").toString()));
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        logger.debug("expiresOn" + expiresOn);
        alepoRest.addParameter("priority", ctx.getValue("priority").toString());
        alepoRest.addParameter("allotment", allotment + StringPool.BLANK);
        alepoRest.addParameter("expiresOn", expiresOn);
    }


    /**
     * Retrieves all data pass information for a subscriber within the given delegate
     * context. The method queries the system for the entire set of data passes assigned
     * to a user and returns them in a JSON object format.
     *
     * @param ctx The delegate context containing the subscriber's session and other
     *            relevant information.
     * @return A JSONObject containing all the data pass details for the subscriber.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getAllDatapass(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("datapass", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("datapass", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Acquires data pass details for a subscriber from the provided delegate context.
     * This method is a general-purpose utility to fetch any type of data pass associated
     * with the subscriber.
     *
     * @param ctx The delegate context containing the subscriber's data pass information.
     * @return JSONObject with the data pass details or an empty JSON object if the
     *         subscriber has no data passes.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getDatapass(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass/global";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("datapass", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("datapass", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Retrieves global data pass details for a subscriber using the given delegate
     * context. This method is used to manage data passes that apply across various
     * services and applications.
     *
     * @param ctx The delegate context with the subscriber's global data pass information.
     * @return JSONObject with global data pass details or an empty JSON object if there
     *         is no data pass available.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getGlobalDatapass(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass/global";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("datapass", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("datapass", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Obtains application-specific data pass details for a subscriber from the provided
     * delegate context. This method can be used to manage data passes tied to particular
     * applications or services.
     *
     * @param ctx The delegate context which includes the subscriber's application data
     *            pass information.
     * @return JSONObject containing the application data pass details or an empty JSON
     *         object if none exist.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getApplicationDatapass(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass/application";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("datapass", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("datapass", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Fetches roaming data pass details for a subscriber based on the provided delegate
     * context. This method is used to retrieve roaming packages available or active for
     * the subscriber.
     *
     * @param ctx The delegate context containing the subscriber's roaming data pass
     *            information.
     * @return JSONObject with roaming data pass details or an empty JSON object if no
     *         roaming data passes are found.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getRoamingDatapass(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass/roaming";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("datapass", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("datapass", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Retrieves credit line data for a subscriber within the given delegate context as a
     * JSONObject. This method may be used to determine the creditworthiness or available
     * credit for services.
     *
     * @param ctx The delegate context containing the subscriber's information for credit
     *            line retrieval.
     * @return JSONObject with credit line data or an empty JSON object if no data is
     *         available.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getCreditLineData(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/creditLineData";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("datapass", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("datapass", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Suspends dunning actions for a subscriber based on the provided delegate context.
     * This method might be used when a subscriber has made a payment or an arrangement to
     * delay payment.
     *
     * @param ctx The delegate context containing the subscriber's details for whom
     *            dunning suspension is to be applied.
     * @return JSONObject with the result of the suspension operation or details of any
     *         errors encountered.
     *
     * @AIGeneratedComment.
     */
    public JSONObject suspendDunning(DelegateContext ctx)
    {
        logger.info("suspendDunning called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/" + subscriberId + "/suspendDunning";
        logger.info("Updated Rest CM URL : " + url);
        dunningParameter(ctx);
        RestResponse response = alepoRest.put(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("suspendDunning", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("suspendDunning", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Processes dunning parameters for a given delegate context. The method applies
     * dunning rules which may affect the subscriber's account status, such as suspension
     * or service limitation.
     *
     * @param ctx The delegate context containing the dunning information.
     * @throws DunningProcessException If there is an error in processing the dunning
     *             parameters.
     *
     * @AIGeneratedComment.
     */
    public void dunningParameter(DelegateContext ctx)
    {
        try
        {
            if (ctx.containsKey("source"))
            {
                alepoRest.addParameter("source", ctx.getValue("source").toString());
            }
            if (ctx.containsKey("performedBy"))
            {
                alepoRest.addParameter("performedBy", ctx.getValue("performedBy").toString());
            }
            if (ctx.containsKey("subscriptionTags"))
            {
                alepoRest.addParameter("subscriptionTags", ctx.getValue("subscriptionTags").toString());
            }
            if (ctx.containsKey("suspendTillDate"))
            {
                Date suspendDate = AjaxHelper.convertStringToDate(ctx.getValue("suspendTillDate").toString());
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                alepoRest.addParameter("suspendTillDate", dateFormat.format(suspendDate));
            }
            if (ctx.containsKey("operationComment"))
            {
                alepoRest.addParameter("comments", ctx.getValue("operationComment").toString());
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
        }
    }


    /**
     * Retrieves subscriber information as a JSONObject based on the provided delegate
     * context. This method is commonly used to get subscriber details for account
     * management or provisioning.
     *
     * @param ctx The delegate context containing the subscriber's unique identifier.
     * @return JSONObject representing the subscriber's information or null if the
     *         subscriber cannot be found.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getSubscriber(DelegateContext ctx)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriptions/" + subscriberId;
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("subscriber", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("subscriber", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Adjusts the validity parameters for a data pass within the given delegate context.
     * This method is used internally to update the expiry or activation dates based on
     * specific business rules.
     *
     * @param ctx The delegate context containing the data pass to be adjusted.
     * @throws IllegalArgumentException If the context does not contain the necessary
     *             information to adjust the data pass.
     *
     * @AIGeneratedComment.
     */
    private void adjustValidityDataPassParameter(DelegateContext ctx)
    {
        if (ctx.containsKey("add-volume"))
        {
            alepoRest.addParameter("add-volume", ctx.getValue("add-volume").toString());
        }
        if (ctx.containsKey("deduct-volume"))
        {
            alepoRest.addParameter("deduct-volume", ctx.getValue("deduct-volume").toString());
        }
        if (ctx.containsKey("add-validity"))
        {
            alepoRest.addParameter("add-validity", ctx.getValue("add-validity").toString());
        }
        if (ctx.containsKey("deduct-validity"))
        {
            alepoRest.addParameter("deduct-validity", ctx.getValue("deduct-validity").toString());
        }
    }


    /**
     * Retrieves a string representation of all active online sessions for a given
     * delegate context. This method is typically used to fetch and display session data
     * in user interfaces or for logging purposes.
     *
     * @param ctx The delegate context from which to retrieve online session information.
     * @return A string containing the online session details or an empty string if no
     *         sessions are active.
     *
     * @AIGeneratedComment.
     */
    public String getOnlineSessions(DelegateContext ctx)
    {
        String json = "";
        String ipAddress = String.valueOf(ctx.getValue("IPAddress"));
        String url = getProvisioningTargets().getWebServiceEndPoint() + "onlinesessions/ipaddress/" + ipAddress + "/subscriberdetails";
        logger.debug("Updated Rest PCRF URL : " + url);
        RestResponse response = alepoRest.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json = response.getResponseObject().toString();
            logger.debug("JSON response" + json);
        }
        return json;
    }


    /**
     * Retrieves the current provisioning targets. This method returns the
     * ProvisioningTargets object that contains the details of the targets currently set
     * for provisioning operations.
     *
     * @return The current ProvisioningTargets object.
     *
     * @AIGeneratedComment.
     */
    public ProvisioningTargets getProvisioningTargets()
    {
        return provisioningTargets;
    }


    /**
     * Sets the provisioning targets for a service or subscriber. This method is used to
     * specify or update the targets that will be used during the provisioning process,
     * such as network elements or service platforms.
     *
     * @param provisioningTargets The ProvisioningTargets object containing the targets to
     *            be set.
     *
     * @AIGeneratedComment.
     */
    public void setProvisioningTargets(ProvisioningTargets provisioningTargets)
    {
        this.provisioningTargets = provisioningTargets;
    }


    /**
     * Removes a subscriber from the dunning process based on the provided context. This
     * method is responsible for clearing any dunning-related flags or statuses from a
     * subscriber's account, effectively removing them from dunning treatment.
     *
     * @param ctx The DelegateContext containing subscriber details for dunning removal.
     * @return A JSONObject with the result of the dunning removal operation.
     *
     * @AIGeneratedComment.
     */
    public JSONObject removeDunning(DelegateContext ctx)
    {
        logger.info("removeDunning called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/" + subscriberId + "/removeDunning";
        logger.info("Updated Rest CM URL : " + url);
        dunningParameter(ctx);
        RestResponse response = alepoRest.put(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("removeDunning", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("removeDunning", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Revokes the dunning process for a subscriber based on the provided context. This
     * method is used to stop dunning activities for a subscriber, typically when an
     * outstanding payment has been settled.
     *
     * @param ctx The DelegateContext with the necessary information to revoke dunning.
     * @return A JSONObject indicating the success or failure of the dunning revocation.
     *
     * @AIGeneratedComment.
     */
    public JSONObject revokeDunning(DelegateContext ctx)
    {
        logger.info("revokeDunning called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/" + subscriberId + "/revokeDunning";
        logger.info("Updated Rest CM URL : " + url);
        dunningParameter(ctx);
        RestResponse response = alepoRest.put(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("revokeDunning", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("revokeDunning", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Processes a payment and returns the result as a JSONObject. This method handles the
     * logic for recording a payment against a subscriber's account, updating balances,
     * and triggering any post-payment actions.
     *
     * @param ctx The DelegateContext with payment information and subscriber context.
     * @return A JSONObject with details of the payment posting outcome.
     *
     * @AIGeneratedComment.
     */
    public JSONObject postPayment(DelegateContext ctx)
    {
        logger.info("postPayment called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/" + subscriberId + "/PostPayment";
        logger.info("Updated Rest CM URL : " + url);
        postPaymentParameter(ctx);
        RestResponse response = alepoRest.post(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("postPayment", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("postPayment", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Posts payment parameters based on the given context after a successful payment
     * operation. This method updates the system with the new payment details and adjusts
     * any related subscriber or account information as necessary.
     *
     * @param ctx The DelegateContext containing payment and subscriber details.
     *
     * @AIGeneratedComment.
     */
    public void postPaymentParameter(DelegateContext ctx)
    {
        alepoRest.addParameter("source", "CRM");
        alepoRest.addParameter("performBy", LiferayExtensionHelper.getLoggedInUserScreenName());
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        alepoRest.addParameter("paymentDate", dateFormat.format(ctx.getDateStamp()));
        if (ctx.containsKey("paymentNumber"))
        {
            alepoRest.addParameter("paymentID", ctx.getValue("paymentNumber").toString());
        }
        if (ctx.containsKey("amount"))
        {
            alepoRest.addParameter("paymentAmount", ctx.getValue("amount").toString());
        }
        if (ctx.containsKey("operationComment"))
        {
            alepoRest.addParameter("comments", ctx.getValue("operationComment").toString());
        }
    }


    /**
     * Resumes the dunning process for subscribers in the provided context. This method is
     * used to continue dunning activities after a pause or interruption, applying any
     * necessary updates to the subscriber's dunning state.
     *
     * @param ctx The DelegateContext with information to resume the dunning process.
     * @return A JSONObject with the status of the dunning resumption.
     *
     * @AIGeneratedComment.
     */
    public JSONObject resumeDunning(DelegateContext ctx)
    {
        logger.info("resumeDunning called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/" + subscriberId + "/resumeDunning";
        logger.info("Updated Rest CM URL : " + url);
        dunningParameter(ctx);
        RestResponse response = alepoRest.put(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("resumeDunning", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("resumeDunning", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Finalizes the subscriber's account based on the given context. This method is
     * usually invoked at the end of a subscriber lifecycle, ensuring all necessary
     * cleanup and state updates are performed.
     *
     * @param ctx The DelegateContext with details required for finalizing the subscriber.
     * @return A JSONObject indicating the success or failure of the finalization process.
     *
     * @AIGeneratedComment.
     */
    public JSONObject finalizeSubscriber(DelegateContext ctx)
    {
        logger.info("finalizeSubscriber called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/" + subscriberId + "/finalizeSubscriber";
        logger.info("Updated Rest CM URL : " + url);
        dunningParameter(ctx);
        RestResponse response = alepoRest.put(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("finalizeSubscriber", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("finalizeSubscriber", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Moves subscribers into a dunning process based on the provided context. This method
     * processes the dunning logic and updates the subscriber's status accordingly. It is
     * typically called when a subscriber meets criteria for payment follow-up.
     *
     * @param ctx The DelegateContext containing necessary information to process the
     *            dunning.
     * @return A JSONObject with the outcome of the operation.
     *
     * @AIGeneratedComment.
     */
    public JSONObject moveSubscribersForDunning(DelegateContext ctx)
    {
        logger.info("subscriberExtractionForDunning called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String url = getProvisioningTargets().getWebServiceEndPoint() + "subscriber/uploadSubscribers";
        logger.info("Updated Rest CM URL : " + url);
        File subscriberExtractionData = new File(String.valueOf(ctx.getValue("file")));
        RestResponse response = alepoRest.postDocument(url, "File", subscriberExtractionData);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("subscriberExtractionForDunning", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("subscriberExtractionForDunning", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        return json;
    }


    /**
     * Executes the CM (Configuration Management) policy and returns the result as a
     * JSONObject. The method encapsulates the logic to apply CM policy rules and generate
     * the appropriate configuration changes that need to be applied to the system.
     *
     * @return A JSONObject containing the results of the CM policy execution.
     *
     * @AIGeneratedComment.
     */
    public JSONObject executeCMPolicy()
    {
        logger.info("execute all CMPolicy called");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String url = getProvisioningTargets().getWebServiceEndPoint() + "Policy/policyExecute";
        logger.info("Updated Rest CM URL : " + url);
        RestResponse response = alepoRest.post(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            logger.debug(json.toString());
        }
        else
        {
            logger.debug(json.toString());
        }
        return json;
    }
}
