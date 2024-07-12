package com.alepo.se.workflow.audit;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.portlet.ActionRequest;

import org.apache.commons.lang.StringUtils;


/**
 * The AuditTrailHelper class is a utility class that provides methods for logging audit
 * trails. It follows the singleton design pattern to ensure that only one instance of the
 * class is used throughout the application. It includes methods for logging add, update,
 * delete, and custom audit trails.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailHelper
{

    public static final int ADD = 1;
    public static final int UPDATE = 2;
    public static final int DELETE = 3;
    static Log logger = LogFactoryUtil.getLog(AuditTrailHelper.class);
    private static String[] KEYS = {"cachedModel", "columnBitmask", "entityCacheEnabled", "escapedModel", "finderCacheEnabled", "modelClass",
            "modelClassName", "new", "primaryKeyObj", "encryptedPassword"};
    private static List<String> KEY_CONSTANT_LIST = Arrays.asList(KEYS);
    /**
     * The singleton instance of the AuditTrailHelper class, initialized on class loading.
     * This instance is used to provide a global point of access to the AuditTrailHelper
     * functionality.
     *
     * @AIGeneratedComment.
     */
    private static AuditTrailHelper instance = new AuditTrailHelper();
    /**
     * A list of default table names to be skipped for audit trail logging. This static
     * list contains predefined table names that are to be excluded from audit logging by
     * default.
     *
     * @AIGeneratedComment.
     */
    /**
     * A list of table names to be skipped during audit trail logging. This static list is
     * used to hold the names of tables that do not require audit trails.
     *
     * @AIGeneratedComment.
     */
    private static List<String> defaultSkipTableNames = new ArrayList<>();
    private static List<String> skipTableList = new ArrayList<>();


    /**
     * Private constructor for the AuditTrailHelper class to prevent instantiation. This
     * class follows the singleton pattern and should be accessed via the getInstance()
     * method.
     *
     * @AIGeneratedComment.
     */
    private AuditTrailHelper()
    {
        try
        {
            defaultSkipTableNames = Arrays.asList("ACTIONLOG", "OPERATIONSHISTORY", "OPERATIONSERRORHISTORY", "CONFIGURATIONS",
                    "BATCHIMPORTEDRECORDS", "BATCHIMPORTFILES", "STOCKTRANSFERNOTES", "STOCKTRANSFERITEMS", "NOTIFICATIONS", "WEBPAYMENTLOGS",
                    "WEBPAYMENTRETRYRESPONSE", "PACKAGEADVISORLOG", "PACKAGEADVISORACTIVITYLOG", "PROVISIONINGRETRYLOGS", "PROVISIONINGLOGS",
                    "LOGINTRACKER", "DATATABLEVIEWPREFERENCES", "CORRELATIONIDS", "CREDITTRANSFERHISTORY", "TROUBLETICKETSHISTORY", "ENTITYLOCKS",
                    "SALESORDER", "SALESORDERDETAILS", "CASHREGISTERLEDGER", "USERBANKLOG");
            //
            skipTableList = Arrays.asList(GetterUtil.getString(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "SkipAuditTrail"))
                    .split(","));
            //
        }
        catch (Exception ex)
        {
            logger.error("Error in setting table names to skip audit trail: " + ex.getMessage());
        }
    }


    /**
     * Retrieves the singleton instance of the AuditTrailHelper class. This method
     * provides access to the methods for logging audit trails without needing to
     * instantiate a new object each time.
     *
     * @return The singleton instance of the AuditTrailHelper class.
     *
     * @AIGeneratedComment.
     */
    public static AuditTrailHelper getInstance()
    {
        return instance;
    }


    /**
     * Logs an audit trail entry for an add operation. This method should be used when a
     * new record is inserted into the database to document the creation of new data.
     *
     * @param objectToLog The object that was added to the database.
     *
     * @AIGeneratedComment.
     */
    public void logAddAuditTrail(Object objectToLog)
    {
        addActionLog(ADD, objectToLog);
    }


    /**
     * Logs an audit trail entry for an update operation. This method should be invoked
     * whenever a record is modified in the database to keep track of changes over time.
     *
     * @param objectToLog The object that was updated.
     *
     * @AIGeneratedComment.
     */
    public void logUpdateAuditTrail(Object objectToLog)
    {
        addActionLog(UPDATE, objectToLog);
    }


    /**
     * Logs an audit trail entry for a delete operation. This method should be called
     * whenever a record is deleted from the database to maintain a history of deletions.
     *
     * @param objectToLog The object that was deleted.
     *
     * @AIGeneratedComment.
     */
    public void logDeleteAuditTrail(Object objectToLog)
    {
        addActionLog(DELETE, objectToLog);
    }


    /**
     * Logs a custom audit trail synchronously with the provided details. This method
     * captures the event details such as what was changed, when it was changed, the
     * reason for the change, and the type of operation.
     *
     * @param objectToLog The object that was affected by the operation.
     * @param actionTime The timestamp when the action occurred.
     * @param reason A description of why the operation was performed.
     * @param operation An integer representing the type of operation (e.g., create,
     *            update, delete).
     *
     * @AIGeneratedComment.
     */
    public void logCustomAuditTrailSync(Object objectToLog, Date actionTime, String reason, int operation)
    {
        // TODO: Handle parameters actionTime & reason
        // TODO: To be implemented
    }


    /**
     * Synchronously logs a custom audit trail entry based on the provided action request
     * details. This method is used when a standard audit trail does not suffice and a
     * custom log entry is required.
     *
     * @param req The action request object containing the details of the action
     *            performed.
     * @param tableName The name of the table associated with the action.
     * @param recordId The record identifier for the entry being audited.
     * @param operation The operation code indicating the type of action performed.
     *
     * @AIGeneratedComment.
     */
    public void logCustomAuditTrailSync(ActionRequest req, String tableName, String recordId, int operation)
    {
        try
        {
            ActionLog actionLog = ActionLogLocalServiceUtil.createActionLog(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
            actionLog.setActionTime(new Date());
            actionLog.setOperation(operation);
            // actionLog.setActionLogData(getActionLogDataAsJSONString(obj));
            actionLog.setTableName(tableName);
            actionLog.setRecordId(recordId);
            actionLog.setIPAddress(getRemoteIP());
            actionLog.setUserId(UserObjectThreadLocal.getObject().getUser().getScreenName());
            String reason = "[HTTP Session=" + PortalUtil.getHttpServletRequest(req).getSession().getId() + ", IpAddress="
                    + PortalUtil.getHttpServletRequest(req).getRemoteAddr() + "]";
            actionLog.setComments(reason);
            ActionLogLocalServiceUtil.addActionLog(actionLog);
        }
        catch (RuntimeException e)
        {
            logger.error("Unable to insert deleted data in actionlog table..");
        }
    }


    /**
     * Records an action log entry for the specified operation on the provided entity
     * object. The operation is represented by an integer code and the entity object
     * contains the data relevant to the operation.
     *
     * @param operation The operation code indicating the type of action performed (e.g.,
     *            create, update, delete).
     * @param obj The entity object on which the operation was performed.
     *
     * @AIGeneratedComment.
     */
    public void addActionLog(int operation, Object obj)
    {
        String stringObject = StringPool.BLANK;
        try
        {
            String tableName = (String) obj.getClass().getField("TABLE_NAME").get(obj);
            if (!canSkipToAuditLog(tableName))
            {
                logger.info("Audit Information = operation:" + operation + ", tableName:" + tableName + " and Object : " + stringObject);
                logger.trace("Audit Information = operation: :" + operation + ", tableName:" + tableName + " and Object : " + stringObject);
                //
                stringObject = getActionLogDataAsJSONString(obj);
                //
                ActionLog actionLog = ActionLogLocalServiceUtil.createActionLog(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
                actionLog.setActionTime(new Date());
                actionLog.setOperation(operation);
                actionLog.setActionLogData(stringObject);
                actionLog.setTableName(tableName);
                actionLog.setRecordId(getRecordId(obj, tableName));
                actionLog.setIPAddress(getRemoteIP());
                actionLog.setUserId(UserObjectThreadLocal.getObject().getUser().getScreenName());
                ActionLogLocalServiceUtil.addActionLog(actionLog);
            }
        }
        catch (IllegalAccessException | NoSuchFieldException | SecurityException | IllegalArgumentException | NoSuchMethodException
                | InvocationTargetException e)
        {
            logger.debug("Failed to add audit trail for operation :" + operation + " and Object : " + stringObject);
            logger.debug("With error : " + e.getMessage());
        }
    }


    /**
     * Retrieves the action log data from the provided entity object. This data is used to
     * populate the audit log with the relevant information regarding the operation
     * performed.
     *
     * @param obj The entity object containing the action log data.
     * @return The action log data as a string.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    private String getActionLogData(Object obj)
    {
        String actionlog = obj.toString();
        actionlog = actionlog.replace("null", "");
        if (actionlog.startsWith("{"))
        {
            actionlog = actionlog.substring(1, actionlog.length() - 1);
        }
        return actionlog;
    }


    /**
     * Converts the action log data contained in the provided entity object into a JSON
     * string. This is used for creating a human-readable representation of the audit log
     * data.
     *
     * @param obj The entity object containing the action log data.
     * @return A JSON string representation of the action log data.
     *
     * @AIGeneratedComment.
     */
    // TODO: For storing the audited object to elastic search;
    private String getActionLogDataAsJSONString(Object obj)
    {
        JSONObject jsonObject = UIHelper.getJSONObject(obj);
        jsonObject.remove("ModelAttributes");
        jsonObject.remove("AttributeGetterFunctions");
        jsonObject.remove("ModelClass");
        jsonObject.remove("AttributeSetterBiConsumers");
        jsonObject.remove("PrimaryKey");
        jsonObject.remove("Class");
        jsonObject.remove("ColumnBitmask");
        return jsonObject.toJSONString();
    }


    /**
     * Extracts the record identifier from the provided entity object for the specified
     * table. This identifier is used in audit logging to reference the specific record
     * that was operated on.
     *
     * @param obj The entity object from which to extract the record ID.
     * @param tableName The name of the table associated with the entity object.
     * @return The extracted record ID as a string.
     *
     * @AIGeneratedComment.
     */
    private String getRecordId(Object obj, String tableName)
            throws NoSuchMethodException, SecurityException, IllegalAccessException, IllegalArgumentException, InvocationTargetException
    {
        String recordId = StringPool.BLANK;
        String primaryKeyColumnName = shouldDerivePromaryKeyFromEntiryObject(tableName);
        if (StringUtils.isBlank(primaryKeyColumnName))
        {
            Method method = obj.getClass().getMethod("getPrimaryKey");
            recordId = method.invoke(obj).toString();
        }
        else
        {
            recordId = UIHelper.invokeMethod(obj, primaryKeyColumnName);
        }
        return recordId;
    }


    /**
     * Determines whether the primary key for a given table should be derived from the
     * entity object. Some tables may have their primary keys generated differently and
     * this method helps to identify such cases.
     *
     * @param tableName The name of the table for which the primary key derivation
     *            strategy needs to be determined.
     * @return A string indicating the primary key derivation strategy for the specified
     *         table.
     *
     * @AIGeneratedComment.
     */
    private String shouldDerivePromaryKeyFromEntiryObject(String tableName)
    {
        return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "ActionLog." + tableName);
    }


    /**
     * Retrieves the IP address of the remote client initiating the database operation.
     * This method is used for audit purposes to record the source of the operation.
     *
     * @return The IP address of the remote client as a long value.
     *
     * @AIGeneratedComment.
     */
    private long getRemoteIP()
    {
        if (!StringUtils.isEmpty(UserObjectThreadLocal.getObject().getRemoteIp()))
        {
            String ipAddress = UserObjectThreadLocal.getObject().getRemoteIp();
            return CommonUtils.getInstance().convertIpIntoLong(ipAddress);
        }
        return 0L;
    }


    /**
     * Determines if a particular table can be skipped for audit logging based on its
     * name. This method checks the table name against a set of criteria to decide if
     * logging should be bypassed.
     *
     * @param tableName The name of the table to check for exclusion from audit logging.
     * @return true if the table should be skipped, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private static boolean canSkipToAuditLog(String tableName)
    {
        return getDefaultSkipTableNames().contains(tableName.toUpperCase()) || getSkipTableList().contains(tableName.toUpperCase())
                || getSkipTableList().contains(tableName.toLowerCase());
    }


    /**
     * Provides a default list of table names to be skipped for audit logging. This list
     * is predefined and serves as a base configuration for tables that are commonly
     * excluded.
     *
     * @return A list containing the default table names to be excluded from audit
     *         logging.
     *
     * @AIGeneratedComment.
     */
    public static List<String> getDefaultSkipTableNames()
    {
        return defaultSkipTableNames;
    }


    /**
     * Retrieves a list of table names that should be skipped during the audit logging
     * process. This method is typically used to filter out tables that do not require
     * audit logging.
     *
     * @return A list of table names that are to be excluded from audit logging.
     *
     * @AIGeneratedComment.
     */
    public static List<String> getSkipTableList()
    {
        return skipTableList;
    }


    /**
     * Serializes the action log data into a JSON formatted string. This method takes an
     * object that contains action log data and converts it into a JSON string for logging
     * or further processing.
     *
     * @param obj The object containing the action log data.
     * @return A JSON formatted string representing the action log data.
     *
     * @AIGeneratedComment.
     */
    public static String getActionLogDataAsJSONStringFormat(Object obj)
    {
        try
        {
            return getEntityJSONObject(obj).toJSONString();
        }
        catch (Exception e)
        {
            return String.valueOf(obj);
        }
    }


    /**
     * Converts an entity object to a JSONObject. This method serializes the provided
     * entity object into a JSON representation to facilitate data manipulation and
     * storage.
     *
     * @param entityObject The entity object to be converted.
     * @return A JSONObject representing the entity object.
     *
     * @AIGeneratedComment.
     */
    public static JSONObject getEntityJSONObject(Object entityObject)
    {
        JSONObject object = JSONFactoryUtil.createJSONObject();
        try
        {
            String jsonObjtoString = entityObject.toString();
            String jsonSubString = jsonObjtoString.substring(1, jsonObjtoString.length() - 1);
            String[] keyValuePairs = jsonSubString.split(",(?=[^,]+=)");
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            for (String pair : keyValuePairs)
            {
                String[] entry = pair.split("=");
                if (entry.length >= 2)
                {
                    String key = entry[0].trim();
                    String value = entry[1].trim();
                    jsonObject.put(key, value);
                }
            }
            Iterator<String> iterator = jsonObject.keys();
            while (iterator.hasNext())
            {
                String key = iterator.next();
                if (!KEY_CONSTANT_LIST.contains(key) && !StringUtils.startsWith(key, "original"))
                {
                    object.put(key, jsonObject.get(key));
                }
            }
        }
        catch (Exception e)
        {
            logger.error("Error occurred: " + e.getMessage());
        }
        return object;
    }
}
