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

import com.alepo.se.crm.subscriber.exception.NoSuchFreezeRequestsException;
import com.alepo.se.crm.subscriber.model.FreezeRequests;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the freeze requests service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeRequestsUtil
 * @generated
 */
@ProviderType
public interface FreezeRequestsPersistence extends BasePersistence<FreezeRequests>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * FreezeRequestsUtil} to access the freeze requests persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    public java.util.List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId);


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
    public java.util.List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end);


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
    public java.util.List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public java.util.List<FreezeRequests> findBySubscriberRequests(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache);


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
    public FreezeRequests findBySubscriberRequests_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException;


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
    public FreezeRequests fetchBySubscriberRequests_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public FreezeRequests findBySubscriberRequests_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException;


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
    public FreezeRequests fetchBySubscriberRequests_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public FreezeRequests[] findBySubscriberRequests_PrevAndNext(long freezeRequestIndex, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException;


    /**
     * Removes all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberRequests(long subscriberIndex, long companyId);


    /**
     * Returns the number of freeze requestses where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    public int countBySubscriberRequests(long subscriberIndex, long companyId);


    /**
     * Returns all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    public java.util.List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId);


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
    public java.util.List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end);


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
    public java.util.List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public java.util.List<FreezeRequests> findBySubscriberActiveRequests(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache);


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
    public FreezeRequests findBySubscriberActiveRequests_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException;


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
    public FreezeRequests fetchBySubscriberActiveRequests_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public FreezeRequests findBySubscriberActiveRequests_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException;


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
    public FreezeRequests fetchBySubscriberActiveRequests_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public FreezeRequests[] findBySubscriberActiveRequests_PrevAndNext(long freezeRequestIndex, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException;


    /**
     * Removes all the freeze requestses where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberActiveRequests(long subscriberIndex, long companyId);


    /**
     * Returns the number of freeze requestses where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    public int countBySubscriberActiveRequests(long subscriberIndex, long companyId);


    /**
     * Returns all the freeze requestses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching freeze requestses
     */
    public java.util.List<FreezeRequests> findByCompanyId(long companyId);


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
    public java.util.List<FreezeRequests> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<FreezeRequests> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public java.util.List<FreezeRequests> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache);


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
    public FreezeRequests findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator)
            throws NoSuchFreezeRequestsException;


    /**
     * Returns the first freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public FreezeRequests fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public FreezeRequests findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator)
            throws NoSuchFreezeRequestsException;


    /**
     * Returns the last freeze requests in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze requests, or <code>null</code> if a matching
     *         freeze requests could not be found
     */
    public FreezeRequests fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public FreezeRequests[] findByCompanyId_PrevAndNext(long freezeRequestIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator) throws NoSuchFreezeRequestsException;


    /**
     * Removes all the freeze requestses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of freeze requestses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching freeze requestses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the freeze requests in the entity cache if it is enabled.
     *
     * @param freezeRequests the freeze requests
     */
    public void cacheResult(FreezeRequests freezeRequests);


    /**
     * Caches the freeze requestses in the entity cache if it is enabled.
     *
     * @param freezeRequestses the freeze requestses
     */
    public void cacheResult(java.util.List<FreezeRequests> freezeRequestses);


    /**
     * Creates a new freeze requests with the primary key. Does not add the freeze
     * requests to the database.
     *
     * @param freezeRequestIndex the primary key for the new freeze requests
     * @return the new freeze requests
     */
    public FreezeRequests create(long freezeRequestIndex);


    /**
     * Removes the freeze requests with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests that was removed
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    public FreezeRequests remove(long freezeRequestIndex) throws NoSuchFreezeRequestsException;


    public FreezeRequests updateImpl(FreezeRequests freezeRequests);


    /**
     * Returns the freeze requests with the primary key or throws a
     * <code>NoSuchFreezeRequestsException</code> if it could not be found.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests
     * @throws NoSuchFreezeRequestsException if a freeze requests with the primary key
     *             could not be found
     */
    public FreezeRequests findByPrimaryKey(long freezeRequestIndex) throws NoSuchFreezeRequestsException;


    /**
     * Returns the freeze requests with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param freezeRequestIndex the primary key of the freeze requests
     * @return the freeze requests, or <code>null</code> if a freeze requests with the
     *         primary key could not be found
     */
    public FreezeRequests fetchByPrimaryKey(long freezeRequestIndex);


    /**
     * Returns all the freeze requestses.
     *
     * @return the freeze requestses
     */
    public java.util.List<FreezeRequests> findAll();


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
    public java.util.List<FreezeRequests> findAll(int start, int end);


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
    public java.util.List<FreezeRequests> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator);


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
    public java.util.List<FreezeRequests> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeRequests> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the freeze requestses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of freeze requestses.
     *
     * @return the number of freeze requestses
     */
    public int countAll();
}