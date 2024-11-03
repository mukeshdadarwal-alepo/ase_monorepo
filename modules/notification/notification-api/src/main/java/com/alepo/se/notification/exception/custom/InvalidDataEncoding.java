package com.alepo.se.notification.exception.custom;

/**
 * The InvalidDataEncoding class represents an exception that is thrown when an attempt to
 * process data with an invalid or unsupported encoding is detected.
 *
 * This class serves as a specific type of exception that can be used to indicate
 * encoding-related issues in data processing operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InvalidDataEncoding extends Exception
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructor for InvalidDataEncoding exception without detail message.
     *
     * @AIGeneratedComment.
     */
    public InvalidDataEncoding()
    {
        super("Invalid SMS Encoding set, please configure properly!");
    }
}
