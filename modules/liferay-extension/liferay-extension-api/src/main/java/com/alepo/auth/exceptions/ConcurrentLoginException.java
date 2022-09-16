/*
 * Alepo Copyright
 */
package com.alepo.auth.exceptions;

import com.liferay.portal.kernel.security.auth.AuthException;


/**
 * The class ConcurrentLoginException is used to authenticate the concurrent login attempt
 * made by a user.
 * 
 */
public class ConcurrentLoginException extends AuthException
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new concurrent login exception.
     */
    public ConcurrentLoginException()
    {
        super();
    }


    /**
     * Instantiates a new concurrent login exception.
     *
     * @param msg the msg
     */
    public ConcurrentLoginException(String msg)
    {
        super(msg);
    }


    /**
     * Instantiates a new concurrent login exception.
     *
     * @param msg the msg
     * @param cause the cause
     */
    public ConcurrentLoginException(String msg, Throwable cause)
    {
        super(msg, cause);
    }


    /**
     * Instantiates a new concurrent login exception.
     *
     * @param cause the cause
     */
    public ConcurrentLoginException(Throwable cause)
    {
        super(cause);
    }
}