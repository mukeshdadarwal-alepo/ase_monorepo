/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class QueryContextImpl contains the utility methods for switching between the database i.e from primary to secondary and vice-a-versa. 
 */
public class QueryContextImpl implements QueryContext
{

    /** The custom query. */
    private String customQuery;
    
    /** The query id. */
    private String queryId;
    
    /** The filters list. */
    private final List<String> filtersList = new ArrayList<String>();
    
    /** The entity map. */
    private Map<String, Class<?>> entityMap;
    
    /** The filter clause. */
    private Map<String, Object> filterClause;
    
    /** The start count. */
    private int startCount = 0;
    
    /** The max count. */
    private int maxCount = 100;
    
    /** The hibernate session id. */
    private String hibernateSessionId;
    
    /** The logger. */
    protected static final Log logger = LogFactoryUtil.getLog(QueryContextImpl.class);
    
    /** The configured query list. */
    List<String> configuredQueryList = null;
    
    /** The props. */
    private static Hashtable<Object, Object> props;


    /**
     * This constructor can be used when we have the custom query. The purpose of this
     * constructor is to find out desired Hibernate Session Id configured in the
     * system configuration. It does not extract the customQuery from any file. Hence when
     * using this constructor it is must to set customQuery property.
     *
     * @param queryId the query id
     * @throws QueryNotFoundException the query not found exception
     * @throws SystemException the system exception
     */
    public QueryContextImpl(String queryId) throws QueryNotFoundException, SystemException
    {
        configuredQueryList = Arrays.asList(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin",
                "SECONDARY_DATA_SOURCE", " secondaryDataSource").split(","));
        /*
         * Arrays.asList(ConfUtil.getInstance() .getKeyValue("[SECONDARY_DATA_SOURCE]",
         * "secondaryDataSource", "admin.conf").split(","));
         */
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
     * Returns the query id.
     *
     * @return the query id
     */
    public String getQueryId()
    {
        return queryId;
    }


    /**
     * Sets the query id.
     *
     * @param queryId the new query id
     */
    public void setQueryId(String queryId)
    {
        this.queryId = queryId;
    }


    /**
     * Returns the filters.
     *
     * @return the filters
     */
    public String[] getFilters()
    {
        return filtersList.toArray(new String[filtersList.size()]);
    }


    /**
     * Adds the filters.
     *
     * @param filter the filter
     */
    public void addFilters(String filter)
    {
        filtersList.add(filter);
    }


    /**
     * Returns the entity map.
     *
     * @return the entity map
     */
    public Map<String, Class<?>> getEntityMap()
    {
        return entityMap;
    }


    /**
     * Adds the entity map.
     *
     * @param key the key
     * @param value the value
     */
    public void addEntityMap(String key, Class<?> value)
    {
        entityMap.put(key, value);
    }


    /**
     * Returns the filter clause.
     *
     * @return the filter clause
     */
    public Map<String, Object> getFilterClause()
    {
        return filterClause;
    }


    /**
     * Adds the filter clause.
     *
     * @param key the key
     * @param value the value
     */
    public void addFilterClause(String key, Object value)
    {
        filterClause.put(key, value);
    }


    /**
     * Returns the start count.
     *
     * @return the start count
     */
    public int getStartCount()
    {
        return startCount;
    }


    /**
     * Sets the start count.
     *
     * @param startCount the new start count
     */
    public void setStartCount(int startCount)
    {
        this.startCount = startCount;
    }


    /**
     * Returns the maximum count.
     *
     * @return the max count
     */
    public int getMaxCount()
    {
        return maxCount;
    }


    /**
     * Sets the maximum count.
     *
     * @param maxCount the new max count
     */
    public void setMaxCount(int maxCount)
    {
        this.maxCount = maxCount;
    }


    /**
     * Returns the hibernate session id.
     *
     * @return the hibernate session id
     */
    public String getHibernateSessionId()
    {
        return hibernateSessionId;
    }


    /**
     * Returns the custom query.
     *
     * @return the custom query
     */
    public String getCustomQuery()
    {
        return customQuery;
    }


    /**
     * Sets the custom query.
     *
     * @param customQuery the new custom query
     */
    public void setCustomQuery(String customQuery)
    {
        this.customQuery = customQuery;
    }
}