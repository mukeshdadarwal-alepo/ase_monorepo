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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CreditLineStatementLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatementLocalService
 * @generated
 */
public class CreditLineStatementLocalServiceWrapper implements CreditLineStatementLocalService, ServiceWrapper<CreditLineStatementLocalService>
{

    public CreditLineStatementLocalServiceWrapper(CreditLineStatementLocalService creditLineStatementLocalService)
    {
        _creditLineStatementLocalService = creditLineStatementLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement addCreditLineStatement(
            com.alepo.se.crm.subscriber.model.BankInstances subscriberBank, java.util.Date expiryDate, double creditLine, double charge,
            long transactionID) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.addCreditLineStatement(subscriberBank, expiryDate, creditLine, charge, transactionID);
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement addCreditLineStatement(
            com.alepo.se.crm.subscriber.model.CreditLineStatement creditLineStatement)
    {
        return _creditLineStatementLocalService.addCreditLineStatement(creditLineStatement);
    }


    /**
     * Creates a new credit line statement with the primary key. Does not add the credit
     * line statement to the database.
     *
     * @param statementIndex the primary key for the new credit line statement
     * @return the new credit line statement
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement createCreditLineStatement(long statementIndex)
    {
        return _creditLineStatementLocalService.createCreditLineStatement(statementIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.createPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement deleteCreditLineStatement(
            com.alepo.se.crm.subscriber.model.CreditLineStatement creditLineStatement)
    {
        return _creditLineStatementLocalService.deleteCreditLineStatement(creditLineStatement);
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement deleteCreditLineStatement(long statementIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.deleteCreditLineStatement(statementIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _creditLineStatementLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _creditLineStatementLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _creditLineStatementLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _creditLineStatementLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _creditLineStatementLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _creditLineStatementLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _creditLineStatementLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement fetchCreditLineStatement(long statementIndex)
    {
        return _creditLineStatementLocalService.fetchCreditLineStatement(statementIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _creditLineStatementLocalService.getActionableDynamicQuery();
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
    @Override
    public java.util.List<Object> getActiveCreditLines(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoCustomException,
            com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getActiveCreditLines(subscriberIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getCreditLine(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getCreditLine(bankInstanceIndex);
    }


    /**
     * Returns the credit line statement with the primary key.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement
     * @throws PortalException if a credit line statement with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getCreditLineStatement(long statementIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.getCreditLineStatement(statementIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.CreditLineStatement> getCreditLineStatements(int start, int end)
    {
        return _creditLineStatementLocalService.getCreditLineStatements(start, end);
    }


    /**
     * Returns the number of credit line statements.
     *
     * @return the number of credit line statements
     */
    @Override
    public int getCreditLineStatementsCount()
    {
        return _creditLineStatementLocalService.getCreditLineStatementsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _creditLineStatementLocalService.getIndexableActionableDynamicQuery();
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getNotExpiredRecoveredCreditLine(long subscriberIndex, boolean isRecovered,
            java.util.Date expiryDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getNotExpiredRecoveredCreditLine(subscriberIndex, isRecovered, expiryDate);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _creditLineStatementLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditLineStatementLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getSubscribersCreditLineByTransactionId(long subscriberIndex, boolean isRecovered,
            String transactionId)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getSubscribersCreditLineByTransactionId(subscriberIndex, isRecovered, transactionId);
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement getUnrecoveredCreditLine(long subscriberIndex, boolean isRecovered)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _creditLineStatementLocalService.getUnrecoveredCreditLine(subscriberIndex, isRecovered);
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
    @Override
    public void isActiveCreditLineExist(long subscriberIndex) throws com.alepo.se.administrator.custom.exception.AlepoCustomException,
            com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _creditLineStatementLocalService.isActiveCreditLineExist(subscriberIndex);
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
    @Override
    public void resetCreditLine(com.alepo.se.crm.subscriber.model.CreditLineStatement creditLine, String resetBy)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _creditLineStatementLocalService.resetCreditLine(creditLine, resetBy);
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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditLineStatement updateCreditLineStatement(
            com.alepo.se.crm.subscriber.model.CreditLineStatement creditLineStatement)
    {
        return _creditLineStatementLocalService.updateCreditLineStatement(creditLineStatement);
    }


    @Override
    public CreditLineStatementLocalService getWrappedService()
    {
        return _creditLineStatementLocalService;
    }


    @Override
    public void setWrappedService(CreditLineStatementLocalService creditLineStatementLocalService)
    {
        _creditLineStatementLocalService = creditLineStatementLocalService;
    }

    private CreditLineStatementLocalService _creditLineStatementLocalService;
}