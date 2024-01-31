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

import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.model.impl.OperationsHistoryImpl;
import com.alepo.se.administrator.service.base.OperationsHistoryLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the operations history local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.product.ase.service.OperationsHistoryLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OperationsHistoryLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.OperationsHistory", service = AopService.class)
public class OperationsHistoryLocalServiceImpl extends OperationsHistoryLocalServiceBaseImpl
{

    private static Log logger_ = LogFactoryUtil.getLog(OperationsHistoryLocalServiceImpl.class);


    /**
     * Adds the operation history.
     *
     * @param remoteIp the remote ip
     * @param operationComment the operation comment
     * @param source the source
     * @param operatorId the operator id
     * @param userIndex the user index
     * @param updateSummary the update summary
     * @param operationsEventIndex the operations event index
     * @return the operations history
     * @throws SystemException the system exception
     */
    public OperationsHistory addOperationsHistory(long remoteIp, String operationComment, String source, String operatorId, long userIndex,
            String updateSummary, long operationsEventIndex) throws SystemException
    {
        OperationsHistory operationsHistory = new OperationsHistoryImpl();
        operationsHistory.setEventLogIndex(CounterLocalServiceUtil.increment(OperationsHistory.class.getName()));
        operationsHistory.setEventDate(new Date());
        operationsHistory.setOperationsEventIndex(operationsEventIndex);
        operationsHistory.setSourceIp(remoteIp);
        operationsHistory.setOperationComment(operationComment);
        operationsHistory.setOperatorID(operatorId);
        operationsHistory.setSource(source);
        operationsHistory.setUserIndex(userIndex);
        operationsHistory.setUpdateSummary(updateSummary);
        return super.addOperationsHistory(operationsHistory);
    }


    public OperationsHistory getByUserAndEventIndex(long userIndex, long operationsEventIndex)
    {
        List operationsHistoryList = new ArrayList();
        OperationsHistory operationsHistory = new OperationsHistoryImpl();
        try
        {
            operationsHistoryList.addAll(operationsHistoryPersistence.findByUserAndEventIndex(userIndex, operationsEventIndex));
            logger_.error("Getting user and operation index:" + userIndex + " and " + operationsEventIndex);
            if (operationsHistoryList.size() > 0)
            {
                Collections.reverse(operationsHistoryList);
                operationsHistory = (OperationsHistory) operationsHistoryList.get(0);
            }
        }
        catch (SystemException e)
        {
            logger_.error(e);
        }
        return operationsHistory;
    }
}