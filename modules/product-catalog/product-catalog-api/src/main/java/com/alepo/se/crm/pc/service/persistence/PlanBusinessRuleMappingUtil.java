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

import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;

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
 * The persistence utility for the plan business rule mapping service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PlanBusinessRuleMappingPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanBusinessRuleMappingPersistence
 * @generated
 */
public class PlanBusinessRuleMappingUtil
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
    public static void clearCache(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        getPersistence().clearCache(planBusinessRuleMapping);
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
    public static Map<Serializable, PlanBusinessRuleMapping> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PlanBusinessRuleMapping> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PlanBusinessRuleMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PlanBusinessRuleMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PlanBusinessRuleMapping update(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return getPersistence().update(planBusinessRuleMapping);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PlanBusinessRuleMapping update(PlanBusinessRuleMapping planBusinessRuleMapping, ServiceContext serviceContext)
    {
        return getPersistence().update(planBusinessRuleMapping, serviceContext);
    }


    /**
     * Returns all the plan business rule mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns a range of all the plan business rule mappings where planIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where planIndex =
     * &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where planIndex =
     * &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public static PlanBusinessRuleMapping findByPlanIndex_First(long planIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByPlanIndex_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public static PlanBusinessRuleMapping fetchByPlanIndex_First(long planIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().fetchByPlanIndex_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public static PlanBusinessRuleMapping findByPlanIndex_Last(long planIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByPlanIndex_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public static PlanBusinessRuleMapping fetchByPlanIndex_Last(long planIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().fetchByPlanIndex_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public static PlanBusinessRuleMapping[] findByPlanIndex_PrevAndNext(long planRuleMappingIndex, long planIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByPlanIndex_PrevAndNext(planRuleMappingIndex, planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan business rule mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public static void removeByPlanIndex(long planIndex, long companyId)
    {
        getPersistence().removeByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns the number of plan business rule mappings where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    public static int countByPlanIndex(long planIndex, long companyId)
    {
        return getPersistence().countByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns all the plan business rule mappings where businessRuleIndex = &#63; and
     * companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId)
    {
        return getPersistence().findByBusinessRuleIndex(businessRuleIndex, companyId);
    }


    /**
     * Returns a range of all the plan business rule mappings where businessRuleIndex =
     * &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end)
    {
        return getPersistence().findByBusinessRuleIndex(businessRuleIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where
     * businessRuleIndex = &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().findByBusinessRuleIndex(businessRuleIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where
     * businessRuleIndex = &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByBusinessRuleIndex(businessRuleIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public static PlanBusinessRuleMapping findByBusinessRuleIndex_First(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByBusinessRuleIndex_First(businessRuleIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public static PlanBusinessRuleMapping fetchByBusinessRuleIndex_First(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().fetchByBusinessRuleIndex_First(businessRuleIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public static PlanBusinessRuleMapping findByBusinessRuleIndex_Last(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByBusinessRuleIndex_Last(businessRuleIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public static PlanBusinessRuleMapping fetchByBusinessRuleIndex_Last(long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().fetchByBusinessRuleIndex_Last(businessRuleIndex, companyId, orderByComparator);
    }


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where businessRuleIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public static PlanBusinessRuleMapping[] findByBusinessRuleIndex_PrevAndNext(long planRuleMappingIndex, long businessRuleIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByBusinessRuleIndex_PrevAndNext(planRuleMappingIndex, businessRuleIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan business rule mappings where businessRuleIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     */
    public static void removeByBusinessRuleIndex(long businessRuleIndex, long companyId)
    {
        getPersistence().removeByBusinessRuleIndex(businessRuleIndex, companyId);
    }


    /**
     * Returns the number of plan business rule mappings where businessRuleIndex = &#63;
     * and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    public static int countByBusinessRuleIndex(long businessRuleIndex, long companyId)
    {
        return getPersistence().countByBusinessRuleIndex(businessRuleIndex, companyId);
    }


    /**
     * Returns all the plan business rule mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the plan business rule mappings where companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where companyId =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings where companyId =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public static PlanBusinessRuleMapping findByCompanyId_First(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public static PlanBusinessRuleMapping fetchByCompanyId_First(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public static PlanBusinessRuleMapping findByCompanyId_Last(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public static PlanBusinessRuleMapping fetchByCompanyId_Last(long companyId, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where companyId = &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public static PlanBusinessRuleMapping[] findByCompanyId_PrevAndNext(long planRuleMappingIndex, long companyId,
            OrderByComparator<PlanBusinessRuleMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByCompanyId_PrevAndNext(planRuleMappingIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan business rule mappings where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of plan business rule mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the plan business rule mapping in the entity cache if it is enabled.
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     */
    public static void cacheResult(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        getPersistence().cacheResult(planBusinessRuleMapping);
    }


    /**
     * Caches the plan business rule mappings in the entity cache if it is enabled.
     *
     * @param planBusinessRuleMappings the plan business rule mappings
     */
    public static void cacheResult(List<PlanBusinessRuleMapping> planBusinessRuleMappings)
    {
        getPersistence().cacheResult(planBusinessRuleMappings);
    }


    /**
     * Creates a new plan business rule mapping with the primary key. Does not add the
     * plan business rule mapping to the database.
     *
     * @param planRuleMappingIndex the primary key for the new plan business rule mapping
     * @return the new plan business rule mapping
     */
    public static PlanBusinessRuleMapping create(long planRuleMappingIndex)
    {
        return getPersistence().create(planRuleMappingIndex);
    }


    /**
     * Removes the plan business rule mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping that was removed
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public static PlanBusinessRuleMapping remove(long planRuleMappingIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().remove(planRuleMappingIndex);
    }


    public static PlanBusinessRuleMapping updateImpl(PlanBusinessRuleMapping planBusinessRuleMapping)
    {
        return getPersistence().updateImpl(planBusinessRuleMapping);
    }


    /**
     * Returns the plan business rule mapping with the primary key or throws a
     * <code>NoSuchPlanBusinessRuleMappingException</code> if it could not be found.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public static PlanBusinessRuleMapping findByPrimaryKey(long planRuleMappingIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException
    {
        return getPersistence().findByPrimaryKey(planRuleMappingIndex);
    }


    /**
     * Returns the plan business rule mapping with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping, or <code>null</code> if a plan business
     *         rule mapping with the primary key could not be found
     */
    public static PlanBusinessRuleMapping fetchByPrimaryKey(long planRuleMappingIndex)
    {
        return getPersistence().fetchByPrimaryKey(planRuleMappingIndex);
    }


    /**
     * Returns all the plan business rule mappings.
     *
     * @return the plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findAll(int start, int end, OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan business rule mappings
     */
    public static List<PlanBusinessRuleMapping> findAll(int start, int end, OrderByComparator<PlanBusinessRuleMapping> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the plan business rule mappings from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of plan business rule mappings.
     *
     * @return the number of plan business rule mappings
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PlanBusinessRuleMappingPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PlanBusinessRuleMappingPersistence, PlanBusinessRuleMappingPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PlanBusinessRuleMappingPersistence.class);
        ServiceTracker<PlanBusinessRuleMappingPersistence, PlanBusinessRuleMappingPersistence> serviceTracker = new ServiceTracker<PlanBusinessRuleMappingPersistence, PlanBusinessRuleMappingPersistence>(
                bundle.getBundleContext(), PlanBusinessRuleMappingPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}