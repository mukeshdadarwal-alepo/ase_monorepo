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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.exception.NoSuchCUGException;
import com.alepo.se.crm.rc.model.CUG;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the cug service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CUGUtil
 * @generated
 */
@ProviderType
public interface CUGPersistence extends BasePersistence<CUG>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link CUGUtil} to
     * access the cug persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the cugs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cugs
     */
    public java.util.List<CUG> findByCompanyId(long companyId);


    /**
     * Returns a range of all the cugs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cugs
     * @param end the upper bound of the range of cugs (not inclusive)
     * @return the range of matching cugs
     */
    public java.util.List<CUG> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the cugs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cugs
     * @param end the upper bound of the range of cugs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cugs
     */
    public java.util.List<CUG> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator);


    /**
     * Returns an ordered range of all the cugs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cugs
     * @param end the upper bound of the range of cugs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cugs
     */
    public java.util.List<CUG> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first cug in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug
     * @throws NoSuchCUGException if a matching cug could not be found
     */
    public CUG findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator)
            throws NoSuchCUGException;


    /**
     * Returns the first cug in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cug, or <code>null</code> if a matching cug could not be
     *         found
     */
    public CUG fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator);


    /**
     * Returns the last cug in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug
     * @throws NoSuchCUGException if a matching cug could not be found
     */
    public CUG findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator)
            throws NoSuchCUGException;


    /**
     * Returns the last cug in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cug, or <code>null</code> if a matching cug could not be
     *         found
     */
    public CUG fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator);


    /**
     * Returns the cugs before and after the current cug in the ordered set where
     * companyId = &#63;.
     *
     * @param cugId the primary key of the current cug
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cug
     * @throws NoSuchCUGException if a cug with the primary key could not be found
     */
    public CUG[] findByCompanyId_PrevAndNext(String cugId, long companyId, com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator)
            throws NoSuchCUGException;


    /**
     * Removes all the cugs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of cugs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cugs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the cug in the entity cache if it is enabled.
     *
     * @param cug the cug
     */
    public void cacheResult(CUG cug);


    /**
     * Caches the cugs in the entity cache if it is enabled.
     *
     * @param cugs the cugs
     */
    public void cacheResult(java.util.List<CUG> cugs);


    /**
     * Creates a new cug with the primary key. Does not add the cug to the database.
     *
     * @param cugId the primary key for the new cug
     * @return the new cug
     */
    public CUG create(String cugId);


    /**
     * Removes the cug with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param cugId the primary key of the cug
     * @return the cug that was removed
     * @throws NoSuchCUGException if a cug with the primary key could not be found
     */
    public CUG remove(String cugId) throws NoSuchCUGException;


    public CUG updateImpl(CUG cug);


    /**
     * Returns the cug with the primary key or throws a <code>NoSuchCUGException</code> if
     * it could not be found.
     *
     * @param cugId the primary key of the cug
     * @return the cug
     * @throws NoSuchCUGException if a cug with the primary key could not be found
     */
    public CUG findByPrimaryKey(String cugId) throws NoSuchCUGException;


    /**
     * Returns the cug with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param cugId the primary key of the cug
     * @return the cug, or <code>null</code> if a cug with the primary key could not be
     *         found
     */
    public CUG fetchByPrimaryKey(String cugId);


    /**
     * Returns all the cugs.
     *
     * @return the cugs
     */
    public java.util.List<CUG> findAll();


    /**
     * Returns a range of all the cugs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cugs
     * @param end the upper bound of the range of cugs (not inclusive)
     * @return the range of cugs
     */
    public java.util.List<CUG> findAll(int start, int end);


    /**
     * Returns an ordered range of all the cugs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cugs
     * @param end the upper bound of the range of cugs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cugs
     */
    public java.util.List<CUG> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator);


    /**
     * Returns an ordered range of all the cugs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CUGModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cugs
     * @param end the upper bound of the range of cugs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cugs
     */
    public java.util.List<CUG> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<CUG> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the cugs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of cugs.
     *
     * @return the number of cugs
     */
    public int countAll();
}