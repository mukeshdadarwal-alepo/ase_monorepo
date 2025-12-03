// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: NotificationServiceException.java
package com.alepo.se.notification.exception.custom;

/**
 * Represents an exception specific to the notification service.
 *
 * This class is a custom exception type for handling errors that occur within the
 * notification service operations, such as sending or receiving notifications.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class NotificationServiceException extends Exception
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new NotificationServiceException with the specified detail message and
     * cause.
     *
     * @param message The detail message (which is saved for later retrieval by the
     *            getMessage() method).
     * @param obj The cause (which is saved for later retrieval by the getCause() method).
     *            (A null value is permitted, and indicates that the cause is nonexistent
     *            or unknown.)
     *
     * @AIGeneratedComment.
     */
    public NotificationServiceException(String message, Throwable obj)
    {
        super(message, obj);
    }
}