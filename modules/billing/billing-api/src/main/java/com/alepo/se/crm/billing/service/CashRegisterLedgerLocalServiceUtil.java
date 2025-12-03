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

import com.alepo.se.crm.billing.model.CashRegisterLedger;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CashRegisterLedger. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.CashRegisterLedgerLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CashRegisterLedgerLocalService
 * @generated
 */
public class CashRegisterLedgerLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.CashRegisterLedgerLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static CashRegisterLedger addCashRegisterLedger(CashRegisterLedger cashRegisterLedger)
    {
        return getService().addCashRegisterLedger(cashRegisterLedger);
    }


    /**
     * Creates a new cash register ledger with the primary key. Does not add the cash
     * register ledger to the database.
     *
     * @param ledgerIndex the primary key for the new cash register ledger
     * @return the new cash register ledger
     */
    public static CashRegisterLedger createCashRegisterLedger(long ledgerIndex)
    {
        return getService().createCashRegisterLedger(ledgerIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static CashRegisterLedger deleteCashRegisterLedger(CashRegisterLedger cashRegisterLedger)
    {
        return getService().deleteCashRegisterLedger(cashRegisterLedger);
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
    public static CashRegisterLedger deleteCashRegisterLedger(long ledgerIndex) throws PortalException
    {
        return getService().deleteCashRegisterLedger(ledgerIndex);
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
     * <code>com.alepo.se.crm.billing.model.impl.CashRegisterLedgerModelImpl</code>.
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


    public static CashRegisterLedger fetchCashRegisterLedger(long ledgerIndex)
    {
        return getService().fetchCashRegisterLedger(ledgerIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the cash register ledger with the primary key.
     *
     * @param ledgerIndex the primary key of the cash register ledger
     * @return the cash register ledger
     * @throws PortalException if a cash register ledger with the primary key could not be
     *             found
     */
    public static CashRegisterLedger getCashRegisterLedger(long ledgerIndex) throws PortalException
    {
        return getService().getCashRegisterLedger(ledgerIndex);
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
    public static List<CashRegisterLedger> getCashRegisterLedgers(int start, int end)
    {
        return getService().getCashRegisterLedgers(start, end);
    }


    /**
     * Returns the number of cash register ledgers.
     *
     * @return the number of cash register ledgers
     */
    public static int getCashRegisterLedgersCount()
    {
        return getService().getCashRegisterLedgersCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
    public static void logCashRegisterLedger(Long cashRegisterIndex, double amount, String transactionType, String remarks, String adjustmentType,
            String screenName, String operation, Integer reference, int paymentMethod, String number, double changeReturn)
            throws PortalException, SystemException
    {
        getService().logCashRegisterLedger(cashRegisterIndex, amount, transactionType, remarks, adjustmentType, screenName, operation, reference,
                paymentMethod, number, changeReturn);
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
    public static CashRegisterLedger updateCashRegisterLedger(CashRegisterLedger cashRegisterLedger)
    {
        return getService().updateCashRegisterLedger(cashRegisterLedger);
    }


    public static CashRegisterLedgerLocalService getService()
    {
        return _service;
    }

    private static volatile CashRegisterLedgerLocalService _service;
}