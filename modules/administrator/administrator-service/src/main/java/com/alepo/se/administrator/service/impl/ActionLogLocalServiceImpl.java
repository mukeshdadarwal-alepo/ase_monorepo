package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.model.impl.ActionLogImpl;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.base.ActionLogLocalServiceBaseImpl;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ActionLogLocalServiceImpl class provides a concrete implementation of the
 * ActionLogLocalService interface. This class is responsible for handling data access and
 * business logic for action logs within the system. It offers methods to create,
 * retrieve, and manage action log entries, which are crucial for auditing and tracking
 * user activities.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.ActionLog", service = AopService.class)
public class ActionLogLocalServiceImpl extends ActionLogLocalServiceBaseImpl
{

    private static Log logger = LogFactoryUtil.getLog(ActionLog.class);
    private static String[] KEYS = {"cachedModel", "columnBitmask", "entityCacheEnabled", "escapedModel", "finderCacheEnabled", "modelClass",
            "modelClassName", "new", "primaryKeyObj", "encryptedPassword"};
    private static List<String> KEY_CONSTANT_LIST = Arrays.asList(KEYS);
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.ActionLogLocalService</code> via injection
     * or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.ActionLogLocalServiceUtil</code>.
     */


    /**
     * Creates and persists a new ActionLog entry based on the operation performed on a
     * screen within the application. This method captures the context of the operation
     * such as the screen name, type of operation, and the object affected by the
     * operation.
     *
     * @param screenName The name of the screen where the operation is performed.
     * @param operation The type of operation (e.g., create, update, delete).
     * @param obj The object that is the target of the operation.
     * @return The newly created ActionLog entry reflecting the performed operation.
     * @throws Exception If there is an error during the creation or persistence of the
     *             ActionLog.
     *
     * @AIGeneratedComment.
     */
    public ActionLog addActionLog(String screenName, int operation, Object obj) throws Exception
    {
        String tableName = (String) obj.getClass().getField("TABLE_NAME").get(obj);
        String stringObject = StringPool.BLANK;
        if (canSkipToAuditLog(tableName))
        {
            ActionLog actionLog = new ActionLogImpl();
            actionLog.setPrimaryKey(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
            actionLog.setActionTime(new Date());
            actionLog.setOperation(operation);
            actionLog.setUserId(screenName); // PortalUtil.getUser(req).getScreenName()
            stringObject = getActionLogDataAsJSONString(obj);
            actionLog.setActionLogData(stringObject);
            actionLog.setTableName(tableName);
            String columnName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations",
                    "ActionLog." + tableName);
            String recordId = "";
            if (StringUtils.isBlank(columnName))
            {
                Method method = obj.getClass().getMethod("getPrimaryKey");
                recordId = method.invoke(obj).toString();
            }
            else
            {
                recordId = UIHelper.invokeMethod(obj, columnName);
            }
            actionLog.setRecordId(recordId);
            if (!StringUtils.isEmpty(UserObjectThreadLocal.getObject().getRemoteIp()))
            {
                String ipAddress = UserObjectThreadLocal.getObject().getRemoteIp();
                actionLog.setIPAddress(CommonUtils.getInstance().convertIpIntoLong(ipAddress));
            }
            actionLog.setUserId(UserObjectThreadLocal.getObject().getUser().getScreenName());
            DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
            String reason = "[Operation=" + context.getOperationCode() + "]";
            actionLog.setComments(reason);
            return super.addActionLog(actionLog);
        }
        return null;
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
     * Determines if auditing can be skipped for a given table name. This method checks
     * against predefined criteria or configurations to decide whether changes to the
     * specified table should be logged or not.
     *
     * @param tableName The name of the table to check for audit logging.
     * @return true if auditing can be skipped for the table, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private static boolean canSkipToAuditLog(String tableName)
    {
        try
        {
            String[] systemConfigurationValues = SystemConfigurationsLocalServiceUtil
                    .getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "SkipAuditTrail").split(",");
            List<String> skipTableList = java.util.Arrays.asList(systemConfigurationValues);
            return !skipTableList.contains(tableName);
        }
        catch (Exception e)
        {
            return true;
        }
    }


    /**
     * Retrieves a list of ActionLog entries associated with a specific table name and
     * record ID from the database. This method is useful for auditing purposes, where it
     * is necessary to track changes or actions performed on a specific database record.
     *
     * @param tableName The name of the table in the database.
     * @param recordId The unique identifier of the record in the specified table.
     * @return A list of ActionLog objects that contain the historical actions taken oncd
     *         the specified record.
     * @throws SystemException If there is an error accessing the database.
     *
     * @AIGeneratedComment.
     */
    public List<ActionLog> getActionLogByTableNameRecordId(String tableName, String recordId) throws SystemException
    {
        DynamicQuery dynamicQuery = ActionLogLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("tableName").eq(tableName))
                .add(PropertyFactoryUtil.forName("recordId").eq(recordId)).addOrder(OrderFactoryUtil.desc("actionTime"));
        return (List) actionLogPersistence.findWithDynamicQuery(dynamicQuery);
    }
}
