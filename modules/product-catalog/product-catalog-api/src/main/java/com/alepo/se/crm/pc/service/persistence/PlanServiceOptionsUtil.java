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

import com.alepo.se.crm.pc.model.PlanServiceOptions;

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
 * The persistence utility for the plan service options service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PlanServiceOptionsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptionsPersistence
 * @generated
 */
public class PlanServiceOptionsUtil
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
    public static void clearCache(PlanServiceOptions planServiceOptions)
    {
        getPersistence().clearCache(planServiceOptions);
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
    public static Map<Serializable, PlanServiceOptions> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PlanServiceOptions> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PlanServiceOptions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PlanServiceOptions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PlanServiceOptions update(PlanServiceOptions planServiceOptions)
    {
        return getPersistence().update(planServiceOptions);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PlanServiceOptions update(PlanServiceOptions planServiceOptions, ServiceContext serviceContext)
    {
        return getPersistence().update(planServiceOptions, serviceContext);
    }


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPlanServiceOptionsException</code> if it could not be found.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public static PlanServiceOptions findByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service options, or <code>null</code> if a matching plan
     *         service options could not be found
     */
    public static PlanServiceOptions fetchByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
    {
        return getPersistence().fetchByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching plan service options, or <code>null</code> if a matching plan
     *         service options could not be found
     */
    public static PlanServiceOptions fetchByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId, useFinderCache);
    }


    /**
     * Removes the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the plan service options that was removed
     */
    public static PlanServiceOptions removeByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().removeByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the number of plan service optionses where planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public static int countByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
    {
        return getPersistence().countByPlanServiceOptionsEntity(planIndex, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns all the plan service optionses where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    public static List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId)
    {
        return getPersistence().findByPlanServiceOptionsByPlan(planIndex, companyId);
    }


    /**
     * Returns a range of all the plan service optionses where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPlanServiceOptionsByPlan(planIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan service optionses where planIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().findByPlanServiceOptionsByPlan(planIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan service optionses where planIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPlanServiceOptionsByPlan(planIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public static PlanServiceOptions findByPlanServiceOptionsByPlan_First(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByPlanServiceOptionsByPlan_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public static PlanServiceOptions fetchByPlanServiceOptionsByPlan_First(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByPlanServiceOptionsByPlan_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public static PlanServiceOptions findByPlanServiceOptionsByPlan_Last(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByPlanServiceOptionsByPlan_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public static PlanServiceOptions fetchByPlanServiceOptionsByPlan_Last(long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByPlanServiceOptionsByPlan_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public static PlanServiceOptions[] findByPlanServiceOptionsByPlan_PrevAndNext(long planServiceOptionIndex, long planIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByPlanServiceOptionsByPlan_PrevAndNext(planServiceOptionIndex, planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan service optionses where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public static void removeByPlanServiceOptionsByPlan(long planIndex, long companyId)
    {
        getPersistence().removeByPlanServiceOptionsByPlan(planIndex, companyId);
    }


    /**
     * Returns the number of plan service optionses where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public static int countByPlanServiceOptionsByPlan(long planIndex, long companyId)
    {
        return getPersistence().countByPlanServiceOptionsByPlan(planIndex, companyId);
    }


    /**
     * Returns all the plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    public static List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId);
    }


    /**
     * Returns a range of all the plan service optionses where serviceOptionIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan service optionses where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan service optionses where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOption(serviceOptionIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan service options in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public static PlanServiceOptions findByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByServiceOption_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first plan service options in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public static PlanServiceOptions fetchByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByServiceOption_First(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan service options in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public static PlanServiceOptions findByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByServiceOption_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan service options in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public static PlanServiceOptions fetchByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByServiceOption_Last(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public static PlanServiceOptions[] findByServiceOption_PrevAndNext(long planServiceOptionIndex, long serviceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByServiceOption_PrevAndNext(planServiceOptionIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public static void removeByServiceOption(long serviceOptionIndex, long companyId)
    {
        getPersistence().removeByServiceOption(serviceOptionIndex, companyId);
    }


    /**
     * Returns the number of plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public static int countByServiceOption(long serviceOptionIndex, long companyId)
    {
        return getPersistence().countByServiceOption(serviceOptionIndex, companyId);
    }


    /**
     * Returns all the plan service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    public static List<PlanServiceOptions> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    public static List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public static PlanServiceOptions findByCompanyId_First(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public static PlanServiceOptions fetchByCompanyId_First(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public static PlanServiceOptions findByCompanyId_Last(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public static PlanServiceOptions fetchByCompanyId_Last(long companyId, OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public static PlanServiceOptions[] findByCompanyId_PrevAndNext(long planServiceOptionIndex, long companyId,
            OrderByComparator<PlanServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(planServiceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan service optionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of plan service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the plan service options in the entity cache if it is enabled.
     *
     * @param planServiceOptions the plan service options
     */
    public static void cacheResult(PlanServiceOptions planServiceOptions)
    {
        getPersistence().cacheResult(planServiceOptions);
    }


    /**
     * Caches the plan service optionses in the entity cache if it is enabled.
     *
     * @param planServiceOptionses the plan service optionses
     */
    public static void cacheResult(List<PlanServiceOptions> planServiceOptionses)
    {
        getPersistence().cacheResult(planServiceOptionses);
    }


    /**
     * Creates a new plan service options with the primary key. Does not add the plan
     * service options to the database.
     *
     * @param planServiceOptionIndex the primary key for the new plan service options
     * @return the new plan service options
     */
    public static PlanServiceOptions create(long planServiceOptionIndex)
    {
        return getPersistence().create(planServiceOptionIndex);
    }


    /**
     * Removes the plan service options with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options that was removed
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public static PlanServiceOptions remove(long planServiceOptionIndex) throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().remove(planServiceOptionIndex);
    }


    public static PlanServiceOptions updateImpl(PlanServiceOptions planServiceOptions)
    {
        return getPersistence().updateImpl(planServiceOptions);
    }


    /**
     * Returns the plan service options with the primary key or throws a
     * <code>NoSuchPlanServiceOptionsException</code> if it could not be found.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public static PlanServiceOptions findByPrimaryKey(long planServiceOptionIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException
    {
        return getPersistence().findByPrimaryKey(planServiceOptionIndex);
    }


    /**
     * Returns the plan service options with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options, or <code>null</code> if a plan service options
     *         with the primary key could not be found
     */
    public static PlanServiceOptions fetchByPrimaryKey(long planServiceOptionIndex)
    {
        return getPersistence().fetchByPrimaryKey(planServiceOptionIndex);
    }


    /**
     * Returns all the plan service optionses.
     *
     * @return the plan service optionses
     */
    public static List<PlanServiceOptions> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of plan service optionses
     */
    public static List<PlanServiceOptions> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan service optionses
     */
    public static List<PlanServiceOptions> findAll(int start, int end, OrderByComparator<PlanServiceOptions> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan service optionses
     */
    public static List<PlanServiceOptions> findAll(int start, int end, OrderByComparator<PlanServiceOptions> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the plan service optionses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of plan service optionses.
     *
     * @return the number of plan service optionses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PlanServiceOptionsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PlanServiceOptionsPersistence, PlanServiceOptionsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PlanServiceOptionsPersistence.class);
        ServiceTracker<PlanServiceOptionsPersistence, PlanServiceOptionsPersistence> serviceTracker = new ServiceTracker<PlanServiceOptionsPersistence, PlanServiceOptionsPersistence>(
                bundle.getBundleContext(), PlanServiceOptionsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}