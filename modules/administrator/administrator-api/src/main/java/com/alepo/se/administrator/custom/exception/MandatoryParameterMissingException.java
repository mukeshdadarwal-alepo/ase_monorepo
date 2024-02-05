/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.custom.exception;

import com.alepo.se.utils.constants.BasicErrorCodes;


// TODO: Auto-generated Javadoc
/**
 * The class MandatoryParameterMissingException instantiate a new mandatory parameter
 * missing exception.
 */
@SuppressWarnings("serial")
public class MandatoryParameterMissingException extends AlepoCustomException
{

    /**
     * Instantiates a new mandatory parameter missing exception.
     */
    public MandatoryParameterMissingException()
    {
        super(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING);
    }
}
