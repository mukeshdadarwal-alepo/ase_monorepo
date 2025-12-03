package com.alepo.se.notification.exception.custom;

/**
 * Custom exception class for handling errors during the generation of a digest. It
 * provides constructors to create exception instances with error messages and underlying
 * causes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DigestGenerationException extends Exception
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new DigestGenerationException with the specified detail message and
     * cause.
     *
     * @param message the detail message (which is saved for later retrieval by the
     *            getMessage() method).
     * @param ex the cause (which is saved for later retrieval by the getCause() method).
     *
     * @AIGeneratedComment.
     */
    public DigestGenerationException(String message, Throwable ex)
    {
        super(message, ex);
    }
}
