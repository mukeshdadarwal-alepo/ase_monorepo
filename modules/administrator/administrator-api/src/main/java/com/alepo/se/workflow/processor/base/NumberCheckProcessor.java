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


    /**
     * Processes the request.
     * 
     * @param ctx the delegate context containing request data
     * @return the processed delegate response
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        String[] params = getConfigurationParamName().split(",");
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        String inputKey = StringPool.BLANK;
        try
        {
            for (String param : params)
            {
                inputKey = extractInputKey(param);
                response = checkNumber(inputKey, ctx, response);
                if (!response.getStatusKey().equals(BasicErrorCodes.KEY_SUCCESS))
                {
                    return response;
                }
                if (param.contains(":"))
                {
                    response = checkNumberType(param, ctx, response);
                }
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error with key " + inputKey + ": " + e.getMessage());
            response.setStatusKey(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getStringValue(inputKey), inputKey);
        }
        return response;
    }


    /**
     * Extracts the key from the parameter string.
     * 
     * @param param the parameter string
     * @return the extracted key
     */
    private String extractInputKey(String param)
    {
        if (param.contains(":"))
        {
            return param.split(":")[0];
        }
        return param;
    }


    /**
     * Checks the number.
     * 
     * @param numberKey the number key
     * @param ctx the ctx
     * @param response the response
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    private DelegateResponse checkNumber(String numberKey, DelegateContext ctx, DelegateResponse response) throws AlepoCustomException
    {
        if (ctx.getValue(numberKey) != null && ctx.containsKey(numberKey))
        {
            if (!StringUtils.isEmpty(String.valueOf(ctx.getValue(numberKey))))
            {
                try
                {
                    double num = Double.parseDouble(String.valueOf(ctx.getValue(numberKey)));
                    BigDecimal number = BigDecimal.valueOf(num);
                    logger_.debug("Value is:" + number);
                }
                catch (NumberFormatException nfe)
                {
                    throw new AlepoCustomException(operation, BasicErrorCodes.KEY_INVALID_VALUE, ctx.getValue(numberKey).toString(), numberKey);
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