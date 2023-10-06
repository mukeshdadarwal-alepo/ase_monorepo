/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.base.CustomQueryLocalServiceBaseImpl;
import com.alepo.se.administrator.specs.QueryContext;
import com.alepo.se.utils.io.FileUtils;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.util.dao.orm.CustomSQLUtil;

import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the custom query local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.CustomQueryLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomQueryLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.CustomQuery", service = AopService.class)
public class CustomQueryLocalServiceImpl extends CustomQueryLocalServiceBaseImpl
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(CustomQueryLocalServiceImpl.class);


    /**
     * Queries the result set.
     * 
     * @param queryContext the query context
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(QueryContext queryContext) throws SystemException
    {
        return customQueryFinder.queryResultSet(queryContext);
    }


    /**
     * Queries the result set.
     * 
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause)
            throws SystemException
    {
        int fetchSize = 1000;
        try
        {
            String maxFetchSize = SystemConfigurationsLocalServiceUtil.get("data.max.fetchsize");// Confutil.get("data.max.fetchsize");
            if (!StringUtils.isEmpty(maxFetchSize))
            {
                fetchSize = Integer.parseInt(maxFetchSize);
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        return queryResultSet(customQuery, filters, entityMap, filterClause, fetchSize);
    }


    /**
     * Queries the result set.
     * 
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param fetchSize the fetch size
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int fetchSize) throws SystemException
    {
        return customQueryFinder.queryResultSet(customQuery, filters, entityMap, filterClause, 0, fetchSize);
    }


    /**
     * Queries the result set.
     * 
     * @param customQuery the custom query
     * @param startIndex the start index
     * @param maxResult the max result
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(String customQuery, int startIndex, int maxResult) throws SystemException
    {
        return customQueryFinder.queryResultSet(customQuery, null, null, null, startIndex, maxResult);
    }


    /**
     * Queries the result set.
     * 
     * @param customQuery the custom query
     * @param maxResult the max result
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(String customQuery, int maxResult) throws SystemException
    {
        return queryResultSet(customQuery, null, null, null, maxResult);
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
    public Iterator<Object> queryResultSetIterator(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startCount, int endCount) throws SystemException
    {
        return customQueryFinder.queryResultSetIterator(customQuery, filters, entityMap, filterClause, startCount, endCount);
    }


    /**
     * Executes the query.
     * 
     * @param customQuery the custom query
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public int queryExecute(String customQuery, Map<String, Object> filterClause) throws SystemException
    {
        StringBuilder queryString = new StringBuilder(customQuery);
        if (filterClause != null && !filterClause.isEmpty())
        {
            boolean first = true;
            for (Iterator iterator = filterClause.entrySet().iterator(); iterator.hasNext();)
            {
                Entry<String, Object> next = (Entry<String, Object>) iterator.next();
                String columnName = next.getKey();
                Object columnValue = next.getValue();
                if (first)
                {
                    queryString.append(columnName + " = '" + columnValue + "'");
                    first = false;
                }
                else
                {
                    queryString.append(" , " + columnName + " = '" + columnValue + "'");
                }
            }
        }
        return customQueryFinder.queryExecute(queryString.toString());
    }


    /**
     * Executes the query by id.
     * 
     * @param queryId the query id
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public int queryExecuteById(String queryId, Map<String, Object> filterClause) throws SystemException
    {
        String customQuery = CustomSQLUtil.get(queryId);
        return queryExecute(customQuery, filterClause);
    }


    /**
     * Executes the query batch.
     * 
     * @param queryList the query list
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public int queryBatchExecute(List<String> queryList, Map<String, Object> filterClause) throws SystemException
    {
        int count = 0;
        for (Iterator iterator = queryList.iterator(); iterator.hasNext();)
        {
            String customQuery = (String) iterator.next();
            count += queryExecute(customQuery, filterClause);
        }
        return count;
    }


    /**
     * Executes the insert request.
     * 
     * @param tableName the table name
     * @param columnList the column list
     * @param valueList the value list
     * @return the int
     */
    public int executeInsert(String tableName, String columnList, String[] valueList)
    {
        int count = 0;
        for (int i = 0; i < valueList.length; i++)
        {
            try
            {
                String customQuery = "Insert into " + tableName + " ( " + columnList + " ) values ( " + valueList[i] + " ) ";
                if (customQueryFinder.queryExecute(customQuery) == 1)
                {
                    count++;
                }
                else
                {
                }
            }
            catch (Throwable th)
            {
                try
                {
                    String fileLocation = SystemConfigurationsLocalServiceUtil.get("tpl.file.location");// ConfUtil.get("tpl.file.location");
                    File fFile = new File(
                            fileLocation + File.separator + "error" + File.separator + tableName + "." + System.currentTimeMillis() + ".error");
                    boolean writeContents = FileUtils.writeContents(fFile, Arrays.asList(th.getMessage() + " : " + valueList[i]), false);
                    if (!writeContents)
                    {
                        logger.error("Could not create directory, absolute path :" + fFile.getAbsolutePath());
                    }
                }
                catch (Exception e)
                {
                    logger.debug(e);
                    logger.error(e);
                    logger.warn(e.getMessage());
                }
            }
        }
        return count;
    }


    /**
     * Executes the update request.
     * 
     * @param tableName the table name
     * @param values the values
     * @param filterClause the filter clause
     * @return the int
     */
    public int executeUpdate(String tableName, Map<String, Object> values, Map<String, Object> filterClause)
    {
        int count = 0;
        StringBuilder customQuery = new StringBuilder();
        customQuery.append("UPDATE " + tableName + " SET ");
        boolean first = true;
        for (Iterator iterator = values.entrySet().iterator(); iterator.hasNext();)
        {
            Entry<String, Object> next = (Entry<String, Object>) iterator.next();
            String columnName = next.getKey();
            Object columnValue = next.getValue();
            if (first)
            {
                customQuery.append(columnName + " = " + columnValue);
                first = false;
            }
            else
            {
                customQuery.append(" , " + columnName + " = " + columnValue);
            }
        }
        boolean firstClause = true;
        if (filterClause != null && !filterClause.isEmpty())
        {
            for (Iterator iterator = filterClause.entrySet().iterator(); iterator.hasNext();)
            {
                Entry<String, Object> next = (Entry<String, Object>) iterator.next();
                String columnName = next.getKey();
                Object columnValue = next.getValue();
                if (firstClause)
                {
                    customQuery.append(" WHERE " + columnName + "='" + String.valueOf(columnValue) + "'");
                    firstClause = false;
                }
                else
                {
                    customQuery.append(" AND " + columnName + "='" + String.valueOf(columnValue) + "'");
                }
            }
        }
        if (!StringUtils.isEmpty(customQuery.toString()))
        {
            try
            {
                count += customQueryFinder.queryExecute(customQuery.toString());
            }
            catch (Throwable th)
            {
                try
                {
                    String fileLocation = SystemConfigurationsLocalServiceUtil.get("tpl.file.location");// ConfUtil.get("tpl.file.location");
                    File fFile = new File(
                            fileLocation + File.separator + "error" + File.separator + tableName + "." + System.currentTimeMillis() + ".error");
                    boolean writeContents = FileUtils.writeContents(fFile, Arrays.asList(th.getMessage() + " : " + customQuery.toString()), false);
                    if (!writeContents)
                    {
                        logger.error("Could not create directory, absolute path :" + fFile.getAbsolutePath());
                    }
                }
                catch (Exception e)
                {
                    logger.debug(e);
                    logger.error(e);
                    logger.warn(e.getMessage());
                }
            }
        }
        return count;
    }


    /**
     * Executes the delete request.
     * 
     * @param tableName the table name
     * @param filterClause the filter clause
     * @return the int
     * @throws SystemException the system exception
     */
    public int executeDelete(String tableName, Map<String, Object> filterClause) throws SystemException
    {
        int count = 0;
        StringBuilder customQuery = new StringBuilder();
        customQuery.append("Delete from " + tableName + " where 1=1 ");
        if (filterClause != null && !filterClause.isEmpty())
        {
            for (Iterator iterator = filterClause.entrySet().iterator(); iterator.hasNext();)
            {
                Entry<String, Object> next = (Entry<String, Object>) iterator.next();
                String columnName = next.getKey();
                Object columnValue = next.getValue();
                customQuery.append(" AND " + columnName + "='" + String.valueOf(columnValue) + "'");
            }
        }
        if (!StringUtils.isEmpty(customQuery.toString()))
        {
            count += customQueryFinder.queryExecute(customQuery.toString());
        }
        return count;
    }


    /**
     * Queries the result set.
     * 
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startIndex the start index
     * @param fetchSize the fetch size
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSetFromSecondaryDB(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startIndex, int fetchSize) throws SystemException
    {
        return customQueryFinder.queryResultSetFromSecondaryDB(customQuery, filters, entityMap, filterClause, startIndex, fetchSize);
    }
}