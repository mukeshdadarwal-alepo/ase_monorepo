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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.model.RatePlan;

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
 * The persistence utility for the rate plan service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.RatePlanPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanPersistence
 * @generated
 */
public class RatePlanUtil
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
    public static void clearCache(RatePlan ratePlan)
    {
        getPersistence().clearCache(ratePlan);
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
    public static Map<Serializable, RatePlan> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RatePlan> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RatePlan> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RatePlan> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<RatePlan> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RatePlan update(RatePlan ratePlan)
    {
        return getPersistence().update(ratePlan);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RatePlan update(RatePlan ratePlan, ServiceContext serviceContext)
    {
        return getPersistence().update(ratePlan, serviceContext);
    }


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or throws a <code>NoSuchRatePlanException</code> if it
     * could not be found.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    public static RatePlan findByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanException
    {
        return getPersistence().findByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId);
    }


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching rate plan, or <code>null</code> if a matching rate plan could
     *         not be found
     */
    public static RatePlan fetchByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
    {
        return getPersistence().fetchByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId);
    }


    /**
     * Returns the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching rate plan, or <code>null</code> if a matching rate plan could
     *         not be found
     */
    public static RatePlan fetchByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId, useFinderCache);
    }


    /**
     * Removes the rate plan where ratingGroupIdentifier = &#63; and serviceIdentifier =
     * &#63; and companyId = &#63; from the database.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the rate plan that was removed
     */
    public static RatePlan removeByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanException
    {
        return getPersistence().removeByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId);
    }


    /**
     * Returns the number of rate plans where ratingGroupIdentifier = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param ratingGroupIdentifier the rating group identifier
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching rate plans
     */
    public static int countByRatePlanByNameAndIdentifiers(Integer ratingGroupIdentifier, Integer serviceIdentifier, long companyId)
    {
        return getPersistence().countByRatePlanByNameAndIdentifiers(ratingGroupIdentifier, serviceIdentifier, companyId);
    }


    /**
     * Returns all the rate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rate plans
     */
    public static List<RatePlan> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of matching rate plans
     */
    public static List<RatePlan> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plans
     */
    public static List<RatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlan> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plans
     */
    public static List<RatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlan> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    public static RatePlan findByCompanyId_First(long companyId, OrderByComparator<RatePlan> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan, or <code>null</code> if a matching rate plan
     *         could not be found
     */
    public static RatePlan fetchByCompanyId_First(long companyId, OrderByComparator<RatePlan> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan
     * @throws NoSuchRatePlanException if a matching rate plan could not be found
     */
    public static RatePlan findByCompanyId_Last(long companyId, OrderByComparator<RatePlan> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last rate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan, or <code>null</code> if a matching rate plan
     *         could not be found
     */
    public static RatePlan fetchByCompanyId_Last(long companyId, OrderByComparator<RatePlan> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the rate plans before and after the current rate plan in the ordered set
     * where companyId = &#63;.
     *
     * @param ratePlanIndex the primary key of the current rate plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    public static RatePlan[] findByCompanyId_PrevAndNext(long ratePlanIndex, long companyId, OrderByComparator<RatePlan> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ratePlanIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the rate plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of rate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rate plans
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the rate plan in the entity cache if it is enabled.
     *
     * @param ratePlan the rate plan
     */
    public static void cacheResult(RatePlan ratePlan)
    {
        getPersistence().cacheResult(ratePlan);
    }


    /**
     * Caches the rate plans in the entity cache if it is enabled.
     *
     * @param ratePlans the rate plans
     */
    public static void cacheResult(List<RatePlan> ratePlans)
    {
        getPersistence().cacheResult(ratePlans);
    }


    /**
     * Creates a new rate plan with the primary key. Does not add the rate plan to the
     * database.
     *
     * @param ratePlanIndex the primary key for the new rate plan
     * @return the new rate plan
     */
    public static RatePlan create(long ratePlanIndex)
    {
        return getPersistence().create(ratePlanIndex);
    }


    /**
     * Removes the rate plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan that was removed
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    public static RatePlan remove(long ratePlanIndex) throws com.alepo.se.crm.rc.exception.NoSuchRatePlanException
    {
        return getPersistence().remove(ratePlanIndex);
    }


    public static RatePlan updateImpl(RatePlan ratePlan)
    {
        return getPersistence().updateImpl(ratePlan);
    }


    /**
     * Returns the rate plan with the primary key or throws a
     * <code>NoSuchRatePlanException</code> if it could not be found.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan
     * @throws NoSuchRatePlanException if a rate plan with the primary key could not be
     *             found
     */
    public static RatePlan findByPrimaryKey(long ratePlanIndex) throws com.alepo.se.crm.rc.exception.NoSuchRatePlanException
    {
        return getPersistence().findByPrimaryKey(ratePlanIndex);
    }


    /**
     * Returns the rate plan with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param ratePlanIndex the primary key of the rate plan
     * @return the rate plan, or <code>null</code> if a rate plan with the primary key
     *         could not be found
     */
    public static RatePlan fetchByPrimaryKey(long ratePlanIndex)
    {
        return getPersistence().fetchByPrimaryKey(ratePlanIndex);
    }


    /**
     * Returns all the rate plans.
     *
     * @return the rate plans
     */
    public static List<RatePlan> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @return the range of rate plans
     */
    public static List<RatePlan> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate plans
     */
    public static List<RatePlan> findAll(int start, int end, OrderByComparator<RatePlan> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plans
     * @param end the upper bound of the range of rate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate plans
     */
    public static List<RatePlan> findAll(int start, int end, OrderByComparator<RatePlan> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the rate plans from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of rate plans.
     *
     * @return the number of rate plans
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static RatePlanPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RatePlanPersistence, RatePlanPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RatePlanPersistence.class);
        ServiceTracker<RatePlanPersistence, RatePlanPersistence> serviceTracker = new ServiceTracker<RatePlanPersistence, RatePlanPersistence>(
                bundle.getBundleContext(), RatePlanPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}