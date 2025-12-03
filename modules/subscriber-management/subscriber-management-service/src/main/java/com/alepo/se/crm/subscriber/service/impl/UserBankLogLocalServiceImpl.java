package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.alepo.se.crm.subscriber.model.impl.UserBankLogImpl;
import com.alepo.se.crm.subscriber.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.UserBankLogLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * Provides a local service implementation for managing UserBankLog entries. This service
 * handles the business logic for adding and retrieving user bank logs, which represent
 * financial transactions related to a user's bank account.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.UserBankLog", service = AopService.class)
public class UserBankLogLocalServiceImpl extends UserBankLogLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.UserBankLogLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil</code>.
     */

    /**
     * Adds a bank log entry for a user, similar to addBankLog method but exposed as
     * public. It records the user's transaction with the given balance and transaction
     * type. This method might be used when the transaction does not require additional
     * remarks.
     *
     * @param userIndex The unique identifier of the user.
     * @param balance The updated balance after the transaction.
     * @param bankTypeIndex The index representing the type of bank transaction.
     * @param transactionType The type of transaction (e.g., 'deposit', 'withdrawal').
     *
     * @AIGeneratedComment.
     */
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(CounterLocalServiceUtil.increment(UserBankLog.class.getName()));
        userBankLog.setCreateDate(new Date());
        userBankLog.setUserIndex(Integer.parseInt(userIndex));
        userBankLog.setBankTypeIndex(bankTypeIndex.intValue());
        userBankLog.setType(calcualteType(transactionType));
        userBankLog.setTransactionValue(balance);
        userBankLog.setCreator(ContextHelperUtil.getOperationPerformedBy(Long.parseLong(userIndex)));
        userBankLog.setOperationsEventIndex(ContextHelperUtil.getOpereationIndex());
        UserBankLogLocalServiceUtil.addUserBankLog(userBankLog);
    }


    /**
     * Adds a new UserBankLog entry with an additional remark field. This extended version
     * of the addBankLog method allows for an additional remark to be recorded alongside
     * the transaction details, providing context or notes about the transaction.
     *
     * @param userIndex The unique identifier of the user.
     * @param balance The updated balance after the transaction.
     * @param bankTypeIndex The index representing the type of bank transaction.
     * @param transactionType The type of transaction (e.g., 'deposit', 'withdrawal').
     * @param remark Additional information or comments about the transaction.
     *
     * @AIGeneratedComment.
     */
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType, String remark)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(CounterLocalServiceUtil.increment(UserBankLog.class.getName()));
        userBankLog.setCreateDate(new Date());
        userBankLog.setUserIndex(Integer.parseInt(userIndex));
        userBankLog.setBankTypeIndex(bankTypeIndex.intValue());
        userBankLog.setType(calcualteType(transactionType));
        userBankLog.setTransactionValue(balance);
        userBankLog.setRemark(remark);
        userBankLog.setCreator(ContextHelperUtil.getOperationPerformedBy(Long.parseLong(userIndex)));
        userBankLog.setOperationsEventIndex(ContextHelperUtil.getOpereationIndex());
        UserBankLogLocalServiceUtil.addUserBankLog(userBankLog);
    }


    /**
     * Adds a bank log entry for a user based on the provided parameters. This method logs
     * transactions such as deposits and withdrawals, updating the user's bank log with
     * the new balance and transaction type.
     *
     * @param userIndex The unique identifier of the user.
     * @param balance The updated balance after the transaction.
     * @param bankTypeIndex The index representing the type of bank transaction.
     * @param transactionType The type of transaction (e.g., 'deposit', 'withdrawal').
     *
     * @AIGeneratedComment.
     */
    public void addBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws SystemException, NoSuchOperationsEventException
    {
        UserBankLog userBankLog = createUserBankLog(CounterLocalServiceUtil.increment(UserBankLog.class.getName()));
        userBankLog.setCreateDate(new Date());
        userBankLog.setUserIndex(Integer.parseInt(userIndex));
        userBankLog.setBankTypeIndex(bankTypeIndex.intValue());
        userBankLog.setType(calcualteType(transactionType));
        userBankLog.setTransactionValue(balance);
        userBankLog.setCreator(ContextHelperUtil.getOperationPerformedBy(Long.parseLong(userIndex)));
        userBankLog.setOperationsEventIndex(ContextHelperUtil.getOpereationIndex());
        UserBankLogLocalServiceUtil.addUserBankLog(userBankLog);
    }


    /**
     * Calculates the numerical type code based on the transaction type string provided.
     * This method maps a human-readable transaction type to a specific integer code used
     * internally within the system.
     *
     * @param transactionType The type of transaction as a string (e.g., 'deposit',
     *            'withdrawal').
     * @return The corresponding integer type code for the transaction type.
     *
     * @AIGeneratedComment.
     */
    private int calcualteType(String transactionType)
    {
        if (transactionType.equalsIgnoreCase("credit"))
        {
            return 1;
        }
        else
        {
            return 2;
        }
    }


    /**
     * Retrieves a list of UserBankLog entries associated with a given subscriber. This
     * method is typically used for audit purposes, to track all bank-related transactions
     * made by a subscriber.
     *
     * @param subscriber The Subscriber object for which the audit bank log list is to be
     *            retrieved.
     * @return A list of UserBankLog objects representing the transaction history for the
     *         given subscriber.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<UserBankLog> getAuditBankListOfSubscriber(Subscriber subcriber)
    {
        String queryFetchBankLog = "SELECT USERBANKLOG.* FROM USERBANKLOG WHERE companyId=${CompanyId} and USERINDEX= "
                + subcriber.getSubscriberIndex();
        List userBankLogList = new ArrayList(0);
        Map<String, Class<?>> UserBankMap = new HashMap<String, Class<?>>();
        UserBankMap.put("USERBANKLOG", UserBankLogImpl.class);
        try
        {
            userBankLogList = CustomQueryLocalServiceUtil.queryResultSet(queryFetchBankLog, null, UserBankMap, null, 0, 9999);
        }
        catch (SystemException e)
        {
        }
        List<UserBankLog> userBankList = (List) userBankLogList;
        return userBankList;
    }
}
