package com.alepo.se.administrator.specs;

import com.alepo.se.administrator.custom.exception.QueryNotFoundException;

import java.util.Map;


/**
 * The QueryContext interface defines the contract for context management in query
 * execution.
 *
 * It is used to store and retrieve various parameters and configurations that affect the
 * execution of queries. Implementations of this interface are responsible for providing
 * the mechanisms to manage the lifecycle and the state of the query context.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface QueryContext
{

    public String getQueryId() throws QueryNotFoundException;


    public void setQueryId(String queryId) throws QueryNotFoundException;


    public String[] getFilters();


    public void addFilters(String filter);


    public Map<String, Class<?>> getEntityMap();


    public void addEntityMap(String key, Class<?> value);


    public Map<String, Object> getFilterClause();


    public void addFilterClause(String key, Object value);


    public int getStartCount();


    public void setStartCount(int startCount);


    public int getMaxCount();


    public void setMaxCount(int maxCount);


    public String getHibernateSessionId();


    public String getCustomQuery();


    public void setCustomQuery(String customQuery);
}
