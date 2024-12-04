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

import com.alepo.se.crm.rc.exception.NoSuchPLPMembersException;
import com.alepo.se.crm.rc.model.PLPMembers;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the plp members service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PLPMembersUtil
 * @generated
 */
@ProviderType
public interface PLPMembersPersistence extends BasePersistence<PLPMembers>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PLPMembersUtil} to access the plp members persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the plp memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plp memberses
     */
    public java.util.List<PLPMembers> findByCompanyId(long companyId);


    /**
     * Returns a range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @return the range of matching plp memberses
     */
    public java.util.List<PLPMembers> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plp memberses
     */
    public java.util.List<PLPMembers> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator);


    /**
     * Returns an ordered range of all the plp memberses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plp memberses
     */
    public java.util.List<PLPMembers> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plp members
     * @throws NoSuchPLPMembersException if a matching plp members could not be found
     */
    public PLPMembers findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator)
            throws NoSuchPLPMembersException;


    /**
     * Returns the first plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plp members, or <code>null</code> if a matching plp
     *         members could not be found
     */
    public PLPMembers fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator);


    /**
     * Returns the last plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plp members
     * @throws NoSuchPLPMembersException if a matching plp members could not be found
     */
    public PLPMembers findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator)
            throws NoSuchPLPMembersException;


    /**
     * Returns the last plp members in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plp members, or <code>null</code> if a matching plp
     *         members could not be found
     */
    public PLPMembers fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator);


    /**
     * Returns the plp memberses before and after the current plp members in the ordered
     * set where companyId = &#63;.
     *
     * @param plpMembersPK the primary key of the current plp members
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plp members
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    public PLPMembers[] findByCompanyId_PrevAndNext(PLPMembersPK plpMembersPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator) throws NoSuchPLPMembersException;


    /**
     * Removes all the plp memberses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of plp memberses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plp memberses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the plp members in the entity cache if it is enabled.
     *
     * @param plpMembers the plp members
     */
    public void cacheResult(PLPMembers plpMembers);


    /**
     * Caches the plp memberses in the entity cache if it is enabled.
     *
     * @param plpMemberses the plp memberses
     */
    public void cacheResult(java.util.List<PLPMembers> plpMemberses);


    /**
     * Creates a new plp members with the primary key. Does not add the plp members to the
     * database.
     *
     * @param plpMembersPK the primary key for the new plp members
     * @return the new plp members
     */
    public PLPMembers create(PLPMembersPK plpMembersPK);


    /**
     * Removes the plp members with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members that was removed
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    public PLPMembers remove(PLPMembersPK plpMembersPK) throws NoSuchPLPMembersException;


    public PLPMembers updateImpl(PLPMembers plpMembers);


    /**
     * Returns the plp members with the primary key or throws a
     * <code>NoSuchPLPMembersException</code> if it could not be found.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members
     * @throws NoSuchPLPMembersException if a plp members with the primary key could not
     *             be found
     */
    public PLPMembers findByPrimaryKey(PLPMembersPK plpMembersPK) throws NoSuchPLPMembersException;


    /**
     * Returns the plp members with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param plpMembersPK the primary key of the plp members
     * @return the plp members, or <code>null</code> if a plp members with the primary key
     *         could not be found
     */
    public PLPMembers fetchByPrimaryKey(PLPMembersPK plpMembersPK);


    /**
     * Returns all the plp memberses.
     *
     * @return the plp memberses
     */
    public java.util.List<PLPMembers> findAll();


    /**
     * Returns a range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @return the range of plp memberses
     */
    public java.util.List<PLPMembers> findAll(int start, int end);


    /**
     * Returns an ordered range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plp memberses
     */
    public java.util.List<PLPMembers> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator);


    /**
     * Returns an ordered range of all the plp memberses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PLPMembersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plp memberses
     * @param end the upper bound of the range of plp memberses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plp memberses
     */
    public java.util.List<PLPMembers> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<PLPMembers> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the plp memberses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of plp memberses.
     *
     * @return the number of plp memberses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}