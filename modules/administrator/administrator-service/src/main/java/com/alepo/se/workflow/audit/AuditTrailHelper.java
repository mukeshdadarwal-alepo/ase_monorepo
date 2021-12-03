package com.alepo.se.workflow.audit;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.model.impl.ActionLogImpl;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.CommonUtils;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.listener.impl.audit.AuditTrailThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;

public class AuditTrailHelper {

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

	/**
	 * Returns the single instance of audit trail helper.
	 * 
	 * @return single instance of AuditTrailHelper
	 */
	public static AuditTrailHelper getInstance() {
		return instance;
	}

	/**
	 * Logs and adds the audit trail.
	 * 
	 * @param objectToLog the object to log
	 */
	public void logAddAuditTrail(Object objectToLog) {
		addActionLog(ADD, objectToLog);

	}

	/**
	 * Logs and updates the audit trail.
	 * 
	 * @param objectToLog the object to log
	 */
	public void logUpdateAuditTrail(Object objectToLog) {
		addActionLog(UPDATE, objectToLog);
	}

	/**
	 * Logs and deletes the audit trail.
	 * 
	 * @param objectToLog the object to log
	 */
	public void logDeleteAuditTrail(Object objectToLog) {
		addActionLog(DELETE, objectToLog);
	}

	/**
	 * Adds the action log.
	 * 
	 * @param screenName the screen name
	 * @param operation  the operation
	 * @param obj        the obj
	 * @return the action log
	 * @throws Exception the exception
	 */
	public void addActionLog(int operation, Object obj) {
		try {
			String tableName = (String) obj.getClass().getField("TABLE_NAME").get(obj);
			if (canSkipToAuditLog(tableName)) {
				ActionLog actionLog = new ActionLogImpl();
				actionLog.setPrimaryKey(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
				actionLog.setActionTime(new Date());
				actionLog.setOperation(operation);
				actionLog.setActionLogData(getActionLogDataAsJSONString(obj));
				actionLog.setTableName(tableName);
				actionLog.setRecordId(getRecordId(obj, tableName));
				actionLog.setIPAddress(getRemoteIP());
				actionLog.setUserId(UserObjectThreadLocal.getObject().getUser().getScreenName());
				AuditTrailThreadLocal.getThreadObect().add(actionLog);
				
			}
		} catch (IllegalAccessException | NoSuchFieldException | SecurityException | IllegalArgumentException
				| NoSuchMethodException | InvocationTargetException e) {
			logger.debug("Exception : " + e.getMessage());
		}
	}

	@Deprecated
	private String getActionLogData(Object obj) {
		String actionlog = obj.toString();
		actionlog = actionlog.replace("null", "");
		if (actionlog.startsWith("{")) {
			actionlog = actionlog.substring(1, actionlog.length() - 1);
		}
		return actionlog;
	}

	// TODO: For storing the audited object to elastic search;
	private String getActionLogDataAsJSONString(Object obj) {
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

	private String getRecordId(Object obj, String tableName) throws NoSuchMethodException, SecurityException,
			IllegalAccessException, IllegalArgumentException, InvocationTargetException {
		String recordId = StringPool.BLANK;

		String primaryKeyColumnName = shouldDerivePromaryKeyFromEntiryObject(tableName);
		if (StringUtils.isBlank(primaryKeyColumnName)) {
			Method method = obj.getClass().getMethod("getPrimaryKey");
			recordId = method.invoke(obj).toString();
		} else {
			recordId = UIHelper.invokeMethod(obj, primaryKeyColumnName);
		}
		return recordId;
	}

	private String shouldDerivePromaryKeyFromEntiryObject(String tableName) {
		return SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations",
				"ActionLog." + tableName);
	}

	private long getRemoteIP() {
		if (!StringUtils.isEmpty(UserObjectThreadLocal.getObject().getRemoteIp())) {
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
	private static boolean canSkipToAuditLog(String tableName) {
		String[] systemConfigurationValues = SystemConfigurationsLocalServiceUtil
				.getSystemConfigurationValue("admin", "AuditTrailURLConfigurations", "SkipAuditTrail").split(",");
		List<String> skipTableList = Arrays.asList(systemConfigurationValues);
		return !skipTableList.contains(tableName);

	}

}
