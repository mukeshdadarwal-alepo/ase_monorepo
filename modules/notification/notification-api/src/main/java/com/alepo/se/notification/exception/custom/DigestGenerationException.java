/*
 * Alepo Copyright
 */
package com.alepo.se.notification.exception.custom;

/**
 * The class DigestGenerationException populates the digest generation exception message.
 */
public class DigestGenerationException extends Exception
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new digest generation exception.
     *
     * @param message the message
     * @param ex the ex
     */
    public DigestGenerationException(String message, Throwable ex)
    {
        super(message, ex);
    }
}
