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

import com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the freeze account policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeAccountPolicyUtil
 * @generated
 */
@ProviderType
public interface FreezeAccountPolicyPersistence extends BasePersistence<FreezeAccountPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * FreezeAccountPolicyUtil} to access the freeze account policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or throws a <code>NoSuchFreezeAccountPolicyException</code> if it
     * could not be found.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public FreezeAccountPolicy findByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
            throws NoSuchFreezeAccountPolicyException;


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public FreezeAccountPolicy fetchByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId);


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public FreezeAccountPolicy fetchByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId, boolean useFinderCache);


    /**
     * Removes the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the freeze account policy that was removed
     */
    public FreezeAccountPolicy removeByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
            throws NoSuchFreezeAccountPolicyException;


    /**
     * Returns the number of freeze account policies where freezeAccountPolicyName = &#63;
     * and companyId = &#63;.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    public int countByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId);


    /**
     * Returns all the freeze account policies where active = &#63; and companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId);


    /**
     * Returns a range of all the freeze account policies where active = &#63; and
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the freeze account policies where active = &#63;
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the freeze account policies where active = &#63;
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public FreezeAccountPolicy findByActiveFreezePolicies_First(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException;


    /**
     * Returns the first freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy, or <code>null</code> if a
     *         matching freeze account policy could not be found
     */
    public FreezeAccountPolicy fetchByActiveFreezePolicies_First(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator);


    /**
     * Returns the last freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public FreezeAccountPolicy findByActiveFreezePolicies_Last(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException;


    /**
     * Returns the last freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public FreezeAccountPolicy fetchByActiveFreezePolicies_Last(boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator);


    /**
     * Returns the freeze account policies before and after the current freeze account
     * policy in the ordered set where active = &#63; and companyId = &#63;.
     *
     * @param freezeAccountPolicyIndex the primary key of the current freeze account
     *            policy
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public FreezeAccountPolicy[] findByActiveFreezePolicies_PrevAndNext(long freezeAccountPolicyIndex, boolean active, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException;


    /**
     * Removes all the freeze account policies where active = &#63; and companyId = &#63;
     * from the database.
     *
     * @param active the active
     * @param companyId the company ID
     */
    public void removeByActiveFreezePolicies(boolean active, long companyId);


    /**
     * Returns the number of freeze account policies where active = &#63; and companyId =
     * &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    public int countByActiveFreezePolicies(boolean active, long companyId);


    /**
     * Returns all the freeze account policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the freeze account policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the freeze account policies where companyId =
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the freeze account policies where companyId =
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public FreezeAccountPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException;


    /**
     * Returns the first freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy, or <code>null</code> if a
     *         matching freeze account policy could not be found
     */
    public FreezeAccountPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator);


    /**
     * Returns the last freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    public FreezeAccountPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException;


    /**
     * Returns the last freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    public FreezeAccountPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator);


    /**
     * Returns the freeze account policies before and after the current freeze account
     * policy in the ordered set where companyId = &#63;.
     *
     * @param freezeAccountPolicyIndex the primary key of the current freeze account
     *            policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public FreezeAccountPolicy[] findByCompanyId_PrevAndNext(long freezeAccountPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException;


    /**
     * Removes all the freeze account policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of freeze account policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the freeze account policy in the entity cache if it is enabled.
     *
     * @param freezeAccountPolicy the freeze account policy
     */
    public void cacheResult(FreezeAccountPolicy freezeAccountPolicy);


    /**
     * Caches the freeze account policies in the entity cache if it is enabled.
     *
     * @param freezeAccountPolicies the freeze account policies
     */
    public void cacheResult(java.util.List<FreezeAccountPolicy> freezeAccountPolicies);


    /**
     * Creates a new freeze account policy with the primary key. Does not add the freeze
     * account policy to the database.
     *
     * @param freezeAccountPolicyIndex the primary key for the new freeze account policy
     * @return the new freeze account policy
     */
    public FreezeAccountPolicy create(long freezeAccountPolicyIndex);


    /**
     * Removes the freeze account policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy that was removed
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public FreezeAccountPolicy remove(long freezeAccountPolicyIndex) throws NoSuchFreezeAccountPolicyException;


    public FreezeAccountPolicy updateImpl(FreezeAccountPolicy freezeAccountPolicy);


    /**
     * Returns the freeze account policy with the primary key or throws a
     * <code>NoSuchFreezeAccountPolicyException</code> if it could not be found.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    public FreezeAccountPolicy findByPrimaryKey(long freezeAccountPolicyIndex) throws NoSuchFreezeAccountPolicyException;


    /**
     * Returns the freeze account policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy, or <code>null</code> if a freeze account policy
     *         with the primary key could not be found
     */
    public FreezeAccountPolicy fetchByPrimaryKey(long freezeAccountPolicyIndex);


    /**
     * Returns all the freeze account policies.
     *
     * @return the freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findAll();


    /**
     * Returns a range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of freeze account policies
     */
    public java.util.List<FreezeAccountPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the freeze account policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of freeze account policies.
     *
     * @return the number of freeze account policies
     */
    public int countAll();
}