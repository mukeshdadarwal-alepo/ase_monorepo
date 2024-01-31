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
 * Provides a wrapper for {@link UserGroupOwnerLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserGroupOwnerLocalService
 * @generated
 */
public class UserGroupOwnerLocalServiceWrapper implements ServiceWrapper<UserGroupOwnerLocalService>, UserGroupOwnerLocalService
{

    public UserGroupOwnerLocalServiceWrapper(UserGroupOwnerLocalService userGroupOwnerLocalService)
    {
        _userGroupOwnerLocalService = userGroupOwnerLocalService;
    }


    /**
     * Adds the user group owner to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupOwnerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupOwner the user group owner
     * @return the user group owner that was added
     */
    @Override
    public com.alepo.se.extension.model.UserGroupOwner addUserGroupOwner(com.alepo.se.extension.model.UserGroupOwner userGroupOwner)
    {
        return _userGroupOwnerLocalService.addUserGroupOwner(userGroupOwner);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupOwnerLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user group owner with the primary key. Does not add the user group
     * owner to the database.
     *
     * @param userGroupIdIndex the primary key for the new user group owner
     * @return the new user group owner
     */
    @Override
    public com.alepo.se.extension.model.UserGroupOwner createUserGroupOwner(long userGroupIdIndex)
    {
        return _userGroupOwnerLocalService.createUserGroupOwner(userGroupIdIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupOwnerLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the user group owner with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupOwnerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner that was removed
     * @throws PortalException if a user group owner with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.extension.model.UserGroupOwner deleteUserGroupOwner(long userGroupIdIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupOwnerLocalService.deleteUserGroupOwner(userGroupIdIndex);
    }


    /**
     * Deletes the user group owner from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupOwnerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupOwner the user group owner
     * @return the user group owner that was removed
     */
    @Override
    public com.alepo.se.extension.model.UserGroupOwner deleteUserGroupOwner(com.alepo.se.extension.model.UserGroupOwner userGroupOwner)
    {
        return _userGroupOwnerLocalService.deleteUserGroupOwner(userGroupOwner);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _userGroupOwnerLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _userGroupOwnerLocalService.dynamicQuery();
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
        return _userGroupOwnerLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.extension.model.impl.UserGroupOwnerModelImpl</code>.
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
        return _userGroupOwnerLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.extension.model.impl.UserGroupOwnerModelImpl</code>.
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
        return _userGroupOwnerLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _userGroupOwnerLocalService.dynamicQueryCount(dynamicQuery);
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
        return _userGroupOwnerLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.UserGroupOwner fetchUserGroupOwner(long userGroupIdIndex)
    {
        return _userGroupOwnerLocalService.fetchUserGroupOwner(userGroupIdIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _userGroupOwnerLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _userGroupOwnerLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _userGroupOwnerLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupOwnerLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the user group owner with the primary key.
     *
     * @param userGroupIdIndex the primary key of the user group owner
     * @return the user group owner
     * @throws PortalException if a user group owner with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.extension.model.UserGroupOwner getUserGroupOwner(long userGroupIdIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userGroupOwnerLocalService.getUserGroupOwner(userGroupIdIndex);
    }


    /**
     * Returns a range of all the user group owners.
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
     * <code>com.alepo.se.extension.model.impl.UserGroupOwnerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user group owners
     * @param end the upper bound of the range of user group owners (not inclusive)
     * @return the range of user group owners
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.UserGroupOwner> getUserGroupOwners(int start, int end)
    {
        return _userGroupOwnerLocalService.getUserGroupOwners(start, end);
    }


    /**
     * Returns the number of user group owners.
     *
     * @return the number of user group owners
     */
    @Override
    public int getUserGroupOwnersCount()
    {
        return _userGroupOwnerLocalService.getUserGroupOwnersCount();
    }


    /**
     * Updates the user group owner in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserGroupOwnerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userGroupOwner the user group owner
     * @return the user group owner that was updated
     */
    @Override
    public com.alepo.se.extension.model.UserGroupOwner updateUserGroupOwner(com.alepo.se.extension.model.UserGroupOwner userGroupOwner)
    {
        return _userGroupOwnerLocalService.updateUserGroupOwner(userGroupOwner);
    }


    @Override
    public UserGroupOwnerLocalService getWrappedService()
    {
        return _userGroupOwnerLocalService;
    }


    @Override
    public void setWrappedService(UserGroupOwnerLocalService userGroupOwnerLocalService)
    {
        _userGroupOwnerLocalService = userGroupOwnerLocalService;
    }

    private UserGroupOwnerLocalService _userGroupOwnerLocalService;
}