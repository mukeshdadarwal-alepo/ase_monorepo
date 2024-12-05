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

import com.alepo.se.crm.pc.model.PlanContractMapping;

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
 * The persistence utility for the plan contract mapping service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PlanContractMappingPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanContractMappingPersistence
 * @generated
 */
public class PlanContractMappingUtil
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
    public static void clearCache(PlanContractMapping planContractMapping)
    {
        getPersistence().clearCache(planContractMapping);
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
    public static Map<Serializable, PlanContractMapping> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PlanContractMapping> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PlanContractMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PlanContractMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PlanContractMapping update(PlanContractMapping planContractMapping)
    {
        return getPersistence().update(planContractMapping);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PlanContractMapping update(PlanContractMapping planContractMapping, ServiceContext serviceContext)
    {
        return getPersistence().update(planContractMapping, serviceContext);
    }


    /**
     * Returns all the plan contract mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan contract mappings
     */
    public static List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId)
    {
        return getPersistence().findByPlanContracts(planIndex, companyId);
    }


    /**
     * Returns a range of all the plan contract mappings where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of matching plan contract mappings
     */
    public static List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPlanContracts(planIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan contract mappings
     */
    public static List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().findByPlanContracts(planIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan contract mappings
     */
    public static List<PlanContractMapping> findByPlanContracts(long planIndex, long companyId, int start, int end,
            OrderByComparator<PlanContractMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPlanContracts(planIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public static PlanContractMapping findByPlanContracts_First(long planIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().findByPlanContracts_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping, or <code>null</code> if a
     *         matching plan contract mapping could not be found
     */
    public static PlanContractMapping fetchByPlanContracts_First(long planIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().fetchByPlanContracts_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public static PlanContractMapping findByPlanContracts_Last(long planIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().findByPlanContracts_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last plan contract mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping, or <code>null</code> if a matching
     *         plan contract mapping could not be found
     */
    public static PlanContractMapping fetchByPlanContracts_Last(long planIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().fetchByPlanContracts_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the plan contract mappings before and after the current plan contract
     * mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planContractMappingIndex the primary key of the current plan contract
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public static PlanContractMapping[] findByPlanContracts_PrevAndNext(long planContractMappingIndex, long planIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().findByPlanContracts_PrevAndNext(planContractMappingIndex, planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan contract mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public static void removeByPlanContracts(long planIndex, long companyId)
    {
        getPersistence().removeByPlanContracts(planIndex, companyId);
    }


    /**
     * Returns the number of plan contract mappings where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan contract mappings
     */
    public static int countByPlanContracts(long planIndex, long companyId)
    {
        return getPersistence().countByPlanContracts(planIndex, companyId);
    }


    /**
     * Returns all the plan contract mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan contract mappings
     */
    public static List<PlanContractMapping> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of matching plan contract mappings
     */
    public static List<PlanContractMapping> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan contract mappings
     */
    public static List<PlanContractMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan contract mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan contract mappings
     */
    public static List<PlanContractMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PlanContractMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public static PlanContractMapping findByCompanyId_First(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan contract mapping, or <code>null</code> if a
     *         matching plan contract mapping could not be found
     */
    public static PlanContractMapping fetchByCompanyId_First(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping
     * @throws NoSuchPlanContractMappingException if a matching plan contract mapping
     *             could not be found
     */
    public static PlanContractMapping findByCompanyId_Last(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last plan contract mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan contract mapping, or <code>null</code> if a matching
     *         plan contract mapping could not be found
     */
    public static PlanContractMapping fetchByCompanyId_Last(long companyId, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the plan contract mappings before and after the current plan contract
     * mapping in the ordered set where companyId = &#63;.
     *
     * @param planContractMappingIndex the primary key of the current plan contract
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public static PlanContractMapping[] findByCompanyId_PrevAndNext(long planContractMappingIndex, long companyId,
            OrderByComparator<PlanContractMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().findByCompanyId_PrevAndNext(planContractMappingIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the plan contract mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of plan contract mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan contract mappings
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the plan contract mapping in the entity cache if it is enabled.
     *
     * @param planContractMapping the plan contract mapping
     */
    public static void cacheResult(PlanContractMapping planContractMapping)
    {
        getPersistence().cacheResult(planContractMapping);
    }


    /**
     * Caches the plan contract mappings in the entity cache if it is enabled.
     *
     * @param planContractMappings the plan contract mappings
     */
    public static void cacheResult(List<PlanContractMapping> planContractMappings)
    {
        getPersistence().cacheResult(planContractMappings);
    }


    /**
     * Creates a new plan contract mapping with the primary key. Does not add the plan
     * contract mapping to the database.
     *
     * @param planContractMappingIndex the primary key for the new plan contract mapping
     * @return the new plan contract mapping
     */
    public static PlanContractMapping create(long planContractMappingIndex)
    {
        return getPersistence().create(planContractMappingIndex);
    }


    /**
     * Removes the plan contract mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping that was removed
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public static PlanContractMapping remove(long planContractMappingIndex) throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().remove(planContractMappingIndex);
    }


    public static PlanContractMapping updateImpl(PlanContractMapping planContractMapping)
    {
        return getPersistence().updateImpl(planContractMapping);
    }


    /**
     * Returns the plan contract mapping with the primary key or throws a
     * <code>NoSuchPlanContractMappingException</code> if it could not be found.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping
     * @throws NoSuchPlanContractMappingException if a plan contract mapping with the
     *             primary key could not be found
     */
    public static PlanContractMapping findByPrimaryKey(long planContractMappingIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPlanContractMappingException
    {
        return getPersistence().findByPrimaryKey(planContractMappingIndex);
    }


    /**
     * Returns the plan contract mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param planContractMappingIndex the primary key of the plan contract mapping
     * @return the plan contract mapping, or <code>null</code> if a plan contract mapping
     *         with the primary key could not be found
     */
    public static PlanContractMapping fetchByPrimaryKey(long planContractMappingIndex)
    {
        return getPersistence().fetchByPrimaryKey(planContractMappingIndex);
    }


    /**
     * Returns all the plan contract mappings.
     *
     * @return the plan contract mappings
     */
    public static List<PlanContractMapping> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @return the range of plan contract mappings
     */
    public static List<PlanContractMapping> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan contract mappings
     */
    public static List<PlanContractMapping> findAll(int start, int end, OrderByComparator<PlanContractMapping> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the plan contract mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanContractMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan contract mappings
     * @param end the upper bound of the range of plan contract mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan contract mappings
     */
    public static List<PlanContractMapping> findAll(int start, int end, OrderByComparator<PlanContractMapping> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the plan contract mappings from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of plan contract mappings.
     *
     * @return the number of plan contract mappings
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PlanContractMappingPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PlanContractMappingPersistence, PlanContractMappingPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PlanContractMappingPersistence.class);
        ServiceTracker<PlanContractMappingPersistence, PlanContractMappingPersistence> serviceTracker = new ServiceTracker<PlanContractMappingPersistence, PlanContractMappingPersistence>(
                bundle.getBundleContext(), PlanContractMappingPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}