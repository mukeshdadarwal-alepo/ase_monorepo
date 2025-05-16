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

import com.alepo.se.crm.subscriber.exception.NoSuchBillingAllowancePromotionException;
import com.alepo.se.crm.subscriber.model.BillingAllowancePromotion;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the billing allowance promotion service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillingAllowancePromotionUtil
 * @generated
 */
@ProviderType
public interface BillingAllowancePromotionPersistence extends BasePersistence<BillingAllowancePromotion>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BillingAllowancePromotionUtil} to access the billing allowance promotion
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the billing allowance promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billing allowance promotions
     */
    public java.util.List<BillingAllowancePromotion> findByCompanyId(long companyId);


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
    public java.util.List<BillingAllowancePromotion> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<BillingAllowancePromotion> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator);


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
    public java.util.List<BillingAllowancePromotion> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator, boolean useFinderCache);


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
    public BillingAllowancePromotion findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator)
            throws NoSuchBillingAllowancePromotionException;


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
    public BillingAllowancePromotion fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator);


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
    public BillingAllowancePromotion findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator)
            throws NoSuchBillingAllowancePromotionException;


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
    public BillingAllowancePromotion fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator);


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
    public BillingAllowancePromotion[] findByCompanyId_PrevAndNext(long promotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator)
            throws NoSuchBillingAllowancePromotionException;


    /**
     * Removes all the billing allowance promotions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of billing allowance promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billing allowance promotions
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the billing allowance promotion in the entity cache if it is enabled.
     *
     * @param billingAllowancePromotion the billing allowance promotion
     */
    public void cacheResult(BillingAllowancePromotion billingAllowancePromotion);


    /**
     * Caches the billing allowance promotions in the entity cache if it is enabled.
     *
     * @param billingAllowancePromotions the billing allowance promotions
     */
    public void cacheResult(java.util.List<BillingAllowancePromotion> billingAllowancePromotions);


    /**
     * Creates a new billing allowance promotion with the primary key. Does not add the
     * billing allowance promotion to the database.
     *
     * @param promotionIndex the primary key for the new billing allowance promotion
     * @return the new billing allowance promotion
     */
    public BillingAllowancePromotion create(long promotionIndex);


    /**
     * Removes the billing allowance promotion with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion that was removed
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    public BillingAllowancePromotion remove(long promotionIndex) throws NoSuchBillingAllowancePromotionException;


    public BillingAllowancePromotion updateImpl(BillingAllowancePromotion billingAllowancePromotion);


    /**
     * Returns the billing allowance promotion with the primary key or throws a
     * <code>NoSuchBillingAllowancePromotionException</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    public BillingAllowancePromotion findByPrimaryKey(long promotionIndex) throws NoSuchBillingAllowancePromotionException;


    /**
     * Returns the billing allowance promotion with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion, or <code>null</code> if a billing
     *         allowance promotion with the primary key could not be found
     */
    public BillingAllowancePromotion fetchByPrimaryKey(long promotionIndex);


    /**
     * Returns all the billing allowance promotions.
     *
     * @return the billing allowance promotions
     */
    public java.util.List<BillingAllowancePromotion> findAll();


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
    public java.util.List<BillingAllowancePromotion> findAll(int start, int end);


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
    public java.util.List<BillingAllowancePromotion> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator);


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
    public java.util.List<BillingAllowancePromotion> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillingAllowancePromotion> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the billing allowance promotions from the database.
     */
    public void removeAll();


    /**
     * Returns the number of billing allowance promotions.
     *
     * @return the number of billing allowance promotions
     */
    public int countAll();
}