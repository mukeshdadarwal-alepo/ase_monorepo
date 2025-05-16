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

import com.alepo.se.crm.subscriber.model.BillingAllowancePromotion;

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
 * The persistence utility for the billing allowance promotion service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.BillingAllowancePromotionPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingAllowancePromotionPersistence
 * @generated
 */
public class BillingAllowancePromotionUtil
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
    public static void clearCache(BillingAllowancePromotion billingAllowancePromotion)
    {
        getPersistence().clearCache(billingAllowancePromotion);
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
    public static Map<Serializable, BillingAllowancePromotion> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BillingAllowancePromotion> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BillingAllowancePromotion> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BillingAllowancePromotion> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BillingAllowancePromotion> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BillingAllowancePromotion update(BillingAllowancePromotion billingAllowancePromotion)
    {
        return getPersistence().update(billingAllowancePromotion);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BillingAllowancePromotion update(BillingAllowancePromotion billingAllowancePromotion, ServiceContext serviceContext)
    {
        return getPersistence().update(billingAllowancePromotion, serviceContext);
    }


    /**
     * Returns all the billing allowance promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the billing allowance promotions where companyId = &#63;.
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @return the range of matching billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the billing allowance promotions where companyId =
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<BillingAllowancePromotion> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billing allowance promotions where companyId =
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<BillingAllowancePromotion> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first billing allowance promotion in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing allowance promotion
     * @throws NoSuchBillingAllowancePromotionException if a matching billing allowance
     *             promotion could not be found
     */
    public static BillingAllowancePromotion findByCompanyId_First(long companyId, OrderByComparator<BillingAllowancePromotion> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillingAllowancePromotionException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first billing allowance promotion in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing allowance promotion, or <code>null</code> if a
     *         matching billing allowance promotion could not be found
     */
    public static BillingAllowancePromotion fetchByCompanyId_First(long companyId, OrderByComparator<BillingAllowancePromotion> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last billing allowance promotion in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing allowance promotion
     * @throws NoSuchBillingAllowancePromotionException if a matching billing allowance
     *             promotion could not be found
     */
    public static BillingAllowancePromotion findByCompanyId_Last(long companyId, OrderByComparator<BillingAllowancePromotion> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillingAllowancePromotionException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last billing allowance promotion in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing allowance promotion, or <code>null</code> if a
     *         matching billing allowance promotion could not be found
     */
    public static BillingAllowancePromotion fetchByCompanyId_Last(long companyId, OrderByComparator<BillingAllowancePromotion> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the billing allowance promotions before and after the current billing
     * allowance promotion in the ordered set where companyId = &#63;.
     *
     * @param promotionIndex the primary key of the current billing allowance promotion
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next billing allowance promotion
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    public static BillingAllowancePromotion[] findByCompanyId_PrevAndNext(long promotionIndex, long companyId,
            OrderByComparator<BillingAllowancePromotion> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillingAllowancePromotionException
    {
        return getPersistence().findByCompanyId_PrevAndNext(promotionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the billing allowance promotions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of billing allowance promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billing allowance promotions
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the billing allowance promotion in the entity cache if it is enabled.
     *
     * @param billingAllowancePromotion the billing allowance promotion
     */
    public static void cacheResult(BillingAllowancePromotion billingAllowancePromotion)
    {
        getPersistence().cacheResult(billingAllowancePromotion);
    }


    /**
     * Caches the billing allowance promotions in the entity cache if it is enabled.
     *
     * @param billingAllowancePromotions the billing allowance promotions
     */
    public static void cacheResult(List<BillingAllowancePromotion> billingAllowancePromotions)
    {
        getPersistence().cacheResult(billingAllowancePromotions);
    }


    /**
     * Creates a new billing allowance promotion with the primary key. Does not add the
     * billing allowance promotion to the database.
     *
     * @param promotionIndex the primary key for the new billing allowance promotion
     * @return the new billing allowance promotion
     */
    public static BillingAllowancePromotion create(long promotionIndex)
    {
        return getPersistence().create(promotionIndex);
    }


    /**
     * Removes the billing allowance promotion with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion that was removed
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    public static BillingAllowancePromotion remove(long promotionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillingAllowancePromotionException
    {
        return getPersistence().remove(promotionIndex);
    }


    public static BillingAllowancePromotion updateImpl(BillingAllowancePromotion billingAllowancePromotion)
    {
        return getPersistence().updateImpl(billingAllowancePromotion);
    }


    /**
     * Returns the billing allowance promotion with the primary key or throws a
     * <code>NoSuchBillingAllowancePromotionException</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    public static BillingAllowancePromotion findByPrimaryKey(long promotionIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBillingAllowancePromotionException
    {
        return getPersistence().findByPrimaryKey(promotionIndex);
    }


    /**
     * Returns the billing allowance promotion with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion, or <code>null</code> if a billing
     *         allowance promotion with the primary key could not be found
     */
    public static BillingAllowancePromotion fetchByPrimaryKey(long promotionIndex)
    {
        return getPersistence().fetchByPrimaryKey(promotionIndex);
    }


    /**
     * Returns all the billing allowance promotions.
     *
     * @return the billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the billing allowance promotions.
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @return the range of billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the billing allowance promotions.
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findAll(int start, int end, OrderByComparator<BillingAllowancePromotion> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the billing allowance promotions.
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of billing allowance promotions
     */
    public static List<BillingAllowancePromotion> findAll(int start, int end, OrderByComparator<BillingAllowancePromotion> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the billing allowance promotions from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of billing allowance promotions.
     *
     * @return the number of billing allowance promotions
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BillingAllowancePromotionPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BillingAllowancePromotionPersistence, BillingAllowancePromotionPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BillingAllowancePromotionPersistence.class);
        ServiceTracker<BillingAllowancePromotionPersistence, BillingAllowancePromotionPersistence> serviceTracker = new ServiceTracker<BillingAllowancePromotionPersistence, BillingAllowancePromotionPersistence>(
                bundle.getBundleContext(), BillingAllowancePromotionPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}