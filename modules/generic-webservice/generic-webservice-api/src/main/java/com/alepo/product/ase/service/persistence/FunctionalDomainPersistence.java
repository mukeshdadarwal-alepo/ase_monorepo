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

import com.alepo.product.ase.exception.NoSuchFunctionalDomainException;
import com.alepo.product.ase.model.FunctionalDomain;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the functional domain service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FunctionalDomainUtil
 * @generated
 */
@ProviderType
public interface FunctionalDomainPersistence extends BasePersistence<FunctionalDomain>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * FunctionalDomainUtil} to access the functional domain persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Caches the functional domain in the entity cache if it is enabled.
     *
     * @param functionalDomain the functional domain
     */
    public void cacheResult(FunctionalDomain functionalDomain);


    /**
     * Caches the functional domains in the entity cache if it is enabled.
     *
     * @param functionalDomains the functional domains
     */
    public void cacheResult(java.util.List<FunctionalDomain> functionalDomains);


    /**
     * Creates a new functional domain with the primary key. Does not add the functional
     * domain to the database.
     *
     * @param WebserivceIndex the primary key for the new functional domain
     * @return the new functional domain
     */
    public FunctionalDomain create(long WebserivceIndex);


    /**
     * Removes the functional domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain that was removed
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    public FunctionalDomain remove(long WebserivceIndex) throws NoSuchFunctionalDomainException;


    public FunctionalDomain updateImpl(FunctionalDomain functionalDomain);


    /**
     * Returns the functional domain with the primary key or throws a
     * <code>NoSuchFunctionalDomainException</code> if it could not be found.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    public FunctionalDomain findByPrimaryKey(long WebserivceIndex) throws NoSuchFunctionalDomainException;


    /**
     * Returns the functional domain with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain, or <code>null</code> if a functional domain with the
     *         primary key could not be found
     */
    public FunctionalDomain fetchByPrimaryKey(long WebserivceIndex);


    /**
     * Returns all the functional domains.
     *
     * @return the functional domains
     */
    public java.util.List<FunctionalDomain> findAll();


    /**
     * Returns a range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @return the range of functional domains
     */
    public java.util.List<FunctionalDomain> findAll(int start, int end);


    /**
     * Returns an ordered range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of functional domains
     */
    public java.util.List<FunctionalDomain> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FunctionalDomain> orderByComparator);


    /**
     * Returns an ordered range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of functional domains
     */
    public java.util.List<FunctionalDomain> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FunctionalDomain> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the functional domains from the database.
     */
    public void removeAll();


    /**
     * Returns the number of functional domains.
     *
     * @return the number of functional domains
     */
    public int countAll();
}