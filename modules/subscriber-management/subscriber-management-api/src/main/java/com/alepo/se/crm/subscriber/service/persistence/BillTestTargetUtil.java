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

import com.alepo.se.crm.subscriber.model.BillTestTarget;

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
 * The persistence utility for the bill test target service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.BillTestTargetPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillTestTargetPersistence
 * @generated
 */
public class BillTestTargetUtil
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
    public static void clearCache(BillTestTarget billTestTarget)
    {
        getPersistence().clearCache(billTestTarget);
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
    public static Map<Serializable, BillTestTarget> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BillTestTarget> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BillTestTarget> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BillTestTarget> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BillTestTarget> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BillTestTarget update(BillTestTarget billTestTarget)
    {
        return getPersistence().update(billTestTarget);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BillTestTarget update(BillTestTarget billTestTarget, ServiceContext serviceContext)
    {
        return getPersistence().update(billTestTarget, serviceContext);
    }


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchBillTestTargetException</code> if it could not be found.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    public static BillTestTarget findByBillTestTargetByTargetName(String billTestTargetName, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException
    {
        return getPersistence().findByBillTestTargetByTargetName(billTestTargetName, companyId);
    }


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the matching bill test target, or <code>null</code> if a matching bill test
     *         target could not be found
     */
    public static BillTestTarget fetchByBillTestTargetByTargetName(String billTestTargetName, long companyId)
    {
        return getPersistence().fetchByBillTestTargetByTargetName(billTestTargetName, companyId);
    }


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bill test target, or <code>null</code> if a matching bill test
     *         target could not be found
     */
    public static BillTestTarget fetchByBillTestTargetByTargetName(String billTestTargetName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByBillTestTargetByTargetName(billTestTargetName, companyId, useFinderCache);
    }


    /**
     * Removes the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the bill test target that was removed
     */
    public static BillTestTarget removeByBillTestTargetByTargetName(String billTestTargetName, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException
    {
        return getPersistence().removeByBillTestTargetByTargetName(billTestTargetName, companyId);
    }


    /**
     * Returns the number of bill test targets where billTestTargetName = &#63; and
     * companyId = &#63;.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the number of matching bill test targets
     */
    public static int countByBillTestTargetByTargetName(String billTestTargetName, long companyId)
    {
        return getPersistence().countByBillTestTargetByTargetName(billTestTargetName, companyId);
    }


    /**
     * Returns all the bill test targets where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bill test targets
     */
    public static List<BillTestTarget> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of matching bill test targets
     */
    public static List<BillTestTarget> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bill test targets
     */
    public static List<BillTestTarget> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillTestTarget> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bill test targets
     */
    public static List<BillTestTarget> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillTestTarget> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    public static BillTestTarget findByCompanyId_First(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test target, or <code>null</code> if a matching
     *         bill test target could not be found
     */
    public static BillTestTarget fetchByCompanyId_First(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    public static BillTestTarget findByCompanyId_Last(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test target, or <code>null</code> if a matching bill
     *         test target could not be found
     */
    public static BillTestTarget fetchByCompanyId_Last(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the bill test targets before and after the current bill test target in the
     * ordered set where companyId = &#63;.
     *
     * @param billTestTargetIndex the primary key of the current bill test target
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bill test target
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    public static BillTestTarget[] findByCompanyId_PrevAndNext(long billTestTargetIndex, long companyId,
            OrderByComparator<BillTestTarget> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException
    {
        return getPersistence().findByCompanyId_PrevAndNext(billTestTargetIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the bill test targets where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of bill test targets where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bill test targets
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the bill test target in the entity cache if it is enabled.
     *
     * @param billTestTarget the bill test target
     */
    public static void cacheResult(BillTestTarget billTestTarget)
    {
        getPersistence().cacheResult(billTestTarget);
    }


    /**
     * Caches the bill test targets in the entity cache if it is enabled.
     *
     * @param billTestTargets the bill test targets
     */
    public static void cacheResult(List<BillTestTarget> billTestTargets)
    {
        getPersistence().cacheResult(billTestTargets);
    }


    /**
     * Creates a new bill test target with the primary key. Does not add the bill test
     * target to the database.
     *
     * @param billTestTargetIndex the primary key for the new bill test target
     * @return the new bill test target
     */
    public static BillTestTarget create(long billTestTargetIndex)
    {
        return getPersistence().create(billTestTargetIndex);
    }


    /**
     * Removes the bill test target with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target that was removed
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    public static BillTestTarget remove(long billTestTargetIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException
    {
        return getPersistence().remove(billTestTargetIndex);
    }


    public static BillTestTarget updateImpl(BillTestTarget billTestTarget)
    {
        return getPersistence().updateImpl(billTestTarget);
    }


    /**
     * Returns the bill test target with the primary key or throws a
     * <code>NoSuchBillTestTargetException</code> if it could not be found.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    public static BillTestTarget findByPrimaryKey(long billTestTargetIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException
    {
        return getPersistence().findByPrimaryKey(billTestTargetIndex);
    }


    /**
     * Returns the bill test target with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target, or <code>null</code> if a bill test target with the
     *         primary key could not be found
     */
    public static BillTestTarget fetchByPrimaryKey(long billTestTargetIndex)
    {
        return getPersistence().fetchByPrimaryKey(billTestTargetIndex);
    }


    /**
     * Returns all the bill test targets.
     *
     * @return the bill test targets
     */
    public static List<BillTestTarget> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of bill test targets
     */
    public static List<BillTestTarget> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bill test targets
     */
    public static List<BillTestTarget> findAll(int start, int end, OrderByComparator<BillTestTarget> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bill test targets
     */
    public static List<BillTestTarget> findAll(int start, int end, OrderByComparator<BillTestTarget> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the bill test targets from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of bill test targets.
     *
     * @return the number of bill test targets
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BillTestTargetPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BillTestTargetPersistence, BillTestTargetPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BillTestTargetPersistence.class);
        ServiceTracker<BillTestTargetPersistence, BillTestTargetPersistence> serviceTracker = new ServiceTracker<BillTestTargetPersistence, BillTestTargetPersistence>(
                bundle.getBundleContext(), BillTestTargetPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}