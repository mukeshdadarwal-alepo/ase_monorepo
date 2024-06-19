package com.alepo.auth.exceptions;

import com.liferay.portal.kernel.security.auth.AuthException;


/**
 * The OTPNotPresentException class is a custom exception that indicates a failure to
 * provide a required One-Time Password (OTP) during the authentication process.
 *
 * This exception is thrown when an expected OTP is not submitted by the user or client,
 * suggesting a potential breach or incomplete authentication attempt. It extends the
 * AuthException class, which provides a common framework for handling
 * authentication-related exceptions in the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class OTPNotPresentException extends AuthException
{

    private static final long serialVersionUID = -7889814679606298590L;
}
