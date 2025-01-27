package com.alepo.se.crm.provisioning.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.MDCHelper;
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


/**
 * Provides a facade for making RESTful calls to an external FFM system.
 *
 * This class abstracts the complexity of interfacing with the FFM system by providing a
 * simplified API for making REST calls and handling responses. It is designed to be used
 * by other components requiring communication with the FFM system without needing to know
 * the intricate details of the underlying RESTful service calls.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class FFMRestCallFacade
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private AlepoRESTClient alepoRest = null;
    private String jsonParameters = StringPool.BLANK;
    private ProvisioningTargets provisioningTarget = null;
    private String operation = StringPool.BLANK;


    /**
     * Initializes a new instance of the FFMRestCallFacade with the given configuration.
     * This constructor takes a configuration string which typically contains information
     * necessary for setting up the facade, such as service endpoints and credentials. It
     * may throw an exception if the configuration string is invalid or if there are
     * issues initializing the facade with the provided configuration.
     *
     * @param configurationString The configuration string used to set up the facade.
     * @throws AlepoCustomException If the configuration string is invalid or there are
     *             initialization issues.
     *
     * @AIGeneratedComment.
     */
    public FFMRestCallFacade(String configurationString) throws AlepoCustomException
    {
        try
        {
            JSONObject obj = JSONFactoryUtil.createJSONObject(configurationString);
            jsonParameters = obj.getString("jsonParameters");
            String authType = GetterUtil.getString(obj.getString("authType"), "auth2");
            provisioningTarget = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(obj.getString("externalSystem"));
            alepoRest = ProvisioningHelper.getProvisioningRestClient(provisioningTarget);
        }
        catch (JSONException | NoSuchProvisioningTargetsException | SystemException ex)
        {
            throw new AlepoCustomException("createInstance", BasicErrorCodes.KEY_PRINTMESSAGE, ex);
        }
    }


    /**
     * Processes the incoming request within the delegate's context and returns a
     * response. This method is the entry point for handling requests by the delegate,
     * encapsulating the core business logic for request processing and error handling. It
     * throws a custom exception if the processing fails due to system or business logic
     * issues.
     *
     * @param ctx The delegate context containing all necessary information for request
     *            processing.
     * @return The response object encapsulating the result of the request processing.
     * @throws AlepoCustomException If there is any issue in processing the request.
     *
     * @AIGeneratedComment.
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
     * Parses a JSON string into a JSONObject within the context of the current delegate
     * execution. This method is intended to be used internally for handling JSON
     * parameter strings that are passed to the delegate, ensuring that they are properly
     * converted into a JSONObject for further processing.
     *
     * @param ctx The delegate execution context, providing access to the current state.
     * @param jsonParameters The JSON string that needs to be parsed into a JSONObject.
     * @return A JSONObject representing the parsed JSON parameters.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getJSONObject(DelegateContext ctx, String jsonParameters)
    {
        JSONObject jo = JSONFactoryUtil.createJSONObject();
        for (String jsonParameter : jsonParameters.split(";"))
        {
            if (jsonParameter.equalsIgnoreCase("transactionId") && !ctx.containsKey(jsonParameter))
            {
                ctx.setValue(jsonParameter, UIHelper.getNonNullStringValue(MDCHelper.get("RequestId")));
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
                    logger_.warn("Error occurred: " + e.getMessage());
                }
            }
        }
        return jo;
    }
}