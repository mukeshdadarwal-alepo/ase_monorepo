package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.subscriber.model.FinancialTransactions;
import com.alepo.se.crm.subscriber.service.base.FinancialTransactionsLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;

import org.osgi.service.component.annotations.Component;


/**
 * The FinancialTransactionsLocalServiceImpl class provides a concrete implementation of
 * the local service for managing financial transactions within the system. This class
 * includes methods for creating, adding, and processing financial transactions. It serves
 * as a bridge between the application's business logic and the underlying data storage
 * mechanism.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.FinancialTransactions", service = AopService.class)
public class FinancialTransactionsLocalServiceImpl extends FinancialTransactionsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.FinancialTransactionsLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.FinancialTransactionsLocalServiceUtil</
     * code>.
     */

    /**
     * Creates a new FinancialTransactions object with a specified index. This method is
     * typically used to instantiate a financial transaction entity before persisting it
     * to the database.
     *
     * @param financialTransactionIndex The unique index to assign to the new financial
     *            transaction.
     * @return A new instance of FinancialTransactions with the specified index.
     *
     * @AIGeneratedComment.
     */
    public FinancialTransactions createFinancialTransactions(long financialTransactionIndex)
    {
        return financialTransactionsPersistence.create(financialTransactionIndex);
    }


    /**
     * Adds a financial transaction record to the system. This method is responsible for
     * creating a new financial transaction with the provided details such as creation
     * date, operation event index, total amount, transaction type, subscriber index, and
     * other relevant information.
     *
     * @param createDate The date and time when the transaction was created.
     * @param operationEventIndex The index of the operation event associated with this
     *            transaction.
     * @param total The total amount of the transaction.
     * @param transactionType The type of transaction being performed.
     * @param subscriberIndex The index of the subscriber involved in the transaction.
     * @param performBy The identifier of the user or system that performed the
     *            transaction.
     * @param balance The balance after the transaction was performed.
     * @param totalInPreferredCurrency The total amount in the preferred currency.
     * @param remark Any additional remarks or notes associated with the transaction.
     * @param referenceNumber A unique reference number for the transaction.
     *
     * @AIGeneratedComment.
     */
    public void addFinancialTransactions(Date createDate, long operationEventIndex, double total, long transactionType, long subscriberIndex,
            String performBy, double balance, double totalInPreferredCurrency, String remark, long referenceNumber)
            throws SystemException, NoSuchOperationsEventException
    {
        FinancialTransactions FinancialTransactions = createFinancialTransactions(
                CounterLocalServiceUtil.increment(FinancialTransactions.class.getName()));
        FinancialTransactions.setCreateDate(createDate);
        FinancialTransactions.setOperationEventIndex(operationEventIndex);
        FinancialTransactions.setTotal(total);
        FinancialTransactions.setTransType(transactionType);
        FinancialTransactions.setSubscriberIndex(subscriberIndex);
        FinancialTransactions.setPerformedBy(performBy);
        FinancialTransactions.setBalance(balance);
        FinancialTransactions.setTotalInPreferredCurrency(totalInPreferredCurrency);
        FinancialTransactions.setRemark(remark);
        FinancialTransactions.setReference(referenceNumber);
        FinancialTransactions.setStatus(1);
        FinancialTransactions.setLastUpdateDate(new Date());
        super.addFinancialTransactions(FinancialTransactions);
    }
}
