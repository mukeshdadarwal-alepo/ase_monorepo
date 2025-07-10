package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.CreditTransferHistory;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.CreditTransferHistoryLocalServiceBaseImpl;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The CreditTransferHistoryLocalServiceImpl class provides local service implementations
 * to manage credit transfer history records. It extends the base implementation class and
 * provides methods to create and retrieve transfer histories, and to calculate total
 * balances transferred over various timeframes and categories.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.CreditTransferHistory", service = AopService.class)
public class CreditTransferHistoryLocalServiceImpl extends CreditTransferHistoryLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceUtil</
     * code>.
     */

    protected final static Log logger = LogFactoryUtil.getLog(CreditTransferHistoryLocalServiceImpl.class.getName());


    /**
     * Records a transfer of credits from one subscription to another in the transfer
     * history. This method logs the basic details of the transfer, including the
     * transferred value and any remarks or comments. It is used when the transfer does
     * not involve additional fees or data allowances.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param destSubIndex The index of the destination subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param valueTransfered The amount of credit that was transferred.
     * @param remark Any associated remark for the transfer.
     * @param comments Additional comments concerning the transfer.
     * @throws SystemException If there is an error in the system while recording the
     *             transfer history.
     *
     * @AIGeneratedComment.
     */
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments) throws SystemException
    {
        CreditTransferHistory creditTransferHistory = CreditTransferHistoryLocalServiceUtil
                .createCreditTransferHistory(CounterLocalServiceUtil.increment(CreditTransferHistory.class.getName()));
        creditTransferHistory.setTransactionDate(new Date());
        creditTransferHistory.setSourceSubscriberIndex(sourceSubIndex);
        creditTransferHistory.setDestSubscriberIndex(destSubIndex);
        creditTransferHistory.setBankTypeIndex(bankTypeIndex);
        creditTransferHistory.setBalanceTransferred(valueTransfered);
        creditTransferHistory.setRemark(remark);
        creditTransferHistory.setComments(comments);
        CreditTransferHistoryLocalServiceUtil.addCreditTransferHistory(creditTransferHistory);
    }


    /**
     * Creates a transaction history entry for a transfer of credits between two
     * subscriptions. This entry includes the amount transferred, the transfer fee, and
     * any data allowance provided. It captures essential transfer details but does not
     * include the identifiers for the gifter and giftee subscriptions.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param destSubIndex The index of the destination subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param valueTransfered The amount of credit transferred.
     * @param remark A remark related to the transfer.
     * @param comments Additional comments about the transfer.
     * @param transferFee The fee associated with the transfer.
     * @param dataAllowance The data allowance included with the transfer.
     * @throws SystemException If a system error occurs during the creation of the
     *             transfer history.
     *
     * @AIGeneratedComment.
     */
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance) throws SystemException
    {
        CreditTransferHistory creditTransferHistory = CreditTransferHistoryLocalServiceUtil
                .createCreditTransferHistory(CounterLocalServiceUtil.increment(CreditTransferHistory.class.getName()));
        creditTransferHistory.setTransactionDate(new Date());
        creditTransferHistory.setSourceSubscriberIndex(sourceSubIndex);
        creditTransferHistory.setDestSubscriberIndex(destSubIndex);
        creditTransferHistory.setBankTypeIndex(bankTypeIndex);
        creditTransferHistory.setBalanceTransferred(valueTransfered);
        creditTransferHistory.setRemark(remark);
        creditTransferHistory.setComments(comments);
        creditTransferHistory.setTransferFee(transferFee);
        creditTransferHistory.setDataAllowance(dataAllowance);
        CreditTransferHistoryLocalServiceUtil.addCreditTransferHistory(creditTransferHistory);
    }


    /**
     * Records the history of a credit transfer between two subscriptions, including the
     * transfer value, associated fee, data allowance, and additional remarks. The method
     * stores the identifiers for both the gifter and giftee subscriptions.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param destSubIndex The index of the destination subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param valueTransfered The value of the credit that was transferred.
     * @param remark A remark associated with the transfer.
     * @param comments Additional comments related to the transfer.
     * @param transferFee The fee charged for the transfer.
     * @param dataAllowance The data allowance provided with the transfer.
     * @param gifterSubscriptionIdentifier The identifier for the gifter's subscription.
     * @param gifteeSubscriptionIdentifier The identifier for the giftee's subscription.
     *
     * @AIGeneratedComment.
     */
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance, String gifterSubscriptionIdentifier, String gifteeSubscriptionIdentifier)
            throws SystemException
    {
        CreditTransferHistory creditTransferHistory = CreditTransferHistoryLocalServiceUtil
                .createCreditTransferHistory(CounterLocalServiceUtil.increment(CreditTransferHistory.class.getName()));
        creditTransferHistory.setTransactionDate(new Date());
        creditTransferHistory.setSourceSubscriberIndex(sourceSubIndex);
        creditTransferHistory.setDestSubscriberIndex(destSubIndex);
        creditTransferHistory.setBankTypeIndex(bankTypeIndex);
        creditTransferHistory.setBalanceTransferred(valueTransfered);
        creditTransferHistory.setRemark(remark);
        creditTransferHistory.setComments(comments);
        creditTransferHistory.setTransferFee(transferFee);
        creditTransferHistory.setDataAllowance(dataAllowance);
        creditTransferHistory.setGifterSubscriptionIdentifier(gifterSubscriptionIdentifier);
        creditTransferHistory.setGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier);
        CreditTransferHistoryLocalServiceUtil.addCreditTransferHistory(creditTransferHistory);
    }


    /**
     * Computes the total balance that has been transferred from a given source
     * subscription to any destination on the current date, categorized by the bank type
     * index.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @return The total balance transferred as a double for the current date.
     * @throws SystemException If there is a failure in the underlying system or database.
     *
     * @AIGeneratedComment.
     */
    public double getTotalBalanceTransferredToday(long sourceSubIndex, long bankTypeIndex) throws SystemException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_MANAGEMENT.CREDIT_TRANSFER_HISTORY.SUM_TODAY_BALANCE");
        query = query.replace("${SOURCE_SUB_INDEX}", String.valueOf(sourceSubIndex))
                     .replace("${BANK_TYPE_INDEX}", String.valueOf(bankTypeIndex));
        logger.info("query to execute: " + query);
        List<Object> balanceObj = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
        if (balanceObj != null && balanceObj.size() > 0 && balanceObj.get(0) != null)
        {
            return (double) balanceObj.get(0);
        }
        return 0.0;
    }


    /**
     * Retrieves the total balance transferred from a particular source subscription to
     * any destination within the current month, filtered by bank type. This method uses
     * the provided start and end dates to determine the monthly period.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param startDate The starting date of the month in 'YYYY-MM-DD' format.
     * @param endDate The ending date of the month in 'YYYY-MM-DD' format.
     * @return The total balance transferred as a double for the current month.
     *
     * @AIGeneratedComment.
     */
    public double getTotalBalanceTransferredThisMonth(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws SystemException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_MANAGEMENT.CREDIT_TRANSFER_HISTORY.SUM_MONTH_BALANCE");
        query = query.replace("${SOURCE_SUB_INDEX}", String.valueOf(sourceSubIndex))
                     .replace("${BANK_TYPE_INDEX}", String.valueOf(bankTypeIndex))
                     .replace("${START_DATE}", "'" + startDate + "'")
                     .replace("${END_DATE}", "'" + endDate + "'");
        logger.info("query to execute: " + query);
        List<Object> balanceObj = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
        if (balanceObj != null && balanceObj.size() > 0 && balanceObj.get(0) != null)
        {
            return (double) balanceObj.get(0);
        }
        return 0.0;
    }


    /**
     * Calculates the total balance transferred from a specific source subscription to any
     * destination within a given billing cycle, categorized by bank type. The billing
     * cycle is defined by the start and end dates provided.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param bankTypeIndex The index representing the bank type category.
     * @param startDate The start date of the billing cycle in 'YYYY-MM-DD' format.
     * @param endDate The end date of the billing cycle in 'YYYY-MM-DD' format.
     * @return The total balance transferred as a double during the specified billing
     *         cycle.
     *
     * @AIGeneratedComment.
     */
    public double getTotalBalanceTransferredThisBillingCycle(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws SystemException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER_MANAGEMENT.CREDIT_TRANSFER_HISTORY.SUM_BILLING_CYCLE_BALANCE");
        query = query.replace("${SOURCE_SUB_INDEX}", String.valueOf(sourceSubIndex))
                     .replace("${BANK_TYPE_INDEX}", String.valueOf(bankTypeIndex))
                     .replace("${START_DATE}", "'" + startDate + "'")
                     .replace("${END_DATE}", "'" + endDate + "'");
        logger.info("query to execute: " + query);
        List<Object> balanceObj = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
        if (balanceObj != null && balanceObj.size() > 0 && balanceObj.get(0) != null)
        {
            return (double) balanceObj.get(0);
        }
        return 0.0;
    }
}
