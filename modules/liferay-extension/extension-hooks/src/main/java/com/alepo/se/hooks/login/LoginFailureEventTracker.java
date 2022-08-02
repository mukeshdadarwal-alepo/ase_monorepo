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

import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.service.LoginTrackerLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.AuthFailure;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"key=auth.failure", "service.ranking:Integer=1000"}, service = AuthFailure.class)
public class LoginFailureEventTracker implements AuthFailure
{

    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.AuthFailure#onFailureByEmailAddress(long,
     * java.lang.String, java.util.Map, java.util.Map)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.AuthFailure#onFailureByScreenName(long,
     * java.lang.String, java.util.Map, java.util.Map)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.AuthFailure#onFailureByUserId(long, long,
     * java.util.Map, java.util.Map)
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
     * Adds the user login history.
     *
     * @param user the user
     * @param headerMap the header map
     */
    public void addLoginHistory(User user, Map<String, String[]> headerMap)
    {
        logger_.info("In LogoutFailureEventTracker");
        if (user != null)
        {
            try
            {
                LoginTracker loginTracker = LoginTrackerLocalServiceUtil
                        .createLoginTracker(CounterLocalServiceUtil.increment(LoginTracker.class.getName()));
                loginTracker.setHost(user.getLastLoginIP());
                loginTracker.setUserId(user.getScreenName());
                loginTracker.setEventDate(new Date());
                loginTracker.setStatus(Integer.parseInt("4"));
                Map<String, String> headerMapFinal = new LinkedHashMap<String, String>();
                for (Map.Entry<String, String[]> headerMapEntry : headerMap.entrySet())
                {
                    System.out.println("Key = " + headerMapEntry.getKey() + ", Value = " + Arrays.toString(headerMapEntry.getValue()));
                    headerMapFinal.put(headerMapEntry.getKey(), Arrays.toString(headerMapEntry.getValue()));
                }
                //TODO : capture remote ip
                loginTracker.setHost(GetterUtil.getString(headerMap.get("host")[0], ""));
                loginTracker.setComments(headerMapFinal.toString());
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