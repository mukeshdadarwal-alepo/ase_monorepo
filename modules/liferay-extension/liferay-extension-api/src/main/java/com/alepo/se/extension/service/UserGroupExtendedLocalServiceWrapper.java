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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link UserGroupExtendedLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupExtendedLocalService
 * @generated
 */
public class UserGroupExtendedLocalServiceWrapper implements ServiceWrapper<UserGroupExtendedLocalService>, UserGroupExtendedLocalService
{

    public UserGroupExtendedLocalServiceWrapper(UserGroupExtendedLocalService userGroupExtendedLocalService)
    {
        _userGroupExtendedLocalService = userGroupExtendedLocalService;
    }


    /**
     * Adds the user group extended to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupExtended the user group extended
     * @return the user group extended that was added
     */
    @Override
    public com.alepo.se.extension.model.UserGroupExtended addUserGroupExtended(com.alepo.se.extension.model.UserGroupExtended userGroupExtended)
    {
        return _userGroupExtendedLocalService.addUserGroupExtended(userGroupExtended);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupExtendedLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user group extended with the primary key. Does not add the user group
     * extended to the database.
     *
     * @param userGroupId the primary key for the new user group extended
     * @return the new user group extended
     */
    @Override
    public com.alepo.se.extension.model.UserGroupExtended createUserGroupExtended(long userGroupId)
    {
        return _userGroupExtendedLocalService.createUserGroupExtended(userGroupId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupExtendedLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the user group extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended that was removed
     * @throws PortalException if a user group extended with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.extension.model.UserGroupExtended deleteUserGroupExtended(long userGroupId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupExtendedLocalService.deleteUserGroupExtended(userGroupId);
    }


    /**
     * Deletes the user group extended from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupExtended the user group extended
     * @return the user group extended that was removed
     */
    @Override
    public com.alepo.se.extension.model.UserGroupExtended deleteUserGroupExtended(com.alepo.se.extension.model.UserGroupExtended userGroupExtended)
    {
        return _userGroupExtendedLocalService.deleteUserGroupExtended(userGroupExtended);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _userGroupExtendedLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _userGroupExtendedLocalService.dynamicQuery();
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
        return _userGroupExtendedLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.extension.model.impl.UserGroupExtendedModelImpl</code>.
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
        return _userGroupExtendedLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.extension.model.impl.UserGroupExtendedModelImpl</code>.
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
        return _userGroupExtendedLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _userGroupExtendedLocalService.dynamicQueryCount(dynamicQuery);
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
        return _userGroupExtendedLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.UserGroupExtended fetchUserGroupExtended(long userGroupId)
    {
        return _userGroupExtendedLocalService.fetchUserGroupExtended(userGroupId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _userGroupExtendedLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _userGroupExtendedLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _userGroupExtendedLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupExtendedLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the user group extended with the primary key.
     *
     * @param userGroupId the primary key of the user group extended
     * @return the user group extended
     * @throws PortalException if a user group extended with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.extension.model.UserGroupExtended getUserGroupExtended(long userGroupId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupExtendedLocalService.getUserGroupExtended(userGroupId);
    }


    /**
     * Returns a range of all the user group extendeds.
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
     * <code>com.alepo.se.extension.model.impl.UserGroupExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group extendeds
     * @param end the upper bound of the range of user group extendeds (not inclusive)
     * @return the range of user group extendeds
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.UserGroupExtended> getUserGroupExtendeds(int start, int end)
    {
        return _userGroupExtendedLocalService.getUserGroupExtendeds(start, end);
    }


    /**
     * Returns the number of user group extendeds.
     *
     * @return the number of user group extendeds
     */
    @Override
    public int getUserGroupExtendedsCount()
    {
        return _userGroupExtendedLocalService.getUserGroupExtendedsCount();
    }


    /**
     * Updates the user group extended in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupExtendedLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupExtended the user group extended
     * @return the user group extended that was updated
     */
    @Override
    public com.alepo.se.extension.model.UserGroupExtended updateUserGroupExtended(com.alepo.se.extension.model.UserGroupExtended userGroupExtended)
    {
        return _userGroupExtendedLocalService.updateUserGroupExtended(userGroupExtended);
    }


    @Override
    public UserGroupExtendedLocalService getWrappedService()
    {
        return _userGroupExtendedLocalService;
    }


    @Override
    public void setWrappedService(UserGroupExtendedLocalService userGroupExtendedLocalService)
    {
        _userGroupExtendedLocalService = userGroupExtendedLocalService;
    }

    private UserGroupExtendedLocalService _userGroupExtendedLocalService;
}