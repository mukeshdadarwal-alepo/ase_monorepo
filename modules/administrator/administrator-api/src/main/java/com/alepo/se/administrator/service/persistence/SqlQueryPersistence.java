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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.exception.NoSuchSqlQueryException;
import com.alepo.se.administrator.model.SqlQuery;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the sql query service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SqlQueryUtil
 * @generated
 */
@ProviderType
public interface SqlQueryPersistence extends BasePersistence<SqlQuery>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link SqlQueryUtil}
     * to access the sql query persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the sql queries where databasetype = &#63; and companyId = &#63;.
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @return the matching sql queries
     */
    public java.util.List<SqlQuery> findByDatabaseType(String databasetype, long companyId);


    /**
     * Returns a range of all the sql queries where databasetype = &#63; and companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @return the range of matching sql queries
     */
    public java.util.List<SqlQuery> findByDatabaseType(String databasetype, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the sql queries where databasetype = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sql queries
     */
    public java.util.List<SqlQuery> findByDatabaseType(String databasetype, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator);


    /**
     * Returns an ordered range of all the sql queries where databasetype = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sql queries
     */
    public java.util.List<SqlQuery> findByDatabaseType(String databasetype, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sql query in the ordered set where databasetype = &#63; and
     * companyId = &#63;.
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sql query
     * @throws NoSuchSqlQueryException if a matching sql query could not be found
     */
    public SqlQuery findByDatabaseType_First(String databasetype, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator) throws NoSuchSqlQueryException;


    /**
     * Returns the first sql query in the ordered set where databasetype = &#63; and
     * companyId = &#63;.
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sql query, or <code>null</code> if a matching sql query
     *         could not be found
     */
    public SqlQuery fetchByDatabaseType_First(String databasetype, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator);


    /**
     * Returns the last sql query in the ordered set where databasetype = &#63; and
     * companyId = &#63;.
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sql query
     * @throws NoSuchSqlQueryException if a matching sql query could not be found
     */
    public SqlQuery findByDatabaseType_Last(String databasetype, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator) throws NoSuchSqlQueryException;


    /**
     * Returns the last sql query in the ordered set where databasetype = &#63; and
     * companyId = &#63;.
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sql query, or <code>null</code> if a matching sql query
     *         could not be found
     */
    public SqlQuery fetchByDatabaseType_Last(String databasetype, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator);


    /**
     * Returns the sql queries before and after the current sql query in the ordered set
     * where databasetype = &#63; and companyId = &#63;.
     *
     * @param sqlid the primary key of the current sql query
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sql query
     * @throws NoSuchSqlQueryException if a sql query with the primary key could not be
     *             found
     */
    public SqlQuery[] findByDatabaseType_PrevAndNext(long sqlid, String databasetype, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator) throws NoSuchSqlQueryException;


    /**
     * Removes all the sql queries where databasetype = &#63; and companyId = &#63; from
     * the database.
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     */
    public void removeByDatabaseType(String databasetype, long companyId);


    /**
     * Returns the number of sql queries where databasetype = &#63; and companyId = &#63;.
     *
     * @param databasetype the databasetype
     * @param companyId the company ID
     * @return the number of matching sql queries
     */
    public int countByDatabaseType(String databasetype, long companyId);


    /**
     * Returns all the sql queries where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching sql queries
     */
    public java.util.List<SqlQuery> findByCompanyId(long companyId);


    /**
     * Returns a range of all the sql queries where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @return the range of matching sql queries
     */
    public java.util.List<SqlQuery> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the sql queries where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching sql queries
     */
    public java.util.List<SqlQuery> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator);


    /**
     * Returns an ordered range of all the sql queries where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching sql queries
     */
    public java.util.List<SqlQuery> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first sql query in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sql query
     * @throws NoSuchSqlQueryException if a matching sql query could not be found
     */
    public SqlQuery findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator)
            throws NoSuchSqlQueryException;


    /**
     * Returns the first sql query in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching sql query, or <code>null</code> if a matching sql query
     *         could not be found
     */
    public SqlQuery fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator);


    /**
     * Returns the last sql query in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sql query
     * @throws NoSuchSqlQueryException if a matching sql query could not be found
     */
    public SqlQuery findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator)
            throws NoSuchSqlQueryException;


    /**
     * Returns the last sql query in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching sql query, or <code>null</code> if a matching sql query
     *         could not be found
     */
    public SqlQuery fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator);


    /**
     * Returns the sql queries before and after the current sql query in the ordered set
     * where companyId = &#63;.
     *
     * @param sqlid the primary key of the current sql query
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next sql query
     * @throws NoSuchSqlQueryException if a sql query with the primary key could not be
     *             found
     */
    public SqlQuery[] findByCompanyId_PrevAndNext(long sqlid, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator) throws NoSuchSqlQueryException;


    /**
     * Removes all the sql queries where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of sql queries where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching sql queries
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the sql query in the entity cache if it is enabled.
     *
     * @param sqlQuery the sql query
     */
    public void cacheResult(SqlQuery sqlQuery);


    /**
     * Caches the sql queries in the entity cache if it is enabled.
     *
     * @param sqlQueries the sql queries
     */
    public void cacheResult(java.util.List<SqlQuery> sqlQueries);


    /**
     * Creates a new sql query with the primary key. Does not add the sql query to the
     * database.
     *
     * @param sqlid the primary key for the new sql query
     * @return the new sql query
     */
    public SqlQuery create(long sqlid);


    /**
     * Removes the sql query with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param sqlid the primary key of the sql query
     * @return the sql query that was removed
     * @throws NoSuchSqlQueryException if a sql query with the primary key could not be
     *             found
     */
    public SqlQuery remove(long sqlid) throws NoSuchSqlQueryException;


    public SqlQuery updateImpl(SqlQuery sqlQuery);


    /**
     * Returns the sql query with the primary key or throws a
     * <code>NoSuchSqlQueryException</code> if it could not be found.
     *
     * @param sqlid the primary key of the sql query
     * @return the sql query
     * @throws NoSuchSqlQueryException if a sql query with the primary key could not be
     *             found
     */
    public SqlQuery findByPrimaryKey(long sqlid) throws NoSuchSqlQueryException;


    /**
     * Returns the sql query with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param sqlid the primary key of the sql query
     * @return the sql query, or <code>null</code> if a sql query with the primary key
     *         could not be found
     */
    public SqlQuery fetchByPrimaryKey(long sqlid);


    /**
     * Returns all the sql queries.
     *
     * @return the sql queries
     */
    public java.util.List<SqlQuery> findAll();


    /**
     * Returns a range of all the sql queries.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @return the range of sql queries
     */
    public java.util.List<SqlQuery> findAll(int start, int end);


    /**
     * Returns an ordered range of all the sql queries.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of sql queries
     */
    public java.util.List<SqlQuery> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator);


    /**
     * Returns an ordered range of all the sql queries.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SqlQueryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sql queries
     * @param end the upper bound of the range of sql queries (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of sql queries
     */
    public java.util.List<SqlQuery> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SqlQuery> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the sql queries from the database.
     */
    public void removeAll();


    /**
     * Returns the number of sql queries.
     *
     * @return the number of sql queries
     */
    public int countAll();
}