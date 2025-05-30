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
package com.alepo.se.crm.tt.service.persistence;

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the trouble ticket subcategory service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketSubcategoryUtil
 * @generated
 */
@ProviderType
public interface TroubleTicketSubcategoryPersistence extends BasePersistence<TroubleTicketSubcategory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TroubleTicketSubcategoryUtil} to access the trouble ticket subcategory persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTroubleTicketSubcategoryException</code> if it could not be found.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the matching trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a matching trouble ticket
     *             subcategory could not be found
     */
    public TroubleTicketSubcategory findByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex, long companyId)
            throws NoSuchTroubleTicketSubcategoryException;


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the matching trouble ticket subcategory, or <code>null</code> if a matching
     *         trouble ticket subcategory could not be found
     */
    public TroubleTicketSubcategory fetchByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            long companyId);


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching trouble ticket subcategory, or <code>null</code> if a matching
     *         trouble ticket subcategory could not be found
     */
    public TroubleTicketSubcategory fetchByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            long companyId, boolean useFinderCache);


    /**
     * Removes the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; from the database.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the trouble ticket subcategory that was removed
     */
    public TroubleTicketSubcategory removeByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            long companyId) throws NoSuchTroubleTicketSubcategoryException;


    /**
     * Returns the number of trouble ticket subcategories where ttSubcategoryName = &#63;
     * and ttCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the number of matching trouble ticket subcategories
     */
    public int countByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex, long companyId);


    /**
     * Returns all the trouble ticket subcategories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the trouble ticket subcategories where companyId = &#63;.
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @return the range of matching trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the trouble ticket subcategories where companyId =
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator);


    /**
     * Returns an ordered range of all the trouble ticket subcategories where companyId =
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a matching trouble ticket
     *             subcategory could not be found
     */
    public TroubleTicketSubcategory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator)
            throws NoSuchTroubleTicketSubcategoryException;


    /**
     * Returns the first trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket subcategory, or <code>null</code> if a
     *         matching trouble ticket subcategory could not be found
     */
    public TroubleTicketSubcategory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator);


    /**
     * Returns the last trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a matching trouble ticket
     *             subcategory could not be found
     */
    public TroubleTicketSubcategory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator)
            throws NoSuchTroubleTicketSubcategoryException;


    /**
     * Returns the last trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket subcategory, or <code>null</code> if a
     *         matching trouble ticket subcategory could not be found
     */
    public TroubleTicketSubcategory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator);


    /**
     * Returns the trouble ticket subcategories before and after the current trouble
     * ticket subcategory in the ordered set where companyId = &#63;.
     *
     * @param ttSubcategoryIndex the primary key of the current trouble ticket subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    public TroubleTicketSubcategory[] findByCompanyId_PrevAndNext(long ttSubcategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator)
            throws NoSuchTroubleTicketSubcategoryException;


    /**
     * Removes all the trouble ticket subcategories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of trouble ticket subcategories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket subcategories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the trouble ticket subcategory in the entity cache if it is enabled.
     *
     * @param troubleTicketSubcategory the trouble ticket subcategory
     */
    public void cacheResult(TroubleTicketSubcategory troubleTicketSubcategory);


    /**
     * Caches the trouble ticket subcategories in the entity cache if it is enabled.
     *
     * @param troubleTicketSubcategories the trouble ticket subcategories
     */
    public void cacheResult(java.util.List<TroubleTicketSubcategory> troubleTicketSubcategories);


    /**
     * Creates a new trouble ticket subcategory with the primary key. Does not add the
     * trouble ticket subcategory to the database.
     *
     * @param ttSubcategoryIndex the primary key for the new trouble ticket subcategory
     * @return the new trouble ticket subcategory
     */
    public TroubleTicketSubcategory create(long ttSubcategoryIndex);


    /**
     * Removes the trouble ticket subcategory with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory that was removed
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    public TroubleTicketSubcategory remove(long ttSubcategoryIndex) throws NoSuchTroubleTicketSubcategoryException;


    public TroubleTicketSubcategory updateImpl(TroubleTicketSubcategory troubleTicketSubcategory);


    /**
     * Returns the trouble ticket subcategory with the primary key or throws a
     * <code>NoSuchTroubleTicketSubcategoryException</code> if it could not be found.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    public TroubleTicketSubcategory findByPrimaryKey(long ttSubcategoryIndex) throws NoSuchTroubleTicketSubcategoryException;


    /**
     * Returns the trouble ticket subcategory with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory, or <code>null</code> if a trouble ticket
     *         subcategory with the primary key could not be found
     */
    public TroubleTicketSubcategory fetchByPrimaryKey(long ttSubcategoryIndex);


    /**
     * Returns all the trouble ticket subcategories.
     *
     * @return the trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findAll();


    /**
     * Returns a range of all the trouble ticket subcategories.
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @return the range of trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the trouble ticket subcategories.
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator);


    /**
     * Returns an ordered range of all the trouble ticket subcategories.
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
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket subcategories
     */
    public java.util.List<TroubleTicketSubcategory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketSubcategory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the trouble ticket subcategories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of trouble ticket subcategories.
     *
     * @return the number of trouble ticket subcategories
     */
    public int countAll();
}