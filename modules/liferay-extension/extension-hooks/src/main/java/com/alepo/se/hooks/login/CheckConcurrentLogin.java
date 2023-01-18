/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 * file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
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


@Component(immediate = true, property = {"key=auth.pipeline.pre", "service.ranking:Integer=100"}, service = Authenticator.class)
public class CheckConcurrentLogin implements Authenticator
{

    @Activate
    public void activate()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("activate");
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByEmailAddress(
     * long, java.lang.String, java.lang.String, java.util.Map, java.util.Map)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByScreenName(long,
     * java.lang.String, java.lang.String, java.util.Map, java.util.Map)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByUserId(long,
     * long, java.lang.String, java.util.Map, java.util.Map)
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
     * Checks the logged user.
     *
     * @param user the user
     * @param companyId the company id
     * @param headerMap the header map
     * @return the int
     * @throws ConcurrentLoginException the concurrent login exception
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
     * Adds the user login history.
     *
     * @param user the user
     * @param headerMap the header map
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
     * Adds the unknown user login history.
     *
     * @param userId the user id
     * @param headerMap the header map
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
    /** The Constant USER_MAX_SESSION. */
    public static final int USER_MAX_SESSION = GetterUtil.getInteger(PropsUtil.get("user.max.sessions"));
}