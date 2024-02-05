package com.alepo.se.workflow.audit;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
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
import java.util.List;

import javax.portlet.ActionRequest;

import org.apache.commons.lang.StringUtils;


public class AuditTrailHelper
{

    /** The Constant ADD. */
    public static final int ADD = 1;
    /** The Constant UPDATE. */
    public static final int UPDATE = 2;
    /** The Constant DELETE. */
    public static final int DELETE = 3;
    /** The logger. */
    static Log logger = LogFactoryUtil.getLog(AuditTrailHelper.class);
    /** The instance. */
    private static AuditTrailHelper instance = new AuditTrailHelper();
    /** Tables to skip action log */
    private static List<String> defaultSkipTableNames = new ArrayList<>();
    private static List<String> skipTableList = new ArrayList<>();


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
     * Returns the single instance of audit trail helper.
     * 
     * @return single instance of AuditTrailHelper
     */
    public static AuditTrailHelper getInstance()
    {
        return instance;
    }


    /**
     * Logs and adds the audit trail.
     * 
     * @param objectToLog the object to log
     */
    public void logAddAuditTrail(Object objectToLog)
    {
        addActionLog(ADD, objectToLog);
    }


    /**
     * Logs and updates the audit trail.
     * 
     * @param objectToLog the object to log
     */
    public void logUpdateAuditTrail(Object objectToLog)
    {
        addActionLog(UPDATE, objectToLog);
    }


    /**
     * Logs and deletes the audit trail.
     * 
     * @param objectToLog the object to log
     */
    public void logDeleteAuditTrail(Object objectToLog)
    {
        addActionLog(DELETE, objectToLog);
    }


    /**
     * Logs and adds the audit trail for entity records with custom requirement or for the
     * rows added using customExecute .
     * 
     * @param objectToLog the object to log
     */
    public void logCustomAuditTrailSync(Object objectToLog, Date actionTime, String reason, int operation)
    {
        // TODO: Handle parameters actionTime & reason
        // TODO: To be implemented
    }


    /**
     * Logs and adds the audit trail for entity records with custom requirement or for the
     * rows added using customExecute .
     * 
     * @param objectToLog the object to log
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
     * Adds the action log.
     * 
     * @param screenName the screen name
     * @param operation the operation
     * @param obj the obj
     * @return the action log
     * @throws Exception the exception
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


    private String shouldDerivePromaryKeyFromEntiryObject(String tableName)
    {
        return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "ActionLog." + tableName);
    }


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
     * Skips to audit log.
     * 
     * @param tableName the table name
     * @return true, if successful
     */
    private static boolean canSkipToAuditLog(String tableName)
    {
        return getDefaultSkipTableNames().contains(tableName.toUpperCase()) || getSkipTableList().contains(tableName.toUpperCase())
                || getSkipTableList().contains(tableName.toLowerCase());
    }


    public static List<String> getDefaultSkipTableNames()
    {
        return defaultSkipTableNames;
    }


    public static List<String> getSkipTableList()
    {
        return skipTableList;
    }
}
