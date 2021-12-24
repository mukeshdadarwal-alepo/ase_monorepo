package com.alepo.se.notification.exception.custom;

public class InvalidDataEncoding extends Exception
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;


    public InvalidDataEncoding()
    {
        super("Invalid SMS Encoding set, please configure properly!");
    }
}
