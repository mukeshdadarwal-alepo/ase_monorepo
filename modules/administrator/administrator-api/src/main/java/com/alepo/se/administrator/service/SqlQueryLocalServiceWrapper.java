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
 * Provides a wrapper for {@link SqlQueryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SqlQueryLocalService
 * @generated
 */
public class SqlQueryLocalServiceWrapper implements ServiceWrapper<SqlQueryLocalService>, SqlQueryLocalService
{

    public SqlQueryLocalServiceWrapper(SqlQueryLocalService sqlQueryLocalService)
    {
        _sqlQueryLocalService = sqlQueryLocalService;
    }


    /**
     * Adds the sql query to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SqlQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sqlQuery the sql query
     * @return the sql query that was added
     */
    @Override
    public com.alepo.se.administrator.model.SqlQuery addSqlQuery(com.alepo.se.administrator.model.SqlQuery sqlQuery)
    {
        return _sqlQueryLocalService.addSqlQuery(sqlQuery);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sqlQueryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sql query with the primary key. Does not add the sql query to the
     * database.
     *
     * @param sqlid the primary key for the new sql query
     * @return the new sql query
     */
    @Override
    public com.alepo.se.administrator.model.SqlQuery createSqlQuery(long sqlid)
    {
        return _sqlQueryLocalService.createSqlQuery(sqlid);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sqlQueryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the sql query with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SqlQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sqlid the primary key of the sql query
     * @return the sql query that was removed
     * @throws PortalException if a sql query with the primary key could not be found
     */
    @Override
    public com.alepo.se.administrator.model.SqlQuery deleteSqlQuery(long sqlid) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sqlQueryLocalService.deleteSqlQuery(sqlid);
    }


    /**
     * Deletes the sql query from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SqlQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sqlQuery the sql query
     * @return the sql query that was removed
     */
    @Override
    public com.alepo.se.administrator.model.SqlQuery deleteSqlQuery(com.alepo.se.administrator.model.SqlQuery sqlQuery)
    {
        return _sqlQueryLocalService.deleteSqlQuery(sqlQuery);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _sqlQueryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _sqlQueryLocalService.dynamicQuery();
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
        return _sqlQueryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.SqlQueryModelImpl</code>.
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
        return _sqlQueryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.SqlQueryModelImpl</code>.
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
        return _sqlQueryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _sqlQueryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _sqlQueryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.SqlQuery fetchSqlQuery(long sqlid)
    {
        return _sqlQueryLocalService.fetchSqlQuery(sqlid);
    }


    /**
     * Finds and returns a list of SqlQuery objects that are compatible with the specified
     * database type. This method is typically used to retrieve all queries that can be
     * executed on a given database, ensuring compatibility and preventing execution
     * errors.
     *
     * @param databaseType The type of the database for which SQL queries are being
     *            retrieved.
     * @return A list of SqlQuery objects that are suitable for the specified database
     *         type.
     * @throws SystemException If there is an issue accessing the database or retrieving
     *             the queries. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.SqlQuery> findByDatabaseType(String databaseType)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _sqlQueryLocalService.findByDatabaseType(databaseType);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _sqlQueryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _sqlQueryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _sqlQueryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sqlQueryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a map of SQL queries keyed by their identifiers, specific to the provided
     * database type. This method ensures that the appropriate SQL queries are used
     * according to the database in use, enabling database-specific optimizations and
     * syntax.
     *
     * @param databaseType The type of the database for which the SQL map is requested.
     * @return A map where the keys are query identifiers and the values are the
     *         corresponding SQL strings.
     * @throws SystemException If there is an issue accessing the database or retrieving
     *             the queries. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, String> getSQLMapByDatabaseType(String databaseType) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _sqlQueryLocalService.getSQLMapByDatabaseType(databaseType);
    }


    /**
     * Returns a range of all the sql queries.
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
     * <code>com.alepo.se.administrator.model.impl.SqlQueryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @return the range of sql queries
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.SqlQuery> getSqlQueries(int start, int end)
    {
        return _sqlQueryLocalService.getSqlQueries(start, end);
    }


    /**
     * Returns the number of sql queries.
     *
     * @return the number of sql queries
     */
    @Override
    public int getSqlQueriesCount()
    {
        return _sqlQueryLocalService.getSqlQueriesCount();
    }


    /**
     * Returns the sql query with the primary key.
     *
     * @param sqlid the primary key of the sql query
     * @return the sql query
     * @throws PortalException if a sql query with the primary key could not be found
     */
    @Override
    public com.alepo.se.administrator.model.SqlQuery getSqlQuery(long sqlid) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sqlQueryLocalService.getSqlQuery(sqlid);
    }


    /**
     * Updates the sql query in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SqlQueryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sqlQuery the sql query
     * @return the sql query that was updated
     */
    @Override
    public com.alepo.se.administrator.model.SqlQuery updateSqlQuery(com.alepo.se.administrator.model.SqlQuery sqlQuery)
    {
        return _sqlQueryLocalService.updateSqlQuery(sqlQuery);
    }


    @Override
    public SqlQueryLocalService getWrappedService()
    {
        return _sqlQueryLocalService;
    }


    @Override
    public void setWrappedService(SqlQueryLocalService sqlQueryLocalService)
    {
        _sqlQueryLocalService = sqlQueryLocalService;
    }

    private SqlQueryLocalService _sqlQueryLocalService;
}