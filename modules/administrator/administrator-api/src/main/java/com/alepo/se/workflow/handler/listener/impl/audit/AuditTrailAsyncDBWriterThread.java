package com.alepo.se.workflow.handler.listener.impl.audit;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;


/**
 * A class that implements the Runnable interface for asynchronous audit trail database
 * writing. This class is designed to handle the background processing of audit trail
 * data, allowing audit records to be written to the database without blocking the main
 * application flow.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AuditTrailAsyncDBWriterThread implements Runnable
{

    private static Log logger = LogFactoryUtil.getLog(AuditTrailAsyncDBWriterThread.class);
    LinkedList<Map<Integer, Object>> actionLogList = new LinkedList<>();
    private UserThreadObject userThreadObject;
    String operation = StringPool.BLANK;
    private List<String> defaultSkipTableNames;
    private List<String> skipTableList;
    private List<String> defaultSkipOperationName;
    //
    private static String[] KEYS = {"cachedModel", "columnBitmask", "entityCacheEnabled", "escapedModel", "finderCacheEnabled", "modelClass",
            "modelClassName", "new", "primaryKeyObj", "encryptedPassword"};
    private static List<String> KEY_CONSTANT_LIST = Arrays.asList(KEYS);
    //
    private String subscriberIndex;
    private String subscriberId;
    private String requestId;


    /**
     * Constructor for creating an instance of the asynchronous database writer thread for
     * audit trails. This constructor initializes the thread with the necessary parameters
     * to process and write audit data.
     *
     * @param list The list of audit data to be processed.
     * @param operation The operation being audited.
     * @param requestId The unique request identifier.
     * @param contextMap A map of context-specific data.
     * @param userThreadObject An object containing user-specific thread data.
     * @param defaultSkipTableNames A list of table names to be skipped by default.
     * @param skipTableList A list of additional table names to skip.
     * @param defaultSkipOperationName A list of operation names to skip by default.
     *
     * @AIGeneratedComment.
     */
    public AuditTrailAsyncDBWriterThread(LinkedList<Map<Integer, Object>> list, String operation, String requestId, Map<String, String> contextMap,
            UserThreadObject userThreadObject, List<String> defaultSkipTableNames, List<String> skipTableList, List<String> defaultSkipOperationName)
    {
        this.actionLogList = list;
        this.operation = operation;
        String subscriberIndex = GetterUtil.getString(contextMap.get("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.getString(contextMap.get("subscriberId"), StringPool.BLANK);
        this.subscriberIndex = subscriberIndex;
        this.subscriberId = subscriberId;
        this.requestId = requestId;
        this.userThreadObject = userThreadObject;
        this.defaultSkipTableNames = defaultSkipTableNames;
        this.skipTableList = skipTableList;
        this.defaultSkipOperationName = defaultSkipOperationName;
    }


    /**
     * The entry point for the thread execution. This method is called when the thread is
     * started and it processes the audit trail data asynchronously.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        MDCHelper.put("subscriberIndex", this.subscriberIndex);
        MDCHelper.put("subscriberId", this.subscriberId);
        MDCHelper.put("RequestId", this.requestId);
        while (actionLogList != null && !actionLogList.isEmpty())
        {
            Map<Integer, Object> auditedObjectMap = actionLogList.poll();
            for (Entry<Integer, Object> entry : auditedObjectMap.entrySet())
            {
                addActionLog(entry.getKey(), entry.getValue());
            }
        }
        // cleaning up resources
        this.actionLogList = null;
        this.operation = null;
        this.subscriberIndex = null;
        this.subscriberId = null;
        this.requestId = null;
        this.userThreadObject = null;
        this.defaultSkipTableNames = null;
        this.skipTableList = null;
        this.defaultSkipOperationName = null;
    }


    /**
     * Adds an entry to the action log for auditing purposes. This method logs a specific
     * action performed on an audited object, identified by a command code.
     *
     * @param command The command code representing the action performed.
     * @param auditedObject The object on which the action was performed.
     *
     * @AIGeneratedComment.
     */
    private void addActionLog(int command, Object auditedObject)
    {
        String stringObject = StringPool.BLANK;
        try
        {
            String tableName = (String) auditedObject.getClass().getField("TABLE_NAME").get(auditedObject);
            if (!canSkipToAuditLog(tableName))
            {
                logger.info("Audit Information = operation:" + command + ", tableName:" + tableName + " and Object : " + stringObject);
                logger.trace("Audit Information = operation: :" + command + ", tableName:" + tableName + " and Object : " + stringObject);
                //
                if (command == 1)
                {
                    auditedObject = getEntityFromDBForPrimaryKey(auditedObject, tableName);
                }
                stringObject = getActionLogDataAsJSONString(auditedObject);
                //
                ActionLog actionLog = ActionLogLocalServiceUtil.createActionLog(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
                actionLog.setActionTime(new Date());
                actionLog.setOperation(command);
                actionLog.setActionLogData(stringObject);
                actionLog.setTableName(tableName);
                actionLog.setRecordId(getRecordId(auditedObject, tableName));
                actionLog.setIPAddress(CommonUtils.getInstance().convertIpIntoLong(getUserThreadObject().getRemoteIp()));
                actionLog.setUserId(getUserThreadObject().getUser().getScreenName());
                String reason = "[Operation=" + this.operation + "]";
                actionLog.setComments(reason);
                ActionLogLocalServiceUtil.addActionLog(actionLog);
            }
        }
        catch (IllegalAccessException | NoSuchFieldException | SecurityException | IllegalArgumentException | NoSuchMethodException
                | InvocationTargetException | NullPointerException e)
        {
            logger.debug("Failed to add audit trail for operation :" + command + " and Object : " + stringObject);
            logger.debug("With error : " + e.getMessage());
        }
    }


    /**
     * This method is introduced for to fix the bug CRMUP-605 as some of the entities for
     * which the primary key generated by auto increment on database, the application is
     * unaware of the primary key value, it's a workaround for such entities
     * 
     * Retrieves an entity from the database using its primary key information within an
     * audited object. The method leverages dynamic queries to fetch the entity based on a
     * unique identifier retrieved from system configurations. On successful retrieval, it
     * updates the passed auditedObject's primary key.
     * 
     * If any exceptions occur during these operations, the original auditedObject is
     * returned without changes.
     *
     * @param auditedObject The object containing audit details, including the primary key
     *            to be set.
     * @param tableName The name of the table where the entity is supposed to be fetched
     *            from. This is currently not used in the method.
     * @return The auditedObject with updated primary key if found; otherwise, returns the
     *         unchanged auditedObject.
     * @throws Exception Propagates exceptions from underlying operations such as dynamic
     *             querying or reflection-based method invocation.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private Object getEntityFromDBForPrimaryKey(Object auditedObject, String tableName)
    {
        try
        {
            BaseModel<?> baseModelObject = (BaseModel<?>) auditedObject;
            Class<?> modelClass = baseModelObject.getModelClass();
            String uniqueIdentifierName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailPrimaryIdentifier",
                    baseModelObject.getModelClassName());
            if (!uniqueIdentifierName.isEmpty())
            {
                String uniqueIdentifierValue = String.valueOf(baseModelObject.getModelAttributes().get(uniqueIdentifierName));
                //
                DynamicQuery dynamicQuery1 = DynamicQueryFactoryUtil.forClass(modelClass, auditedObject.getClass().getClassLoader());
                dynamicQuery1.add(PropertyFactoryUtil.forName(uniqueIdentifierName).eq(uniqueIdentifierValue));
                Class<?> entityUtilClass = UIHelper.returnEntityUTIL(modelClass);
                Method method = entityUtilClass.getMethod("dynamicQuery", DynamicQuery.class);
                List<BaseModel<?>> results1 = (List) method.invoke(null, dynamicQuery1);
                if (!results1.isEmpty())
                {
                    BaseModel<?> savedEntity = results1.get(0);
                    baseModelObject.setPrimaryKeyObj(savedEntity.getPrimaryKeyObj());
                }
            }
            return baseModelObject;
        }
        catch (RuntimeException | ClassNotFoundException | NoSuchMethodException | IllegalAccessException | InvocationTargetException e)
        {
            return auditedObject;
        }
    }


    @SuppressWarnings("unused")
    /**
     * Retrieves the action log data as a string. This method is responsible for
     * extracting the action log data from the provided object. The data is typically used
     * for audit purposes.
     *
     * @param obj The object containing the action log data.
     * @return A string representation of the action log data.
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
     * Serializes the action log data into a JSON formatted string. This method takes an
     * object that contains action log data and converts it into a JSON string for logging
     * or further processing.
     *
     * @param obj The object containing the action log data.
     * @return A JSON formatted string representing the action log data.
     *
     * @AIGeneratedComment.
     */
    private String getActionLogDataAsJSONString(Object obj)
    {
        return getEntityJSONObject(obj).toJSONString();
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
    private JSONObject getEntityJSONObject(Object entityObject)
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


    /**
     * Retrieves the unique record identifier for a given database table entry. This
     * method extracts the ID field from the object representing a row in the specified
     * table.
     *
     * @param obj The object representing the database record.
     * @param tableName The name of the database table.
     * @return The record ID as a String, or null if it cannot be extracted.
     *
     * @AIGeneratedComment.
     */
    private String getRecordId(Object obj, String tableName)
            throws NoSuchMethodException, SecurityException, IllegalAccessException, IllegalArgumentException, InvocationTargetException
    {
        String recordId = StringPool.BLANK;
        String primaryKeyColumnName = shouldDerivePrimaryKeyFromEntryObject(tableName);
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
     * Determines whether the primary key for a given table should be derived from an
     * entry object. This method is useful when the primary key is not explicitly provided
     * and needs to be calculated or obtained from another source associated with the
     * entry.
     *
     * @param tableName The name of the table for which to derive the primary key.
     * @return The derived primary key or null if it cannot be derived.
     *
     * @AIGeneratedComment.
     */
    private String shouldDerivePrimaryKeyFromEntryObject(String tableName)
    {
        return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "ActionLog." + tableName);
    }


    /**
     * Determines whether a given table name should be skipped when writing to the audit
     * log. This method checks against configured lists to decide if an audit log entry
     * should be bypassed for the specified table, enhancing performance and reducing
     * unnecessary logging.
     *
     * @param tableName The name of the table to check.
     * @return true if the table should be skipped for audit logging; false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean canSkipToAuditLog(String tableName)
    {
        return getDefaultSkipOperationName().contains(operation) || getDefaultSkipTableNames().contains(tableName.toUpperCase())
                || getSkipTableList().contains(tableName.toUpperCase()) || getSkipTableList().contains(tableName.toLowerCase());
    }


    /**
     * Retrieves the UserThreadObject associated with the current thread. This object
     * usually holds information pertinent to the user and the current execution context.
     *
     * @return The UserThreadObject associated with the current thread.
     *
     * @AIGeneratedComment.
     */
    public UserThreadObject getUserThreadObject()
    {
        return userThreadObject;
    }


    /**
     * Assigns the UserThreadObject to the current context. This object typically contains
     * user-specific data that is relevant to the current thread of execution, such as
     * user credentials or preferences.
     *
     * @param userThreadObject The UserThreadObject to set for the current thread.
     *
     * @AIGeneratedComment.
     */
    public void setUserThreadObject(UserThreadObject userThreadObject)
    {
        this.userThreadObject = userThreadObject;
    }


    /**
     * Retrieves the list of table names that are to be skipped for the current operation.
     * This list reflects the tables that are dynamically excluded from processing for a
     * specific operation or transaction.
     *
     * @return A list of table names to skip for the current operation.
     *
     * @AIGeneratedComment.
     */
    public List<String> getSkipTableList()
    {
        return skipTableList;
    }


    /**
     * Sets the list of table names to be skipped for the current operation. Unlike the
     * default skip tables, this list is operation-specific and allows for dynamic
     * exclusion of tables from processing.
     *
     * @param skipTableList A list of table names to skip for the current operation.
     *
     * @AIGeneratedComment.
     */
    public void setSkipTableList(List<String> skipTableList)
    {
        this.skipTableList = skipTableList;
    }


    /**
     * Retrieves the list of default operation names that are configured to be skipped.
     * This list can be used to check which operations are ignored by default and do not
     * invoke specific processing logic.
     *
     * @return A list of default operation names to be skipped.
     *
     * @AIGeneratedComment.
     */
    public List<String> getDefaultSkipOperationName()
    {
        return defaultSkipOperationName;
    }


    /**
     * Sets the list of default operation names to be skipped during processing. This
     * method configures the operations that should not trigger certain behaviors, such as
     * logging or additional checks, by default.
     *
     * @param defaultSkipOperationName A list of operation names to skip.
     *
     * @AIGeneratedComment.
     */
    public void setDefaultSkipOperationName(List<String> defaultSkipOperationName)
    {
        this.defaultSkipOperationName = defaultSkipOperationName;
    }


    /**
     * Retrieves the list of default table names that are configured to be skipped. This
     * list can be used to determine which tables are exempt from certain operations by
     * default.
     *
     * @return A list of default table names to be skipped.
     *
     * @AIGeneratedComment.
     */
    public List<String> getDefaultSkipTableNames()
    {
        return defaultSkipTableNames;
    }


    /**
     * Sets the list of default table names to be skipped during processing. This method
     * allows the configuration of tables that should not be considered when performing
     * certain operations, such as auditing or synchronization.
     *
     * @param defaultSkipTableNames A list of table names to skip.
     *
     * @AIGeneratedComment.
     */
    public void setDefaultSkipTableNames(List<String> defaultSkipTableNames)
    {
        this.defaultSkipTableNames = defaultSkipTableNames;
    }
}
