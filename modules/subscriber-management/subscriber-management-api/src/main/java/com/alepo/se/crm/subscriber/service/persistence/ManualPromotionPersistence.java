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

import com.alepo.se.crm.subscriber.exception.NoSuchManualPromotionException;
import com.alepo.se.crm.subscriber.model.ManualPromotion;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the manual promotion service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ManualPromotionUtil
 * @generated
 */
@ProviderType
public interface ManualPromotionPersistence extends BasePersistence<ManualPromotion>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ManualPromotionUtil} to access the manual promotion persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the manual promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching manual promotions
     */
    public java.util.List<ManualPromotion> findByCompanyId(long companyId);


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
    public java.util.List<ManualPromotion> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<ManualPromotion> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator);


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
    public java.util.List<ManualPromotion> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator, boolean useFinderCache);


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
    public ManualPromotion findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator)
            throws NoSuchManualPromotionException;


    /**
     * Returns the first manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching manual promotion, or <code>null</code> if a matching
     *         manual promotion could not be found
     */
    public ManualPromotion fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator);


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
    public ManualPromotion findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator)
            throws NoSuchManualPromotionException;


    /**
     * Returns the last manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching manual promotion, or <code>null</code> if a matching
     *         manual promotion could not be found
     */
    public ManualPromotion fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator);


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
    public ManualPromotion[] findByCompanyId_PrevAndNext(long manualPromotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator) throws NoSuchManualPromotionException;


    /**
     * Removes all the manual promotions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of manual promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching manual promotions
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the manual promotion in the entity cache if it is enabled.
     *
     * @param manualPromotion the manual promotion
     */
    public void cacheResult(ManualPromotion manualPromotion);


    /**
     * Caches the manual promotions in the entity cache if it is enabled.
     *
     * @param manualPromotions the manual promotions
     */
    public void cacheResult(java.util.List<ManualPromotion> manualPromotions);


    /**
     * Creates a new manual promotion with the primary key. Does not add the manual
     * promotion to the database.
     *
     * @param manualPromotionIndex the primary key for the new manual promotion
     * @return the new manual promotion
     */
    public ManualPromotion create(long manualPromotionIndex);


    /**
     * Removes the manual promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion that was removed
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    public ManualPromotion remove(long manualPromotionIndex) throws NoSuchManualPromotionException;


    public ManualPromotion updateImpl(ManualPromotion manualPromotion);


    /**
     * Returns the manual promotion with the primary key or throws a
     * <code>NoSuchManualPromotionException</code> if it could not be found.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    public ManualPromotion findByPrimaryKey(long manualPromotionIndex) throws NoSuchManualPromotionException;


    /**
     * Returns the manual promotion with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion, or <code>null</code> if a manual promotion with the
     *         primary key could not be found
     */
    public ManualPromotion fetchByPrimaryKey(long manualPromotionIndex);


    /**
     * Returns all the manual promotions.
     *
     * @return the manual promotions
     */
    public java.util.List<ManualPromotion> findAll();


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
    public java.util.List<ManualPromotion> findAll(int start, int end);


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
    public java.util.List<ManualPromotion> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator);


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
    public java.util.List<ManualPromotion> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualPromotion> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the manual promotions from the database.
     */
    public void removeAll();


    /**
     * Returns the number of manual promotions.
     *
     * @return the number of manual promotions
     */
    public int countAll();
}