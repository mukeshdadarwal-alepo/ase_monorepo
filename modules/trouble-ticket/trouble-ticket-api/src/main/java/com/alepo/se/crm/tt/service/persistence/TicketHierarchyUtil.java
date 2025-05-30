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
package com.alepo.se.crm.tt.service.persistence;

import com.alepo.se.crm.tt.model.TicketHierarchy;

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
 * The persistence utility for the ticket hierarchy service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TicketHierarchyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TicketHierarchyPersistence
 * @generated
 */
public class TicketHierarchyUtil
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
    public static void clearCache(TicketHierarchy ticketHierarchy)
    {
        getPersistence().clearCache(ticketHierarchy);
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
    public static Map<Serializable, TicketHierarchy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TicketHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TicketHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TicketHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TicketHierarchy update(TicketHierarchy ticketHierarchy)
    {
        return getPersistence().update(ticketHierarchy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TicketHierarchy update(TicketHierarchy ticketHierarchy, ServiceContext serviceContext)
    {
        return getPersistence().update(ticketHierarchy, serviceContext);
    }


    /**
     * Returns all the ticket hierarchies where parentTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId)
    {
        return getPersistence().findByParentTicketIndex(parentTicketIndex, companyId);
    }


    /**
     * Returns a range of all the ticket hierarchies where parentTicketIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end)
    {
        return getPersistence().findByParentTicketIndex(parentTicketIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where parentTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().findByParentTicketIndex(parentTicketIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where parentTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByParentTicketIndex(parentTicketIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public static TicketHierarchy findByParentTicketIndex_First(long parentTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByParentTicketIndex_First(parentTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public static TicketHierarchy fetchByParentTicketIndex_First(long parentTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentTicketIndex_First(parentTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public static TicketHierarchy findByParentTicketIndex_Last(long parentTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByParentTicketIndex_Last(parentTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public static TicketHierarchy fetchByParentTicketIndex_Last(long parentTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentTicketIndex_Last(parentTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where parentTicketIndex = &#63; and companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public static TicketHierarchy[] findByParentTicketIndex_PrevAndNext(long ticketIndex, long parentTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByParentTicketIndex_PrevAndNext(ticketIndex, parentTicketIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the ticket hierarchies where parentTicketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     */
    public static void removeByParentTicketIndex(long parentTicketIndex, long companyId)
    {
        getPersistence().removeByParentTicketIndex(parentTicketIndex, companyId);
    }


    /**
     * Returns the number of ticket hierarchies where parentTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    public static int countByParentTicketIndex(long parentTicketIndex, long companyId)
    {
        return getPersistence().countByParentTicketIndex(parentTicketIndex, companyId);
    }


    /**
     * Returns all the ticket hierarchies where rootTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId)
    {
        return getPersistence().findByRootTicketIndex(rootTicketIndex, companyId);
    }


    /**
     * Returns a range of all the ticket hierarchies where rootTicketIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end)
    {
        return getPersistence().findByRootTicketIndex(rootTicketIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where rootTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().findByRootTicketIndex(rootTicketIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where rootTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end,
            OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRootTicketIndex(rootTicketIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public static TicketHierarchy findByRootTicketIndex_First(long rootTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByRootTicketIndex_First(rootTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public static TicketHierarchy fetchByRootTicketIndex_First(long rootTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().fetchByRootTicketIndex_First(rootTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public static TicketHierarchy findByRootTicketIndex_Last(long rootTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByRootTicketIndex_Last(rootTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public static TicketHierarchy fetchByRootTicketIndex_Last(long rootTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().fetchByRootTicketIndex_Last(rootTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where rootTicketIndex = &#63; and companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public static TicketHierarchy[] findByRootTicketIndex_PrevAndNext(long ticketIndex, long rootTicketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByRootTicketIndex_PrevAndNext(ticketIndex, rootTicketIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the ticket hierarchies where rootTicketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     */
    public static void removeByRootTicketIndex(long rootTicketIndex, long companyId)
    {
        getPersistence().removeByRootTicketIndex(rootTicketIndex, companyId);
    }


    /**
     * Returns the number of ticket hierarchies where rootTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    public static int countByRootTicketIndex(long rootTicketIndex, long companyId)
    {
        return getPersistence().countByRootTicketIndex(rootTicketIndex, companyId);
    }


    /**
     * Returns all the ticket hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    public static List<TicketHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<TicketHierarchy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public static TicketHierarchy findByCompanyId_First(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public static TicketHierarchy fetchByCompanyId_First(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public static TicketHierarchy findByCompanyId_Last(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public static TicketHierarchy fetchByCompanyId_Last(long companyId, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public static TicketHierarchy[] findByCompanyId_PrevAndNext(long ticketIndex, long companyId,
            OrderByComparator<TicketHierarchy> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ticketIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the ticket hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of ticket hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the ticket hierarchy in the entity cache if it is enabled.
     *
     * @param ticketHierarchy the ticket hierarchy
     */
    public static void cacheResult(TicketHierarchy ticketHierarchy)
    {
        getPersistence().cacheResult(ticketHierarchy);
    }


    /**
     * Caches the ticket hierarchies in the entity cache if it is enabled.
     *
     * @param ticketHierarchies the ticket hierarchies
     */
    public static void cacheResult(List<TicketHierarchy> ticketHierarchies)
    {
        getPersistence().cacheResult(ticketHierarchies);
    }


    /**
     * Creates a new ticket hierarchy with the primary key. Does not add the ticket
     * hierarchy to the database.
     *
     * @param ticketIndex the primary key for the new ticket hierarchy
     * @return the new ticket hierarchy
     */
    public static TicketHierarchy create(long ticketIndex)
    {
        return getPersistence().create(ticketIndex);
    }


    /**
     * Removes the ticket hierarchy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy that was removed
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public static TicketHierarchy remove(long ticketIndex) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().remove(ticketIndex);
    }


    public static TicketHierarchy updateImpl(TicketHierarchy ticketHierarchy)
    {
        return getPersistence().updateImpl(ticketHierarchy);
    }


    /**
     * Returns the ticket hierarchy with the primary key or throws a
     * <code>NoSuchTicketHierarchyException</code> if it could not be found.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public static TicketHierarchy findByPrimaryKey(long ticketIndex) throws com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException
    {
        return getPersistence().findByPrimaryKey(ticketIndex);
    }


    /**
     * Returns the ticket hierarchy with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy, or <code>null</code> if a ticket hierarchy with the
     *         primary key could not be found
     */
    public static TicketHierarchy fetchByPrimaryKey(long ticketIndex)
    {
        return getPersistence().fetchByPrimaryKey(ticketIndex);
    }


    /**
     * Returns all the ticket hierarchies.
     *
     * @return the ticket hierarchies
     */
    public static List<TicketHierarchy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of ticket hierarchies
     */
    public static List<TicketHierarchy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of ticket hierarchies
     */
    public static List<TicketHierarchy> findAll(int start, int end, OrderByComparator<TicketHierarchy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of ticket hierarchies
     */
    public static List<TicketHierarchy> findAll(int start, int end, OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the ticket hierarchies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of ticket hierarchies.
     *
     * @return the number of ticket hierarchies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TicketHierarchyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TicketHierarchyPersistence, TicketHierarchyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TicketHierarchyPersistence.class);
        ServiceTracker<TicketHierarchyPersistence, TicketHierarchyPersistence> serviceTracker = new ServiceTracker<TicketHierarchyPersistence, TicketHierarchyPersistence>(
                bundle.getBundleContext(), TicketHierarchyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}