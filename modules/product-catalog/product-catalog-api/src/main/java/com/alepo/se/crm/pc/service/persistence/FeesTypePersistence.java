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

import com.alepo.se.crm.pc.exception.NoSuchFeesTypeException;
import com.alepo.se.crm.pc.model.FeesType;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the fees type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FeesTypeUtil
 * @generated
 */
@ProviderType
public interface FeesTypePersistence extends BasePersistence<FeesType>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link FeesTypeUtil}
     * to access the fees type persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the fees type where name = &#63; or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param name the name
     * @return the matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public FeesType findByName(String name) throws NoSuchFeesTypeException;


    /**
     * Returns the fees type where name = &#63; or returns <code>null</code> if it could
     * not be found. Uses the finder cache.
     *
     * @param name the name
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public FeesType fetchByName(String name);


    /**
     * Returns the fees type where name = &#63; or returns <code>null</code> if it could
     * not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param useFinderCache whether to use the finder cache
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public FeesType fetchByName(String name, boolean useFinderCache);


    /**
     * Removes the fees type where name = &#63; from the database.
     *
     * @param name the name
     * @return the fees type that was removed
     */
    public FeesType removeByName(String name) throws NoSuchFeesTypeException;


    /**
     * Returns the number of fees types where name = &#63;.
     *
     * @param name the name
     * @return the number of matching fees types
     */
    public int countByName(String name);


    /**
     * Returns the fees type where glCode = &#63; or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param glCode the gl code
     * @return the matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public FeesType findByGLCode(int glCode) throws NoSuchFeesTypeException;


    /**
     * Returns the fees type where glCode = &#63; or returns <code>null</code> if it could
     * not be found. Uses the finder cache.
     *
     * @param glCode the gl code
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public FeesType fetchByGLCode(int glCode);


    /**
     * Returns the fees type where glCode = &#63; or returns <code>null</code> if it could
     * not be found, optionally using the finder cache.
     *
     * @param glCode the gl code
     * @param useFinderCache whether to use the finder cache
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public FeesType fetchByGLCode(int glCode, boolean useFinderCache);


    /**
     * Removes the fees type where glCode = &#63; from the database.
     *
     * @param glCode the gl code
     * @return the fees type that was removed
     */
    public FeesType removeByGLCode(int glCode) throws NoSuchFeesTypeException;


    /**
     * Returns the number of fees types where glCode = &#63;.
     *
     * @param glCode the gl code
     * @return the number of matching fees types
     */
    public int countByGLCode(int glCode);


    /**
     * Returns all the fees types where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @return the matching fees types
     */
    public java.util.List<FeesType> findByFeeCategory(int feeCategory);


    /**
     * Returns a range of all the fees types where feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of matching fees types
     */
    public java.util.List<FeesType> findByFeeCategory(int feeCategory, int start, int end);


    /**
     * Returns an ordered range of all the fees types where feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching fees types
     */
    public java.util.List<FeesType> findByFeeCategory(int feeCategory, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator);


    /**
     * Returns an ordered range of all the fees types where feeCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching fees types
     */
    public java.util.List<FeesType> findByFeeCategory(int feeCategory, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public FeesType findByFeeCategory_First(int feeCategory, com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator)
            throws NoSuchFeesTypeException;


    /**
     * Returns the first fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    public FeesType fetchByFeeCategory_First(int feeCategory, com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator);


    /**
     * Returns the last fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public FeesType findByFeeCategory_Last(int feeCategory, com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator)
            throws NoSuchFeesTypeException;


    /**
     * Returns the last fees type in the ordered set where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    public FeesType fetchByFeeCategory_Last(int feeCategory, com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator);


    /**
     * Returns the fees types before and after the current fees type in the ordered set
     * where feeCategory = &#63;.
     *
     * @param feeTypeIndex the primary key of the current fees type
     * @param feeCategory the fee category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    public FeesType[] findByFeeCategory_PrevAndNext(long feeTypeIndex, int feeCategory,
            com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator) throws NoSuchFeesTypeException;


    /**
     * Removes all the fees types where feeCategory = &#63; from the database.
     *
     * @param feeCategory the fee category
     */
    public void removeByFeeCategory(int feeCategory);


    /**
     * Returns the number of fees types where feeCategory = &#63;.
     *
     * @param feeCategory the fee category
     * @return the number of matching fees types
     */
    public int countByFeeCategory(int feeCategory);


    /**
     * Caches the fees type in the entity cache if it is enabled.
     *
     * @param feesType the fees type
     */
    public void cacheResult(FeesType feesType);


    /**
     * Caches the fees types in the entity cache if it is enabled.
     *
     * @param feesTypes the fees types
     */
    public void cacheResult(java.util.List<FeesType> feesTypes);


    /**
     * Creates a new fees type with the primary key. Does not add the fees type to the
     * database.
     *
     * @param feeTypeIndex the primary key for the new fees type
     * @return the new fees type
     */
    public FeesType create(long feeTypeIndex);


    /**
     * Removes the fees type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type that was removed
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    public FeesType remove(long feeTypeIndex) throws NoSuchFeesTypeException;


    public FeesType updateImpl(FeesType feesType);


    /**
     * Returns the fees type with the primary key or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    public FeesType findByPrimaryKey(long feeTypeIndex) throws NoSuchFeesTypeException;


    /**
     * Returns the fees type with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type, or <code>null</code> if a fees type with the primary key
     *         could not be found
     */
    public FeesType fetchByPrimaryKey(long feeTypeIndex);


    /**
     * Returns all the fees types.
     *
     * @return the fees types
     */
    public java.util.List<FeesType> findAll();


    /**
     * Returns a range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of fees types
     */
    public java.util.List<FeesType> findAll(int start, int end);


    /**
     * Returns an ordered range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of fees types
     */
    public java.util.List<FeesType> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator);


    /**
     * Returns an ordered range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of fees types
     */
    public java.util.List<FeesType> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<FeesType> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the fees types from the database.
     */
    public void removeAll();


    /**
     * Returns the number of fees types.
     *
     * @return the number of fees types
     */
    public int countAll();
}