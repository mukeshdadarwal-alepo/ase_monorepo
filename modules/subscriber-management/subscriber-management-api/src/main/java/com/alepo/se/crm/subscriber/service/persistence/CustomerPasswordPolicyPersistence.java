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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchCustomerPasswordPolicyException;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the customer password policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomerPasswordPolicyUtil
 * @generated
 */
@ProviderType
public interface CustomerPasswordPolicyPersistence extends BasePersistence<CustomerPasswordPolicy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CustomerPasswordPolicyUtil} to access the customer password policy persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the customer password policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the customer password policies where companyId = &#63;.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @return the range of matching customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the customer password policies where companyId =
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the customer password policies where companyId =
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a matching customer password
     *             policy could not be found
     */
    public CustomerPasswordPolicy findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator) throws NoSuchCustomerPasswordPolicyException;


    /**
     * Returns the first customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer password policy, or <code>null</code> if a
     *         matching customer password policy could not be found
     */
    public CustomerPasswordPolicy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator);


    /**
     * Returns the last customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a matching customer password
     *             policy could not be found
     */
    public CustomerPasswordPolicy findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator) throws NoSuchCustomerPasswordPolicyException;


    /**
     * Returns the last customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer password policy, or <code>null</code> if a
     *         matching customer password policy could not be found
     */
    public CustomerPasswordPolicy fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator);


    /**
     * Returns the customer password policies before and after the current customer
     * password policy in the ordered set where companyId = &#63;.
     *
     * @param policyIndex the primary key of the current customer password policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    public CustomerPasswordPolicy[] findByCompanyId_PrevAndNext(long policyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator) throws NoSuchCustomerPasswordPolicyException;


    /**
     * Removes all the customer password policies where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of customer password policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching customer password policies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the customer password policy in the entity cache if it is enabled.
     *
     * @param customerPasswordPolicy the customer password policy
     */
    public void cacheResult(CustomerPasswordPolicy customerPasswordPolicy);


    /**
     * Caches the customer password policies in the entity cache if it is enabled.
     *
     * @param customerPasswordPolicies the customer password policies
     */
    public void cacheResult(java.util.List<CustomerPasswordPolicy> customerPasswordPolicies);


    /**
     * Creates a new customer password policy with the primary key. Does not add the
     * customer password policy to the database.
     *
     * @param policyIndex the primary key for the new customer password policy
     * @return the new customer password policy
     */
    public CustomerPasswordPolicy create(long policyIndex);


    /**
     * Removes the customer password policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy that was removed
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    public CustomerPasswordPolicy remove(long policyIndex) throws NoSuchCustomerPasswordPolicyException;


    public CustomerPasswordPolicy updateImpl(CustomerPasswordPolicy customerPasswordPolicy);


    /**
     * Returns the customer password policy with the primary key or throws a
     * <code>NoSuchCustomerPasswordPolicyException</code> if it could not be found.
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    public CustomerPasswordPolicy findByPrimaryKey(long policyIndex) throws NoSuchCustomerPasswordPolicyException;


    /**
     * Returns the customer password policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy, or <code>null</code> if a customer password
     *         policy with the primary key could not be found
     */
    public CustomerPasswordPolicy fetchByPrimaryKey(long policyIndex);


    /**
     * Returns all the customer password policies.
     *
     * @return the customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findAll();


    /**
     * Returns a range of all the customer password policies.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @return the range of customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the customer password policies.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator);


    /**
     * Returns an ordered range of all the customer password policies.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of customer password policies
     */
    public java.util.List<CustomerPasswordPolicy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomerPasswordPolicy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the customer password policies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of customer password policies.
     *
     * @return the number of customer password policies
     */
    public int countAll();
}