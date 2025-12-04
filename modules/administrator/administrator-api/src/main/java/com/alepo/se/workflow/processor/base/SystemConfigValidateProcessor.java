package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The SystemConfigValidateProcessor class extends the functionality of
 * RequestProcessorAbstract. It specializes in handling validation and processing of
 * system configuration requests. This class is designed to validate configuration
 * parameters against a set of predefined rules and ensure the integrity and consistency
 * of system configurations.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SystemConfigValidateProcessor extends RequestProcessorAbstract
{

    private String groupName;
    private String parameter;
    private String validationType = "fromValue";


    /**
     * Constructs a new SystemConfigValidateProcessor with the specified configuration
     * parameter. This constructor initializes the processor with the necessary
     * configuration to perform subsequent validations and processing. It may throw an
     * AlepoCustomException if the configuration parameter is invalid or if there is an
     * issue with initialization.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws AlepoCustomException If the configuration parameter is invalid or
     *             initialization fails.
     *
     * @AIGeneratedComment.
     */
    public SystemConfigValidateProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        JSONObject obj;
        try
        {
            obj = JSONFactoryUtil.createJSONObject(configurationParam);
            this.groupName = obj.getString("groupName");
            this.parameter = obj.getString("parameter");
            if (obj.has("validationType") && obj.getString("validationType").equalsIgnoreCase("fromKey"))
            {
                validationType = "fromKey";
            }
            if (StringUtils.isEmpty(groupName) || StringUtils.isEmpty(parameter))
            {
                throw new AlepoCustomException(AdminErrorCodes.KEY_INVALID_VALUE, "", "groupname/ parameter");
            }
        }
        catch (JSONException jsonException)
        {
            throw new AlepoCustomException(AdminErrorCodes.KEY_PRINTMESSAGE, jsonException.getMessage(), jsonException);
        }
    }


    /**
     * Processes the incoming request based on the delegate context provided. This method
     * acts as the main entry point for handling requests and orchestrating the validation
     * and processing flow. It returns a DelegateResponse object representing the outcome
     * of the request processing.
     *
     * @param ctx The delegate context containing information for processing the request.
     * @return DelegateResponse The response object encapsulating the result of the
     *         request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            if (validationType.equals("fromValue"))
            {
                validateFromValues(ctx);
            }
            else
            {
                validateFromKeys(ctx);
            }
            delegateResponse.setStatusKey(operation, AdminErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException alepoException)
        {
            logger_.error(alepoException);
            logger_.debug(alepoException.getMessage());
            delegateResponse.setStatus(alepoException);
        }
        return delegateResponse;
    }


    /**
     * Validates the keys present in the delegate context. This method checks if all the
     * necessary keys for processing are available in the context. It throws an
     * AlepoCustomException if any of the keys are missing or if there is a mismatch in
     * the expected keys.
     *
     * @param ctx The delegate context containing the keys to validate.
     * @throws AlepoCustomException If the required keys are missing or do not match the
     *             expected set.
     *
     * @AIGeneratedComment.
     */
    private void validateFromKeys(DelegateContext ctx) throws AlepoCustomException
    {
        if (ctx.containsKey(parameter))
        {
            String value = ctx.getStringValue(parameter);
            if (StringUtils.isEmpty(ConfUtil.getInstance().getKeyValue(groupName, value, "")))
            {
                logger_.info("Parameter value [ " + value + " ] not match with config value of key : " + parameter);
                throw new AlepoCustomException(operation, AdminErrorCodes.KEY_INVALID_DATA_RECEIVED, parameter, ctx.getValue(parameter).toString());
            }
        }
        else
        {
            logger_.info("Config Key not found in group : " + parameter);
            throw new AlepoCustomException(operation, AdminErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, parameter);
        }
    }


    /**
     * Validates the values obtained from the delegate context. This method ensures that
     * all required values needed for processing are present and conform to expected
     * formats or constraints. It throws an AlepoCustomException if any of the values are
     * invalid or missing.
     *
     * @param ctx The delegate context containing the values to validate.
     * @throws AlepoCustomException If validation fails due to missing or invalid values.
     *
     * @AIGeneratedComment.
     */
    private void validateFromValues(DelegateContext ctx) throws AlepoCustomException
    {
        if (ctx.containsKey(parameter))
        {
            String value = ctx.getStringValue(parameter);
            if (StringUtils.isEmpty(ConfUtil.getInstance().getKeyFromValue(groupName, value, "")))
            {
                logger_.info("Parameter value [ " + value + " ] not match with config value of key : " + parameter);
                throw new AlepoCustomException(operation, AdminErrorCodes.KEY_INVALID_DATA_RECEIVED, parameter, ctx.getValue(parameter).toString());
            }
        }
        else
        {
            logger_.info("Config Key not found in group : " + parameter);
            throw new AlepoCustomException(operation, AdminErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, parameter);
        }
    }
}
