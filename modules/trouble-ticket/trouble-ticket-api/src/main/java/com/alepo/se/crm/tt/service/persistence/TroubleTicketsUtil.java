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

import com.alepo.se.crm.tt.model.TroubleTickets;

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
 * The persistence utility for the trouble tickets service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TroubleTicketsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsPersistence
 * @generated
 */
public class TroubleTicketsUtil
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
    public static void clearCache(TroubleTickets troubleTickets)
    {
        getPersistence().clearCache(troubleTickets);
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
    public static Map<Serializable, TroubleTickets> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TroubleTickets> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TroubleTickets> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TroubleTickets> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TroubleTickets> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TroubleTickets update(TroubleTickets troubleTickets)
    {
        return getPersistence().update(troubleTickets);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TroubleTickets update(TroubleTickets troubleTickets, ServiceContext serviceContext)
    {
        return getPersistence().update(troubleTickets, serviceContext);
    }


    /**
     * Returns all the trouble ticketses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticketses
     */
    public static List<TroubleTickets> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @return the range of matching trouble ticketses
     */
    public static List<TroubleTickets> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticketses
     */
    public static List<TroubleTickets> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTickets> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticketses
     */
    public static List<TroubleTickets> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTickets> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets
     * @throws NoSuchTroubleTicketsException if a matching trouble tickets could not be
     *             found
     */
    public static TroubleTickets findByCompanyId_First(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets, or <code>null</code> if a matching
     *         trouble tickets could not be found
     */
    public static TroubleTickets fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets
     * @throws NoSuchTroubleTicketsException if a matching trouble tickets could not be
     *             found
     */
    public static TroubleTickets findByCompanyId_Last(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets, or <code>null</code> if a matching
     *         trouble tickets could not be found
     */
    public static TroubleTickets fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the trouble ticketses before and after the current trouble tickets in the
     * ordered set where companyId = &#63;.
     *
     * @param troubleTicketIndex the primary key of the current trouble tickets
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble tickets
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    public static TroubleTickets[] findByCompanyId_PrevAndNext(long troubleTicketIndex, long companyId,
            OrderByComparator<TroubleTickets> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(troubleTicketIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the trouble ticketses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of trouble ticketses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticketses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the trouble tickets in the entity cache if it is enabled.
     *
     * @param troubleTickets the trouble tickets
     */
    public static void cacheResult(TroubleTickets troubleTickets)
    {
        getPersistence().cacheResult(troubleTickets);
    }


    /**
     * Caches the trouble ticketses in the entity cache if it is enabled.
     *
     * @param troubleTicketses the trouble ticketses
     */
    public static void cacheResult(List<TroubleTickets> troubleTicketses)
    {
        getPersistence().cacheResult(troubleTicketses);
    }


    /**
     * Creates a new trouble tickets with the primary key. Does not add the trouble
     * tickets to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets
     * @return the new trouble tickets
     */
    public static TroubleTickets create(long troubleTicketIndex)
    {
        return getPersistence().create(troubleTicketIndex);
    }


    /**
     * Removes the trouble tickets with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets that was removed
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    public static TroubleTickets remove(long troubleTicketIndex) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsException
    {
        return getPersistence().remove(troubleTicketIndex);
    }


    public static TroubleTickets updateImpl(TroubleTickets troubleTickets)
    {
        return getPersistence().updateImpl(troubleTickets);
    }


    /**
     * Returns the trouble tickets with the primary key or throws a
     * <code>NoSuchTroubleTicketsException</code> if it could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    public static TroubleTickets findByPrimaryKey(long troubleTicketIndex) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsException
    {
        return getPersistence().findByPrimaryKey(troubleTicketIndex);
    }


    /**
     * Returns the trouble tickets with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets, or <code>null</code> if a trouble tickets with the
     *         primary key could not be found
     */
    public static TroubleTickets fetchByPrimaryKey(long troubleTicketIndex)
    {
        return getPersistence().fetchByPrimaryKey(troubleTicketIndex);
    }


    /**
     * Returns all the trouble ticketses.
     *
     * @return the trouble ticketses
     */
    public static List<TroubleTickets> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @return the range of trouble ticketses
     */
    public static List<TroubleTickets> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticketses
     */
    public static List<TroubleTickets> findAll(int start, int end, OrderByComparator<TroubleTickets> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticketses
     */
    public static List<TroubleTickets> findAll(int start, int end, OrderByComparator<TroubleTickets> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the trouble ticketses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of trouble ticketses.
     *
     * @return the number of trouble ticketses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TroubleTicketsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TroubleTicketsPersistence, TroubleTicketsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TroubleTicketsPersistence.class);
        ServiceTracker<TroubleTicketsPersistence, TroubleTicketsPersistence> serviceTracker = new ServiceTracker<TroubleTicketsPersistence, TroubleTicketsPersistence>(
                bundle.getBundleContext(), TroubleTicketsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}