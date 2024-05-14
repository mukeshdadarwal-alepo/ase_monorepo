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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link InternetUsageActivityLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see InternetUsageActivityLocalService
 * @generated
 */
public class InternetUsageActivityLocalServiceWrapper implements InternetUsageActivityLocalService, ServiceWrapper<InternetUsageActivityLocalService>
{

    public InternetUsageActivityLocalServiceWrapper(InternetUsageActivityLocalService internetUsageActivityLocalService)
    {
        _internetUsageActivityLocalService = internetUsageActivityLocalService;
    }


    /**
     * Adds the internet usage activity to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InternetUsageActivityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param internetUsageActivity the internet usage activity
     * @return the internet usage activity that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.InternetUsageActivity addInternetUsageActivity(
            com.alepo.se.crm.pc.model.InternetUsageActivity internetUsageActivity)
    {
        return _internetUsageActivityLocalService.addInternetUsageActivity(internetUsageActivity);
    }


    /**
     * Creates a new internet usage activity with the primary key. Does not add the
     * internet usage activity to the database.
     *
     * @param activityID the primary key for the new internet usage activity
     * @return the new internet usage activity
     */
    @Override
    public com.alepo.se.crm.pc.model.InternetUsageActivity createInternetUsageActivity(long activityID)
    {
        return _internetUsageActivityLocalService.createInternetUsageActivity(activityID);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _internetUsageActivityLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the internet usage activity from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InternetUsageActivityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param internetUsageActivity the internet usage activity
     * @return the internet usage activity that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.InternetUsageActivity deleteInternetUsageActivity(
            com.alepo.se.crm.pc.model.InternetUsageActivity internetUsageActivity)
    {
        return _internetUsageActivityLocalService.deleteInternetUsageActivity(internetUsageActivity);
    }


    /**
     * Deletes the internet usage activity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InternetUsageActivityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity that was removed
     * @throws PortalException if a internet usage activity with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.InternetUsageActivity deleteInternetUsageActivity(long activityID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _internetUsageActivityLocalService.deleteInternetUsageActivity(activityID);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _internetUsageActivityLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _internetUsageActivityLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _internetUsageActivityLocalService.dynamicQuery();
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
        return _internetUsageActivityLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.InternetUsageActivityModelImpl</code>.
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
        return _internetUsageActivityLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.InternetUsageActivityModelImpl</code>.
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
        return _internetUsageActivityLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _internetUsageActivityLocalService.dynamicQueryCount(dynamicQuery);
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
        return _internetUsageActivityLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.InternetUsageActivity fetchInternetUsageActivity(long activityID)
    {
        return _internetUsageActivityLocalService.fetchInternetUsageActivity(activityID);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _internetUsageActivityLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _internetUsageActivityLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns a range of all the internet usage activities.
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
     * <code>com.alepo.se.crm.pc.model.impl.InternetUsageActivityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of internet usage activities
     * @param end the upper bound of the range of internet usage activities (not
     *            inclusive)
     * @return the range of internet usage activities
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.InternetUsageActivity> getInternetUsageActivities(int start, int end)
    {
        return _internetUsageActivityLocalService.getInternetUsageActivities(start, end);
    }


    /**
     * Returns the number of internet usage activities.
     *
     * @return the number of internet usage activities
     */
    @Override
    public int getInternetUsageActivitiesCount()
    {
        return _internetUsageActivityLocalService.getInternetUsageActivitiesCount();
    }


    /**
     * Returns the internet usage activity with the primary key.
     *
     * @param activityID the primary key of the internet usage activity
     * @return the internet usage activity
     * @throws PortalException if a internet usage activity with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.InternetUsageActivity getInternetUsageActivity(long activityID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _internetUsageActivityLocalService.getInternetUsageActivity(activityID);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _internetUsageActivityLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _internetUsageActivityLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the internet usage activity in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect InternetUsageActivityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param internetUsageActivity the internet usage activity
     * @return the internet usage activity that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.InternetUsageActivity updateInternetUsageActivity(
            com.alepo.se.crm.pc.model.InternetUsageActivity internetUsageActivity)
    {
        return _internetUsageActivityLocalService.updateInternetUsageActivity(internetUsageActivity);
    }


    @Override
    public InternetUsageActivityLocalService getWrappedService()
    {
        return _internetUsageActivityLocalService;
    }


    @Override
    public void setWrappedService(InternetUsageActivityLocalService internetUsageActivityLocalService)
    {
        _internetUsageActivityLocalService = internetUsageActivityLocalService;
    }

    private InternetUsageActivityLocalService _internetUsageActivityLocalService;
}