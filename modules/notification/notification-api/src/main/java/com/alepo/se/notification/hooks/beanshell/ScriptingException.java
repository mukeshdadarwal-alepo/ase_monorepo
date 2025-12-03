// Home Page: http://members.fortunecity.com/neshkov/dj.html
// http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3)
// Source File Name: ScriptingException.java
package com.alepo.se.notification.hooks.beanshell;

/**
 * Represents an exception that is thrown when a scripting error occurs.
 *
 * This class serves as a specialized exception for error handling related to scripting
 * operations, such as script compilation or execution issues.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ScriptingException extends Exception
{

    /**
     * Constructs a new ScriptingException with the specified detail message and cause.
     *
     * @param message The detail message which is saved for later retrieval by the
     *            Throwable.getMessage() method.
     * @param e The cause of the exception which is saved for later retrieval by the
     *            Throwable.getCause() method.
     *
     * @AIGeneratedComment.
     */
    public ScriptingException(String message, Exception e)
    {
        super(message, e);
    }
}