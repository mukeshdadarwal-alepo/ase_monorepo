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

import com.alepo.auth.exceptions.IPBindingAuthException;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.extension.model.RoleMapping;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.RoleMappingLocalServiceUtil;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.Authenticator;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = {"key=auth.pipeline.pre", "service.ranking:Integer=1000"}, service = Authenticator.class)
public class IPBindingAuthHook implements Authenticator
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
     * Authenticates the user using email address.
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByEmailAddress(
     * long, java.lang.String, java.lang.String, java.util.Map, java.util.Map)
     */
    @Override
    public int authenticateByEmailAddress(long companyId, String emailAddress, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        User user = null;
        try
        {
            _log.debug("Before getUserByEmailAddress");
            user = UserLocalServiceUtil.getUserByEmailAddress(companyId, emailAddress);
            _log.debug("After getUserByEmailAddress");
        }
        catch (PortalException e)
        {
            _log.fatal(e);
            _log.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        catch (SystemException e)
        {
            _log.fatal(e);
            _log.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        int loggedinUserIp = SUCCESS;// checkLogedUserIPBinding(user, companyId,
                                     // headerMap);
        _log.debug("logged in User Ip  is : " + loggedinUserIp);
        return loggedinUserIp;
    }


    /**
     * Authenticates the user using screen name.
     *
     * @param companyId the company id
     * @param screenName the screen name
     * @param password the password
     * @param headerMap the header map
     * @param parameterMap the parameter map
     * @return the int
     * @throws AuthException (non-Javadoc)
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByScreenName(long,
     *      java.lang.String, java.lang.String, java.util.Map, java.util.Map)
     */
    /*
     * Authenticates the user using screen name.
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByScreenName(long,
     * java.lang.String, java.lang.String, java.util.Map, java.util.Map)
     */
    @Override
    public int authenticateByScreenName(long companyId, String screenName, String password, Map<String, String[]> headerMap,
            Map<String, String[]> parameterMap) throws AuthException
    {
        User user = null;
        _log.debug("finding user By Screen name:-- " + screenName);
        try
        {
            _log.debug("Before getUserByScreenName");
            user = UserLocalServiceUtil.getUserByScreenName(companyId, screenName);
            _log.debug("After getUserByScreenName");
        }
        catch (PortalException e)
        {
            _log.fatal(e);
            _log.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        catch (SystemException e)
        {
            _log.fatal(e);
            _log.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        return SUCCESS;// checkLogedUserIPBinding(user, companyId, headerMap);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByUserId(long,
     * long, java.lang.String, java.util.Map, java.util.Map)
     */
    /*
     * Authenticates the user using user id.
     * 
     * @see com.liferay.portal.security.auth.Authenticator#authenticateByUserId(long,
     * long, java.lang.String, java.util.Map, java.util.Map)
     */
    @Override
    public int authenticateByUserId(long companyId, long userId, String password, Map<String, String[]> headerMap, Map<String, String[]> parameterMap)
            throws AuthException
    {
        User user = null;
        _log.debug("finding  user by user Index " + userId);
        try
        {
            _log.debug("Before getUser");
            user = UserLocalServiceUtil.getUser(userId);
            _log.debug("After getUser");
        }
        catch (PortalException e)
        {
            _log.fatal(e.getMessage());
            _log.trace(e);
            _log.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        catch (SystemException e)
        {
            _log.fatal(e.getMessage());
            _log.trace(e);
            _log.warn("User retrieved is null");
            return Authenticator.FAILURE;
        }
        _log.debug("User with user Index: " + user);
        return SUCCESS;// checkLogedUserIPBinding(user, companyId, headerMap);
    }


    /**
     * Checks the logged user ip binding.
     * 
     * @param user the user
     * @param companyId the company id
     * @param headerMap the header map
     * @return the int
     * @throws IPBindingAuthException the IP binding auth exception
     */
    private int checkLogedUserIPBinding(User user, long companyId, Map<String, String[]> headerMap) throws IPBindingAuthException
    {
        Map<String, String> ipBindings = new HashMap<String, String>();
        SystemUserExtended extendedUser = null;
        boolean isIpBindingEnabled = false;
        boolean isOverride = false;
        String remoteIp = null;
        if (headerMap.containsKey("remote_ip"))
        {
            remoteIp = headerMap.get("remote_ip")[0];
            _log.debug("remote ip from request " + remoteIp);
        }
        try
        {
            extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            // check user ip binding
            if (null != extendedUser)
            {
                isIpBindingEnabled = checkIpBindingFrom(ipBindings, extendedUser, remoteIp);
                if (extendedUser.getIpBindingOverrideGroup())
                {
                    isOverride = true;
                }
            }
        }
        catch (PortalException pe)
        {
            _log.error("bypassing database entry not found for user " + user.getScreenName());
            _log.trace(pe);
        }
        catch (SystemException se)
        {
            _log.error("bypassing database entry not found for user " + user.getScreenName());
            _log.trace(se);
        }
        if (!isIpBindingEnabled && !isOverride && null != extendedUser)
        {
            // check role level otp
            long[] userRoleIds = user.getRoleIds();
            _log.info("User [" + user.getScreenName() + "] Role Ids for ip binding check " + Arrays.toString(userRoleIds));
            if (null != userRoleIds)
            {
                for (long roleId : userRoleIds)
                {
                    try
                    {
                        Role role = RoleLocalServiceUtil.getRole(roleId);
                        DynamicQuery query = RoleMappingLocalServiceUtil.dynamicQuery();
                        query.add(RestrictionsFactoryUtil.eq("childRole", role.getName()));
                        List<Object> roleMappingList = RoleMappingLocalServiceUtil.dynamicQuery(query);
                        if (roleMappingList.size() > 0)
                        {
                            for (Object roleMappingObj : roleMappingList)
                            {
                                isIpBindingEnabled = setIpBindings(ipBindings, isIpBindingEnabled, role, roleMappingObj);
                            }
                        }
                    }
                    catch (PortalException e)
                    {
                        _log.trace(e);
                        _log.debug("bypassing database entry not found for role mapping for " + roleId);
                    }
                    catch (SystemException e)
                    {
                        _log.trace(e);
                        _log.debug("bypassing database entry not found for role mapping for " + roleId);
                    }
                }
            }
        }
        if (isIpBindingEnabled && null != extendedUser)
        {
            boolean success = false;
            // check ip address of user here
            success = checkUserIp(ipBindings, remoteIp);
            if (!success)
            {
                throw new IPBindingAuthException();
            }
        }
        return Authenticator.SUCCESS;
    }


    /**
     * Checks the source of ip binding.
     *
     * @param ipBindings the ip bindings
     * @param extendedUser the extended user
     * @param remoteIp the remote ip
     * @return true, if successful
     */
    private boolean checkIpBindingFrom(Map<String, String> ipBindings, SystemUserExtended extendedUser, String remoteIp)
    {
        boolean checkIpBindingEnabled = false;
        if (extendedUser.getIpBindingFrom() != 0 || !GetterUtil.getString(extendedUser.getStaticIps()).equals(StringPool.BLANK))
        {
            _log.debug(" " + remoteIp);
            checkIpBindingEnabled = true;
            if (null != extendedUser.getIpBindingType() && extendedUser.getIpBindingType().equals(IP_RANGE))
            {
                _log.debug("user has Ip binding of type " + extendedUser.getIpBindingType());
                ipBindings.put(extendedUser.getUserId() + ":" + extendedUser.getIpBindingType(),
                        extendedUser.getIpBindingFrom() + ":" + extendedUser.getIpBindingTo());
            }
            else
            {
                _log.debug("user has Ip binding of type " + extendedUser.getIpBindingType());
                ipBindings.put(extendedUser.getUserId() + ":" + extendedUser.getIpBindingType(), extendedUser.getStaticIps());
            }
        }
        return checkIpBindingEnabled;
    }


    /**
     * Sets the ip binding.
     *
     * @param ipBindings the ip bindings
     * @param isIpBindingEnabled the is ip binding enabled
     * @param role the role
     * @param roleMappingObj the role mapping obj
     * @return true, if successful
     */
    private boolean setIpBindings(Map<String, String> ipBindings, boolean isIpBindingEnabled, Role role, Object roleMappingObj)
    {
        boolean isIpBindingEnabledLocal = isIpBindingEnabled;
        RoleMapping roleMapping = (RoleMapping) roleMappingObj;
        // check ip binding here...
        if (roleMapping.getIpBindingFrom() != 0 || !GetterUtil.getString(roleMapping.getStaticIps()).equals(StringPool.BLANK))
        {
            _log.debug("Ip binding from range: " + roleMapping.getIpBindingFrom());
            isIpBindingEnabledLocal = true;
            if (null != roleMapping.getIpBindingType() && roleMapping.getIpBindingType().equals(IP_RANGE))
            {
                ipBindings.put(role.getName() + ":" + roleMapping.getIpBindingType(),
                        roleMapping.getIpBindingFrom() + ":" + roleMapping.getIpBindingTo());
            }
            else
            {
                ipBindings.put(role.getName() + ":" + roleMapping.getIpBindingType(), roleMapping.getStaticIps());
            }
        }
        return isIpBindingEnabledLocal;
    }


    /**
     * Checks the user ip address.
     *
     * @param ipBindings the ip bindings
     * @param remoteIp the remote ip
     * @return true, if successful
     */
    private boolean checkUserIp(Map<String, String> ipBindings, String remoteIp)
    {
        boolean success = false;
        long userIp = CommonUtils.getInstance().convertStringIntoInt(remoteIp);
        _log.debug("IpAddress Of User is" + userIp);
        for (Map.Entry<String, String> entry : ipBindings.entrySet())
        {
            String keys[] = entry.getKey().split(":");
            String value = entry.getValue();
            if (keys[1].equals(IP_RANGE))
            {
                String[] values = value.split(":");
                long ipBindigFrom = GetterUtil.getLong(values[0]);
                long ipBindingTo = GetterUtil.getLong(values[1]);
                if (userIp >= ipBindigFrom && userIp <= ipBindingTo)
                {
                    success = true;
                    break;
                }
            }
            else
            {
                Set<Long> staticIps = new TreeSet<Long>();
                String[] staticIpsValues = value.trim().split(",");
                for (String ip : staticIpsValues)
                {
                    _log.debug("static Ip:" + ip);
                    if (StringUtils.isNotBlank(ip))
                    {
                        staticIps.add(Long.valueOf(CommonUtils.getInstance().convertStringIntoInt(ip)));
                    }
                }
                if (staticIps.isEmpty() || staticIps.contains(Long.valueOf(userIp)))
                {
                    success = true;
                    break;
                }
            }
        }
        return success;
    }

    private static final Log _log = LogFactoryUtil.getLog(IPBindingAuthHook.class);
    /** The Constant IP_RANGE. */
    private static final String IP_RANGE = "IPRANGE";
}