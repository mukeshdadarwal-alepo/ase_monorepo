package com.alepo.se.crm.provisioning.web;

/**
 * The BuildException class represents an exception that is thrown when a problem occurs
 * during the build process. It is a custom exception class that extends the standard
 * Exception class, providing more context specific to build errors.
 *
 * This class serves as a general-purpose exception type for signaling problems
 * encountered while performing build operations, allowing for a more granular exception
 * handling strategy in build systems.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BuildException extends Exception
{

    private static final long serialVersionUID = 1L;


    /**
     * Constructs a new BuildException with the specified detail message. The detail
     * message is a String that describes this particular exception, which is typically a
     * human-readable explanation of the error that occurred during a build process.
     *
     * @param message the detail message that explains the reason for the exception
     *
     * @AIGeneratedComment.
     */
    public BuildException(String message)
    {
        super(message);
    }
}
