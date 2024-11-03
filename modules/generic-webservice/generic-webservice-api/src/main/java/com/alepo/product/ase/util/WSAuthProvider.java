package com.alepo.product.ase.util;

import com.alepo.product.ase.generic.Request;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.portal.kernel.exception.NoSuchUserException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.PwdEncryptorException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.AuthException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.security.pwd.PasswordEncryptorUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.Map;


public class WSAuthProvider
{

    /** The Constant LOGGER. */
    private static final Log _log = LogFactoryUtil.getLog(WSAuthProvider.class);


    public User authenticate(Request request) throws PortalException
    {
        String salt = request.getSalt();
        String subsystemId = request.getSubSystemId();
        String subsystemPassword = request.getSubSystemPassword();
        User user = null;
        // Authentication Logic
        boolean keycloakEnabled = GetterUtil.getBoolean("false", false);
        if (salt != null && !salt.isEmpty() && !salt.equalsIgnoreCase("ALEPOSOAPSALT"))
        {
            user = authenticateForBasicWithSalt(subsystemId, subsystemPassword, salt);
        }
        else if (keycloakEnabled)
        {
            user = authenticateForBearer(subsystemId, subsystemPassword);
        }
        else
        {
            user = authenticateForBasic(subsystemId, subsystemPassword);
        }
        // Check required role
        String[] allowedRoles = Subsystem.ALLOWED_API_ROLES_FOR_API.split(",");
        boolean isUserHasAllowedApiRoles = false;
        for (String allowedRole : allowedRoles)
        {
            if (UserLocalServiceUtil.hasRoleUser(user.getCompanyId(), allowedRole, user.getUserId(), true))
            {
                isUserHasAllowedApiRoles = true;
                break;
            }
        }
        if (!isUserHasAllowedApiRoles)
        {
            LogFactoryUtil.getLog(WSConverter.class).error("UserId: " + user.getUserId() + ", User Roles:" + user.getRoles());
            throw new AuthException("No Such User exist with Role API - [subsystemId=" + subsystemId + ", password=" + subsystemPassword + "]");
        }
        return user;
    }


    private User authenticateForBearer(String subSystemId, String subSystemPassword)
    {
        try
        {
            String tokenString = KeycloakUtil.getInstance().directGrantAuth(subSystemId, subSystemPassword);
            if (null != tokenString)
            {
                return UserLocalServiceUtil.fetchUserByScreenName(CompanyThreadLocal.getCompanyId(), subSystemId);
            }
        }
        catch (AlepoCustomException e)
        {
            _log.error("unable to Authenticate the user");
        }
        return null;
    }


    private User authenticateForBasic(String subSystemId, String subSystemPassword) throws PwdEncryptorException, AuthException
    {
        User user = UserLocalServiceUtil.fetchUserByScreenName(CompanyThreadLocal.getCompanyId(), subSystemId);
        String userPassword = user.getPassword();
        if (!user.isPasswordEncrypted())
        {
            userPassword = PasswordEncryptorUtil.encrypt(userPassword);
        }
        String encPassword = PasswordEncryptorUtil.encrypt(subSystemPassword, userPassword);
        if (!(userPassword.equals(subSystemPassword) || userPassword.equals(encPassword)))
        {
            throw new AuthException("Failed to authenticate [subsystemId=" + subSystemId + ", password=" + subSystemPassword + "]");
        }
        return user;
    }


    private User authenticateForBasicWithSalt(String subSystemId, String subSystemPassword, String salt) throws PortalException
    {
        User user = null;
        try
        {
            Subsystem subsystemObj = getSubSystem(subSystemId.toLowerCase());
            Integer iteration = subsystemObj.getIteration();
            long companyId = PortalUtil.getDefaultCompanyId();
            user = UserLocalServiceUtil.getUserByScreenName(companyId, subSystemId);
            if (subsystemObj.authenticate(subSystemPassword, salt, iteration))
            {
                return user;
            }
            else
            {
                _log.error("Error Occurred, could not authnticatte  ");
                throw new AuthException("Failed to authenticate [subsystemId=" + subSystemId + ", password=" + subSystemPassword + "]");
            }
        }
        catch (NullPointerException | NoSuchUserException nsue)
        {
            _log.error("Error Occurred :" + nsue.getMessage());
            throw new AuthException("Failed to authenticate [subsystemId=" + subSystemId + ", password=" + subSystemPassword + "]");
        }
    }


    private Subsystem getSubSystem(String key)
    {
        Map<String, String> subsystemsMap = ConfUtil.getConfiguration("admin", "", "Subsystems");
        String subSystemConfig = subsystemsMap.get(key);
        _log.info("Reading configuration: " + subSystemConfig);
        Subsystem subsystem = new Subsystem(key.trim());
        String[] systemConfigs = subSystemConfig.split(";");
        for (String systemConfig : systemConfigs)
        {
            String[] keyVal = systemConfig.split("=");
            if (keyVal.length == 2)
            {
                if (keyVal[0].trim().equalsIgnoreCase("password"))
                {
                    subsystem.setPassword(keyVal[1].trim());
                }
                else if (keyVal[0].trim().equalsIgnoreCase("operator"))
                {
                    subsystem.setOperator(keyVal[1].trim());
                }
                else if (keyVal[0].trim().equalsIgnoreCase("source"))
                {
                    subsystem.setSource(keyVal[1].trim());
                }
                else if (keyVal[0].trim().equalsIgnoreCase("salt"))
                {
                    subsystem.setSalt(keyVal[1].trim());
                }
                else if (keyVal[0].trim().equalsIgnoreCase("authType"))
                {
                    subsystem.setAuthType(keyVal[1].trim());
                }
                else if (keyVal[0].trim().equalsIgnoreCase("iteration"))
                {
                    subsystem.setIteration(Integer.parseInt(keyVal[1].trim()));
                }
                else if (keyVal[0].trim().equalsIgnoreCase("isWsrc"))
                {
                    subsystem.setIsWsrc(keyVal[1].trim());
                }
                else
                {
                    _log.error("Invalid key [" + keyVal[0] + "=" + keyVal[1] + "]" + " for key " + key);
                }
            }
            else
            {
                _log.error("Invalid Configuration : " + systemConfig + " for key " + key);
            }
        }
        return subsystem;
    }
}
