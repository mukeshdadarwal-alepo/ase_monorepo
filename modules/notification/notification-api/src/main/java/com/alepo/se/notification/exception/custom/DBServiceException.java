/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: DBServiceException.java
package com.alepo.se.notification.exception.custom;

/**
 * The class DBServiceException populates the exception message while instantiating a DB
 * service operation.
 */
public class DBServiceException extends Exception
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new DB service exception.
     *
     * @param message the message
     * @param e the e
     */
    public DBServiceException(String message, Throwable e)
    {
        super(message, e);
    }
}