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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.exception.NoSuchConfOperationsException;
import com.alepo.se.config.management.model.ConfOperations;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the conf operations service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfOperationsUtil
 * @generated
 */
@ProviderType
public interface ConfOperationsPersistence extends BasePersistence<ConfOperations>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ConfOperationsUtil} to access the conf operations persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the conf operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching conf operationses
     */
    public java.util.List<ConfOperations> findByCompanyId(long companyId);


    /**
     * Returns a range of all the conf operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf operationses
     * @param end the upper bound of the range of conf operationses (not inclusive)
     * @return the range of matching conf operationses
     */
    public java.util.List<ConfOperations> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the conf operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf operationses
     * @param end the upper bound of the range of conf operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching conf operationses
     */
    public java.util.List<ConfOperations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator);


    /**
     * Returns an ordered range of all the conf operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf operationses
     * @param end the upper bound of the range of conf operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching conf operationses
     */
    public java.util.List<ConfOperations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first conf operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf operations
     * @throws NoSuchConfOperationsException if a matching conf operations could not be
     *             found
     */
    public ConfOperations findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator)
            throws NoSuchConfOperationsException;


    /**
     * Returns the first conf operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf operations, or <code>null</code> if a matching conf
     *         operations could not be found
     */
    public ConfOperations fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator);


    /**
     * Returns the last conf operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf operations
     * @throws NoSuchConfOperationsException if a matching conf operations could not be
     *             found
     */
    public ConfOperations findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator)
            throws NoSuchConfOperationsException;


    /**
     * Returns the last conf operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf operations, or <code>null</code> if a matching conf
     *         operations could not be found
     */
    public ConfOperations fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator);


    /**
     * Returns the conf operationses before and after the current conf operations in the
     * ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current conf operations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next conf operations
     * @throws NoSuchConfOperationsException if a conf operations with the primary key
     *             could not be found
     */
    public ConfOperations[] findByCompanyId_PrevAndNext(long recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator) throws NoSuchConfOperationsException;


    /**
     * Removes all the conf operationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of conf operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching conf operationses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the conf operations in the entity cache if it is enabled.
     *
     * @param confOperations the conf operations
     */
    public void cacheResult(ConfOperations confOperations);


    /**
     * Caches the conf operationses in the entity cache if it is enabled.
     *
     * @param confOperationses the conf operationses
     */
    public void cacheResult(java.util.List<ConfOperations> confOperationses);


    /**
     * Creates a new conf operations with the primary key. Does not add the conf
     * operations to the database.
     *
     * @param recId the primary key for the new conf operations
     * @return the new conf operations
     */
    public ConfOperations create(long recId);


    /**
     * Removes the conf operations with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the conf operations
     * @return the conf operations that was removed
     * @throws NoSuchConfOperationsException if a conf operations with the primary key
     *             could not be found
     */
    public ConfOperations remove(long recId) throws NoSuchConfOperationsException;


    public ConfOperations updateImpl(ConfOperations confOperations);


    /**
     * Returns the conf operations with the primary key or throws a
     * <code>NoSuchConfOperationsException</code> if it could not be found.
     *
     * @param recId the primary key of the conf operations
     * @return the conf operations
     * @throws NoSuchConfOperationsException if a conf operations with the primary key
     *             could not be found
     */
    public ConfOperations findByPrimaryKey(long recId) throws NoSuchConfOperationsException;


    /**
     * Returns the conf operations with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param recId the primary key of the conf operations
     * @return the conf operations, or <code>null</code> if a conf operations with the
     *         primary key could not be found
     */
    public ConfOperations fetchByPrimaryKey(long recId);


    /**
     * Returns all the conf operationses.
     *
     * @return the conf operationses
     */
    public java.util.List<ConfOperations> findAll();


    /**
     * Returns a range of all the conf operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf operationses
     * @param end the upper bound of the range of conf operationses (not inclusive)
     * @return the range of conf operationses
     */
    public java.util.List<ConfOperations> findAll(int start, int end);


    /**
     * Returns an ordered range of all the conf operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf operationses
     * @param end the upper bound of the range of conf operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of conf operationses
     */
    public java.util.List<ConfOperations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator);


    /**
     * Returns an ordered range of all the conf operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf operationses
     * @param end the upper bound of the range of conf operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of conf operationses
     */
    public java.util.List<ConfOperations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfOperations> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the conf operationses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of conf operationses.
     *
     * @return the number of conf operationses
     */
    public int countAll();
}