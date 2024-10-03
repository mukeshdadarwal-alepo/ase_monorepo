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
 * Provides a wrapper for {@link LoginTrackerLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see LoginTrackerLocalService
 * @generated
 */
public class LoginTrackerLocalServiceWrapper implements LoginTrackerLocalService, ServiceWrapper<LoginTrackerLocalService>
{

    public LoginTrackerLocalServiceWrapper(LoginTrackerLocalService loginTrackerLocalService)
    {
        _loginTrackerLocalService = loginTrackerLocalService;
    }


    /**
     * Adds the login tracker to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LoginTrackerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param loginTracker the login tracker
     * @return the login tracker that was added
     */
    @Override
    public com.alepo.se.extension.model.LoginTracker addLoginTracker(com.alepo.se.extension.model.LoginTracker loginTracker)
    {
        return _loginTrackerLocalService.addLoginTracker(loginTracker);
    }


    /**
     * Creates a new login tracker with the primary key. Does not add the login tracker to
     * the database.
     *
     * @param loginTrackerIndex the primary key for the new login tracker
     * @return the new login tracker
     */
    @Override
    public com.alepo.se.extension.model.LoginTracker createLoginTracker(long loginTrackerIndex)
    {
        return _loginTrackerLocalService.createLoginTracker(loginTrackerIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _loginTrackerLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the login tracker from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LoginTrackerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param loginTracker the login tracker
     * @return the login tracker that was removed
     */
    @Override
    public com.alepo.se.extension.model.LoginTracker deleteLoginTracker(com.alepo.se.extension.model.LoginTracker loginTracker)
    {
        return _loginTrackerLocalService.deleteLoginTracker(loginTracker);
    }


    /**
     * Deletes the login tracker with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LoginTrackerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker that was removed
     * @throws PortalException if a login tracker with the primary key could not be found
     */
    @Override
    public com.alepo.se.extension.model.LoginTracker deleteLoginTracker(long loginTrackerIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _loginTrackerLocalService.deleteLoginTracker(loginTrackerIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _loginTrackerLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _loginTrackerLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _loginTrackerLocalService.dynamicQuery();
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
        return _loginTrackerLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.extension.model.impl.LoginTrackerModelImpl</code>.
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
        return _loginTrackerLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.extension.model.impl.LoginTrackerModelImpl</code>.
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
        return _loginTrackerLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _loginTrackerLocalService.dynamicQueryCount(dynamicQuery);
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
        return _loginTrackerLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.LoginTracker fetchLoginTracker(long loginTrackerIndex)
    {
        return _loginTrackerLocalService.fetchLoginTracker(loginTrackerIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _loginTrackerLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _loginTrackerLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the login tracker with the primary key.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker
     * @throws PortalException if a login tracker with the primary key could not be found
     */
    @Override
    public com.alepo.se.extension.model.LoginTracker getLoginTracker(long loginTrackerIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _loginTrackerLocalService.getLoginTracker(loginTrackerIndex);
    }


    /**
     * Returns a range of all the login trackers.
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
     * <code>com.alepo.se.extension.model.impl.LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @return the range of login trackers
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.LoginTracker> getLoginTrackers(int start, int end)
    {
        return _loginTrackerLocalService.getLoginTrackers(start, end);
    }


    /**
     * Returns the number of login trackers.
     *
     * @return the number of login trackers
     */
    @Override
    public int getLoginTrackersCount()
    {
        return _loginTrackerLocalService.getLoginTrackersCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _loginTrackerLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _loginTrackerLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the login tracker in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LoginTrackerLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param loginTracker the login tracker
     * @return the login tracker that was updated
     */
    @Override
    public com.alepo.se.extension.model.LoginTracker updateLoginTracker(com.alepo.se.extension.model.LoginTracker loginTracker)
    {
        return _loginTrackerLocalService.updateLoginTracker(loginTracker);
    }


    @Override
    public LoginTrackerLocalService getWrappedService()
    {
        return _loginTrackerLocalService;
    }


    @Override
    public void setWrappedService(LoginTrackerLocalService loginTrackerLocalService)
    {
        _loginTrackerLocalService = loginTrackerLocalService;
    }

    private LoginTrackerLocalService _loginTrackerLocalService;
}