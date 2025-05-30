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

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException;
import com.alepo.se.crm.tt.model.TroubleTicketCategory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the trouble ticket category service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketCategoryUtil
 * @generated
 */
@ProviderType
public interface TroubleTicketCategoryPersistence extends BasePersistence<TroubleTicketCategory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TroubleTicketCategoryUtil} to access the trouble ticket category persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @return the matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId);


    /**
     * Returns a range of all the trouble ticket categories where ttApplicableFor = &#63;
     * and companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the trouble ticket categories where ttApplicableFor
     * = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator);


    /**
     * Returns an ordered range of all the trouble ticket categories where ttApplicableFor
     * = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first trouble ticket category in the ordered set where ttApplicableFor
     * = &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public TroubleTicketCategory findByTroubleTicketApplicableFor_First(String ttApplicableFor, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException;


    /**
     * Returns the first trouble ticket category in the ordered set where ttApplicableFor
     * = &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public TroubleTicketCategory fetchByTroubleTicketApplicableFor_First(String ttApplicableFor, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator);


    /**
     * Returns the last trouble ticket category in the ordered set where ttApplicableFor =
     * &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public TroubleTicketCategory findByTroubleTicketApplicableFor_Last(String ttApplicableFor, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException;


    /**
     * Returns the last trouble ticket category in the ordered set where ttApplicableFor =
     * &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public TroubleTicketCategory fetchByTroubleTicketApplicableFor_Last(String ttApplicableFor, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator);


    /**
     * Returns the trouble ticket categories before and after the current trouble ticket
     * category in the ordered set where ttApplicableFor = &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the primary key of the current trouble ticket category
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public TroubleTicketCategory[] findByTroubleTicketApplicableFor_PrevAndNext(long ttCategoryIndex, String ttApplicableFor, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException;


    /**
     * Removes all the trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63; from the database.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     */
    public void removeByTroubleTicketApplicableFor(String ttApplicableFor, long companyId);


    /**
     * Returns the number of trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @return the number of matching trouble ticket categories
     */
    public int countByTroubleTicketApplicableFor(String ttApplicableFor, long companyId);


    /**
     * Returns all the trouble ticket categories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the trouble ticket categories where companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the trouble ticket categories where companyId =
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator);


    /**
     * Returns an ordered range of all the trouble ticket categories where companyId =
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public TroubleTicketCategory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException;


    /**
     * Returns the first trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public TroubleTicketCategory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator);


    /**
     * Returns the last trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public TroubleTicketCategory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException;


    /**
     * Returns the last trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public TroubleTicketCategory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator);


    /**
     * Returns the trouble ticket categories before and after the current trouble ticket
     * category in the ordered set where companyId = &#63;.
     *
     * @param ttCategoryIndex the primary key of the current trouble ticket category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public TroubleTicketCategory[] findByCompanyId_PrevAndNext(long ttCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator) throws NoSuchTroubleTicketCategoryException;


    /**
     * Removes all the trouble ticket categories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of trouble ticket categories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket categories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the trouble ticket category in the entity cache if it is enabled.
     *
     * @param troubleTicketCategory the trouble ticket category
     */
    public void cacheResult(TroubleTicketCategory troubleTicketCategory);


    /**
     * Caches the trouble ticket categories in the entity cache if it is enabled.
     *
     * @param troubleTicketCategories the trouble ticket categories
     */
    public void cacheResult(java.util.List<TroubleTicketCategory> troubleTicketCategories);


    /**
     * Creates a new trouble ticket category with the primary key. Does not add the
     * trouble ticket category to the database.
     *
     * @param ttCategoryIndex the primary key for the new trouble ticket category
     * @return the new trouble ticket category
     */
    public TroubleTicketCategory create(long ttCategoryIndex);


    /**
     * Removes the trouble ticket category with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category that was removed
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public TroubleTicketCategory remove(long ttCategoryIndex) throws NoSuchTroubleTicketCategoryException;


    public TroubleTicketCategory updateImpl(TroubleTicketCategory troubleTicketCategory);


    /**
     * Returns the trouble ticket category with the primary key or throws a
     * <code>NoSuchTroubleTicketCategoryException</code> if it could not be found.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public TroubleTicketCategory findByPrimaryKey(long ttCategoryIndex) throws NoSuchTroubleTicketCategoryException;


    /**
     * Returns the trouble ticket category with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category, or <code>null</code> if a trouble ticket
     *         category with the primary key could not be found
     */
    public TroubleTicketCategory fetchByPrimaryKey(long ttCategoryIndex);


    /**
     * Returns all the trouble ticket categories.
     *
     * @return the trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findAll();


    /**
     * Returns a range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator);


    /**
     * Returns an ordered range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket categories
     */
    public java.util.List<TroubleTicketCategory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketCategory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the trouble ticket categories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of trouble ticket categories.
     *
     * @return the number of trouble ticket categories
     */
    public int countAll();
}