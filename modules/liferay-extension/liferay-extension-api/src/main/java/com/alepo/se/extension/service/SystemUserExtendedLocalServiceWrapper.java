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

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SystemUserExtendedLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtendedLocalService
 * @generated
 */
public class SystemUserExtendedLocalServiceWrapper implements ServiceWrapper<SystemUserExtendedLocalService>, SystemUserExtendedLocalService
{

    public SystemUserExtendedLocalServiceWrapper(SystemUserExtendedLocalService systemUserExtendedLocalService)
    {
        _systemUserExtendedLocalService = systemUserExtendedLocalService;
    }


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
    @Override
    public com.alepo.se.extension.model.SystemUserExtended addSystemUserExtended(com.alepo.se.extension.model.SystemUserExtended systemUserExtended)
    {
        return _systemUserExtendedLocalService.addSystemUserExtended(systemUserExtended);
    }


    @Override
    public com.liferay.portal.kernel.model.User addUser(long creatorId, long companyId, boolean autoPassword, String password1, String password2,
            boolean autoScreenName, String screenName, String emailAddress, String openId, java.util.Locale locale, String languageId,
            String timeZoneId, String firstName, String middleName, String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth,
            int birthdayDay, int birthdayYear, String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds,
            boolean sendEmail, java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy,
            com.alepo.se.extension.model.SystemUserExtended systemUserExtended) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemUserExtendedLocalService.addUser(creatorId, companyId, autoPassword, password1, password2, autoScreenName, screenName,
                emailAddress, openId, locale, languageId, timeZoneId, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth,
                birthdayDay, birthdayYear, jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, addresses, emailAddresses, phones,
                websites, announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended);
    }


    @Override
    public com.liferay.portal.kernel.model.User addUser(long creatorId, long companyId, boolean autoPassword, String password1, String password2,
            boolean autoScreenName, String screenName, String emailAddress, String openId, java.util.Locale locale, String languageId,
            String timeZoneId, String firstName, String middleName, String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth,
            int birthdayDay, int birthdayYear, String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds,
            boolean sendEmail, java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy,
            com.alepo.se.extension.model.SystemUserExtended systemUserExtended, boolean keycloakRequest)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemUserExtendedLocalService.addUser(creatorId, companyId, autoPassword, password1, password2, autoScreenName, screenName,
                emailAddress, openId, locale, languageId, timeZoneId, firstName, middleName, lastName, prefixId, suffixId, male, birthdayMonth,
                birthdayDay, birthdayYear, jobTitle, groupIds, organizationIds, roleIds, userGroupIds, sendEmail, addresses, emailAddresses, phones,
                websites, announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended, keycloakRequest);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemUserExtendedLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new system user extended with the primary key. Does not add the system
     * user extended to the database.
     *
     * @param userId the primary key for the new system user extended
     * @return the new system user extended
     */
    @Override
    public com.alepo.se.extension.model.SystemUserExtended createSystemUserExtended(long userId)
    {
        return _systemUserExtendedLocalService.createSystemUserExtended(userId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemUserExtendedLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.extension.model.SystemUserExtended deleteSystemUserExtended(long userId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemUserExtendedLocalService.deleteSystemUserExtended(userId);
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
    @Override
    public com.alepo.se.extension.model.SystemUserExtended deleteSystemUserExtended(
            com.alepo.se.extension.model.SystemUserExtended systemUserExtended)
    {
        return _systemUserExtendedLocalService.deleteSystemUserExtended(systemUserExtended);
    }


    @Override
    public void deleteUser(long userId)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _systemUserExtendedLocalService.deleteUser(userId);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _systemUserExtendedLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _systemUserExtendedLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _systemUserExtendedLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _systemUserExtendedLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _systemUserExtendedLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _systemUserExtendedLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _systemUserExtendedLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.SystemUserExtended fetchSystemUserExtended(long userId)
    {
        return _systemUserExtendedLocalService.fetchSystemUserExtended(userId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _systemUserExtendedLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _systemUserExtendedLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _systemUserExtendedLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemUserExtendedLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the system user extended with the primary key.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended
     * @throws PortalException if a system user extended with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.extension.model.SystemUserExtended getSystemUserExtended(long userId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemUserExtendedLocalService.getSystemUserExtended(userId);
    }


    @Override
    public com.alepo.se.extension.model.SystemUserExtended getSystemUserExtendedByDeviceToken(String deviceToken)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException, com.liferay.portal.kernel.exception.SystemException
    {
        return _systemUserExtendedLocalService.getSystemUserExtendedByDeviceToken(deviceToken);
    }


    @Override
    public com.alepo.se.extension.model.SystemUserExtended getSystemUserExtendedByMobileNumber(long mobileNumber)
            throws com.alepo.se.extension.exception.NoSuchSystemUserExtendedException, com.liferay.portal.kernel.exception.SystemException
    {
        return _systemUserExtendedLocalService.getSystemUserExtendedByMobileNumber(mobileNumber);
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
    @Override
    public java.util.List<com.alepo.se.extension.model.SystemUserExtended> getSystemUserExtendeds(int start, int end)
    {
        return _systemUserExtendedLocalService.getSystemUserExtendeds(start, end);
    }


    /**
     * Returns the number of system user extendeds.
     *
     * @return the number of system user extendeds
     */
    @Override
    public int getSystemUserExtendedsCount()
    {
        return _systemUserExtendedLocalService.getSystemUserExtendedsCount();
    }


    @Override
    public void updateAddresses(User user, String className, long classPK, java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _systemUserExtendedLocalService.updateAddresses(user, className, classPK, addresses, serviceContext);
    }


    @Override
    public void updateEmailAddresses(long userid, String className, long classPK,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _systemUserExtendedLocalService.updateEmailAddresses(userid, className, classPK, emailAddresses, serviceContext);
    }


    @Override
    public com.liferay.portal.kernel.model.User updateMyAccount(long userId, String oldPassword, String newPassword1, String newPassword2,
            boolean passwordReset, String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId,
            String languageId, String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName,
            int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn,
            String facebookSn, String icqSn, String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds,
            java.util.List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy,
            com.alepo.se.extension.model.SystemUserExtended systemUserExtended) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemUserExtendedLocalService.updateMyAccount(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion,
                reminderQueryAnswer, screenName, emailAddress, openId, languageId, timeZoneId, greeting, comments, firstName, middleName, lastName,
                prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn, icqSn, jabberSn, msnSn, mySpaceSn,
                skypeSn, twitterSn, ymSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, addresses, emailAddresses,
                phones, websites, announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended);
    }


    @Override
    public void updatePhones(long userid, String className, long classPK, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _systemUserExtendedLocalService.updatePhones(userid, className, classPK, phones, serviceContext);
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
    @Override
    public com.alepo.se.extension.model.SystemUserExtended updateSystemUserExtended(
            com.alepo.se.extension.model.SystemUserExtended systemUserExtended)
    {
        return _systemUserExtendedLocalService.updateSystemUserExtended(systemUserExtended);
    }


    @Override
    public com.liferay.portal.kernel.model.User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2,
            boolean passwordReset, String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId,
            String languageId, String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName,
            int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn,
            String facebookSn, String icqSn, String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds,
            java.util.List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            java.util.List<com.liferay.portal.kernel.model.Address> addresses,
            java.util.List<com.liferay.portal.kernel.model.EmailAddress> emailAddresses, java.util.List<com.liferay.portal.kernel.model.Phone> phones,
            java.util.List<com.liferay.portal.kernel.model.Website> websites,
            java.util.List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers,
            com.liferay.portal.kernel.service.ServiceContext serviceContext, long passwordPolicy,
            com.alepo.se.extension.model.SystemUserExtended systemUserExtended) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _systemUserExtendedLocalService.updateUser(userId, oldPassword, newPassword1, newPassword2, passwordReset, reminderQueryQuestion,
                reminderQueryAnswer, screenName, emailAddress, openId, languageId, timeZoneId, greeting, comments, firstName, middleName, lastName,
                prefixId, suffixId, male, birthdayMonth, birthdayDay, birthdayYear, smsSn, aimSn, facebookSn, icqSn, jabberSn, msnSn, mySpaceSn,
                skypeSn, twitterSn, ymSn, jobTitle, groupIds, organizationIds, roleIds, userGroupRoles, userGroupIds, addresses, emailAddresses,
                phones, websites, announcementsDelivers, serviceContext, passwordPolicy, systemUserExtended);
    }


    @Override
    public void updateWebsites(long userId, String className, long classPK, java.util.List<com.liferay.portal.kernel.model.Website> websites,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _systemUserExtendedLocalService.updateWebsites(userId, className, classPK, websites, serviceContext);
    }


    @Override
    public SystemUserExtendedLocalService getWrappedService()
    {
        return _systemUserExtendedLocalService;
    }


    @Override
    public void setWrappedService(SystemUserExtendedLocalService systemUserExtendedLocalService)
    {
        _systemUserExtendedLocalService = systemUserExtendedLocalService;
    }

    private SystemUserExtendedLocalService _systemUserExtendedLocalService;
}