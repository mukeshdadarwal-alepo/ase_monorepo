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

import com.alepo.se.config.management.exception.NoSuchTraceConfigurationsException;
import com.alepo.se.config.management.model.TraceConfigurations;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the trace configurations service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TraceConfigurationsUtil
 * @generated
 */
@ProviderType
public interface TraceConfigurationsPersistence extends BasePersistence<TraceConfigurations>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TraceConfigurationsUtil} to access the trace configurations persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the trace configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trace configurationses
     */
    public java.util.List<TraceConfigurations> findByCompanyId(long companyId);


    /**
     * Returns a range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @return the range of matching trace configurationses
     */
    public java.util.List<TraceConfigurations> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trace configurationses
     */
    public java.util.List<TraceConfigurations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator);


    /**
     * Returns an ordered range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trace configurationses
     */
    public java.util.List<TraceConfigurations> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trace configurations
     * @throws NoSuchTraceConfigurationsException if a matching trace configurations could
     *             not be found
     */
    public TraceConfigurations findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator) throws NoSuchTraceConfigurationsException;


    /**
     * Returns the first trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trace configurations, or <code>null</code> if a matching
     *         trace configurations could not be found
     */
    public TraceConfigurations fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator);


    /**
     * Returns the last trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trace configurations
     * @throws NoSuchTraceConfigurationsException if a matching trace configurations could
     *             not be found
     */
    public TraceConfigurations findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator) throws NoSuchTraceConfigurationsException;


    /**
     * Returns the last trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trace configurations, or <code>null</code> if a matching
     *         trace configurations could not be found
     */
    public TraceConfigurations fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator);


    /**
     * Returns the trace configurationses before and after the current trace
     * configurations in the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current trace configurations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trace configurations
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    public TraceConfigurations[] findByCompanyId_PrevAndNext(long recId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator) throws NoSuchTraceConfigurationsException;


    /**
     * Removes all the trace configurationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of trace configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trace configurationses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the trace configurations in the entity cache if it is enabled.
     *
     * @param traceConfigurations the trace configurations
     */
    public void cacheResult(TraceConfigurations traceConfigurations);


    /**
     * Caches the trace configurationses in the entity cache if it is enabled.
     *
     * @param traceConfigurationses the trace configurationses
     */
    public void cacheResult(java.util.List<TraceConfigurations> traceConfigurationses);


    /**
     * Creates a new trace configurations with the primary key. Does not add the trace
     * configurations to the database.
     *
     * @param recId the primary key for the new trace configurations
     * @return the new trace configurations
     */
    public TraceConfigurations create(long recId);


    /**
     * Removes the trace configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations that was removed
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    public TraceConfigurations remove(long recId) throws NoSuchTraceConfigurationsException;


    public TraceConfigurations updateImpl(TraceConfigurations traceConfigurations);


    /**
     * Returns the trace configurations with the primary key or throws a
     * <code>NoSuchTraceConfigurationsException</code> if it could not be found.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    public TraceConfigurations findByPrimaryKey(long recId) throws NoSuchTraceConfigurationsException;


    /**
     * Returns the trace configurations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations, or <code>null</code> if a trace configurations
     *         with the primary key could not be found
     */
    public TraceConfigurations fetchByPrimaryKey(long recId);


    /**
     * Returns all the trace configurationses.
     *
     * @return the trace configurationses
     */
    public java.util.List<TraceConfigurations> findAll();


    /**
     * Returns a range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @return the range of trace configurationses
     */
    public java.util.List<TraceConfigurations> findAll(int start, int end);


    /**
     * Returns an ordered range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trace configurationses
     */
    public java.util.List<TraceConfigurations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator);


    /**
     * Returns an ordered range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trace configurationses
     */
    public java.util.List<TraceConfigurations> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TraceConfigurations> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the trace configurationses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of trace configurationses.
     *
     * @return the number of trace configurationses
     */
    public int countAll();
}