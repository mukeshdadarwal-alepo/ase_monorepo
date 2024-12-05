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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber hierarchy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchyUtil
 * @generated
 */
@ProviderType
public interface SubscriberHierarchyPersistence extends BasePersistence<SubscriberHierarchy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberHierarchyUtil} to access the subscriber hierarchy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * or throws a <code>NoSuchSubscriberHierarchyException</code> if it could not be
     * found.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    public SubscriberHierarchy findBySubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchBySubscriberId(String subscriberId, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the subscriber hierarchy that was removed
     */
    public SubscriberHierarchy removeBySubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the number of subscriber hierarchies where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public int countBySubscriberId(String subscriberId, long companyId);


    /**
     * Returns the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchSubscriberHierarchyException</code> if it could not
     * be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    public SubscriberHierarchy findBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchBySubscriberIndex(long subscriberIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber hierarchy that was removed
     */
    public SubscriberHierarchy removeBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the number of subscriber hierarchies where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public int countBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns all the subscriber hierarchies where parentSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId);


    /**
     * Returns a range of all the subscriber hierarchies where parentSubscriberIndex =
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
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber hierarchies where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber hierarchies where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    public SubscriberHierarchy findByParentSubscriberIndex_First(long parentSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the first subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchByParentSubscriberIndex_First(long parentSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator);


    /**
     * Returns the last subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    public SubscriberHierarchy findByParentSubscriberIndex_Last(long parentSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the last subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchByParentSubscriberIndex_Last(long parentSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator);


    /**
     * Returns the subscriber hierarchies before and after the current subscriber
     * hierarchy in the ordered set where parentSubscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber hierarchy
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    public SubscriberHierarchy[] findByParentSubscriberIndex_PrevAndNext(long subscriberIndex, long parentSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException;


    /**
     * Removes all the subscriber hierarchies where parentSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     */
    public void removeByParentSubscriberIndex(long parentSubscriberIndex, long companyId);


    /**
     * Returns the number of subscriber hierarchies where parentSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public int countByParentSubscriberIndex(long parentSubscriberIndex, long companyId);


    /**
     * Returns all the subscriber hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriber hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    public SubscriberHierarchy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the first subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator);


    /**
     * Returns the last subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    public SubscriberHierarchy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the last subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public SubscriberHierarchy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator);


    /**
     * Returns the subscriber hierarchies before and after the current subscriber
     * hierarchy in the ordered set where companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    public SubscriberHierarchy[] findByCompanyId_PrevAndNext(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException;


    /**
     * Removes all the subscriber hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber hierarchy in the entity cache if it is enabled.
     *
     * @param subscriberHierarchy the subscriber hierarchy
     */
    public void cacheResult(SubscriberHierarchy subscriberHierarchy);


    /**
     * Caches the subscriber hierarchies in the entity cache if it is enabled.
     *
     * @param subscriberHierarchies the subscriber hierarchies
     */
    public void cacheResult(java.util.List<SubscriberHierarchy> subscriberHierarchies);


    /**
     * Creates a new subscriber hierarchy with the primary key. Does not add the
     * subscriber hierarchy to the database.
     *
     * @param subscriberIndex the primary key for the new subscriber hierarchy
     * @return the new subscriber hierarchy
     */
    public SubscriberHierarchy create(long subscriberIndex);


    /**
     * Removes the subscriber hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    public SubscriberHierarchy remove(long subscriberIndex) throws NoSuchSubscriberHierarchyException;


    public SubscriberHierarchy updateImpl(SubscriberHierarchy subscriberHierarchy);


    /**
     * Returns the subscriber hierarchy with the primary key or throws a
     * <code>NoSuchSubscriberHierarchyException</code> if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    public SubscriberHierarchy findByPrimaryKey(long subscriberIndex) throws NoSuchSubscriberHierarchyException;


    /**
     * Returns the subscriber hierarchy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy, or <code>null</code> if a subscriber hierarchy
     *         with the primary key could not be found
     */
    public SubscriberHierarchy fetchByPrimaryKey(long subscriberIndex);


    /**
     * Returns all the subscriber hierarchies.
     *
     * @return the subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findAll();


    /**
     * Returns a range of all the subscriber hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriber hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber hierarchies
     */
    public java.util.List<SubscriberHierarchy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber hierarchies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber hierarchies.
     *
     * @return the number of subscriber hierarchies
     */
    public int countAll();
}