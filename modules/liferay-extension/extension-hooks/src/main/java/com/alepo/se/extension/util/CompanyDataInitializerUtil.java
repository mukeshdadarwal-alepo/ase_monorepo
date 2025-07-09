package com.alepo.se.extension.util;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.jdbc.DataAccess;
import com.liferay.portal.kernel.dao.orm.ORMException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class CompanyDataInitializerUtil
{

    private static final Log LOGGER = LogFactoryUtil.getLog(CompanyDataInitializerUtil.class);
    private static final String DB_NAME = getDatabaseName();
    private static final String PROP_SEED_TABLES = "company.seed.tables";
    private static final long DEFAULT_COMPANY_ID = 0;
    private static final String LEGACY_APPLICATION = "legacy.application";


    public static void initializeCompanyData(Company company) throws Exception
    {
        if (company.getWebId().equalsIgnoreCase(PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID)))
        {
            if (Boolean.parseBoolean(PropsUtil.get(LEGACY_APPLICATION)))
            {
                updateLegacyFieldPermissions();
                activateCustomerViewTabs();
            }
            else
            {
                updateTenantFieldPermissions();
            }
        }
        List<String> tableNamesList = Arrays.asList(StringUtil.split(PropsUtil.get(PROP_SEED_TABLES).trim(), StringPool.COMMA));
        LOGGER.info("Initializing seed data import for tables :" + tableNamesList);
        for (String tableName : tableNamesList)
        {
            importSeedData(tableName, company.getCompanyId());
            LOGGER.info("Data Import successfull for the Table : " + tableName);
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
        catch (SQLException e)
        {
            LOGGER.error("Error getting database name", e);
            return "CRM_DB";
        }
        finally
        {
            DataAccess.cleanUp(connection);
        }
    }


    private static Set<String> getAutoIncrementColumns(String tableName) throws Exception
    {
        Set<String> autoIncrementColumns = new HashSet<>();
        String autoIncrementQuery = SqlQueriesUtil.getInstance().getQuery("LIFERAY.INFORMATION_SCHEMA.GET_AUTO_INCREMENT_COLUMNS");
        autoIncrementQuery = autoIncrementQuery.replace("${TABLE_NAME}", tableName);
        autoIncrementQuery = autoIncrementQuery.replace("${DB_NAME}", DB_NAME);
        List<Object> columns = CustomQueryLocalServiceUtil.queryResultSet(autoIncrementQuery, 200);
        for (Object column : columns)
        {
            autoIncrementColumns.add(column.toString().toLowerCase());
        }
        return autoIncrementColumns;
    }


    private static void importSeedData(String tableName, long newCompanyId) throws Exception
    {
        try
        {
            String checkColumnQuery = SqlQueriesUtil.getInstance().getQuery("LIFERAY.INFORMATION_SCHEMA.CHECK_COLUMN_EXISTS");
            checkColumnQuery = checkColumnQuery.replace("${TABLE_NAME}", tableName);
            checkColumnQuery = checkColumnQuery.replace("${DB_NAME}", DB_NAME);
            List<Object> columnCheck = CustomQueryLocalServiceUtil.queryResultSet(checkColumnQuery, 1);
            if (columnCheck.isEmpty())
            {
                LOGGER.warn("Table " + tableName + " does not have companyId column. Skipping.");
                return;
            }
            Set<String> autoIncrementColumns = getAutoIncrementColumns(tableName);
            LOGGER.debug("Auto-increment columns for table " + tableName + ": " + autoIncrementColumns);
            String columnQuery = SqlQueriesUtil.getInstance().getQuery("COMPANY.INFORMATION_SCHEMA.GET_COLUMNS");
            columnQuery = columnQuery.replace("${TABLE_NAME}", "'" + tableName + "'");
            columnQuery = columnQuery.replace("${DB_NAME}", "'" + DB_NAME + "'");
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
            String query = SqlQueriesUtil.getInstance().getQuery("COMPANY.GENERIC.INSERT_SELECT");
            query = query.replace("${TABLE_NAME}", tableName);
            query = query.replace("${INSERT_COLUMNS}", String.join(", ", insertColumns));
            query = query.replace("${SELECT_COLUMNS}", String.join(", ", selectColumns));
            query = query.replace("${DEFAULT_COMPANY_ID}", String.valueOf(DEFAULT_COMPANY_ID));
            CustomQueryLocalServiceUtil.queryExecute(query, null);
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
            String query = SqlQueriesUtil.getInstance().getQuery("COMPANY.CUSTOMER_VIEW_TABS.ACTIVATE");
            query = query.replace("${DEFAULT_COMPANY_ID}", String.valueOf(DEFAULT_COMPANY_ID));
            CustomQueryLocalServiceUtil.queryExecute(query, null);
            LOGGER.info("Successfully activated customer view tabs");
        }
        catch (SystemException e)
        {
            LOGGER.error("Error activating customer view tabs: ", e);
        }
    }


    private static void processUpdateSubsystemIndex()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("COMPANY.SYSTEM_CONFIGURATIONS.UPDATE_SUBSYSTEM_INDEX");
            query = query.replace("${DEFAULT_COMPANY_ID}", String.valueOf(DEFAULT_COMPANY_ID));
            CustomQueryLocalServiceUtil.queryExecute(query, null);
            LOGGER.info("Successfully updated SUBSYSTEMINDEX in systemconfigurations table");
        }
        catch (SystemException e)
        {
            LOGGER.error("Error updating SUBSYSTEMINDEX in systemconfigurations table: ", e);
        }
    }


    private static void processUpdateProvisioningTargetIndex()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("COMPANY.PROVISIONING_TARGET.UPDATE_PARAMETERS");
            CustomQueryLocalServiceUtil.queryExecute(query, null);
            LOGGER.info("Successfully updated PROVISIONINGTARGETINDEX in provisioningtargetparameters table");
        }
        catch (SystemException e)
        {
            LOGGER.error("Error updating PROVISIONINGTARGETINDEX in provisioningtargetparameters table: ", e);
        }
    }


    private static void updateEventTypeReferences()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("COMPANY.EVENT.UPDATE_EVENTTYPE_REFERENCES");
            query = query.replace("${DEFAULT_COMPANY_ID}", String.valueOf(DEFAULT_COMPANY_ID));
            CustomQueryLocalServiceUtil.queryExecute(query, null);
            LOGGER.info("Successfully updated EVENTTYPE references in event table");
        }
        catch (SystemException e)
        {
            LOGGER.error("Error updating EVENTTYPE references in event table: ", e);
        }
    }


    private static void updateLegacyFieldPermissions()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("COMPANY.PORTLET_FIELDS.UPDATE_HIDDEN");
            CustomQueryLocalServiceUtil.queryExecute(query, null);
            LOGGER.info("Successfully updated Legacy Field Permissions");
        }
        catch (SystemException e)
        {
            LOGGER.error("Error updating Legacy Field Permissions: ", e);
        }
    }


    private static void updateTenantFieldPermissions()
    {
        try
        {
            String query = SqlQueriesUtil.getInstance().getQuery("COMPANY.PORTLET_FIELDS.UPDATE_MANDATORY_WHERE_HIDDEN");
            query = query.replace("${DEFAULT_COMPANY_ID}", String.valueOf(DEFAULT_COMPANY_ID));
            CustomQueryLocalServiceUtil.queryExecute(query, null);
            LOGGER.info("Successfully updated Tenant Field Permissions");
        }
        catch (SystemException e)
        {
            LOGGER.error("Error updating Tenant Field Permissions: ", e);
        }
    }
}