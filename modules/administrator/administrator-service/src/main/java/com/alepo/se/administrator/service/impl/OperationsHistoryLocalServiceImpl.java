package com.alepo.se.administrator.service.impl;

import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.model.impl.OperationsHistoryImpl;
import com.alepo.se.administrator.service.base.OperationsHistoryLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The OperationsHistoryLocalServiceImpl class provides a concrete implementation of the
 * OperationsHistoryLocalService.
 *
 * This class serves as a service layer responsible for handling business logic associated
 * with operations history records. It extends from OperationsHistoryLocalServiceBaseImpl
 * to utilize common service functionalities and to override them with specific behaviors
 * as needed.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.administrator.model.OperationsHistory", service = AopService.class)
public class OperationsHistoryLocalServiceImpl extends OperationsHistoryLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.administrator.service.OperationsHistoryLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil</code>.
     */

    private static Log logger_ = LogFactoryUtil.getLog(OperationsHistoryLocalServiceImpl.class);


    /**
     * Adds a new OperationsHistory record to the system with the provided details. This
     * method is responsible for creating an audit trail of operations performed by users,
     * capturing essential information such as the operation's source, the operator's ID,
     * and a summary of the update.
     *
     * @param remoteIp The IP address from which the operation was performed.
     * @param operationComment A comment describing the operation.
     * @param source The source of the operation (e.g., API, frontend, etc.).
     * @param operatorId The identifier of the operator who performed the operation.
     * @param userIndex The index of the user on whom the operation was performed.
     * @param updateSummary A summary of the update made by the operation.
     * @param operationsEventIndex The index of the operations event.
     * @throws SystemException If there is an error during the operation's processing.
     * @return The newly created OperationsHistory object.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the OperationsHistory record based on a given user index and operations
     * event index. This method is typically used for audit purposes, allowing retrieval
     * of specific user operations by their unique identifiers.
     *
     * @param userIndex The index of the user to whom the operation history belongs.
     * @param operationsEventIndex The index of the operations event to retrieve.
     * @return OperationsHistory object if found, or null if no matching record exists.
     *
     * @AIGeneratedComment.
     */
    public OperationsHistory getByUserAndEventIndex(long userIndex, long operationsEventIndex)
    {
        List operationsHistoryList = new ArrayList();
        OperationsHistory operationsHistory = new OperationsHistoryImpl();
        try
        {
            operationsHistoryList
                    .addAll(operationsHistoryPersistence.findByUserAndEventIndex(userIndex, operationsEventIndex, CompanyThreadLocal.getCompanyId()));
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
