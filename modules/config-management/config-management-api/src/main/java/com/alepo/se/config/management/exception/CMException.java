/*
 * Alepo Copyright
 */
package com.alepo.se.config.management.exception;

/**
 * The class CMException represents exception thrown by the CM exception method.
 */
public class CMException extends Exception
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new CM exception.
     *
     * @param th the th
     */
    public CMException(Throwable th)
    {
        super(th);
    }


    /**
     * Instantiates a new CM exception.
     *
     * @param msg the msg
     * @param th the th
     */
    public CMException(String msg, Throwable th)
    {
        super(msg, th);
    }
}
