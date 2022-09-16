/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerProcessException.java
package com.alepo.se.notification.exception.custom;

/**
 * The class TriggerProcessException populates the trigger process exception message.
 */
public class TriggerProcessException extends Exception
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new trigger process exception.
     *
     * @param message the message
     * @param ex the ex
     */
    public TriggerProcessException(String message, Throwable ex)
    {
        super(message, ex);
    }


    /**
     * Instantiates a new trigger process exception.
     *
     * @param message the message
     */
    public TriggerProcessException(String message)
    {
        super(message);
    }
}