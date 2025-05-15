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
package com.alepo.se.crm.tt.service.persistence;

import com.alepo.se.crm.tt.exception.NoSuchEntityLocksException;
import com.alepo.se.crm.tt.model.EntityLocks;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the entity locks service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EntityLocksUtil
 * @generated
 */
@ProviderType
public interface EntityLocksPersistence extends BasePersistence<EntityLocks>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * EntityLocksUtil} to access the entity locks persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the entity lockses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching entity lockses
     */
    public java.util.List<EntityLocks> findByCompanyId(long companyId);


    /**
     * Returns a range of all the entity lockses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @return the range of matching entity lockses
     */
    public java.util.List<EntityLocks> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the entity lockses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching entity lockses
     */
    public java.util.List<EntityLocks> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator);


    /**
     * Returns an ordered range of all the entity lockses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching entity lockses
     */
    public java.util.List<EntityLocks> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching entity locks
     * @throws NoSuchEntityLocksException if a matching entity locks could not be found
     */
    public EntityLocks findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator)
            throws NoSuchEntityLocksException;


    /**
     * Returns the first entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching entity locks, or <code>null</code> if a matching entity
     *         locks could not be found
     */
    public EntityLocks fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator);


    /**
     * Returns the last entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching entity locks
     * @throws NoSuchEntityLocksException if a matching entity locks could not be found
     */
    public EntityLocks findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator)
            throws NoSuchEntityLocksException;


    /**
     * Returns the last entity locks in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching entity locks, or <code>null</code> if a matching entity
     *         locks could not be found
     */
    public EntityLocks fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator);


    /**
     * Returns the entity lockses before and after the current entity locks in the ordered
     * set where companyId = &#63;.
     *
     * @param lockIndex the primary key of the current entity locks
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next entity locks
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    public EntityLocks[] findByCompanyId_PrevAndNext(long lockIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator) throws NoSuchEntityLocksException;


    /**
     * Removes all the entity lockses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of entity lockses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching entity lockses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the entity locks in the entity cache if it is enabled.
     *
     * @param entityLocks the entity locks
     */
    public void cacheResult(EntityLocks entityLocks);


    /**
     * Caches the entity lockses in the entity cache if it is enabled.
     *
     * @param entityLockses the entity lockses
     */
    public void cacheResult(java.util.List<EntityLocks> entityLockses);


    /**
     * Creates a new entity locks with the primary key. Does not add the entity locks to
     * the database.
     *
     * @param lockIndex the primary key for the new entity locks
     * @return the new entity locks
     */
    public EntityLocks create(long lockIndex);


    /**
     * Removes the entity locks with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks that was removed
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    public EntityLocks remove(long lockIndex) throws NoSuchEntityLocksException;


    public EntityLocks updateImpl(EntityLocks entityLocks);


    /**
     * Returns the entity locks with the primary key or throws a
     * <code>NoSuchEntityLocksException</code> if it could not be found.
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks
     * @throws NoSuchEntityLocksException if a entity locks with the primary key could not
     *             be found
     */
    public EntityLocks findByPrimaryKey(long lockIndex) throws NoSuchEntityLocksException;


    /**
     * Returns the entity locks with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks, or <code>null</code> if a entity locks with the primary
     *         key could not be found
     */
    public EntityLocks fetchByPrimaryKey(long lockIndex);


    /**
     * Returns all the entity lockses.
     *
     * @return the entity lockses
     */
    public java.util.List<EntityLocks> findAll();


    /**
     * Returns a range of all the entity lockses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @return the range of entity lockses
     */
    public java.util.List<EntityLocks> findAll(int start, int end);


    /**
     * Returns an ordered range of all the entity lockses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of entity lockses
     */
    public java.util.List<EntityLocks> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator);


    /**
     * Returns an ordered range of all the entity lockses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EntityLocksModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of entity lockses
     */
    public java.util.List<EntityLocks> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EntityLocks> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the entity lockses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of entity lockses.
     *
     * @return the number of entity lockses
     */
    public int countAll();
}