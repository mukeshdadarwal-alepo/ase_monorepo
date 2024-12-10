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

import com.alepo.se.crm.subscriber.exception.NoSuchBillTestUsersException;
import com.alepo.se.crm.subscriber.model.BillTestUsers;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the bill test users service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillTestUsersUtil
 * @generated
 */
@ProviderType
public interface BillTestUsersPersistence extends BasePersistence<BillTestUsers>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BillTestUsersUtil} to access the bill test users persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the bill test userses where billTestTargetIndex = &#63; and companyId =
     * &#63;.
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @return the matching bill test userses
     */
    public java.util.List<BillTestUsers> findByTargetIndex(long billTestTargetIndex, long companyId);


    /**
     * Returns a range of all the bill test userses where billTestTargetIndex = &#63; and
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
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @return the range of matching bill test userses
     */
    public java.util.List<BillTestUsers> findByTargetIndex(long billTestTargetIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bill test userses where billTestTargetIndex =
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
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bill test userses
     */
    public java.util.List<BillTestUsers> findByTargetIndex(long billTestTargetIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator);


    /**
     * Returns an ordered range of all the bill test userses where billTestTargetIndex =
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
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bill test userses
     */
    public java.util.List<BillTestUsers> findByTargetIndex(long billTestTargetIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bill test users in the ordered set where billTestTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test users
     * @throws NoSuchBillTestUsersException if a matching bill test users could not be
     *             found
     */
    public BillTestUsers findByTargetIndex_First(long billTestTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator) throws NoSuchBillTestUsersException;


    /**
     * Returns the first bill test users in the ordered set where billTestTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test users, or <code>null</code> if a matching bill
     *         test users could not be found
     */
    public BillTestUsers fetchByTargetIndex_First(long billTestTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator);


    /**
     * Returns the last bill test users in the ordered set where billTestTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test users
     * @throws NoSuchBillTestUsersException if a matching bill test users could not be
     *             found
     */
    public BillTestUsers findByTargetIndex_Last(long billTestTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator) throws NoSuchBillTestUsersException;


    /**
     * Returns the last bill test users in the ordered set where billTestTargetIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test users, or <code>null</code> if a matching bill
     *         test users could not be found
     */
    public BillTestUsers fetchByTargetIndex_Last(long billTestTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator);


    /**
     * Returns the bill test userses before and after the current bill test users in the
     * ordered set where billTestTargetIndex = &#63; and companyId = &#63;.
     *
     * @param id the primary key of the current bill test users
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bill test users
     * @throws NoSuchBillTestUsersException if a bill test users with the primary key
     *             could not be found
     */
    public BillTestUsers[] findByTargetIndex_PrevAndNext(long id, long billTestTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator) throws NoSuchBillTestUsersException;


    /**
     * Removes all the bill test userses where billTestTargetIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     */
    public void removeByTargetIndex(long billTestTargetIndex, long companyId);


    /**
     * Returns the number of bill test userses where billTestTargetIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billTestTargetIndex the bill test target index
     * @param companyId the company ID
     * @return the number of matching bill test userses
     */
    public int countByTargetIndex(long billTestTargetIndex, long companyId);


    /**
     * Returns the bill test users where billTestTargetIndex = &#63; and userIndex = &#63;
     * and companyId = &#63; or throws a <code>NoSuchBillTestUsersException</code> if it
     * could not be found.
     *
     * @param billTestTargetIndex the bill test target index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching bill test users
     * @throws NoSuchBillTestUsersException if a matching bill test users could not be
     *             found
     */
    public BillTestUsers findByTargetByTargetIndexAndUserIndex(long billTestTargetIndex, long userIndex, long companyId)
            throws NoSuchBillTestUsersException;


    /**
     * Returns the bill test users where billTestTargetIndex = &#63; and userIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param billTestTargetIndex the bill test target index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching bill test users, or <code>null</code> if a matching bill test
     *         users could not be found
     */
    public BillTestUsers fetchByTargetByTargetIndexAndUserIndex(long billTestTargetIndex, long userIndex, long companyId);


    /**
     * Returns the bill test users where billTestTargetIndex = &#63; and userIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param billTestTargetIndex the bill test target index
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bill test users, or <code>null</code> if a matching bill test
     *         users could not be found
     */
    public BillTestUsers fetchByTargetByTargetIndexAndUserIndex(long billTestTargetIndex, long userIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the bill test users where billTestTargetIndex = &#63; and userIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param billTestTargetIndex the bill test target index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the bill test users that was removed
     */
    public BillTestUsers removeByTargetByTargetIndexAndUserIndex(long billTestTargetIndex, long userIndex, long companyId)
            throws NoSuchBillTestUsersException;


    /**
     * Returns the number of bill test userses where billTestTargetIndex = &#63; and
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param billTestTargetIndex the bill test target index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching bill test userses
     */
    public int countByTargetByTargetIndexAndUserIndex(long billTestTargetIndex, long userIndex, long companyId);


    /**
     * Returns all the bill test userses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bill test userses
     */
    public java.util.List<BillTestUsers> findByCompanyId(long companyId);


    /**
     * Returns a range of all the bill test userses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @return the range of matching bill test userses
     */
    public java.util.List<BillTestUsers> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bill test userses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bill test userses
     */
    public java.util.List<BillTestUsers> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator);


    /**
     * Returns an ordered range of all the bill test userses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bill test userses
     */
    public java.util.List<BillTestUsers> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bill test users in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test users
     * @throws NoSuchBillTestUsersException if a matching bill test users could not be
     *             found
     */
    public BillTestUsers findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator)
            throws NoSuchBillTestUsersException;


    /**
     * Returns the first bill test users in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test users, or <code>null</code> if a matching bill
     *         test users could not be found
     */
    public BillTestUsers fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator);


    /**
     * Returns the last bill test users in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test users
     * @throws NoSuchBillTestUsersException if a matching bill test users could not be
     *             found
     */
    public BillTestUsers findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator)
            throws NoSuchBillTestUsersException;


    /**
     * Returns the last bill test users in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test users, or <code>null</code> if a matching bill
     *         test users could not be found
     */
    public BillTestUsers fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator);


    /**
     * Returns the bill test userses before and after the current bill test users in the
     * ordered set where companyId = &#63;.
     *
     * @param id the primary key of the current bill test users
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bill test users
     * @throws NoSuchBillTestUsersException if a bill test users with the primary key
     *             could not be found
     */
    public BillTestUsers[] findByCompanyId_PrevAndNext(long id, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator) throws NoSuchBillTestUsersException;


    /**
     * Removes all the bill test userses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of bill test userses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bill test userses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the bill test users in the entity cache if it is enabled.
     *
     * @param billTestUsers the bill test users
     */
    public void cacheResult(BillTestUsers billTestUsers);


    /**
     * Caches the bill test userses in the entity cache if it is enabled.
     *
     * @param billTestUserses the bill test userses
     */
    public void cacheResult(java.util.List<BillTestUsers> billTestUserses);


    /**
     * Creates a new bill test users with the primary key. Does not add the bill test
     * users to the database.
     *
     * @param id the primary key for the new bill test users
     * @return the new bill test users
     */
    public BillTestUsers create(long id);


    /**
     * Removes the bill test users with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param id the primary key of the bill test users
     * @return the bill test users that was removed
     * @throws NoSuchBillTestUsersException if a bill test users with the primary key
     *             could not be found
     */
    public BillTestUsers remove(long id) throws NoSuchBillTestUsersException;


    public BillTestUsers updateImpl(BillTestUsers billTestUsers);


    /**
     * Returns the bill test users with the primary key or throws a
     * <code>NoSuchBillTestUsersException</code> if it could not be found.
     *
     * @param id the primary key of the bill test users
     * @return the bill test users
     * @throws NoSuchBillTestUsersException if a bill test users with the primary key
     *             could not be found
     */
    public BillTestUsers findByPrimaryKey(long id) throws NoSuchBillTestUsersException;


    /**
     * Returns the bill test users with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param id the primary key of the bill test users
     * @return the bill test users, or <code>null</code> if a bill test users with the
     *         primary key could not be found
     */
    public BillTestUsers fetchByPrimaryKey(long id);


    /**
     * Returns all the bill test userses.
     *
     * @return the bill test userses
     */
    public java.util.List<BillTestUsers> findAll();


    /**
     * Returns a range of all the bill test userses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @return the range of bill test userses
     */
    public java.util.List<BillTestUsers> findAll(int start, int end);


    /**
     * Returns an ordered range of all the bill test userses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bill test userses
     */
    public java.util.List<BillTestUsers> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator);


    /**
     * Returns an ordered range of all the bill test userses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestUsersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test userses
     * @param end the upper bound of the range of bill test userses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bill test userses
     */
    public java.util.List<BillTestUsers> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestUsers> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the bill test userses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of bill test userses.
     *
     * @return the number of bill test userses
     */
    public int countAll();
}