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

import com.alepo.se.administrator.exception.NoSuchPipelineProcessorsException;
import com.alepo.se.administrator.model.PipelineProcessors;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the pipeline processors service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PipelineProcessorsUtil
 * @generated
 */
@ProviderType
public interface PipelineProcessorsPersistence extends BasePersistence<PipelineProcessors>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PipelineProcessorsUtil} to access the pipeline processors persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the pipeline processorses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pipeline processorses
     */
    public java.util.List<PipelineProcessors> findByCompanyId(long companyId);


    /**
     * Returns a range of all the pipeline processorses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @return the range of matching pipeline processorses
     */
    public java.util.List<PipelineProcessors> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the pipeline processorses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pipeline processorses
     */
    public java.util.List<PipelineProcessors> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator);


    /**
     * Returns an ordered range of all the pipeline processorses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pipeline processorses
     */
    public java.util.List<PipelineProcessors> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline processors
     * @throws NoSuchPipelineProcessorsException if a matching pipeline processors could
     *             not be found
     */
    public PipelineProcessors findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator) throws NoSuchPipelineProcessorsException;


    /**
     * Returns the first pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline processors, or <code>null</code> if a matching
     *         pipeline processors could not be found
     */
    public PipelineProcessors fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator);


    /**
     * Returns the last pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline processors
     * @throws NoSuchPipelineProcessorsException if a matching pipeline processors could
     *             not be found
     */
    public PipelineProcessors findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator) throws NoSuchPipelineProcessorsException;


    /**
     * Returns the last pipeline processors in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline processors, or <code>null</code> if a matching
     *         pipeline processors could not be found
     */
    public PipelineProcessors fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator);


    /**
     * Returns the pipeline processorses before and after the current pipeline processors
     * in the ordered set where companyId = &#63;.
     *
     * @param processorIndex the primary key of the current pipeline processors
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pipeline processors
     * @throws NoSuchPipelineProcessorsException if a pipeline processors with the primary
     *             key could not be found
     */
    public PipelineProcessors[] findByCompanyId_PrevAndNext(long processorIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator) throws NoSuchPipelineProcessorsException;


    /**
     * Removes all the pipeline processorses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of pipeline processorses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pipeline processorses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the pipeline processors in the entity cache if it is enabled.
     *
     * @param pipelineProcessors the pipeline processors
     */
    public void cacheResult(PipelineProcessors pipelineProcessors);


    /**
     * Caches the pipeline processorses in the entity cache if it is enabled.
     *
     * @param pipelineProcessorses the pipeline processorses
     */
    public void cacheResult(java.util.List<PipelineProcessors> pipelineProcessorses);


    /**
     * Creates a new pipeline processors with the primary key. Does not add the pipeline
     * processors to the database.
     *
     * @param processorIndex the primary key for the new pipeline processors
     * @return the new pipeline processors
     */
    public PipelineProcessors create(long processorIndex);


    /**
     * Removes the pipeline processors with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors that was removed
     * @throws NoSuchPipelineProcessorsException if a pipeline processors with the primary
     *             key could not be found
     */
    public PipelineProcessors remove(long processorIndex) throws NoSuchPipelineProcessorsException;


    public PipelineProcessors updateImpl(PipelineProcessors pipelineProcessors);


    /**
     * Returns the pipeline processors with the primary key or throws a
     * <code>NoSuchPipelineProcessorsException</code> if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors
     * @throws NoSuchPipelineProcessorsException if a pipeline processors with the primary
     *             key could not be found
     */
    public PipelineProcessors findByPrimaryKey(long processorIndex) throws NoSuchPipelineProcessorsException;


    /**
     * Returns the pipeline processors with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors, or <code>null</code> if a pipeline processors with
     *         the primary key could not be found
     */
    public PipelineProcessors fetchByPrimaryKey(long processorIndex);


    /**
     * Returns all the pipeline processorses.
     *
     * @return the pipeline processorses
     */
    public java.util.List<PipelineProcessors> findAll();


    /**
     * Returns a range of all the pipeline processorses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @return the range of pipeline processorses
     */
    public java.util.List<PipelineProcessors> findAll(int start, int end);


    /**
     * Returns an ordered range of all the pipeline processorses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pipeline processorses
     */
    public java.util.List<PipelineProcessors> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator);


    /**
     * Returns an ordered range of all the pipeline processorses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pipeline processorses
     */
    public java.util.List<PipelineProcessors> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PipelineProcessors> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the pipeline processorses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of pipeline processorses.
     *
     * @return the number of pipeline processorses
     */
    public int countAll();
}