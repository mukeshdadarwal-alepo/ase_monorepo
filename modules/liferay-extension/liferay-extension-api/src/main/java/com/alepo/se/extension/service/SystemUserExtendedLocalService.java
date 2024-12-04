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
package com.alepo.se.extension.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.Address;
import com.liferay.portal.kernel.model.EmailAddress;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.model.Phone;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.Website;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for SystemUserExtended. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtendedLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SystemUserExtendedLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.extension.service.impl.SystemUserExtendedLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the system user extended local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SystemUserExtendedLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the system user extended to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemUserExtended the system user extended
     * @return the system user extended that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended);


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
     * @return User the created user instance @AIGeneratedComment.
     */
    public User addUser(long creatorId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, String openId, java.util.Locale locale, String languageId, String timeZoneId, String firstName,
            String middleName, String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, List<Address> addresses,
            List<EmailAddress> emailAddresses, List<Phone> phones, List<Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended) throws SystemException;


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
     * @throws SystemException if there is a system-level error during user
     *             creation @AIGeneratedComment.
     */
    public User addUser(long creatorId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, String openId, java.util.Locale locale, String languageId, String timeZoneId, String firstName,
            String middleName, String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, List<Address> addresses,
            List<EmailAddress> emailAddresses, List<Phone> phones, List<Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended, boolean keycloakRequest) throws SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new system user extended with the primary key. Does not add the system
     * user extended to the database.
     *
     * @param userId the primary key for the new system user extended
     * @return the new system user extended
     */
    @Transactional(enabled = false)
    public SystemUserExtended createSystemUserExtended(long userId);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the system user extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended that was removed
     * @throws PortalException if a system user extended with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public SystemUserExtended deleteSystemUserExtended(long userId) throws PortalException;


    /**
     * Deletes the system user extended from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemUserExtended the system user extended
     * @return the system user extended that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public SystemUserExtended deleteSystemUserExtended(SystemUserExtended systemUserExtended);


    /**
     * Deletes a user from the system based on the user ID provided. This method is
     * responsible for the complete removal of a user's data from the system, ensuring
     * that all related records are also deleted.
     *
     * @param userId The ID of the user to be deleted.
     * @throws PortalException If a portal-specific error occurs during the deletion
     *             process.
     * @throws SystemException If a system-level error occurs preventing the
     *             deletion. @AIGeneratedComment.
     */
    public void deleteUser(long userId) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.extension.model.impl.SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.extension.model.impl.SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SystemUserExtended fetchSystemUserExtended(long userId);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Returns the system user extended with the primary key.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended
     * @throws PortalException if a system user extended with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SystemUserExtended getSystemUserExtended(long userId) throws PortalException;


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
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SystemUserExtended getSystemUserExtendedByDeviceToken(String deviceToken) throws NoSuchSystemUserExtendedException, SystemException;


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
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SystemUserExtended getSystemUserExtendedByMobileNumber(long mobileNumber) throws NoSuchSystemUserExtendedException, SystemException;


    /**
     * Returns a range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.extension.model.impl.SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @return the range of system user extendeds
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SystemUserExtended> getSystemUserExtendeds(int start, int end);


    /**
     * Returns the number of system user extendeds.
     *
     * @return the number of system user extendeds
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSystemUserExtendedsCount();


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
     *            parameters and settings. @AIGeneratedComment.
     */
    public void updateAddresses(User user, String className, long classPK, List<Address> addresses, ServiceContext serviceContext)
            throws PortalException, SystemException;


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
     *            parameters and settings. @AIGeneratedComment.
     */
    public void updateEmailAddresses(long userid, String className, long classPK, List<EmailAddress> emailAddresses, ServiceContext serviceContext)
            throws PortalException, SystemException;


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
     * @return User the updated user object @AIGeneratedComment.
     */
    public User updateMyAccount(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId, String languageId,
            String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName, int prefixId, int suffixId,
            boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn, String facebookSn, String icqSn,
            String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn, String jobTitle, long[] groupIds,
            long[] organizationIds, long[] roleIds, List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            List<Address> addresses, List<EmailAddress> emailAddresses, List<Phone> phones, List<Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended) throws SystemException;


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
     *            information and settings. @AIGeneratedComment.
     */
    public void updatePhones(long userid, String className, long classPK, List<Phone> phones, ServiceContext serviceContext)
            throws PortalException, SystemException;


    /**
     * Updates the system user extended in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemUserExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemUserExtended the system user extended
     * @return the system user extended that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public SystemUserExtended updateSystemUserExtended(SystemUserExtended systemUserExtended);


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
     * @return User the updated user object @AIGeneratedComment.
     */
    public User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId, String languageId,
            String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName, int prefixId, int suffixId,
            boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn, String facebookSn, String icqSn,
            String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn, String jobTitle, long[] groupIds,
            long[] organizationIds, long[] roleIds, List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            List<Address> addresses, List<EmailAddress> emailAddresses, List<Phone> phones, List<Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended) throws SystemException;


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
     *            parameters and settings. @AIGeneratedComment.
     */
    public void updateWebsites(long userId, String className, long classPK, List<Website> websites, ServiceContext serviceContext)
            throws PortalException, SystemException;
}