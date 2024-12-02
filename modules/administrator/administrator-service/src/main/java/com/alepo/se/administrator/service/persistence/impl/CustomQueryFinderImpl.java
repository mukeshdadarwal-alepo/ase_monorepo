package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.service.persistence.CustomQueryFinder;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.administrator.utils.CustomQueryHelper;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.SQLQuery;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


@Component(service = CustomQueryFinder.class)
public class CustomQueryFinderImpl extends CustomQueryFinderBaseImpl implements CustomQueryFinder
{

    private static final Log logger = LogFactoryUtil.getLog(CustomQueryFinderImpl.class);


    private String addCompanyIdRestriction(String sql)
    {
        if (sql == null || sql.trim().isEmpty())
        {
            return sql;
        }
        try
        {
            long companyId = CompanyThreadLocal.getCompanyId();
            // Normalize the query string by replacing newline and carriage return
            String normalizedSql = sql.replace("\n", " ").replace("\r", " ").trim();
            // Pattern to match WHERE clause and everything after it
            Pattern wherePattern = Pattern.compile("\\bWHERE\\b(.*?)(group by|order by|limit|$)", Pattern.CASE_INSENSITIVE);
            // Pattern to match clauses that come after the table name
            Pattern clausesPattern = Pattern.compile("\\b(group by|order by|limit)\\b.*$", Pattern.CASE_INSENSITIVE);
            Matcher whereMatcher = wherePattern.matcher(normalizedSql);
            if (whereMatcher.find())
            {
                // If WHERE exists, insert company restriction at the start of WHERE
                // clause
                return normalizedSql.replaceFirst("(?i)WHERE", "WHERE companyId = " + companyId + " AND ");
            }
            else
            {
                // If WHERE doesn't exist, find where to insert it
                Matcher clausesMatcher = clausesPattern.matcher(normalizedSql);
                if (clausesMatcher.find())
                {
                    // Insert WHERE before the found clause
                    String beforeClauses = normalizedSql.substring(0, clausesMatcher.start()).trim();
                    String afterClauses = normalizedSql.substring(clausesMatcher.start());
                    return beforeClauses + " WHERE companyId = " + companyId + " " + afterClauses;
                }
                else
                {
                    // No special clauses, just append WHERE
                    return normalizedSql + " WHERE companyId = " + companyId;
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Error in addCompanyIdRestriction: " + e.getMessage(), e);
            return sql;
        }
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startCount the start count
     * @param maxCount the max count
     * @return the list
     * @throws SystemException the system exception
     */
    @Override
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount) throws SystemException
    {
        Session session = null;
        List<Object> queryList = new ArrayList<Object>();
        StringBuilder queryString = new StringBuilder(addCompanyIdRestriction(customQuery));
        try
        {
            session = openSession();
            queryList = CustomQueryHelper.getInstance().queryResultSet(queryString, filters, entityMap, filterClause, startCount, maxCount, session);
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
            throw new SystemException(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return queryList;
    }


    private Session getSecondarySessionIfConfigured(String hibernateSessionId)
    {
        Session openSession = null;
        try
        {
            if ("secondarySessionFactory".equalsIgnoreCase(hibernateSessionId))
            {
                openSession = com.alepo.se.extdb.service.CustomQueryLocalServiceUtil.getPrimarySession();
            }
            else
            {
                openSession = openSession();
            }
        }
        catch (Exception e)
        {
            logger.error("Error occurred " + e.getMessage());
        }
        return openSession;
    }


    /**
     * Queries the result set iterator.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startCount the start count
     * @param endCount the end count
     * @return the iterator
     * @throws SystemException the system exception
     */
    @Override
    public Iterator<Object> queryResultSetIterator(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startCount, int endCount) throws SystemException
    {
        Session session = null;
        StringBuilder queryString = new StringBuilder(addCompanyIdRestriction(customQuery));
        try
        {
            session = openSession();
            if (filterClause != null && !filterClause.isEmpty())
            {
                for (Iterator<?> iterator = filterClause.keySet().iterator(); iterator.hasNext();)
                {
                    String columnName = (String) iterator.next();
                    Object columnValue = filterClause.get(columnName);
                    queryString.append(" AND " + columnName + "=" + "'" + String.valueOf(columnValue) + "'");
                }
            }
            SQLQuery query = session.createSQLQuery(queryString.toString());
            if (entityMap != null && !entityMap.isEmpty())
            {
                Iterator<Map.Entry<String, Class<?>>> itr = entityMap.entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, Class<?>> entity = itr.next();
                    query.addEntity(entity.getKey(), entity.getValue());
                }
            }
            QueryPos qPos = QueryPos.getInstance(query);
            if (filters != null)
            {
                for (int i = 0; i < filters.length; i++)
                {
                    qPos.add(filters[i]);
                }
            }
            logger.trace("Executing Query [\n\t" + queryString.toString() + "\n]");
            query.setFirstResult(startCount);
            query.setMaxResults(endCount);
            return query.iterate();
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return null;
    }


    /**
     * Queries the result set.
     *
     * @param queryContext the query context
     * @return the list
     * @throws SystemException the system exception
     */
    @Override
    public List<Object> queryResultSet(QueryContext queryContext) throws SystemException
    {
        queryContext.setCustomQuery(addCompanyIdRestriction(queryContext.getCustomQuery()));
        Session session = null;
        StringBuilder queryString = new StringBuilder(queryContext.getCustomQuery());
        List<Object> queryList = new ArrayList<Object>();
        try
        {
            session = getSecondarySessionIfConfigured(queryContext.getHibernateSessionId());
            if (queryContext.getFilterClause() != null && !queryContext.getFilterClause().isEmpty())
            {
                for (Iterator<?> iterator = queryContext.getFilterClause().keySet().iterator(); iterator.hasNext();)
                {
                    String columnName = (String) iterator.next();
                    Object columnValue = queryContext.getFilterClause().get(columnName);
                    queryString.append(" AND " + columnName + "=" + "'" + String.valueOf(columnValue) + "'");
                }
            }
            logger.info("Executing Query [\n\t" + queryString.toString() + "\t\n]");
            SQLQuery query = session.createSQLQuery(queryString.toString());
            if (queryContext.getEntityMap() != null && !queryContext.getEntityMap().isEmpty())
            {
                Iterator<Map.Entry<String, Class<?>>> itr = queryContext.getEntityMap().entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, Class<?>> entity = itr.next();
                    query.addEntity(entity.getKey(), entity.getValue());
                }
            }
            QueryPos qPos = QueryPos.getInstance(query);
            if (queryContext.getFilters() != null)
            {
                for (int i = 0; i < queryContext.getFilters().length; i++)
                {
                    qPos.add(queryContext.getFilters()[i]);
                }
            }
            query.setFirstResult(queryContext.getStartCount());
            query.setMaxResults(queryContext.getMaxCount());
            long startTime = System.currentTimeMillis();
            queryList = query.list();
            if (logger.isDebugEnabled())
            {
                StringBuffer buff = new StringBuffer("Executing Query [\n\t" + queryString.toString() + "\n]");
                buff.append(" - Total Time to execute Query [" + (System.currentTimeMillis() - startTime) + " (mills)], Total Records Fetched ["
                        + queryList.size() + "]");
                logger.trace(buff.toString());
            }
        }
        catch (ORMException e)
        {
            throw new SystemException(e);
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
            queryContext = null;
        }
        return queryList;
    }


    /**
     * Executes the query.
     *
     * @param customQuery the custom query
     * @return the int
     * @throws SystemException the system exception
     */
    @Override
    public int queryExecute(String customQuery) throws SystemException
    {
        String tenantAwareQuery = addCompanyIdRestriction(customQuery);
        int updateCount = 0;
        Session session = null;
        try
        {
            session = openSession();
            if (!StringUtils.isEmpty(tenantAwareQuery))
            {
                SQLQuery query = session.createSQLQuery(tenantAwareQuery);
                long startTime = System.currentTimeMillis();
                updateCount = query.executeUpdate();
                if (logger.isDebugEnabled())
                {
                    StringBuffer buff = new StringBuffer("Executing Query [\n\t" + tenantAwareQuery + "\n]");
                    buff.append(" - Total Time to execute Query [" + (System.currentTimeMillis() - startTime) + " (mills)], Total Records Modified ["
                            + updateCount + "]");
                    logger.debug(buff.toString());
                }
            }
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + tenantAwareQuery + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.debug(e);
            throw new SystemException(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return updateCount;
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startCount the start count
     * @param maxCount the max count
     * @return the list
     * @throws SystemException the system exception
     */
    @Override
    public List<Object> queryResultSetFromSecondaryDB(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startCount, int maxCount) throws SystemException
    {
        String tenantAwareQuery = addCompanyIdRestriction(customQuery);
        Session session = null;
        StringBuilder queryString = new StringBuilder(tenantAwareQuery);
        List<Object> queryList = new ArrayList<Object>();
        try
        {
            session = getSecondarySessionIfConfigured("secondarySessionFactory");
            if (filterClause != null && !filterClause.isEmpty())
            {
                for (Iterator<?> iterator = filterClause.keySet().iterator(); iterator.hasNext();)
                {
                    String columnName = (String) iterator.next();
                    Object columnValue = filterClause.get(columnName);
                    queryString.append(" AND " + columnName + "=" + "'" + String.valueOf(columnValue) + "'");
                }
            }
            SQLQuery query = session.createSQLQuery(queryString.toString());
            if (entityMap != null && !entityMap.isEmpty())
            {
                Iterator<Map.Entry<String, Class<?>>> itr = entityMap.entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, Class<?>> entity = itr.next();
                    query.addEntity(entity.getKey(), entity.getValue());
                }
            }
            QueryPos qPos = QueryPos.getInstance(query);
            if (filters != null)
            {
                for (int i = 0; i < filters.length; i++)
                {
                    qPos.add(filters[i]);
                }
            }
            query.setFirstResult(startCount);
            query.setMaxResults(maxCount);
            long startTime = System.currentTimeMillis();
            queryList = query.list();
            if (logger.isDebugEnabled())
            {
                StringBuffer buff = new StringBuffer("Executing Query [\n\t" + queryString.toString() + "\n]");
                buff.append(" - Total Time to execute Query [" + (System.currentTimeMillis() - startTime) + " (mills)], Total Records Fetched ["
                        + queryList.size() + "]");
                logger.trace(buff.toString());
            }
        }
        catch (Exception e)
        {
            StringBuffer buff = new StringBuffer("Failed to Execute Query [\n\t" + queryString.toString() + "\n]");
            buff.append(" - " + e.getMessage());
            logger.error(buff);
            logger.trace(e);
        }
        finally
        {
            if (session != null)
            {
                closeSession(session);
            }
        }
        return queryList;
    }
}
