package com.alepo.auth.exceptions;

import com.liferay.portal.kernel.security.auth.AuthException;


/**
 * The ConcurrentLoginException class represents an authentication error where a
 * concurrent login attempt has been made. This exception is thrown when a user tries to
 * log in to an account that is already active on another device or session.
 *
 * This class extends the AuthException class, which is a custom exception class for
 * handling authentication-related exceptions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ConcurrentLoginException extends AuthException
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new ConcurrentLoginException with no detail message. A detail message
     * is a String that describes this particular exception.
     *
     * @AIGeneratedComment.
     */
    public ConcurrentLoginException()
    {
        super();
    }


    /**
     * Constructs a new ConcurrentLoginException with the specified detail message. The
     * detail message is saved for later retrieval by the Throwable.getMessage() method.
     *
     * @param msg the detail message.
     *
     * @AIGeneratedComment.
     */
    public ConcurrentLoginException(String msg)
    {
        super(msg);
    }


    /**
     * Constructs a new ConcurrentLoginException with the specified detail message and
     * cause.
     * 
     * Note that the detail message associated with cause is not automatically
     * incorporated into this exception's detail message.
     *
     * @param msg the detail message which is saved for later retrieval by the
     *            Throwable.getMessage() method.
     * @param cause the cause (which is saved for later retrieval by the
     *            Throwable.getCause() method).
     *
     * @AIGeneratedComment.
     */
    public ConcurrentLoginException(String msg, Throwable cause)
    {
        super(msg, cause);
    }


    /**
     * Constructs a new ConcurrentLoginException with the specified cause. This
     * constructor is useful for exceptions that are little more than wrappers for other
     * throwables.
     *
     * @param cause the cause (which is saved for later retrieval by the
     *            Throwable.getCause() method).
     *
     * @AIGeneratedComment.
     */
    public ConcurrentLoginException(Throwable cause)
    {
        super(cause);
    }
}