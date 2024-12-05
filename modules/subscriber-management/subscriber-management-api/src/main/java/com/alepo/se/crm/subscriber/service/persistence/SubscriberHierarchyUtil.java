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

import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;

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
 * The persistence utility for the subscriber hierarchy service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriberHierarchyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchyPersistence
 * @generated
 */
public class SubscriberHierarchyUtil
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
    public static void clearCache(SubscriberHierarchy subscriberHierarchy)
    {
        getPersistence().clearCache(subscriberHierarchy);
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
    public static Map<Serializable, SubscriberHierarchy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberHierarchy update(SubscriberHierarchy subscriberHierarchy)
    {
        return getPersistence().update(subscriberHierarchy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberHierarchy update(SubscriberHierarchy subscriberHierarchy, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberHierarchy, serviceContext);
    }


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
    public static SubscriberHierarchy findBySubscriberId(String subscriberId, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findBySubscriberId(subscriberId, companyId);
    }


    /**
     * Returns the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public static SubscriberHierarchy fetchBySubscriberId(String subscriberId, long companyId)
    {
        return getPersistence().fetchBySubscriberId(subscriberId, companyId);
    }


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
    public static SubscriberHierarchy fetchBySubscriberId(String subscriberId, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberId(subscriberId, companyId, useFinderCache);
    }


    /**
     * Removes the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the subscriber hierarchy that was removed
     */
    public static SubscriberHierarchy removeBySubscriberId(String subscriberId, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().removeBySubscriberId(subscriberId, companyId);
    }


    /**
     * Returns the number of subscriber hierarchies where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public static int countBySubscriberId(String subscriberId, long companyId)
    {
        return getPersistence().countBySubscriberId(subscriberId, companyId);
    }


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
    public static SubscriberHierarchy findBySubscriberIndex(long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public static SubscriberHierarchy fetchBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().fetchBySubscriberIndex(subscriberIndex, companyId);
    }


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
    public static SubscriberHierarchy fetchBySubscriberIndex(long subscriberIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberIndex(subscriberIndex, companyId, useFinderCache);
    }


    /**
     * Removes the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber hierarchy that was removed
     */
    public static SubscriberHierarchy removeBySubscriberIndex(long subscriberIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().removeBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns the number of subscriber hierarchies where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public static int countBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return getPersistence().countBySubscriberIndex(subscriberIndex, companyId);
    }


    /**
     * Returns all the subscriber hierarchies where parentSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchies
     */
    public static List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId)
    {
        return getPersistence().findByParentSubscriberIndex(parentSubscriberIndex, companyId);
    }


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
    public static List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end)
    {
        return getPersistence().findByParentSubscriberIndex(parentSubscriberIndex, companyId, start, end);
    }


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
    public static List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().findByParentSubscriberIndex(parentSubscriberIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByParentSubscriberIndex(parentSubscriberIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SubscriberHierarchy findByParentSubscriberIndex_First(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findByParentSubscriberIndex_First(parentSubscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberHierarchy fetchByParentSubscriberIndex_First(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentSubscriberIndex_First(parentSubscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberHierarchy findByParentSubscriberIndex_Last(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findByParentSubscriberIndex_Last(parentSubscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberHierarchy fetchByParentSubscriberIndex_Last(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentSubscriberIndex_Last(parentSubscriberIndex, companyId, orderByComparator);
    }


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
    public static SubscriberHierarchy[] findByParentSubscriberIndex_PrevAndNext(long subscriberIndex, long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findByParentSubscriberIndex_PrevAndNext(subscriberIndex, parentSubscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber hierarchies where parentSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     */
    public static void removeByParentSubscriberIndex(long parentSubscriberIndex, long companyId)
    {
        getPersistence().removeByParentSubscriberIndex(parentSubscriberIndex, companyId);
    }


    /**
     * Returns the number of subscriber hierarchies where parentSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public static int countByParentSubscriberIndex(long parentSubscriberIndex, long companyId)
    {
        return getPersistence().countByParentSubscriberIndex(parentSubscriberIndex, companyId);
    }


    /**
     * Returns all the subscriber hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber hierarchies
     */
    public static List<SubscriberHierarchy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<SubscriberHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static SubscriberHierarchy findByCompanyId_First(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public static SubscriberHierarchy fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static SubscriberHierarchy findByCompanyId_Last(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    public static SubscriberHierarchy fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static SubscriberHierarchy[] findByCompanyId_PrevAndNext(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(subscriberIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber hierarchy in the entity cache if it is enabled.
     *
     * @param subscriberHierarchy the subscriber hierarchy
     */
    public static void cacheResult(SubscriberHierarchy subscriberHierarchy)
    {
        getPersistence().cacheResult(subscriberHierarchy);
    }


    /**
     * Caches the subscriber hierarchies in the entity cache if it is enabled.
     *
     * @param subscriberHierarchies the subscriber hierarchies
     */
    public static void cacheResult(List<SubscriberHierarchy> subscriberHierarchies)
    {
        getPersistence().cacheResult(subscriberHierarchies);
    }


    /**
     * Creates a new subscriber hierarchy with the primary key. Does not add the
     * subscriber hierarchy to the database.
     *
     * @param subscriberIndex the primary key for the new subscriber hierarchy
     * @return the new subscriber hierarchy
     */
    public static SubscriberHierarchy create(long subscriberIndex)
    {
        return getPersistence().create(subscriberIndex);
    }


    /**
     * Removes the subscriber hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    public static SubscriberHierarchy remove(long subscriberIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().remove(subscriberIndex);
    }


    public static SubscriberHierarchy updateImpl(SubscriberHierarchy subscriberHierarchy)
    {
        return getPersistence().updateImpl(subscriberHierarchy);
    }


    /**
     * Returns the subscriber hierarchy with the primary key or throws a
     * <code>NoSuchSubscriberHierarchyException</code> if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    public static SubscriberHierarchy findByPrimaryKey(long subscriberIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException
    {
        return getPersistence().findByPrimaryKey(subscriberIndex);
    }


    /**
     * Returns the subscriber hierarchy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy, or <code>null</code> if a subscriber hierarchy
     *         with the primary key could not be found
     */
    public static SubscriberHierarchy fetchByPrimaryKey(long subscriberIndex)
    {
        return getPersistence().fetchByPrimaryKey(subscriberIndex);
    }


    /**
     * Returns all the subscriber hierarchies.
     *
     * @return the subscriber hierarchies
     */
    public static List<SubscriberHierarchy> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<SubscriberHierarchy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<SubscriberHierarchy> findAll(int start, int end, OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<SubscriberHierarchy> findAll(int start, int end, OrderByComparator<SubscriberHierarchy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber hierarchies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber hierarchies.
     *
     * @return the number of subscriber hierarchies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberHierarchyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberHierarchyPersistence, SubscriberHierarchyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberHierarchyPersistence.class);
        ServiceTracker<SubscriberHierarchyPersistence, SubscriberHierarchyPersistence> serviceTracker = new ServiceTracker<SubscriberHierarchyPersistence, SubscriberHierarchyPersistence>(
                bundle.getBundleContext(), SubscriberHierarchyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}