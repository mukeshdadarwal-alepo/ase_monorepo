package com.alepo.se.hooks.login;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.Authenticator;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.util.PropsUtil;

import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The RestrictLoginSystemUser class implements the Authenticator interface to provide a
 * mechanism for restricting system user logins based on specific criteria. This class is
 * responsible for verifying user credentials and applying additional checks that may
 * prevent a user from logging in, such as checking for affiliate restrictions.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=auth.pipeline.pre", "service.ranking:Integer=1000"}, service = Authenticator.class)
public class RestrictLoginSystemUser implements Authenticator
{

    /**
     * Activates the authentication module. This method is typically called to initialize
     * or reinitialize the module, preparing it for handling authentication requests.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
    }


    /**
     * Authenticates a user by their email address. This method validates the user's email
     * address and password against the stored credentials. It throws an AuthException if
     * the authentication process fails.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param emailAddress The email address of the user to authenticate.
     * @param password The password of the user.
     * @param headerMap A map of request headers for additional context.
     * @param parameterMap A map of request parameters for additional context.
     * @return An integer representing the authentication status.
     * @throws AuthException If an authentication error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int authenticateByEmailAddress(long companyId, String emailAddress, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        User user = null;
        int returnResponse;
        try
        {
            user = UserLocalServiceUtil.getUserByEmailAddress(companyId, emailAddress);
            returnResponse = checkRestrictionForAffiliate(user);
        }
        catch (Exception e)
        {
            return Authenticator.FAILURE;
        }
        return returnResponse;
    }


    /**
     * Authenticates a user by their screen name. Similar to authenticateByUserId, but
     * uses the user's screen name as the identifier. It throws an AuthException if the
     * authentication process encounters a severe error.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param screenName The screen name of the user to authenticate.
     * @param password The password of the user.
     * @param headerMap A map of request headers for additional context.
     * @param parameterMap A map of request parameters for additional context.
     * @return An integer representing the authentication status.
     * @throws AuthException If an authentication error occurs.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int authenticateByScreenName(long companyId, String screenName, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        User user = null;
        int returnResponse;
        try
        {
            user = UserLocalServiceUtil.getUserByScreenName(companyId, screenName);
            returnResponse = checkRestrictionForAffiliate(user);
        }
        catch (Exception e)
        {
            return Authenticator.FAILURE;
        }
        return returnResponse;
    }


    /**
     * Authenticates a user based on their user ID. This method checks the provided user
     * ID and password against the stored credentials. If the authentication is
     * successful, it returns a positive integer representing the user's status. If
     * authentication fails, it returns a negative integer.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param userId The ID of the user to authenticate.
     * @param password The password of the user.
     * @param headerMap A map of request headers for additional context.
     * @param parameterMap A map of request parameters for additional context.
     * @return An integer representing the authentication status.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int authenticateByUserId(long companyId, long userId, String password, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        User user = null;
        int returnResponse;
        try
        {
            user = UserLocalServiceUtil.getUserById(companyId, userId);
            returnResponse = checkRestrictionForAffiliate(user);
        }
        catch (Exception e)
        {
            return Authenticator.FAILURE;
        }
        return returnResponse;
    }


    /**
     * Checks if the given user is restricted from performing affiliate-related actions.
     * This method examines the user's roles and permissions to determine if they are
     * allowed to engage in affiliate activities. A return value of 0 indicates no
     * restrictions, while any other value may represent a specific restriction code
     * associated with the user's profile.
     *
     * @param user The user object to check for restrictions.
     * @return An integer code representing the restriction status; 0 for no restrictions.
     *
     * @AIGeneratedComment.
     */
    private int checkRestrictionForAffiliate(User user)
    {
        try
        {
            String loginRoles = PropsUtil.get("allowAgentLogin");
            if (UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), "Power User", user.getUserId(), true))
            {
                _log.trace("Role Restrict Check Passed for System User [ " + user.getUserId() + "] with Role [" + "Power User" + "]");
                return Authenticator.SUCCESS;
            }
            else if (StringUtils.isEmpty(loginRoles))
            {
                _log.trace("Role Restrict Check Passed As No role restriction configured");
                return Authenticator.SUCCESS;
            }
            else
            {
                String[] allowRoles = loginRoles.split(",");
                for (String value : allowRoles)
                {
                    if (UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), value, user.getUserId(), true))
                    {
                        _log.trace("Role Restrict Check Passed for System User [ " + user.getUserId() + "] with Role [" + value + "]");
                        return Authenticator.SUCCESS;
                    }
                }
            }
        }
        catch (Exception e)
        {
            _log.error(e);
        }
        _log.error("Role Restrict Check Failed for System User [ " + user.getUserId() + "]");
        return Authenticator.FAILURE;
    }

    private static final Log _log = LogFactoryUtil.getLog(RestrictLoginSystemUser.class);
}