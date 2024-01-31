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
import com.alepo.se.extension.exception.*;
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


    public User addUser(long creatorId, long companyId, boolean autoPassword, String password1, String password2, boolean autoScreenName,
            String screenName, String emailAddress, String openId, java.util.Locale locale, String languageId, String timeZoneId, String firstName,
            String middleName, String lastName, int prefixId, int suffixId, boolean male, int birthdayMonth, int birthdayDay, int birthdayYear,
            String jobTitle, long[] groupIds, long[] organizationIds, long[] roleIds, long[] userGroupIds, boolean sendEmail, List<Address> addresses,
            List<EmailAddress> emailAddresses, List<Phone> phones, List<Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended) throws SystemException;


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


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SystemUserExtended getSystemUserExtendedByDeviceToken(String deviceToken) throws NoSuchSystemUserExtendedException, SystemException;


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


    public void updateAddresses(long userId, String className, long classPK, List<Address> addresses, ServiceContext serviceContext)
            throws PortalException, SystemException;


    public void updateEmailAddresses(long userid, String className, long classPK, List<EmailAddress> emailAddresses, ServiceContext serviceContext)
            throws PortalException, SystemException;


    public User updateMyAccount(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId, String languageId,
            String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName, int prefixId, int suffixId,
            boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn, String facebookSn, String icqSn,
            String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn, String jobTitle, long[] groupIds,
            long[] organizationIds, long[] roleIds, List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            List<Address> addresses, List<EmailAddress> emailAddresses, List<Phone> phones, List<Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended) throws SystemException;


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


    public User updateUser(long userId, String oldPassword, String newPassword1, String newPassword2, boolean passwordReset,
            String reminderQueryQuestion, String reminderQueryAnswer, String screenName, String emailAddress, String openId, String languageId,
            String timeZoneId, String greeting, String comments, String firstName, String middleName, String lastName, int prefixId, int suffixId,
            boolean male, int birthdayMonth, int birthdayDay, int birthdayYear, String smsSn, String aimSn, String facebookSn, String icqSn,
            String jabberSn, String msnSn, String mySpaceSn, String skypeSn, String twitterSn, String ymSn, String jobTitle, long[] groupIds,
            long[] organizationIds, long[] roleIds, List<com.liferay.portal.kernel.model.UserGroupRole> userGroupRoles, long[] userGroupIds,
            List<Address> addresses, List<EmailAddress> emailAddresses, List<Phone> phones, List<Website> websites,
            List<com.liferay.announcements.kernel.model.AnnouncementsDelivery> announcementsDelivers, ServiceContext serviceContext,
            long passwordPolicy, SystemUserExtended systemUserExtended) throws SystemException;


    public void updateWebsites(long userId, String className, long classPK, List<Website> websites, ServiceContext serviceContext)
            throws PortalException, SystemException;
}