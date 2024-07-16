// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: TriggerProcessException.java
package com.alepo.se.notification.exception.custom;

/**
 * Custom exception class for handling exceptions specific to the trigger process. This
 * class extends the standard Exception class and can be used to throw
 * application-specific exceptions during trigger processing operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class TriggerProcessException extends Exception
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new TriggerProcessException with the specified detail message and
     * cause.
     * 
     * Note that the detail message associated with cause is not automatically
     * incorporated in this exception's detail message.
     *
     * @param message the detail message (which is saved for later retrieval by the
     *            Throwable.getMessage() method).
     * @param ex the cause (which is saved for later retrieval by the Throwable.getCause()
     *            method).
     *
     * @AIGeneratedComment.
     */
    public TriggerProcessException(String message, Throwable ex)
    {
        super(message, ex);
    }


    /**
     * Constructs a new TriggerProcessException with the specified detail message. The
     * detail message is saved for later retrieval by the Throwable.getMessage() method.
     *
     * @param message the detail message. The detail message is saved for later retrieval
     *            by the Throwable.getMessage() method.
     *
     * @AIGeneratedComment.
     */
    public TriggerProcessException(String message)
    {
        super(message);
    }
}