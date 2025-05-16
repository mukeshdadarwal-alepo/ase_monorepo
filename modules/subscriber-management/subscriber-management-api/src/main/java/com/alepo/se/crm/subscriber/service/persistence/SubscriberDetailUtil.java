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

import com.alepo.se.crm.subscriber.model.SubscriberDetail;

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
 * The persistence utility for the subscriber detail service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.SubscriberDetailPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailPersistence
 * @generated
 */
public class SubscriberDetailUtil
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
    public static void clearCache(SubscriberDetail subscriberDetail)
    {
        getPersistence().clearCache(subscriberDetail);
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
    public static Map<Serializable, SubscriberDetail> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<SubscriberDetail> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<SubscriberDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<SubscriberDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static SubscriberDetail update(SubscriberDetail subscriberDetail)
    {
        return getPersistence().update(subscriberDetail);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static SubscriberDetail update(SubscriberDetail subscriberDetail, ServiceContext serviceContext)
    {
        return getPersistence().update(subscriberDetail, serviceContext);
    }


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or throws
     * a <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByMobile(String mobile, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByMobile(mobile, companyId);
    }


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByMobile(String mobile, long companyId)
    {
        return getPersistence().fetchByMobile(mobile, companyId);
    }


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByMobile(String mobile, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByMobile(mobile, companyId, useFinderCache);
    }


    /**
     * Removes the subscriber detail where mobile = &#63; and companyId = &#63; from the
     * database.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the subscriber detail that was removed
     */
    public static SubscriberDetail removeByMobile(String mobile, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().removeByMobile(mobile, companyId);
    }


    /**
     * Returns the number of subscriber details where mobile = &#63; and companyId =
     * &#63;.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public static int countByMobile(String mobile, long companyId)
    {
        return getPersistence().countByMobile(mobile, companyId);
    }


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByEmail(String email, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByEmail(email, companyId);
    }


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByEmail(String email, long companyId)
    {
        return getPersistence().fetchByEmail(email, companyId);
    }


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param email the email
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByEmail(String email, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByEmail(email, companyId, useFinderCache);
    }


    /**
     * Removes the subscriber detail where email = &#63; and companyId = &#63; from the
     * database.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the subscriber detail that was removed
     */
    public static SubscriberDetail removeByEmail(String email, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().removeByEmail(email, companyId);
    }


    /**
     * Returns the number of subscriber details where email = &#63; and companyId = &#63;.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public static int countByEmail(String email, long companyId)
    {
        return getPersistence().countByEmail(email, companyId);
    }


    /**
     * Returns all the subscriber details where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    public static List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns a range of all the subscriber details where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    public static List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber details where affiliateIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    public static List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber details where affiliateIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    public static List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByAffiliateIndex_First(int affiliateIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByAffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByAffiliateIndex_First(int affiliateIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().fetchByAffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByAffiliateIndex_Last(int affiliateIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByAffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByAffiliateIndex_Last(int affiliateIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().fetchByAffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public static SubscriberDetail[] findByAffiliateIndex_PrevAndNext(long userIndex, int affiliateIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByAffiliateIndex_PrevAndNext(userIndex, affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber details where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public static void removeByAffiliateIndex(int affiliateIndex, long companyId)
    {
        getPersistence().removeByAffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns the number of subscriber details where affiliateIndex = &#63; and companyId
     * = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public static int countByAffiliateIndex(int affiliateIndex, long companyId)
    {
        return getPersistence().countByAffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns all the subscriber details where mbrUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    public static List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId)
    {
        return getPersistence().findByChlidSubscribers(mbrUserIndex, companyId);
    }


    /**
     * Returns a range of all the subscriber details where mbrUserIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    public static List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end)
    {
        return getPersistence().findByChlidSubscribers(mbrUserIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber details where mbrUserIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    public static List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().findByChlidSubscribers(mbrUserIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber details where mbrUserIndex = &#63;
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    public static List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByChlidSubscribers(mbrUserIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByChlidSubscribers_First(int mbrUserIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByChlidSubscribers_First(mbrUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByChlidSubscribers_First(int mbrUserIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().fetchByChlidSubscribers_First(mbrUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByChlidSubscribers_Last(int mbrUserIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByChlidSubscribers_Last(mbrUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByChlidSubscribers_Last(int mbrUserIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().fetchByChlidSubscribers_Last(mbrUserIndex, companyId, orderByComparator);
    }


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where mbrUserIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public static SubscriberDetail[] findByChlidSubscribers_PrevAndNext(long userIndex, int mbrUserIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByChlidSubscribers_PrevAndNext(userIndex, mbrUserIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber details where mbrUserIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     */
    public static void removeByChlidSubscribers(int mbrUserIndex, long companyId)
    {
        getPersistence().removeByChlidSubscribers(mbrUserIndex, companyId);
    }


    /**
     * Returns the number of subscriber details where mbrUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public static int countByChlidSubscribers(int mbrUserIndex, long companyId)
    {
        return getPersistence().countByChlidSubscribers(mbrUserIndex, companyId);
    }


    /**
     * Returns all the subscriber details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    public static List<SubscriberDetail> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    public static List<SubscriberDetail> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    public static List<SubscriberDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    public static List<SubscriberDetail> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberDetail> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByCompanyId_First(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public static SubscriberDetail findByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public static SubscriberDetail fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public static SubscriberDetail[] findByCompanyId_PrevAndNext(long userIndex, long companyId,
            OrderByComparator<SubscriberDetail> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByCompanyId_PrevAndNext(userIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the subscriber details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of subscriber details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the subscriber detail in the entity cache if it is enabled.
     *
     * @param subscriberDetail the subscriber detail
     */
    public static void cacheResult(SubscriberDetail subscriberDetail)
    {
        getPersistence().cacheResult(subscriberDetail);
    }


    /**
     * Caches the subscriber details in the entity cache if it is enabled.
     *
     * @param subscriberDetails the subscriber details
     */
    public static void cacheResult(List<SubscriberDetail> subscriberDetails)
    {
        getPersistence().cacheResult(subscriberDetails);
    }


    /**
     * Creates a new subscriber detail with the primary key. Does not add the subscriber
     * detail to the database.
     *
     * @param userIndex the primary key for the new subscriber detail
     * @return the new subscriber detail
     */
    public static SubscriberDetail create(long userIndex)
    {
        return getPersistence().create(userIndex);
    }


    /**
     * Removes the subscriber detail with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail that was removed
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public static SubscriberDetail remove(long userIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().remove(userIndex);
    }


    public static SubscriberDetail updateImpl(SubscriberDetail subscriberDetail)
    {
        return getPersistence().updateImpl(subscriberDetail);
    }


    /**
     * Returns the subscriber detail with the primary key or throws a
     * <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public static SubscriberDetail findByPrimaryKey(long userIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException
    {
        return getPersistence().findByPrimaryKey(userIndex);
    }


    /**
     * Returns the subscriber detail with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail, or <code>null</code> if a subscriber detail with the
     *         primary key could not be found
     */
    public static SubscriberDetail fetchByPrimaryKey(long userIndex)
    {
        return getPersistence().fetchByPrimaryKey(userIndex);
    }


    /**
     * Returns all the subscriber details.
     *
     * @return the subscriber details
     */
    public static List<SubscriberDetail> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of subscriber details
     */
    public static List<SubscriberDetail> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber details
     */
    public static List<SubscriberDetail> findAll(int start, int end, OrderByComparator<SubscriberDetail> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber details
     */
    public static List<SubscriberDetail> findAll(int start, int end, OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the subscriber details from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of subscriber details.
     *
     * @return the number of subscriber details
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static SubscriberDetailPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<SubscriberDetailPersistence, SubscriberDetailPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(SubscriberDetailPersistence.class);
        ServiceTracker<SubscriberDetailPersistence, SubscriberDetailPersistence> serviceTracker = new ServiceTracker<SubscriberDetailPersistence, SubscriberDetailPersistence>(
                bundle.getBundleContext(), SubscriberDetailPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}