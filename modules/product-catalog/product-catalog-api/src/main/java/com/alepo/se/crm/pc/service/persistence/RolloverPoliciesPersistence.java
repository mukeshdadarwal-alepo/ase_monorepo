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

import com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException;
import com.alepo.se.crm.pc.model.RolloverPolicies;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the rollover policies service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RolloverPoliciesUtil
 * @generated
 */
@ProviderType
public interface RolloverPoliciesPersistence extends BasePersistence<RolloverPolicies>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RolloverPoliciesUtil} to access the rollover policies persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or throws a <code>NoSuchRolloverPoliciesException</code> if it could not be
     * found.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    public RolloverPolicies findByRolloverPoliciesName(String rolloverPolicyName, long companyId) throws NoSuchRolloverPoliciesException;


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the matching rollover policies, or <code>null</code> if a matching rollover
     *         policies could not be found
     */
    public RolloverPolicies fetchByRolloverPoliciesName(String rolloverPolicyName, long companyId);


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching rollover policies, or <code>null</code> if a matching rollover
     *         policies could not be found
     */
    public RolloverPolicies fetchByRolloverPoliciesName(String rolloverPolicyName, long companyId, boolean useFinderCache);


    /**
     * Removes the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the rollover policies that was removed
     */
    public RolloverPolicies removeByRolloverPoliciesName(String rolloverPolicyName, long companyId) throws NoSuchRolloverPoliciesException;


    /**
     * Returns the number of rollover policieses where rolloverPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the number of matching rollover policieses
     */
    public int countByRolloverPoliciesName(String rolloverPolicyName, long companyId);


    /**
     * Returns all the rollover policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rollover policieses
     */
    public java.util.List<RolloverPolicies> findByCompanyId(long companyId);


    /**
     * Returns a range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @return the range of matching rollover policieses
     */
    public java.util.List<RolloverPolicies> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rollover policieses
     */
    public java.util.List<RolloverPolicies> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator);


    /**
     * Returns an ordered range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rollover policieses
     */
    public java.util.List<RolloverPolicies> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    public RolloverPolicies findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator) throws NoSuchRolloverPoliciesException;


    /**
     * Returns the first rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rollover policies, or <code>null</code> if a matching
     *         rollover policies could not be found
     */
    public RolloverPolicies fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator);


    /**
     * Returns the last rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    public RolloverPolicies findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator)
            throws NoSuchRolloverPoliciesException;


    /**
     * Returns the last rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rollover policies, or <code>null</code> if a matching
     *         rollover policies could not be found
     */
    public RolloverPolicies fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator);


    /**
     * Returns the rollover policieses before and after the current rollover policies in
     * the ordered set where companyId = &#63;.
     *
     * @param rolloverPolicyIndex the primary key of the current rollover policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rollover policies
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    public RolloverPolicies[] findByCompanyId_PrevAndNext(long rolloverPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator) throws NoSuchRolloverPoliciesException;


    /**
     * Removes all the rollover policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of rollover policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rollover policieses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the rollover policies in the entity cache if it is enabled.
     *
     * @param rolloverPolicies the rollover policies
     */
    public void cacheResult(RolloverPolicies rolloverPolicies);


    /**
     * Caches the rollover policieses in the entity cache if it is enabled.
     *
     * @param rolloverPolicieses the rollover policieses
     */
    public void cacheResult(java.util.List<RolloverPolicies> rolloverPolicieses);


    /**
     * Creates a new rollover policies with the primary key. Does not add the rollover
     * policies to the database.
     *
     * @param rolloverPolicyIndex the primary key for the new rollover policies
     * @return the new rollover policies
     */
    public RolloverPolicies create(long rolloverPolicyIndex);


    /**
     * Removes the rollover policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies that was removed
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    public RolloverPolicies remove(long rolloverPolicyIndex) throws NoSuchRolloverPoliciesException;


    public RolloverPolicies updateImpl(RolloverPolicies rolloverPolicies);


    /**
     * Returns the rollover policies with the primary key or throws a
     * <code>NoSuchRolloverPoliciesException</code> if it could not be found.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    public RolloverPolicies findByPrimaryKey(long rolloverPolicyIndex) throws NoSuchRolloverPoliciesException;


    /**
     * Returns the rollover policies with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies, or <code>null</code> if a rollover policies with the
     *         primary key could not be found
     */
    public RolloverPolicies fetchByPrimaryKey(long rolloverPolicyIndex);


    /**
     * Returns all the rollover policieses.
     *
     * @return the rollover policieses
     */
    public java.util.List<RolloverPolicies> findAll();


    /**
     * Returns a range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @return the range of rollover policieses
     */
    public java.util.List<RolloverPolicies> findAll(int start, int end);


    /**
     * Returns an ordered range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rollover policieses
     */
    public java.util.List<RolloverPolicies> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator);


    /**
     * Returns an ordered range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rollover policieses
     */
    public java.util.List<RolloverPolicies> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RolloverPolicies> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the rollover policieses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of rollover policieses.
     *
     * @return the number of rollover policieses
     */
    public int countAll();
}