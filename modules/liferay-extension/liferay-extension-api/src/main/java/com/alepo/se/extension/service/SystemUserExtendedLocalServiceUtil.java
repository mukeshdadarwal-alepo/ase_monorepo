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

import com.alepo.se.extension.model.SystemUserExtended;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;


/**
 * Provides the local service utility for SystemUserExtended. This utility wraps
 * <code>com.alepo.se.extension.service.impl.SystemUserExtendedLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtendedLocalService
 * @generated
 */
public class SystemUserExtendedLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.extension.service.impl.SystemUserExtendedLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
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
    public static SystemUserExtended addSystemUserExtended(SystemUserExtended systemUserExtended)
    {
        return getService().addSystemUserExtended(systemUserExtended);
    }


    public static com.liferay.portal.kernel.model.User addUser(long creatorId, long companyId, boolean autoPassword, String password1,
            String password2, boolean autoScreenName, String screenName, String emailAddress, String openId, java.util.Locale locale,
            String languageId, String timeZoneId, String firstName, String middleName, String lastName, int prefixId, int suffixId, boolean male,
            int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds,
            long[] userGroupIds, boolean sendEmail, List<com.liferay.portal.kernel.model.Address> addresses,
            List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, List<com.liferay.portal.kernel.model.Phone> phones,
            List<com.liferay.portal.kernel.model.Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended)
            throws SystemException
    {
        return getService().addUser(creatorId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress, openId,
                locale, languageId, timeZoneId, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, addresses, emailAddresses, phones, websites,
                announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended);
    }


    public static com.liferay.portal.kernel.model.User addUser(long creatorId, long companyId, boolean autoPassword, String password1,
            String password2, boolean autoScreenName, String screenName, String emailAddress, String openId, java.util.Locale locale,
            String languageId, String timeZoneId, String firstName, String middleName, String lastName, int prefixId, int suffixId, boolean male,
            int birthdayMonth, int birthdayDay, int birthdayYear, String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds,
            long[] userGroupIds, boolean sendEmail, List<com.liferay.portal.kernel.model.Address> addresses,
            List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, List<com.liferay.portal.kernel.model.Phone> phones,
            List<com.liferay.portal.kernel.model.Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended,
            boolean keycloakRequest) throws SystemException
    {
        return getService().addUser(creatorId, companyId, autoPassword, password1, password2, autoScreenName, screenName, emailAddress, openId,
                locale, languageId, timeZoneId, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear,
                jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, addresses, emailAddresses, phones, websites,
                announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended, keycloakRequest);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new system user extended with the primary key. Does not add the system
     * user extended to the database.
     *
     * @param userId the primary key for the new system user extended
     * @return the new system user extended
     */
    public static SystemUserExtended createSystemUserExtended(long userId)
    {
        return getService().createSystemUserExtended(userId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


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
    public static SystemUserExtended deleteSystemUserExtended(long userId) throws PortalException
    {
        return getService().deleteSystemUserExtended(userId);
    }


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
    public static SystemUserExtended deleteSystemUserExtended(SystemUserExtended systemUserExtended)
    {
        return getService().deleteSystemUserExtended(systemUserExtended);
    }


    public static void deleteUser(long userId) throws PortalException, SystemException
    {
        getService().deleteUser(userId);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static SystemUserExtended fetchSystemUserExtended(long userId)
    {
        return getService().fetchSystemUserExtended(userId);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the system user extended with the primary key.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended
     * @throws PortalException if a system user extended with the primary key could not be
     *             found
     */
    public static SystemUserExtended getSystemUserExtended(long userId) throws PortalException
    {
        return getService().getSystemUserExtended(userId);
    }


    public static SystemUserExtended getSystemUserExtendedByDeviceToken(String deviceToken)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException, SystemException
    {
        return getService().getSystemUserExtendedByDeviceToken(deviceToken);
    }


    public static SystemUserExtended getSystemUserExtendedByMobileNumber(long mobileNumber)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException, SystemException
    {
        return getService().getSystemUserExtendedByMobileNumber(mobileNumber);
    }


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
    public static List<SystemUserExtended> getSystemUserExtendeds(int start, int end)
    {
        return getService().getSystemUserExtendeds(start, end);
    }


    /**
     * Returns the number of system user extendeds.
     *
     * @return the number of system user extendeds
     */
    public static int getSystemUserExtendedsCount()
    {
        return getService().getSystemUserExtendedsCount();
    }


    public static void updateAddresses(User user, String className, long classPK, List<com.liferay.portal.kernel.model.Address> addresses,
            com.liferay.portal.kernel.service.ServiceContext serviceContext) throws PortalException, SystemException
    {
        getService().updateAddresses(user, className, classPK, addresses, serviceContext);
    }


    public static void updateEmailAddresses(long userid, String className, long classPK,
            List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws PortalException, SystemException
    {
        getService().updateEmailAddresses(userid, className, classPK, emailAddresses, serviceContext);
    }


    public static com.liferay.portal.kernel.model.User updateMyAccount(long userId, String oldPassword, String newPassword1, String newPassword2,
            boolean passwordReset, String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId,
            String languageId, String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName,
            int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn,
            String facebookSn, String icqSn, String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds,
            List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            List<com.liferay.portal.kernel.model.Address> addresses, List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses,
            List<com.liferay.portal.kernel.model.Phone> phones, List<com.liferay.portal.kernel.model.Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended)
            throws SystemException
    {
        return getService().updateMyAccount(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion,
                reminderQueryAnswer, screenName, emailAddress, openId, languageId, timeZoneId, greeting, comments, firstName, middleName, lastName,
                prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn, icqSn, jabberSn, msnSn, mySpaceSn,
                skypeSn, twitterSn, ymSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, addresses, emailAddresses,
                phones, websites, announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended);
    }


    public static void updatePhones(long userid, String className, long classPK, List<com.liferay.portal.kernel.model.Phone> phones,
            com.liferay.portal.kernel.service.ServiceContext serviceContext) throws PortalException, SystemException
    {
        getService().updatePhones(userid, className, classPK, phones, serviceContext);
    }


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
    public static SystemUserExtended updateSystemUserExtended(SystemUserExtended systemUserExtended)
    {
        return getService().updateSystemUserExtended(systemUserExtended);
    }


    public static com.liferay.portal.kernel.model.User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2,
            boolean passwordReset, String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId,
            String languageId, String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName,
            int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn,
            String facebookSn, String icqSn, String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds,
            List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            List<com.liferay.portal.kernel.model.Address> addresses, List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses,
            List<com.liferay.portal.kernel.model.Phone> phones, List<com.liferay.portal.kernel.model.Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy, SystemUserExtended systemUserExtended)
            throws SystemException
    {
        return getService().updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion, reminderQueryAnswer,
                screenName, emailAddress, openId, languageId, timeZoneId, greeting, comments, firstName, middleName, lastName, prefixId, suffixId,
                male, birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn, icqSn, jabberSn, msnSn, mySpaceSn, skypeSn, twitterSn, ymSn,
                jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, addresses, emailAddresses, phones, websites,
                announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended);
    }


    public static void updateWebsites(long userId, String className, long classPK, List<com.liferay.portal.kernel.model.Website> websites,
            com.liferay.portal.kernel.service.ServiceContext serviceContext) throws PortalException, SystemException
    {
        getService().updateWebsites(userId, className, classPK, websites, serviceContext);
    }


    public static SystemUserExtendedLocalService getService()
    {
        return _service;
    }

    private static volatile SystemUserExtendedLocalService _service;
}