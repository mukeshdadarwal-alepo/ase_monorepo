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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link OperationsErrorHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see OperationsErrorHistoryLocalService
 * @generated
 */
public class OperationsErrorHistoryLocalServiceWrapper
        implements
            OperationsErrorHistoryLocalService,
            ServiceWrapper<OperationsErrorHistoryLocalService>
{

    public OperationsErrorHistoryLocalServiceWrapper(OperationsErrorHistoryLocalService operationsErrorHistoryLocalService)
    {
        _operationsErrorHistoryLocalService = operationsErrorHistoryLocalService;
    }


    /**
     * Adds the operations error history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsErrorHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsErrorHistory the operations error history
     * @return the operations error history that was added
     */
    @Override
    public com.alepo.se.administrator.model.OperationsErrorHistory addOperationsErrorHistory(
            com.alepo.se.administrator.model.OperationsErrorHistory operationsErrorHistory)
    {
        return _operationsErrorHistoryLocalService.addOperationsErrorHistory(operationsErrorHistory);
    }


    /**
     * Creates a new operations error history with the primary key. Does not add the
     * operations error history to the database.
     *
     * @param eventLogIndex the primary key for the new operations error history
     * @return the new operations error history
     */
    @Override
    public com.alepo.se.administrator.model.OperationsErrorHistory createOperationsErrorHistory(long eventLogIndex)
    {
        return _operationsErrorHistoryLocalService.createOperationsErrorHistory(eventLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsErrorHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the operations error history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsErrorHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history that was removed
     * @throws PortalException if a operations error history with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.administrator.model.OperationsErrorHistory deleteOperationsErrorHistory(long eventLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsErrorHistoryLocalService.deleteOperationsErrorHistory(eventLogIndex);
    }


    /**
     * Deletes the operations error history from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsErrorHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsErrorHistory the operations error history
     * @return the operations error history that was removed
     */
    @Override
    public com.alepo.se.administrator.model.OperationsErrorHistory deleteOperationsErrorHistory(
            com.alepo.se.administrator.model.OperationsErrorHistory operationsErrorHistory)
    {
        return _operationsErrorHistoryLocalService.deleteOperationsErrorHistory(operationsErrorHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsErrorHistoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _operationsErrorHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _operationsErrorHistoryLocalService.dynamicQuery();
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
        return _operationsErrorHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.OperationsErrorHistoryModelImpl</code>.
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
        return _operationsErrorHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.OperationsErrorHistoryModelImpl</code>.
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
        return _operationsErrorHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _operationsErrorHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _operationsErrorHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.OperationsErrorHistory fetchOperationsErrorHistory(long eventLogIndex)
    {
        return _operationsErrorHistoryLocalService.fetchOperationsErrorHistory(eventLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _operationsErrorHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _operationsErrorHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns a range of all the operations error histories.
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
     * <code>com.alepo.se.administrator.model.impl.OperationsErrorHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations error histories
     * @param end the upper bound of the range of operations error histories (not
     *            inclusive)
     * @return the range of operations error histories
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.OperationsErrorHistory> getOperationsErrorHistories(int start, int end)
    {
        return _operationsErrorHistoryLocalService.getOperationsErrorHistories(start, end);
    }


    /**
     * Returns the number of operations error histories.
     *
     * @return the number of operations error histories
     */
    @Override
    public int getOperationsErrorHistoriesCount()
    {
        return _operationsErrorHistoryLocalService.getOperationsErrorHistoriesCount();
    }


    /**
     * Returns the operations error history with the primary key.
     *
     * @param eventLogIndex the primary key of the operations error history
     * @return the operations error history
     * @throws PortalException if a operations error history with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.administrator.model.OperationsErrorHistory getOperationsErrorHistory(long eventLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsErrorHistoryLocalService.getOperationsErrorHistory(eventLogIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _operationsErrorHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsErrorHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the operations error history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsErrorHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsErrorHistory the operations error history
     * @return the operations error history that was updated
     */
    @Override
    public com.alepo.se.administrator.model.OperationsErrorHistory updateOperationsErrorHistory(
            com.alepo.se.administrator.model.OperationsErrorHistory operationsErrorHistory)
    {
        return _operationsErrorHistoryLocalService.updateOperationsErrorHistory(operationsErrorHistory);
    }


    @Override
    public OperationsErrorHistoryLocalService getWrappedService()
    {
        return _operationsErrorHistoryLocalService;
    }


    @Override
    public void setWrappedService(OperationsErrorHistoryLocalService operationsErrorHistoryLocalService)
    {
        _operationsErrorHistoryLocalService = operationsErrorHistoryLocalService;
    }

    private OperationsErrorHistoryLocalService _operationsErrorHistoryLocalService;
}