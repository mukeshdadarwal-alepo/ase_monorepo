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

import com.alepo.se.administrator.model.ActionLog;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ActionLog. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.ActionLogLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ActionLogLocalService
 * @generated
 */
public class ActionLogLocalServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.ActionLogLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */

    /**
     * Adds the action log to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ActionLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param actionLog the action log
     * @return the action log that was added
     */
    public static ActionLog addActionLog(ActionLog actionLog)
    {
        return getService().addActionLog(actionLog);
    }


    /**
     * Creates and persists a new ActionLog entry based on the operation performed on a
     * screen within the application. This method captures the context of the operation
     * such as the screen name, type of operation, and the object affected by the
     * operation.
     *
     * @param screenName The name of the screen where the operation is performed.
     * @param operation The type of operation (e.g., create, update, delete).
     * @param obj The object that is the target of the operation.
     * @return The newly created ActionLog entry reflecting the performed operation.
     * @throws Exception If there is an error during the creation or persistence of the
     *             ActionLog. @AIGeneratedComment.
     */
    public static ActionLog addActionLog(String screenName, int operation, Object obj) throws Exception
    {
        return getService().addActionLog(screenName, operation, obj);
    }


    /**
     * Creates a new action log with the primary key. Does not add the action log to the
     * database.
     *
     * @param actionLogIndex the primary key for the new action log
     * @return the new action log
     */
    public static ActionLog createActionLog(long actionLogIndex)
    {
        return getService().createActionLog(actionLogIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the action log from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ActionLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param actionLog the action log
     * @return the action log that was removed
     */
    public static ActionLog deleteActionLog(ActionLog actionLog)
    {
        return getService().deleteActionLog(actionLog);
    }


    /**
     * Deletes the action log with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ActionLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param actionLogIndex the primary key of the action log
     * @return the action log that was removed
     * @throws PortalException if a action log with the primary key could not be found
     */
    public static ActionLog deleteActionLog(long actionLogIndex) throws PortalException
    {
        return getService().deleteActionLog(actionLogIndex);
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
     * <code>com.alepo.se.administrator.model.impl.ActionLogModelImpl</code>.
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
     * <code>com.alepo.se.administrator.model.impl.ActionLogModelImpl</code>.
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


    public static ActionLog fetchActionLog(long actionLogIndex)
    {
        return getService().fetchActionLog(actionLogIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the action log with the primary key.
     *
     * @param actionLogIndex the primary key of the action log
     * @return the action log
     * @throws PortalException if a action log with the primary key could not be found
     */
    public static ActionLog getActionLog(long actionLogIndex) throws PortalException
    {
        return getService().getActionLog(actionLogIndex);
    }


    /**
     * Retrieves a list of ActionLog entries associated with a specific table name and
     * record ID from the database. This method is useful for auditing purposes, where it
     * is necessary to track changes or actions performed on a specific database record.
     *
     * @param tableName The name of the table in the database.
     * @param recordId The unique identifier of the record in the specified table.
     * @return A list of ActionLog objects that contain the historical actions taken on
     *         the specified record.
     * @throws SystemException If there is an error accessing the
     *             database. @AIGeneratedComment.
     */
    public static List<ActionLog> getActionLogByTableNameRecordId(String tableName, String recordId) throws SystemException
    {
        return getService().getActionLogByTableNameRecordId(tableName, recordId);
    }


    /**
     * Returns a range of all the action logs.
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
     * <code>com.alepo.se.administrator.model.impl.ActionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of action logs
     * @param end the upper bound of the range of action logs (not inclusive)
     * @return the range of action logs
     */
    public static List<ActionLog> getActionLogs(int start, int end)
    {
        return getService().getActionLogs(start, end);
    }


    /**
     * Returns the number of action logs.
     *
     * @return the number of action logs
     */
    public static int getActionLogsCount()
    {
        return getService().getActionLogsCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
     * Updates the action log in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ActionLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param actionLog the action log
     * @return the action log that was updated
     */
    public static ActionLog updateActionLog(ActionLog actionLog)
    {
        return getService().updateActionLog(actionLog);
    }


    public static ActionLogLocalService getService()
    {
        return _service;
    }

    private static volatile ActionLogLocalService _service;
}