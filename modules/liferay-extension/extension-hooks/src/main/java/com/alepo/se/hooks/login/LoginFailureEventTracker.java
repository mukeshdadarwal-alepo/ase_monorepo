package com.alepo.se.hooks.login;

import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.service.LoginTrackerLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.AuthFailure;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The LoginFailureEventTracker class is responsible for tracking and logging login
 * failure events.
 *
 * This class implements the AuthFailure interface and provides methods to log different
 * types of login failures such as by user ID, screen name, or email address. It is used
 * to enhance security by monitoring unauthorized access attempts and to perform analysis
 * on login failure patterns.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=auth.failure", "service.ranking:Integer=1000"}, service = AuthFailure.class)
public class LoginFailureEventTracker implements AuthFailure
{

    /**
     * Handles the event of a login failure by a user's email address. This method is
     * responsible for recording the details of the login attempt that failed, aiding in
     * security audits and analysis.
     *
     * @param companyId The ID of the company associated with the user account.
     * @param emailAddress The email address of the user who experienced the login
     *            failure.
     * @param headerMap A map containing the headers of the request, which could include
     *            the user's IP address.
     * @param parameterMap A map containing the parameters of the request, detailing the
     *            login failure circumstances.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onFailureByEmailAddress(long companyId, String emailAddress, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        try
        {
            UserLocalServiceUtil.checkLoginFailureByEmailAddress(companyId, emailAddress);
            addLoginHistory(UserLocalServiceUtil.getUserByEmailAddress(companyId, emailAddress), headerMap);
        }
        catch (Exception e)
        {
            throw new AuthException(e);
        }
    }


    /**
     * Logs a login failure event for a user identified by their screen name. This method
     * is invoked upon a failed login attempt to record the event, which can be used for
     * monitoring and analyzing login patterns.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param screenName The screen name of the user for whom the login failure is being
     *            logged.
     * @param headerMap A map of request headers, which may include data such as the IP
     *            address of the user.
     * @param parameterMap A map of request parameters that might contain login attempt
     *            specifics.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onFailureByScreenName(long companyId, String screenName, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        try
        {
            UserLocalServiceUtil.checkLoginFailureByScreenName(companyId, screenName);
            addLoginHistory(UserLocalServiceUtil.getUserByScreenName(companyId, screenName), headerMap);
        }
        catch (Exception e)
        {
            throw new AuthException(e);
        }
    }


    /**
     * Logs a login failure event for a user identified by their user ID. This method is
     * called when a login attempt fails, and it captures the failure details for security
     * and auditing purposes.
     *
     * @param companyId The ID of the company to which the user belongs.
     * @param userId The ID of the user for whom the login failure is being recorded.
     * @param headerMap A map of request headers, potentially containing information like
     *            the source IP address.
     * @param parameterMap A map of request parameters that may include details of the
     *            login attempt.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void onFailureByUserId(long companyId, long userId, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        try
        {
            UserLocalServiceUtil.checkLoginFailureById(userId);
            addLoginHistory(UserLocalServiceUtil.getUserById(userId), headerMap);
        }
        catch (Exception e)
        {
            throw new AuthException(e);
        }
    }


    /**
     * Records the login history for a given user by capturing relevant information from
     * the request headers. This method is typically called after a successful login
     * attempt to track user login activities.
     *
     * @param user The user object representing the individual whose login history is
     *            being recorded.
     * @param headerMap A map containing the request headers which may include details
     *            such as IP address, User-Agent, etc.
     *
     * @AIGeneratedComment.
     */
    public void addLoginHistory(User user, Map<String, String[]> headerMap)
    {
        logger_.info("In LoginFailureEventTracker");
        if (user != null)
        {
            try
            {
                ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
                LoginTracker loginTracker = LoginTrackerLocalServiceUtil
                        .createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
                loginTracker.setHost(user.getLastLoginIP());
                loginTracker.setUserId(user.getScreenName());
                loginTracker.setEventDate(new Date());
                loginTracker.setStatus(Integer.parseInt("4"));
                loginTracker.setHost(serviceContext.getHeaders().getOrDefault("x-forwarded-for", serviceContext.getRemoteAddr()));
                loginTracker.setComments(serviceContext.getHeaders().toString());
                logger_.debug("User Info to log in LoginFailureEventTracker:" + loginTracker);
                LoginTrackerLocalServiceUtil.addLoginTracker(loginTracker);
            }
            catch (SystemException e)
            {
                logger_.info("System Exception :" + e.getMessage());
                logger_.debug("System Exception :" + e);
            }
        }
        else
        {
            logger_.warn("User retrieved is null");
        }
    }

    private static final Log logger_ = LogFactoryUtil.getLog(LoginFailureEventTracker.class);
}