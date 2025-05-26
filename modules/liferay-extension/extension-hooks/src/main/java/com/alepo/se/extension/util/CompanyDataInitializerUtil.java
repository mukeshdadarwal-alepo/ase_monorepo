package com.alepo.se.extension.util;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.jdbc.DataAccess;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class CompanyDataInitializerUtil
{

    private static final Log LOGGER = LogFactoryUtil.getLog(CompanyDataInitializerUtil.class);
    private static final String DB_NAME = getDatabaseName();
    private static final long DEFAULT_COMPANY_ID = 0;
    private static final String LEGACY_APPLICATION = "legacy.application";


    private static List<String> getSeedTables()
    {
        String tablesProperty = PropsUtil.get("company.seed.tables");
        if (tablesProperty != null && !tablesProperty.isEmpty())
        {
            return Arrays.asList(StringUtil.split(tablesProperty.trim(), StringPool.COMMA));
        }
        return Arrays.asList("event", "eventtype");
    }


    public static void initializeCompanyData(Company company) throws Exception
    {
        List<String> seedTables = getSeedTables();
        LOGGER.info("seed tables : " + seedTables);
        for (String tableName : seedTables)
        {
            copySeedDataForTable(tableName, company.getCompanyId());
        }
    }


    private static String getDatabaseName()
    {
        String dbName = null;
        Connection connection = null;
        try
        {
            dbName = PropsUtil.get("jdbc.default.databaseName");
            if (dbName == null || dbName.isEmpty())
            {
                connection = DataAccess.getConnection();
                dbName = connection.getCatalog();
            }
            return dbName;
        }
        catch (Exception e)
        {
            LOGGER.error("Error getting database name", e);
            return "crm_db";
        }
        finally
        {
            DataAccess.cleanUp(connection);
        }
    }


    private static Set<String> getAutoIncrementColumns(String tableName) throws Exception
    {
        Set<String> autoIncrementColumns = new HashSet<>();
        String autoIncrementQuery = "SELECT COLUMN_NAME FROM information_schema.columns " + "WHERE table_name = '" + tableName + "' "
                + "AND table_schema = " + StringPool.APOSTROPHE + DB_NAME + StringPool.APOSTROPHE + " " + "AND EXTRA like '%auto_increment%'";
        List<Object> columns = CustomQueryLocalServiceUtil.queryResultSet(autoIncrementQuery, 200);
        for (Object column : columns)
        {
            autoIncrementColumns.add(column.toString().toLowerCase());
        }
        return autoIncrementColumns;
    }


    private static void copySeedDataForTable(String tableName, long newCompanyId) throws Exception
    {
        LOGGER.info("Starting data initialization for table: " + tableName);
        try
        {
            String checkColumnQuery = "SELECT COUNT(*) FROM information_schema.columns " + "WHERE table_name = '" + tableName + "' "
                    + "AND column_name = 'companyId' " + "AND table_schema = " + StringPool.APOSTROPHE + DB_NAME + StringPool.APOSTROPHE;
            List<Object> columnCheck = CustomQueryLocalServiceUtil.queryResultSet(checkColumnQuery, 1);
            if (columnCheck.isEmpty())
            {
                LOGGER.warn("Table " + tableName + " does not have companyId column. Skipping.");
                return;
            }
            // Get auto-increment columns
            Set<String> autoIncrementColumns = getAutoIncrementColumns(tableName);
            LOGGER.info("Auto-increment columns for table " + tableName + ": " + autoIncrementColumns);
            StringBuilder insertQuery = new StringBuilder();
            insertQuery.append("INSERT INTO ").append(tableName).append(" (");
            String columnQuery = "SELECT COLUMN_NAME FROM information_schema.columns " + "WHERE table_name = '" + tableName + "' "
                    + "AND table_schema = " + StringPool.APOSTROPHE + DB_NAME + StringPool.APOSTROPHE + " " + "ORDER BY ORDINAL_POSITION";
            List<Object> columns = CustomQueryLocalServiceUtil.queryResultSet(columnQuery, 200);
            List<String> insertColumns = new ArrayList<>();
            List<String> selectColumns = new ArrayList<>();
            for (Object column : columns)
            {
                String columnName = column.toString();
                String columnNameLower = columnName.toLowerCase();
                insertColumns.add(columnName);
                if (autoIncrementColumns.contains(columnNameLower))
                {
                    selectColumns.add("NULL");
                }
                else if (columnName.equalsIgnoreCase("companyid"))
                {
                    selectColumns.add(String.valueOf(newCompanyId));
                }
                else
                {
                    selectColumns.add(columnName);
                }
            }
            insertQuery.append(String.join(", ", insertColumns)).append(") SELECT ").append(String.join(", ", selectColumns)).append(" FROM ")
                    .append(tableName).append(" WHERE companyId = " + DEFAULT_COMPANY_ID);
            LOGGER.info("Seed data creating Query : " + insertQuery.toString());
            CustomQueryLocalServiceUtil.queryExecute(insertQuery.toString(), null);
            LOGGER.info("Completed data initialization for table: " + tableName);
            if (tableName.equalsIgnoreCase("systemconfigurations"))
            {
                processUpdateSubsystemIndex();
            }
            else if (tableName.equalsIgnoreCase("provisioningtargetparameters"))
            {
                processUpdateProvisioningTargetIndex();
            }
            else if (tableName.equalsIgnoreCase("event"))
            {
                updateEventTypeReferences();
            }
            else if (Boolean.parseBoolean(PropsUtil.get(LEGACY_APPLICATION)) && tableName.equalsIgnoreCase("customerviewtabs"))
            {
                activateCustomerViewTabs();
            }
        }
        catch (Exception e)
        {
            if (e instanceof ORMException)
            {
                LOGGER.error("Could not create the seed data for table:" + tableName);
            }
            else
            {
                LOGGER.error("Error initializing data for table " + tableName, e);
                throw e;
            }
        }
    }


    private static void activateCustomerViewTabs()
    {
        try
        {
            StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("UPDATE customerviewtabs SET ACTIVE = 1 ");
            queryBuilder.append("WHERE companyId = ").append(CompanyThreadLocal.getCompanyId());
            String updateQuery = queryBuilder.toString();
            CustomQueryLocalServiceUtil.queryExecute(updateQuery, null);
            LOGGER.info("Successfully activated customer view tabs");
        }
        catch (Exception e)
        {
            LOGGER.error("Error activating customer view tabs: ", e);
        }
    }


    private static void processUpdateSubsystemIndex()
    {
        try
        {
            StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("UPDATE systemconfigurations sysConfig ");
            queryBuilder.append("INNER JOIN subsystems newSubSys ");
            queryBuilder.append("ON sysConfig.companyId = newSubSys.companyId ");
            queryBuilder.append("AND sysConfig.SUBSYSTEMINDEX = (");
            queryBuilder.append("SELECT SUBSYSTEMINDEX FROM subsystems seedSubSys ");
            queryBuilder.append("WHERE seedSubSys.companyId = ").append(DEFAULT_COMPANY_ID).append(" ");
            queryBuilder.append("AND seedSubSys.SUBSYSTEMID = newSubSys.SUBSYSTEMID LIMIT 1) ");
            queryBuilder.append("SET sysConfig.SUBSYSTEMINDEX = newSubSys.SUBSYSTEMINDEX ");
            queryBuilder.append("WHERE sysConfig.companyId = ").append(CompanyThreadLocal.getCompanyId());
            String updateQuery = queryBuilder.toString();
            LOGGER.info("Executing subsystem index update query : " + updateQuery);
            CustomQueryLocalServiceUtil.queryExecute(updateQuery, null);
            LOGGER.info("Successfully updated SUBSYSTEMINDEX in systemconfigurations table");
        }
        catch (Exception e)
        {
            LOGGER.error("Error updating SUBSYSTEMINDEX in systemconfigurations table: ", e);
        }
    }


    private static void processUpdateProvisioningTargetIndex()
    {
        try
        {
            StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("UPDATE provisioningtargetparameters p ");
            queryBuilder.append("INNER JOIN provisioningtargets origTarget ");
            queryBuilder.append("    ON origTarget.PROVISIONINGTARGETINDEX = p.PROVISIONINGTARGETINDEX ");
            queryBuilder.append("INNER JOIN provisioningtargets newTarget ");
            queryBuilder.append("    ON newTarget.PROVISIONINGTARGETNAME = origTarget.PROVISIONINGTARGETNAME ");
            queryBuilder.append("    AND newTarget.companyId = ").append(CompanyThreadLocal.getCompanyId()).append(" ");
            queryBuilder.append("SET p.PROVISIONINGTARGETINDEX = newTarget.PROVISIONINGTARGETINDEX ");
            queryBuilder.append("WHERE p.companyId = ").append(CompanyThreadLocal.getCompanyId());
            String updateQuery = queryBuilder.toString();
            LOGGER.info("Executing provisioning target index update query : " + updateQuery);
            CustomQueryLocalServiceUtil.queryExecute(updateQuery, null);
            LOGGER.info("Successfully updated PROVISIONINGTARGETINDEX in provisioningtargetparameters table");
        }
        catch (Exception e)
        {
            LOGGER.error("Error updating PROVISIONINGTARGETINDEX in provisioningtargetparameters table: ", e);
        }
    }


    private static void updateEventTypeReferences()
    {
        try
        {
            StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("UPDATE event e ");
            queryBuilder.append("INNER JOIN eventtype newEventType ");
            queryBuilder.append("ON e.companyId = newEventType.companyId ");
            queryBuilder.append("AND e.EVENTTYPE = (");
            queryBuilder.append("    SELECT et.EVENTTYPEID ");
            queryBuilder.append("    FROM eventtype et ");
            queryBuilder.append("    WHERE et.companyId = ").append(DEFAULT_COMPANY_ID).append(" ");
            queryBuilder.append("    AND et.TYPENAME = newEventType.TYPENAME ");
            queryBuilder.append("    AND et.CLASSNAME = newEventType.CLASSNAME ");
            queryBuilder.append("    LIMIT 1");
            queryBuilder.append(") ");
            queryBuilder.append("SET e.EVENTTYPE = newEventType.EVENTTYPEID ");
            queryBuilder.append("WHERE e.companyId = ").append(CompanyThreadLocal.getCompanyId());
            String updateQuery = queryBuilder.toString();
            LOGGER.info("Executing event type reference update query: " + updateQuery);
            CustomQueryLocalServiceUtil.queryExecute(updateQuery, null);
            LOGGER.info("Successfully updated EVENTTYPE references in event table");
        }
        catch (Exception e)
        {
            LOGGER.error("Error updating EVENTTYPE references in event table: ", e);
        }
    }
}