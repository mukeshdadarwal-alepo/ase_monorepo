package com.alepo.se.hooks.login;

import com.alepo.auth.exceptions.ConcurrentLoginException;
import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.service.LoginTrackerLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserTracker;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.Authenticator;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.liveusers.LiveUsers;
import com.liferay.portal.util.PropsUtil;

import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


/**
 * The CheckConcurrentLogin class is responsible for preventing concurrent logins by the
 * same user. It implements the Authenticator interface and provides methods to
 * authenticate users based on different credentials, ensuring that a user can only be
 * logged in from one session at a time.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=auth.pipeline.pre", "service.ranking:Integer=100"}, service = Authenticator.class)
public class CheckConcurrentLogin implements Authenticator
{

    /**
     * Activates the authenticator component. This method performs any initialization or
     * startup procedures required to prepare the authenticator for use.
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
     * Authenticates a user based on their email address and password within the context
     * of a specific company. This method is responsible for validating the user's
     * credentials and handling any exceptions related to authentication or concurrent
     * logins.
     *
     * @param companyId The identifier of the company where the user is trying to
     *            authenticate.
     * @param emailAddress The email address of the user attempting to authenticate.
     * @param password The password provided by the user for authentication.
     * @param headerMap A map containing the request headers, which may include additional
     *            authentication data.
     * @param parameterMap A map containing request parameters, which may include
     *            additional authentication data.
     * @return An integer code representing the result of the authentication attempt.
     * @throws AuthException If there is an authentication error, such as invalid
     *             credentials.
     * @throws ConcurrentLoginException If a concurrent login is detected for the user.
     *
     * @AIGeneratedComment.
     */
    public int authenticateByEmailAddress(long companyId, String emailAddress, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException, ConcurrentLoginException
    {
        User user = null;
        try
        {
            _log.debug("Before getUserByEmailAddress");
            user = UserLocalServiceUtil.getUserByEmailAddress(companyId, emailAddress);
            _log.debug("After getUserByEmailAddress");
        }
        catch (Exception e)
        {
            _log.fatal(e);
            _log.warn("User retrieved is null");
            addUnknownUserLoginHistory(emailAddress, headerMap);
            return Authenticator.FAILURE;
        }
        return checkLogedUser(user, companyId, headerMap);
    }


    /**
     * Authenticates a user based on their screen name and password within the context of
     * a specific company. This method handles the authentication logic and throws
     * exceptions for any authentication or concurrency issues.
     *
     * @param companyId The identifier of the company where the user is trying to
     *            authenticate.
     * @param screenName The screen name of the user attempting to authenticate.
     * @param password The password provided by the user for authentication.
     * @param headerMap A map containing the request headers, which may include additional
     *            authentication data.
     * @param parameterMap A map containing request parameters, which may include
     *            additional authentication data.
     * @return An integer code representing the result of the authentication attempt.
     * @throws AuthException If there is a problem with authentication, such as incorrect
     *             credentials.
     * @throws ConcurrentLoginException If a concurrent login is detected for the user.
     *
     * @AIGeneratedComment.
     */
    public int authenticateByScreenName(long companyId, String screenName, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException, ConcurrentLoginException
    {
        User user = null;
        try
        {
            _log.debug("Before getUserByScreenName");
            user = UserLocalServiceUtil.getUserByScreenName(companyId, screenName);
            _log.debug("After getUserByScreenName");
        }
        catch (Exception e)
        {
            _log.fatal(e);
            _log.warn("User retrieved is null");
            addUnknownUserLoginHistory(screenName, headerMap);
            return Authenticator.FAILURE;
        }
        int checkLogedUser = checkLogedUser(user, companyId, headerMap);
        _log.debug("After checkLogedUser");
        return checkLogedUser;
    }


    /**
     * Authenticates a user based on their user ID and password within the context of a
     * specific company. This method is part of the authentication process and involves
     * verifying the user's credentials.
     *
     * @param companyId The identifier of the company where the user is trying to
     *            authenticate.
     * @param userId The unique identifier of the user attempting to authenticate.
     * @param password The password provided by the user for authentication.
     * @param headerMap A map containing the request headers, which may include additional
     *            authentication data.
     * @param parameterMap A map containing request parameters, which may include
     *            additional authentication data.
     * @return An integer code representing the result of the authentication attempt.
     *
     * @AIGeneratedComment.
     */
    public int authenticateByUserId(long companyId, long userId, String password, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException, ConcurrentLoginException
    {
        User user = null;
        try
        {
            _log.debug("Before getUser");
            user = UserLocalServiceUtil.getUser(userId);
            _log.debug("After getUser");
        }
        catch (Exception e)
        {
            _log.fatal(e.getMessage());
            _log.warn("User retrieved is null");
            addUnknownUserLoginHistory(String.valueOf(userId), headerMap);
            return Authenticator.FAILURE;
        }
        int checkLogedUser = checkLogedUser(user, companyId, headerMap);
        _log.debug("After checkLogedUser");
        return checkLogedUser;
    }


    /**
     * Checks if the given user is already logged in within the context of the specified
     * company. This method is designed to prevent concurrent logins and ensure that a
     * user is only logged in from one session at a time.
     *
     * @param user The user to check for concurrent login.
     * @param companyId The identifier of the company within which to check for the user's
     *            login status.
     * @param headerMap A map containing the request headers, which may provide additional
     *            context for the check.
     * @return The status code indicating the result of the check, such as already logged
     *         in or not.
     * @throws ConcurrentLoginException If a concurrent login is detected for the user.
     *
     * @AIGeneratedComment.
     */
    private int checkLogedUser(User user, long companyId, Map<String, String[]> headerMap) throws ConcurrentLoginException
    {
        if (user == null)
        {
            _log.warn("User retrieved is null");
            return Authenticator.DNE;
        }
        if (USER_MAX_SESSION > 0)
        {
            int activeSessions = 0;
            try
            {
                Map<String, UserTracker> sessionUsers = LiveUsers.getSessionUsers(companyId);
                for (Entry<String, UserTracker> entrySet : sessionUsers.entrySet())
                {
                    long loggedUser = entrySet.getValue().getUserId();
                    if (loggedUser == user.getUserId())
                    {
                        activeSessions++;
                    }
                    if (activeSessions >= USER_MAX_SESSION)
                    {
                        addLoginHistory(user, headerMap);
                        throw new ConcurrentLoginException(activeSessions + " - Session for user " + user.getFullName() + "Already active");
                    }
                }
                _log.info("Total active sessions for User: " + user.getFullName() + "=" + activeSessions);
            }
            catch (ConcurrentLoginException e)
            {
                _log.fatal(e.getMessage());
                throw e;
            }
        }
        else
        {
            _log.info("max.concurrent.user value read from config=" + USER_MAX_SESSION);
        }
        return Authenticator.SUCCESS;
    }


    /**
     * Records the login history of a known user by storing relevant information from the
     * request headers. This method is used to keep a record of successful logins for
     * security and auditing purposes.
     *
     * @param user The user object representing the individual who has logged in.
     * @param headerMap A map containing the request headers with potential diagnostic
     *            information.
     *
     * @AIGeneratedComment.
     */
    public void addLoginHistory(User user, Map<String, String[]> headerMap)
    {
        _log.debug("In LogoutFailureEventTracker");
        if (user != null)
        {
            try
            {
                LoginTracker loginTracker = LoginTrackerLocalServiceUtil
                        .createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
                loginTracker.setUserId(user.getScreenName());
                loginTracker.setEventDate(new Date());
                loginTracker.setStatus(Integer.parseInt("5"));
                Map<String, String> headerMapFinal = new LinkedHashMap<String, String>();
                for (Map.Entry<String, String[]> headerMapEntry : headerMap.entrySet())
                {
                    headerMapFinal.put(headerMapEntry.getKey(), Arrays.toString(headerMapEntry.getValue()));
                }
                loginTracker.setHost(UserObjectThreadLocal.getObject().getRemoteIp());
                loginTracker.setComments(headerMapFinal.toString());
                _log.debug("User Info to log in CheckConcurrentLogin:" + loginTracker);
                LoginTrackerLocalServiceUtil.addLoginTracker(loginTracker);
            }
            catch (SystemException e)
            {
                _log.info("System Exception :" + e.getMessage());
                _log.debug("System Exception :" + e);
            }
        }
        else
        {
            _log.warn("User retrieved is null");
        }
    }


    /**
     * Records the login attempt of an unknown user by storing relevant information from
     * the request headers. This method is used to log and track login attempts made by
     * users who are not recognized by the system.
     *
     * @param userId The identifier of the unknown user attempting to log in.
     * @param headerMap A map containing the request headers with potential diagnostic
     *            information.
     *
     * @AIGeneratedComment.
     */
    public void addUnknownUserLoginHistory(String userId, Map<String, String[]> headerMap)
    {
        try
        {
            LoginTracker loginTracker = LoginTrackerLocalServiceUtil
                    .createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
            loginTracker.setUserId(userId);
            loginTracker.setEventDate(new Date());
            loginTracker.setStatus(Integer.parseInt("3"));
            Map<String, String> headerMapFinal = new LinkedHashMap<String, String>();
            for (Map.Entry<String, String[]> headerMapEntry : headerMap.entrySet())
            {
                _log.trace("Key = " + headerMapEntry.getKey() + ", Value = " + Arrays.toString(headerMapEntry.getValue()));
                headerMapFinal.put(headerMapEntry.getKey(), Arrays.toString(headerMapEntry.getValue()));
            }
            loginTracker.setHost(headerMap.get("remote_ip")[0]);
            loginTracker.setComments(headerMapFinal.toString());
            _log.debug("User Info to log in CheckConcurrentLogin:" + loginTracker);
            LoginTrackerLocalServiceUtil.addLoginTracker(loginTracker);
        }
        catch (SystemException e)
        {
            _log.info("System Exception :" + e.getMessage());
            _log.debug("System Exception :" + e);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(CheckConcurrentLogin.class);
    public static final int USER_MAX_SESSION = GetterUtil.getInteger(PropsUtil.get("user.max.sessions"));
}