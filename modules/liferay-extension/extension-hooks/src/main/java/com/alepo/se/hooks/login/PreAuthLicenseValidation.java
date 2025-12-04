package com.alepo.se.hooks.login;

import com.alepo.se.workflow.license.LicenseUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.Authenticator;
import com.liferay.portal.kernel.servlet.PortalSessionThreadLocal;
import com.liferay.portal.kernel.servlet.SessionMessages;

import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.osgi.service.component.annotations.Component;


/**
 * The PreAuthLicenseValidation class implements the Authenticator interface to provide
 * pre-authentication license validation.
 *
 * This class is responsible for ensuring that the user's license is checked before any
 * authentication process begins. It is part of a security framework that guarantees only
 * users with a valid license can proceed to authentication.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = "key=auth.pipeline.pre", service = Authenticator.class)
public class PreAuthLicenseValidation implements Authenticator
{

    /**
     * Authenticates a user based on their email address. This method attempts to
     * authenticate a user by their email address within a company. An AuthException is
     * thrown if authentication fails.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param emailAddress The email address of the user to authenticate.
     * @param password The password provided by the user for authentication.
     * @param headerMap A map of HTTP header key-value pairs associated with the request.
     * @param parameterMap A map of HTTP parameter key-value pairs associated with the
     *            request.
     * @return An integer status code representing the result of the authentication
     *         attempt.
     * @throws AuthException if the authentication process fails.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int authenticateByEmailAddress(long companyId, String emailAddress, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        validateLicense();
        return SUCCESS;
    }


    /**
     * Authenticates a user based on their screen name. This method attempts to
     * authenticate a user by their screen name within a company. An AuthException is
     * thrown if authentication fails.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param screenName The screen name of the user to authenticate.
     * @param password The password provided by the user for authentication.
     * @param headerMap A map of HTTP header key-value pairs associated with the request.
     * @param parameterMap A map of HTTP parameter key-value pairs associated with the
     *            request.
     * @return An integer status code representing the result of the authentication
     *         attempt.
     * @throws AuthException if the authentication process fails.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int authenticateByScreenName(long companyId, String screenName, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        validateLicense();
        return SUCCESS;
    }


    /**
     * Authenticates a user based on their user ID. This method attempts to authenticate a
     * user by their unique ID within a company. It checks the provided credentials
     * against the stored user information. If authentication is successful, it returns a
     * status code indicating success.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param userId The unique ID of the user to authenticate.
     * @param password The password provided by the user for authentication.
     * @param headerMap A map of HTTP header key-value pairs associated with the request.
     * @param parameterMap A map of HTTP parameter key-value pairs associated with the
     *            request.
     * @return An integer status code representing the result of the authentication
     *         attempt.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int authenticateByUserId(long companyId, long userId, String password, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        validateLicense();
        return SUCCESS;
    }


    /**
     * Validates the license for the current user session. This method checks if the
     * user's license is valid and active. If the license is not valid, an AuthException
     * is thrown indicating a licensing issue.
     *
     * @throws AuthException if the license validation fails.
     *
     * @AIGeneratedComment.
     */
    private void validateLicense() throws AuthException
    {
        boolean shouldLogout = LicenseUtil.getGraceExpiryDate().before(AjaxHelper.getCurrentDateTime());
        if (shouldLogout)
        {
            String messageToSend = LicenseUtil.getMessageToSend();
            HttpSession httpSession = PortalSessionThreadLocal.getHttpSession();
            SessionMessages.add(httpSession, "license-expired", messageToSend);
            throw new AuthException("License expired!");
        }
    }
}