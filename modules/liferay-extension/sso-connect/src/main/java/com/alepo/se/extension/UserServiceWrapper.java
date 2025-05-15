package com.alepo.se.extension;

import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailAsyncDBWriterThread;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadObject;
import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceWrapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The UserServiceWrapper class, extends the UserLocalServiceWrapper to provide additional
 * functionalities.
 *
 * This class acts as a decorator to extend the behavior of the UserLocalService. It
 * allows for additional operations and business logic to be applied on top of the default
 * user service provided by the system.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class UserServiceWrapper extends UserLocalServiceWrapper
{

    public Log _logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Sets the local user service instance. This method is used internally to inject the
     * user service dependency.
     *
     * @param userLocalService The UserLocalService instance to be used by this wrapper.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    private void serviceSetter(UserLocalService userLocalService)
    {
        setWrappedService(userLocalService);
    }


    /**
     * Default constructor for UserServiceWrapper. Initializes a new instance of the
     * wrapper for user service operations. This constructor is typically used for service
     * injection and setup.
     *
     * @AIGeneratedComment.
     */
    public UserServiceWrapper()
    {
        super(null);
    }


    /**
     * Adds a new user to the system and throws an exception if the process fails. This
     * method provides detailed parameters for user creation.
     * 
     * @param creatorUserId The ID of the user creating this new user.
     * @param companyId The ID of the company where the user is to be added.
     * @param autoPassword A flag indicating whether the password should be automatically
     *            generated.
     * @param password1 The new user's password, if autoPassword is false.
     * @param password2 Confirmation of the password, if autoPassword is false.
     * @param autoScreenName A flag indicating whether the screen name should be
     *            automatically generated.
     * @param screenName The new user's screen name, if autoScreenName is false.
     * @param emailAddress The new user's email address.
     * @param locale The locale for the new user.
     * @param firstName The new user's first name.
     * @param middleName The new user's middle name.
     * @param lastName The new user's last name.
     * @param prefixId The prefix ID for the new user's name.
     * @param suffixId The suffix ID for the new user's name.
     * @param male A boolean value indicating the new user's gender.
     * @param birthdayMonth The new user's birth month.
     * @param birthdayDay The new user's birth day.
     * @param birthdayYear The new user's birth year.
     * @param jobTitle The new user's job title.
     * @param groupIds Array of group IDs the new user will belong to.
     * @param organizationIds Array of organization IDs the new user will belong to.
     * @param roleIds Array of role IDs to assign to the new user.
     * @param userGroupIds Array of user group IDs for the new user.
     * @param sendEmail A flag indicating whether to send an email to the new user.
     * @param serviceContext The service context to apply during user creation.
     * @throws PortalException If the user creation process fails.
     * @return The newly created User object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public User addUser(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, Locale locale, String firstName, String middleName, String lastName, long prefixId, long suffixId,
            boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle, long[] groupIds, long[] organizationIds,
            long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext) throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUser() 1");
            User user = super.addUser(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress, locale,
                    firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds,
                    organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            // This call is added here to rollback the user addition, if keycloak is
            // enabled and user is not successfully provisioned to keycloak
            KeycloakUtil.getInstance().addKeycloakUser(user, password1, extendedUser);
            // update last login date for users to prevet the update user during API calls
            user.setLastLoginDate(new Date());
            user = super.updateUser(user);
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @SuppressWarnings("deprecation")
    /**
     * Adds a new user with detailed information including personal, contact, and
     * organizational details. This method does not include workflow processing.
     * 
     * @param creatorUserId The ID of the user creating this new user.
     * @param companyId The ID of the company where the user is to be added.
     * @param autoPassword A flag indicating whether the password should be automatically
     *            generated.
     * @param password1 The new user's password, if autoPassword is false.
     * @param password2 Confirmation of the password, if autoPassword is false.
     * @param autoScreenName A flag indicating whether the screen name should be
     *            automatically generated.
     * @param screenName The new user's screen name, if autoScreenName is false.
     * @param emailAddress The new user's email address.
     * @param facebookId The new user's Facebook ID.
     * @param openId The new user's OpenID.
     * @param locale The locale for the new user.
     * @param firstName The new user's first name.
     * @param middleName The new user's middle name.
     * @param lastName The new user's last name.
     * @param prefixId The prefix ID for the new user's name.
     * @param suffixId The suffix ID for the new user's name.
     * @param male A boolean value indicating the new user's gender.
     * @param birthdayMonth The new user's birth month.
     * @param birthdayDay The new user's birth day.
     * @param birthdayYear The new user's birth year.
     * @param jobTitle The new user's job title.
     * @param groupIds Array of group IDs the new user will belong to.
     * @param organizationIds Array of organization IDs the new user will belong to.
     * @param roleIds Array of role IDs to assign to the new user.
     * @param userGroupIds Array of user group IDs for the new user.
     * @param sendEmail A flag indicating whether to send an email to the new user.
     * @param serviceContext The service context to apply during user creation.
     * @return The newly created User object without workflow processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public User addUser(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, long facebookId, String openId, Locale locale, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUser() 2");
            User user = super.addUser(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress,
                    facebookId, openId, locale, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                    jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            // This call is added here to rollback the user addition, if keycloak is
            // enabled and user is not successfully provisioned to keycloak
            KeycloakUtil.getInstance().addKeycloakUser(user, password1, extendedUser);
            // update last login date for users to prevet the update user during API calls
            user.setLastLoginDate(new Date());
            user = super.updateUser(user);
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    /**
     * Adds a new user to the system using the provided User object. This is a convenience
     * method for creating users programmatically.
     * 
     * @param user The User object containing the details of the new user.
     * @return The newly added User object.
     *
     * @AIGeneratedComment.
     */
    @Override
    public User addUser(User user)
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUser() 3");
            // update last login date for users to prevet the update user during API calls
            user.setLastLoginDate(new Date());
            user = super.addUser(user);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            // This call is added here to rollback the user addition, if keycloak is
            // enabled and user is not successfully provisioned to keycloak
            KeycloakUtil.getInstance().addKeycloakUser(user, user.getPassword(), extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            return user;
        }
        catch (RuntimeException e)
        {
            throw e;
        }
    }


    /**
     * Adds a new user with workflow processing. This method handles user creation with
     * additional workflow steps such as email verification.
     * 
     * @param creatorUserId The ID of the user creating this new user.
     * @param companyId The ID of the company where the user is to be added.
     * @param autoPassword A flag indicating whether the password should be automatically
     *            generated.
     * @param password1 The new user's password, if autoPassword is false.
     * @param password2 Confirmation of the password, if autoPassword is false.
     * @param autoScreenName A flag indicating whether the screen name should be
     *            automatically generated.
     * @param screenName The new user's screen name, if autoScreenName is false.
     * @param emailAddress The new user's email address.
     * @param locale The locale for the new user.
     * @param firstName The new user's first name.
     * @param middleName The new user's middle name.
     * @param lastName The new user's last name.
     * @param prefixId The prefix ID for the new user's name.
     * @param suffixId The suffix ID for the new user's name.
     * @param male A boolean value indicating the new user's gender.
     * @param birthdayMonth The new user's birth month.
     * @param birthdayDay The new user's birth day.
     * @param birthdayYear The new user's birth year.
     * @param jobTitle The new user's job title.
     * @param groupIds Array of group IDs the new user will belong to.
     * @param organizationIds Array of organization IDs the new user will belong to.
     * @param roleIds Array of role IDs to assign to the new user.
     * @param userGroupIds Array of user group IDs for the new user.
     * @param sendEmail A flag indicating whether to send an email to the new user.
     * @param serviceContext The service context to apply during user creation.
     * @return The newly created User object with workflow processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public User addUserWithWorkflow(long creatorUserId, long companyId, boolean autoPassword, String password1, String password2,
            boolean autoScreenName, String screenName, String emailAddress, java.util.Locale locale, String firstName, String middleName,
            String lastName, long prefixId, long suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, ServiceContext serviceContext)
            throws PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.addUserWithWorkflow() 4");
            User user = super.addUserWithWorkflow(creatorUserId, companyId, autoPassword, password1, password2, autoScreenName, screenName,
                    emailAddress, locale, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                    jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.createSystemUserExtended(user.getUserId());
            SystemUserExtendedLocalServiceUtil.addSystemUserExtended(extendedUser);
            // This call is added here to rollback the user addition, if keycloak is
            // enabled and user is not successfully provisioned to keycloak
            KeycloakUtil.getInstance().addKeycloakUser(user, user.getPassword(), extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(1, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "addUserWithWorkflow", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            return user;
        }
        catch (RuntimeException e)
        {
            throw e;
        }
    }


    /**
     * Updates a user's information with the provided details. This method throws an
     * exception if the update process fails.
     * 
     * @param userId The unique identifier of the user to be updated.
     * @param oldPassword The current password of the user, for verification purposes.
     * @param newPassword1 The new password to be set for the user.
     * @param newPassword2 Confirmation of the new password.
     * @param passwordReset Flag indicating whether the password should be reset.
     * @param reminderQueryQuestion Security question for password recovery.
     * @param reminderQueryAnswer Answer to the security question.
     * @param screenName The user's screen name.
     * @param emailAddress The user's email address.
     * @param hasPortrait Flag indicating if the user has a profile picture.
     * @param portraitBytes The byte array representing the user's profile picture.
     * @param languageId The user's preferred language ID.
     * @param timeZoneId The user's preferred time zone ID.
     * @param greeting The user's greeting message.
     * @param comments Any comments or notes about the user.
     * @param firstName The user's first name.
     * @param middleName The user's middle name.
     * @param lastName The user's last name.
     * @param prefixId The prefix ID for the user's name.
     * @param suffixId The suffix ID for the user's name.
     * @param male A boolean value indicating the user's gender.
     * @param birthdayMonth The user's birth month.
     * @param birthdayDay The user's birth day.
     * @param birthdayYear The user's birth year.
     * @param smsSn The user's SMS screen name.
     * @param facebookSn The user's Facebook screen name.
     * @param jabberSn The user's Jabber screen name.
     * @param skypeSn The user's Skype screen name.
     * @param twitterSn The user's Twitter screen name.
     * @param jobTitle The user's job title.
     * @param groupIds Array of group IDs the user belongs to.
     * @param organizationIds Array of organization IDs the user belongs to.
     * @param roleIds Array of role IDs assigned to the user.
     * @param userGroupRoles List of UserGroupRoles for the user.
     * @param userGroupIds Array of user group IDs the user is associated with.
     * @param serviceContext The service context to apply.
     * @throws PortalException If the user update process fails.
     * @return The updated User object.
     *
     * @AIGeneratedComment.
     */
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
            _logger.trace("UserServiceWrapper.updateUser() 1" + serviceContext.getExpandoBridgeAttributes());
            User user = super.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion, reminderQueryAnswer,
                    screenName, emailAddress, hasPortrait, portraitBytes, languageId, timeZoneId, greeting, comments, firstName, middleName, lastName,
                    prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn, twitterSn, jobTitle,
                    groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            KeycloakUtil.getInstance().updateKeycloakUser(user, extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updateUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    @SuppressWarnings("deprecation")
    /**
     * Updates a user's information including password, personal details, and group
     * associations. This method is overloaded to handle various user attributes.
     * 
     * @param userId The unique identifier of the user to be updated.
     * @param oldPassword The current password of the user, for verification purposes.
     * @param newPassword1 The new password to be set for the user.
     * @param newPassword2 Confirmation of the new password.
     * @param passwordReset Flag indicating whether the password should be reset.
     * @param reminderQueryQuestion Security question for password recovery.
     * @param reminderQueryAnswer Answer to the security question.
     * @param screenName The user's screen name.
     * @param emailAddress The user's email address.
     * @param facebookId The user's Facebook ID.
     * @param openId The user's OpenID.
     * @param hasPortrait Flag indicating if the user has a profile picture.
     * @param portraitBytes The byte array representing the user's profile picture.
     * @param languageId The user's preferred language ID.
     * @param timeZoneId The user's preferred time zone ID.
     * @param greeting The user's greeting message.
     * @param comments Any comments or notes about the user.
     * @param firstName The user's first name.
     * @param middleName The user's middle name.
     * @param lastName The user's last name.
     * @param prefixId The prefix ID for the user's name.
     * @param suffixId The suffix ID for the user's name.
     * @param male A boolean value indicating the user's gender.
     * @param birthdayMonth The user's birth month.
     * @param birthdayDay The user's birth day.
     * @param birthdayYear The user's birth year.
     * @param smsSn The user's SMS screen name.
     * @param facebookSn The user's Facebook screen name.
     * @param jabberSn The user's Jabber screen name.
     * @param skypeSn The user's Skype screen name.
     * @param twitterSn The user's Twitter screen name.
     * @param jobTitle The user's job title.
     * @param groupIds Array of group IDs the user belongs to.
     * @param organizationIds Array of organization IDs the user belongs to.
     * @param roleIds Array of role IDs assigned to the user.
     * @param userGroupRoles List of UserGroupRoles for the user.
     * @param userGroupIds Array of user group IDs the user is associated with.
     * @param serviceContext The service context to apply.
     * @return The updated User object.
     *
     * @AIGeneratedComment.
     */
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
            _logger.trace("UserServiceWrapper.updateUser() 2" + serviceContext.getExpandoBridgeAttributes());
            User user = super.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion, reminderQueryAnswer,
                    screenName, emailAddress, facebookId, openId, hasPortrait, portraitBytes, languageId, timeZoneId, greeting, comments, firstName,
                    middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn,
                    twitterSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, serviceContext);
            //
            SystemUserExtended extendedUser = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(user.getUserId());
            KeycloakUtil.getInstance().updateKeycloakUser(user, extendedUser);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updateUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }


    /**
     * Updates the password for a user identified by userId. If passwordReset is true, the
     * password is forcibly reset.
     * 
     * @param userId The unique identifier of the user.
     * @param password1 The new password to set.
     * @param password2 A confirmation of the new password.
     * @param passwordReset A flag indicating if the password should be forcibly reset.
     * @return The updated User object with the new password.
     *
     * @AIGeneratedComment.
     */
    @Override
    public User updatePassword(long userId, String password1, String password2, boolean passwordReset)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        try
        {
            _logger.trace("UserServiceWrapper.updatePassword ");
            User user = UserLocalServiceUtil.getUser(userId);
            if (KeycloakUtil.getInstance().isSSOEnabled())
            {
                try
                {
                    KeycloakUtil.getInstance().changePassword(user, password1, passwordReset);
                }
                catch (Exception e)
                {
                    _logger.error("Failed to update password in Keycloak: " + e.getMessage());
                    throw new PortalException("Failed to change password in Keycloak: " + e.getMessage());
                }
            }
            // If Keycloak update succeeded or wasn't needed, update in local DB
            user = super.updatePassword(userId, password1, password2, passwordReset);
            _logger.debug("User password updated successfully");
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updatePassword", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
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
            _logger.trace("UserServiceWrapper.deleteUser ");
            User user = super.deleteUser(userId);
            KeycloakUtil.getInstance().deleteUser(user);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(3, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "deleteUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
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
            _logger.trace("UserServiceWrapper.deleteUser ");
            user = super.deleteUser(user);
            KeycloakUtil.getInstance().deleteUser(user);
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(3, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "deleteUser", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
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
            //
            AuditTrailThreadObject threadObect = AuditTrailThreadLocal.getThreadObect();
            threadObect.add(Map.of(2, user));
            Map<String, String> dummyMap = new HashMap<String, String>();
            List<String> dummyList = new ArrayList<>();
            Runnable thread = new AuditTrailAsyncDBWriterThread(threadObect.getList(), "updateStatus", MDCHelper.get("RequestId"), dummyMap,
                    UserObjectThreadLocal.getObject(), dummyList, dummyList, dummyList, CompanyThreadLocal.getCompanyId());
            executor.execute(thread);
            return user;
        }
        catch (PortalException e)
        {
            throw e;
        }
    }

    /**
     * The AsyncThreadFactory class is a custom implementation of the ThreadFactory
     * interface. It provides a mechanism for creating new threads on demand for
     * asynchronous task execution.
     *
     * @AIGeneratedComment.
     */
    private static class AsyncThreadFactory implements ThreadFactory
    {

        /**
         * An atomic integer used to generate unique identifiers for threads or other
         * purposes. It is initialized to 1.
         *
         * @AIGeneratedComment.
         */
        private final AtomicInteger integer = new AtomicInteger(1);


        /**
         * Creates a new thread to run the provided Runnable task. This is typically used
         * in a thread pool implementation.
         * 
         * @param runnable The Runnable task that the new thread will execute.
         * @return A new Thread object that is ready to start.
         *
         * @AIGeneratedComment.
         */
        @Override
        public Thread newThread(Runnable runnable)
        {
            return new Thread(runnable, Thread.currentThread().getName() + "SystemUser-AuditTrail-Thread-" + integer.getAndIncrement());
        }
    }

    private static ExecutorService executor = Executors.newFixedThreadPool(5, new AsyncThreadFactory());
}