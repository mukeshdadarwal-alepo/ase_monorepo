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
package com.alepo.product.ase.service.persistence;

import com.alepo.product.ase.exception.NoSuchBusinessDomainException;
import com.alepo.product.ase.model.BusinessDomain;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the business domain service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessDomainUtil
 * @generated
 */
@ProviderType
public interface BusinessDomainPersistence extends BasePersistence<BusinessDomain>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BusinessDomainUtil} to access the business domain persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Caches the business domain in the entity cache if it is enabled.
     *
     * @param businessDomain the business domain
     */
    public void cacheResult(BusinessDomain businessDomain);


    /**
     * Caches the business domains in the entity cache if it is enabled.
     *
     * @param businessDomains the business domains
     */
    public void cacheResult(java.util.List<BusinessDomain> businessDomains);


    /**
     * Creates a new business domain with the primary key. Does not add the business
     * domain to the database.
     *
     * @param webserivceIndex the primary key for the new business domain
     * @return the new business domain
     */
    public BusinessDomain create(long webserivceIndex);


    /**
     * Removes the business domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain that was removed
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    public BusinessDomain remove(long webserivceIndex) throws NoSuchBusinessDomainException;


    public BusinessDomain updateImpl(BusinessDomain businessDomain);


    /**
     * Returns the business domain with the primary key or throws a
     * <code>NoSuchBusinessDomainException</code> if it could not be found.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    public BusinessDomain findByPrimaryKey(long webserivceIndex) throws NoSuchBusinessDomainException;


    /**
     * Returns the business domain with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain, or <code>null</code> if a business domain with the
     *         primary key could not be found
     */
    public BusinessDomain fetchByPrimaryKey(long webserivceIndex);


    /**
     * Returns all the business domains.
     *
     * @return the business domains
     */
    public java.util.List<BusinessDomain> findAll();


    /**
     * Returns a range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @return the range of business domains
     */
    public java.util.List<BusinessDomain> findAll(int start, int end);


    /**
     * Returns an ordered range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of business domains
     */
    public java.util.List<BusinessDomain> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessDomain> orderByComparator);


    /**
     * Returns an ordered range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of business domains
     */
    public java.util.List<BusinessDomain> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessDomain> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the business domains from the database.
     */
    public void removeAll();


    /**
     * Returns the number of business domains.
     *
     * @return the number of business domains
     */
    public int countAll();
}