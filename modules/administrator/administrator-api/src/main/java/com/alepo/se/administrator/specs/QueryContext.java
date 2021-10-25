/*
 * Alepo Copyright
 */
package com.alepo.se.administrator.specs;

import com.alepo.se.administrator.custom.exception.QueryNotFoundException;

import java.util.Map;


// TODO: Auto-generated Javadoc
/**
 * The Interface QueryContext.
 */
public interface QueryContext
{

    /**
     * Gets the query id.
     *
     * @return the query id
     * @throws QueryNotFoundException the query not found exception
     */
    public String getQueryId() throws QueryNotFoundException;


    /**
     * Sets the query id.
     *
     * @param queryId the new query id
     * @throws QueryNotFoundException the query not found exception
     */
    public void setQueryId(String queryId) throws QueryNotFoundException;


    /**
     * Gets the filters.
     *
     * @return the filters
     */
    public String[] getFilters();


    /**
     * Adds the filters.
     *
     * @param filter the filter
     */
    public void addFilters(String filter);


    /**
     * Gets the entity map.
     *
     * @return the entity map
     */
    public Map<String, Class<?>> getEntityMap();


    /**
     * Adds the entity map.
     *
     * @param key the key
     * @param value the value
     */
    public void addEntityMap(String key, Class<?> value);


    /**
     * Gets the filter clause.
     *
     * @return the filter clause
     */
    public Map<String, Object> getFilterClause();


    /**
     * Adds the filter clause.
     *
     * @param key the key
     * @param value the value
     */
    public void addFilterClause(String key, Object value);


    /**
     * Gets the start count.
     *
     * @return the start count
     */
    public int getStartCount();


    /**
     * Sets the start count.
     *
     * @param startCount the new start count
     */
    public void setStartCount(int startCount);


    /**
     * Gets the max count.
     *
     * @return the max count
     */
    public int getMaxCount();


    /**
     * Sets the max count.
     *
     * @param maxCount the new max count
     */
    public void setMaxCount(int maxCount);


    /**
     * Gets the hibernate session id.
     *
     * @return the hibernate session id
     */
    public String getHibernateSessionId();


    /**
     * Gets the custom query.
     *
     * @return the custom query
     */
    public String getCustomQuery();


    /**
     * Sets the custom query.
     *
     * @param customQuery the new custom query
     */
    public void setCustomQuery(String customQuery);
}
