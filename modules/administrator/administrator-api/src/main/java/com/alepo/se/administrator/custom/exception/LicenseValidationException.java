/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.custom.exception;

import com.liferay.portal.kernel.exception.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class LicenseValidationException indicates license validation and throws license
 * validation exception messages.
 */
public class LicenseValidationException extends SystemException
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new license validation exception.
     */
    public LicenseValidationException()
    {
        super();
    }


    /**
     * Instantiates a new license validation exception with the message.
     *
     * @param msg the msg
     */
    public LicenseValidationException(String msg)
    {
        super(msg);
    }


    /**
     * Instantiates a new license validation exception with the cause and message.
     *
     * @param msg the msg
     * @param cause the cause
     */
    public LicenseValidationException(String msg, Throwable cause)
    {
        super(msg, cause);
    }


    /**
     * Instantiates a new license validation exception with the cause.
     *
     * @param cause the cause
     */
    public LicenseValidationException(Throwable cause)
    {
        super(cause);
    }
}
