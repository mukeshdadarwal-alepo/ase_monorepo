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


@Component(immediate = true, property = {"key=auth.pipeline.pre", "service.ranking:Integer=1000"}, service = Authenticator.class)
public class RestrictLoginSystemUser implements Authenticator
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


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByScreenName(long,
     * java.lang.String, java.lang.String, java.util.Map, java.util.Map)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByUserId(long,
     * long, java.lang.String, java.util.Map, java.util.Map)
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
     * Checks the restriction for affiliate.
     *
     * @param user the user
     * @return the int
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