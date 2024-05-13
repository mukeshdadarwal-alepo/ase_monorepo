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
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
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


    @SuppressWarnings("unused")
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


    private String getActionLogDataAsJSONString(Object obj)
    {
        return getEntityJSONObject(obj).toJSONString();
    }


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


    private String shouldDerivePrimaryKeyFromEntryObject(String tableName)
    {
        return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "ActionLog." + tableName);
    }


    /**
     * Skips to audit log.
     * 
     * @param tableName the table name
     * @return true, if successful
     */
    private boolean canSkipToAuditLog(String tableName)
    {
        return getDefaultSkipOperationName().contains(operation) || getDefaultSkipTableNames().contains(tableName.toUpperCase())
                || getSkipTableList().contains(tableName.toUpperCase()) || getSkipTableList().contains(tableName.toLowerCase());
    }


    public UserThreadObject getUserThreadObject()
    {
        return userThreadObject;
    }


    public void setUserThreadObject(UserThreadObject userThreadObject)
    {
        this.userThreadObject = userThreadObject;
    }


    public List<String> getSkipTableList()
    {
        return skipTableList;
    }


    public void setSkipTableList(List<String> skipTableList)
    {
        this.skipTableList = skipTableList;
    }


    public List<String> getDefaultSkipOperationName()
    {
        return defaultSkipOperationName;
    }


    public void setDefaultSkipOperationName(List<String> defaultSkipOperationName)
    {
        this.defaultSkipOperationName = defaultSkipOperationName;
    }


    public List<String> getDefaultSkipTableNames()
    {
        return defaultSkipTableNames;
    }


    public void setDefaultSkipTableNames(List<String> defaultSkipTableNames)
    {
        this.defaultSkipTableNames = defaultSkipTableNames;
    }
}
