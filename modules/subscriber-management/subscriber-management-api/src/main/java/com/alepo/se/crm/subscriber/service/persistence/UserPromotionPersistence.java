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

import com.alepo.se.crm.subscriber.exception.NoSuchUserPromotionException;
import com.alepo.se.crm.subscriber.model.UserPromotion;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the user promotion service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see UserPromotionUtil
 * @generated
 */
@ProviderType
public interface UserPromotionPersistence extends BasePersistence<UserPromotion>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * UserPromotionUtil} to access the user promotion persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the user promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user promotions
     */
    public java.util.List<UserPromotion> findByCompanyId(long companyId);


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
    public java.util.List<UserPromotion> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<UserPromotion> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator);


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
    public java.util.List<UserPromotion> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator, boolean useFinderCache);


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
    public UserPromotion findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator)
            throws NoSuchUserPromotionException;


    /**
     * Returns the first user promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user promotion, or <code>null</code> if a matching user
     *         promotion could not be found
     */
    public UserPromotion fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator);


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
    public UserPromotion findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator)
            throws NoSuchUserPromotionException;


    /**
     * Returns the last user promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user promotion, or <code>null</code> if a matching user
     *         promotion could not be found
     */
    public UserPromotion fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator);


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
    public UserPromotion[] findByCompanyId_PrevAndNext(long userPromotionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator) throws NoSuchUserPromotionException;


    /**
     * Removes all the user promotions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of user promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user promotions
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the user promotion in the entity cache if it is enabled.
     *
     * @param userPromotion the user promotion
     */
    public void cacheResult(UserPromotion userPromotion);


    /**
     * Caches the user promotions in the entity cache if it is enabled.
     *
     * @param userPromotions the user promotions
     */
    public void cacheResult(java.util.List<UserPromotion> userPromotions);


    /**
     * Creates a new user promotion with the primary key. Does not add the user promotion
     * to the database.
     *
     * @param userPromotionIndex the primary key for the new user promotion
     * @return the new user promotion
     */
    public UserPromotion create(long userPromotionIndex);


    /**
     * Removes the user promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion that was removed
     * @throws NoSuchUserPromotionException if a user promotion with the primary key could
     *             not be found
     */
    public UserPromotion remove(long userPromotionIndex) throws NoSuchUserPromotionException;


    public UserPromotion updateImpl(UserPromotion userPromotion);


    /**
     * Returns the user promotion with the primary key or throws a
     * <code>NoSuchUserPromotionException</code> if it could not be found.
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion
     * @throws NoSuchUserPromotionException if a user promotion with the primary key could
     *             not be found
     */
    public UserPromotion findByPrimaryKey(long userPromotionIndex) throws NoSuchUserPromotionException;


    /**
     * Returns the user promotion with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param userPromotionIndex the primary key of the user promotion
     * @return the user promotion, or <code>null</code> if a user promotion with the
     *         primary key could not be found
     */
    public UserPromotion fetchByPrimaryKey(long userPromotionIndex);


    /**
     * Returns all the user promotions.
     *
     * @return the user promotions
     */
    public java.util.List<UserPromotion> findAll();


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
    public java.util.List<UserPromotion> findAll(int start, int end);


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
    public java.util.List<UserPromotion> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator);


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
    public java.util.List<UserPromotion> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<UserPromotion> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the user promotions from the database.
     */
    public void removeAll();


    /**
     * Returns the number of user promotions.
     *
     * @return the number of user promotions
     */
    public int countAll();
}