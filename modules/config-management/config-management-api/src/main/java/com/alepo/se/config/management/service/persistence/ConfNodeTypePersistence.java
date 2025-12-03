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

import com.alepo.se.config.management.exception.NoSuchConfNodeTypeException;
import com.alepo.se.config.management.model.ConfNodeType;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the conf node type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfNodeTypeUtil
 * @generated
 */
@ProviderType
public interface ConfNodeTypePersistence extends BasePersistence<ConfNodeType>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ConfNodeTypeUtil} to access the conf node type persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the conf node types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching conf node types
     */
    public java.util.List<ConfNodeType> findByCompanyId(long companyId);


    /**
     * Returns a range of all the conf node types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @return the range of matching conf node types
     */
    public java.util.List<ConfNodeType> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the conf node types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching conf node types
     */
    public java.util.List<ConfNodeType> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator);


    /**
     * Returns an ordered range of all the conf node types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching conf node types
     */
    public java.util.List<ConfNodeType> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first conf node type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf node type
     * @throws NoSuchConfNodeTypeException if a matching conf node type could not be found
     */
    public ConfNodeType findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator)
            throws NoSuchConfNodeTypeException;


    /**
     * Returns the first conf node type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf node type, or <code>null</code> if a matching conf
     *         node type could not be found
     */
    public ConfNodeType fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator);


    /**
     * Returns the last conf node type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf node type
     * @throws NoSuchConfNodeTypeException if a matching conf node type could not be found
     */
    public ConfNodeType findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator)
            throws NoSuchConfNodeTypeException;


    /**
     * Returns the last conf node type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf node type, or <code>null</code> if a matching conf
     *         node type could not be found
     */
    public ConfNodeType fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator);


    /**
     * Returns the conf node types before and after the current conf node type in the
     * ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current conf node type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next conf node type
     * @throws NoSuchConfNodeTypeException if a conf node type with the primary key could
     *             not be found
     */
    public ConfNodeType[] findByCompanyId_PrevAndNext(long recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator) throws NoSuchConfNodeTypeException;


    /**
     * Removes all the conf node types where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of conf node types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching conf node types
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the conf node type in the entity cache if it is enabled.
     *
     * @param confNodeType the conf node type
     */
    public void cacheResult(ConfNodeType confNodeType);


    /**
     * Caches the conf node types in the entity cache if it is enabled.
     *
     * @param confNodeTypes the conf node types
     */
    public void cacheResult(java.util.List<ConfNodeType> confNodeTypes);


    /**
     * Creates a new conf node type with the primary key. Does not add the conf node type
     * to the database.
     *
     * @param recId the primary key for the new conf node type
     * @return the new conf node type
     */
    public ConfNodeType create(long recId);


    /**
     * Removes the conf node type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type that was removed
     * @throws NoSuchConfNodeTypeException if a conf node type with the primary key could
     *             not be found
     */
    public ConfNodeType remove(long recId) throws NoSuchConfNodeTypeException;


    public ConfNodeType updateImpl(ConfNodeType confNodeType);


    /**
     * Returns the conf node type with the primary key or throws a
     * <code>NoSuchConfNodeTypeException</code> if it could not be found.
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type
     * @throws NoSuchConfNodeTypeException if a conf node type with the primary key could
     *             not be found
     */
    public ConfNodeType findByPrimaryKey(long recId) throws NoSuchConfNodeTypeException;


    /**
     * Returns the conf node type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type, or <code>null</code> if a conf node type with the
     *         primary key could not be found
     */
    public ConfNodeType fetchByPrimaryKey(long recId);


    /**
     * Returns all the conf node types.
     *
     * @return the conf node types
     */
    public java.util.List<ConfNodeType> findAll();


    /**
     * Returns a range of all the conf node types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @return the range of conf node types
     */
    public java.util.List<ConfNodeType> findAll(int start, int end);


    /**
     * Returns an ordered range of all the conf node types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of conf node types
     */
    public java.util.List<ConfNodeType> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator);


    /**
     * Returns an ordered range of all the conf node types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of conf node types
     */
    public java.util.List<ConfNodeType> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ConfNodeType> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the conf node types from the database.
     */
    public void removeAll();


    /**
     * Returns the number of conf node types.
     *
     * @return the number of conf node types
     */
    public int countAll();
}