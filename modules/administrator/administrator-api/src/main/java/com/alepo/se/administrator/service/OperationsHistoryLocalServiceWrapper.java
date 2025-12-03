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
 * Provides a wrapper for {@link OperationsHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see OperationsHistoryLocalService
 * @generated
 */
public class OperationsHistoryLocalServiceWrapper implements OperationsHistoryLocalService, ServiceWrapper<OperationsHistoryLocalService>
{

    public OperationsHistoryLocalServiceWrapper(OperationsHistoryLocalService operationsHistoryLocalService)
    {
        _operationsHistoryLocalService = operationsHistoryLocalService;
    }


    /**
     * Adds a new OperationsHistory record to the system with the provided details. This
     * method is responsible for creating an audit trail of operations performed by users,
     * capturing essential information such as the operation's source, the operator's ID,
     * and a summary of the update.
     *
     * @param remoteIp The IP address from which the operation was performed.
     * @param operationComment A comment describing the operation.
     * @param source The source of the operation (e.g., API, frontend, etc.).
     * @param operatorId The identifier of the operator who performed the operation.
     * @param userIndex The index of the user on whom the operation was performed.
     * @param updateSummary A summary of the update made by the operation.
     * @param operationsEventIndex The index of the operations event.
     * @throws SystemException If there is an error during the operation's processing.
     * @return The newly created OperationsHistory object. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory addOperationsHistory(long remoteIp, String operationComment, String source,
            String operatorId, long userIndex, String updateSummary, long operationsEventIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _operationsHistoryLocalService.addOperationsHistory(remoteIp, operationComment, source, operatorId, userIndex, updateSummary,
                operationsEventIndex);
    }


    /**
     * Adds the operations history to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsHistory the operations history
     * @return the operations history that was added
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory addOperationsHistory(
            com.alepo.se.administrator.model.OperationsHistory operationsHistory)
    {
        return _operationsHistoryLocalService.addOperationsHistory(operationsHistory);
    }


    /**
     * Creates a new operations history with the primary key. Does not add the operations
     * history to the database.
     *
     * @param eventLogIndex the primary key for the new operations history
     * @return the new operations history
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory createOperationsHistory(long eventLogIndex)
    {
        return _operationsHistoryLocalService.createOperationsHistory(eventLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the operations history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history that was removed
     * @throws PortalException if a operations history with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory deleteOperationsHistory(long eventLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsHistoryLocalService.deleteOperationsHistory(eventLogIndex);
    }


    /**
     * Deletes the operations history from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsHistory the operations history
     * @return the operations history that was removed
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory deleteOperationsHistory(
            com.alepo.se.administrator.model.OperationsHistory operationsHistory)
    {
        return _operationsHistoryLocalService.deleteOperationsHistory(operationsHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsHistoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _operationsHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _operationsHistoryLocalService.dynamicQuery();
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
        return _operationsHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.OperationsHistoryModelImpl</code>.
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
        return _operationsHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.OperationsHistoryModelImpl</code>.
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
        return _operationsHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _operationsHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _operationsHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.OperationsHistory fetchOperationsHistory(long eventLogIndex)
    {
        return _operationsHistoryLocalService.fetchOperationsHistory(eventLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _operationsHistoryLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves the OperationsHistory record based on a given user index and operations
     * event index. This method is typically used for audit purposes, allowing retrieval
     * of specific user operations by their unique identifiers.
     *
     * @param userIndex The index of the user to whom the operation history belongs.
     * @param operationsEventIndex The index of the operations event to retrieve.
     * @return OperationsHistory object if found, or null if no matching record
     *         exists. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory getByUserAndEventIndex(long userIndex, long operationsEventIndex)
    {
        return _operationsHistoryLocalService.getByUserAndEventIndex(userIndex, operationsEventIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _operationsHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns a range of all the operations histories.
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
     * <code>com.alepo.se.administrator.model.impl.OperationsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of operations histories
     * @param end the upper bound of the range of operations histories (not inclusive)
     * @return the range of operations histories
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.OperationsHistory> getOperationsHistories(int start, int end)
    {
        return _operationsHistoryLocalService.getOperationsHistories(start, end);
    }


    /**
     * Returns the number of operations histories.
     *
     * @return the number of operations histories
     */
    @Override
    public int getOperationsHistoriesCount()
    {
        return _operationsHistoryLocalService.getOperationsHistoriesCount();
    }


    /**
     * Returns the operations history with the primary key.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history
     * @throws PortalException if a operations history with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory getOperationsHistory(long eventLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsHistoryLocalService.getOperationsHistory(eventLogIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _operationsHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _operationsHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the operations history in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect OperationsHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationsHistory the operations history
     * @return the operations history that was updated
     */
    @Override
    public com.alepo.se.administrator.model.OperationsHistory updateOperationsHistory(
            com.alepo.se.administrator.model.OperationsHistory operationsHistory)
    {
        return _operationsHistoryLocalService.updateOperationsHistory(operationsHistory);
    }


    @Override
    public OperationsHistoryLocalService getWrappedService()
    {
        return _operationsHistoryLocalService;
    }


    @Override
    public void setWrappedService(OperationsHistoryLocalService operationsHistoryLocalService)
    {
        _operationsHistoryLocalService = operationsHistoryLocalService;
    }

    private OperationsHistoryLocalService _operationsHistoryLocalService;
}