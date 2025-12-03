package com.alepo.se.workflow.utils;

import com.alepo.se.administrator.cache.ClusteredCacheManager;
import com.alepo.se.administrator.model.SqlQuery;
import com.alepo.se.administrator.service.SqlQueryLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.db.DBManagerUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.util.PropsValues;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

import org.apache.commons.lang.StringUtils;
import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The SqlQueriesUtil class serves as a utility for managing SQL query strings.
 *
 * This class provides a centralized repository for commonly used SQL queries and related
 * operations. It is designed to ensure consistency and reusability of SQL code throughout
 * the application. Methods within this class are expected to return pre-formatted SQL
 * query strings that can be directly used or further modified by the calling code.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class SqlQueriesUtil
{

    private static final Log _logger = LogFactoryUtil.getLog(SqlQueriesUtil.class);
    /**
     * A thread-safe map that holds the SQL queries with their corresponding identifiers.
     * The map is ordered by the natural ordering of its keys, or by a Comparator provided
     * at map creation time, depending on which constructor is used. In this case, the
     * String.CASE_INSENSITIVE_ORDER is used to allow case-insensitive query lookups.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> queryMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    ClusteredCacheManager clusteredCacheManager;


    /**
     * Private constructor for SqlQueriesUtil. This constructor is private to prevent
     * instantiation of the class from outside, ensuring that the class is a singleton. It
     * typically contains initialization logic for the instance.
     *
     * @AIGeneratedComment.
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


    /**
     * Initializes the clustered cache manager which is responsible for managing the
     * distributed cache for SQL queries. This method sets up the necessary configurations
     * for the cache to function across multiple instances in a clustered environment.
     *
     * @AIGeneratedComment.
     */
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
     * A static inner class to hold the singleton instance of SqlQueriesUtil. This holder
     * pattern is used to create thread-safe singletons in Java.
     *
     * @AIGeneratedComment.
     */
    private static class SqlQueryInstanceHolder
    {

        /**
         * The single instance of SqlQueriesUtil class that is initialized at class
         * loading time. This static instance is returned by the getInstance() method.
         *
         * @AIGeneratedComment.
         */
        private static final SqlQueriesUtil instance = new SqlQueriesUtil();
    }


    /**
     * Provides the singleton instance of the SqlQueriesUtil class. This method ensures
     * that only one instance of the SqlQueriesUtil is created and provides a global point
     * of access to it.
     *
     * @return The singleton instance of the SqlQueriesUtil class.
     *
     * @AIGeneratedComment.
     */
    public static SqlQueriesUtil getInstance()
    {
        return SqlQueryInstanceHolder.instance;
    }


    /**
     * Fetches all SQL queries from the database and stores them in the internal query
     * map. This method is typically called during initialization to populate the query
     * map with all available queries.
     *
     * @return A map of query identifiers to their corresponding SQL query strings.
     *
     * @AIGeneratedComment.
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
     * Retrieves the SQL query string associated with the given query identifier. If the
     * identifier does not exist in the query map, a null value is returned. This method
     * is typically used to fetch a query to execute against the database.
     *
     * @param _queryId The unique identifier for the query to retrieve.
     * @return The SQL query string, or null if the identifier is not found.
     *
     * @AIGeneratedComment.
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
            query = StringUtils.isBlank(queryMap.get(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + _queryId))
                    ? queryMap.get(_queryId)
                    : queryMap.get(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + _queryId);
        }
        if (StringUtils.isBlank(query))
        {
            _logger.error("No Sql Query with sqlid: " + _queryId + " found so assigning the queryId to query.");
            query = _queryId;
        }
        return query;
    }


    /**
     * Completely clears all queries from the internal query map. This method is used to
     * reset the state of the query map, typically for cleanup purposes or when
     * reinitializing the query store is required.
     *
     * @AIGeneratedComment.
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


    /**
     * Clears all cached queries from the internal cache. This method should be called
     * when the cache needs to be refreshed, for example, when the underlying database
     * queries have been updated and the cache should reflect these changes.
     *
     * @AIGeneratedComment.
     */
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
