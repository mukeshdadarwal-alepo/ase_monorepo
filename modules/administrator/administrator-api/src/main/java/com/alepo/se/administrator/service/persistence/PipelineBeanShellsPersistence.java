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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.exception.NoSuchPipelineBeanShellsException;
import com.alepo.se.administrator.model.PipelineBeanShells;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the pipeline bean shells service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineBeanShellsUtil
 * @generated
 */
@ProviderType
public interface PipelineBeanShellsPersistence extends BasePersistence<PipelineBeanShells>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PipelineBeanShellsUtil} to access the pipeline bean shells persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the pipeline bean shellses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findByCompanyId(long companyId);


    /**
     * Returns a range of all the pipeline bean shellses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @return the range of matching pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the pipeline bean shellses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator);


    /**
     * Returns an ordered range of all the pipeline bean shellses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a matching pipeline bean shells could
     *             not be found
     */
    public PipelineBeanShells findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator) throws NoSuchPipelineBeanShellsException;


    /**
     * Returns the first pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline bean shells, or <code>null</code> if a matching
     *         pipeline bean shells could not be found
     */
    public PipelineBeanShells fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator);


    /**
     * Returns the last pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a matching pipeline bean shells could
     *             not be found
     */
    public PipelineBeanShells findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator) throws NoSuchPipelineBeanShellsException;


    /**
     * Returns the last pipeline bean shells in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline bean shells, or <code>null</code> if a matching
     *         pipeline bean shells could not be found
     */
    public PipelineBeanShells fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator);


    /**
     * Returns the pipeline bean shellses before and after the current pipeline bean
     * shells in the ordered set where companyId = &#63;.
     *
     * @param processorIndex the primary key of the current pipeline bean shells
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    public PipelineBeanShells[] findByCompanyId_PrevAndNext(long processorIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator) throws NoSuchPipelineBeanShellsException;


    /**
     * Removes all the pipeline bean shellses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of pipeline bean shellses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pipeline bean shellses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the pipeline bean shells in the entity cache if it is enabled.
     *
     * @param pipelineBeanShells the pipeline bean shells
     */
    public void cacheResult(PipelineBeanShells pipelineBeanShells);


    /**
     * Caches the pipeline bean shellses in the entity cache if it is enabled.
     *
     * @param pipelineBeanShellses the pipeline bean shellses
     */
    public void cacheResult(java.util.List<PipelineBeanShells> pipelineBeanShellses);


    /**
     * Creates a new pipeline bean shells with the primary key. Does not add the pipeline
     * bean shells to the database.
     *
     * @param processorIndex the primary key for the new pipeline bean shells
     * @return the new pipeline bean shells
     */
    public PipelineBeanShells create(long processorIndex);


    /**
     * Removes the pipeline bean shells with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells that was removed
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    public PipelineBeanShells remove(long processorIndex) throws NoSuchPipelineBeanShellsException;


    public PipelineBeanShells updateImpl(PipelineBeanShells pipelineBeanShells);


    /**
     * Returns the pipeline bean shells with the primary key or throws a
     * <code>NoSuchPipelineBeanShellsException</code> if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells
     * @throws NoSuchPipelineBeanShellsException if a pipeline bean shells with the
     *             primary key could not be found
     */
    public PipelineBeanShells findByPrimaryKey(long processorIndex) throws NoSuchPipelineBeanShellsException;


    /**
     * Returns the pipeline bean shells with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells, or <code>null</code> if a pipeline bean shells
     *         with the primary key could not be found
     */
    public PipelineBeanShells fetchByPrimaryKey(long processorIndex);


    /**
     * Returns all the pipeline bean shellses.
     *
     * @return the pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findAll();


    /**
     * Returns a range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @return the range of pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findAll(int start, int end);


    /**
     * Returns an ordered range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator);


    /**
     * Returns an ordered range of all the pipeline bean shellses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pipeline bean shellses
     */
    public java.util.List<PipelineBeanShells> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineBeanShells> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the pipeline bean shellses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of pipeline bean shellses.
     *
     * @return the number of pipeline bean shellses
     */
    public int countAll();
}