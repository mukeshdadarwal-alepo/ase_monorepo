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

import com.alepo.se.administrator.model.SqlQuery;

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
 * Provides the local service utility for SqlQuery. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.SqlQueryLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SqlQueryLocalService
 * @generated
 */
public class SqlQueryLocalServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.SqlQueryLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */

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
    public static SqlQuery addSqlQuery(SqlQuery sqlQuery)
    {
        return getService().addSqlQuery(sqlQuery);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sql query with the primary key. Does not add the sql query to the
     * database.
     *
     * @param sqlid the primary key for the new sql query
     * @return the new sql query
     */
    public static SqlQuery createSqlQuery(long sqlid)
    {
        return getService().createSqlQuery(sqlid);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static SqlQuery deleteSqlQuery(long sqlid) throws PortalException
    {
        return getService().deleteSqlQuery(sqlid);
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
    public static SqlQuery deleteSqlQuery(SqlQuery sqlQuery)
    {
        return getService().deleteSqlQuery(sqlQuery);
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
     * <code>com.alepo.se.administrator.model.impl.SqlQueryModelImpl</code>.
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


    public static SqlQuery fetchSqlQuery(long sqlid)
    {
        return getService().fetchSqlQuery(sqlid);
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
    public static List<SqlQuery> findByDatabaseType(String databaseType) throws SystemException
    {
        return getService().findByDatabaseType(databaseType);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static Map<String, String> getSQLMapByDatabaseType(String databaseType) throws SystemException
    {
        return getService().getSQLMapByDatabaseType(databaseType);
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
    public static List<SqlQuery> getSqlQueries(int start, int end)
    {
        return getService().getSqlQueries(start, end);
    }


    /**
     * Returns the number of sql queries.
     *
     * @return the number of sql queries
     */
    public static int getSqlQueriesCount()
    {
        return getService().getSqlQueriesCount();
    }


    /**
     * Returns the sql query with the primary key.
     *
     * @param sqlid the primary key of the sql query
     * @return the sql query
     * @throws PortalException if a sql query with the primary key could not be found
     */
    public static SqlQuery getSqlQuery(long sqlid) throws PortalException
    {
        return getService().getSqlQuery(sqlid);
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
    public static SqlQuery updateSqlQuery(SqlQuery sqlQuery)
    {
        return getService().updateSqlQuery(sqlQuery);
    }


    public static SqlQueryLocalService getService()
    {
        return _service;
    }

    private static volatile SqlQueryLocalService _service;
}