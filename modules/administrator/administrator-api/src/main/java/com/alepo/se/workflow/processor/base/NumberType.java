package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE;
import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateResponse;


/**
 * The NumberType enum defines a set of constants representing different types of
 * numerical categories.
 *
 * It is used throughout the system to categorize and manage numbers based on their
 * characteristics, such as being a prime number, an even number, a perfect square, etc.
 * This enumeration simplifies the process of checking the number type and ensures
 * consistency across the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public enum NumberType {

    POSITIVE {

        @Override
        public DelegateResponse validateNumber(String ctxParamType, String number, DelegateResponse response) throws AlepoCustomException
        {
            if (number.startsWith("-"))
            {
                response.setStatusKey("", KEY_INVALID_PARAMETER_VALUE, number, ctxParamType);
            }
            else
            {
                response.setStatusKey("", KEY_SUCCESS);
            }
            return response;
        }
    },
    NEGATIVE {

        @Override
        public DelegateResponse validateNumber(String ctxParamType, String number, DelegateResponse response) throws AlepoCustomException
        {
            if (number.startsWith("-"))
            {
                response.setStatusKey("", KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey("", KEY_INVALID_PARAMETER_VALUE, number, ctxParamType);
            }
            return response;
        }
    },
    TWODECIMAL {

        @Override
        public DelegateResponse validateNumber(String ctxParamType, String number, DelegateResponse response) throws AlepoCustomException
        {
            String pattern = "\\d+\\.\\d{2}$";
            if (number.matches(pattern))
            {
                response.setStatusKey("", KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey("", KEY_INVALID_PARAMETER_VALUE, number, ctxParamType);
            }
            return response;
        }
    },
    POSITIVEINTEGER {

        @Override
        public DelegateResponse validateNumber(String ctxParamType, String number, DelegateResponse response) throws AlepoCustomException
        {
            String pattern = "^\\d+$";
            if (number.matches(pattern))
            {
                response.setStatusKey("", KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey("", KEY_INVALID_PARAMETER_VALUE, number, ctxParamType);
            }
            return response;
        }
    },
    POSITIVE_NONZERO {

        @Override
        public DelegateResponse validateNumber(String ctxParamType, String number, DelegateResponse response) throws AlepoCustomException
        {
            try
            {
                double value = Double.parseDouble(number);
                if (value > 0)
                {
                    response.setStatusKey("", KEY_SUCCESS);
                }
                else
                {
                    response.setStatusKey("", KEY_INVALID_PARAMETER_VALUE, number, ctxParamType);
                }
            }
            catch (NumberFormatException e)
            {
                response.setStatusKey("", KEY_INVALID_PARAMETER_VALUE, number, ctxParamType);
            }
            return response;
        }
    };

    public abstract DelegateResponse validateNumber(String ctxParamType, String number, DelegateResponse response) throws AlepoCustomException;
}