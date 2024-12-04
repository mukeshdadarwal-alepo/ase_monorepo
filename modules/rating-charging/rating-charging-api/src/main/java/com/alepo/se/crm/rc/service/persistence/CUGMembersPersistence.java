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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.exception.NoSuchCUGMembersException;
import com.alepo.se.crm.rc.model.CUGMembers;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the cug members service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CUGMembersUtil
 * @generated
 */
@ProviderType
public interface CUGMembersPersistence extends BasePersistence<CUGMembers>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CUGMembersUtil} to access the cug members persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the cug memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cug memberses
     */
    public java.util.List<CUGMembers> findByCompanyId(long companyId);


    /**
     * Returns a range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of matching cug memberses
     */
    public java.util.List<CUGMembers> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cug memberses
     */
    public java.util.List<CUGMembers> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator);


    /**
     * Returns an ordered range of all the cug memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cug memberses
     */
    public java.util.List<CUGMembers> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug members
     * @throws NoSuchCUGMembersException if a matching cug members could not be found
     */
    public CUGMembers findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator)
            throws NoSuchCUGMembersException;


    /**
     * Returns the first cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug members, or <code>null</code> if a matching cug
     *         members could not be found
     */
    public CUGMembers fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator);


    /**
     * Returns the last cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug members
     * @throws NoSuchCUGMembersException if a matching cug members could not be found
     */
    public CUGMembers findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator)
            throws NoSuchCUGMembersException;


    /**
     * Returns the last cug members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug members, or <code>null</code> if a matching cug
     *         members could not be found
     */
    public CUGMembers fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator);


    /**
     * Returns the cug memberses before and after the current cug members in the ordered
     * set where companyId = &#63;.
     *
     * @param cugMembersPK the primary key of the current cug members
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cug members
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    public CUGMembers[] findByCompanyId_PrevAndNext(CUGMembersPK cugMembersPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator) throws NoSuchCUGMembersException;


    /**
     * Removes all the cug memberses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of cug memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cug memberses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the cug members in the entity cache if it is enabled.
     *
     * @param cugMembers the cug members
     */
    public void cacheResult(CUGMembers cugMembers);


    /**
     * Caches the cug memberses in the entity cache if it is enabled.
     *
     * @param cugMemberses the cug memberses
     */
    public void cacheResult(java.util.List<CUGMembers> cugMemberses);


    /**
     * Creates a new cug members with the primary key. Does not add the cug members to the
     * database.
     *
     * @param cugMembersPK the primary key for the new cug members
     * @return the new cug members
     */
    public CUGMembers create(CUGMembersPK cugMembersPK);


    /**
     * Removes the cug members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members that was removed
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    public CUGMembers remove(CUGMembersPK cugMembersPK) throws NoSuchCUGMembersException;


    public CUGMembers updateImpl(CUGMembers cugMembers);


    /**
     * Returns the cug members with the primary key or throws a
     * <code>NoSuchCUGMembersException</code> if it could not be found.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members
     * @throws NoSuchCUGMembersException if a cug members with the primary key could not
     *             be found
     */
    public CUGMembers findByPrimaryKey(CUGMembersPK cugMembersPK) throws NoSuchCUGMembersException;


    /**
     * Returns the cug members with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param cugMembersPK the primary key of the cug members
     * @return the cug members, or <code>null</code> if a cug members with the primary key
     *         could not be found
     */
    public CUGMembers fetchByPrimaryKey(CUGMembersPK cugMembersPK);


    /**
     * Returns all the cug memberses.
     *
     * @return the cug memberses
     */
    public java.util.List<CUGMembers> findAll();


    /**
     * Returns a range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @return the range of cug memberses
     */
    public java.util.List<CUGMembers> findAll(int start, int end);


    /**
     * Returns an ordered range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cug memberses
     */
    public java.util.List<CUGMembers> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator);


    /**
     * Returns an ordered range of all the cug memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cug memberses
     * @param end the upper bound of the range of cug memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cug memberses
     */
    public java.util.List<CUGMembers> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<CUGMembers> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the cug memberses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of cug memberses.
     *
     * @return the number of cug memberses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}