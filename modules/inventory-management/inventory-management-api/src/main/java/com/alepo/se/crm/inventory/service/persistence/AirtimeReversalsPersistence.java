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
package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException;
import com.alepo.se.crm.inventory.model.AirtimeReversals;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the airtime reversals service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeReversalsUtil
 * @generated
 */
@ProviderType
public interface AirtimeReversalsPersistence extends BasePersistence<AirtimeReversals>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AirtimeReversalsUtil} to access the airtime reversals persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the airtime reversalses where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId);


    /**
     * Returns a range of all the airtime reversalses where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the airtime reversalses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator);


    /**
     * Returns an ordered range of all the airtime reversalses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public AirtimeReversals findByaffiliateIndex_First(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator) throws NoSuchAirtimeReversalsException;


    /**
     * Returns the first airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public AirtimeReversals fetchByaffiliateIndex_First(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator);


    /**
     * Returns the last airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public AirtimeReversals findByaffiliateIndex_Last(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator) throws NoSuchAirtimeReversalsException;


    /**
     * Returns the last airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public AirtimeReversals fetchByaffiliateIndex_Last(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator);


    /**
     * Returns the airtime reversalses before and after the current airtime reversals in
     * the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param airtimeReversalIndex the primary key of the current airtime reversals
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public AirtimeReversals[] findByaffiliateIndex_PrevAndNext(long airtimeReversalIndex, long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator) throws NoSuchAirtimeReversalsException;


    /**
     * Removes all the airtime reversalses where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public void removeByaffiliateIndex(long affiliateIndex, long companyId);


    /**
     * Returns the number of airtime reversalses where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    public int countByaffiliateIndex(long affiliateIndex, long companyId);


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or throws a <code>NoSuchAirtimeReversalsException</code> if it could not be
     * found.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public AirtimeReversals findBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId) throws NoSuchAirtimeReversalsException;


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the matching airtime reversals, or <code>null</code> if a matching airtime
     *         reversals could not be found
     */
    public AirtimeReversals fetchBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId);


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching airtime reversals, or <code>null</code> if a matching airtime
     *         reversals could not be found
     */
    public AirtimeReversals fetchBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the airtime reversals that was removed
     */
    public AirtimeReversals removeBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId) throws NoSuchAirtimeReversalsException;


    /**
     * Returns the number of airtime reversalses where dispatchOrderDetailIndex = &#63;
     * and companyId = &#63;.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    public int countBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId);


    /**
     * Returns all the airtime reversalses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByCompanyId(long companyId);


    /**
     * Returns a range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator);


    /**
     * Returns an ordered range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime reversalses
     */
    public java.util.List<AirtimeReversals> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public AirtimeReversals findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator) throws NoSuchAirtimeReversalsException;


    /**
     * Returns the first airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public AirtimeReversals fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator);


    /**
     * Returns the last airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public AirtimeReversals findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator)
            throws NoSuchAirtimeReversalsException;


    /**
     * Returns the last airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public AirtimeReversals fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator);


    /**
     * Returns the airtime reversalses before and after the current airtime reversals in
     * the ordered set where companyId = &#63;.
     *
     * @param airtimeReversalIndex the primary key of the current airtime reversals
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public AirtimeReversals[] findByCompanyId_PrevAndNext(long airtimeReversalIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator) throws NoSuchAirtimeReversalsException;


    /**
     * Removes all the airtime reversalses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of airtime reversalses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the airtime reversals in the entity cache if it is enabled.
     *
     * @param airtimeReversals the airtime reversals
     */
    public void cacheResult(AirtimeReversals airtimeReversals);


    /**
     * Caches the airtime reversalses in the entity cache if it is enabled.
     *
     * @param airtimeReversalses the airtime reversalses
     */
    public void cacheResult(java.util.List<AirtimeReversals> airtimeReversalses);


    /**
     * Creates a new airtime reversals with the primary key. Does not add the airtime
     * reversals to the database.
     *
     * @param airtimeReversalIndex the primary key for the new airtime reversals
     * @return the new airtime reversals
     */
    public AirtimeReversals create(long airtimeReversalIndex);


    /**
     * Removes the airtime reversals with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals that was removed
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public AirtimeReversals remove(long airtimeReversalIndex) throws NoSuchAirtimeReversalsException;


    public AirtimeReversals updateImpl(AirtimeReversals airtimeReversals);


    /**
     * Returns the airtime reversals with the primary key or throws a
     * <code>NoSuchAirtimeReversalsException</code> if it could not be found.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public AirtimeReversals findByPrimaryKey(long airtimeReversalIndex) throws NoSuchAirtimeReversalsException;


    /**
     * Returns the airtime reversals with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals, or <code>null</code> if a airtime reversals with the
     *         primary key could not be found
     */
    public AirtimeReversals fetchByPrimaryKey(long airtimeReversalIndex);


    /**
     * Returns all the airtime reversalses.
     *
     * @return the airtime reversalses
     */
    public java.util.List<AirtimeReversals> findAll();


    /**
     * Returns a range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of airtime reversalses
     */
    public java.util.List<AirtimeReversals> findAll(int start, int end);


    /**
     * Returns an ordered range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of airtime reversalses
     */
    public java.util.List<AirtimeReversals> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator);


    /**
     * Returns an ordered range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of airtime reversalses
     */
    public java.util.List<AirtimeReversals> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeReversals> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the airtime reversalses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of airtime reversalses.
     *
     * @return the number of airtime reversalses
     */
    public int countAll();
}