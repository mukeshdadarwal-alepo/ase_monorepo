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


public final class CustomQueryHelper
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CustomQueryHelper.class);
    // please create a single instance of this class
    private static CustomQueryHelper instance = new CustomQueryHelper();


    private CustomQueryHelper()
    {
    }


    public static CustomQueryHelper getInstance()
    {
        return instance;
    }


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
