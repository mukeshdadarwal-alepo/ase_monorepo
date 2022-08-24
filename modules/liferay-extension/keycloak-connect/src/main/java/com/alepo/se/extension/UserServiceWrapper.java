package com.alepo.se.extension;

import com.liferay.portal.kernel.service.UserLocalServiceWrapper;

import java.util.List;
import java.util.Locale;

import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.UserLocalService;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class UserServiceWrapper extends UserLocalServiceWrapper
{

    /** The _logger. */
    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    @Reference(unbind = "-")
    private void serviceSetter(UserLocalService userLocalService)
    {
        setWrappedService(userLocalService);
    }


    public UserServiceWrapper()
    {
        super(null);
    }


    @Override
    public User getUser(long userId) throws PortalException
    {
        _logger.info("Getting user by id " + userId);
        return super.getUser(userId);
    }


    @Override
    public User addUser(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, Locale locale, String firstName, String middleName, String lastName, long prefixId, long suffixId,
            boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle, long[] groupIds, long[] organizationIds,
            long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext) throws PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.addUser() 1");
            User user = super.addUser(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress, locale,
                    firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds,
                    organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            // TODO : get extended user
            SystemUserExtended extendedUser = null;
            KeycloakUtil.getInstance().addKeycloakUser(user, password1, extendedUser);
            _logger.debug("Keycloak call executed successfully - User Added");
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @SuppressWarnings("deprecation")
    @Override
    public User addUser(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, long facebookId, String openId, Locale locale, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.addUser() 2");
            User user = super.addUser(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress,
                    facebookId, openId, locale, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                    jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            // TODO : get extended user
            SystemUserExtended extendedUser = null;
            KeycloakUtil.getInstance().addKeycloakUser(user, password1, extendedUser);
            _logger.debug("Keycloak call executed successfully - User Added");
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User addUser(User user)
    {
        try
        {
            _logger.info("UserServiceWrapper.addUser() 3");
            user = super.addUser(user);
            // TODO : get extended user
            SystemUserExtended extendedUser = null;
            KeycloakUtil.getInstance().addKeycloakUser(user, user.getPassword(), extendedUser);
            _logger.debug("Keycloak call executed successfully - User Added");
            return user;
        }
        catch (RuntimeException e)
        {
            throw e;
        }
    }


    @Override
    public User addUserWithWorkflow(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2,
            boolean autoScreenName, String screenName, String emailAddress, java.util.Locale locale, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.addUserWithWorkflow() 4");
            User user = super.addUserWithWorkflow(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName,
                    emailAddress, locale, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                    jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            // TODO : get extended user
            SystemUserExtended extendedUser = null;
            KeycloakUtil.getInstance().addKeycloakUser(user, user.getPassword(), extendedUser);
            _logger.debug("Keycloak call executed successfully - User Added");
            return user;
        }
        catch (RuntimeException e)
        {
            throw e;
        }
    }


    @Override
    public User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, boolean hasPortrait,
            byte[] portraitBytes, String languageId, String timeZoneId, String greeting, String comments, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn,
            String facebookSn, String jabberSn, String skypeSn, String twitterSn, String jobTitle, long[] groupIds, long[] organizationIds,
            long[] roleIds, List<UserGroupRole> userGroupRoles, long[] userGroupIds, ServiceContext serviceContext) throws PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.updateUser() 1" + serviceContext.getExpandoBridgeAttributes());
            User user = super.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion, reminderQueryAnswer,
                    screenName, emailAddress, hasPortrait, portraitBytes, languageId, timeZoneId, greeting, comments, firstName, middleName, lastName,
                    prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn, twitterSn, jobTitle,
                    groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, serviceContext);
            KeycloakUtil.getInstance().updateKeycloakUser(user, null);
            _logger.debug("Keycloak call executed successfully - User Updated");
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @SuppressWarnings("deprecation")
    @Override
    public User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, long facebookId, String openId,
            boolean hasPortrait, byte[] portraitBytes, String languageId, String timeZoneId, String greeting, String comments, String firstName,
            String middleName, String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            String smsSn, String facebookSn, String jabberSn, String skypeSn, String twitterSn, String jobTitle, long[] groupIds,
            long[] organizationIds, long[] roleIds, List<UserGroupRole> userGroupRoles, long[] userGroupIds, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.updateUser() 1" + serviceContext.getExpandoBridgeAttributes());
            User user = super.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion, reminderQueryAnswer,
                    screenName, emailAddress, facebookId, openId, hasPortrait, portraitBytes, languageId, timeZoneId, greeting, comments, firstName,
                    middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn,
                    twitterSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, serviceContext);
            _logger.debug("Keycloak call executed successfully - User Updated");
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User updatePassword(long userId, String password1, String password2, boolean passwordReset)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.updatePassword ");
            User user = super.updatePassword(userId, password1, password2, passwordReset);
            KeycloakUtil.getInstance().changePassword(user, password1, passwordReset);
            _logger.debug("Keycloak call executed successfully - User Password Updated");
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User deleteUser(long userId) throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.deleteUser ");
            User user = super.deleteUser(userId);
            KeycloakUtil.getInstance().deleteUser(user);
            _logger.debug("Keycloak call executed successfully - User deleted");
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User deleteUser(User user) throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            _logger.info("UserServiceWrapper.deleteUser ");
            user = super.deleteUser(user);
            KeycloakUtil.getInstance().deleteUser(user);
            _logger.debug("Keycloak call executed successfully - User deleted");
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @Override
    public User updateStatus(long userId, int status, ServiceContext serviceContext) throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            User user = super.updateStatus(userId, status, serviceContext);
            boolean isActive = status == 0 ? true : false;
            KeycloakUtil.getInstance().updateUserStatus(user, isActive);
            _logger.debug("Keycloak call executed successfully - User status(isActive) changed  :" + isActive);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }
}