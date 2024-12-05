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

import com.alepo.se.crm.pc.exception.NoSuchPromotionalOfferException;
import com.alepo.se.crm.pc.model.PromotionalOffer;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the promotional offer service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalOfferUtil
 * @generated
 */
@ProviderType
public interface PromotionalOfferPersistence extends BasePersistence<PromotionalOffer>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PromotionalOfferUtil} to access the promotional offer persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the promotional offers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching promotional offers
     */
    public java.util.List<PromotionalOffer> findByCompanyId(long companyId);


    /**
     * Returns a range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @return the range of matching promotional offers
     */
    public java.util.List<PromotionalOffer> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching promotional offers
     */
    public java.util.List<PromotionalOffer> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator);


    /**
     * Returns an ordered range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching promotional offers
     */
    public java.util.List<PromotionalOffer> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional offer
     * @throws NoSuchPromotionalOfferException if a matching promotional offer could not
     *             be found
     */
    public PromotionalOffer findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator) throws NoSuchPromotionalOfferException;


    /**
     * Returns the first promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional offer, or <code>null</code> if a matching
     *         promotional offer could not be found
     */
    public PromotionalOffer fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator);


    /**
     * Returns the last promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional offer
     * @throws NoSuchPromotionalOfferException if a matching promotional offer could not
     *             be found
     */
    public PromotionalOffer findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator)
            throws NoSuchPromotionalOfferException;


    /**
     * Returns the last promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional offer, or <code>null</code> if a matching
     *         promotional offer could not be found
     */
    public PromotionalOffer fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator);


    /**
     * Returns the promotional offers before and after the current promotional offer in
     * the ordered set where companyId = &#63;.
     *
     * @param promotionalOfferIndex the primary key of the current promotional offer
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next promotional offer
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    public PromotionalOffer[] findByCompanyId_PrevAndNext(long promotionalOfferIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator) throws NoSuchPromotionalOfferException;


    /**
     * Removes all the promotional offers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of promotional offers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching promotional offers
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the promotional offer in the entity cache if it is enabled.
     *
     * @param promotionalOffer the promotional offer
     */
    public void cacheResult(PromotionalOffer promotionalOffer);


    /**
     * Caches the promotional offers in the entity cache if it is enabled.
     *
     * @param promotionalOffers the promotional offers
     */
    public void cacheResult(java.util.List<PromotionalOffer> promotionalOffers);


    /**
     * Creates a new promotional offer with the primary key. Does not add the promotional
     * offer to the database.
     *
     * @param promotionalOfferIndex the primary key for the new promotional offer
     * @return the new promotional offer
     */
    public PromotionalOffer create(long promotionalOfferIndex);


    /**
     * Removes the promotional offer with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer that was removed
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    public PromotionalOffer remove(long promotionalOfferIndex) throws NoSuchPromotionalOfferException;


    public PromotionalOffer updateImpl(PromotionalOffer promotionalOffer);


    /**
     * Returns the promotional offer with the primary key or throws a
     * <code>NoSuchPromotionalOfferException</code> if it could not be found.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    public PromotionalOffer findByPrimaryKey(long promotionalOfferIndex) throws NoSuchPromotionalOfferException;


    /**
     * Returns the promotional offer with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer, or <code>null</code> if a promotional offer with the
     *         primary key could not be found
     */
    public PromotionalOffer fetchByPrimaryKey(long promotionalOfferIndex);


    /**
     * Returns all the promotional offers.
     *
     * @return the promotional offers
     */
    public java.util.List<PromotionalOffer> findAll();


    /**
     * Returns a range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @return the range of promotional offers
     */
    public java.util.List<PromotionalOffer> findAll(int start, int end);


    /**
     * Returns an ordered range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of promotional offers
     */
    public java.util.List<PromotionalOffer> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator);


    /**
     * Returns an ordered range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of promotional offers
     */
    public java.util.List<PromotionalOffer> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalOffer> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the promotional offers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of promotional offers.
     *
     * @return the number of promotional offers
     */
    public int countAll();
}