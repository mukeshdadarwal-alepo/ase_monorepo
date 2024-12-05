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

import com.alepo.se.crm.tt.model.EscalationJob;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the escalation job service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.EscalationJobPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EscalationJobPersistence
 * @generated
 */
public class EscalationJobUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(EscalationJob escalationJob)
    {
        getPersistence().clearCache(escalationJob);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, EscalationJob> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<EscalationJob> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<EscalationJob> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<EscalationJob> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<EscalationJob> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static EscalationJob update(EscalationJob escalationJob)
    {
        return getPersistence().update(escalationJob);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static EscalationJob update(EscalationJob escalationJob, ServiceContext serviceContext)
    {
        return getPersistence().update(escalationJob, serviceContext);
    }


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
    public static EscalationJob findByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId)
            throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException
    {
        return getPersistence().findByEscalationJobByTroubleTicket(troubleTicketIndex, companyId);
    }


    /**
     * Returns the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the matching escalation job, or <code>null</code> if a matching escalation
     *         job could not be found
     */
    public static EscalationJob fetchByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        return getPersistence().fetchByEscalationJobByTroubleTicket(troubleTicketIndex, companyId);
    }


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
    public static EscalationJob fetchByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByEscalationJobByTroubleTicket(troubleTicketIndex, companyId, useFinderCache);
    }


    /**
     * Removes the escalation job where troubleTicketIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the escalation job that was removed
     */
    public static EscalationJob removeByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId)
            throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException
    {
        return getPersistence().removeByEscalationJobByTroubleTicket(troubleTicketIndex, companyId);
    }


    /**
     * Returns the number of escalation jobs where troubleTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the number of matching escalation jobs
     */
    public static int countByEscalationJobByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        return getPersistence().countByEscalationJobByTroubleTicket(troubleTicketIndex, companyId);
    }


    /**
     * Returns all the escalation jobs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching escalation jobs
     */
    public static List<EscalationJob> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<EscalationJob> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<EscalationJob> findByCompanyId(long companyId, int start, int end, OrderByComparator<EscalationJob> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<EscalationJob> findByCompanyId(long companyId, int start, int end, OrderByComparator<EscalationJob> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static EscalationJob findByCompanyId_First(long companyId, OrderByComparator<EscalationJob> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching escalation job, or <code>null</code> if a matching
     *         escalation job could not be found
     */
    public static EscalationJob fetchByCompanyId_First(long companyId, OrderByComparator<EscalationJob> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static EscalationJob findByCompanyId_Last(long companyId, OrderByComparator<EscalationJob> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last escalation job in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching escalation job, or <code>null</code> if a matching
     *         escalation job could not be found
     */
    public static EscalationJob fetchByCompanyId_Last(long companyId, OrderByComparator<EscalationJob> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static EscalationJob[] findByCompanyId_PrevAndNext(long escalationJobIndex, long companyId,
            OrderByComparator<EscalationJob> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException
    {
        return getPersistence().findByCompanyId_PrevAndNext(escalationJobIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the escalation jobs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of escalation jobs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching escalation jobs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the escalation job in the entity cache if it is enabled.
     *
     * @param escalationJob the escalation job
     */
    public static void cacheResult(EscalationJob escalationJob)
    {
        getPersistence().cacheResult(escalationJob);
    }


    /**
     * Caches the escalation jobs in the entity cache if it is enabled.
     *
     * @param escalationJobs the escalation jobs
     */
    public static void cacheResult(List<EscalationJob> escalationJobs)
    {
        getPersistence().cacheResult(escalationJobs);
    }


    /**
     * Creates a new escalation job with the primary key. Does not add the escalation job
     * to the database.
     *
     * @param escalationJobIndex the primary key for the new escalation job
     * @return the new escalation job
     */
    public static EscalationJob create(long escalationJobIndex)
    {
        return getPersistence().create(escalationJobIndex);
    }


    /**
     * Removes the escalation job with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job that was removed
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    public static EscalationJob remove(long escalationJobIndex) throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException
    {
        return getPersistence().remove(escalationJobIndex);
    }


    public static EscalationJob updateImpl(EscalationJob escalationJob)
    {
        return getPersistence().updateImpl(escalationJob);
    }


    /**
     * Returns the escalation job with the primary key or throws a
     * <code>NoSuchEscalationJobException</code> if it could not be found.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job
     * @throws NoSuchEscalationJobException if a escalation job with the primary key could
     *             not be found
     */
    public static EscalationJob findByPrimaryKey(long escalationJobIndex) throws com.alepo.se.crm.tt.exception.NoSuchEscalationJobException
    {
        return getPersistence().findByPrimaryKey(escalationJobIndex);
    }


    /**
     * Returns the escalation job with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param escalationJobIndex the primary key of the escalation job
     * @return the escalation job, or <code>null</code> if a escalation job with the
     *         primary key could not be found
     */
    public static EscalationJob fetchByPrimaryKey(long escalationJobIndex)
    {
        return getPersistence().fetchByPrimaryKey(escalationJobIndex);
    }


    /**
     * Returns all the escalation jobs.
     *
     * @return the escalation jobs
     */
    public static List<EscalationJob> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<EscalationJob> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<EscalationJob> findAll(int start, int end, OrderByComparator<EscalationJob> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<EscalationJob> findAll(int start, int end, OrderByComparator<EscalationJob> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the escalation jobs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of escalation jobs.
     *
     * @return the number of escalation jobs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static EscalationJobPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<EscalationJobPersistence, EscalationJobPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(EscalationJobPersistence.class);
        ServiceTracker<EscalationJobPersistence, EscalationJobPersistence> serviceTracker = new ServiceTracker<EscalationJobPersistence, EscalationJobPersistence>(
                bundle.getBundleContext(), EscalationJobPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}