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

import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;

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
 * The persistence utility for the payment promotion policy detail service. This utility
 * wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PaymentPromotionPolicyDetailPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PaymentPromotionPolicyDetailPersistence
 * @generated
 */
public class PaymentPromotionPolicyDetailUtil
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
    public static void clearCache(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        getPersistence().clearCache(paymentPromotionPolicyDetail);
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
    public static Map<Serializable, PaymentPromotionPolicyDetail> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PaymentPromotionPolicyDetail> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PaymentPromotionPolicyDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PaymentPromotionPolicyDetail> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PaymentPromotionPolicyDetail update(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return getPersistence().update(paymentPromotionPolicyDetail);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PaymentPromotionPolicyDetail update(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail, ServiceContext serviceContext)
    {
        return getPersistence().update(paymentPromotionPolicyDetail, serviceContext);
    }


    /**
     * Returns all the payment promotion policy details where promotionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId)
    {
        return getPersistence().findByPromotionIndex(promotionIndex, companyId);
    }


    /**
     * Returns a range of all the payment promotion policy details where promotionIndex =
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
     * include the default ORDER BY logic from
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPromotionIndex(promotionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
     * promotionIndex = &#63; and companyId = &#63;.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().findByPromotionIndex(promotionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
     * promotionIndex = &#63; and companyId = &#63;.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPromotionIndex(promotionIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail findByPromotionIndex_First(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByPromotionIndex_First(promotionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail fetchByPromotionIndex_First(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByPromotionIndex_First(promotionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail findByPromotionIndex_Last(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByPromotionIndex_Last(promotionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail fetchByPromotionIndex_Last(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByPromotionIndex_Last(promotionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the payment promotion policy details before and after the current payment
     * promotion policy detail in the ordered set where promotionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param promotionDetailIndex the primary key of the current payment promotion policy
     *            detail
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public static PaymentPromotionPolicyDetail[] findByPromotionIndex_PrevAndNext(long promotionDetailIndex, long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByPromotionIndex_PrevAndNext(promotionDetailIndex, promotionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the payment promotion policy details where promotionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     */
    public static void removeByPromotionIndex(long promotionIndex, long companyId)
    {
        getPersistence().removeByPromotionIndex(promotionIndex, companyId);
    }


    /**
     * Returns the number of payment promotion policy details where promotionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    public static int countByPromotionIndex(long promotionIndex, long companyId)
    {
        return getPersistence().countByPromotionIndex(promotionIndex, companyId);
    }


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPaymentPromotionPolicyDetailException</code> if it could not be found.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail findByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId);
    }


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy detail, or <code>null</code> if a
     *         matching payment promotion policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail fetchByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
    {
        return getPersistence().fetchByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId);
    }


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment promotion policy detail, or <code>null</code> if a
     *         matching payment promotion policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail fetchByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId, useFinderCache);
    }


    /**
     * Removes the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the payment promotion policy detail that was removed
     */
    public static PaymentPromotionPolicyDetail removeByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().removeByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId);
    }


    /**
     * Returns the number of payment promotion policy details where promotionDetailIndex =
     * &#63; and promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    public static int countByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
    {
        return getPersistence().countByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId);
    }


    /**
     * Returns all the payment promotion policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the payment promotion policy details where companyId =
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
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
     * include the default ORDER BY logic from
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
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
     * include the default ORDER BY logic from
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail findByCompanyId_First(long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail fetchByCompanyId_First(long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail findByCompanyId_Last(long companyId, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    public static PaymentPromotionPolicyDetail fetchByCompanyId_Last(long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the payment promotion policy details before and after the current payment
     * promotion policy detail in the ordered set where companyId = &#63;.
     *
     * @param promotionDetailIndex the primary key of the current payment promotion policy
     *            detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public static PaymentPromotionPolicyDetail[] findByCompanyId_PrevAndNext(long promotionDetailIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByCompanyId_PrevAndNext(promotionDetailIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the payment promotion policy details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of payment promotion policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the payment promotion policy detail in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     */
    public static void cacheResult(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        getPersistence().cacheResult(paymentPromotionPolicyDetail);
    }


    /**
     * Caches the payment promotion policy details in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicyDetails the payment promotion policy details
     */
    public static void cacheResult(List<PaymentPromotionPolicyDetail> paymentPromotionPolicyDetails)
    {
        getPersistence().cacheResult(paymentPromotionPolicyDetails);
    }


    /**
     * Creates a new payment promotion policy detail with the primary key. Does not add
     * the payment promotion policy detail to the database.
     *
     * @param promotionDetailIndex the primary key for the new payment promotion policy
     *            detail
     * @return the new payment promotion policy detail
     */
    public static PaymentPromotionPolicyDetail create(long promotionDetailIndex)
    {
        return getPersistence().create(promotionDetailIndex);
    }


    /**
     * Removes the payment promotion policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public static PaymentPromotionPolicyDetail remove(long promotionDetailIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().remove(promotionDetailIndex);
    }


    public static PaymentPromotionPolicyDetail updateImpl(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        return getPersistence().updateImpl(paymentPromotionPolicyDetail);
    }


    /**
     * Returns the payment promotion policy detail with the primary key or throws a
     * <code>NoSuchPaymentPromotionPolicyDetailException</code> if it could not be found.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    public static PaymentPromotionPolicyDetail findByPrimaryKey(long promotionDetailIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException
    {
        return getPersistence().findByPrimaryKey(promotionDetailIndex);
    }


    /**
     * Returns the payment promotion policy detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail, or <code>null</code> if a payment
     *         promotion policy detail with the primary key could not be found
     */
    public static PaymentPromotionPolicyDetail fetchByPrimaryKey(long promotionDetailIndex)
    {
        return getPersistence().fetchByPrimaryKey(promotionDetailIndex);
    }


    /**
     * Returns all the payment promotion policy details.
     *
     * @return the payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment promotion policy details
     */
    public static List<PaymentPromotionPolicyDetail> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the payment promotion policy details from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of payment promotion policy details.
     *
     * @return the number of payment promotion policy details
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PaymentPromotionPolicyDetailPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PaymentPromotionPolicyDetailPersistence, PaymentPromotionPolicyDetailPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PaymentPromotionPolicyDetailPersistence.class);
        ServiceTracker<PaymentPromotionPolicyDetailPersistence, PaymentPromotionPolicyDetailPersistence> serviceTracker = new ServiceTracker<PaymentPromotionPolicyDetailPersistence, PaymentPromotionPolicyDetailPersistence>(
                bundle.getBundleContext(), PaymentPromotionPolicyDetailPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}