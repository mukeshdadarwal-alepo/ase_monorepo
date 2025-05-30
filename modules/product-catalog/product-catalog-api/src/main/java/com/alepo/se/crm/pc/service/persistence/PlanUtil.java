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

import com.alepo.se.crm.pc.model.Plan;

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
 * The persistence utility for the plan service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PlanPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanPersistence
 * @generated
 */
public class PlanUtil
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
    public static void clearCache(Plan plan)
    {
        getPersistence().clearCache(plan);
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
    public static Map<Serializable, Plan> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Plan> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Plan> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Plan> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Plan update(Plan plan)
    {
        return getPersistence().update(plan);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Plan update(Plan plan, ServiceContext serviceContext)
    {
        return getPersistence().update(plan, serviceContext);
    }


    /**
     * Returns the plan where planName = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPlanException</code> if it could not be found.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    public static Plan findByplanName(String planName, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByplanName(planName, companyId);
    }


    /**
     * Returns the plan where planName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the matching plan, or <code>null</code> if a matching plan could not be
     *         found
     */
    public static Plan fetchByplanName(String planName, long companyId)
    {
        return getPersistence().fetchByplanName(planName, companyId);
    }


    /**
     * Returns the plan where planName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching plan, or <code>null</code> if a matching plan could not be
     *         found
     */
    public static Plan fetchByplanName(String planName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByplanName(planName, companyId, useFinderCache);
    }


    /**
     * Removes the plan where planName = &#63; and companyId = &#63; from the database.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the plan that was removed
     */
    public static Plan removeByplanName(String planName, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().removeByplanName(planName, companyId);
    }


    /**
     * Returns the number of plans where planName = &#63; and companyId = &#63;.
     *
     * @param planName the plan name
     * @param companyId the company ID
     * @return the number of matching plans
     */
    public static int countByplanName(String planName, long companyId)
    {
        return getPersistence().countByplanName(planName, companyId);
    }


    /**
     * Returns all the plans where billingPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @return the matching plans
     */
    public static List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId)
    {
        return getPersistence().findByBillingIndex(billingPolicyIndex, companyId);
    }


    /**
     * Returns a range of all the plans where billingPolicyIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @return the range of matching plans
     */
    public static List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId, int start, int end)
    {
        return getPersistence().findByBillingIndex(billingPolicyIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plans where billingPolicyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plans
     */
    public static List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId, int start, int end,
            OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().findByBillingIndex(billingPolicyIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plans where billingPolicyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plans
     */
    public static List<Plan> findByBillingIndex(long billingPolicyIndex, long companyId, int start, int end,
            OrderByComparator<Plan> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByBillingIndex(billingPolicyIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    public static Plan findByBillingIndex_First(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByBillingIndex_First(billingPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    public static Plan fetchByBillingIndex_First(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().fetchByBillingIndex_First(billingPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    public static Plan findByBillingIndex_Last(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByBillingIndex_Last(billingPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan in the ordered set where billingPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    public static Plan fetchByBillingIndex_Last(long billingPolicyIndex, long companyId, OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().fetchByBillingIndex_Last(billingPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the plans before and after the current plan in the ordered set where
     * billingPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the primary key of the current plan
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    public static Plan[] findByBillingIndex_PrevAndNext(long planIndex, long billingPolicyIndex, long companyId,
            OrderByComparator<Plan> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByBillingIndex_PrevAndNext(planIndex, billingPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plans where billingPolicyIndex = &#63; and companyId = &#63; from
     * the database.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     */
    public static void removeByBillingIndex(long billingPolicyIndex, long companyId)
    {
        getPersistence().removeByBillingIndex(billingPolicyIndex, companyId);
    }


    /**
     * Returns the number of plans where billingPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param billingPolicyIndex the billing policy index
     * @param companyId the company ID
     * @return the number of matching plans
     */
    public static int countByBillingIndex(long billingPolicyIndex, long companyId)
    {
        return getPersistence().countByBillingIndex(billingPolicyIndex, companyId);
    }


    /**
     * Returns all the plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plans
     */
    public static List<Plan> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @return the range of matching plans
     */
    public static List<Plan> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plans
     */
    public static List<Plan> findByCompanyId(long companyId, int start, int end, OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plans
     */
    public static List<Plan> findByCompanyId(long companyId, int start, int end, OrderByComparator<Plan> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    public static Plan findByCompanyId_First(long companyId, OrderByComparator<Plan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    public static Plan fetchByCompanyId_First(long companyId, OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan
     * @throws NoSuchPlanException if a matching plan could not be found
     */
    public static Plan findByCompanyId_Last(long companyId, OrderByComparator<Plan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan, or <code>null</code> if a matching plan could not
     *         be found
     */
    public static Plan fetchByCompanyId_Last(long companyId, OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the plans before and after the current plan in the ordered set where
     * companyId = &#63;.
     *
     * @param planIndex the primary key of the current plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    public static Plan[] findByCompanyId_PrevAndNext(long planIndex, long companyId, OrderByComparator<Plan> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByCompanyId_PrevAndNext(planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plans
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the plan in the entity cache if it is enabled.
     *
     * @param plan the plan
     */
    public static void cacheResult(Plan plan)
    {
        getPersistence().cacheResult(plan);
    }


    /**
     * Caches the plans in the entity cache if it is enabled.
     *
     * @param plans the plans
     */
    public static void cacheResult(List<Plan> plans)
    {
        getPersistence().cacheResult(plans);
    }


    /**
     * Creates a new plan with the primary key. Does not add the plan to the database.
     *
     * @param planIndex the primary key for the new plan
     * @return the new plan
     */
    public static Plan create(long planIndex)
    {
        return getPersistence().create(planIndex);
    }


    /**
     * Removes the plan with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param planIndex the primary key of the plan
     * @return the plan that was removed
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    public static Plan remove(long planIndex) throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().remove(planIndex);
    }


    public static Plan updateImpl(Plan plan)
    {
        return getPersistence().updateImpl(plan);
    }


    /**
     * Returns the plan with the primary key or throws a <code>NoSuchPlanException</code>
     * if it could not be found.
     *
     * @param planIndex the primary key of the plan
     * @return the plan
     * @throws NoSuchPlanException if a plan with the primary key could not be found
     */
    public static Plan findByPrimaryKey(long planIndex) throws com.alepo.se.crm.pc.exception.NoSuchPlanException
    {
        return getPersistence().findByPrimaryKey(planIndex);
    }


    /**
     * Returns the plan with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param planIndex the primary key of the plan
     * @return the plan, or <code>null</code> if a plan with the primary key could not be
     *         found
     */
    public static Plan fetchByPrimaryKey(long planIndex)
    {
        return getPersistence().fetchByPrimaryKey(planIndex);
    }


    /**
     * Returns all the plans.
     *
     * @return the plans
     */
    public static List<Plan> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @return the range of plans
     */
    public static List<Plan> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plans
     */
    public static List<Plan> findAll(int start, int end, OrderByComparator<Plan> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plans
     * @param end the upper bound of the range of plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plans
     */
    public static List<Plan> findAll(int start, int end, OrderByComparator<Plan> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the plans from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of plans.
     *
     * @return the number of plans
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PlanPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PlanPersistence, PlanPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PlanPersistence.class);
        ServiceTracker<PlanPersistence, PlanPersistence> serviceTracker = new ServiceTracker<PlanPersistence, PlanPersistence>(
                bundle.getBundleContext(), PlanPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}