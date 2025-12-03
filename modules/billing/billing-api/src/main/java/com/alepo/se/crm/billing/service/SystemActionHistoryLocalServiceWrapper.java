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
package com.alepo.se.crm.billing.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SystemActionHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SystemActionHistoryLocalService
 * @generated
 */
public class SystemActionHistoryLocalServiceWrapper implements ServiceWrapper<SystemActionHistoryLocalService>, SystemActionHistoryLocalService
{

    public SystemActionHistoryLocalServiceWrapper(SystemActionHistoryLocalService systemActionHistoryLocalService)
    {
        _systemActionHistoryLocalService = systemActionHistoryLocalService;
    }


    /**
     * Adds the system action history to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemActionHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemActionHistory the system action history
     * @return the system action history that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.SystemActionHistory addSystemActionHistory(
            com.alepo.se.crm.billing.model.SystemActionHistory systemActionHistory)
    {
        return _systemActionHistoryLocalService.addSystemActionHistory(systemActionHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemActionHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new system action history with the primary key. Does not add the system
     * action history to the database.
     *
     * @param actionType the primary key for the new system action history
     * @return the new system action history
     */
    @Override
    public com.alepo.se.crm.billing.model.SystemActionHistory createSystemActionHistory(int actionType)
    {
        return _systemActionHistoryLocalService.createSystemActionHistory(actionType);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemActionHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the system action history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemActionHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param actionType the primary key of the system action history
     * @return the system action history that was removed
     * @throws PortalException if a system action history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.billing.model.SystemActionHistory deleteSystemActionHistory(int actionType)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemActionHistoryLocalService.deleteSystemActionHistory(actionType);
    }


    /**
     * Deletes the system action history from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemActionHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemActionHistory the system action history
     * @return the system action history that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.SystemActionHistory deleteSystemActionHistory(
            com.alepo.se.crm.billing.model.SystemActionHistory systemActionHistory)
    {
        return _systemActionHistoryLocalService.deleteSystemActionHistory(systemActionHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _systemActionHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _systemActionHistoryLocalService.dynamicQuery();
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
        return _systemActionHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.SystemActionHistoryModelImpl</code>.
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
        return _systemActionHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.SystemActionHistoryModelImpl</code>.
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
        return _systemActionHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _systemActionHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _systemActionHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.SystemActionHistory fetchSystemActionHistory(int actionType)
    {
        return _systemActionHistoryLocalService.fetchSystemActionHistory(actionType);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _systemActionHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _systemActionHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _systemActionHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemActionHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the system action histories.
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
     * <code>com.alepo.se.crm.billing.model.impl.SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @return the range of system action histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.SystemActionHistory> getSystemActionHistories(int start, int end)
    {
        return _systemActionHistoryLocalService.getSystemActionHistories(start, end);
    }


    /**
     * Returns the number of system action histories.
     *
     * @return the number of system action histories
     */
    @Override
    public int getSystemActionHistoriesCount()
    {
        return _systemActionHistoryLocalService.getSystemActionHistoriesCount();
    }


    /**
     * Returns the system action history with the primary key.
     *
     * @param actionType the primary key of the system action history
     * @return the system action history
     * @throws PortalException if a system action history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.billing.model.SystemActionHistory getSystemActionHistory(int actionType)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _systemActionHistoryLocalService.getSystemActionHistory(actionType);
    }


    /**
     * Updates the system action history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SystemActionHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param systemActionHistory the system action history
     * @return the system action history that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.SystemActionHistory updateSystemActionHistory(
            com.alepo.se.crm.billing.model.SystemActionHistory systemActionHistory)
    {
        return _systemActionHistoryLocalService.updateSystemActionHistory(systemActionHistory);
    }


    @Override
    public SystemActionHistoryLocalService getWrappedService()
    {
        return _systemActionHistoryLocalService;
    }


    @Override
    public void setWrappedService(SystemActionHistoryLocalService systemActionHistoryLocalService)
    {
        _systemActionHistoryLocalService = systemActionHistoryLocalService;
    }

    private SystemActionHistoryLocalService _systemActionHistoryLocalService;
}