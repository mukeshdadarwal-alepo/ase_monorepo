package com.alepo.se.batchjob.importutil.exception;

/**
 * Represents an exception that is thrown when an error occurs during the import process.
 * It extends the standard Exception class and can be used to provide detailed information
 * about issues encountered while importing data.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class ImportException extends Exception
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new ImportException with no detail message. This constructor is used
     * to create a new exception instance without an error message.
     *
     * @AIGeneratedComment.
     */
    public ImportException()
    {
        super();
    }


    /**
     * Constructs a new ImportException with the specified detail message and cause. Note
     * that the detail message associated with cause is not automatically incorporated
     * into this exception's detail message.
     *
     * @param message The detail message which provides more information about the reason
     *            for the exception.
     * @param cause The cause of the exception.
     *
     * @AIGeneratedComment.
     */
    public ImportException(String message, Throwable cause)
    {
        super(message, cause);
    }


    /**
     * Constructs a new ImportException with the specified detail message. The detail
     * message is saved for later retrieval by the getMessage() method.
     *
     * @param message The detail message which provides more information about the reason
     *            for the exception.
     *
     * @AIGeneratedComment.
     */
    public ImportException(String message)
    {
        super(message);
    }


    /**
     * Constructs a new ImportException with the specified cause. This constructor is
     * useful for exceptions that are little more than wrappers for other throwables.
     *
     * @param cause The cause of the exception.
     *
     * @AIGeneratedComment.
     */
    public ImportException(Throwable cause)
    {
        super(cause);
    }
}
