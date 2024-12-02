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
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.crm.subscriber.model.CreditLineStatement;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CreditLineStatement. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.CreditLineStatementLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatementLocalService
 * @generated
 */
public class CreditLineStatementLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.CreditLineStatementLocalServiceImpl<
     * /code> and rerun ServiceBuilder to regenerate this class.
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
     * @throws SystemException If a system-level error occurs during the creation
     *             process. @AIGeneratedComment.
     */
    public static CreditLineStatement addCreditLineStatement(com.alepo.se.crm.subscriber.model.BankInstances subscriberBank,
            java.util.Date expiryDate, double creditLine, double charge, long transactionID) throws SystemException
    {
        return getService().addCreditLineStatement(subscriberBank, expiryDate, creditLine, charge, transactionID);
    }


    /**
     * Adds the credit line statement to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditLineStatement the credit line statement
     * @return the credit line statement that was added
     */
    public static CreditLineStatement addCreditLineStatement(CreditLineStatement creditLineStatement)
    {
        return getService().addCreditLineStatement(creditLineStatement);
    }


    /**
     * Creates a new credit line statement with the primary key. Does not add the credit
     * line statement to the database.
     *
     * @param statementIndex the primary key for the new credit line statement
     * @return the new credit line statement
     */
    public static CreditLineStatement createCreditLineStatement(long statementIndex)
    {
        return getService().createCreditLineStatement(statementIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the credit line statement from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditLineStatement the credit line statement
     * @return the credit line statement that was removed
     */
    public static CreditLineStatement deleteCreditLineStatement(CreditLineStatement creditLineStatement)
    {
        return getService().deleteCreditLineStatement(creditLineStatement);
    }


    /**
     * Deletes the credit line statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement that was removed
     * @throws PortalException if a credit line statement with the primary key could not
     *             be found
     */
    public static CreditLineStatement deleteCreditLineStatement(long statementIndex) throws PortalException
    {
        return getService().deleteCreditLineStatement(statementIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static CreditLineStatement fetchCreditLineStatement(long statementIndex)
    {
        return getService().fetchCreditLineStatement(statementIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
     *             logic occurs. @AIGeneratedComment.
     */
    public static List<Object> getActiveCreditLines(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoCustomException,
            com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getActiveCreditLines(subscriberIndex);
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
     *             process. @AIGeneratedComment.
     */
    public static CreditLineStatement getCreditLine(long bankInstanceIndex) throws SystemException
    {
        return getService().getCreditLine(bankInstanceIndex);
    }


    /**
     * Returns the credit line statement with the primary key.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement
     * @throws PortalException if a credit line statement with the primary key could not
     *             be found
     */
    public static CreditLineStatement getCreditLineStatement(long statementIndex) throws PortalException
    {
        return getService().getCreditLineStatement(statementIndex);
    }


    /**
     * Returns a range of all the credit line statements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @return the range of credit line statements
     */
    public static List<CreditLineStatement> getCreditLineStatements(int start, int end)
    {
        return getService().getCreditLineStatements(start, end);
    }


    /**
     * Returns the number of credit line statements.
     *
     * @return the number of credit line statements
     */
    public static int getCreditLineStatementsCount()
    {
        return getService().getCreditLineStatementsCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
     *         and not expired. @AIGeneratedComment.
     */
    public static CreditLineStatement getNotExpiredRecoveredCreditLine(long subscriberIndex, boolean isRecovered, java.util.Date expiryDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getNotExpiredRecoveredCreditLine(subscriberIndex, isRecovered, expiryDate);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
     *         given transaction. @AIGeneratedComment.
     */
    public static CreditLineStatement getSubscribersCreditLineByTransactionId(long subscriberIndex, boolean isRecovered, String transactionId)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getSubscribersCreditLineByTransactionId(subscriberIndex, isRecovered, transactionId);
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
     * @throws AlepoRollBackException If a rollback is required due to a processing
     *             error. @AIGeneratedComment.
     */
    public static CreditLineStatement getUnrecoveredCreditLine(long subscriberIndex, boolean isRecovered)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getUnrecoveredCreditLine(subscriberIndex, isRecovered);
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
     *             logic occurs. @AIGeneratedComment.
     */
    public static void isActiveCreditLineExist(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoCustomException,
            com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().isActiveCreditLineExist(subscriberIndex);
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
     * @throws SystemException If there is a system-level error during the reset
     *             process. @AIGeneratedComment.
     */
    public static void resetCreditLine(CreditLineStatement creditLine, String resetBy) throws PortalException, SystemException
    {
        getService().resetCreditLine(creditLine, resetBy);
    }


    /**
     * Updates the credit line statement in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditLineStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditLineStatement the credit line statement
     * @return the credit line statement that was updated
     */
    public static CreditLineStatement updateCreditLineStatement(CreditLineStatement creditLineStatement)
    {
        return getService().updateCreditLineStatement(creditLineStatement);
    }


    public static CreditLineStatementLocalService getService()
    {
        return _service;
    }

    private static volatile CreditLineStatementLocalService _service;
}