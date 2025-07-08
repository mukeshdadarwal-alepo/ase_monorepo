package com.alepo.se.extension.service.impl;

import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.base.SystemUserExtendedLocalServiceBaseImpl;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.mail.kernel.model.MailMessage;
import com.liferay.mail.kernel.service.MailServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.Address;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Contact;
import com.liferay.portal.kernel.model.EmailAddress;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.Website;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.AddressLocalServiceUtil;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.EmailAddressLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.PasswordPolicyRelLocalServiceUtil;
import com.liferay.portal.kernel.service.PhoneLocalServiceUtil;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.service.WebsiteLocalServiceUtil;
import com.liferay.portal.kernel.service.persistence.UserUtil;
import com.liferay.portal.kernel.util.PrefsPropsUtil;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.StringUtil;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.mail.internet.InternetAddress;

import org.apache.commons.lang.ArrayUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing extended system user information.
 * This class offers methods to create, update, and retrieve additional attributes and
 * associations of a system user that are not part of the standard user model. It acts as
 * an extension to the existing user management services provided by the platform.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.extension.model.SystemUserExtended", service = AopService.class)
public class SystemUserExtendedLocalServiceImpl extends SystemUserExtendedLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.extension.service.SystemUserExtendedLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil</code>.
     */

    /**
     * Adds a new user to the system with the specified personal, contact, and
     * organizational details. This method encapsulates the user creation logic, ensuring
     * that all necessary attributes and associations are correctly established. It also
     * handles password generation and screen name assignment based on the given
     * parameters.
     *
     * @param creatorId the ID of the user responsible for creating the new user
     * @param companyId the ID of the company in which the user is being created
     * @param autoPassword flag indicating if the password should be generated
     *            automatically
     * @param password1 the chosen password if autoPassword is false
     * @param password2 the confirmation of the chosen password if autoPassword is false
     * @param autoScreenName flag indicating if the screen name should be generated
     *            automatically
     * @param screenName the chosen screen name if autoScreenName is false
     * @param emailAddress the email address of the new user
     * @param openId the OpenID of the new user
     * @param locale the locale for the new user
     * @param languageId the language preference for the new user
     * @param timeZoneId the time zone preference for the new user
     * @param firstName the first name of the new user
     * @param middleName the middle name of the new user
     * @param lastName the last name of the new user
     * @param prefixId the name prefix ID for the new user
     * @param suffixId the name suffix ID for the new user
     * @param male the gender of the new user
     * @param birthdayMonth the month of birth of the new user
     * @param birthdayDay the day of birth of the new user
     * @param birthdayYear the year of birth of the new user
     * @param jobTitle the job title of the new user
     * @param groupIds the IDs of the groups to which the new user will be added
     * @param organizationIds the IDs of the organizations to which the new user will be
     *            added
     * @param roleIds the IDs of the roles to be assigned to the new user
     * @param userGroupIds the IDs of the user groups to which the new user will be added
     * @param sendEmail flag indicating whether an email notification should be sent upon
     *            user creation
     * @param addresses the list of addresses to associate with the new user
     * @param emailAddresses the list of email addresses to associate with the new user
     * @param phones the list of phone numbers to associate with the new user
     * @param websites the list of websites to associate with the new user
     * @param announcementsDelivers the announcements delivery preferences for the new
     *            user
     * @param serviceContext the context of the service in which the user is being added
     * @param passwordPolicy the ID of the password policy to be applied to the new user
     * @param systemUserExtended the additional extended user information
     * @return User the created user instance
     *
     * @AIGeneratedComment.
     */
    public User addUser(long creatorId, long companyId, boolean autoPassword, java.lang.String password1, java.lang.String password2,
            boolean autoScreenName, java.lang.String screenName, java.lang.String emailAddress, java.lang.String openId, java.util.Locale locale,
            java.lang.String languageId, java.lang.String timeZoneId, java.lang.String firstName, java.lang.String middleName,
            java.lang.String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            java.lang.String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail,
            java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended)
            throws SystemException
    {
        return addUser(creatorId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress, openId, locale, languageId,
                timeZoneId, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds,
                organizationIds, roleIds, userGroupIds, sendEmail, addresses, emailAddresses, phones, websites, announcementsDelivers, serviceContext,
                passwordPolicy, systemUserExtended, false);
    }


    /**
     * Creates a new user in the system with the provided details. This method handles the
     * full lifecycle of user creation including password generation, screen name
     * assignment, and sending of email notifications if required. It is designed to
     * ensure that all user attributes are properly set during the creation process.
     *
     * @param creatorId the ID of the user who is creating the new user
     * @param companyId the ID of the company where the user is to be created
     * @param autoPassword whether to automatically generate a password
     * @param password1 the desired password if autoPassword is false
     * @param password2 the confirmation of the password if autoPassword is false
     * @param autoScreenName whether to automatically generate a screen name
     * @param screenName the desired screen name if autoScreenName is false
     * @param emailAddress the email address of the new user
     * @param openId the OpenID of the new user
     * @param locale the locale of the new user
     * @param languageId the language preference of the new user
     * @param timeZoneId the time zone preference of the new user
     * @param firstName the first name of the new user
     * @param middleName the middle name of the new user
     * @param lastName the last name of the new user
     * @param prefixId the prefix ID for the user's name
     * @param suffixId the suffix ID for the user's name
     * @param male the gender of the new user
     * @param birthdayMonth the birth month of the new user
     * @param birthdayDay the birth day of the new user
     * @param birthdayYear the birth year of the new user
     * @param jobTitle the job title of the new user
     * @param groupIds the group IDs to associate with the new user
     * @param organizationIds the organization IDs to associate with the new user
     * @param roleIds the role IDs to assign to the new user
     * @param userGroupIds the user group IDs to associate with the new user
     * @param sendEmail whether to send an email notification upon creation
     * @param addresses the addresses to associate with the new user
     * @param emailAddresses the email addresses to associate with the new user
     * @param phones the phone numbers to associate with the new user
     * @param websites the websites to associate with the new user
     * @param announcementsDelivers the announcements delivery preferences for the new
     *            user
     * @param serviceContext the service context to apply to the new user
     * @param passwordPolicy the password policy ID to apply to the new user
     * @param systemUserExtended additional extended information for the system user
     * @param keycloakRequest a flag indicating if this is a request from Keycloak
     * @return User the newly created user object
     * @throws SystemException if there is a system-level error during user creation
     *
     * @AIGeneratedComment.
     */
    public User addUser(long creatorId, long companyId, boolean autoPassword, java.lang.String password1, java.lang.String password2,
            boolean autoScreenName, java.lang.String screenName, java.lang.String emailAddress, java.lang.String openId, java.util.Locale locale,
            java.lang.String languageId, java.lang.String timeZoneId, java.lang.String firstName, java.lang.String middleName,
            java.lang.String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            java.lang.String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail,
            java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended,
            boolean keycloakRequest) throws SystemException
    {
        User user = null;
        try
        {
            user = UserLocalServiceUtil.addUser(creatorId, companyId, false, password1, password2, autoScreenName, screenName, emailAddress, locale,
                    firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, jobTitle, groupIds,
                    organizationIds, roleIds, userGroupIds, sendEmail, serviceContext);
            user.setLanguageId(languageId);
            user.setTimeZoneId(timeZoneId);
            UserLocalServiceUtil.updateUser(user);
            if (!ArrayUtils.isEmpty(userGroupIds))
            {
                UserUtil.setUserGroups(user.getUserId(), userGroupIds);
            }
            // addresses, emailAddresses, phones, websites, announcementsDelivers,
            updateAddresses(user, Contact.class.getName(), user.getContactId(), addresses, serviceContext);
            updateEmailAddresses(user.getUserId(), Contact.class.getName(), user.getContactId(), emailAddresses, serviceContext);
            updatePhones(user.getUserId(), Contact.class.getName(), user.getContactId(), phones, serviceContext);
            updateWebsites(user.getUserId(), Contact.class.getName(), user.getContactId(), websites, serviceContext);
            systemUserExtended.setUserId(user.getUserId());
            if (passwordPolicy != 0)
            {
                PasswordPolicyRelLocalServiceUtil.addPasswordPolicyRel(passwordPolicy, User.class.getName(), user.getUserId());
            }
            if (!ArrayUtils.isEmpty(roleIds))
            {
                RoleLocalServiceUtil.addUserRoles(user.getUserId(), roleIds);
            }
            // update groups....
            if (!ArrayUtils.isEmpty(groupIds))
            {
                GroupLocalServiceUtil.addUserGroups(user.getUserId(), groupIds);
            }
            addOrUpdateSystemUserExtended(systemUserExtended);
            return user;
        }
        catch (Exception ex)
        {
            try
            {
                if (user != null)
                {
                    UserLocalServiceUtil.deleteUser(user.getUserId());
                }
            }
            catch (Exception e1)
            {
            }
            throw new SystemException(ex);
        }
    }


    /**
     * Adds or updates the extended system user information. This method is responsible
     * for persisting additional user details that are not covered by the standard user
     * model. It ensures that extended user information is stored and maintained alongside
     * the basic user details.
     *
     * @param systemUserExtended the extended system user information to add or update
     *
     * @AIGeneratedComment.
     */
    private void addOrUpdateSystemUserExtended(SystemUserExtended systemUserExtended)
    {
        try
        {
            updateSystemUserExtended(systemUserExtended);
        }
        catch (SystemException e)
        {
            addSystemUserExtended(systemUserExtended);
        }
    }


    /**
     * Updates the user's information in the system. This comprehensive method covers a
     * wide range of user attributes from personal details, contact information, to
     * organizational memberships and security settings. It ensures that all relevant user
     * data is kept current and synchronized.
     *
     * @param userId the ID of the user to update
     * @param oldPassword the current password for verification before update
     * @param newPassword1 the new password to set
     * @param newPassword2 the confirmation of the new password
     * @param passwordReset whether to reset the password
     * @param reminderQueryQuestion the new security question
     * @param reminderQueryAnswer the new answer to the security question
     * @param screenName the new screen name
     * @param emailAddress the new email address
     * @param openId the new OpenID
     * @param languageId the new language preference
     * @param timeZoneId the new time zone preference
     * @param greeting the new greeting message
     * @param comments additional comments or administrative notes
     * @param firstName the user's first name
     * @param middleName the user's middle name
     * @param lastName the user's last name
     * @param prefixId the prefix ID
     * @param suffixId the suffix ID
     * @param male the gender of the user
     * @param birthdayMonth the month of birth
     * @param birthdayDay the day of birth
     * @param birthdayYear the year of birth
     * @param smsSn the new SMS screen name
     * @param aimSn the new AIM screen name
     * @param facebookSn the new Facebook screen name
     * @param icqSn the new ICQ screen name
     * @param jabberSn the new Jabber screen name
     * @param msnSn the new MSN screen name
     * @param mySpaceSn the new MySpace screen name
     * @param skypeSn the new Skype screen name
     * @param twitterSn the new Twitter screen name
     * @param ymSn the new YM screen name
     * @param jobTitle the new job title
     * @param groupIds the new group IDs to assign
     * @param organizationIds the new organization IDs to assign
     * @param roleIds the new role IDs to assign
     * @param userGroupRoles the new user group roles to assign
     * @param userGroupIds the new user group IDs to assign
     * @param addresses the new addresses to associate
     * @param emailAddresses the new email addresses to associate
     * @param phones the new phone numbers to associate
     * @param websites the new websites to associate
     * @param announcementsDelivers the new announcements delivery preferences
     * @param serviceContext the context of the service call
     * @param passwordPolicy the ID of the password policy to apply
     * @param systemUserExtended additional extended user information
     * @return User the updated user object
     *
     * @AIGeneratedComment.
     */
    public User updateUser(long userId, java.lang.String oldPassword, java.lang.String newPassword1, java.lang.String newPassword2,
            boolean passwordReset, java.lang.String reminderQueryQuestion, java.lang.String reminderQueryAnswer, java.lang.String screenName,
            java.lang.String emailAddress, java.lang.String openId, java.lang.String languageId, java.lang.String timeZoneId,
            java.lang.String greeting, java.lang.String comments, java.lang.String firstName, java.lang.String middleName, java.lang.String lastName,
            int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, java.lang.String smsSn,
            java.lang.String aimSn, java.lang.String facebookSn, java.lang.String icqSn, java.lang.String jabberSn, java.lang.String msnSn,
            java.lang.String mySpaceSn, java.lang.String skypeSn, java.lang.String twitterSn, java.lang.String ymSn, java.lang.String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, java.util.List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles,
            long[] userGroupIds, java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended)
            throws SystemException
    {
        try
        {
            User user = null;
            user = UserLocalServiceUtil.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion,
                    reminderQueryAnswer, screenName, emailAddress, false, new byte[]{}, languageId, timeZoneId, greeting, comments, firstName,
                    middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn,
                    twitterSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, serviceContext);
            // addresses, emailAddresses, phones, websites, announcementsDelivers
            PasswordPolicyRelLocalServiceUtil.deletePasswordPolicyRel(User.class.getName(), user.getUserId());
            if (passwordPolicy != 0)
            {
                PasswordPolicyRelLocalServiceUtil.addPasswordPolicyRel(passwordPolicy, User.class.getName(), user.getUserId());
            }
            // update roles....
            RoleLocalServiceUtil.unsetUserRoles(userId, user.getRoleIds());
            if (roleIds != null)
            {
                RoleLocalServiceUtil.addUserRoles(userId, roleIds);
            }
            // update groups....
            GroupLocalServiceUtil.unsetUserGroups(userId, user.getGroupIds());
            if (groupIds != null)
            {
                GroupLocalServiceUtil.addUserGroups(userId, groupIds);
            }
            updateAddresses(user, Contact.class.getName(), user.getContactId(), addresses, serviceContext);
            updateEmailAddresses(user.getUserId(), Contact.class.getName(), user.getContactId(), emailAddresses, serviceContext);
            updatePhones(user.getUserId(), Contact.class.getName(), user.getContactId(), phones, serviceContext);
            updateWebsites(user.getUserId(), Contact.class.getName(), user.getContactId(), websites, serviceContext);
            systemUserExtended.setUserId(user.getUserId());
            try
            {
                updateSystemUserExtended(systemUserExtended);
            }
            catch (Exception e)
            {
                throw e;
            }
            return user;
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Updates the account details of the user specified by the userId. It allows for
     * updating password, personal and contact details, as well as user's group and
     * organization associations. This method is intended to be used for user account
     * management within the system.
     *
     * @param userId the ID of the user whose account is to be updated
     * @param oldPassword the current password of the user for verification
     * @param newPassword1 the new password to set for the user
     * @param newPassword2 the confirmation of the new password
     * @param passwordReset a flag indicating whether the password should be reset
     * @param reminderQueryQuestion the new security question for account recovery
     * @param reminderQueryAnswer the new answer to the security question
     * @param screenName the new screen name for the user
     * @param emailAddress the new email address for the user
     * @param openId the new OpenID for the user
     * @param languageId the new language preference for the user
     * @param timeZoneId the new time zone preference for the user
     * @param greeting the new greeting message to set for the user
     * @param comments any comments or notes to associate with the user
     * @param firstName the user's first name
     * @param middleName the user's middle name
     * @param lastName the user's last name
     * @param prefixId the prefix ID for the user's name
     * @param suffixId the suffix ID for the user's name
     * @param male the gender of the user
     * @param birthdayMonth the user's birth month
     * @param birthdayDay the user's birth day
     * @param birthdayYear the user's birth year
     * @param smsSn the new SMS screen name for the user
     * @param aimSn the new AIM screen name for the user
     * @param facebookSn the new Facebook screen name for the user
     * @param icqSn the new ICQ screen name for the user
     * @param jabberSn the new Jabber screen name for the user
     * @param msnSn the new MSN screen name for the user
     * @param mySpaceSn the new MySpace screen name for the user
     * @param skypeSn the new Skype screen name for the user
     * @param twitterSn the new Twitter screen name for the user
     * @param ymSn the new Yahoo Messenger screen name for the user
     * @param jobTitle the new job title for the user
     * @param groupIds the new group IDs to associate with the user
     * @param organizationIds the new organization IDs to associate with the user
     * @param roleIds the new role IDs to assign to the user
     * @param userGroupRoles the new list of user group roles to assign to the user
     * @param userGroupIds the new user group IDs to associate with the user
     * @param addresses the new list of addresses for the user
     * @param emailAddresses the new list of email addresses for the user
     * @param phones the new list of phone numbers for the user
     * @param websites the new list of websites associated with the user
     * @param announcementsDelivers the new list of announcement delivery preferences for
     *            the user
     * @param serviceContext the service context to apply
     * @param passwordPolicy the password policy ID to apply to the new password
     * @param systemUserExtended additional extended information for the system user
     * @return User the updated user object
     *
     * @AIGeneratedComment.
     */
    public User updateMyAccount(long userId, java.lang.String oldPassword, java.lang.String newPassword1, java.lang.String newPassword2,
            boolean passwordReset, java.lang.String reminderQueryQuestion, java.lang.String reminderQueryAnswer, java.lang.String screenName,
            java.lang.String emailAddress, java.lang.String openId, java.lang.String languageId, java.lang.String timeZoneId,
            java.lang.String greeting, java.lang.String comments, java.lang.String firstName, java.lang.String middleName, java.lang.String lastName,
            int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, java.lang.String smsSn,
            java.lang.String aimSn, java.lang.String facebookSn, java.lang.String icqSn, java.lang.String jabberSn, java.lang.String msnSn,
            java.lang.String mySpaceSn, java.lang.String skypeSn, java.lang.String twitterSn, java.lang.String ymSn, java.lang.String jobTitle,
            long[] groupIds, long[] organizationIds, long[] roleIds, java.util.List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles,
            long[] userGroupIds, java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended)
            throws SystemException
    {
        try
        {
            User user = UserLocalServiceUtil.getUser(userId);
            user = UserLocalServiceUtil.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion,
                    reminderQueryAnswer, screenName, emailAddress, false, new byte[]{}, languageId, timeZoneId, greeting, comments, firstName,
                    middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, facebookSn, jabberSn, skypeSn,
                    twitterSn, jobTitle, user.getGroupIds(), organizationIds, user.getRoleIds(), userGroupRoles, user.getUserGroupIds(),
                    serviceContext);
            // addresses, emailAddresses, phones, websites, announcementsDelivers
            updateAddresses(user, Contact.class.getName(), user.getContactId(), addresses, serviceContext);
            updateEmailAddresses(user.getUserId(), Contact.class.getName(), user.getContactId(), emailAddresses, serviceContext);
            updatePhones(user.getUserId(), Contact.class.getName(), user.getContactId(), phones, serviceContext);
            updateWebsites(user.getUserId(), Contact.class.getName(), user.getContactId(), websites, serviceContext);
            systemUserExtended.setUserId(user.getUserId());
            PasswordPolicyRelLocalServiceUtil.deletePasswordPolicyRel(User.class.getName(), user.getUserId());
            if (passwordPolicy != 0)
            {
                PasswordPolicyRelLocalServiceUtil.addPasswordPolicyRel(passwordPolicy, User.class.getName(), user.getUserId());
            }
            try
            {
                updateSystemUserExtended(systemUserExtended);
            }
            catch (Exception e)
            {
                throw e;
            }
            return user;
        }
        catch (Exception ex)
        {
            throw new SystemException(ex);
        }
    }


    /**
     * Deletes a user from the system based on the user ID provided. This method is
     * responsible for the complete removal of a user's data from the system, ensuring
     * that all related records are also deleted.
     *
     * @param userId The ID of the user to be deleted.
     * @throws PortalException If a portal-specific error occurs during the deletion
     *             process.
     * @throws SystemException If a system-level error occurs preventing the deletion.
     *
     * @AIGeneratedComment.
     */
    public void deleteUser(long userId) throws PortalException, SystemException
    {
        User user = UserLocalServiceUtil.getUserById(userId);
        UserLocalServiceUtil.deleteUser(userId);
        try
        {
            deleteSystemUserExtended(userId);
            UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
            ActionLogLocalServiceUtil.addActionLog(userThreadObject.getUser().getScreenName(), 3, (Object) user);
        }
        catch (Exception e)
        {
        }
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("LIFERAY.DATATABLEVIEWPREFERENCES.DELETE_BY_USERID");
            query = query.replace("${USERID}", String.valueOf(userId));
            CustomQueryLocalServiceUtil.queryExecute(query, null);
        }
        catch (Exception e)
        {
        }
    }


    /**
     * Updates the set of addresses associated with a user or an entity. This method is
     * used to manage the addresses linked to a user profile or any classifiable entity,
     * enabling the addition, removal, or update of address records.
     *
     * @param user The User object whose addresses are being updated.
     * @param className The class name with which the addresses are associated.
     * @param classPK The primary key of the class instance to which the addresses are
     *            linked.
     * @param addresses A list of Address objects representing the addresses to be
     *            updated.
     * @param serviceContext The context of the service operation, including additional
     *            parameters and settings.
     *
     * @AIGeneratedComment.
     */
    public void updateAddresses(User user, String className, long classPK, List<Address> addresses, ServiceContext serviceContext)
            throws PortalException, SystemException
    {
        Set<Long> addressIds = new HashSet<Long>();
        for (Address address : addresses)
        {
            long addressId = address.getAddressId();
            if (addressId <= 0)
            {
                address = createAddress(user, className, classPK, address, serviceContext);
                addressId = address.getAddressId();
            }
            else
            {
                updateAddress(address);
            }
            addressIds.add(addressId);
        }
    }


    /**
     * Updates the details of an existing address record. This private method is utilized
     * by other public methods to perform the update operation on an address record within
     * the system.
     *
     * @param address The Address object containing the updated details.
     *
     * @AIGeneratedComment.
     */
    private void updateAddress(Address address)
    {
        Address updateAddress = AddressLocalServiceUtil.fetchAddress(address.getAddressId());
        updateAddress.setCity(address.getCity());
        updateAddress.setStreet1(address.getStreet1());
        updateAddress.setStreet2(address.getStreet2());
        updateAddress.setStreet3(address.getStreet3());
        updateAddress.setCountryId(address.getCountryId());
        updateAddress.setRegionId(address.getRegionId());
        updateAddress.setZip(address.getZip());
        AddressLocalServiceUtil.updateAddress(updateAddress);
    }


    /**
     * Creates an address record for a user or an entity. This private method is used
     * internally to handle the creation of address records that are associated with a
     * user or a specific classifiable entity.
     *
     * @param user The User object for whom the address is created.
     * @param className The class name with which the address is to be associated.
     * @param classPK The primary key of the class instance to which the address will be
     *            linked.
     * @param address The Address object containing the details of the address to be
     *            created.
     * @param serviceContext The context of the service call, providing additional
     *            information and settings.
     * @return The newly created Address object.
     *
     * @AIGeneratedComment.
     */
    private Address createAddress(User user, String className, long classPK, Address address, ServiceContext serviceContext)
    {
        long addressId = counterLocalService.increment();
        address.setUuid(serviceContext.getUuid());
        address.setCompanyId(user.getCompanyId());
        address.setUserId(user.getUserId());
        address.setUserName(user.getFullName());
        address.setClassNameId(classNameLocalService.getClassNameId(className));
        address.setClassPK(classPK);
        address.setAddressId(addressId);
        return AddressLocalServiceUtil.addAddress(address);
    }


    /**
     * Updates the email addresses associated with a user or an entity. This method is
     * responsible for maintaining the list of email addresses for a user or any
     * classifiable entity, allowing for adding or changing email addresses.
     *
     * @param userid The ID of the user whose email addresses are being updated.
     * @param className The name of the class the email addresses are associated with.
     * @param classPK The primary key of the class instance to which the email addresses
     *            are linked.
     * @param emailAddresses The list of EmailAddress objects to update.
     * @param serviceContext The context of the service operation, including additional
     *            parameters and settings.
     *
     * @AIGeneratedComment.
     */
    public void updateEmailAddresses(long userid, String className, long classPK, List<EmailAddress> emailAddresses, ServiceContext serviceContext)
            throws PortalException, SystemException
    {
        Set<Long> emailAddressIds = new HashSet<Long>();
        for (EmailAddress emailAddress : emailAddresses)
        {
            long emailAddressId = emailAddress.getEmailAddressId();
            String address = emailAddress.getAddress();
            int typeId = (int) emailAddress.getTypeId();
            boolean primary = emailAddress.isPrimary();
            if (emailAddressId <= 0)
            {
                emailAddress = EmailAddressLocalServiceUtil.addEmailAddress(userid, className, classPK, address, typeId, primary, serviceContext);
                emailAddressId = emailAddress.getEmailAddressId();
            }
            else
            {
                EmailAddressLocalServiceUtil.updateEmailAddress(emailAddressId, address, typeId, primary);
            }
            emailAddressIds.add(emailAddressId);
        }
    }


    /**
     * Updates the phone information for a given user or entity. This method allows for
     * the addition or modification of phone numbers associated with a user or a specific
     * classifiable entity within the system.
     *
     * @param userid The user ID for whom the phone list is to be updated.
     * @param className The class name with which the phone numbers are to be associated.
     * @param classPK The primary key of the class instance to which the phone numbers
     *            will be linked.
     * @param phones A list of Phone objects representing the phone numbers to be updated.
     * @param serviceContext The context of the service call, providing additional
     *            information and settings.
     *
     * @AIGeneratedComment.
     */
    public void updatePhones(long userid, String className, long classPK, List<Phone> phones, ServiceContext serviceContext)
            throws PortalException, SystemException
    {
        Set<Long> phoneIds = new HashSet<Long>();
        for (Phone phone : phones)
        {
            long phoneId = phone.getPhoneId();
            String number = phone.getNumber();
            String extension = phone.getExtension();
            int typeId = (int) phone.getTypeId();
            boolean primary = phone.isPrimary();
            if (phoneId <= 0)
            {
                phone = PhoneLocalServiceUtil.addPhone(userid, className, classPK, number, extension, typeId, primary, serviceContext);
                phoneId = phone.getPhoneId();
            }
            else
            {
                PhoneLocalServiceUtil.updatePhone(phoneId, number, extension, typeId, primary);
            }
            phoneIds.add(phoneId);
        }
    }


    /**
     * Updates the list of websites associated with a user or an entity. This method
     * handles the association of website URLs to a user profile or any other classifiable
     * entity within the system.
     *
     * @param userId The ID of the user whose websites are being updated.
     * @param className The name of the class the websites are associated with.
     * @param classPK The primary key of the class instance to which the websites are
     *            linked.
     * @param websites The list of Website objects to associate.
     * @param serviceContext The context of the service call, containing additional
     *            parameters and settings.
     *
     * @AIGeneratedComment.
     */
    public void updateWebsites(long userId, String className, long classPK, List<Website> websites, ServiceContext serviceContext)
            throws PortalException, SystemException
    {
        Set<Long> websiteIds = new HashSet<Long>();
        for (Website website : websites)
        {
            long websiteId = website.getWebsiteId();
            String url = website.getUrl();
            int typeId = (int) website.getTypeId();
            boolean primary = website.isPrimary();
            if (websiteId <= 0)
            {
                website = WebsiteLocalServiceUtil.addWebsite(userId, className, classPK, url, typeId, primary, serviceContext);
                websiteId = website.getWebsiteId();
            }
            else
            {
                WebsiteLocalServiceUtil.updateWebsite(websiteId, url, typeId, primary);
            }
            websiteIds.add(websiteId);
        }
    }


    /**
     * Retrieves extended system user details by a unique device token. This method is
     * typically used for identifying users in systems that support device-based
     * authentication or tracking.
     *
     * @param deviceToken The unique token associated with the user's device.
     * @return The SystemUserExtended object that contains the user's extended
     *         information.
     * @throws NoSuchSystemUserExtendedException If the device token does not correspond
     *             to any user.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public SystemUserExtended getSystemUserExtendedByDeviceToken(String deviceToken) throws NoSuchSystemUserExtendedException, SystemException
    {
        return systemUserExtendedPersistence.findByDeviceToken(deviceToken, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves the extended system user details based on the mobile number provided.
     * This method is used to fetch additional user information that is not typically
     * stored in the standard user profile.
     *
     * @param mobileNumber The mobile number associated with the system user's extended
     *            profile.
     * @return The SystemUserExtended object containing additional user details.
     * @throws NoSuchSystemUserExtendedException If no user is found with the given mobile
     *             number.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public SystemUserExtended getSystemUserExtendedByMobileNumber(long mobileNumber) throws NoSuchSystemUserExtendedException, SystemException
    {
        return systemUserExtendedPersistence.findByMobileNumber(mobileNumber, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Sends an email to the user with the provided password information. This method
     * composes an email message with the user's credentials and utilizes the email
     * service to dispatch it. It is typically used in scenarios such as account creation
     * or password reset.
     *
     * @param user The User object representing the recipient of the email.
     * @param password The password to include in the email content.
     * @throws IOException If an I/O error occurs when creating the email message.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    protected void sendEmail(User user, String password) throws IOException, PortalException, SystemException
    {
        if (!PrefsPropsUtil.getBoolean(user.getCompanyId(), PropsKeys.ADMIN_EMAIL_USER_ADDED_ENABLED))
        {
            return;
        }
        long companyId = user.getCompanyId();
        Company company = CompanyLocalServiceUtil.getCompany(companyId);
        String fromName = PrefsPropsUtil.getString(companyId, PropsKeys.ADMIN_EMAIL_FROM_NAME);
        String fromAddress = PrefsPropsUtil.getString(companyId, PropsKeys.ADMIN_EMAIL_FROM_ADDRESS);
        String toName = user.getFullName();
        String toAddress = user.getEmailAddress();
        String subject = PrefsPropsUtil.getContent(companyId, PropsKeys.ADMIN_EMAIL_USER_ADDED_SUBJECT);
        String body = PrefsPropsUtil.getContent(companyId, PropsKeys.ADMIN_EMAIL_USER_ADDED_BODY);
        subject = StringUtil.replace(subject,
                new String[]{"[$FROM_ADDRESS$]", "[$FROM_NAME$]", "[$PORTAL_URL$]", "[$TO_ADDRESS$]", "[$TO_NAME$]", "[$USER_ID$]",
                        "[$USER_PASSWORD$]", "[$USER_SCREENNAME$]"},
                new String[]{fromAddress, fromName, company.getVirtualHostname(), toAddress, toName, String.valueOf(user.getUserId()), password,
                        user.getScreenName()});
        body = StringUtil.replace(body,
                new String[]{"[$FROM_ADDRESS$]", "[$FROM_NAME$]", "[$PORTAL_URL$]", "[$TO_ADDRESS$]", "[$TO_NAME$]", "[$USER_ID$]",
                        "[$USER_PASSWORD$]", "[$USER_SCREENNAME$]"},
                new String[]{fromAddress, fromName, company.getVirtualHostname(), toAddress, toName, String.valueOf(user.getUserId()), password,
                        user.getScreenName()});
        InternetAddress from = new InternetAddress(fromAddress, fromName);
        InternetAddress to = new InternetAddress(toAddress, toName);
        MailMessage message = new MailMessage(from, to, subject, body, true);
        MailServiceUtil.sendEmail(message);
    }
}
