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

import com.alepo.se.crm.pc.exception.NoSuchPromotionalPolicyException;
import com.alepo.se.crm.pc.model.PromotionalPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the promotional policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalPolicyUtil
 * @generated
 */
@ProviderType
public interface PromotionalPolicyPersistence extends BasePersistence<PromotionalPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PromotionalPolicyUtil} to access the promotional policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the promotional policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching promotional policies
     */
    public java.util.List<PromotionalPolicy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @return the range of matching promotional policies
     */
    public java.util.List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching promotional policies
     */
    public java.util.List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching promotional policies
     */
    public java.util.List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional policy
     * @throws NoSuchPromotionalPolicyException if a matching promotional policy could not
     *             be found
     */
    public PromotionalPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator) throws NoSuchPromotionalPolicyException;


    /**
     * Returns the first promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional policy, or <code>null</code> if a matching
     *         promotional policy could not be found
     */
    public PromotionalPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator);


    /**
     * Returns the last promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional policy
     * @throws NoSuchPromotionalPolicyException if a matching promotional policy could not
     *             be found
     */
    public PromotionalPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator) throws NoSuchPromotionalPolicyException;


    /**
     * Returns the last promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional policy, or <code>null</code> if a matching
     *         promotional policy could not be found
     */
    public PromotionalPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator);


    /**
     * Returns the promotional policies before and after the current promotional policy in
     * the ordered set where companyId = &#63;.
     *
     * @param promotionalPolicyIndex the primary key of the current promotional policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next promotional policy
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    public PromotionalPolicy[] findByCompanyId_PrevAndNext(long promotionalPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator) throws NoSuchPromotionalPolicyException;


    /**
     * Removes all the promotional policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of promotional policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching promotional policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the promotional policy in the entity cache if it is enabled.
     *
     * @param promotionalPolicy the promotional policy
     */
    public void cacheResult(PromotionalPolicy promotionalPolicy);


    /**
     * Caches the promotional policies in the entity cache if it is enabled.
     *
     * @param promotionalPolicies the promotional policies
     */
    public void cacheResult(java.util.List<PromotionalPolicy> promotionalPolicies);


    /**
     * Creates a new promotional policy with the primary key. Does not add the promotional
     * policy to the database.
     *
     * @param promotionalPolicyIndex the primary key for the new promotional policy
     * @return the new promotional policy
     */
    public PromotionalPolicy create(long promotionalPolicyIndex);


    /**
     * Removes the promotional policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy that was removed
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    public PromotionalPolicy remove(long promotionalPolicyIndex) throws NoSuchPromotionalPolicyException;


    public PromotionalPolicy updateImpl(PromotionalPolicy promotionalPolicy);


    /**
     * Returns the promotional policy with the primary key or throws a
     * <code>NoSuchPromotionalPolicyException</code> if it could not be found.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    public PromotionalPolicy findByPrimaryKey(long promotionalPolicyIndex) throws NoSuchPromotionalPolicyException;


    /**
     * Returns the promotional policy with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy, or <code>null</code> if a promotional policy with
     *         the primary key could not be found
     */
    public PromotionalPolicy fetchByPrimaryKey(long promotionalPolicyIndex);


    /**
     * Returns all the promotional policies.
     *
     * @return the promotional policies
     */
    public java.util.List<PromotionalPolicy> findAll();


    /**
     * Returns a range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @return the range of promotional policies
     */
    public java.util.List<PromotionalPolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of promotional policies
     */
    public java.util.List<PromotionalPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of promotional policies
     */
    public java.util.List<PromotionalPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PromotionalPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the promotional policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of promotional policies.
     *
     * @return the number of promotional policies
     */
    public int countAll();
}