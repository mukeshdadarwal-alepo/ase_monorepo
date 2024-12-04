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

import com.alepo.se.crm.rc.exception.NoSuchHolidayPolicyException;
import com.alepo.se.crm.rc.model.HolidayPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the holiday policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HolidayPolicyUtil
 * @generated
 */
@ProviderType
public interface HolidayPolicyPersistence extends BasePersistence<HolidayPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * HolidayPolicyUtil} to access the holiday policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the holiday policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching holiday policies
     */
    public java.util.List<HolidayPolicy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @return the range of matching holiday policies
     */
    public java.util.List<HolidayPolicy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching holiday policies
     */
    public java.util.List<HolidayPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the holiday policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching holiday policies
     */
    public java.util.List<HolidayPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching holiday policy
     * @throws NoSuchHolidayPolicyException if a matching holiday policy could not be
     *             found
     */
    public HolidayPolicy findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator)
            throws NoSuchHolidayPolicyException;


    /**
     * Returns the first holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching holiday policy, or <code>null</code> if a matching
     *         holiday policy could not be found
     */
    public HolidayPolicy fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator);


    /**
     * Returns the last holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching holiday policy
     * @throws NoSuchHolidayPolicyException if a matching holiday policy could not be
     *             found
     */
    public HolidayPolicy findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator)
            throws NoSuchHolidayPolicyException;


    /**
     * Returns the last holiday policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching holiday policy, or <code>null</code> if a matching
     *         holiday policy could not be found
     */
    public HolidayPolicy fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator);


    /**
     * Returns the holiday policies before and after the current holiday policy in the
     * ordered set where companyId = &#63;.
     *
     * @param holidayPolicyIndex the primary key of the current holiday policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next holiday policy
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    public HolidayPolicy[] findByCompanyId_PrevAndNext(long holidayPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator) throws NoSuchHolidayPolicyException;


    /**
     * Removes all the holiday policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of holiday policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching holiday policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the holiday policy in the entity cache if it is enabled.
     *
     * @param holidayPolicy the holiday policy
     */
    public void cacheResult(HolidayPolicy holidayPolicy);


    /**
     * Caches the holiday policies in the entity cache if it is enabled.
     *
     * @param holidayPolicies the holiday policies
     */
    public void cacheResult(java.util.List<HolidayPolicy> holidayPolicies);


    /**
     * Creates a new holiday policy with the primary key. Does not add the holiday policy
     * to the database.
     *
     * @param holidayPolicyIndex the primary key for the new holiday policy
     * @return the new holiday policy
     */
    public HolidayPolicy create(long holidayPolicyIndex);


    /**
     * Removes the holiday policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy that was removed
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    public HolidayPolicy remove(long holidayPolicyIndex) throws NoSuchHolidayPolicyException;


    public HolidayPolicy updateImpl(HolidayPolicy holidayPolicy);


    /**
     * Returns the holiday policy with the primary key or throws a
     * <code>NoSuchHolidayPolicyException</code> if it could not be found.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy
     * @throws NoSuchHolidayPolicyException if a holiday policy with the primary key could
     *             not be found
     */
    public HolidayPolicy findByPrimaryKey(long holidayPolicyIndex) throws NoSuchHolidayPolicyException;


    /**
     * Returns the holiday policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param holidayPolicyIndex the primary key of the holiday policy
     * @return the holiday policy, or <code>null</code> if a holiday policy with the
     *         primary key could not be found
     */
    public HolidayPolicy fetchByPrimaryKey(long holidayPolicyIndex);


    /**
     * Returns all the holiday policies.
     *
     * @return the holiday policies
     */
    public java.util.List<HolidayPolicy> findAll();


    /**
     * Returns a range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @return the range of holiday policies
     */
    public java.util.List<HolidayPolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of holiday policies
     */
    public java.util.List<HolidayPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the holiday policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>HolidayPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of holiday policies
     * @param end the upper bound of the range of holiday policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of holiday policies
     */
    public java.util.List<HolidayPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<HolidayPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the holiday policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of holiday policies.
     *
     * @return the number of holiday policies
     */
    public int countAll();
}