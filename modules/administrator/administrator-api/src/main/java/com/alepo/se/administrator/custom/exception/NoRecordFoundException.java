/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.custom.exception;

import com.alepo.se.utils.constants.BasicErrorCodes;


// TODO: Auto-generated Javadoc
/**
 * The class NoRecordFoundException instantiates a new no record found exception.
 */
@SuppressWarnings("serial")
public class NoRecordFoundException extends AlepoCustomException
{

    /**
     * Instantiates a new no record found exception.
     */
    public NoRecordFoundException()
    {
        super(BasicErrorCodes.KEY_RECORD_NOT_FOUND);
    }


    /**
     * Instantiates a new no record found exception.
     */
    public NoRecordFoundException(String operation)
    {
        super(operation, BasicErrorCodes.KEY_RECORD_NOT_FOUND);
    }
}
