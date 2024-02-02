package com.alepo.se.crm.inventory.service.persistence.impl;

import com.alepo.se.crm.inventory.service.persistence.CustomInventoryQueryFinder;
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

import org.osgi.service.component.annotations.Component;

@Component(service = CustomInventoryQueryFinder.class)
public class CustomInventoryQueryFinderImpl extends CustomInventoryQueryFinderBaseImpl implements CustomInventoryQueryFinder
{
    private static final Log logger = LogFactoryUtil.getLog(CustomInventoryQueryFinderImpl.class);
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startCount, int maxCount) throws SystemException
    {
        Session session = null;
        StringBuilder queryString = new StringBuilder(customQuery);
        List<Object> queryList = new ArrayList<Object>();
        try
        {
            session = openSession();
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
