/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.model.impl.ActionLogImpl;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.service.base.ActionLogLocalServiceBaseImpl;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;

import java.lang.reflect.Method;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the action log local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.ActionLogLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ActionLogLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.ActionLog", service = AopService.class)
public class ActionLogLocalServiceImpl extends ActionLogLocalServiceBaseImpl
{

    /**
     * Adds the action log.
     * 
     * @param screenName the screen name
     * @param operation the operation
     * @param obj the obj
     * @return the action log
     * @throws Exception the exception
     */
    public ActionLog addActionLog(String screenName, int operation, Object obj) throws Exception
    {
        String tableName = (String) obj.getClass().getField("TABLE_NAME").get(obj);
        if (canSkipToAuditLog(tableName))
        {
            ActionLog actionLog = new ActionLogImpl();
            actionLog.setPrimaryKey(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
            actionLog.setActionTime(new Date());
            actionLog.setOperation(operation);
            actionLog.setUserId(screenName); // PortalUtil.getUser(req).getScreenName()
            String actionlog = obj.toString();
            actionlog = actionlog.replace("null", "");
            if (actionlog.startsWith("{"))
            {
                actionlog = actionlog.substring(1, actionlog.length() - 1);
            }
            actionLog.setActionLogData(actionlog);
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
            return super.addActionLog(actionLog);
        }
        return null;
    }


    /**
     * Skips to audit log.
     * 
     * @param tableName the table name
     * @return true, if successful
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
     * Returns the action log based on table name record id which is used in
     * AuditTrailAction.java
     *
     * @param tableName the table name
     * @param recordId the record id
     * @return the action log by table name record id
     * @throws SystemException the system exception
     */
    public List<ActionLog> getActionLogByTableNameRecordId(String tableName, String recordId) throws SystemException
    {
        DynamicQuery dynamicQuery = ActionLogLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("tableName").eq(tableName))
                .add(PropertyFactoryUtil.forName("recordId").eq(recordId)).addOrder(OrderFactoryUtil.desc("actionTime"));
        return (List) actionLogPersistence.findWithDynamicQuery(dynamicQuery);
    }
}