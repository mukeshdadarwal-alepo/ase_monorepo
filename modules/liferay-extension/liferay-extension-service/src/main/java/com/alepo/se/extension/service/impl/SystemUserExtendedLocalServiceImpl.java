/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.extension.service.impl;

import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.base.SystemUserExtendedLocalServiceBaseImpl;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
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
 * The implementation of the system user extended local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.extension.service.SystemUserExtendedLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtendedLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.extension.model.SystemUserExtended", service = AopService.class)
public class SystemUserExtendedLocalServiceImpl extends SystemUserExtendedLocalServiceBaseImpl
{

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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.SystemUserExtendedLocalService#addUser(long,
     * long, boolean, java.lang.String, java.lang.String, boolean, java.lang.String,
     * java.lang.String, java.lang.String, java.util.Locale, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int,
     * boolean, int, int, int, java.lang.String, long[], long[], long[], long[], boolean,
     * java.util.List, java.util.List, java.util.List, java.util.List, java.util.List,
     * com.liferay.portal.service.ServiceContext, long,
     * com.alepo.product.ase.model.SystemUserExtended)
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


    /*
     * Updates the system user.
     * 
     * @see com.alepo.product.ase.service.SystemUserExtendedLocalService#updateUser(long,
     * java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, int, int, boolean, int, int,
     * int, java.lang.String, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, long[], long[], long[],
     * java.util.List, long[], java.util.List, java.util.List, java.util.List,
     * java.util.List, java.util.List, com.liferay.portal.service.ServiceContext, long,
     * com.alepo.product.ase.model.SystemUserExtended)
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


    /*
     * Updates the system user account.
     * 
     * @see com.alepo.product.ase.service.SystemUserExtendedLocalService#updateMyAccount(
     * long, java.lang.String, java.lang.String, java.lang.String, boolean,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int,
     * boolean, int, int, int, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String,
     * java.lang.String, java.lang.String, java.lang.String, java.lang.String, long[],
     * long[], long[], java.util.List, long[], java.util.List, java.util.List,
     * java.util.List, java.util.List, java.util.List,
     * com.liferay.portal.service.ServiceContext, long,
     * com.alepo.product.ase.model.SystemUserExtended)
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
            String query = "DELETE FROM DATATABLEVIEWPREFERENCES WHERE USERID = '[USERID]'";
            query = query.replace("[USERID]", String.valueOf(userId));
            CustomQueryLocalServiceUtil.queryExecute(query, null);
        }
        catch (Exception e)
        {
        }
    }


    /*
     * Updates the system user address.
     * 
     * @see com.alepo.product.ase.service.SystemUserExtendedLocalService#updateAddresses(
     * long, java.lang.String, long, java.util.List)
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


    /*
     * Updates the system user email address.
     * 
     * @see com.alepo.product.ase.service.SystemUserExtendedLocalService#
     * updateEmailAddresses (long, java.lang.String, long, java.util.List)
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


    /*
     * Updates the system user phone number.
     * 
     * @see com.alepo.product.ase.service.SystemUserExtendedLocalService#updatePhones(
     * long, java.lang.String, long, java.util.List)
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


    /*
     * Updates the website.
     * 
     * @see com.alepo.product.ase.service.SystemUserExtendedLocalService#updateWebsites(
     * long, java.lang.String, long, java.util.List)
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


    public SystemUserExtended getSystemUserExtendedByDeviceToken(String deviceToken) throws NoSuchSystemUserExtendedException, SystemException
    {
        return systemUserExtendedPersistence.findByDeviceToken(deviceToken);
    }


    public SystemUserExtended getSystemUserExtendedByMobileNumber(long mobileNumber) throws NoSuchSystemUserExtendedException, SystemException
    {
        return systemUserExtendedPersistence.findByMobileNumber(mobileNumber);
    }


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