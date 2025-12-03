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

import com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException;
import com.alepo.se.crm.pc.model.TaxTypesExtended;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tax types extended service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesExtendedUtil
 * @generated
 */
@ProviderType
public interface TaxTypesExtendedPersistence extends BasePersistence<TaxTypesExtended>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TaxTypesExtendedUtil} to access the tax types extended persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the tax types extended where taxTypeIndex = &#63; or throws a
     * <code>NoSuchTaxTypesExtendedException</code> if it could not be found.
     *
     * @param taxTypeIndex the tax type index
     * @return the matching tax types extended
     * @throws NoSuchTaxTypesExtendedException if a matching tax types extended could not
     *             be found
     */
    public TaxTypesExtended findByTaxTypeIndex(long taxTypeIndex) throws NoSuchTaxTypesExtendedException;


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param taxTypeIndex the tax type index
     * @return the matching tax types extended, or <code>null</code> if a matching tax
     *         types extended could not be found
     */
    public TaxTypesExtended fetchByTaxTypeIndex(long taxTypeIndex);


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param taxTypeIndex the tax type index
     * @param useFinderCache whether to use the finder cache
     * @return the matching tax types extended, or <code>null</code> if a matching tax
     *         types extended could not be found
     */
    public TaxTypesExtended fetchByTaxTypeIndex(long taxTypeIndex, boolean useFinderCache);


    /**
     * Removes the tax types extended where taxTypeIndex = &#63; from the database.
     *
     * @param taxTypeIndex the tax type index
     * @return the tax types extended that was removed
     */
    public TaxTypesExtended removeByTaxTypeIndex(long taxTypeIndex) throws NoSuchTaxTypesExtendedException;


    /**
     * Returns the number of tax types extendeds where taxTypeIndex = &#63;.
     *
     * @param taxTypeIndex the tax type index
     * @return the number of matching tax types extendeds
     */
    public int countByTaxTypeIndex(long taxTypeIndex);


    /**
     * Caches the tax types extended in the entity cache if it is enabled.
     *
     * @param taxTypesExtended the tax types extended
     */
    public void cacheResult(TaxTypesExtended taxTypesExtended);


    /**
     * Caches the tax types extendeds in the entity cache if it is enabled.
     *
     * @param taxTypesExtendeds the tax types extendeds
     */
    public void cacheResult(java.util.List<TaxTypesExtended> taxTypesExtendeds);


    /**
     * Creates a new tax types extended with the primary key. Does not add the tax types
     * extended to the database.
     *
     * @param taxTypeExtendedIndex the primary key for the new tax types extended
     * @return the new tax types extended
     */
    public TaxTypesExtended create(long taxTypeExtendedIndex);


    /**
     * Removes the tax types extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended that was removed
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    public TaxTypesExtended remove(long taxTypeExtendedIndex) throws NoSuchTaxTypesExtendedException;


    public TaxTypesExtended updateImpl(TaxTypesExtended taxTypesExtended);


    /**
     * Returns the tax types extended with the primary key or throws a
     * <code>NoSuchTaxTypesExtendedException</code> if it could not be found.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    public TaxTypesExtended findByPrimaryKey(long taxTypeExtendedIndex) throws NoSuchTaxTypesExtendedException;


    /**
     * Returns the tax types extended with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended, or <code>null</code> if a tax types extended with
     *         the primary key could not be found
     */
    public TaxTypesExtended fetchByPrimaryKey(long taxTypeExtendedIndex);


    /**
     * Returns all the tax types extendeds.
     *
     * @return the tax types extendeds
     */
    public java.util.List<TaxTypesExtended> findAll();


    /**
     * Returns a range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @return the range of tax types extendeds
     */
    public java.util.List<TaxTypesExtended> findAll(int start, int end);


    /**
     * Returns an ordered range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tax types extendeds
     */
    public java.util.List<TaxTypesExtended> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TaxTypesExtended> orderByComparator);


    /**
     * Returns an ordered range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tax types extendeds
     */
    public java.util.List<TaxTypesExtended> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TaxTypesExtended> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the tax types extendeds from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tax types extendeds.
     *
     * @return the number of tax types extendeds
     */
    public int countAll();
}