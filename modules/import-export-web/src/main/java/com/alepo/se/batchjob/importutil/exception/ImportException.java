/*
 * Alepo Copyright
 */
package com.alepo.se.batchjob.importutil.exception;

// TODO: Auto-generated Javadoc
/**
 * The class ImportException prints an error message about the exception thrown by the methods.
 */
public class ImportException extends Exception
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new import exception.
     */
    public ImportException()
    {
        super();
    }


    /**
     * Instantiates a new import exception.
     *
     * @param message the message
     * @param cause the cause
     */
    public ImportException(String message, Throwable cause)
    {
        super(message, cause);
    }


    /**
     * Instantiates a new import exception.
     *
     * @param message the message
     */
    public ImportException(String message)
    {
        super(message);
    }


    /**
     * Instantiates a new import exception.
     *
     * @param cause the cause
     */
    public ImportException(Throwable cause)
    {
        super(cause);
    }
}
