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

import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the switch product config eop service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SwitchProductConfigEOPPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPPersistence
 * @generated
 */
public class SwitchProductConfigEOPUtil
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
    public static void clearCache(SwitchProductConfigEOP switchProductConfigEOP)
    {
        getPersistence().clearCache(switchProductConfigEOP);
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
    public static Map<Serializable, SwitchProductConfigEOP> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SwitchProductConfigEOP> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SwitchProductConfigEOP> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SwitchProductConfigEOP> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SwitchProductConfigEOP update(SwitchProductConfigEOP switchProductConfigEOP)
    {
        return getPersistence().update(switchProductConfigEOP);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SwitchProductConfigEOP update(SwitchProductConfigEOP switchProductConfigEOP, ServiceContext serviceContext)
    {
        return getPersistence().update(switchProductConfigEOP, serviceContext);
    }


    /**
     * Returns all the switch product config eops where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId)
    {
        return getPersistence().findByUserIndex(userIndex, companyId);
    }


    /**
     * Returns a range of all the switch product config eops where userIndex = &#63; and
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end)
    {
        return getPersistence().findByUserIndex(userIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().findByUserIndex(userIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserIndex(userIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByUserIndex_First(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByUserIndex_First(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByUserIndex_First(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByUserIndex_First(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByUserIndex_Last(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByUserIndex_Last(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByUserIndex_Last(long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByUserIndex_Last(userIndex, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where userIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public static SwitchProductConfigEOP[] findByUserIndex_PrevAndNext(long planChangeRequestIndex, long userIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByUserIndex_PrevAndNext(planChangeRequestIndex, userIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eops where userIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    public static void removeByUserIndex(long userIndex, long companyId)
    {
        getPersistence().removeByUserIndex(userIndex, companyId);
    }


    /**
     * Returns the number of switch product config eops where userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public static int countByUserIndex(long userIndex, long companyId)
    {
        return getPersistence().countByUserIndex(userIndex, companyId);
    }


    /**
     * Returns all the switch product config eops where effectiveDate = &#63; and
     * companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId)
    {
        return getPersistence().findByEffectiveDate(effectiveDate, companyId);
    }


    /**
     * Returns a range of all the switch product config eops where effectiveDate = &#63;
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end)
    {
        return getPersistence().findByEffectiveDate(effectiveDate, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eops where effectiveDate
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().findByEffectiveDate(effectiveDate, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eops where effectiveDate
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEffectiveDate(effectiveDate, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop in the ordered set where effectiveDate
     * = &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByEffectiveDate_First(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByEffectiveDate_First(effectiveDate, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop in the ordered set where effectiveDate
     * = &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByEffectiveDate_First(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByEffectiveDate_First(effectiveDate, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where effectiveDate =
     * &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByEffectiveDate_Last(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByEffectiveDate_Last(effectiveDate, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where effectiveDate =
     * &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByEffectiveDate_Last(Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByEffectiveDate_Last(effectiveDate, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where effectiveDate = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public static SwitchProductConfigEOP[] findByEffectiveDate_PrevAndNext(long planChangeRequestIndex, Date effectiveDate, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByEffectiveDate_PrevAndNext(planChangeRequestIndex, effectiveDate, companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eops where effectiveDate = &#63; and
     * companyId = &#63; from the database.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     */
    public static void removeByEffectiveDate(Date effectiveDate, long companyId)
    {
        getPersistence().removeByEffectiveDate(effectiveDate, companyId);
    }


    /**
     * Returns the number of switch product config eops where effectiveDate = &#63; and
     * companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public static int countByEffectiveDate(Date effectiveDate, long companyId)
    {
        return getPersistence().countByEffectiveDate(effectiveDate, companyId);
    }


    /**
     * Returns all the switch product config eops where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns a range of all the switch product config eops where planIndex = &#63; and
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eops where planIndex =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eops where planIndex =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByPlanIndex_First(long planIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByPlanIndex_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByPlanIndex_First(long planIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByPlanIndex_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByPlanIndex_Last(long planIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByPlanIndex_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByPlanIndex_Last(long planIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByPlanIndex_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public static SwitchProductConfigEOP[] findByPlanIndex_PrevAndNext(long planChangeRequestIndex, long planIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByPlanIndex_PrevAndNext(planChangeRequestIndex, planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eops where planIndex = &#63; and companyId =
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
     * Returns the number of switch product config eops where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public static int countByPlanIndex(long planIndex, long companyId)
    {
        return getPersistence().countByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId)
    {
        return getPersistence().findByUserIndexAndOperationType(userIndex, operationType, companyId);
    }


    /**
     * Returns a range of all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start,
            int end)
    {
        return getPersistence().findByUserIndexAndOperationType(userIndex, operationType, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start,
            int end, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().findByUserIndexAndOperationType(userIndex, operationType, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start,
            int end, OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserIndexAndOperationType(userIndex, operationType, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByUserIndexAndOperationType_First(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByUserIndexAndOperationType_First(userIndex, operationType, companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByUserIndexAndOperationType_First(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndOperationType_First(userIndex, operationType, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByUserIndexAndOperationType_Last(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByUserIndexAndOperationType_Last(userIndex, operationType, companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByUserIndexAndOperationType_Last(long userIndex, String operationType, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndOperationType_Last(userIndex, operationType, companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where userIndex = &#63; and operationType = &#63; and
     * companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public static SwitchProductConfigEOP[] findByUserIndexAndOperationType_PrevAndNext(long planChangeRequestIndex, long userIndex,
            String operationType, long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByUserIndexAndOperationType_PrevAndNext(planChangeRequestIndex, userIndex, operationType, companyId,
                orderByComparator);
    }


    /**
     * Removes all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     */
    public static void removeByUserIndexAndOperationType(long userIndex, String operationType, long companyId)
    {
        getPersistence().removeByUserIndexAndOperationType(userIndex, operationType, companyId);
    }


    /**
     * Returns the number of switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public static int countByUserIndexAndOperationType(long userIndex, String operationType, long companyId)
    {
        return getPersistence().countByUserIndexAndOperationType(userIndex, operationType, companyId);
    }


    /**
     * Returns all the switch product config eops where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the switch product config eops where companyId = &#63;.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eops where companyId =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eops where companyId =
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public static List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByCompanyId_First(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByCompanyId_First(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public static SwitchProductConfigEOP findByCompanyId_Last(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public static SwitchProductConfigEOP fetchByCompanyId_Last(long companyId, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public static SwitchProductConfigEOP[] findByCompanyId_PrevAndNext(long planChangeRequestIndex, long companyId,
            OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByCompanyId_PrevAndNext(planChangeRequestIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the switch product config eops where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of switch product config eops where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the switch product config eop in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOP the switch product config eop
     */
    public static void cacheResult(SwitchProductConfigEOP switchProductConfigEOP)
    {
        getPersistence().cacheResult(switchProductConfigEOP);
    }


    /**
     * Caches the switch product config eops in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOPs the switch product config eops
     */
    public static void cacheResult(List<SwitchProductConfigEOP> switchProductConfigEOPs)
    {
        getPersistence().cacheResult(switchProductConfigEOPs);
    }


    /**
     * Creates a new switch product config eop with the primary key. Does not add the
     * switch product config eop to the database.
     *
     * @param planChangeRequestIndex the primary key for the new switch product config eop
     * @return the new switch product config eop
     */
    public static SwitchProductConfigEOP create(long planChangeRequestIndex)
    {
        return getPersistence().create(planChangeRequestIndex);
    }


    /**
     * Removes the switch product config eop with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop that was removed
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public static SwitchProductConfigEOP remove(long planChangeRequestIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().remove(planChangeRequestIndex);
    }


    public static SwitchProductConfigEOP updateImpl(SwitchProductConfigEOP switchProductConfigEOP)
    {
        return getPersistence().updateImpl(switchProductConfigEOP);
    }


    /**
     * Returns the switch product config eop with the primary key or throws a
     * <code>NoSuchSwitchProductConfigEOPException</code> if it could not be found.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public static SwitchProductConfigEOP findByPrimaryKey(long planChangeRequestIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException
    {
        return getPersistence().findByPrimaryKey(planChangeRequestIndex);
    }


    /**
     * Returns the switch product config eop with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop, or <code>null</code> if a switch product
     *         config eop with the primary key could not be found
     */
    public static SwitchProductConfigEOP fetchByPrimaryKey(long planChangeRequestIndex)
    {
        return getPersistence().fetchByPrimaryKey(planChangeRequestIndex);
    }


    /**
     * Returns all the switch product config eops.
     *
     * @return the switch product config eops
     */
    public static List<SwitchProductConfigEOP> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the switch product config eops.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of switch product config eops
     */
    public static List<SwitchProductConfigEOP> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the switch product config eops.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of switch product config eops
     */
    public static List<SwitchProductConfigEOP> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOP> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the switch product config eops.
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
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of switch product config eops
     */
    public static List<SwitchProductConfigEOP> findAll(int start, int end, OrderByComparator<SwitchProductConfigEOP> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the switch product config eops from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of switch product config eops.
     *
     * @return the number of switch product config eops
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SwitchProductConfigEOPPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SwitchProductConfigEOPPersistence, SwitchProductConfigEOPPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SwitchProductConfigEOPPersistence.class);
        ServiceTracker<SwitchProductConfigEOPPersistence, SwitchProductConfigEOPPersistence> serviceTracker = new ServiceTracker<SwitchProductConfigEOPPersistence, SwitchProductConfigEOPPersistence>(
                bundle.getBundleContext(), SwitchProductConfigEOPPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}