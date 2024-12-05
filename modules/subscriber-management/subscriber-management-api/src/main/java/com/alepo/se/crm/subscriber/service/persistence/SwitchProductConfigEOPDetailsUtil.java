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

import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;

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
 * The persistence utility for the switch product config eop details service. This utility
 * wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SwitchProductConfigEOPDetailsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetailsPersistence
 * @generated
 */
public class SwitchProductConfigEOPDetailsUtil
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
    public static void clearCache(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        getPersistence().clearCache(switchProductConfigEOPDetails);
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
    public static Map<Serializable, SwitchProductConfigEOPDetails> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SwitchProductConfigEOPDetails> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SwitchProductConfigEOPDetails> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SwitchProductConfigEOPDetails> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SwitchProductConfigEOPDetails update(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return getPersistence().update(switchProductConfigEOPDetails);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SwitchProductConfigEOPDetails update(SwitchProductConfigEOPDetails switchProductConfigEOPDetails, ServiceContext serviceContext)
    {
        return getPersistence().update(switchProductConfigEOPDetails, serviceContext);
    }


    /**
     * Returns all the switch product config eop detailses where planChangeRequestIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId)
    {
        return getPersistence().findByPlanChangeRequest(planChangeRequestIndex, companyId);
    }


    /**
     * Returns a range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPlanChangeRequest(planChangeRequestIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findByPlanChangeRequest(planChangeRequestIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPlanChangeRequest(planChangeRequestIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByPlanChangeRequest_First(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByPlanChangeRequest_First(planChangeRequestIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByPlanChangeRequest_First(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByPlanChangeRequest_First(planChangeRequestIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByPlanChangeRequest_Last(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByPlanChangeRequest_Last(planChangeRequestIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByPlanChangeRequest_Last(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByPlanChangeRequest_Last(planChangeRequestIndex, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where planChangeRequestIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails[] findByPlanChangeRequest_PrevAndNext(long planChangeDetailsIndex, long planChangeRequestIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByPlanChangeRequest_PrevAndNext(planChangeDetailsIndex, planChangeRequestIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eop detailses where planChangeRequestIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     */
    public static void removeByPlanChangeRequest(long planChangeRequestIndex, long companyId)
    {
        getPersistence().removeByPlanChangeRequest(planChangeRequestIndex, companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countByPlanChangeRequest(long planChangeRequestIndex, long companyId)
    {
        return getPersistence().countByPlanChangeRequest(planChangeRequestIndex, companyId);
    }


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId)
    {
        return getPersistence().fetchByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex, companyId,
                useFinderCache);
    }


    /**
     * Removes the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the switch product config eop details that was removed
     */
    public static SwitchProductConfigEOPDetails removeByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().removeByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63; and serviceTransactionIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex, long serviceTransactionIndex,
            long companyId)
    {
        return getPersistence().countByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByServiceTransactionIndex(serviceTransactionIndex, companyId);
    }


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
    {
        return getPersistence().fetchByServiceTransactionIndex(serviceTransactionIndex, companyId);
    }


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByServiceTransactionIndex(serviceTransactionIndex, companyId, useFinderCache);
    }


    /**
     * Removes the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the switch product config eop details that was removed
     */
    public static SwitchProductConfigEOPDetails removeByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().removeByServiceTransactionIndex(serviceTransactionIndex, companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
    {
        return getPersistence().countByServiceTransactionIndex(serviceTransactionIndex, companyId);
    }


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId)
    {
        return getPersistence().findByUserIndex(userIndex, companyId);
    }


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end)
    {
        return getPersistence().findByUserIndex(userIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findByUserIndex(userIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserIndex(userIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByUserIndex_First(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndex_First(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByUserIndex_First(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByUserIndex_First(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByUserIndex_Last(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndex_Last(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByUserIndex_Last(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByUserIndex_Last(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails[] findByUserIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndex_PrevAndNext(planChangeDetailsIndex, userIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    public static void removeByUserIndex(long userIndex, long companyId)
    {
        getPersistence().removeByUserIndex(userIndex, companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countByUserIndex(long userIndex, long companyId)
    {
        return getPersistence().countByUserIndex(userIndex, companyId);
    }


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId)
    {
        return getPersistence().findByUserIndexAndCommandState(userIndex, commandState, companyId);
    }


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start,
            int end)
    {
        return getPersistence().findByUserIndexAndCommandState(userIndex, commandState, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start,
            int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findByUserIndexAndCommandState(userIndex, commandState, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start,
            int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserIndexAndCommandState(userIndex, commandState, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByUserIndexAndCommandState_First(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndexAndCommandState_First(userIndex, commandState, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_First(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndCommandState_First(userIndex, commandState, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByUserIndexAndCommandState_Last(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndexAndCommandState_Last(userIndex, commandState, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_Last(long userIndex, int commandState, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndCommandState_Last(userIndex, commandState, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails[] findByUserIndexAndCommandState_PrevAndNext(long planChangeDetailsIndex, long userIndex,
            int commandState, long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndexAndCommandState_PrevAndNext(planChangeDetailsIndex, userIndex, commandState, companyId,
                orderByComparator);
    }


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     */
    public static void removeByUserIndexAndCommandState(long userIndex, int commandState, long companyId)
    {
        getPersistence().removeByUserIndexAndCommandState(userIndex, commandState, companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countByUserIndexAndCommandState(long userIndex, int commandState, long companyId)
    {
        return getPersistence().countByUserIndexAndCommandState(userIndex, commandState, companyId);
    }


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId)
    {
        return getPersistence().findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId, int start, int end)
    {
        return getPersistence().findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId, int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId, int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndexAndServiceTransactionIndex_First(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndServiceTransactionIndex_First(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndexAndServiceTransactionIndex_Last(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndServiceTransactionIndex_Last(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails[] findByUserIndexAndServiceTransactionIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex,
            long serviceTransactionIndex, long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByUserIndexAndServiceTransactionIndex_PrevAndNext(planChangeDetailsIndex, userIndex, serviceTransactionIndex,
                companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    public static void removeByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        getPersistence().removeByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        return getPersistence().countByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId);
    }


    /**
     * Returns a range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId, int start, int end)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId, int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId, int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState_First(subscriptionIdentifierIndex, state, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndState_First(subscriptionIdentifierIndex, state, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState_Last(subscriptionIdentifierIndex, state, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state,
            long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndState_Last(subscriptionIdentifierIndex, state, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where subscriptionIdentifierIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails[] findBySubscriptionIdentifierIndexAndState_PrevAndNext(long planChangeDetailsIndex,
            long subscriptionIdentifierIndex, int state, long companyId, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndState_PrevAndNext(planChangeDetailsIndex, subscriptionIdentifierIndex, state,
                companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63; from
     * the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     */
    public static void removeBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        getPersistence().removeBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        return getPersistence().countBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId);
    }


    /**
     * Returns all the switch product config eop detailses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the switch product config eop detailses where companyId =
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses where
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByCompanyId_First(long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByCompanyId_First(long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails findByCompanyId_Last(long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByCompanyId_Last(long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails[] findByCompanyId_PrevAndNext(long planChangeDetailsIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(planChangeDetailsIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eop detailses where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of switch product config eop detailses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the switch product config eop details in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOPDetails the switch product config eop details
     */
    public static void cacheResult(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        getPersistence().cacheResult(switchProductConfigEOPDetails);
    }


    /**
     * Caches the switch product config eop detailses in the entity cache if it is
     * enabled.
     *
     * @param switchProductConfigEOPDetailses the switch product config eop detailses
     */
    public static void cacheResult(List<SwitchProductConfigEOPDetails> switchProductConfigEOPDetailses)
    {
        getPersistence().cacheResult(switchProductConfigEOPDetailses);
    }


    /**
     * Creates a new switch product config eop details with the primary key. Does not add
     * the switch product config eop details to the database.
     *
     * @param planChangeDetailsIndex the primary key for the new switch product config eop
     *            details
     * @return the new switch product config eop details
     */
    public static SwitchProductConfigEOPDetails create(long planChangeDetailsIndex)
    {
        return getPersistence().create(planChangeDetailsIndex);
    }


    /**
     * Removes the switch product config eop details with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details that was removed
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails remove(long planChangeDetailsIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().remove(planChangeDetailsIndex);
    }


    public static SwitchProductConfigEOPDetails updateImpl(SwitchProductConfigEOPDetails switchProductConfigEOPDetails)
    {
        return getPersistence().updateImpl(switchProductConfigEOPDetails);
    }


    /**
     * Returns the switch product config eop details with the primary key or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails findByPrimaryKey(long planChangeDetailsIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException
    {
        return getPersistence().findByPrimaryKey(planChangeDetailsIndex);
    }


    /**
     * Returns the switch product config eop details with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details, or <code>null</code> if a switch
     *         product config eop details with the primary key could not be found
     */
    public static SwitchProductConfigEOPDetails fetchByPrimaryKey(long planChangeDetailsIndex)
    {
        return getPersistence().fetchByPrimaryKey(planChangeDetailsIndex);
    }


    /**
     * Returns all the switch product config eop detailses.
     *
     * @return the switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of switch product config eop detailses
     */
    public static List<SwitchProductConfigEOPDetails> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the switch product config eop detailses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of switch product config eop detailses.
     *
     * @return the number of switch product config eop detailses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SwitchProductConfigEOPDetailsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SwitchProductConfigEOPDetailsPersistence, SwitchProductConfigEOPDetailsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SwitchProductConfigEOPDetailsPersistence.class);
        ServiceTracker<SwitchProductConfigEOPDetailsPersistence, SwitchProductConfigEOPDetailsPersistence> serviceTracker = new ServiceTracker<SwitchProductConfigEOPDetailsPersistence, SwitchProductConfigEOPDetailsPersistence>(
                bundle.getBundleContext(), SwitchProductConfigEOPDetailsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}