package com.alepo.se.administrator.utils;

import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.SQLQuery;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


/**
 * The CustomQueryHelper class is a utility class that provides methods to execute custom
 * queries with dynamic filters and pagination. It implements the singleton design pattern
 * to ensure a single instance is used throughout the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class CustomQueryHelper
{

    private static Log logger = LogFactoryUtil.getLog(CustomQueryHelper.class);
    /**
     * The static instance of the CustomQueryHelper class that is initialized at the time
     * of class loading. This is part of the singleton pattern to ensure that only one
     * instance of CustomQueryHelper exists.
     *
     * @AIGeneratedComment.
     */
    // please create a single instance of this class
    private static CustomQueryHelper instance = new CustomQueryHelper();


    /**
     * A private constructor for the CustomQueryHelper class to prevent instantiation.
     * This constructor is part of the singleton pattern implementation. It ensures that
     * CustomQueryHelper cannot be instantiated from outside the class.
     *
     * @AIGeneratedComment.
     */
    private CustomQueryHelper()
    {
    }


    /**
     * Provides access to the singleton instance of the CustomQueryHelper class. This
     * static method ensures that only one instance of CustomQueryHelper is used
     * throughout the application.
     *
     * @return The singleton instance of CustomQueryHelper.
     *
     * @AIGeneratedComment.
     */
    public static CustomQueryHelper getInstance()
    {
        return instance;
    }


    /**
     * Executes a custom query based on the provided queryString and applies filters to
     * it. This method maps the result set to the specified entities and supports
     * pagination through startCount and maxCount.
     *
     * @param queryString The StringBuilder containing the HQL query to be executed.
     * @param filters An array of Strings representing the filters to be applied to the
     *            query.
     * @param entityMap A Map that associates entity names with their corresponding Class
     *            objects.
     * @param filterClause A Map containing specific filter criteria to be applied to the
     *            query.
     * @param startCount The starting index for result set pagination.
     * @param maxCount The maximum number of results to return.
     * @param session The Hibernate Session within which the query is executed.
     * @return A List of Objects representing the query result set, mapped to the
     *         specified entity classes.
     * @throws SystemException if there is an issue executing the query within the given
     *             session.
     *
     * @AIGeneratedComment.
     */
    public List<Object> queryResultSet(StringBuilder queryString, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount, Session session) throws SystemException
    {
        List<Object> queryList = new ArrayList<Object>();
        if (filterClause != null && !filterClause.isEmpty())
        {
            for (Iterator iterator = filterClause.keySet().iterator(); iterator.hasNext();)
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
        return queryList;
    }
}
