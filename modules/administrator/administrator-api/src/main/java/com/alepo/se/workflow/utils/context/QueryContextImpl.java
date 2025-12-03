package com.alepo.se.workflow.utils.context;

import com.alepo.se.administrator.custom.exception.QueryNotFoundException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.specs.QueryContext;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;


/**
 * The QueryContextImpl class implements the QueryContext interface and provides a
 * concrete implementation for managing query contexts.
 *
 * This class is responsible for storing query identifiers and the associated filters that
 * can be applied to a query. It allows for the dynamic addition and retrieval of filters
 * as well as setting and getting the unique identifier for the query context.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class QueryContextImpl implements QueryContext
{

    private String customQuery;
    private String queryId;
    /**
     * A list to hold the filters that can be applied to the query context. This list is
     * initialized as an empty ArrayList of Strings.
     *
     * @AIGeneratedComment.
     */
    private final List<String> filtersList = new ArrayList<String>();
    private Map<String, Class<?>> entityMap;
    private Map<String, Object> filterClause;
    private int startCount = 0;
    private int maxCount = 100;
    private String hibernateSessionId;
    protected static final Log logger = LogFactoryUtil.getLog(QueryContextImpl.class);
    List<String> configuredQueryList = new ArrayList<String>();
    private static Hashtable<Object, Object> props;


    /**
     * Constructor for QueryContextImpl that initializes the context with a specific query
     * identifier. It may throw exceptions if the query identifier is not found or if a
     * system error occurs.
     *
     * @param queryId The unique identifier for the query to be associated with this
     *            context.
     * @throws QueryNotFoundException if the query identifier does not correspond to any
     *             known query.
     * @throws SystemException if a system error prevents the context from being
     *             initialized.
     *
     * @AIGeneratedComment.
     */
    public QueryContextImpl(String queryId) throws QueryNotFoundException, SystemException
    {
        try
        {
            configuredQueryList = Arrays.asList(SystemConfigurationsLocalServiceUtil
                    .getSystemConfigurationValue("admin", "SECONDARY_DATA_SOURCE", " secondaryDataSource").split(","));
        }
        catch (RuntimeException e)
        {
            logger.warn("Secondary database configuration not found!");
        }
        if (configuredQueryList.contains(queryId))
        {
            this.hibernateSessionId = "secondarySessionFactory";
        }
        else
        {
            this.hibernateSessionId = "liferaySessionFactory";
        }
    }


    /**
     * Gets the query identifier associated with this context. This method is used to
     * retrieve the unique identifier that has been set for the query context.
     *
     * @return The query identifier as a String.
     *
     * @AIGeneratedComment.
     */
    public String getQueryId()
    {
        return queryId;
    }


    /**
     * Sets the query identifier for the context. This method is used to associate a
     * unique identifier with the query context.
     *
     * @param queryId The unique identifier for the query context.
     *
     * @AIGeneratedComment.
     */
    public void setQueryId(String queryId)
    {
        this.queryId = queryId;
    }


    /**
     * Retrieves the current array of filters. This method provides access to the list of
     * filters that have been added to the query context.
     *
     * @return An array of filter strings currently in the filters list.
     *
     * @AIGeneratedComment.
     */
    public String[] getFilters()
    {
        return filtersList.toArray(new String[filtersList.size()]);
    }


    /**
     * Adds a new filter to the filters list. This method allows dynamic addition of
     * filters to be applied to a query context.
     *
     * @param filter The filter to be added to the current list of filters.
     *
     * @AIGeneratedComment.
     */
    public void addFilters(String filter)
    {
        filtersList.add(filter);
    }


    public Map<String, Class<?>> getEntityMap()
    {
        return entityMap;
    }


    /**
     * Maps an entity key to a specific class type.
     *
     * This method is used to associate a key, which may be used in filter clauses or
     * custom queries, with a specific class type that represents an entity in the
     * database. This mapping is necessary for the query mechanism to correctly interpret
     * and handle the entities involved in the query.
     *
     * @param key the key representing an entity
     * @param value the class type corresponding to the entity
     *
     * @AIGeneratedComment.
     */
    public void addEntityMap(String key, Class<?> value)
    {
        entityMap.put(key, value);
    }


    /**
     * Retrieves the map of filter clauses added to the query criteria.
     *
     * This method returns a map containing all the key-value pairs that have been added
     * as filter criteria for the database query. The map represents the current state of
     * filters that will be applied when the query is executed.
     *
     * @return a map of filter clauses
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getFilterClause()
    {
        return filterClause;
    }


    /**
     * Adds a filter clause to the query criteria.
     *
     * This method allows the addition of a key-value pair to the query criteria, which
     * will be used to filter the query results. Multiple filter clauses can be added to
     * refine the search criteria for the database query.
     *
     * @param key the field name or key to filter by
     * @param value the value to match for the specified key in the filter
     *
     * @AIGeneratedComment.
     */
    public void addFilterClause(String key, Object value)
    {
        filterClause.put(key, value);
    }


    /**
     * Gets the starting position for record retrieval in a query.
     *
     * This method returns the offset value that determines from which record the query
     * results will start. If setStartCount has not been called, this may return a default
     * or uninitialized value.
     *
     * @return the starting position (offset) for record retrieval
     *
     * @AIGeneratedComment.
     */
    public int getStartCount()
    {
        return startCount;
    }


    /**
     * Sets the starting position for record retrieval in a query.
     *
     * This method is used in conjunction with setMaxCount to implement pagination in
     * query results. It sets the offset from which records will start being retrieved,
     * effectively skipping a number of records equal to startCount.
     *
     * @param startCount the starting position (offset) for record retrieval
     *
     * @AIGeneratedComment.
     */
    public void setStartCount(int startCount)
    {
        this.startCount = startCount;
    }


    /**
     * Gets the maximum number of records that can be retrieved by a query.
     *
     * This method returns the limit set on the number of records that a database query
     * can return. If setMaxCount has not been called, this may return a default or
     * uninitialized value.
     *
     * @return the maximum number of records to be returned by a query
     *
     * @AIGeneratedComment.
     */
    public int getMaxCount()
    {
        return maxCount;
    }


    /**
     * Sets the maximum number of records to be retrieved by a query.
     *
     * This method is used to limit the result set of a database query to a specific
     * number of records. It is particularly useful for implementing pagination or to
     * prevent retrieving excessively large data sets that could impact performance.
     *
     * @param maxCount the maximum number of records the query should return
     *
     * @AIGeneratedComment.
     */
    public void setMaxCount(int maxCount)
    {
        this.maxCount = maxCount;
    }


    /**
     * Gets the identifier of the Hibernate session associated with this instance.
     *
     * This method is typically used for debugging or logging purposes to track the
     * Hibernate session being used for the database operations within this instance.
     *
     * @return the identifier of the Hibernate session
     *
     * @AIGeneratedComment.
     */
    public String getHibernateSessionId()
    {
        return hibernateSessionId;
    }


    /**
     * Retrieves the custom HQL query string set for this instance.
     *
     * This method returns the custom Hibernate Query Language (HQL) string that has been
     * set using setCustomQuery. If no custom query has been set, this method may return
     * null or an empty string.
     *
     * @return the custom HQL query string, or null/empty string if not set
     *
     * @AIGeneratedComment.
     */
    public String getCustomQuery()
    {
        return customQuery;
    }


    /**
     * Sets the custom HQL query string for this instance.
     *
     * This method allows setting a custom Hibernate Query Language (HQL) string that can
     * be used to perform complex queries on the database. This is useful when predefined
     * methods are not sufficient or when a specific query optimization is required.
     *
     * @param customQuery the custom HQL query string to set
     *
     * @AIGeneratedComment.
     */
    public void setCustomQuery(String customQuery)
    {
        this.customQuery = customQuery;
    }
}