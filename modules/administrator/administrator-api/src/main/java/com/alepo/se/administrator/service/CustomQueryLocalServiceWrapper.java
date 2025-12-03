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
 * Provides a wrapper for {@link CustomQueryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomQueryLocalService
 * @generated
 */
public class CustomQueryLocalServiceWrapper implements CustomQueryLocalService, ServiceWrapper<CustomQueryLocalService>
{

    public CustomQueryLocalServiceWrapper(CustomQueryLocalService customQueryLocalService)
    {
        _customQueryLocalService = customQueryLocalService;
    }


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
    @Override
    public com.alepo.se.administrator.model.CustomQuery addCustomQuery(com.alepo.se.administrator.model.CustomQuery customQuery)
    {
        return _customQueryLocalService.addCustomQuery(customQuery);
    }


    /**
     * Creates a new custom query with the primary key. Does not add the custom query to
     * the database.
     *
     * @param queryId the primary key for the new custom query
     * @return the new custom query
     */
    @Override
    public com.alepo.se.administrator.model.CustomQuery createCustomQuery(long queryId)
    {
        return _customQueryLocalService.createCustomQuery(queryId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customQueryLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.administrator.model.CustomQuery deleteCustomQuery(com.alepo.se.administrator.model.CustomQuery customQuery)
    {
        return _customQueryLocalService.deleteCustomQuery(customQuery);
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
    @Override
    public com.alepo.se.administrator.model.CustomQuery deleteCustomQuery(long queryId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customQueryLocalService.deleteCustomQuery(queryId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customQueryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _customQueryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _customQueryLocalService.dynamicQuery();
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
        return _customQueryLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _customQueryLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _customQueryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _customQueryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _customQueryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Performs a delete operation on a specified table based on the provided filter
     * criteria. This method constructs a DELETE SQL statement and executes it, returning
     * the number of affected rows. It throws a SystemException if the delete operation
     * encounters an error.
     *
     * @param tableName The name of the table from which records will be deleted.
     * @param filterClause A map representing the WHERE clause filters to apply when
     *            deleting records.
     * @return The number of rows affected by the delete operation.
     * @throws SystemException If there is an error during the delete
     *             operation. @AIGeneratedComment.
     */
    @Override
    public int executeDelete(String tableName, java.util.Map<String, Object> filterClause) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.executeDelete(tableName, filterClause);
    }


    /**
     * Inserts a new record into the specified table using the provided column names and
     * corresponding values. This method constructs an INSERT SQL statement and executes
     * it, returning the number of affected rows (should be 1 if a single record is
     * inserted).
     *
     * @param tableName The name of the table where the new record will be inserted.
     * @param columnList A comma-separated string of column names for the insert.
     * @param valueList An array of values corresponding to the column names.
     * @return The number of rows affected by the insert operation, typically 1 for a
     *         single record insertion. @AIGeneratedComment.
     */
    @Override
    public int executeInsert(String tableName, String columnList, String[] valueList)
    {
        return _customQueryLocalService.executeInsert(tableName, columnList, valueList);
    }


    /**
     * Updates records in the specified table with the given values, filtered by the
     * provided filterClause. This method constructs an UPDATE SQL statement and executes
     * it, returning the number of affected rows. It does not throw an exception but would
     * return 0 in case no records are updated or if the update is not successful.
     *
     * @param tableName The name of the table where records will be updated.
     * @param values A map of column names and their new values for the update.
     * @param filterClause A map representing the WHERE clause filters to apply when
     *            updating records.
     * @return The number of rows affected by the update operation. @AIGeneratedComment.
     */
    @Override
    public int executeUpdate(String tableName, java.util.Map<String, Object> values, java.util.Map<String, Object> filterClause)
    {
        return _customQueryLocalService.executeUpdate(tableName, values, filterClause);
    }


    @Override
    public com.alepo.se.administrator.model.CustomQuery fetchCustomQuery(long queryId)
    {
        return _customQueryLocalService.fetchCustomQuery(queryId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _customQueryLocalService.getActionableDynamicQuery();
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
    @Override
    public java.util.List<com.alepo.se.administrator.model.CustomQuery> getCustomQueries(int start, int end)
    {
        return _customQueryLocalService.getCustomQueries(start, end);
    }


    /**
     * Returns the number of custom queries.
     *
     * @return the number of custom queries
     */
    @Override
    public int getCustomQueriesCount()
    {
        return _customQueryLocalService.getCustomQueriesCount();
    }


    /**
     * Returns the custom query with the primary key.
     *
     * @param queryId the primary key of the custom query
     * @return the custom query
     * @throws PortalException if a custom query with the primary key could not be found
     */
    @Override
    public com.alepo.se.administrator.model.CustomQuery getCustomQuery(long queryId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customQueryLocalService.getCustomQuery(queryId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _customQueryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _customQueryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customQueryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Executes a batch of SQL queries provided in the queryList. This method is typically
     * used to perform multiple database operations in a single transaction. It throws a
     * SystemException if there is an issue executing the batch.
     *
     * @param queryList A list of SQL queries to be executed in batch.
     * @param filterClause A map of filter clauses that may be applied to the queries.
     * @return The number of queries executed successfully in the batch.
     * @throws SystemException If there is an error during the batch
     *             execution. @AIGeneratedComment.
     */
    @Override
    public int queryBatchExecute(java.util.List<String> queryList, java.util.Map<String, Object> filterClause)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryBatchExecute(queryList, filterClause);
    }


    /**
     * Executes a custom SQL query with the provided filterClause applying any necessary
     * filters. This method is useful for executing ad-hoc queries where the SQL is
     * dynamically constructed. It throws a SystemException if there is an error during
     * the query execution.
     *
     * @param customQuery The custom SQL query to execute.
     * @param filterClause A map representing the WHERE clause filters to apply to the
     *            query.
     * @return The number of rows affected by the query execution.
     * @throws SystemException If there is an error during the query
     *             execution. @AIGeneratedComment.
     */
    @Override
    public int queryExecute(String customQuery, java.util.Map<String, Object> filterClause) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryExecute(customQuery, filterClause);
    }


    /**
     * Executes a predefined query identified by the queryId, with optional filtering
     * applied through the filterClause. This method allows for execution of commonly used
     * or complex queries that are identified by a unique identifier. It throws a
     * SystemException if there is an error during query execution.
     *
     * @param queryId The identifier of the predefined query to execute.
     * @param filterClause A map representing the WHERE clause filters to apply to the
     *            query.
     * @return The number of rows affected by the query execution.
     * @throws SystemException If there is an error during the query
     *             execution. @AIGeneratedComment.
     */
    @Override
    public int queryExecuteById(String queryId, java.util.Map<String, Object> filterClause) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryExecuteById(queryId, filterClause);
    }


    /**
     * Executes a database query based on a provided QueryContext object. The QueryContext
     * encapsulates all necessary information for executing a query, such as SQL string,
     * filters, and parameters. This method simplifies the execution of queries by
     * abstracting the details into the QueryContext.
     *
     * @param queryContext The context containing all required information to execute the
     *            query.
     * @return A list of objects resulting from the execution of the query described by
     *         the QueryContext.
     * @throws SystemException If there is a system-level failure while executing the
     *             query. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> queryResultSet(com.alepo.se.administrator.specs.QueryContext queryContext)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSet(queryContext);
    }


    /**
     * Executes a custom query and returns a list of results up to the specified
     * maxResult. This method is commonly used when the total number of expected results
     * is manageable within memory and when there is a need to limit the number of results
     * returned by the query. It throws a SystemException if there is an error during the
     * query execution.
     *
     * @param customQuery The custom SQL query to execute.
     * @param maxResult The maximum number of results to return from the query execution.
     * @return A list of objects representing the result set, limited by maxResult.
     * @throws SystemException If there is an error during the query
     *             execution. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> queryResultSet(String customQuery, int maxResult) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSet(customQuery, maxResult);
    }


    /**
     * Executes a custom query and returns a list of results starting from the specified
     * startIndex and up to the maxResult. This method supports pagination of query
     * results and is useful when dealing with large datasets. It throws a SystemException
     * if there is an error during the query execution.
     *
     * @param customQuery The custom SQL query to execute.
     * @param startIndex The starting index for result pagination.
     * @param maxResult The maximum number of results to return from the query execution.
     * @return A list of objects representing the result set within the specified range.
     * @throws SystemException If there is an error during the query
     *             execution. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> queryResultSet(String customQuery, int startIndex, int maxResult)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSet(customQuery, startIndex, maxResult);
    }


    /**
     * Executes a custom database query with additional filters. This method allows for
     * complex queries to be executed with dynamic filtering applied, useful for reports
     * or data extraction where the criteria are not static.
     *
     * @param customQuery The custom SQL query to be executed.
     * @param filters An array of filter criteria to be applied to the query results.
     * @param entityMap A map of entity aliases to their corresponding classes, used for
     *            result type casting.
     * @param filterClause A map containing specific filter conditions to be applied.
     * @return A list of objects resulting from the execution of the custom query with
     *         applied filters. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> queryResultSet(String customQuery, String[] filters, java.util.Map<String, Class<?>> entityMap,
            java.util.Map<String, Object> filterClause) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSet(customQuery, filters, entityMap, filterClause);
    }


    /**
     * Executes a custom database query with additional filters and a specified fetch
     * size. This method is designed to handle complex retrieval operations where the
     * results are limited to a certain number of records (fetchSize). It is useful for
     * pagination or handling large datasets.
     *
     * @param customQuery The custom SQL query to be executed.
     * @param filters An array of filter criteria to be applied to the query results.
     * @param entityMap A map of entity aliases to their corresponding classes, used for
     *            result type casting.
     * @param filterClause A map containing specific filter conditions to be applied.
     * @param fetchSize The number of records to fetch in the result set.
     * @return A list of objects resulting from the execution of the custom query with
     *         applied filters and limited by fetchSize.
     * @throws SystemException If there is a system-level failure while executing the
     *             query. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> queryResultSet(String customQuery, String[] filters, java.util.Map<String, Class<?>> entityMap,
            java.util.Map<String, Object> filterClause, int fetchSize) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSet(customQuery, filters, entityMap, filterClause, fetchSize);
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
    @Override
    public java.util.List<Object> queryResultSet(String customQuery, String[] filters, java.util.Map<String, Class<?>> entityMap,
            java.util.Map<String, Object> filterClause, int startIndex, int fetchSize) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSet(customQuery, filters, entityMap, filterClause, startIndex, fetchSize);
    }


    /**
     * Executes a custom query against a secondary database and returns a list of results.
     * This method allows for filtering and pagination of the results. It is typically
     * used for complex queries that require joining or aggregating data across multiple
     * tables or entities. It throws a SystemException if there is an issue executing the
     * query.
     *
     * @param customQuery The custom SQL query to execute.
     * @param filters An array of filter criteria to apply to the query results.
     * @param entityMap A mapping of entity names to their respective Java class types.
     * @param filterClause A map of filter clauses to be applied to the query.
     * @param startIndex The starting index for result pagination.
     * @param fetchSize The number of results to fetch.
     * @return A list of objects that represent the result set from the query execution.
     * @throws SystemException If there is an error during the database
     *             operation. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Object> queryResultSetFromSecondaryDB(String customQuery, String[] filters, java.util.Map<String, Class<?>> entityMap,
            java.util.Map<String, Object> filterClause, int startIndex, int fetchSize) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSetFromSecondaryDB(customQuery, filters, entityMap, filterClause, startIndex, fetchSize);
    }


    /**
     * Provides an iterator over the results of a custom query execution, allowing for
     * iteration through a subset of the results defined by startCount and endCount. This
     * method is useful for processing large datasets in a memory-efficient manner. It
     * throws a SystemException if there is an error during query execution or result set
     * iteration.
     *
     * @param customQuery The custom SQL query to execute.
     * @param filters An array of filter criteria to apply to the query results.
     * @param entityMap A mapping of entity names to their respective Java class types.
     * @param filterClause A map of filter clauses to be applied to the query.
     * @param startCount The starting index for the subset of results to iterate over.
     * @param endCount The ending index for the subset of results to iterate over.
     * @return An iterator over the specified range of the query result set.
     * @throws SystemException If there is an error during the query execution or result
     *             set iteration. @AIGeneratedComment.
     */
    @Override
    public java.util.Iterator<Object> queryResultSetIterator(String customQuery, String[] filters, java.util.Map<String, Class<?>> entityMap,
            java.util.Map<String, Object> filterClause, int startCount, int endCount) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _customQueryLocalService.queryResultSetIterator(customQuery, filters, entityMap, filterClause, startCount, endCount);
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
    @Override
    public com.alepo.se.administrator.model.CustomQuery updateCustomQuery(com.alepo.se.administrator.model.CustomQuery customQuery)
    {
        return _customQueryLocalService.updateCustomQuery(customQuery);
    }


    @Override
    public CustomQueryLocalService getWrappedService()
    {
        return _customQueryLocalService;
    }


    @Override
    public void setWrappedService(CustomQueryLocalService customQueryLocalService)
    {
        _customQueryLocalService = customQueryLocalService;
    }

    private CustomQueryLocalService _customQueryLocalService;
}