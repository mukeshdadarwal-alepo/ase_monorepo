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
package com.alepo.se.crm.archive.service.persistence;

import com.alepo.se.crm.archive.model.BankInstancesHistory;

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
 * The persistence utility for the bank instances history service. This utility wraps
 * <code>com.alepo.se.crm.archive.service.persistence.impl.BankInstancesHistoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesHistoryPersistence
 * @generated
 */
public class BankInstancesHistoryUtil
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
    public static void clearCache(BankInstancesHistory bankInstancesHistory)
    {
        getPersistence().clearCache(bankInstancesHistory);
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
    public static Map<Serializable, BankInstancesHistory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BankInstancesHistory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BankInstancesHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BankInstancesHistory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BankInstancesHistory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BankInstancesHistory update(BankInstancesHistory bankInstancesHistory)
    {
        return getPersistence().update(bankInstancesHistory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BankInstancesHistory update(BankInstancesHistory bankInstancesHistory, ServiceContext serviceContext)
    {
        return getPersistence().update(bankInstancesHistory, serviceContext);
    }


    /**
     * Returns all the bank instances histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bank instances histories
     */
    public static List<BankInstancesHistory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the bank instances histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @return the range of matching bank instances histories
     */
    public static List<BankInstancesHistory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instances histories where companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instances histories
     */
    public static List<BankInstancesHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<BankInstancesHistory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instances histories where companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instances histories
     */
    public static List<BankInstancesHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<BankInstancesHistory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances history
     * @throws NoSuchBankInstancesHistoryException if a matching bank instances history
     *             could not be found
     */
    public static BankInstancesHistory findByCompanyId_First(long companyId, OrderByComparator<BankInstancesHistory> orderByComparator)
            throws com.alepo.se.crm.archive.exception.NoSuchBankInstancesHistoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances history, or <code>null</code> if a
     *         matching bank instances history could not be found
     */
    public static BankInstancesHistory fetchByCompanyId_First(long companyId, OrderByComparator<BankInstancesHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances history
     * @throws NoSuchBankInstancesHistoryException if a matching bank instances history
     *             could not be found
     */
    public static BankInstancesHistory findByCompanyId_Last(long companyId, OrderByComparator<BankInstancesHistory> orderByComparator)
            throws com.alepo.se.crm.archive.exception.NoSuchBankInstancesHistoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances history, or <code>null</code> if a
     *         matching bank instances history could not be found
     */
    public static BankInstancesHistory fetchByCompanyId_Last(long companyId, OrderByComparator<BankInstancesHistory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the bank instances histories before and after the current bank instances
     * history in the ordered set where companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances history
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    public static BankInstancesHistory[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId,
            OrderByComparator<BankInstancesHistory> orderByComparator) throws com.alepo.se.crm.archive.exception.NoSuchBankInstancesHistoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(bankInstanceIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instances histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of bank instances histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bank instances histories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the bank instances history in the entity cache if it is enabled.
     *
     * @param bankInstancesHistory the bank instances history
     */
    public static void cacheResult(BankInstancesHistory bankInstancesHistory)
    {
        getPersistence().cacheResult(bankInstancesHistory);
    }


    /**
     * Caches the bank instances histories in the entity cache if it is enabled.
     *
     * @param bankInstancesHistories the bank instances histories
     */
    public static void cacheResult(List<BankInstancesHistory> bankInstancesHistories)
    {
        getPersistence().cacheResult(bankInstancesHistories);
    }


    /**
     * Creates a new bank instances history with the primary key. Does not add the bank
     * instances history to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances history
     * @return the new bank instances history
     */
    public static BankInstancesHistory create(long bankInstanceIndex)
    {
        return getPersistence().create(bankInstanceIndex);
    }


    /**
     * Removes the bank instances history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history that was removed
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    public static BankInstancesHistory remove(long bankInstanceIndex) throws com.alepo.se.crm.archive.exception.NoSuchBankInstancesHistoryException
    {
        return getPersistence().remove(bankInstanceIndex);
    }


    public static BankInstancesHistory updateImpl(BankInstancesHistory bankInstancesHistory)
    {
        return getPersistence().updateImpl(bankInstancesHistory);
    }


    /**
     * Returns the bank instances history with the primary key or throws a
     * <code>NoSuchBankInstancesHistoryException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history
     * @throws NoSuchBankInstancesHistoryException if a bank instances history with the
     *             primary key could not be found
     */
    public static BankInstancesHistory findByPrimaryKey(long bankInstanceIndex)
            throws com.alepo.se.crm.archive.exception.NoSuchBankInstancesHistoryException
    {
        return getPersistence().findByPrimaryKey(bankInstanceIndex);
    }


    /**
     * Returns the bank instances history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history, or <code>null</code> if a bank instances
     *         history with the primary key could not be found
     */
    public static BankInstancesHistory fetchByPrimaryKey(long bankInstanceIndex)
    {
        return getPersistence().fetchByPrimaryKey(bankInstanceIndex);
    }


    /**
     * Returns all the bank instances histories.
     *
     * @return the bank instances histories
     */
    public static List<BankInstancesHistory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @return the range of bank instances histories
     */
    public static List<BankInstancesHistory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bank instances histories
     */
    public static List<BankInstancesHistory> findAll(int start, int end, OrderByComparator<BankInstancesHistory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instances histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bank instances histories
     */
    public static List<BankInstancesHistory> findAll(int start, int end, OrderByComparator<BankInstancesHistory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the bank instances histories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of bank instances histories.
     *
     * @return the number of bank instances histories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BankInstancesHistoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BankInstancesHistoryPersistence, BankInstancesHistoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BankInstancesHistoryPersistence.class);
        ServiceTracker<BankInstancesHistoryPersistence, BankInstancesHistoryPersistence> serviceTracker = new ServiceTracker<BankInstancesHistoryPersistence, BankInstancesHistoryPersistence>(
                bundle.getBundleContext(), BankInstancesHistoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}