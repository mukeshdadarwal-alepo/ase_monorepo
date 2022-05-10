/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.service.SqlQueryLocalServiceUtil;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class SqlQueriesUtil contains the utility methods to manage the Sql statements run
 * by the Sql query.
 * 
 */
public final class SqlQueriesUtil
{

    /** The Constant _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(SqlQueriesUtil.class);
    /** The query map. */
    private Map<String, String> queryMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);


    /**
     * Instantiates a new Sql queries util.
     */
    private SqlQueriesUtil()
    {
    }

    /**
     * The class SqlQueryInstanceHolder.
     */
    private static class SqlQueryInstanceHolder
    {

        /** The Constant instance. */
        private static final SqlQueriesUtil instance = new SqlQueriesUtil();
    }


    /**
     * Returns the single instance of Sql Queries Util.
     * 
     * @return single instance of SqlQueriesUtil
     */
    public static SqlQueriesUtil getInstance()
    {
        return SqlQueryInstanceHolder.instance;
    }


    /**
     * Fetches the queries from database.
     * 
     * @return Map of sql queries
     */
    public Map<String, String> fetchQueriesFromDataBase()
    {
        if (queryMap.isEmpty())
        {
            this.queryMap = SqlQueryLocalServiceUtil.getSQLMapByDatabaseType(DBManagerUtil.getDB().getDBType().getName());
        }
        return queryMap;
    }


    /**
     * Returns the query.
     * 
     * @param _queryId the _query id
     * @return Sql Query from database corresponding to the _query
     */
    public String getQuery(String _queryId)
    {
        String query = "";
        String dbspecificFetchedQuery;
        String dbSpecificQuery = _queryId + "." + DBManagerUtil.getDB().getDBType().getName();
        fetchQueriesFromDataBase();
        dbspecificFetchedQuery = queryMap.get(dbSpecificQuery);
        if (StringUtils.isNotBlank(dbspecificFetchedQuery))
        {
            query = dbspecificFetchedQuery;
        }
        if (StringUtils.isBlank(dbspecificFetchedQuery))
        {
            _logger.trace(DBManagerUtil.getDB().getDBType().getName() + " Database Specific Query is not configured using default one");
            query = queryMap.get(_queryId);
        }
        if (StringUtils.isBlank(query))
        {
            _logger.error("No Sql Query with sqlid: " + _queryId + " found so assigning the queryId to query.");
            query = _queryId;
        }
        return query;
    }


    /**
     * Clears the query map.
     */
    public void clearAllQueries()
    {
        if (queryMap != null)
        {
            synchronized (queryMap)
            {
                queryMap.clear();
                _logger.info("All Queries has been cleared");
            }
        }
        try
        {
            SqlQueryLocalServiceUtil.updateSqlQuery(SqlQueryLocalServiceUtil.getSqlQuery(1L));
        }
        catch (PortalException e)
        {
            _logger.info("Error Occurred" + e.getMessage());
        }
    }


    public void clearCacheQueries()
    {
        if (queryMap != null)
        {
            synchronized (queryMap)
            {
                queryMap.clear();
                _logger.info("All Queries has been cleared");
            }
        }
    }
}
