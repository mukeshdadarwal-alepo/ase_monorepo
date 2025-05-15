package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.jdbc.DataAccess;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Utility class to retrieve database schema information for Liferay 7.4.3 GA125
 */
@Component(service = RequestProcessorAbstract.class)
public class DatabaseSchemaProcessor extends RequestProcessorAbstract
{

    private final Log _log = LogFactoryUtil.getLog(DatabaseSchemaProcessor.class);


    public DatabaseSchemaProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String tableName = ctx.getStringValue("tableName").toLowerCase();
        // Get the proxy table name from SystemConfigurations
        String proxyTable = GetterUtil.getString(ConfUtil.getConfiguration("admin", "", "schema").get(tableName), null);
        response.setStatusKey(ctx.getOperationCode(), ProvisioningErrorKeys.KEY_SUCCESS);
        // Get schema as JSON and set it in the response, passing the proxy table if
        // available
        JSONObject tableSchema = getTableSchemaAsJson(tableName, proxyTable);
        response.setValue("tableSchema", tableSchema.toString());
        return response;
    }


    /**
     * Gets the schema information for a specified table as a JSON object
     * 
     * @param tableName The name of the table to retrieve schema information for
     * @param proxyTable Optional proxy table name to use in templates
     * @return A JSONObject containing formatted schema information
     */
    public JSONObject getTableSchemaAsJson(String tableName, String proxyTable)
    {
        Connection connection = null;
        ResultSet columnsResultSet = null;
        JSONObject resultJson = JSONFactoryUtil.createJSONObject();
        JSONArray columnsArray = JSONFactoryUtil.createJSONArray();
        // Determine which table name to use in templates
        String templateTableName = tableName;
        if (Validator.isNotNull(proxyTable))
        {
            templateTableName = proxyTable;
            _log.debug("Using proxy table '" + proxyTable + "' for templates instead of '" + tableName + "'");
        }
        try
        {
            connection = DataAccess.getConnection();
            DatabaseMetaData metaData = connection.getMetaData();
            // Get the catalog and schema information
            String catalog = connection.getCatalog();
            String schema = null;
            try
            {
                schema = connection.getSchema();
            }
            catch (AbstractMethodError e)
            {
                // Some JDBC drivers might not implement getSchema()
                _log.debug("JDBC driver does not implement getSchema()", e);
            }
            // Get column information
            columnsResultSet = metaData.getColumns(catalog, schema, tableName, null);
            // Get primary key information
            ResultSet primaryKeysResultSet = metaData.getPrimaryKeys(catalog, schema, tableName);
            List<String> primaryKeys = new ArrayList<>();
            while (primaryKeysResultSet.next())
            {
                primaryKeys.add(primaryKeysResultSet.getString("COLUMN_NAME"));
            }
            primaryKeysResultSet.close();
            // Create a map to store column information
            Map<String, Map<String, String>> columnMap = new HashMap<>();
            while (columnsResultSet.next())
            {
                String columnName = columnsResultSet.getString("COLUMN_NAME");
                String remark = columnsResultSet.getString("REMARKS");
                // Create a map for column details
                Map<String, String> columnDetails = new HashMap<>();
                columnDetails.put("REMARK", remark);
                columnMap.put(columnName, columnDetails);
            }
            // Format the output as JSON
            resultJson.put("tableName", tableName);
            if (Validator.isNotNull(proxyTable))
            {
                resultJson.put("proxyTable", proxyTable);
            }
            for (Map.Entry<String, Map<String, String>> entry : columnMap.entrySet())
            {
                String columnName = entry.getKey();
                Map<String, String> details = entry.getValue();
                JSONObject columnObject = JSONFactoryUtil.createJSONObject();
                columnObject.put("name", columnName);
                columnObject.put("remark", details.get("REMARK"));
                // Use templateTableName (which may be the proxy table) for the template
                columnObject.put("template", "{{" + templateTableName + "." + columnName.toLowerCase() + "}}");
                columnsArray.put(columnObject);
            }
            resultJson.put("columns", columnsArray);
            return resultJson;
        }
        catch (SQLException e)
        {
            _log.error("Error retrieving schema for table: " + tableName, e);
            // Return an error JSON
            JSONObject errorJson = JSONFactoryUtil.createJSONObject();
            errorJson.put("error", true);
            errorJson.put("message", "Error retrieving schema: " + e.getMessage());
            return errorJson;
        }
        finally
        {
            DataAccess.cleanUp(connection, null, columnsResultSet);
        }
    }


    /**
     * String-based method with proxy table support
     */
    public String getTableSchema(String tableName, String proxyTable)
    {
        // Convert the JSON result to string format for backward compatibility
        JSONObject schemaJson = getTableSchemaAsJson(tableName, proxyTable);
        if (schemaJson.has("error"))
        {
            return schemaJson.getString("message");
        }
        StringBuilder sb = new StringBuilder();
        JSONArray columns = schemaJson.getJSONArray("columns");
        for (int i = 0; i < columns.length(); i++)
        {
            JSONObject column = columns.getJSONObject(i);
            sb.append(column.getString("name"));
            sb.append(" : ");
            sb.append(column.getString("template"));
            sb.append(" : ");
            sb.append(column.getString("remark"));
            sb.append("\n");
        }
        return sb.toString();
    }
}