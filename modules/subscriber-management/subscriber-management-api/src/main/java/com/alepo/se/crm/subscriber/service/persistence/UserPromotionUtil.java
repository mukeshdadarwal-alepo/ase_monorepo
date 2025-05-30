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

import com.alepo.se.crm.subscriber.model.UserPromotion;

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
 * The persistence utility for the user promotion service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.UserPromotionPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserPromotionPersistence
 * @generated
 */
public class UserPromotionUtil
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
    public static void clearCache(UserPromotion userPromotion)
    {
        getPersistence().clearCache(userPromotion);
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
    public static Map<Serializable, UserPromotion> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<UserPromotion> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<UserPromotion> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<UserPromotion> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<UserPromotion> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static UserPromotion update(UserPromotion userPromotion)
    {
        return getPersistence().update(userPromotion);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static UserPromotion update(UserPromotion userPromotion, ServiceContext serviceContext)
    {
        return getPersistence().update(userPromotion, serviceContext);
    }


    /**
     * Returns all the user promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user promotions
     */
    public static List<UserPromotion> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the user promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user promotions
     * @param end the upper bound of the range of user promotions (not inclusive)
     * @return the range of matching user promotions
     */
    public static List<UserPromotion> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the user promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user promotions
     * @param end the upper bound of the range of user promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user promotions
     */
    public static List<UserPromotion> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserPromotion> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user promotions
     * @param end the upper bound of the range of user promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user promotions
     */
    public static List<UserPromotion> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserPromotion> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first user promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user promotion
     * @throws NoSuchUserPromotionException if a matching user promotion could not be
     *             found
     */
    public static UserPromotion findByCompanyId_First(long companyId, OrderByComparator<UserPromotion> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchUserPromotionException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first user promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user promotion, or <code>null</code> if a matching user
     *         promotion could not be found
     */
    public static UserPromotion fetchByCompanyId_First(long companyId, OrderByComparator<UserPromotion> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last user promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user promotion
     * @throws NoSuchUserPromotionException if a matching user promotion could not be
     *             found
     */
    public static UserPromotion findByCompanyId_Last(long companyId, OrderByComparator<UserPromotion> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchUserPromotionException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last user promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user promotion, or <code>null</code> if a matching user
     *         promotion could not be found
     */
    public static UserPromotion fetchByCompanyId_Last(long companyId, OrderByComparator<UserPromotion> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the user promotions before and after the current user promotion in the
     * ordered set where companyId = &#63;.
     *
     * @param userPromotionIndex the primary key of the current user promotion
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user promotion
     * @throws NoSuchUserPromotionException if a user promotion with the primary key could
     *             not be found
     */
    public static UserPromotion[] findByCompanyId_PrevAndNext(long userPromotionIndex, long companyId,
            OrderByComparator<UserPromotion> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchUserPromotionException
    {
        return getPersistence().findByCompanyId_PrevAndNext(userPromotionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the user promotions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of user promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user promotions
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the user promotion in the entity cache if it is enabled.
     *
     * @param userPromotion the user promotion
     */
    public static void cacheResult(UserPromotion userPromotion)
    {
        getPersistence().cacheResult(userPromotion);
    }


    /**
     * Caches the user promotions in the entity cache if it is enabled.
     *
     * @param userPromotions the user promotions
     */
    public static void cacheResult(List<UserPromotion> userPromotions)
    {
        getPersistence().cacheResult(userPromotions);
    }


    /**
     * Creates a new user promotion with the primary key. Does not add the user promotion
     * to the database.
     *
     * @param userPromotionIndex the primary key for the new user promotion
     * @return the new user promotion
     */
    public static UserPromotion create(long userPromotionIndex)
    {
        return getPersistence().create(userPromotionIndex);
    }


    /**
     * Removes the user promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion that was removed
     * @throws NoSuchUserPromotionException if a user promotion with the primary key could
     *             not be found
     */
    public static UserPromotion remove(long userPromotionIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchUserPromotionException
    {
        return getPersistence().remove(userPromotionIndex);
    }


    public static UserPromotion updateImpl(UserPromotion userPromotion)
    {
        return getPersistence().updateImpl(userPromotion);
    }


    /**
     * Returns the user promotion with the primary key or throws a
     * <code>NoSuchUserPromotionException</code> if it could not be found.
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion
     * @throws NoSuchUserPromotionException if a user promotion with the primary key could
     *             not be found
     */
    public static UserPromotion findByPrimaryKey(long userPromotionIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchUserPromotionException
    {
        return getPersistence().findByPrimaryKey(userPromotionIndex);
    }


    /**
     * Returns the user promotion with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion, or <code>null</code> if a user promotion with the
     *         primary key could not be found
     */
    public static UserPromotion fetchByPrimaryKey(long userPromotionIndex)
    {
        return getPersistence().fetchByPrimaryKey(userPromotionIndex);
    }


    /**
     * Returns all the user promotions.
     *
     * @return the user promotions
     */
    public static List<UserPromotion> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the user promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user promotions
     * @param end the upper bound of the range of user promotions (not inclusive)
     * @return the range of user promotions
     */
    public static List<UserPromotion> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the user promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user promotions
     * @param end the upper bound of the range of user promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user promotions
     */
    public static List<UserPromotion> findAll(int start, int end, OrderByComparator<UserPromotion> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the user promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user promotions
     * @param end the upper bound of the range of user promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user promotions
     */
    public static List<UserPromotion> findAll(int start, int end, OrderByComparator<UserPromotion> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the user promotions from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of user promotions.
     *
     * @return the number of user promotions
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static UserPromotionPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<UserPromotionPersistence, UserPromotionPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(UserPromotionPersistence.class);
        ServiceTracker<UserPromotionPersistence, UserPromotionPersistence> serviceTracker = new ServiceTracker<UserPromotionPersistence, UserPromotionPersistence>(
                bundle.getBundleContext(), UserPromotionPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}