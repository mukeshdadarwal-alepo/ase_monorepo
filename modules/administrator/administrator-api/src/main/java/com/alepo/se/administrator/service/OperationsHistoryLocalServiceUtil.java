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

import com.alepo.se.administrator.model.OperationsHistory;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for OperationsHistory. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.OperationsHistoryLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see OperationsHistoryLocalService
 * @generated
 */
public class OperationsHistoryLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.OperationsHistoryLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static OperationsHistory addOperationsHistory(long remoteIp, String operationComment, String source, String operatorId, long userIndex,
            String updateSummary, long operationsEventIndex) throws SystemException
    {
        return getService().addOperationsHistory(remoteIp, operationComment, source, operatorId, userIndex, updateSummary, operationsEventIndex);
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
    public static OperationsHistory addOperationsHistory(OperationsHistory operationsHistory)
    {
        return getService().addOperationsHistory(operationsHistory);
    }


    /**
     * Creates a new operations history with the primary key. Does not add the operations
     * history to the database.
     *
     * @param eventLogIndex the primary key for the new operations history
     * @return the new operations history
     */
    public static OperationsHistory createOperationsHistory(long eventLogIndex)
    {
        return getService().createOperationsHistory(eventLogIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static OperationsHistory deleteOperationsHistory(long eventLogIndex) throws PortalException
    {
        return getService().deleteOperationsHistory(eventLogIndex);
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
    public static OperationsHistory deleteOperationsHistory(OperationsHistory operationsHistory)
    {
        return getService().deleteOperationsHistory(operationsHistory);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
     * <code>com.alepo.se.administrator.model.impl.OperationsHistoryModelImpl</code>.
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


    public static OperationsHistory fetchOperationsHistory(long eventLogIndex)
    {
        return getService().fetchOperationsHistory(eventLogIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static OperationsHistory getByUserAndEventIndex(long userIndex, long operationsEventIndex)
    {
        return getService().getByUserAndEventIndex(userIndex, operationsEventIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
    public static List<OperationsHistory> getOperationsHistories(int start, int end)
    {
        return getService().getOperationsHistories(start, end);
    }


    /**
     * Returns the number of operations histories.
     *
     * @return the number of operations histories
     */
    public static int getOperationsHistoriesCount()
    {
        return getService().getOperationsHistoriesCount();
    }


    /**
     * Returns the operations history with the primary key.
     *
     * @param eventLogIndex the primary key of the operations history
     * @return the operations history
     * @throws PortalException if a operations history with the primary key could not be
     *             found
     */
    public static OperationsHistory getOperationsHistory(long eventLogIndex) throws PortalException
    {
        return getService().getOperationsHistory(eventLogIndex);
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
    public static OperationsHistory updateOperationsHistory(OperationsHistory operationsHistory)
    {
        return getService().updateOperationsHistory(operationsHistory);
    }


    public static OperationsHistoryLocalService getService()
    {
        return _service;
    }

    private static volatile OperationsHistoryLocalService _service;
}