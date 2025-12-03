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
 * Provides a wrapper for {@link FinancialTransactionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see FinancialTransactionsLocalService
 * @generated
 */
public class FinancialTransactionsLocalServiceWrapper implements FinancialTransactionsLocalService, ServiceWrapper<FinancialTransactionsLocalService>
{

    public FinancialTransactionsLocalServiceWrapper(FinancialTransactionsLocalService financialTransactionsLocalService)
    {
        _financialTransactionsLocalService = financialTransactionsLocalService;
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
     * @param referenceNumber A unique reference number for the
     *            transaction. @AIGeneratedComment.
     */
    @Override
    public void addFinancialTransactions(java.util.Date createDate, long operationEventIndex, double total, long transactionType,
            long subscriberIndex, String performBy, double balance, double totalInPreferredCurrency, String remark, long referenceNumber)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        _financialTransactionsLocalService.addFinancialTransactions(createDate, operationEventIndex, total, transactionType, subscriberIndex,
                performBy, balance, totalInPreferredCurrency, remark, referenceNumber);
    }


    /**
     * Adds the financial transactions to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FinancialTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param financialTransactions the financial transactions
     * @return the financial transactions that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FinancialTransactions addFinancialTransactions(
            com.alepo.se.crm.subscriber.model.FinancialTransactions financialTransactions)
    {
        return _financialTransactionsLocalService.addFinancialTransactions(financialTransactions);
    }


    /**
     * Creates a new financial transactions with the primary key. Does not add the
     * financial transactions to the database.
     *
     * @param financialTransactionIndex the primary key for the new financial transactions
     * @return the new financial transactions
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FinancialTransactions createFinancialTransactions(long financialTransactionIndex)
    {
        return _financialTransactionsLocalService.createFinancialTransactions(financialTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _financialTransactionsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the financial transactions from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FinancialTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param financialTransactions the financial transactions
     * @return the financial transactions that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FinancialTransactions deleteFinancialTransactions(
            com.alepo.se.crm.subscriber.model.FinancialTransactions financialTransactions)
    {
        return _financialTransactionsLocalService.deleteFinancialTransactions(financialTransactions);
    }


    /**
     * Deletes the financial transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FinancialTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions that was removed
     * @throws PortalException if a financial transactions with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FinancialTransactions deleteFinancialTransactions(long financialTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _financialTransactionsLocalService.deleteFinancialTransactions(financialTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _financialTransactionsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _financialTransactionsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _financialTransactionsLocalService.dynamicQuery();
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
        return _financialTransactionsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FinancialTransactionsModelImpl</code>.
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
        return _financialTransactionsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FinancialTransactionsModelImpl</code>.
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
        return _financialTransactionsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _financialTransactionsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _financialTransactionsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.FinancialTransactions fetchFinancialTransactions(long financialTransactionIndex)
    {
        return _financialTransactionsLocalService.fetchFinancialTransactions(financialTransactionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _financialTransactionsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the financial transactions with the primary key.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions
     * @throws PortalException if a financial transactions with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FinancialTransactions getFinancialTransactions(long financialTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _financialTransactionsLocalService.getFinancialTransactions(financialTransactionIndex);
    }


    /**
     * Returns a range of all the financial transactionses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @return the range of financial transactionses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.FinancialTransactions> getFinancialTransactionses(int start, int end)
    {
        return _financialTransactionsLocalService.getFinancialTransactionses(start, end);
    }


    /**
     * Returns the number of financial transactionses.
     *
     * @return the number of financial transactionses
     */
    @Override
    public int getFinancialTransactionsesCount()
    {
        return _financialTransactionsLocalService.getFinancialTransactionsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _financialTransactionsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _financialTransactionsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _financialTransactionsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the financial transactions in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect FinancialTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param financialTransactions the financial transactions
     * @return the financial transactions that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.FinancialTransactions updateFinancialTransactions(
            com.alepo.se.crm.subscriber.model.FinancialTransactions financialTransactions)
    {
        return _financialTransactionsLocalService.updateFinancialTransactions(financialTransactions);
    }


    @Override
    public FinancialTransactionsLocalService getWrappedService()
    {
        return _financialTransactionsLocalService;
    }


    @Override
    public void setWrappedService(FinancialTransactionsLocalService financialTransactionsLocalService)
    {
        _financialTransactionsLocalService = financialTransactionsLocalService;
    }

    private FinancialTransactionsLocalService _financialTransactionsLocalService;
}