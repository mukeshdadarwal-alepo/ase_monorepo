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

import com.alepo.se.crm.pc.model.AffiliatePlan;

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
 * The persistence utility for the affiliate plan service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.AffiliatePlanPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatePlanPersistence
 * @generated
 */
public class AffiliatePlanUtil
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
    public static void clearCache(AffiliatePlan affiliatePlan)
    {
        getPersistence().clearCache(affiliatePlan);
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
    public static Map<Serializable, AffiliatePlan> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AffiliatePlan> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AffiliatePlan> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AffiliatePlan> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AffiliatePlan update(AffiliatePlan affiliatePlan)
    {
        return getPersistence().update(affiliatePlan);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AffiliatePlan update(AffiliatePlan affiliatePlan, ServiceContext serviceContext)
    {
        return getPersistence().update(affiliatePlan, serviceContext);
    }


    /**
     * Returns all the affiliate plans where planIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching affiliate plans
     */
    public static List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId)
    {
        return getPersistence().findByAffiliatePlans(planIndex, companyId);
    }


    /**
     * Returns a range of all the affiliate plans where planIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of matching affiliate plans
     */
    public static List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end)
    {
        return getPersistence().findByAffiliatePlans(planIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate plans where planIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate plans
     */
    public static List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end,
            OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().findByAffiliatePlans(planIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate plans where planIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate plans
     */
    public static List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end,
            OrderByComparator<AffiliatePlan> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAffiliatePlans(planIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public static AffiliatePlan findByAffiliatePlans_First(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().findByAffiliatePlans_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public static AffiliatePlan fetchByAffiliatePlans_First(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().fetchByAffiliatePlans_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public static AffiliatePlan findByAffiliatePlans_Last(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().findByAffiliatePlans_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public static AffiliatePlan fetchByAffiliatePlans_Last(long planIndex, long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().fetchByAffiliatePlans_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate plans before and after the current affiliate plan in the
     * ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param affiliatePlanIndex the primary key of the current affiliate plan
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public static AffiliatePlan[] findByAffiliatePlans_PrevAndNext(long affiliatePlanIndex, long planIndex, long companyId,
            OrderByComparator<AffiliatePlan> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().findByAffiliatePlans_PrevAndNext(affiliatePlanIndex, planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate plans where planIndex = &#63; and companyId = &#63; from
     * the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public static void removeByAffiliatePlans(long planIndex, long companyId)
    {
        getPersistence().removeByAffiliatePlans(planIndex, companyId);
    }


    /**
     * Returns the number of affiliate plans where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching affiliate plans
     */
    public static int countByAffiliatePlans(long planIndex, long companyId)
    {
        return getPersistence().countByAffiliatePlans(planIndex, companyId);
    }


    /**
     * Returns all the affiliate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate plans
     */
    public static List<AffiliatePlan> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of matching affiliate plans
     */
    public static List<AffiliatePlan> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate plans
     */
    public static List<AffiliatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate plans
     */
    public static List<AffiliatePlan> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliatePlan> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public static AffiliatePlan findByCompanyId_First(long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public static AffiliatePlan fetchByCompanyId_First(long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public static AffiliatePlan findByCompanyId_Last(long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public static AffiliatePlan fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the affiliate plans before and after the current affiliate plan in the
     * ordered set where companyId = &#63;.
     *
     * @param affiliatePlanIndex the primary key of the current affiliate plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public static AffiliatePlan[] findByCompanyId_PrevAndNext(long affiliatePlanIndex, long companyId,
            OrderByComparator<AffiliatePlan> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().findByCompanyId_PrevAndNext(affiliatePlanIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of affiliate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate plans
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the affiliate plan in the entity cache if it is enabled.
     *
     * @param affiliatePlan the affiliate plan
     */
    public static void cacheResult(AffiliatePlan affiliatePlan)
    {
        getPersistence().cacheResult(affiliatePlan);
    }


    /**
     * Caches the affiliate plans in the entity cache if it is enabled.
     *
     * @param affiliatePlans the affiliate plans
     */
    public static void cacheResult(List<AffiliatePlan> affiliatePlans)
    {
        getPersistence().cacheResult(affiliatePlans);
    }


    /**
     * Creates a new affiliate plan with the primary key. Does not add the affiliate plan
     * to the database.
     *
     * @param affiliatePlanIndex the primary key for the new affiliate plan
     * @return the new affiliate plan
     */
    public static AffiliatePlan create(long affiliatePlanIndex)
    {
        return getPersistence().create(affiliatePlanIndex);
    }


    /**
     * Removes the affiliate plan with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan that was removed
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public static AffiliatePlan remove(long affiliatePlanIndex) throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().remove(affiliatePlanIndex);
    }


    public static AffiliatePlan updateImpl(AffiliatePlan affiliatePlan)
    {
        return getPersistence().updateImpl(affiliatePlan);
    }


    /**
     * Returns the affiliate plan with the primary key or throws a
     * <code>NoSuchAffiliatePlanException</code> if it could not be found.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public static AffiliatePlan findByPrimaryKey(long affiliatePlanIndex) throws com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException
    {
        return getPersistence().findByPrimaryKey(affiliatePlanIndex);
    }


    /**
     * Returns the affiliate plan with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan, or <code>null</code> if a affiliate plan with the
     *         primary key could not be found
     */
    public static AffiliatePlan fetchByPrimaryKey(long affiliatePlanIndex)
    {
        return getPersistence().fetchByPrimaryKey(affiliatePlanIndex);
    }


    /**
     * Returns all the affiliate plans.
     *
     * @return the affiliate plans
     */
    public static List<AffiliatePlan> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of affiliate plans
     */
    public static List<AffiliatePlan> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate plans
     */
    public static List<AffiliatePlan> findAll(int start, int end, OrderByComparator<AffiliatePlan> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate plans
     */
    public static List<AffiliatePlan> findAll(int start, int end, OrderByComparator<AffiliatePlan> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the affiliate plans from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of affiliate plans.
     *
     * @return the number of affiliate plans
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AffiliatePlanPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AffiliatePlanPersistence, AffiliatePlanPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AffiliatePlanPersistence.class);
        ServiceTracker<AffiliatePlanPersistence, AffiliatePlanPersistence> serviceTracker = new ServiceTracker<AffiliatePlanPersistence, AffiliatePlanPersistence>(
                bundle.getBundleContext(), AffiliatePlanPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}