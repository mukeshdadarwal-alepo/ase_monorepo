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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.CreditTransferHistory;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the credit transfer history service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.CreditTransferHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferHistoryPersistence
 * @generated
 */
public class CreditTransferHistoryUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(CreditTransferHistory creditTransferHistory)
    {
        getPersistence().clearCache(creditTransferHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, CreditTransferHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CreditTransferHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CreditTransferHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CreditTransferHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CreditTransferHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CreditTransferHistory update(CreditTransferHistory creditTransferHistory)
    {
        return getPersistence().update(creditTransferHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CreditTransferHistory update(CreditTransferHistory creditTransferHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(creditTransferHistory, serviceContext);
    }


    /**
     * Returns all the credit transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit transfer histories
     */
    public static List<CreditTransferHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the credit transfer histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @return the range of matching credit transfer histories
     */
    public static List<CreditTransferHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the credit transfer histories where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit transfer histories
     */
    public static List<CreditTransferHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditTransferHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit transfer histories where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit transfer histories
     */
    public static List<CreditTransferHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditTransferHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a matching credit transfer history
     *             could not be found
     */
    public static CreditTransferHistory findByCompanyId_First(long companyId, OrderByComparator<CreditTransferHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCreditTransferHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer history, or <code>null</code> if a
     *         matching credit transfer history could not be found
     */
    public static CreditTransferHistory fetchByCompanyId_First(long companyId, OrderByComparator<CreditTransferHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a matching credit transfer history
     *             could not be found
     */
    public static CreditTransferHistory findByCompanyId_Last(long companyId, OrderByComparator<CreditTransferHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCreditTransferHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer history, or <code>null</code> if a
     *         matching credit transfer history could not be found
     */
    public static CreditTransferHistory fetchByCompanyId_Last(long companyId, OrderByComparator<CreditTransferHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the credit transfer histories before and after the current credit transfer
     * history in the ordered set where companyId = &#63;.
     *
     * @param historyIndex the primary key of the current credit transfer history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a credit transfer history with the
     *             primary key could not be found
     */
    public static CreditTransferHistory[] findByCompanyId_PrevAndNext(long historyIndex, long companyId,
            OrderByComparator<CreditTransferHistory> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCreditTransferHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(historyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the credit transfer histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of credit transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit transfer histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the credit transfer history in the entity cache if it is enabled.
     *
     * @param creditTransferHistory the credit transfer history
     */
    public static void cacheResult(CreditTransferHistory creditTransferHistory)
    {
        getPersistence().cacheResult(creditTransferHistory);
    }


    /**
     * Caches the credit transfer histories in the entity cache if it is enabled.
     *
     * @param creditTransferHistories the credit transfer histories
     */
    public static void cacheResult(List<CreditTransferHistory> creditTransferHistories)
    {
        getPersistence().cacheResult(creditTransferHistories);
    }


    /**
     * Creates a new credit transfer history with the primary key. Does not add the credit
     * transfer history to the database.
     *
     * @param historyIndex the primary key for the new credit transfer history
     * @return the new credit transfer history
     */
    public static CreditTransferHistory create(long historyIndex)
    {
        return getPersistence().create(historyIndex);
    }


    /**
     * Removes the credit transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history that was removed
     * @throws NoSuchCreditTransferHistoryException if a credit transfer history with the
     *             primary key could not be found
     */
    public static CreditTransferHistory remove(long historyIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchCreditTransferHistoryException
    {
        return getPersistence().remove(historyIndex);
    }


    public static CreditTransferHistory updateImpl(CreditTransferHistory creditTransferHistory)
    {
        return getPersistence().updateImpl(creditTransferHistory);
    }


    /**
     * Returns the credit transfer history with the primary key or throws a
     * <code>NoSuchCreditTransferHistoryException</code> if it could not be found.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history
     * @throws NoSuchCreditTransferHistoryException if a credit transfer history with the
     *             primary key could not be found
     */
    public static CreditTransferHistory findByPrimaryKey(long historyIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCreditTransferHistoryException
    {
        return getPersistence().findByPrimaryKey(historyIndex);
    }


    /**
     * Returns the credit transfer history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history, or <code>null</code> if a credit transfer
     *         history with the primary key could not be found
     */
    public static CreditTransferHistory fetchByPrimaryKey(long historyIndex)
    {
        return getPersistence().fetchByPrimaryKey(historyIndex);
    }


    /**
     * Returns all the credit transfer histories.
     *
     * @return the credit transfer histories
     */
    public static List<CreditTransferHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the credit transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @return the range of credit transfer histories
     */
    public static List<CreditTransferHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the credit transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit transfer histories
     */
    public static List<CreditTransferHistory> findAll(int start, int end, OrderByComparator<CreditTransferHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit transfer histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit transfer histories
     */
    public static List<CreditTransferHistory> findAll(int start, int end, OrderByComparator<CreditTransferHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the credit transfer histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of credit transfer histories.
     *
     * @return the number of credit transfer histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CreditTransferHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CreditTransferHistoryPersistence, CreditTransferHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CreditTransferHistoryPersistence.class);
        ServiceTracker<CreditTransferHistoryPersistence, CreditTransferHistoryPersistence> serviceTracker = new ServiceTracker<CreditTransferHistoryPersistence, CreditTransferHistoryPersistence>(
                bundle.getBundleContext(), CreditTransferHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}