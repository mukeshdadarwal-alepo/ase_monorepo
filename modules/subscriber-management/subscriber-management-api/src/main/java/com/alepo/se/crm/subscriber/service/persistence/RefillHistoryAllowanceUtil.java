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

import com.alepo.se.crm.subscriber.model.RefillHistoryAllowance;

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
 * The persistence utility for the refill history allowance service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.RefillHistoryAllowancePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RefillHistoryAllowancePersistence
 * @generated
 */
public class RefillHistoryAllowanceUtil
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
    public static void clearCache(RefillHistoryAllowance refillHistoryAllowance)
    {
        getPersistence().clearCache(refillHistoryAllowance);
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
    public static Map<Serializable, RefillHistoryAllowance> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RefillHistoryAllowance> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RefillHistoryAllowance> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RefillHistoryAllowance> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RefillHistoryAllowance update(RefillHistoryAllowance refillHistoryAllowance)
    {
        return getPersistence().update(refillHistoryAllowance);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RefillHistoryAllowance update(RefillHistoryAllowance refillHistoryAllowance, ServiceContext serviceContext)
    {
        return getPersistence().update(refillHistoryAllowance, serviceContext);
    }


    /**
     * Returns all the refill history allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching refill history allowances
     */
    public static List<RefillHistoryAllowance> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the refill history allowances where companyId = &#63;.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @return the range of matching refill history allowances
     */
    public static List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the refill history allowances where companyId =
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching refill history allowances
     */
    public static List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the refill history allowances where companyId =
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching refill history allowances
     */
    public static List<RefillHistoryAllowance> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RefillHistoryAllowance> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a matching refill history
     *             allowance could not be found
     */
    public static RefillHistoryAllowance findByCompanyId_First(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryAllowanceException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching refill history allowance, or <code>null</code> if a
     *         matching refill history allowance could not be found
     */
    public static RefillHistoryAllowance fetchByCompanyId_First(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a matching refill history
     *             allowance could not be found
     */
    public static RefillHistoryAllowance findByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryAllowanceException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last refill history allowance in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching refill history allowance, or <code>null</code> if a
     *         matching refill history allowance could not be found
     */
    public static RefillHistoryAllowance fetchByCompanyId_Last(long companyId, OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the refill history allowances before and after the current refill history
     * allowance in the ordered set where companyId = &#63;.
     *
     * @param refillhistoryallowanceindex the primary key of the current refill history
     *            allowance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    public static RefillHistoryAllowance[] findByCompanyId_PrevAndNext(long refillhistoryallowanceindex, long companyId,
            OrderByComparator<RefillHistoryAllowance> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryAllowanceException
    {
        return getPersistence().findByCompanyId_PrevAndNext(refillhistoryallowanceindex, companyId, orderByComparator);
    }


    /**
     * Removes all the refill history allowances where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of refill history allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching refill history allowances
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the refill history allowance in the entity cache if it is enabled.
     *
     * @param refillHistoryAllowance the refill history allowance
     */
    public static void cacheResult(RefillHistoryAllowance refillHistoryAllowance)
    {
        getPersistence().cacheResult(refillHistoryAllowance);
    }


    /**
     * Caches the refill history allowances in the entity cache if it is enabled.
     *
     * @param refillHistoryAllowances the refill history allowances
     */
    public static void cacheResult(List<RefillHistoryAllowance> refillHistoryAllowances)
    {
        getPersistence().cacheResult(refillHistoryAllowances);
    }


    /**
     * Creates a new refill history allowance with the primary key. Does not add the
     * refill history allowance to the database.
     *
     * @param refillhistoryallowanceindex the primary key for the new refill history
     *            allowance
     * @return the new refill history allowance
     */
    public static RefillHistoryAllowance create(long refillhistoryallowanceindex)
    {
        return getPersistence().create(refillhistoryallowanceindex);
    }


    /**
     * Removes the refill history allowance with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance that was removed
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    public static RefillHistoryAllowance remove(long refillhistoryallowanceindex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryAllowanceException
    {
        return getPersistence().remove(refillhistoryallowanceindex);
    }


    public static RefillHistoryAllowance updateImpl(RefillHistoryAllowance refillHistoryAllowance)
    {
        return getPersistence().updateImpl(refillHistoryAllowance);
    }


    /**
     * Returns the refill history allowance with the primary key or throws a
     * <code>NoSuchRefillHistoryAllowanceException</code> if it could not be found.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance
     * @throws NoSuchRefillHistoryAllowanceException if a refill history allowance with
     *             the primary key could not be found
     */
    public static RefillHistoryAllowance findByPrimaryKey(long refillhistoryallowanceindex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRefillHistoryAllowanceException
    {
        return getPersistence().findByPrimaryKey(refillhistoryallowanceindex);
    }


    /**
     * Returns the refill history allowance with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param refillhistoryallowanceindex the primary key of the refill history allowance
     * @return the refill history allowance, or <code>null</code> if a refill history
     *         allowance with the primary key could not be found
     */
    public static RefillHistoryAllowance fetchByPrimaryKey(long refillhistoryallowanceindex)
    {
        return getPersistence().fetchByPrimaryKey(refillhistoryallowanceindex);
    }


    /**
     * Returns all the refill history allowances.
     *
     * @return the refill history allowances
     */
    public static List<RefillHistoryAllowance> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @return the range of refill history allowances
     */
    public static List<RefillHistoryAllowance> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of refill history allowances
     */
    public static List<RefillHistoryAllowance> findAll(int start, int end, OrderByComparator<RefillHistoryAllowance> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the refill history allowances.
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
     * <code>RefillHistoryAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of refill history allowances
     * @param end the upper bound of the range of refill history allowances (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of refill history allowances
     */
    public static List<RefillHistoryAllowance> findAll(int start, int end, OrderByComparator<RefillHistoryAllowance> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the refill history allowances from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of refill history allowances.
     *
     * @return the number of refill history allowances
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static RefillHistoryAllowancePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RefillHistoryAllowancePersistence, RefillHistoryAllowancePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RefillHistoryAllowancePersistence.class);
        ServiceTracker<RefillHistoryAllowancePersistence, RefillHistoryAllowancePersistence> serviceTracker = new ServiceTracker<RefillHistoryAllowancePersistence, RefillHistoryAllowancePersistence>(
                bundle.getBundleContext(), RefillHistoryAllowancePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}