/**
 * 
 */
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
 * The class SystemConfigValidateProcessor validates the system configuration parameters
 * and processes the input request.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class SystemConfigValidateProcessor extends RequestProcessorAbstract
{

    /** The entity class. */
    private String groupName;
    /** The generate primary key. */
    private String parameter;
    private String validationType = "fromValue";


    /**
     * Instantiates a new system config validate processor.
     * 
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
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


    /*
     * Processes the request.
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(
     * com.alepo .delegate.handler.DelegateContext)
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
