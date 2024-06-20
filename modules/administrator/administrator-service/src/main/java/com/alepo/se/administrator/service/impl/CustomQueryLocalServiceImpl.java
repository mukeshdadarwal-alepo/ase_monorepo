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
 * The CustomQueryLocalServiceImpl class provides implementations for custom query
 * execution services. It extends the CustomQueryLocalServiceBaseImpl to utilize common
 * service functionalities while providing additional methods for executing complex
 * queries with custom logic. This class acts as a bridge between the application's data
 * access layer and the service layer, enabling flexible data retrieval.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.CustomQuery", service = AopService.class)
public class CustomQueryLocalServiceImpl extends CustomQueryLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.CustomQueryLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.CustomQueryLocalServiceUtil</code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(CustomQueryLocalServiceImpl.class);


    /**
     * Executes a database query based on a provided QueryContext object. The QueryContext
     * encapsulates all necessary information for executing a query, such as SQL string,
     * filters, and parameters. This method simplifies the execution of queries by
     * abstracting the details into the QueryContext.
     *
     * @param queryContext The context containing all required information to execute the
     *            query.
     * @return A list of objects resulting from the execution of the query described by
     *         the QueryContext.
     * @throws SystemException If there is a system-level failure while executing the
     *             query.
     *
     * @AIGeneratedComment.
     */
    public List<Object> queryResultSet(QueryContext queryContext) throws SystemException
    {
        return customQueryFinder.queryResultSet(queryContext);
    }


    /**
     * Executes a custom database query with additional filters. This method allows for
     * complex queries to be executed with dynamic filtering applied, useful for reports
     * or data extraction where the criteria are not static.
     *
     * @param customQuery The custom SQL query to be executed.
     * @param filters An array of filter criteria to be applied to the query results.
     * @param entityMap A map of entity aliases to their corresponding classes, used for
     *            result type casting.
     * @param filterClause A map containing specific filter conditions to be applied.
     * @return A list of objects resulting from the execution of the custom query with
     *         applied filters.
     *
     * @AIGeneratedComment.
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
     * Executes a custom database query with additional filters and a specified fetch
     * size. This method is designed to handle complex retrieval operations where the
     * results are limited to a certain number of records (fetchSize). It is useful for
     * pagination or handling large datasets.
     *
     * @param customQuery The custom SQL query to be executed.
     * @param filters An array of filter criteria to be applied to the query results.
     * @param entityMap A map of entity aliases to their corresponding classes, used for
     *            result type casting.
     * @param filterClause A map containing specific filter conditions to be applied.
     * @param fetchSize The number of records to fetch in the result set.
     * @return A list of objects resulting from the execution of the custom query with
     *         applied filters and limited by fetchSize.
     * @throws SystemException If there is a system-level failure while executing the
     *             query.
     *
     * @AIGeneratedComment.
     */
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int fetchSize) throws SystemException
    {
        return customQueryFinder.queryResultSet(customQuery, filters, entityMap, filterClause, 0, fetchSize);
    }


    /**
     * Executes a custom query and returns a list of results starting from the specified
     * startIndex and up to the maxResult. This method supports pagination of query
     * results and is useful when dealing with large datasets. It throws a SystemException
     * if there is an error during the query execution.
     *
     * @param customQuery The custom SQL query to execute.
     * @param startIndex The starting index for result pagination.
     * @param maxResult The maximum number of results to return from the query execution.
     * @return A list of objects representing the result set within the specified range.
     * @throws SystemException If there is an error during the query execution.
     *
     * @AIGeneratedComment.
     */
    public List<Object> queryResultSet(String customQuery, int startIndex, int maxResult) throws SystemException
    {
        return customQueryFinder.queryResultSet(customQuery, null, null, null, startIndex, maxResult);
    }


    /**
     * Executes a custom query and returns a list of results up to the specified
     * maxResult. This method is commonly used when the total number of expected results
     * is manageable within memory and when there is a need to limit the number of results
     * returned by the query. It throws a SystemException if there is an error during the
     * query execution.
     *
     * @param customQuery The custom SQL query to execute.
     * @param maxResult The maximum number of results to return from the query execution.
     * @return A list of objects representing the result set, limited by maxResult.
     * @throws SystemException If there is an error during the query execution.
     *
     * @AIGeneratedComment.
     */
    public List<Object> queryResultSet(String customQuery, int maxResult) throws SystemException
    {
        return queryResultSet(customQuery, null, null, null, maxResult);
    }


    /**
     * Queries the result set.
     *
     * @param customQuery the custom query
     * @param filters the filters
     * @param entityMap the entity map
     * @param filterClause the filter clause
     * @param startIndex the offset for records
     * @param fetchSize the fetch size
     * @return the list
     * @throws SystemException the system exception
     */
    public List<Object> queryResultSet(String customQuery, String[] filters, Map<String, Class<?>> entityMap, Map<String, Object> filterClause,
            int startIndex, int fetchSize) throws SystemException
    {
        return customQueryFinder.queryResultSet(customQuery, filters, entityMap, filterClause, startIndex, fetchSize);
    }


    /**
     * Provides an iterator over the results of a custom query execution, allowing for
     * iteration through a subset of the results defined by startCount and endCount. This
     * method is useful for processing large datasets in a memory-efficient manner. It
     * throws a SystemException if there is an error during query execution or result set
     * iteration.
     *
     * @param customQuery The custom SQL query to execute.
     * @param filters An array of filter criteria to apply to the query results.
     * @param entityMap A mapping of entity names to their respective Java class types.
     * @param filterClause A map of filter clauses to be applied to the query.
     * @param startCount The starting index for the subset of results to iterate over.
     * @param endCount The ending index for the subset of results to iterate over.
     * @return An iterator over the specified range of the query result set.
     * @throws SystemException If there is an error during the query execution or result
     *             set iteration.
     *
     * @AIGeneratedComment.
     */
    public Iterator<Object> queryResultSetIterator(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startCount, int endCount) throws SystemException
    {
        return customQueryFinder.queryResultSetIterator(customQuery, filters, entityMap, filterClause, startCount, endCount);
    }


    /**
     * Executes a custom SQL query with the provided filterClause applying any necessary
     * filters. This method is useful for executing ad-hoc queries where the SQL is
     * dynamically constructed. It throws a SystemException if there is an error during
     * the query execution.
     *
     * @param customQuery The custom SQL query to execute.
     * @param filterClause A map representing the WHERE clause filters to apply to the
     *            query.
     * @return The number of rows affected by the query execution.
     * @throws SystemException If there is an error during the query execution.
     *
     * @AIGeneratedComment.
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
     * Executes a predefined query identified by the queryId, with optional filtering
     * applied through the filterClause. This method allows for execution of commonly used
     * or complex queries that are identified by a unique identifier. It throws a
     * SystemException if there is an error during query execution.
     *
     * @param queryId The identifier of the predefined query to execute.
     * @param filterClause A map representing the WHERE clause filters to apply to the
     *            query.
     * @return The number of rows affected by the query execution.
     * @throws SystemException If there is an error during the query execution.
     *
     * @AIGeneratedComment.
     */
    public int queryExecuteById(String queryId, Map<String, Object> filterClause) throws SystemException
    {
        String customQuery = CustomSQLUtil.get(queryId);
        return queryExecute(customQuery, filterClause);
    }


    /**
     * Executes a batch of SQL queries provided in the queryList. This method is typically
     * used to perform multiple database operations in a single transaction. It throws a
     * SystemException if there is an issue executing the batch.
     *
     * @param queryList A list of SQL queries to be executed in batch.
     * @param filterClause A map of filter clauses that may be applied to the queries.
     * @return The number of queries executed successfully in the batch.
     * @throws SystemException If there is an error during the batch execution.
     *
     * @AIGeneratedComment.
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
     * Inserts a new record into the specified table using the provided column names and
     * corresponding values. This method constructs an INSERT SQL statement and executes
     * it, returning the number of affected rows (should be 1 if a single record is
     * inserted).
     *
     * @param tableName The name of the table where the new record will be inserted.
     * @param columnList A comma-separated string of column names for the insert.
     * @param valueList An array of values corresponding to the column names.
     * @return The number of rows affected by the insert operation, typically 1 for a
     *         single record insertion.
     *
     * @AIGeneratedComment.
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
     * Updates records in the specified table with the given values, filtered by the
     * provided filterClause. This method constructs an UPDATE SQL statement and executes
     * it, returning the number of affected rows. It does not throw an exception but would
     * return 0 in case no records are updated or if the update is not successful.
     *
     * @param tableName The name of the table where records will be updated.
     * @param values A map of column names and their new values for the update.
     * @param filterClause A map representing the WHERE clause filters to apply when
     *            updating records.
     * @return The number of rows affected by the update operation.
     *
     * @AIGeneratedComment.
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
     * Performs a delete operation on a specified table based on the provided filter
     * criteria. This method constructs a DELETE SQL statement and executes it, returning
     * the number of affected rows. It throws a SystemException if the delete operation
     * encounters an error.
     *
     * @param tableName The name of the table from which records will be deleted.
     * @param filterClause A map representing the WHERE clause filters to apply when
     *            deleting records.
     * @return The number of rows affected by the delete operation.
     * @throws SystemException If there is an error during the delete operation.
     *
     * @AIGeneratedComment.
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
     * Executes a custom query against a secondary database and returns a list of results.
     * This method allows for filtering and pagination of the results. It is typically
     * used for complex queries that require joining or aggregating data across multiple
     * tables or entities. It throws a SystemException if there is an issue executing the
     * query.
     *
     * @param customQuery The custom SQL query to execute.
     * @param filters An array of filter criteria to apply to the query results.
     * @param entityMap A mapping of entity names to their respective Java class types.
     * @param filterClause A map of filter clauses to be applied to the query.
     * @param startIndex The starting index for result pagination.
     * @param fetchSize The number of results to fetch.
     * @return A list of objects that represent the result set from the query execution.
     * @throws SystemException If there is an error during the database operation.
     *
     * @AIGeneratedComment.
     */
    public List<Object> queryResultSetFromSecondaryDB(String customQuery, String[] filters, Map<String, Class<?>> entityMap,
            Map<String, Object> filterClause, int startIndex, int fetchSize) throws SystemException
    {
        return customQueryFinder.queryResultSetFromSecondaryDB(customQuery, filters, entityMap, filterClause, startIndex, fetchSize);
    }
}
