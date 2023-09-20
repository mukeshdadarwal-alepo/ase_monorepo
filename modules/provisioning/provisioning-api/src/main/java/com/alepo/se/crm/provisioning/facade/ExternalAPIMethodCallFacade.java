/**
 * 
 */
package com.alepo.se.crm.provisioning.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.taglib.util.LiferayExtensionHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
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


/**
 * The class ExternalAPIMethodCallFacade calls an external API method facade and interact
 * with multiple interfaces and/or components.
 * 
 */
public class ExternalAPIMethodCallFacade
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());
    private AlepoRESTClient alepoRest = null;
    private ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.createProvisioningTargets(0L);


    public ExternalAPIMethodCallFacade(String externalSystem, String authType) throws AlepoCustomException, NoSuchProvisioningTargetsException
    {
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
            alepoRest = AlepoRestClientFactory.getInstance().getClient(getProvisioningTargets().getWebServiceEndPointUser(),
                    getProvisioningTargets().getWebServiceEndPointPassword(), getProvisioningTargets().getProvisioningTargetName(),
                    GetterUtil.getString(authType, "auth2"));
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
        else if ("simulateRadius".equalsIgnoreCase(callMethod))
        {
            jsonObject = this.simulateRadius(ctx, provisioningTargets);
        }
        else
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_FAILED_TO_EXECUTE_COMMANDS, callMethod);
        }
        json = (JSONObject) jsonObject;
        delegateResponse.setValue("operationSuccess", json);
        return delegateResponse;
    }


    /**
     * Return all the limits (monthly) on the accumulators for the subscriber.
     * 
     * @param ctx
     * @param provisioningTargets
     * @return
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
     * Return all shared limits (monthly) on the accumulators for the subscriber.
     * 
     * @param ctx
     * @param provisioningTargets
     * @return
     * @throws AlepoCustomException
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
     * This API is used to send a request to terminate users current session. Alepo sends
     * a Disconnect-Message request to the NAS to terminate the user session upon
     * receiving this request
     * 
     * @param ctx
     * @param provisioningTargets
     * @return
     * @throws AlepoCustomException
     */
    public JSONObject terminateSession(DelegateContext ctx) throws AlepoCustomException
    {
        return this.invoke(ctx, "sessions/terminate/", ProvisioningErrorKeys.KEY_FAILED_TO_TERMINATE_SESSION);
    }


    /**
     * This API is used to delete/remove active sessions from Alepo AAA system.
     * 
     * @param ctx
     * @param provisioningTargets
     * @return
     * @throws AlepoCustomException
     */
    public JSONObject deleteSession(DelegateContext ctx) throws AlepoCustomException
    {
        return this.invoke(ctx, "sessions/", ProvisioningErrorKeys.KEY_FAILED_TO_DROP_SESSION);
    }


    /**
     * This API is used to send a request to test radius request to the NAS *
     * 
     * @param ctx
     * @param provisioningTargets
     * @return
     * @throws AlepoCustomException
     *             https://demo.aaa.local:8080/aaa-ems/v10.0/users/{userid}/simulateauthentication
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


    private JSONObject invoke(DelegateContext ctx, String uri, String errorKey) throws AlepoCustomException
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
        // As AAA EMS 11.0 uses post method for termination/deletion of session we have
        // changed this to post method
        // SER-8699 : Change the HTTP Method POST for Terminate Session
        // NOTE : This will now work only with AAA 11.0 and will not be compatible with
        // AAA 10.0
        RestResponse response = alepoRest.post(url);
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


    /* updates parameter required for dunning action */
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


    public ProvisioningTargets getProvisioningTargets()
    {
        return provisioningTargets;
    }


    public void setProvisioningTargets(ProvisioningTargets provisioningTargets)
    {
        this.provisioningTargets = provisioningTargets;
    }


    /* sends rest call to CM for remove dunning action */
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


    /* sends rest call to CM for revoke dunning action */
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


    /* sends rest call to CM for post payment action */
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


    /* sends rest call to CM for resume dunning action */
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


    /* sends rest call to CM for finalize Subscriber action */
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
     * Send subscriber records to CM server.
     * 
     * @param ctx
     * @return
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
     * Send request to CM server to execute policy on subscribers.
     * 
     * @return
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
