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

import com.alepo.se.crm.rc.exception.NoSuchTieredTariffPolicyException;
import com.alepo.se.crm.rc.model.TieredTariffPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tiered tariff policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPolicyUtil
 * @generated
 */
@ProviderType
public interface TieredTariffPolicyPersistence extends BasePersistence<TieredTariffPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TieredTariffPolicyUtil} to access the tiered tariff policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the tiered tariff policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the tiered tariff policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of matching tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tiered tariff policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the tiered tariff policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a matching tiered tariff policy could
     *             not be found
     */
    public TieredTariffPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator) throws NoSuchTieredTariffPolicyException;


    /**
     * Returns the first tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff policy, or <code>null</code> if a matching
     *         tiered tariff policy could not be found
     */
    public TieredTariffPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator);


    /**
     * Returns the last tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a matching tiered tariff policy could
     *             not be found
     */
    public TieredTariffPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator) throws NoSuchTieredTariffPolicyException;


    /**
     * Returns the last tiered tariff policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff policy, or <code>null</code> if a matching
     *         tiered tariff policy could not be found
     */
    public TieredTariffPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator);


    /**
     * Returns the tiered tariff policies before and after the current tiered tariff
     * policy in the ordered set where companyId = &#63;.
     *
     * @param tieredTariffPolicyIndex the primary key of the current tiered tariff policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    public TieredTariffPolicy[] findByCompanyId_PrevAndNext(long tieredTariffPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator) throws NoSuchTieredTariffPolicyException;


    /**
     * Removes all the tiered tariff policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of tiered tariff policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tiered tariff policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the tiered tariff policy in the entity cache if it is enabled.
     *
     * @param tieredTariffPolicy the tiered tariff policy
     */
    public void cacheResult(TieredTariffPolicy tieredTariffPolicy);


    /**
     * Caches the tiered tariff policies in the entity cache if it is enabled.
     *
     * @param tieredTariffPolicies the tiered tariff policies
     */
    public void cacheResult(java.util.List<TieredTariffPolicy> tieredTariffPolicies);


    /**
     * Creates a new tiered tariff policy with the primary key. Does not add the tiered
     * tariff policy to the database.
     *
     * @param tieredTariffPolicyIndex the primary key for the new tiered tariff policy
     * @return the new tiered tariff policy
     */
    public TieredTariffPolicy create(long tieredTariffPolicyIndex);


    /**
     * Removes the tiered tariff policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy that was removed
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    public TieredTariffPolicy remove(long tieredTariffPolicyIndex) throws NoSuchTieredTariffPolicyException;


    public TieredTariffPolicy updateImpl(TieredTariffPolicy tieredTariffPolicy);


    /**
     * Returns the tiered tariff policy with the primary key or throws a
     * <code>NoSuchTieredTariffPolicyException</code> if it could not be found.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy
     * @throws NoSuchTieredTariffPolicyException if a tiered tariff policy with the
     *             primary key could not be found
     */
    public TieredTariffPolicy findByPrimaryKey(long tieredTariffPolicyIndex) throws NoSuchTieredTariffPolicyException;


    /**
     * Returns the tiered tariff policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param tieredTariffPolicyIndex the primary key of the tiered tariff policy
     * @return the tiered tariff policy, or <code>null</code> if a tiered tariff policy
     *         with the primary key could not be found
     */
    public TieredTariffPolicy fetchByPrimaryKey(long tieredTariffPolicyIndex);


    /**
     * Returns all the tiered tariff policies.
     *
     * @return the tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findAll();


    /**
     * Returns a range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @return the range of tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the tiered tariff policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariff policies
     * @param end the upper bound of the range of tiered tariff policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tiered tariff policies
     */
    public java.util.List<TieredTariffPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariffPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the tiered tariff policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tiered tariff policies.
     *
     * @return the number of tiered tariff policies
     */
    public int countAll();
}