// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: DBServiceException.java
package com.alepo.se.notification.exception.custom;

/**
 * Represents an exception that is thrown when there is an issue with the database service
 * operations.
 *
 * This class serves as a custom exception type that encapsulates database service errors,
 * allowing for more fine-grained error handling where standard exception types are not
 * sufficient.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DBServiceException extends Exception
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new DBServiceException with the specified detail message and cause.
     *
     * @param message The detail message (which is saved for later retrieval by the
     *            getMessage() method).
     * @param e The cause (which is saved for later retrieval by the getCause() method).
     *
     * @AIGeneratedComment.
     */
    public DBServiceException(String message, Throwable e)
    {
        super(message, e);
    }
}