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
package com.alepo.se.crm.billing.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link CashRegisterLedgerLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLedgerLocalService
 * @generated
 */
public class CashRegisterLedgerLocalServiceWrapper implements CashRegisterLedgerLocalService, ServiceWrapper<CashRegisterLedgerLocalService>
{

    public CashRegisterLedgerLocalServiceWrapper(CashRegisterLedgerLocalService cashRegisterLedgerLocalService)
    {
        _cashRegisterLedgerLocalService = cashRegisterLedgerLocalService;
    }


    /**
     * Adds the cash register ledger to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLedgerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterLedger the cash register ledger
     * @return the cash register ledger that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterLedger addCashRegisterLedger(
            com.alepo.se.crm.billing.model.CashRegisterLedger cashRegisterLedger)
    {
        return _cashRegisterLedgerLocalService.addCashRegisterLedger(cashRegisterLedger);
    }


    /**
     * Creates a new cash register ledger with the primary key. Does not add the cash
     * register ledger to the database.
     *
     * @param ledgerIndex the primary key for the new cash register ledger
     * @return the new cash register ledger
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterLedger createCashRegisterLedger(long ledgerIndex)
    {
        return _cashRegisterLedgerLocalService.createCashRegisterLedger(ledgerIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLedgerLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the cash register ledger from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLedgerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterLedger the cash register ledger
     * @return the cash register ledger that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterLedger deleteCashRegisterLedger(
            com.alepo.se.crm.billing.model.CashRegisterLedger cashRegisterLedger)
    {
        return _cashRegisterLedgerLocalService.deleteCashRegisterLedger(cashRegisterLedger);
    }


    /**
     * Deletes the cash register ledger with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLedgerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger that was removed
     * @throws PortalException if a cash register ledger with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterLedger deleteCashRegisterLedger(long ledgerIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLedgerLocalService.deleteCashRegisterLedger(ledgerIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLedgerLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _cashRegisterLedgerLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _cashRegisterLedgerLocalService.dynamicQuery();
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
        return _cashRegisterLedgerLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterLedgerModelImpl</code>.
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
        return _cashRegisterLedgerLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterLedgerModelImpl</code>.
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
        return _cashRegisterLedgerLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _cashRegisterLedgerLocalService.dynamicQueryCount(dynamicQuery);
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
        return _cashRegisterLedgerLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.CashRegisterLedger fetchCashRegisterLedger(long ledgerIndex)
    {
        return _cashRegisterLedgerLocalService.fetchCashRegisterLedger(ledgerIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _cashRegisterLedgerLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the cash register ledger with the primary key.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger
     * @throws PortalException if a cash register ledger with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterLedger getCashRegisterLedger(long ledgerIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLedgerLocalService.getCashRegisterLedger(ledgerIndex);
    }


    /**
     * Returns a range of all the cash register ledgers.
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterLedgerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register ledgers
     * @param end the upper bound of the range of cash register ledgers (not inclusive)
     * @return the range of cash register ledgers
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.CashRegisterLedger> getCashRegisterLedgers(int start, int end)
    {
        return _cashRegisterLedgerLocalService.getCashRegisterLedgers(start, end);
    }


    /**
     * Returns the number of cash register ledgers.
     *
     * @return the number of cash register ledgers
     */
    @Override
    public int getCashRegisterLedgersCount()
    {
        return _cashRegisterLedgerLocalService.getCashRegisterLedgersCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _cashRegisterLedgerLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _cashRegisterLedgerLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _cashRegisterLedgerLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Logs a transaction in the cash register ledger.
     *
     * This method records a transaction with details such as amount, transaction type,
     * remarks, and adjustment type. It also includes metadata like the screen name where
     * the transaction was initiated, the operation performed, and a reference number. The
     * payment method and transaction number are also logged, along with the change
     * returned if applicable.
     *
     * @param cashRegisterIndex The index of the cash register where the transaction is
     *            logged.
     * @param amount The amount of the transaction.
     * @param transactionType The type of the transaction (e.g., sale, refund).
     * @param remarks Additional remarks for the transaction.
     * @param adjustmentType The type of adjustment if any (e.g., discount, surcharge).
     * @param screenName The name of the screen where the transaction was initiated.
     * @param operation The operation performed (e.g., add, update).
     * @param reference An optional reference number for the transaction.
     * @param paymentMethod The payment method used (e.g., cash, credit card).
     * @param number The transaction number or identifier.
     * @param changeReturn The change returned to the customer, if
     *            any. @AIGeneratedComment.
     */
    @Override
    public void logCashRegisterLedger(Long cashRegisterIndex, double amount, String transactionType, String remarks, String adjustmentType,
            String screenName, String operation, Integer reference, int paymentMethod, String number, double changeReturn)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _cashRegisterLedgerLocalService.logCashRegisterLedger(cashRegisterIndex, amount, transactionType, remarks, adjustmentType, screenName,
                operation, reference, paymentMethod, number, changeReturn);
    }


    /**
     * Updates the cash register ledger in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CashRegisterLedgerLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param cashRegisterLedger the cash register ledger
     * @return the cash register ledger that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.CashRegisterLedger updateCashRegisterLedger(
            com.alepo.se.crm.billing.model.CashRegisterLedger cashRegisterLedger)
    {
        return _cashRegisterLedgerLocalService.updateCashRegisterLedger(cashRegisterLedger);
    }


    @Override
    public CashRegisterLedgerLocalService getWrappedService()
    {
        return _cashRegisterLedgerLocalService;
    }


    @Override
    public void setWrappedService(CashRegisterLedgerLocalService cashRegisterLedgerLocalService)
    {
        _cashRegisterLedgerLocalService = cashRegisterLedgerLocalService;
    }

    private CashRegisterLedgerLocalService _cashRegisterLedgerLocalService;
}