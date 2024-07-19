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
package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.service.persistence.SqlQueryUtil;
import com.alepo.se.administrator.model.SqlQuery;
import com.alepo.se.administrator.service.base.SqlQueryLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the sql query local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.SqlQueryLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SqlQueryLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.SqlQuery", service = AopService.class)
public class SqlQueryLocalServiceImpl extends SqlQueryLocalServiceBaseImpl
{

    private static final Log _logger = LogFactoryUtil.getLog(SqlQueryLocalServiceImpl.class);


    /**
     * Returns the SQL queries based on database type e.g. MYSQL/ORACLE.
     *
     * @param databaseType the database type
     * @return the list
     * @throws SystemException the system exception
     */
    public List<SqlQuery> findByDatabaseType(String databaseType) throws SystemException
    {
        List<SqlQuery> allSqlQueries = new ArrayList<SqlQuery>();

        /**
         * While inserting SQL queries via Liquibase tool using SQLQueries.sql,
         * DatabaseType is going in lowercase, whereas it is mentioned in uppercase in the schema.
         * When any insertion is done via changeset through .xml files, it is preserving the case
         * and going as 'ALL'.
         *
         * To handle both types of data, the code has been modified to get all the queries
         * having Database type as both "all" and "ALL".
         */
        List<SqlQuery> queriesListAll = new ArrayList<SqlQuery>();
        queriesListAll.addAll(SqlQueryUtil.findByDatabaseType("all"));
        queriesListAll.addAll(SqlQueryUtil.findByDatabaseType("ALL"));

        List<SqlQuery> queriesListDatabaseSpecific = SqlQueryUtil.findByDatabaseType(databaseType);
        allSqlQueries.addAll(queriesListAll);
        allSqlQueries.addAll(queriesListDatabaseSpecific);
        return allSqlQueries;
    }


    /**
     * Returns the map <queryId,sqlQuery> of SQL queries based on database type e.g.
     * MYSQL/ORACLE.
     *
     * @param databaseType the database type
     * @return the SQL map by database type
     * @throws SystemException the system exception
     */
    public Map<String, String> getSQLMapByDatabaseType(String databaseType) throws SystemException
    {
        Map<String, String> queryMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        List<SqlQuery> queriesList = findByDatabaseType(databaseType);
        for (SqlQuery queryRecord : queriesList)
        {
            queryMap.put(queryRecord.getQueryid(), queryRecord.getSqlquery());
        }
        return queryMap;
    }
}