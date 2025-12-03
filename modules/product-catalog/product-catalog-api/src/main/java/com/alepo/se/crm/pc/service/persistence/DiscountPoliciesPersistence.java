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

import com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException;
import com.alepo.se.crm.pc.model.DiscountPolicies;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the discount policies service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DiscountPoliciesUtil
 * @generated
 */
@ProviderType
public interface DiscountPoliciesPersistence extends BasePersistence<DiscountPolicies>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * DiscountPoliciesUtil} to access the discount policies persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or throws a <code>NoSuchDiscountPoliciesException</code> if it could not be
     * found.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public DiscountPolicies findBydiscountPolicyName(String discountPolicyName, long companyId) throws NoSuchDiscountPoliciesException;


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public DiscountPolicies fetchBydiscountPolicyName(String discountPolicyName, long companyId);


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public DiscountPolicies fetchBydiscountPolicyName(String discountPolicyName, long companyId, boolean useFinderCache);


    /**
     * Removes the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the discount policies that was removed
     */
    public DiscountPolicies removeBydiscountPolicyName(String discountPolicyName, long companyId) throws NoSuchDiscountPoliciesException;


    /**
     * Returns the number of discount policieses where discountPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    public int countBydiscountPolicyName(String discountPolicyName, long companyId);


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * throws a <code>NoSuchDiscountPoliciesException</code> if it could not be found.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public DiscountPolicies findBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId) throws NoSuchDiscountPoliciesException;


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public DiscountPolicies fetchBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId);


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public DiscountPolicies fetchBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId, boolean useFinderCache);


    /**
     * Removes the discount policies where noOfRentals = &#63; and companyId = &#63; from
     * the database.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the discount policies that was removed
     */
    public DiscountPolicies removeBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId) throws NoSuchDiscountPoliciesException;


    /**
     * Returns the number of discount policieses where noOfRentals = &#63; and companyId =
     * &#63;.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    public int countBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId);


    /**
     * Returns all the discount policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching discount policieses
     */
    public java.util.List<DiscountPolicies> findByCompanyId(long companyId);


    /**
     * Returns a range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of matching discount policieses
     */
    public java.util.List<DiscountPolicies> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching discount policieses
     */
    public java.util.List<DiscountPolicies> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator);


    /**
     * Returns an ordered range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching discount policieses
     */
    public java.util.List<DiscountPolicies> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public DiscountPolicies findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator) throws NoSuchDiscountPoliciesException;


    /**
     * Returns the first discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching discount policies, or <code>null</code> if a matching
     *         discount policies could not be found
     */
    public DiscountPolicies fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator);


    /**
     * Returns the last discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public DiscountPolicies findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator)
            throws NoSuchDiscountPoliciesException;


    /**
     * Returns the last discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching discount policies, or <code>null</code> if a matching
     *         discount policies could not be found
     */
    public DiscountPolicies fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator);


    /**
     * Returns the discount policieses before and after the current discount policies in
     * the ordered set where companyId = &#63;.
     *
     * @param discountPolicyIndex the primary key of the current discount policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next discount policies
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    public DiscountPolicies[] findByCompanyId_PrevAndNext(long discountPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator) throws NoSuchDiscountPoliciesException;


    /**
     * Removes all the discount policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of discount policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the discount policies in the entity cache if it is enabled.
     *
     * @param discountPolicies the discount policies
     */
    public void cacheResult(DiscountPolicies discountPolicies);


    /**
     * Caches the discount policieses in the entity cache if it is enabled.
     *
     * @param discountPolicieses the discount policieses
     */
    public void cacheResult(java.util.List<DiscountPolicies> discountPolicieses);


    /**
     * Creates a new discount policies with the primary key. Does not add the discount
     * policies to the database.
     *
     * @param discountPolicyIndex the primary key for the new discount policies
     * @return the new discount policies
     */
    public DiscountPolicies create(long discountPolicyIndex);


    /**
     * Removes the discount policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies that was removed
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    public DiscountPolicies remove(long discountPolicyIndex) throws NoSuchDiscountPoliciesException;


    public DiscountPolicies updateImpl(DiscountPolicies discountPolicies);


    /**
     * Returns the discount policies with the primary key or throws a
     * <code>NoSuchDiscountPoliciesException</code> if it could not be found.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    public DiscountPolicies findByPrimaryKey(long discountPolicyIndex) throws NoSuchDiscountPoliciesException;


    /**
     * Returns the discount policies with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies, or <code>null</code> if a discount policies with the
     *         primary key could not be found
     */
    public DiscountPolicies fetchByPrimaryKey(long discountPolicyIndex);


    /**
     * Returns all the discount policieses.
     *
     * @return the discount policieses
     */
    public java.util.List<DiscountPolicies> findAll();


    /**
     * Returns a range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of discount policieses
     */
    public java.util.List<DiscountPolicies> findAll(int start, int end);


    /**
     * Returns an ordered range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of discount policieses
     */
    public java.util.List<DiscountPolicies> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator);


    /**
     * Returns an ordered range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of discount policieses
     */
    public java.util.List<DiscountPolicies> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DiscountPolicies> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the discount policieses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of discount policieses.
     *
     * @return the number of discount policieses
     */
    public int countAll();
}