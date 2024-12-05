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
package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException;
import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the inventory depletion threshold service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InventoryDepletionThresholdUtil
 * @generated
 */
@ProviderType
public interface InventoryDepletionThresholdPersistence extends BasePersistence<InventoryDepletionThreshold>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * InventoryDepletionThresholdUtil} to access the inventory depletion threshold
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the inventory depletion thresholds where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId);


    /**
     * Returns a range of all the inventory depletion thresholds where affiliateIndex =
     * &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the inventory depletion thresholds where
     * affiliateIndex = &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator);


    /**
     * Returns an ordered range of all the inventory depletion thresholds where
     * affiliateIndex = &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public InventoryDepletionThreshold findByInventoryDepletionThresholds_First(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Returns the first inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public InventoryDepletionThreshold fetchByInventoryDepletionThresholds_First(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator);


    /**
     * Returns the last inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public InventoryDepletionThreshold findByInventoryDepletionThresholds_Last(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Returns the last inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public InventoryDepletionThreshold fetchByInventoryDepletionThresholds_Last(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator);


    /**
     * Returns the inventory depletion thresholds before and after the current inventory
     * depletion threshold in the ordered set where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param thresholdIndex the primary key of the current inventory depletion threshold
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public InventoryDepletionThreshold[] findByInventoryDepletionThresholds_PrevAndNext(long thresholdIndex, long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Removes all the inventory depletion thresholds where affiliateIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public void removeByInventoryDepletionThresholds(long affiliateIndex, long companyId);


    /**
     * Returns the number of inventory depletion thresholds where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    public int countByInventoryDepletionThresholds(long affiliateIndex, long companyId);


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchInventoryDepletionThresholdException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public InventoryDepletionThreshold findByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public InventoryDepletionThreshold fetchByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId);


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public InventoryDepletionThreshold fetchByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId,
            boolean useFinderCache);


    /**
     * Removes the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the inventory depletion threshold that was removed
     */
    public InventoryDepletionThreshold removeByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Returns the number of inventory depletion thresholds where affiliateIndex = &#63;
     * and inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    public int countByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId);


    /**
     * Returns all the inventory depletion thresholds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByCompanyId(long companyId);


    /**
     * Returns a range of all the inventory depletion thresholds where companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the inventory depletion thresholds where companyId
     * = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator);


    /**
     * Returns an ordered range of all the inventory depletion thresholds where companyId
     * = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first inventory depletion threshold in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public InventoryDepletionThreshold findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Returns the first inventory depletion threshold in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public InventoryDepletionThreshold fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator);


    /**
     * Returns the last inventory depletion threshold in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    public InventoryDepletionThreshold findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Returns the last inventory depletion threshold in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    public InventoryDepletionThreshold fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator);


    /**
     * Returns the inventory depletion thresholds before and after the current inventory
     * depletion threshold in the ordered set where companyId = &#63;.
     *
     * @param thresholdIndex the primary key of the current inventory depletion threshold
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public InventoryDepletionThreshold[] findByCompanyId_PrevAndNext(long thresholdIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException;


    /**
     * Removes all the inventory depletion thresholds where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of inventory depletion thresholds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the inventory depletion threshold in the entity cache if it is enabled.
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     */
    public void cacheResult(InventoryDepletionThreshold inventoryDepletionThreshold);


    /**
     * Caches the inventory depletion thresholds in the entity cache if it is enabled.
     *
     * @param inventoryDepletionThresholds the inventory depletion thresholds
     */
    public void cacheResult(java.util.List<InventoryDepletionThreshold> inventoryDepletionThresholds);


    /**
     * Creates a new inventory depletion threshold with the primary key. Does not add the
     * inventory depletion threshold to the database.
     *
     * @param thresholdIndex the primary key for the new inventory depletion threshold
     * @return the new inventory depletion threshold
     */
    public InventoryDepletionThreshold create(long thresholdIndex);


    /**
     * Removes the inventory depletion threshold with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public InventoryDepletionThreshold remove(long thresholdIndex) throws NoSuchInventoryDepletionThresholdException;


    public InventoryDepletionThreshold updateImpl(InventoryDepletionThreshold inventoryDepletionThreshold);


    /**
     * Returns the inventory depletion threshold with the primary key or throws a
     * <code>NoSuchInventoryDepletionThresholdException</code> if it could not be found.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    public InventoryDepletionThreshold findByPrimaryKey(long thresholdIndex) throws NoSuchInventoryDepletionThresholdException;


    /**
     * Returns the inventory depletion threshold with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold, or <code>null</code> if a inventory
     *         depletion threshold with the primary key could not be found
     */
    public InventoryDepletionThreshold fetchByPrimaryKey(long thresholdIndex);


    /**
     * Returns all the inventory depletion thresholds.
     *
     * @return the inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findAll();


    /**
     * Returns a range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findAll(int start, int end);


    /**
     * Returns an ordered range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator);


    /**
     * Returns an ordered range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory depletion thresholds
     */
    public java.util.List<InventoryDepletionThreshold> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the inventory depletion thresholds from the database.
     */
    public void removeAll();


    /**
     * Returns the number of inventory depletion thresholds.
     *
     * @return the number of inventory depletion thresholds
     */
    public int countAll();
}