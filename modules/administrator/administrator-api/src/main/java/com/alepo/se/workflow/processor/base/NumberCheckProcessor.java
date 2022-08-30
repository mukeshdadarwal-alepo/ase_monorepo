/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;

import java.math.BigDecimal;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class NumberCheckProcessor verifies whether the input request contains number.
 */
@Component(service = RequestProcessorAbstract.class)
public class NumberCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new number check processor.
     * 
     * @param configurationParam the configuration param
     * @throws Exception the exception
     */
    public NumberCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.
     * alepo .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        String value = getConfigurationParamName();
        String[] param = value.split(",");
        DelegateResponse response = getNewResponseObject();
        String inputkey = StringPool.BLANK;
        try
        {
            for (String key : param)
            {
                inputkey = key;
                if (key.contains(":"))
                {
                    String key_ = key.split(":")[0];
                    response = checkNumber(key_, ctx, response);
                    if (response.getStatusCode() == 100104105)
                    {
                        return response;
                    }
                    response = checkNumberType(key, ctx, response);
                }
                else
                {
                    response = checkNumber(key, ctx, response);
                    if (response.getStatusCode() == 100104105)
                    {
                        return response;
                    }
                }
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue(inputkey).toString(), inputkey);
        }
        return response;
    }


    /**
     * Checks the number.
     * 
     * @param key_ the key_
     * @param ctx the ctx
     * @param response the response
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    private DelegateResponse checkNumber(String key_, DelegateContext ctx, DelegateResponse response) throws AlepoCustomException
    {
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        if (ctx.getValue(key_) != null && ctx.containsKey(key_))
        {
            if (StringUtils.isEmpty(String.valueOf(ctx.getValue(key_))))
            {
                response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, "empty value", key_);
            }
            else
            {
                try
                {
                    double num = Double.parseDouble(String.valueOf(ctx.getValue(key_)));
                    BigDecimal number = BigDecimal.valueOf(num);
                    logger_.debug("Value is:" + number);
                }
                catch (NumberFormatException nfe)
                {
                    /// response.setStatusKey(operation,
                    /// BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue(key_).toString(),
                    /// key_);
                    throw new AlepoCustomException(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue(key_).toString(), key_);
                }
            }
        }
        return response;
    }


    /**
     * Checks the number type.
     * 
     * @param parameter the parameter
     * @param ctx the ctx
     * @param response the response
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    private DelegateResponse checkNumberType(String parameter, DelegateContext ctx, DelegateResponse response) throws AlepoCustomException
    {
        DelegateResponse numberCheckResponse = response;
        String[] param = parameter.split(":");
        String ctxParamType = param[0];
        String numberType = param[1];
        String number = null;
        if (null != ctx.getValue(ctxParamType) && StringUtils.isNotEmpty(numberType))
        {
            NumberType enumNumberType = NumberType.valueOf(numberType.toUpperCase());
            if (StringUtils.isNotBlank(ctxParamType))
            {
                number = String.valueOf(ctx.getValue(ctxParamType));
                numberCheckResponse = enumNumberType.validateNumber(ctxParamType, number, response);
            }
            else
            {
                numberCheckResponse.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue(ctxParamType).toString(), ctxParamType);
            }
        }
        return numberCheckResponse;
    }
}
