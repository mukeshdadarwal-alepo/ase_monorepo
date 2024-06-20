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
 * The NumberCheckProcessor class, responsible for processing requests related to number
 * checking and validation.
 *
 * This class extends the RequestProcessorAbstract and provides specific implementations
 * for number-related operations such as checking number validity, type, and other custom
 * validations as required. It is designed to be used in scenarios where numbers need to
 * be validated against certain business rules or criteria.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class NumberCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new NumberCheckProcessor with the specified configuration parameter.
     * The configuration parameter is used to initialize the processor with necessary
     * settings.
     *
     * @param configurationParam the configuration parameter for initializing the
     *            processor
     * @throws Exception if there is an issue with processor initialization
     *
     * @AIGeneratedComment.
     */
    public NumberCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request based on the delegate context provided. This is the
     * main entry point for the NumberCheckProcessor where it determines the flow of
     * number checking and validation logic.
     *
     * @param ctx the delegate context representing the current state and data of the
     *            request
     * @return the delegate response after processing the request
     *
     * @AIGeneratedComment.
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
     * Extracts the input key from the provided parameter. This method is used to parse
     * and retrieve the key that will be used for further processing within the context.
     *
     * @param param the parameter containing the key to be extracted
     * @return the extracted key from the parameter
     *
     * @AIGeneratedComment.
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
     * Checks the validity of the number associated with the provided key within the
     * delegate context. Updates the response based on the validity of the number. If the
     * number is invalid, an exception is thrown.
     *
     * @param numberKey the key used to retrieve the number from the context
     * @param ctx the delegate context for current operation
     * @param response the delegate response to be updated based on the number's validity
     * @return the updated delegate response after the number check
     * @throws AlepoCustomException if the number validation fails
     *
     * @AIGeneratedComment.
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
     * Validates the type of the number based on the given parameter. It uses the context
     * to fetch necessary information and updates the response accordingly. If the number
     * type does not meet the expected criteria, it throws an exception.
     *
     * @param parameter the parameter that dictates the type of number to check
     * @param ctx the delegate context for current operation
     * @param response the initial delegate response to be updated based on the check
     * @return the updated delegate response after performing the number type check
     * @throws AlepoCustomException if the number type validation fails
     *
     * @AIGeneratedComment.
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