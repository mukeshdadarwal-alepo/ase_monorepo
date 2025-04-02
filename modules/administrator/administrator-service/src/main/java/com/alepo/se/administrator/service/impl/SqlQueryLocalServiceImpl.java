package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.service.persistence.SqlQueryUtil;
import com.alepo.se.administrator.model.SqlQuery;
import com.alepo.se.administrator.service.base.SqlQueryLocalServiceBaseImpl;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

import org.osgi.service.component.annotations.Component;


/**
 * The SqlQueryLocalServiceImpl class provides a concrete implementation of the
 * SqlQueryLocalService interface. It serves as a service layer responsible for handling
 * business logic related to SQL query operations. This class may interact with the
 * database to perform CRUD operations on SQL queries and provides methods to retrieve
 * queries based on database types.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.SqlQuery", service = AopService.class)
public class SqlQueryLocalServiceImpl extends SqlQueryLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.SqlQueryLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.SqlQueryLocalServiceUtil</code>.
     */

    private static final Log _logger = LogFactoryUtil.getLog(SqlQueryLocalServiceImpl.class);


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
     *             the queries.
     *
     * @AIGeneratedComment.
     */
    public List<SqlQuery> findByDatabaseType(String databaseType) throws SystemException
    {
        List<SqlQuery> allSqlQueries = new ArrayList<SqlQuery>();
        /**
         * While inserting SQL queries via Liquibase tool using SQLQueries.sql,
         * DatabaseType is going in lowercase, whereas it is mentioned in uppercase in the
         * schema. When any insertion is done via changeset through .xml files, it is
         * preserving the case and going as 'ALL'.
         *
         * To handle both types of data, the code has been modified to get all the queries
         * having Database type as both "all" and "ALL".
         */
        // default seed data
        List<SqlQuery> queriesListAll = new ArrayList<SqlQuery>();
        queriesListAll.addAll(SqlQueryUtil.findByDatabaseType("all", 0));
        queriesListAll.addAll(SqlQueryUtil.findByDatabaseType("ALL", 0));
        List<SqlQuery> queriesListDatabaseSpecific = SqlQueryUtil.findByDatabaseType(databaseType, 0);
        allSqlQueries.addAll(queriesListAll);
        allSqlQueries.addAll(queriesListDatabaseSpecific);
        List<Company> allCompanies = CompanyLocalServiceUtil.getCompanies();
        for (Company company : allCompanies)
        {
            allSqlQueries.addAll(SqlQueryUtil.findByDatabaseType("all", company.getCompanyId()));
            allSqlQueries.addAll(SqlQueryUtil.findByDatabaseType("ALL", company.getCompanyId()));
            allSqlQueries.addAll(SqlQueryUtil.findByDatabaseType(databaseType, company.getCompanyId()));
        }
        return allSqlQueries;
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
     *             the queries.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getSQLMapByDatabaseType(String databaseType) throws SystemException
    {
        Map<String, String> queryMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        List<SqlQuery> queriesList = findByDatabaseType(databaseType);
        for (SqlQuery queryRecord : queriesList)
        {
            if (queryRecord.getCompanyId() > 0)
            {
                queryMap.put(queryRecord.getCompanyId() + StringPool.UNDERLINE + queryRecord.getQueryid(), queryRecord.getSqlquery());
            }
            else
            {
                queryMap.put(queryRecord.getQueryid(), queryRecord.getSqlquery());
            }
        }
        return queryMap;
    }
}
