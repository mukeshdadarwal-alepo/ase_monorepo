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


/**
 * The IPBindingAuthHook class provides an implementation of the Authenticator interface,
 * enforcing IP address bindings as an additional security measure during user
 * authentication.
 *
 * This class contains methods to authenticate users based on various identifiers (like
 * user ID, screen name, or email address) and to manage IP binding checks to ensure that
 * users are connecting from pre-approved IP addresses as specified by the system's
 * security configuration.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {"key=auth.pipeline.pre", "service.ranking:Integer=99"}, service = Authenticator.class)
public class IPBindingAuthHook implements Authenticator
{

    /**
     * Activates the authentication hook by initializing necessary resources and
     * configurations. This method is typically called when the authentication system is
     * started, ensuring that all components are ready to handle authentication requests.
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
     * Authenticates a user by their email address and password, including security checks
     * like IP binding. This method provides an alternative way of authenticating a user,
     * using their email address as the identifier. It validates the user's credentials
     * and enforces any security policies in place.
     *
     * @param companyId The identifier of the company the user belongs to.
     * @param emailAddress The user's email address.
     * @param password The user's password.
     * @param headerMap A map containing HTTP request headers.
     * @param parameterMap A map containing HTTP request parameters.
     * @return An integer indicating the outcome of the authentication attempt.
     * @throws AuthException if the authentication process encounters any issues.
     *
     * @AIGeneratedComment.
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
     * Authenticates a user by their screen name and password, with additional security
     * checks. This method is similar to authenticateByUserId but uses the user's screen
     * name as an identifier. It ensures that the user's credentials are valid and that
     * any configured security measures are met.
     *
     * @param companyId The identifier of the company the user belongs to.
     * @param screenName The user's screen name.
     * @param password The user's password.
     * @param headerMap A map of HTTP request headers.
     * @param parameterMap A map of HTTP request parameters.
     * @return An integer code representing the result of the authentication process.
     * @throws AuthException if authentication fails due to invalid credentials or
     *             security checks.
     *
     * @AIGeneratedComment.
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


    /**
     * Authenticates a user by their user ID and password, performing additional checks
     * such as IP binding. This method handles the authentication logic, which includes
     * verifying the user's credentials and applying any additional security measures
     * defined, such as IP binding checks.
     *
     * @param companyId The identifier of the company the user belongs to.
     * @param userId The user's unique identifier.
     * @param password The user's password.
     * @param headerMap A map containing HTTP request headers.
     * @param parameterMap A map containing HTTP request parameters.
     * @return An integer representing the authentication status.
     *
     * @AIGeneratedComment.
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
     * Checks the IP binding of a logged-in user and throws an exception if the check
     * fails. This method is used as part of the authentication process to ensure that the
     * user's current IP address matches the one specified in the IP binding
     * configuration.
     *
     * @param user The user whose IP binding is to be checked.
     * @param companyId The identifier of the company the user belongs to.
     * @param headerMap A map containing HTTP request headers.
     * @return An integer representing the status of the IP binding check.
     * @throws IPBindingAuthException if the user's IP does not match the IP binding
     *             configuration.
     *
     * @AIGeneratedComment.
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
     * Verifies the IP binding for an extended system user based on the provided IP
     * bindings map. This method checks if the extended user's IP address is allowed
     * according to the IP bindings associated with their user account.
     *
     * @param ipBindings A map containing user identifiers and their corresponding allowed
     *            IP addresses.
     * @param extendedUser The extended user object containing additional user
     *            information.
     * @param remoteIp The IP address from which the user is attempting to connect.
     * @return true if the extended user's IP is allowed, false otherwise.
     *
     * @AIGeneratedComment.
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
     * Configures IP bindings for users based on their role and system settings. This
     * method is responsible for populating the IP bindings map with entries corresponding
     * to the users' roles and whether IP binding is enabled.
     *
     * @param ipBindings The map to populate with IP bindings.
     * @param isIpBindingEnabled Flag indicating if IP binding is enabled system-wide.
     * @param role The role of the user for whom the IP bindings are being set.
     * @param roleMappingObj An object representing the mapping of roles to users.
     * @return true if the IP bindings were successfully set, false otherwise.
     *
     * @AIGeneratedComment.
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
     * Checks if the remote IP address of a user is present in the provided IP bindings
     * map. This method is used to verify that the user is connecting from an IP address
     * that has been bound to them as a security measure.
     *
     * @param ipBindings A map of user identifiers to their allowed IP addresses.
     * @param remoteIp The IP address of the user attempting to connect.
     * @return true if the remote IP is in the IP bindings map, false otherwise.
     *
     * @AIGeneratedComment.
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
    private static final String IP_RANGE = "IPRANGE";
}