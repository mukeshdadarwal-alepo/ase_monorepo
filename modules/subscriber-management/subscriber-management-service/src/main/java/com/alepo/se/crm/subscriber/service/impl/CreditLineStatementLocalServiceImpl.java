package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.CreditLineStatementLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing credit line statements. This class
 * is a part of the service layer, allowing for business logic to be applied to credit
 * line data before it is persisted or retrieved from the database. It extends the base
 * implementation to provide additional functionality specific to credit line statements.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.CreditLineStatement", service = AopService.class)
public class CreditLineStatementLocalServiceImpl extends CreditLineStatementLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.CreditLineStatementLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil</code
     * >.
     */

    /**
     * Adds a new credit line statement for a subscriber's bank instance with the given
     * parameters. This method is used to create a new credit line entry, recording the
     * credit provided, associated charges, and the transaction details. It is crucial for
     * maintaining accurate financial records.
     *
     * @param subscriberBank The bank instance associated with the subscriber.
     * @param expiryDate The date on which the credit line will expire.
     * @param creditLine The amount of credit provided.
     * @param charge The charges applicable to the credit line.
     * @param transactionID The identifier of the transaction associated with the credit
     *            line.
     * @return The newly created CreditLineStatement object.
     * @throws SystemException If a system-level error occurs during the creation process.
     *
     * @AIGeneratedComment.
     */
    public CreditLineStatement addCreditLineStatement(BankInstances subscriberBank, Date expiryDate, double creditLine, double charge,
            long transactionID) throws SystemException
    {
        String transactionId = String.valueOf(transactionID);
        CreditLineStatement creditLineStatement = createCreditLineStatement(CounterLocalServiceUtil.increment(CreditLineStatement.class.getName()));
        creditLineStatement.setPerformedBy(ContextHelperUtil.getActor());
        creditLineStatement.setTransactionDate(ContextHelperUtil.getContextDate());
        creditLineStatement.setExpiryDate(expiryDate);
        creditLineStatement.setCreditLine(creditLine);
        creditLineStatement.setCharge(charge);
        creditLineStatement.setTransactionID(transactionId);
        creditLineStatement.setReset(false);
        creditLineStatement.setSubscriberIndex(Long.parseLong(subscriberBank.getCrmSystemId()));
        creditLineStatement.setBankInstanceIndex(subscriberBank.getBankInstanceIndex());
        return CreditLineStatementLocalServiceUtil.addCreditLineStatement(creditLineStatement);
    }


    /**
     * Checks if there is any active credit line for the specified subscriber. This method
     * is a utility for quickly ascertaining the existence of an active credit line, which
     * can be a precursor to other operations such as credit line creation or
     * modification.
     *
     * @param subscriberIndex The index of the subscriber to check for an active credit
     *            line.
     * @throws SystemException If a system-level error occurs during the check.
     * @throws AlepoRollBackException If a rollback is required due to a processing error.
     * @throws AlepoCustomException If a custom exception specific to Alepo's business
     *             logic occurs.
     *
     * @AIGeneratedComment.
     */
    public void isActiveCreditLineExist(long subscriberIndex) throws SystemException, AlepoRollBackException, AlepoCustomException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("GETACTIVECREDITLINE");
        query = query.replace("@USERINDEX@", String.valueOf(subscriberIndex));
        Date date = ContextHelperUtil.getContextDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
        String dbDate = AjaxHelper.getDbDateFormat(dateFormat.format(date));
        query = query.replace("@APPLICATION_DATE@", dbDate);
        List<Object> listOfActiveCreditLine = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        if (!listOfActiveCreditLine.isEmpty())
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ALREAY_EXIST_CREDIT_LINE);
        }
    }


    /**
     * Retrieves a list of active credit line statements for a given subscriber. This
     * method is essential for monitoring and managing the credit lines that are currently
     * in use, allowing for real-time financial control and risk assessment.
     *
     * @param subscriberIndex The index of the subscriber whose active credit lines are to
     *            be retrieved.
     * @return A list of active CreditLineStatement objects for the subscriber.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process.
     * @throws AlepoRollBackException If a rollback is required due to a processing error.
     * @throws AlepoCustomException If a custom exception specific to Alepo's business
     *             logic occurs.
     *
     * @AIGeneratedComment.
     */
    public List<Object> getActiveCreditLines(long subscriberIndex) throws SystemException, AlepoRollBackException, AlepoCustomException
    {
        String query = SqlQueriesUtil.getInstance().getQuery("GETACTIVECREDITLINE");
        query = query.replace("@USERINDEX@", String.valueOf(subscriberIndex));
        Date date = ContextHelperUtil.getContextDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat(AjaxHelper.getAlepoDateTimeFormat());
        String dbDate = AjaxHelper.getDbDateFormat(dateFormat.format(date));
        query = query.replace("@APPLICATION_DATE@", dbDate);
        List<Object> listOfActiveCreditLine = CustomQueryLocalServiceUtil.queryResultSet(query, 1);
        if (!listOfActiveCreditLine.isEmpty() && listOfActiveCreditLine.size() > 1)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ALREAY_EXIST_MULTIPLE_CREDIT_LINE);
        }
        return listOfActiveCreditLine;
    }


    /**
     * Retrieves an unrecovered credit line statement for a specific subscriber. This
     * method is used to find credit lines that have not been settled, indicating that the
     * subscriber may still owe a balance. It is important for financial reconciliation
     * and ensuring accurate subscriber billing.
     *
     * @param subscriberIndex The index of the subscriber whose unrecovered credit line
     *            statement is to be retrieved.
     * @param isRecovered A flag indicating whether the credit line is recovered or not.
     * @return The CreditLineStatement object that is unrecovered.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process.
     * @throws AlepoRollBackException If a rollback is required due to a processing error.
     *
     * @AIGeneratedComment.
     */
    public CreditLineStatement getUnrecoveredCreditLine(long subscriberIndex, boolean isRecovered) throws SystemException, AlepoRollBackException
    {
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("reset").eq(isRecovered));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }


    /**
     * Retrieves the credit line statement for a subscriber that has been recovered but
     * not yet expired. This method is used to ensure that credit lines that are still
     * valid are accounted for and managed appropriately, preventing issues such as double
     * recovery.
     *
     * @param subscriberIndex The index of the subscriber whose credit line statement is
     *            to be retrieved.
     * @param isRecovered A flag indicating whether the credit line is recovered or not.
     * @param expiryDate The date until which the credit line is valid.
     * @return The CreditLineStatement object that matches the criteria of being recovered
     *         and not expired.
     *
     * @AIGeneratedComment.
     */
    public CreditLineStatement getNotExpiredRecoveredCreditLine(long subscriberIndex, boolean isRecovered, Date expiryDate)
            throws SystemException, AlepoRollBackException
    {
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("reset").eq(isRecovered))
                .add(PropertyFactoryUtil.forName("expiryDate").gt(expiryDate));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }


    /**
     * Fetches the credit line statement for a subscriber based on a specific transaction
     * ID. This method is useful for retrieving the credit line details associated with
     * particular transactions, especially in cases where reconciliation or auditing is
     * required.
     *
     * @param subscriberIndex The index of the subscriber whose credit line statement is
     *            to be retrieved.
     * @param isRecovered A flag indicating whether the credit line is recovered or not.
     * @param transactionId The transaction ID associated with the credit line statement.
     * @return The CreditLineStatement object containing the credit line details for the
     *         given transaction.
     *
     * @AIGeneratedComment.
     */
    public CreditLineStatement getSubscribersCreditLineByTransactionId(long subscriberIndex, boolean isRecovered, String transactionId)
            throws SystemException, AlepoRollBackException
    {
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("reset").eq(isRecovered))
                .add(PropertyFactoryUtil.forName("transactionID").eq(transactionId));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }


    /**
     * Resets the specified credit line statement to its initial state. This method is
     * typically called when a credit line is to be cleared, for example, after a payment
     * is made or when the credit line is renewed. It updates the credit line's state and
     * logs the action performed by the user identified by 'resetBy'.
     *
     * @param creditLine The CreditLineStatement object to be reset.
     * @param resetBy The identifier of the user performing the reset action.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error during the reset process.
     *
     * @AIGeneratedComment.
     */
    public void resetCreditLine(CreditLineStatement creditLine, String resetBy) throws PortalException, SystemException
    {
        creditLine.setReset(true);
        creditLine.setResetBy((resetBy.equalsIgnoreCase("") ? ContextHelperUtil.getActor() : resetBy));
        CreditLineStatementLocalServiceUtil.updateCreditLineStatement(creditLine);
    }


    /**
     * Retrieves the credit line statement associated with a specific bank instance index.
     * This method is used to fetch the credit line details such as credit limit, current
     * balance, etc., for the bank instance provided.
     *
     * @param bankInstanceIndex The index of the bank instance for which the credit line
     *            statement is to be retrieved.
     * @return The CreditLineStatement object containing the credit line details.
     * @throws SystemException If there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public CreditLineStatement getCreditLine(long bankInstanceIndex) throws SystemException
    {
        DynamicQuery query = CreditLineStatementLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("bankInstanceIndex").eq(bankInstanceIndex))
                .add(PropertyFactoryUtil.forName("expiryDate").ge(new Date()));
        List<CreditLineStatement> creditLineStatements = (List) dynamicQuery(query);
        if (!creditLineStatements.isEmpty())
        {
            CreditLineStatement statement = creditLineStatements.get(0);
            return statement;
        }
        return null;
    }
}
