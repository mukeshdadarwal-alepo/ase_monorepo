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

import com.alepo.se.crm.tt.exception.NoSuchEscalationJobException;
import com.alepo.se.crm.tt.model.EscalationJob;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the escalation job service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EscalationJobUtil
 * @generated
 */
@ProviderType
public interface EscalationJobPersistence extends BasePersistence<EscalationJob>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * EscalationJobUtil} to access the escalation job persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * or throws a <code>NoSuchEscalationJobException</code> if it could not be found.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the matching escalation job
     * @throws NoSuchEscalationJobException if a matching escalation job could not be
     *             found
     */
    public EscalationJob findByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId) throws NoSuchEscalationJobException;


    /**
     * Returns the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the matching escalation job, or <code>null</code> if a matching escalation
     *         job could not be found
     */
    public EscalationJob fetchByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId);


    /**
     * Returns the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching escalation job, or <code>null</code> if a matching escalation
     *         job could not be found
     */
    public EscalationJob fetchByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the escalation job that was removed
     */
    public EscalationJob removeByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId) throws NoSuchEscalationJobException;


    /**
     * Returns the number of escalation jobs where troubleTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the number of matching escalation jobs
     */
    public int countByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId);


    /**
     * Returns all the escalation jobs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching escalation jobs
     */
    public java.util.List<EscalationJob> findByCompanyId(long companyId);


    /**
     * Returns a range of all the escalation jobs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @return the range of matching escalation jobs
     */
    public java.util.List<EscalationJob> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the escalation jobs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching escalation jobs
     */
    public java.util.List<EscalationJob> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator);


    /**
     * Returns an ordered range of all the escalation jobs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching escalation jobs
     */
    public java.util.List<EscalationJob> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching escalation job
     * @throws NoSuchEscalationJobException if a matching escalation job could not be
     *             found
     */
    public EscalationJob findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator)
            throws NoSuchEscalationJobException;


    /**
     * Returns the first escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching escalation job, or <code>null</code> if a matching
     *         escalation job could not be found
     */
    public EscalationJob fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator);


    /**
     * Returns the last escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching escalation job
     * @throws NoSuchEscalationJobException if a matching escalation job could not be
     *             found
     */
    public EscalationJob findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator)
            throws NoSuchEscalationJobException;


    /**
     * Returns the last escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching escalation job, or <code>null</code> if a matching
     *         escalation job could not be found
     */
    public EscalationJob fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator);


    /**
     * Returns the escalation jobs before and after the current escalation job in the
     * ordered set where companyId = &#63;.
     *
     * @param escalationJobIndex the primary key of the current escalation job
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next escalation job
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    public EscalationJob[] findByCompanyId_PrevAndNext(long escalationJobIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator) throws NoSuchEscalationJobException;


    /**
     * Removes all the escalation jobs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of escalation jobs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching escalation jobs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the escalation job in the entity cache if it is enabled.
     *
     * @param escalationJob the escalation job
     */
    public void cacheResult(EscalationJob escalationJob);


    /**
     * Caches the escalation jobs in the entity cache if it is enabled.
     *
     * @param escalationJobs the escalation jobs
     */
    public void cacheResult(java.util.List<EscalationJob> escalationJobs);


    /**
     * Creates a new escalation job with the primary key. Does not add the escalation job
     * to the database.
     *
     * @param escalationJobIndex the primary key for the new escalation job
     * @return the new escalation job
     */
    public EscalationJob create(long escalationJobIndex);


    /**
     * Removes the escalation job with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job that was removed
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    public EscalationJob remove(long escalationJobIndex) throws NoSuchEscalationJobException;


    public EscalationJob updateImpl(EscalationJob escalationJob);


    /**
     * Returns the escalation job with the primary key or throws a
     * <code>NoSuchEscalationJobException</code> if it could not be found.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    public EscalationJob findByPrimaryKey(long escalationJobIndex) throws NoSuchEscalationJobException;


    /**
     * Returns the escalation job with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job, or <code>null</code> if a escalation job with the
     *         primary key could not be found
     */
    public EscalationJob fetchByPrimaryKey(long escalationJobIndex);


    /**
     * Returns all the escalation jobs.
     *
     * @return the escalation jobs
     */
    public java.util.List<EscalationJob> findAll();


    /**
     * Returns a range of all the escalation jobs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @return the range of escalation jobs
     */
    public java.util.List<EscalationJob> findAll(int start, int end);


    /**
     * Returns an ordered range of all the escalation jobs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of escalation jobs
     */
    public java.util.List<EscalationJob> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator);


    /**
     * Returns an ordered range of all the escalation jobs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EscalationJobModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of escalation jobs
     * @param end the upper bound of the range of escalation jobs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of escalation jobs
     */
    public java.util.List<EscalationJob> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EscalationJob> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the escalation jobs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of escalation jobs.
     *
     * @return the number of escalation jobs
     */
    public int countAll();
}