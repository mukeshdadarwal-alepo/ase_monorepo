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
package com.alepo.se.crm.reseller.service.persistence;

import com.alepo.se.crm.reseller.exception.NoSuchAirTimeReversalPolicyException;
import com.alepo.se.crm.reseller.model.AirTimeReversalPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the air time reversal policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirTimeReversalPolicyUtil
 * @generated
 */
@ProviderType
public interface AirTimeReversalPolicyPersistence extends BasePersistence<AirTimeReversalPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AirTimeReversalPolicyUtil} to access the air time reversal policy persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the air time reversal policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the air time reversal policies where companyId = &#63;.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @return the range of matching air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the air time reversal policies where companyId =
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the air time reversal policies where companyId =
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a matching air time reversal policy
     *             could not be found
     */
    public AirTimeReversalPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator) throws NoSuchAirTimeReversalPolicyException;


    /**
     * Returns the first air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching air time reversal policy, or <code>null</code> if a
     *         matching air time reversal policy could not be found
     */
    public AirTimeReversalPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator);


    /**
     * Returns the last air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a matching air time reversal policy
     *             could not be found
     */
    public AirTimeReversalPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator) throws NoSuchAirTimeReversalPolicyException;


    /**
     * Returns the last air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching air time reversal policy, or <code>null</code> if a
     *         matching air time reversal policy could not be found
     */
    public AirTimeReversalPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator);


    /**
     * Returns the air time reversal policies before and after the current air time
     * reversal policy in the ordered set where companyId = &#63;.
     *
     * @param airtimeReversalPolicyIndex the primary key of the current air time reversal
     *            policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    public AirTimeReversalPolicy[] findByCompanyId_PrevAndNext(long airtimeReversalPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator) throws NoSuchAirTimeReversalPolicyException;


    /**
     * Removes all the air time reversal policies where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of air time reversal policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching air time reversal policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the air time reversal policy in the entity cache if it is enabled.
     *
     * @param airTimeReversalPolicy the air time reversal policy
     */
    public void cacheResult(AirTimeReversalPolicy airTimeReversalPolicy);


    /**
     * Caches the air time reversal policies in the entity cache if it is enabled.
     *
     * @param airTimeReversalPolicies the air time reversal policies
     */
    public void cacheResult(java.util.List<AirTimeReversalPolicy> airTimeReversalPolicies);


    /**
     * Creates a new air time reversal policy with the primary key. Does not add the air
     * time reversal policy to the database.
     *
     * @param airtimeReversalPolicyIndex the primary key for the new air time reversal
     *            policy
     * @return the new air time reversal policy
     */
    public AirTimeReversalPolicy create(long airtimeReversalPolicyIndex);


    /**
     * Removes the air time reversal policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy that was removed
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    public AirTimeReversalPolicy remove(long airtimeReversalPolicyIndex) throws NoSuchAirTimeReversalPolicyException;


    public AirTimeReversalPolicy updateImpl(AirTimeReversalPolicy airTimeReversalPolicy);


    /**
     * Returns the air time reversal policy with the primary key or throws a
     * <code>NoSuchAirTimeReversalPolicyException</code> if it could not be found.
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    public AirTimeReversalPolicy findByPrimaryKey(long airtimeReversalPolicyIndex) throws NoSuchAirTimeReversalPolicyException;


    /**
     * Returns the air time reversal policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy, or <code>null</code> if a air time reversal
     *         policy with the primary key could not be found
     */
    public AirTimeReversalPolicy fetchByPrimaryKey(long airtimeReversalPolicyIndex);


    /**
     * Returns all the air time reversal policies.
     *
     * @return the air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findAll();


    /**
     * Returns a range of all the air time reversal policies.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @return the range of air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the air time reversal policies.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the air time reversal policies.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of air time reversal policies
     */
    public java.util.List<AirTimeReversalPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirTimeReversalPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the air time reversal policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of air time reversal policies.
     *
     * @return the number of air time reversal policies
     */
    public int countAll();
}