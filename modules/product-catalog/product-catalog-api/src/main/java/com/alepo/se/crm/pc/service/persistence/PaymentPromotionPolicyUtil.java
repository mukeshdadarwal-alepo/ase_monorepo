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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;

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
 * The persistence utility for the payment promotion policy service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PaymentPromotionPolicyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyPersistence
 * @generated
 */
public class PaymentPromotionPolicyUtil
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
    public static void clearCache(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        getPersistence().clearCache(paymentPromotionPolicy);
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
    public static Map<Serializable, PaymentPromotionPolicy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PaymentPromotionPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PaymentPromotionPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PaymentPromotionPolicy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PaymentPromotionPolicy update(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return getPersistence().update(paymentPromotionPolicy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PaymentPromotionPolicy update(PaymentPromotionPolicy paymentPromotionPolicy, ServiceContext serviceContext)
    {
        return getPersistence().update(paymentPromotionPolicy, serviceContext);
    }


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or throws a <code>NoSuchPaymentPromotionPolicyException</code> if it could
     * not be found.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    public static PaymentPromotionPolicy findByPaymentMethod(long paymentMethod, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException
    {
        return getPersistence().findByPaymentMethod(paymentMethod, companyId);
    }


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the matching payment promotion policy, or <code>null</code> if a matching
     *         payment promotion policy could not be found
     */
    public static PaymentPromotionPolicy fetchByPaymentMethod(long paymentMethod, long companyId)
    {
        return getPersistence().fetchByPaymentMethod(paymentMethod, companyId);
    }


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment promotion policy, or <code>null</code> if a matching
     *         payment promotion policy could not be found
     */
    public static PaymentPromotionPolicy fetchByPaymentMethod(long paymentMethod, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByPaymentMethod(paymentMethod, companyId, useFinderCache);
    }


    /**
     * Removes the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; from the database.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the payment promotion policy that was removed
     */
    public static PaymentPromotionPolicy removeByPaymentMethod(long paymentMethod, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException
    {
        return getPersistence().removeByPaymentMethod(paymentMethod, companyId);
    }


    /**
     * Returns the number of payment promotion policies where paymentMethod = &#63; and
     * companyId = &#63;.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the number of matching payment promotion policies
     */
    public static int countByPaymentMethod(long paymentMethod, long companyId)
    {
        return getPersistence().countByPaymentMethod(paymentMethod, companyId);
    }


    /**
     * Returns all the payment promotion policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the payment promotion policies where companyId = &#63;.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @return the range of matching payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the payment promotion policies where companyId =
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment promotion policies where companyId =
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    public static PaymentPromotionPolicy findByCompanyId_First(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy, or <code>null</code> if a
     *         matching payment promotion policy could not be found
     */
    public static PaymentPromotionPolicy fetchByCompanyId_First(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    public static PaymentPromotionPolicy findByCompanyId_Last(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy, or <code>null</code> if a
     *         matching payment promotion policy could not be found
     */
    public static PaymentPromotionPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the payment promotion policies before and after the current payment
     * promotion policy in the ordered set where companyId = &#63;.
     *
     * @param promotionIndex the primary key of the current payment promotion policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    public static PaymentPromotionPolicy[] findByCompanyId_PrevAndNext(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(promotionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the payment promotion policies where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of payment promotion policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment promotion policies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the payment promotion policy in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicy the payment promotion policy
     */
    public static void cacheResult(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        getPersistence().cacheResult(paymentPromotionPolicy);
    }


    /**
     * Caches the payment promotion policies in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicies the payment promotion policies
     */
    public static void cacheResult(List<PaymentPromotionPolicy> paymentPromotionPolicies)
    {
        getPersistence().cacheResult(paymentPromotionPolicies);
    }


    /**
     * Creates a new payment promotion policy with the primary key. Does not add the
     * payment promotion policy to the database.
     *
     * @param promotionIndex the primary key for the new payment promotion policy
     * @return the new payment promotion policy
     */
    public static PaymentPromotionPolicy create(long promotionIndex)
    {
        return getPersistence().create(promotionIndex);
    }


    /**
     * Removes the payment promotion policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy that was removed
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    public static PaymentPromotionPolicy remove(long promotionIndex) throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException
    {
        return getPersistence().remove(promotionIndex);
    }


    public static PaymentPromotionPolicy updateImpl(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        return getPersistence().updateImpl(paymentPromotionPolicy);
    }


    /**
     * Returns the payment promotion policy with the primary key or throws a
     * <code>NoSuchPaymentPromotionPolicyException</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    public static PaymentPromotionPolicy findByPrimaryKey(long promotionIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException
    {
        return getPersistence().findByPrimaryKey(promotionIndex);
    }


    /**
     * Returns the payment promotion policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy, or <code>null</code> if a payment promotion
     *         policy with the primary key could not be found
     */
    public static PaymentPromotionPolicy fetchByPrimaryKey(long promotionIndex)
    {
        return getPersistence().fetchByPrimaryKey(promotionIndex);
    }


    /**
     * Returns all the payment promotion policies.
     *
     * @return the payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @return the range of payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment promotion policies
     */
    public static List<PaymentPromotionPolicy> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the payment promotion policies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of payment promotion policies.
     *
     * @return the number of payment promotion policies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PaymentPromotionPolicyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PaymentPromotionPolicyPersistence, PaymentPromotionPolicyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PaymentPromotionPolicyPersistence.class);
        ServiceTracker<PaymentPromotionPolicyPersistence, PaymentPromotionPolicyPersistence> serviceTracker = new ServiceTracker<PaymentPromotionPolicyPersistence, PaymentPromotionPolicyPersistence>(
                bundle.getBundleContext(), PaymentPromotionPolicyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}