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

import com.alepo.se.crm.subscriber.model.FreezeRequests;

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
 * The persistence utility for the freeze requests service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.FreezeRequestsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeRequestsPersistence
 * @generated
 */
public class FreezeRequestsUtil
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
    public static void clearCache(FreezeRequests freezeRequests)
    {
        getPersistence().clearCache(freezeRequests);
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
    public static Map<Serializable, FreezeRequests> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<FreezeRequests> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<FreezeRequests> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<FreezeRequests> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static FreezeRequests update(FreezeRequests freezeRequests)
    {
        return getPersistence().update(freezeRequests);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static FreezeRequests update(FreezeRequests freezeRequests, ServiceContext serviceContext)
    {
        return getPersistence().update(freezeRequests, serviceContext);
    }


    /**
     * Returns all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId)
    {
        return getPersistence().findBySubscriberRequests(subscriberIndex, companyId);
    }


    /**
     * Returns a range of all the freeze requestses where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberRequests(subscriberIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().findBySubscriberRequests(subscriberIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberRequests(subscriberIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    public static FreezeRequests findBySubscriberRequests_First(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findBySubscriberRequests_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public static FreezeRequests fetchBySubscriberRequests_First(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().fetchBySubscriberRequests_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    public static FreezeRequests findBySubscriberRequests_Last(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findBySubscriberRequests_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public static FreezeRequests fetchBySubscriberRequests_Last(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().fetchBySubscriberRequests_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the freeze requestses before and after the current freeze requests in the
     * ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param freezeRequestIndex the primary key of the current freeze requests
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    public static FreezeRequests[] findBySubscriberRequests_PrevAndNext(long freezeRequestIndex, long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findBySubscriberRequests_PrevAndNext(freezeRequestIndex, subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public static void removeBySubscriberRequests(long subscriberIndex, long companyId)
    {
        getPersistence().removeBySubscriberRequests(subscriberIndex, companyId);
    }


    /**
     * Returns the number of freeze requestses where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    public static int countBySubscriberRequests(long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberRequests(subscriberIndex, companyId);
    }


    /**
     * Returns all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId)
    {
        return getPersistence().findBySubscriberActiveRequests(subscriberIndex, companyId);
    }


    /**
     * Returns a range of all the freeze requestses where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberActiveRequests(subscriberIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().findBySubscriberActiveRequests(subscriberIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the freeze requestses where subscriberIndex = &#63;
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
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze requestses
     */
    public static List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberActiveRequests(subscriberIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    public static FreezeRequests findBySubscriberActiveRequests_First(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findBySubscriberActiveRequests_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public static FreezeRequests fetchBySubscriberActiveRequests_First(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveRequests_First(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    public static FreezeRequests findBySubscriberActiveRequests_Last(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findBySubscriberActiveRequests_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last freeze requests in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public static FreezeRequests fetchBySubscriberActiveRequests_Last(long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveRequests_Last(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Returns the freeze requestses before and after the current freeze requests in the
     * ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param freezeRequestIndex the primary key of the current freeze requests
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    public static FreezeRequests[] findBySubscriberActiveRequests_PrevAndNext(long freezeRequestIndex, long subscriberIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findBySubscriberActiveRequests_PrevAndNext(freezeRequestIndex, subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public static void removeBySubscriberActiveRequests(long subscriberIndex, long companyId)
    {
        getPersistence().removeBySubscriberActiveRequests(subscriberIndex, companyId);
    }


    /**
     * Returns the number of freeze requestses where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    public static int countBySubscriberActiveRequests(long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberActiveRequests(subscriberIndex, companyId);
    }


    /**
     * Returns all the freeze requestses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    public static List<FreezeRequests> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the freeze requestses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of matching freeze requestses
     */
    public static List<FreezeRequests> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the freeze requestses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze requestses
     */
    public static List<FreezeRequests> findByCompanyId(long companyId, int start, int end, OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the freeze requestses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze requestses
     */
    public static List<FreezeRequests> findByCompanyId(long companyId, int start, int end, OrderByComparator<FreezeRequests> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    public static FreezeRequests findByCompanyId_First(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public static FreezeRequests fetchByCompanyId_First(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests
     * @throws NoSuchFreezeRequestsException if a matching freeze requests could not be
     *             found
     */
    public static FreezeRequests findByCompanyId_Last(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public static FreezeRequests fetchByCompanyId_Last(long companyId, OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the freeze requestses before and after the current freeze requests in the
     * ordered set where companyId = &#63;.
     *
     * @param freezeRequestIndex the primary key of the current freeze requests
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    public static FreezeRequests[] findByCompanyId_PrevAndNext(long freezeRequestIndex, long companyId,
            OrderByComparator<FreezeRequests> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(freezeRequestIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the freeze requestses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of freeze requestses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the freeze requests in the entity cache if it is enabled.
     *
     * @param freezeRequests the freeze requests
     */
    public static void cacheResult(FreezeRequests freezeRequests)
    {
        getPersistence().cacheResult(freezeRequests);
    }


    /**
     * Caches the freeze requestses in the entity cache if it is enabled.
     *
     * @param freezeRequestses the freeze requestses
     */
    public static void cacheResult(List<FreezeRequests> freezeRequestses)
    {
        getPersistence().cacheResult(freezeRequestses);
    }


    /**
     * Creates a new freeze requests with the primary key. Does not add the freeze
     * requests to the database.
     *
     * @param freezeRequestIndex the primary key for the new freeze requests
     * @return the new freeze requests
     */
    public static FreezeRequests create(long freezeRequestIndex)
    {
        return getPersistence().create(freezeRequestIndex);
    }


    /**
     * Removes the freeze requests with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests that was removed
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    public static FreezeRequests remove(long freezeRequestIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().remove(freezeRequestIndex);
    }


    public static FreezeRequests updateImpl(FreezeRequests freezeRequests)
    {
        return getPersistence().updateImpl(freezeRequests);
    }


    /**
     * Returns the freeze requests with the primary key or throws a
     * <code>NoSuchFreezeRequestsException</code> if it could not be found.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    public static FreezeRequests findByPrimaryKey(long freezeRequestIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException
    {
        return getPersistence().findByPrimaryKey(freezeRequestIndex);
    }


    /**
     * Returns the freeze requests with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests, or <code>null</code> if a freeze requests with the
     *         primary key could not be found
     */
    public static FreezeRequests fetchByPrimaryKey(long freezeRequestIndex)
    {
        return getPersistence().fetchByPrimaryKey(freezeRequestIndex);
    }


    /**
     * Returns all the freeze requestses.
     *
     * @return the freeze requestses
     */
    public static List<FreezeRequests> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the freeze requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @return the range of freeze requestses
     */
    public static List<FreezeRequests> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the freeze requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of freeze requestses
     */
    public static List<FreezeRequests> findAll(int start, int end, OrderByComparator<FreezeRequests> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the freeze requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze requestses
     * @param end the upper bound of the range of freeze requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of freeze requestses
     */
    public static List<FreezeRequests> findAll(int start, int end, OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the freeze requestses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of freeze requestses.
     *
     * @return the number of freeze requestses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static FreezeRequestsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<FreezeRequestsPersistence, FreezeRequestsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(FreezeRequestsPersistence.class);
        ServiceTracker<FreezeRequestsPersistence, FreezeRequestsPersistence> serviceTracker = new ServiceTracker<FreezeRequestsPersistence, FreezeRequestsPersistence>(
                bundle.getBundleContext(), FreezeRequestsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}