/**
 * 
 */
package com.alepo.se.crm.provisioning.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.log4j.MDC;


/**
 * The class ExternalRestCall calls an external API method facade and interact with
 * multiple interfaces and/or components.
 * 
 */
public class FFMRestCallFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private AlepoRESTClient alepoRest = null;
    private String jsonParameters = StringPool.BLANK;
    private ProvisioningTargets provisioningTarget = null;
    private String operation = StringPool.BLANK;


    /**
     * 
     * @param configurationString
     * @throws AlepoCustomException
     */
    public FFMRestCallFacade(String configurationString) throws AlepoCustomException
    {
        try
        {
            JSONObject obj = JSONFactoryUtil.createJSONObject(configurationString);
            jsonParameters = obj.getString("jsonParameters");
            String authType = GetterUtil.getString(obj.getString("authType"), "auth2");
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(obj.getString("externalSystem"));
            alepoRest = AlepoRestClientFactory.getInstance().getClient(provisioningTarget.getWebServiceEndPointUser(),
                    provisioningTarget.getWebServiceEndPointPassword(), provisioningTarget.getProvisioningTargetName(),
                    GetterUtil.getString(authType, "auth2"));
        }
        catch (JSONException | NoSuchProvisioningTargetsException | SystemException ex)
        {
            throw new AlepoCustomException("createInstance", BasicErrorCodes.KEY_PRINTMESSAGE, ex);
        }
    }


    /**
     * Calls FFM JOB which is available in context.
     * 
     * @param ctx
     * @return
     * @throws AlepoCustomException
     */
    public DelegateResponse processRequest(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        operation = ctx.getOperationCode();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        JSONObject jsonObject = getJSONObject(ctx, jsonParameters);
        logger_.info("Json Created:" + jsonObject.toString());
        RestResponse restResponse = alepoRest.postFFM(provisioningTarget.getWebServiceEndPoint(), jsonObject);
        int statusCode = restResponse.getStatusCode();
        String statusMessage = StringPool.BLANK;
        logger_.info("statusCode in: " + statusCode);
        if (statusCode == 200 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
            logger_.debug("Operation successful : " + statusMessage);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        }
        else if (statusCode == 400)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, statusMessage);
        }
        else if (statusCode == 401)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_AUTHENTICATION_FAILURE, statusMessage);
        }
        else if (statusCode == 404)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION, statusMessage);
        }
        else
        {
            logger_.error("Failed  StatusCode : " + statusCode);
            response.setStatusKey(operation, BasicErrorCodes.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST, statusMessage);
        }
        return response;
    }


    /**
     * Returns the JSON Object.This method generates a JSON object from context key key
     * value. pipeline has a configuration key jsonParameters , semicolon separated values
     * of this key are the part of JSON object.
     *
     * @param Delegate Context
     * @throws SystemException
     */
    private JSONObject getJSONObject(DelegateContext ctx, String jsonParameters)
    {
        JSONObject jo = JSONFactoryUtil.createJSONObject();
        for (String jsonParameter : jsonParameters.split(";"))
        {
            if (jsonParameter.equalsIgnoreCase("transactionId") && !ctx.containsKey(jsonParameter))
            {
                ctx.setValue(jsonParameter, UIHelper.getNonNullStringValue(MDC.get("RequestId")));
            }
            if (ctx.containsKey(jsonParameter))
            {
                try
                {
                    if (String.valueOf(ctx.getValue(jsonParameter)).startsWith("[") && String.valueOf(ctx.getValue(jsonParameter)).endsWith("]"))
                    {
                        JSONArray jA = JSONFactoryUtil.createJSONArray(String.valueOf(ctx.getValue(jsonParameter)));
                        jo.put(jsonParameter, jA);
                    }
                    else
                    {
                        jo.put(jsonParameter, ctx.getValue(jsonParameter));
                    }
                }
                catch (JSONException e)
                {
                    e.printStackTrace();
                }
            }
        }
        return jo;
    }
}