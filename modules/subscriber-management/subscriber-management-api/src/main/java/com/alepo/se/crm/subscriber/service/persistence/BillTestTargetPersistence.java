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

import com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException;
import com.alepo.se.crm.subscriber.model.BillTestTarget;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the bill test target service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillTestTargetUtil
 * @generated
 */
@ProviderType
public interface BillTestTargetPersistence extends BasePersistence<BillTestTarget>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BillTestTargetUtil} to access the bill test target persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchBillTestTargetException</code> if it could not be found.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    public BillTestTarget findByBillTestTargetByTargetName(String billTestTargetName, long companyId) throws NoSuchBillTestTargetException;


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the matching bill test target, or <code>null</code> if a matching bill test
     *         target could not be found
     */
    public BillTestTarget fetchByBillTestTargetByTargetName(String billTestTargetName, long companyId);


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bill test target, or <code>null</code> if a matching bill test
     *         target could not be found
     */
    public BillTestTarget fetchByBillTestTargetByTargetName(String billTestTargetName, long companyId, boolean useFinderCache);


    /**
     * Removes the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the bill test target that was removed
     */
    public BillTestTarget removeByBillTestTargetByTargetName(String billTestTargetName, long companyId) throws NoSuchBillTestTargetException;


    /**
     * Returns the number of bill test targets where billTestTargetName = &#63; and
     * companyId = &#63;.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the number of matching bill test targets
     */
    public int countByBillTestTargetByTargetName(String billTestTargetName, long companyId);


    /**
     * Returns all the bill test targets where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bill test targets
     */
    public java.util.List<BillTestTarget> findByCompanyId(long companyId);


    /**
     * Returns a range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of matching bill test targets
     */
    public java.util.List<BillTestTarget> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bill test targets
     */
    public java.util.List<BillTestTarget> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator);


    /**
     * Returns an ordered range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bill test targets
     */
    public java.util.List<BillTestTarget> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    public BillTestTarget findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator)
            throws NoSuchBillTestTargetException;


    /**
     * Returns the first bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test target, or <code>null</code> if a matching
     *         bill test target could not be found
     */
    public BillTestTarget fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator);


    /**
     * Returns the last bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    public BillTestTarget findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator)
            throws NoSuchBillTestTargetException;


    /**
     * Returns the last bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test target, or <code>null</code> if a matching bill
     *         test target could not be found
     */
    public BillTestTarget fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator);


    /**
     * Returns the bill test targets before and after the current bill test target in the
     * ordered set where companyId = &#63;.
     *
     * @param billTestTargetIndex the primary key of the current bill test target
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bill test target
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    public BillTestTarget[] findByCompanyId_PrevAndNext(long billTestTargetIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator) throws NoSuchBillTestTargetException;


    /**
     * Removes all the bill test targets where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of bill test targets where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bill test targets
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the bill test target in the entity cache if it is enabled.
     *
     * @param billTestTarget the bill test target
     */
    public void cacheResult(BillTestTarget billTestTarget);


    /**
     * Caches the bill test targets in the entity cache if it is enabled.
     *
     * @param billTestTargets the bill test targets
     */
    public void cacheResult(java.util.List<BillTestTarget> billTestTargets);


    /**
     * Creates a new bill test target with the primary key. Does not add the bill test
     * target to the database.
     *
     * @param billTestTargetIndex the primary key for the new bill test target
     * @return the new bill test target
     */
    public BillTestTarget create(long billTestTargetIndex);


    /**
     * Removes the bill test target with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target that was removed
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    public BillTestTarget remove(long billTestTargetIndex) throws NoSuchBillTestTargetException;


    public BillTestTarget updateImpl(BillTestTarget billTestTarget);


    /**
     * Returns the bill test target with the primary key or throws a
     * <code>NoSuchBillTestTargetException</code> if it could not be found.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    public BillTestTarget findByPrimaryKey(long billTestTargetIndex) throws NoSuchBillTestTargetException;


    /**
     * Returns the bill test target with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target, or <code>null</code> if a bill test target with the
     *         primary key could not be found
     */
    public BillTestTarget fetchByPrimaryKey(long billTestTargetIndex);


    /**
     * Returns all the bill test targets.
     *
     * @return the bill test targets
     */
    public java.util.List<BillTestTarget> findAll();


    /**
     * Returns a range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of bill test targets
     */
    public java.util.List<BillTestTarget> findAll(int start, int end);


    /**
     * Returns an ordered range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bill test targets
     */
    public java.util.List<BillTestTarget> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator);


    /**
     * Returns an ordered range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bill test targets
     */
    public java.util.List<BillTestTarget> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillTestTarget> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the bill test targets from the database.
     */
    public void removeAll();


    /**
     * Returns the number of bill test targets.
     *
     * @return the number of bill test targets
     */
    public int countAll();
}