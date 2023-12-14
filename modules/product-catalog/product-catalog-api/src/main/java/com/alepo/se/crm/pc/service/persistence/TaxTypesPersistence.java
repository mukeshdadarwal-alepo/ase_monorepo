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

import com.alepo.se.crm.pc.exception.NoSuchTaxTypesException;
import com.alepo.se.crm.pc.model.TaxTypes;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tax types service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesUtil
 * @generated
 */
@ProviderType
public interface TaxTypesPersistence extends BasePersistence<TaxTypes>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link TaxTypesUtil}
     * to access the tax types persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the tax types where name = &#63; or throws a
     * <code>NoSuchTaxTypesException</code> if it could not be found.
     *
     * @param name the name
     * @return the matching tax types
     * @throws NoSuchTaxTypesException if a matching tax types could not be found
     */
    public TaxTypes findByName(String name) throws NoSuchTaxTypesException;


    /**
     * Returns the tax types where name = &#63; or returns <code>null</code> if it could
     * not be found. Uses the finder cache.
     *
     * @param name the name
     * @return the matching tax types, or <code>null</code> if a matching tax types could
     *         not be found
     */
    public TaxTypes fetchByName(String name);


    /**
     * Returns the tax types where name = &#63; or returns <code>null</code> if it could
     * not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param useFinderCache whether to use the finder cache
     * @return the matching tax types, or <code>null</code> if a matching tax types could
     *         not be found
     */
    public TaxTypes fetchByName(String name, boolean useFinderCache);


    /**
     * Removes the tax types where name = &#63; from the database.
     *
     * @param name the name
     * @return the tax types that was removed
     */
    public TaxTypes removeByName(String name) throws NoSuchTaxTypesException;


    /**
     * Returns the number of tax typeses where name = &#63;.
     *
     * @param name the name
     * @return the number of matching tax typeses
     */
    public int countByName(String name);


    /**
     * Caches the tax types in the entity cache if it is enabled.
     *
     * @param taxTypes the tax types
     */
    public void cacheResult(TaxTypes taxTypes);


    /**
     * Caches the tax typeses in the entity cache if it is enabled.
     *
     * @param taxTypeses the tax typeses
     */
    public void cacheResult(java.util.List<TaxTypes> taxTypeses);


    /**
     * Creates a new tax types with the primary key. Does not add the tax types to the
     * database.
     *
     * @param taxTypeIndex the primary key for the new tax types
     * @return the new tax types
     */
    public TaxTypes create(long taxTypeIndex);


    /**
     * Removes the tax types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types that was removed
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    public TaxTypes remove(long taxTypeIndex) throws NoSuchTaxTypesException;


    public TaxTypes updateImpl(TaxTypes taxTypes);


    /**
     * Returns the tax types with the primary key or throws a
     * <code>NoSuchTaxTypesException</code> if it could not be found.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    public TaxTypes findByPrimaryKey(long taxTypeIndex) throws NoSuchTaxTypesException;


    /**
     * Returns the tax types with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types, or <code>null</code> if a tax types with the primary key
     *         could not be found
     */
    public TaxTypes fetchByPrimaryKey(long taxTypeIndex);


    /**
     * Returns all the tax typeses.
     *
     * @return the tax typeses
     */
    public java.util.List<TaxTypes> findAll();


    /**
     * Returns a range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @return the range of tax typeses
     */
    public java.util.List<TaxTypes> findAll(int start, int end);


    /**
     * Returns an ordered range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tax typeses
     */
    public java.util.List<TaxTypes> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TaxTypes> orderByComparator);


    /**
     * Returns an ordered range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tax typeses
     */
    public java.util.List<TaxTypes> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TaxTypes> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the tax typeses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tax typeses.
     *
     * @return the number of tax typeses
     */
    public int countAll();
}