/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE;
import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateResponse;


/**
 * The Enum NumberType validates the number type.
 */
public enum NumberType {
    /** The positive. */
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
    /** The negative. */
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
    /** The twodecimal. */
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
    /** The Positive Integer. */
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
    };

    /**
     * Validates the number.
     * 
     * @param ctxParamType the ctx param type
     * @param number the number
     * @param response the response
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public abstract DelegateResponse validateNumber(String ctxParamType, String number, DelegateResponse response) throws AlepoCustomException;
}