package com.alepo.se.workflow.handler.listener.impl.audit;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.model.impl.ActionLogImpl;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.CommonUtils;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.pojo.Subsystem;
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
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;

public class AuditTrailAsyncDBWriterThread implements Runnable {

	private static Log logger = LogFactoryUtil.getLog(AuditTrailAsyncDBWriterThread.class);
	LinkedList<Map<Integer, Object>> actionLogList = new LinkedList<>();
	private UserThreadObject userThreadObject;
	DelegateContext context = new DelegateContext();

	public AuditTrailAsyncDBWriterThread(LinkedList<Map<Integer, Object>> list, DelegateContext context,
			String requestId, UserThreadObject userThreadObject) {
		this.actionLogList = list;
		this.context = context;
		String subscriberIndex = context.getStringValue("subscriberIndex");
		String subscriberId = context.getStringValue("subscriberId");
		MDC.put("subscriberIndex", subscriberIndex);
		MDC.put("subscriberId", subscriberId);
		MDC.put("RequestId", requestId);
		MDC.put("instanceId", Subsystem.INSTANCE_ID);
		this.userThreadObject = userThreadObject;
	}

	@Override
	public void run() {
		while (!actionLogList.isEmpty()) {
			Map<Integer, Object> auditedObjectMap = actionLogList.poll();
			for (Entry<Integer, Object> entry : auditedObjectMap.entrySet()) {
				addActionLog(entry.getKey(), entry.getValue());
			}
		}
	}

	private void addActionLog(int operation, Object auditedObject) {
		String stringObject = StringPool.BLANK;
		try {
			String tableName = (String) auditedObject.getClass().getField("TABLE_NAME").get(auditedObject);
			if (canSkipToAuditLog(tableName)) {
				stringObject = getActionLogDataAsJSONString(auditedObject);
				//
				ActionLog actionLog = new ActionLogImpl();
				actionLog.setPrimaryKey(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
				actionLog.setActionTime(new Date());
				actionLog.setOperation(operation);
				actionLog.setActionLogData(stringObject);
				actionLog.setTableName(tableName);
				actionLog.setRecordId(getRecordId(auditedObject, tableName));
				actionLog
						.setIPAddress(CommonUtils.getInstance().convertIpIntoLong(getUserThreadObject().getRemoteIp()));
				actionLog.setUserId(getUserThreadObject().getUser().getScreenName());
				ActionLogLocalServiceUtil.addActionLog(actionLog);
			}
		} catch (IllegalAccessException | NoSuchFieldException | SecurityException | IllegalArgumentException
				| NoSuchMethodException | InvocationTargetException e) {
			logger.debug("Failed to add audit trail for operation :" + operation + " and Object : " + stringObject);
			logger.debug("With error : " + e.getMessage());
		}
	}

	@SuppressWarnings("unused")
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

	public UserThreadObject getUserThreadObject() {
		return userThreadObject;
	}

	public void setUserThreadObject(UserThreadObject userThreadObject) {
		this.userThreadObject = userThreadObject;
	}

}
