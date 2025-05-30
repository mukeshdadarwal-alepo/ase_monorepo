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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.AccountsSwitchFees;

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
 * The persistence utility for the accounts switch fees service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.AccountsSwitchFeesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFeesPersistence
 * @generated
 */
public class AccountsSwitchFeesUtil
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
    public static void clearCache(AccountsSwitchFees accountsSwitchFees)
    {
        getPersistence().clearCache(accountsSwitchFees);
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
    public static Map<Serializable, AccountsSwitchFees> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AccountsSwitchFees> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AccountsSwitchFees> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AccountsSwitchFees> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AccountsSwitchFees update(AccountsSwitchFees accountsSwitchFees)
    {
        return getPersistence().update(accountsSwitchFees);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AccountsSwitchFees update(AccountsSwitchFees accountsSwitchFees, ServiceContext serviceContext)
    {
        return getPersistence().update(accountsSwitchFees, serviceContext);
    }


    /**
     * Returns all the accounts switch feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching accounts switch feeses
     */
    public static List<AccountsSwitchFees> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of matching accounts switch feeses
     */
    public static List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching accounts switch feeses
     */
    public static List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching accounts switch feeses
     */
    public static List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AccountsSwitchFees> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a matching accounts switch fees could
     *             not be found
     */
    public static AccountsSwitchFees findByCompanyId_First(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching accounts switch fees, or <code>null</code> if a matching
     *         accounts switch fees could not be found
     */
    public static AccountsSwitchFees fetchByCompanyId_First(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a matching accounts switch fees could
     *             not be found
     */
    public static AccountsSwitchFees findByCompanyId_Last(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching accounts switch fees, or <code>null</code> if a matching
     *         accounts switch fees could not be found
     */
    public static AccountsSwitchFees fetchByCompanyId_Last(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the accounts switch feeses before and after the current accounts switch
     * fees in the ordered set where companyId = &#63;.
     *
     * @param accountsSwitchFeesIndex the primary key of the current accounts switch fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    public static AccountsSwitchFees[] findByCompanyId_PrevAndNext(long accountsSwitchFeesIndex, long companyId,
            OrderByComparator<AccountsSwitchFees> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(accountsSwitchFeesIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the accounts switch feeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of accounts switch feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching accounts switch feeses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the accounts switch fees in the entity cache if it is enabled.
     *
     * @param accountsSwitchFees the accounts switch fees
     */
    public static void cacheResult(AccountsSwitchFees accountsSwitchFees)
    {
        getPersistence().cacheResult(accountsSwitchFees);
    }


    /**
     * Caches the accounts switch feeses in the entity cache if it is enabled.
     *
     * @param accountsSwitchFeeses the accounts switch feeses
     */
    public static void cacheResult(List<AccountsSwitchFees> accountsSwitchFeeses)
    {
        getPersistence().cacheResult(accountsSwitchFeeses);
    }


    /**
     * Creates a new accounts switch fees with the primary key. Does not add the accounts
     * switch fees to the database.
     *
     * @param accountsSwitchFeesIndex the primary key for the new accounts switch fees
     * @return the new accounts switch fees
     */
    public static AccountsSwitchFees create(long accountsSwitchFeesIndex)
    {
        return getPersistence().create(accountsSwitchFeesIndex);
    }


    /**
     * Removes the accounts switch fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees that was removed
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    public static AccountsSwitchFees remove(long accountsSwitchFeesIndex) throws com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException
    {
        return getPersistence().remove(accountsSwitchFeesIndex);
    }


    public static AccountsSwitchFees updateImpl(AccountsSwitchFees accountsSwitchFees)
    {
        return getPersistence().updateImpl(accountsSwitchFees);
    }


    /**
     * Returns the accounts switch fees with the primary key or throws a
     * <code>NoSuchAccountsSwitchFeesException</code> if it could not be found.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    public static AccountsSwitchFees findByPrimaryKey(long accountsSwitchFeesIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException
    {
        return getPersistence().findByPrimaryKey(accountsSwitchFeesIndex);
    }


    /**
     * Returns the accounts switch fees with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees, or <code>null</code> if a accounts switch fees
     *         with the primary key could not be found
     */
    public static AccountsSwitchFees fetchByPrimaryKey(long accountsSwitchFeesIndex)
    {
        return getPersistence().fetchByPrimaryKey(accountsSwitchFeesIndex);
    }


    /**
     * Returns all the accounts switch feeses.
     *
     * @return the accounts switch feeses
     */
    public static List<AccountsSwitchFees> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of accounts switch feeses
     */
    public static List<AccountsSwitchFees> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of accounts switch feeses
     */
    public static List<AccountsSwitchFees> findAll(int start, int end, OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of accounts switch feeses
     */
    public static List<AccountsSwitchFees> findAll(int start, int end, OrderByComparator<AccountsSwitchFees> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the accounts switch feeses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of accounts switch feeses.
     *
     * @return the number of accounts switch feeses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AccountsSwitchFeesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AccountsSwitchFeesPersistence, AccountsSwitchFeesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AccountsSwitchFeesPersistence.class);
        ServiceTracker<AccountsSwitchFeesPersistence, AccountsSwitchFeesPersistence> serviceTracker = new ServiceTracker<AccountsSwitchFeesPersistence, AccountsSwitchFeesPersistence>(
                bundle.getBundleContext(), AccountsSwitchFeesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}