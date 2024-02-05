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

import com.alepo.se.administrator.model.OperationLimits;
import com.alepo.se.administrator.service.OperationLimitsLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.administrator.service.base.OperationLimitsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the operation limits local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.OperationLimitsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationLimitsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.OperationLimits", service = AopService.class)
public class OperationLimitsLocalServiceImpl extends OperationLimitsLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(OperationLimitsLocalServiceImpl.class);


    /**
     * It will return TRUE, if operation limit configuration is present for operation
     * event otherwise return FALSE.
     * 
     * @param operationsEventIndex
     * @return
     */
    public boolean isOperationExist(long operationsEventIndex)
    {
        try
        {
            List<OperationLimits> listObj = operationLimitsPersistence.findByOperationsEvent(operationsEventIndex);
            if (listObj != null && listObj.size() > 0)
                return true;
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
        }
        return false;
    }


    /**
     * It will return TRUE, if operation limit configuration is present based on operation
     * event and role otherwise return FALSE.
     * 
     * @param operationsEventIndex
     * @return
     */
    public boolean isConfigurationExistForEventAndRoleId(long operationsEventIndex, long roleId)
    {
        try
        {
            List<OperationLimits> listObj = getListByEventAndRoleId(operationsEventIndex, roleId);
            if (listObj != null && listObj.size() > 0)
                return true;
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
        }
        return false;
    }


    /**
     * It will return TRUE, if operation limit configuration is present based on operation
     * event and limit type otherwise return FALSE.
     * 
     * @param applyLimitFor
     * @param operationsEventIndex
     * @return
     */
    public boolean isConfigurationExistForLimitTypeAndEvent(long operationsEventIndex, int applyLimitFor)
    {
        try
        {
            List<OperationLimits> listObj = getListByEventAndLimitType(operationsEventIndex, applyLimitFor);
            if (listObj != null && listObj.size() > 0)
                return true;
        }
        catch (SystemException e)
        {
            logger.trace(e.getMessage());
        }
        return false;
    }


    /**
     * Return the OperationLimits object list by Limit type and operation event.
     * 
     * @param applyLimitFor
     * @param operationsEventIndex
     * @return
     * @throws SystemException
     */
    public List<OperationLimits> getListByEventAndLimitType(long operationsEventIndex, int applyLimitFor) throws SystemException
    {
        DynamicQuery dynamicQuery = OperationLimitsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName("operationsEventIndex").eq(operationsEventIndex));
        dynamicQuery.add(PropertyFactoryUtil.forName("applyLimitFor").eq(applyLimitFor));
        List list = OperationsHistoryLocalServiceUtil.dynamicQuery(dynamicQuery);
        return list;
    }


    /**
     * Return the OperationLimits object list by role id and operation event.
     * 
     * @param operationsEventIndex
     * @param roleId
     * @return
     * @throws SystemException
     */
    public List<OperationLimits> getListByEventAndRoleId(long operationsEventIndex, long roleId) throws SystemException
    {
        DynamicQuery dynamicQuery = OperationLimitsLocalServiceUtil.dynamicQuery();
        dynamicQuery.add(PropertyFactoryUtil.forName("operationsEventIndex").eq(operationsEventIndex));
        dynamicQuery.add(PropertyFactoryUtil.forName("roleId").eq(roleId));
        List list = OperationsHistoryLocalServiceUtil.dynamicQuery(dynamicQuery);
        return list;
    }
}