/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.cache.ClusteredCacheManager;
import com.alepo.se.administrator.model.SqlQuery;
import com.alepo.se.administrator.service.SqlQueryLocalServiceUtil;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.util.PropsValues;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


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
    /** Clustered Cache Manager **/
    ClusteredCacheManager clusteredCacheManager;


    /**
     * Instantiates a new Sql queries util.
     */
    private SqlQueriesUtil()
    {
        if (clusteredCacheManager == null)
        {
            synchronized (SqlQueriesUtil.class)
            {
                if (clusteredCacheManager == null)
                {
                    initializeClusteredCacheManager();
                }
            }
        }
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private void initializeClusteredCacheManager()
    {
        try
        {
            Bundle bundle = FrameworkUtil.getBundle(SqlQueriesUtil.class);
            BundleContext bundleContext = bundle.getBundleContext();
            ServiceTracker<ClusteredCacheManager, ClusteredCacheManager> serviceTracker = new ServiceTracker(bundleContext,
                    ClusteredCacheManager.class, null);
            serviceTracker.open();
            clusteredCacheManager = serviceTracker.waitForService(500);
            _logger.trace("ClusteredCacheManager for SqlQueries initialized !" + clusteredCacheManager);
        }
        catch (InterruptedException e)
        {
            _logger.error("Failed to instantiate the KeycloakService!");
        }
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
        if (queryMap.isEmpty() || (PropsValues.CLUSTER_LINK_ENABLED && clusteredCacheManager.isCacheRefreshed(SqlQuery.class.getName())))
        {
            this.queryMap = SqlQueryLocalServiceUtil.getSQLMapByDatabaseType(DBManagerUtil.getDB().getDBType().getName());
            // If cluster is enabled then only change cache.
            if (PropsValues.CLUSTER_LINK_ENABLED)
            {
                clusteredCacheManager.put(SqlQuery.class.getName(), SqlQuery.class.getName());
            }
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
                clusteredCacheManager.delete(SqlQuery.class.getName());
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
                clusteredCacheManager.delete(SqlQuery.class.getName());
                _logger.info("All Queries has been cleared");
            }
        }
    }
}
