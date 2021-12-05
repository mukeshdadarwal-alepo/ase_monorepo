/*
 * Alepo Copyright
 */
// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: NotificationServiceException.java
package com.alepo.se.notification.exception.custom;

// TODO: Auto-generated Javadoc
/**
 * The class NotificationServiceException instantiates a new notification service exception and populates the notification service exception message.
 */
public class NotificationServiceException extends Exception
{

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;


    /**
     * Instantiates a new notification service exception.
     * 
     * @param message the message
     * @param obj the obj
     */
    public NotificationServiceException(String message, Throwable obj)
    {
        super(message, obj);
    }
}