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

import com.alepo.se.administrator.model.CustomQuery;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for CustomQuery. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.CustomQueryLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CustomQueryLocalService
 * @generated
 */
public class CustomQueryLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.CustomQueryLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the custom query to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customQuery the custom query
     * @return the custom query that was added
     */
    public static CustomQuery addCustomQuery(CustomQuery customQuery)
    {
        return getService().addCustomQuery(customQuery);
    }


    /**
     * Creates a new custom query with the primary key. Does not add the custom query to
     * the database.
     *
     * @param queryId the primary key for the new custom query
     * @return the new custom query
     */
    public static CustomQuery createCustomQuery(long queryId)
    {
        return getService().createCustomQuery(queryId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the custom query from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customQuery the custom query
     * @return the custom query that was removed
     */
    public static CustomQuery deleteCustomQuery(CustomQuery customQuery)
    {
        return getService().deleteCustomQuery(customQuery);
    }


    /**
     * Deletes the custom query with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param queryId the primary key of the custom query
     * @return the custom query that was removed
     * @throws PortalException if a custom query with the primary key could not be found
     */
    public static CustomQuery deleteCustomQuery(long queryId) throws PortalException
    {
        return getService().deleteCustomQuery(queryId);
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
     * <code>com.alepo.se.administrator.model.impl.CustomQueryModelImpl</code>.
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
     * <code>com.alepo.se.administrator.model.impl.CustomQueryModelImpl</code>.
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


    /**
     * Executes the delete request.
     *
     * @param tableName the table name
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public static int executeDelete(String tableName, Map<String, Object> filterClause) throws SystemException
    {
        return getService().executeDelete(tableName, filterClause);
    }


    /**
     * Executes the insert request.
     *
     * @param tableName the table name
     * @param columnList the column list
     * @param valueList the value list
     * @return the int
     */
    public static int executeInsert(String tableName, String columnList, String[] valueList)
    {
        return getService().executeInsert(tableName, columnList, valueList);
    }


    /**
     * Executes the update request.
     *
     * @param tableName the table name
     * @param values the values
     * @param filterClause the filter clause
     * @return the int
     */
    public static int executeUpdate(String tableName, Map<String, Object> values, Map<String, Object> filterClause)
    {
        return getService().executeUpdate(tableName, values, filterClause);
    }


    public static CustomQuery fetchCustomQuery(long queryId)
    {
        return getService().fetchCustomQuery(queryId);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the custom queries.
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
     * <code>com.alepo.se.administrator.model.impl.CustomQueryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom queries
     * @param end the upper bound of the range of custom queries (not inclusive)
     * @return the range of custom queries
     */
    public static List<CustomQuery> getCustomQueries(int start, int end)
    {
        return getService().getCustomQueries(start, end);
    }


    /**
     * Returns the number of custom queries.
     *
     * @return the number of custom queries
     */
    public static int getCustomQueriesCount()
    {
        return getService().getCustomQueriesCount();
    }


    /**
     * Returns the custom query with the primary key.
     *
     * @param queryId the primary key of the custom query
     * @return the custom query
     * @throws PortalException if a custom query with the primary key could not be found
     */
    public static CustomQuery getCustomQuery(long queryId) throws PortalException
    {
        return getService().getCustomQuery(queryId);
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
     * Executes the query batch.
     *
     * @param queryList the query list
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public static int queryBatchExecute(List<String> queryList, Map<String, Object> filterClause) throws SystemException
    {
        return getService().queryBatchExecute(queryList, filterClause);
    }


    /**
     * Executes the query.
     *
     * @param customQuery the custom query
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public static int queryExecute(String customQuery, Map<String, Object> filterClause) throws SystemException
    {
        return getService().queryExecute(customQuery, filterClause);
    }


    /**
     * Executes the query by id.
     *
     * @param queryId the query id
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public static int queryExecuteById(String queryId, Map<String, Object> filterClause) throws SystemException
    {
        return getService().queryExecuteById(queryId, filterClause);
    }


    /**
     * Queries the result set.
     *
     * @param queryContext the query context
     * @return the list
     * @throws SystemException the system exception
     */
    public static List<Object> queryResultSet(com.alepo.se.administrator.specs.QueryContext queryContext) throws SystemException
    {
        return getService().queryResultSet(queryContext);
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param maxResult the max result
     * @return the list
     * @throws SystemException the system exception
     */
    public static List<Object> queryResultSet(String customQuery, int maxResult) throws SystemException
    {
        return getService().queryResultSet(customQuery, maxResult);
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param startIndex the start index
     * @param maxResult the max result
     * @return the list
     * @throws SystemException the system exception
     */
    public static List<Object> queryResultSet(String customQuery, int startIndex, int maxResult) throws SystemException
    {
        return getService().queryResultSet(customQuery, startIndex, maxResult);
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @return the list
     * @throws SystemException the system exception
     */
    public static List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause)
            throws SystemException
    {
        return getService().queryResultSet(customQuery, filters, entityMap, filterClause);
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param fetchSize the fetch size
     * @return the list
     * @throws SystemException the system exception
     */
    public static List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int fetchSize) throws SystemException
    {
        return getService().queryResultSet(customQuery, filters, entityMap, filterClause, fetchSize);
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startIndex the offset for records
     * @param fetchSize the fetch size
     * @return the list
     * @throws SystemException the system exception
     */
    public static List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startIndex, int fetchSize) throws SystemException
    {
        return getService().queryResultSet(customQuery, filters, entityMap, filterClause, startIndex, fetchSize);
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startIndex the start index
     * @param fetchSize the fetch size
     * @return the list
     * @throws SystemException the system exception
     */
    public static List<Object> queryResultSetFromSecondaryDB(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startIndex, int fetchSize) throws SystemException
    {
        return getService().queryResultSetFromSecondaryDB(customQuery, filters, entityMap, filterClause, startIndex, fetchSize);
    }


    /**
     * Queries the result set iterator.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startCount the start count
     * @param endCount the end count
     * @return the iterator
     * @throws SystemException the system exception
     */
    public static java.util.Iterator<Object> queryResultSetIterator(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startCount, int endCount) throws SystemException
    {
        return getService().queryResultSetIterator(customQuery, filters, entityMap, filterClause, startCount, endCount);
    }


    /**
     * Updates the custom query in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customQuery the custom query
     * @return the custom query that was updated
     */
    public static CustomQuery updateCustomQuery(CustomQuery customQuery)
    {
        return getService().updateCustomQuery(customQuery);
    }


    public static CustomQueryLocalService getService()
    {
        return _service;
    }

    private static volatile CustomQueryLocalService _service;
}