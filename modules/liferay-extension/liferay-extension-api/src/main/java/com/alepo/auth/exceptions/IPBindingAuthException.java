package com.alepo.auth.exceptions;

import com.liferay.portal.kernel.security.auth.AuthException;


/**
 * The IPBindingAuthException class represents a specific type of authentication exception
 * that occurs when IP address binding constraints are violated during the authentication
 * process.
 *
 * This exception is thrown to indicate that an authentication attempt has been made from
 * an IP address that is not allowed for the given user or session. It extends the
 * AuthException class to provide more context-specific information that can be used for
 * debugging or user feedback.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class IPBindingAuthException extends AuthException
{

    private static final long serialVersionUID = -1945947703307295118L;
}
