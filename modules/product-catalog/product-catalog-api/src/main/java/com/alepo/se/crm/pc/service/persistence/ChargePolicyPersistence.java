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

import com.alepo.se.crm.pc.exception.NoSuchChargePolicyException;
import com.alepo.se.crm.pc.model.ChargePolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the charge policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChargePolicyUtil
 * @generated
 */
@ProviderType
public interface ChargePolicyPersistence extends BasePersistence<ChargePolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ChargePolicyUtil} to access the charge policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the charge policy where chargePolicyName = &#63; or throws a
     * <code>NoSuchChargePolicyException</code> if it could not be found.
     *
     * @param chargePolicyName the charge policy name
     * @return the matching charge policy
     * @throws NoSuchChargePolicyException if a matching charge policy could not be found
     */
    public ChargePolicy findByChargePolicyName(String chargePolicyName) throws NoSuchChargePolicyException;


    /**
     * Returns the charge policy where chargePolicyName = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param chargePolicyName the charge policy name
     * @return the matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    public ChargePolicy fetchByChargePolicyName(String chargePolicyName);


    /**
     * Returns the charge policy where chargePolicyName = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param chargePolicyName the charge policy name
     * @param useFinderCache whether to use the finder cache
     * @return the matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    public ChargePolicy fetchByChargePolicyName(String chargePolicyName, boolean useFinderCache);


    /**
     * Removes the charge policy where chargePolicyName = &#63; from the database.
     *
     * @param chargePolicyName the charge policy name
     * @return the charge policy that was removed
     */
    public ChargePolicy removeByChargePolicyName(String chargePolicyName) throws NoSuchChargePolicyException;


    /**
     * Returns the number of charge policies where chargePolicyName = &#63;.
     *
     * @param chargePolicyName the charge policy name
     * @return the number of matching charge policies
     */
    public int countByChargePolicyName(String chargePolicyName);


    /**
     * Caches the charge policy in the entity cache if it is enabled.
     *
     * @param chargePolicy the charge policy
     */
    public void cacheResult(ChargePolicy chargePolicy);


    /**
     * Caches the charge policies in the entity cache if it is enabled.
     *
     * @param chargePolicies the charge policies
     */
    public void cacheResult(java.util.List<ChargePolicy> chargePolicies);


    /**
     * Creates a new charge policy with the primary key. Does not add the charge policy to
     * the database.
     *
     * @param chargePolicyIndex the primary key for the new charge policy
     * @return the new charge policy
     */
    public ChargePolicy create(long chargePolicyIndex);


    /**
     * Removes the charge policy with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy that was removed
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    public ChargePolicy remove(long chargePolicyIndex) throws NoSuchChargePolicyException;


    public ChargePolicy updateImpl(ChargePolicy chargePolicy);


    /**
     * Returns the charge policy with the primary key or throws a
     * <code>NoSuchChargePolicyException</code> if it could not be found.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    public ChargePolicy findByPrimaryKey(long chargePolicyIndex) throws NoSuchChargePolicyException;


    /**
     * Returns the charge policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy, or <code>null</code> if a charge policy with the primary
     *         key could not be found
     */
    public ChargePolicy fetchByPrimaryKey(long chargePolicyIndex);


    /**
     * Returns all the charge policies.
     *
     * @return the charge policies
     */
    public java.util.List<ChargePolicy> findAll();


    /**
     * Returns a range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @return the range of charge policies
     */
    public java.util.List<ChargePolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of charge policies
     */
    public java.util.List<ChargePolicy> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ChargePolicy> orderByComparator);


    /**
     * Returns an ordered range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of charge policies
     */
    public java.util.List<ChargePolicy> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ChargePolicy> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the charge policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of charge policies.
     *
     * @return the number of charge policies
     */
    public int countAll();
}