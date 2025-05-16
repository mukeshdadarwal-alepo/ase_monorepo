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

import com.alepo.se.crm.subscriber.model.ManualPromotion;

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
 * The persistence utility for the manual promotion service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.ManualPromotionPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ManualPromotionPersistence
 * @generated
 */
public class ManualPromotionUtil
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
    public static void clearCache(ManualPromotion manualPromotion)
    {
        getPersistence().clearCache(manualPromotion);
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
    public static Map<Serializable, ManualPromotion> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ManualPromotion> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ManualPromotion> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ManualPromotion> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ManualPromotion> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ManualPromotion update(ManualPromotion manualPromotion)
    {
        return getPersistence().update(manualPromotion);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ManualPromotion update(ManualPromotion manualPromotion, ServiceContext serviceContext)
    {
        return getPersistence().update(manualPromotion, serviceContext);
    }


    /**
     * Returns all the manual promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching manual promotions
     */
    public static List<ManualPromotion> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the manual promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @return the range of matching manual promotions
     */
    public static List<ManualPromotion> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the manual promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching manual promotions
     */
    public static List<ManualPromotion> findByCompanyId(long companyId, int start, int end, OrderByComparator<ManualPromotion> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the manual promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching manual promotions
     */
    public static List<ManualPromotion> findByCompanyId(long companyId, int start, int end, OrderByComparator<ManualPromotion> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching manual promotion
     * @throws NoSuchManualPromotionException if a matching manual promotion could not be
     *             found
     */
    public static ManualPromotion findByCompanyId_First(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchManualPromotionException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching manual promotion, or <code>null</code> if a matching
     *         manual promotion could not be found
     */
    public static ManualPromotion fetchByCompanyId_First(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching manual promotion
     * @throws NoSuchManualPromotionException if a matching manual promotion could not be
     *             found
     */
    public static ManualPromotion findByCompanyId_Last(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchManualPromotionException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching manual promotion, or <code>null</code> if a matching
     *         manual promotion could not be found
     */
    public static ManualPromotion fetchByCompanyId_Last(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the manual promotions before and after the current manual promotion in the
     * ordered set where companyId = &#63;.
     *
     * @param manualPromotionIndex the primary key of the current manual promotion
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next manual promotion
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    public static ManualPromotion[] findByCompanyId_PrevAndNext(long manualPromotionIndex, long companyId,
            OrderByComparator<ManualPromotion> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchManualPromotionException
    {
        return getPersistence().findByCompanyId_PrevAndNext(manualPromotionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the manual promotions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of manual promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching manual promotions
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the manual promotion in the entity cache if it is enabled.
     *
     * @param manualPromotion the manual promotion
     */
    public static void cacheResult(ManualPromotion manualPromotion)
    {
        getPersistence().cacheResult(manualPromotion);
    }


    /**
     * Caches the manual promotions in the entity cache if it is enabled.
     *
     * @param manualPromotions the manual promotions
     */
    public static void cacheResult(List<ManualPromotion> manualPromotions)
    {
        getPersistence().cacheResult(manualPromotions);
    }


    /**
     * Creates a new manual promotion with the primary key. Does not add the manual
     * promotion to the database.
     *
     * @param manualPromotionIndex the primary key for the new manual promotion
     * @return the new manual promotion
     */
    public static ManualPromotion create(long manualPromotionIndex)
    {
        return getPersistence().create(manualPromotionIndex);
    }


    /**
     * Removes the manual promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion that was removed
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    public static ManualPromotion remove(long manualPromotionIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchManualPromotionException
    {
        return getPersistence().remove(manualPromotionIndex);
    }


    public static ManualPromotion updateImpl(ManualPromotion manualPromotion)
    {
        return getPersistence().updateImpl(manualPromotion);
    }


    /**
     * Returns the manual promotion with the primary key or throws a
     * <code>NoSuchManualPromotionException</code> if it could not be found.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    public static ManualPromotion findByPrimaryKey(long manualPromotionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchManualPromotionException
    {
        return getPersistence().findByPrimaryKey(manualPromotionIndex);
    }


    /**
     * Returns the manual promotion with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion, or <code>null</code> if a manual promotion with the
     *         primary key could not be found
     */
    public static ManualPromotion fetchByPrimaryKey(long manualPromotionIndex)
    {
        return getPersistence().fetchByPrimaryKey(manualPromotionIndex);
    }


    /**
     * Returns all the manual promotions.
     *
     * @return the manual promotions
     */
    public static List<ManualPromotion> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the manual promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @return the range of manual promotions
     */
    public static List<ManualPromotion> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the manual promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of manual promotions
     */
    public static List<ManualPromotion> findAll(int start, int end, OrderByComparator<ManualPromotion> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the manual promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of manual promotions
     */
    public static List<ManualPromotion> findAll(int start, int end, OrderByComparator<ManualPromotion> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the manual promotions from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of manual promotions.
     *
     * @return the number of manual promotions
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ManualPromotionPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ManualPromotionPersistence, ManualPromotionPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ManualPromotionPersistence.class);
        ServiceTracker<ManualPromotionPersistence, ManualPromotionPersistence> serviceTracker = new ServiceTracker<ManualPromotionPersistence, ManualPromotionPersistence>(
                bundle.getBundleContext(), ManualPromotionPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}