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
package com.alepo.report.birt.service.persistence;

import com.alepo.report.birt.model.Reports;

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
 * The persistence utility for the reports service. This utility wraps
 * <code>com.alepo.report.birt.service.persistence.impl.ReportsPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ReportsPersistence
 * @generated
 */
public class ReportsUtil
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
    public static void clearCache(Reports reports)
    {
        getPersistence().clearCache(reports);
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
    public static Map<Serializable, Reports> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Reports> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Reports> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Reports> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<Reports> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Reports update(Reports reports)
    {
        return getPersistence().update(reports);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Reports update(Reports reports, ServiceContext serviceContext)
    {
        return getPersistence().update(reports, serviceContext);
    }


    /**
     * Returns all the reportses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching reportses
     */
    public static List<Reports> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the reportses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reportses
     * @param end the upper bound of the range of reportses (not inclusive)
     * @return the range of matching reportses
     */
    public static List<Reports> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the reportses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reportses
     * @param end the upper bound of the range of reportses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching reportses
     */
    public static List<Reports> findByCompanyId(long companyId, int start, int end, OrderByComparator<Reports> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the reportses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reportses
     * @param end the upper bound of the range of reportses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching reportses
     */
    public static List<Reports> findByCompanyId(long companyId, int start, int end, OrderByComparator<Reports> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reports
     * @throws NoSuchReportsException if a matching reports could not be found
     */
    public static Reports findByCompanyId_First(long companyId, OrderByComparator<Reports> orderByComparator)
            throws com.alepo.report.birt.exception.NoSuchReportsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reports, or <code>null</code> if a matching reports
     *         could not be found
     */
    public static Reports fetchByCompanyId_First(long companyId, OrderByComparator<Reports> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reports
     * @throws NoSuchReportsException if a matching reports could not be found
     */
    public static Reports findByCompanyId_Last(long companyId, OrderByComparator<Reports> orderByComparator)
            throws com.alepo.report.birt.exception.NoSuchReportsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reports, or <code>null</code> if a matching reports could
     *         not be found
     */
    public static Reports fetchByCompanyId_Last(long companyId, OrderByComparator<Reports> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the reportses before and after the current reports in the ordered set where
     * companyId = &#63;.
     *
     * @param reportIndex the primary key of the current reports
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next reports
     * @throws NoSuchReportsException if a reports with the primary key could not be found
     */
    public static Reports[] findByCompanyId_PrevAndNext(long reportIndex, long companyId, OrderByComparator<Reports> orderByComparator)
            throws com.alepo.report.birt.exception.NoSuchReportsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(reportIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the reportses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of reportses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching reportses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the reports in the entity cache if it is enabled.
     *
     * @param reports the reports
     */
    public static void cacheResult(Reports reports)
    {
        getPersistence().cacheResult(reports);
    }


    /**
     * Caches the reportses in the entity cache if it is enabled.
     *
     * @param reportses the reportses
     */
    public static void cacheResult(List<Reports> reportses)
    {
        getPersistence().cacheResult(reportses);
    }


    /**
     * Creates a new reports with the primary key. Does not add the reports to the
     * database.
     *
     * @param reportIndex the primary key for the new reports
     * @return the new reports
     */
    public static Reports create(long reportIndex)
    {
        return getPersistence().create(reportIndex);
    }


    /**
     * Removes the reports with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param reportIndex the primary key of the reports
     * @return the reports that was removed
     * @throws NoSuchReportsException if a reports with the primary key could not be found
     */
    public static Reports remove(long reportIndex) throws com.alepo.report.birt.exception.NoSuchReportsException
    {
        return getPersistence().remove(reportIndex);
    }


    public static Reports updateImpl(Reports reports)
    {
        return getPersistence().updateImpl(reports);
    }


    /**
     * Returns the reports with the primary key or throws a
     * <code>NoSuchReportsException</code> if it could not be found.
     *
     * @param reportIndex the primary key of the reports
     * @return the reports
     * @throws NoSuchReportsException if a reports with the primary key could not be found
     */
    public static Reports findByPrimaryKey(long reportIndex) throws com.alepo.report.birt.exception.NoSuchReportsException
    {
        return getPersistence().findByPrimaryKey(reportIndex);
    }


    /**
     * Returns the reports with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param reportIndex the primary key of the reports
     * @return the reports, or <code>null</code> if a reports with the primary key could
     *         not be found
     */
    public static Reports fetchByPrimaryKey(long reportIndex)
    {
        return getPersistence().fetchByPrimaryKey(reportIndex);
    }


    /**
     * Returns all the reportses.
     *
     * @return the reportses
     */
    public static List<Reports> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the reportses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reportses
     * @param end the upper bound of the range of reportses (not inclusive)
     * @return the range of reportses
     */
    public static List<Reports> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the reportses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reportses
     * @param end the upper bound of the range of reportses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of reportses
     */
    public static List<Reports> findAll(int start, int end, OrderByComparator<Reports> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the reportses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reportses
     * @param end the upper bound of the range of reportses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of reportses
     */
    public static List<Reports> findAll(int start, int end, OrderByComparator<Reports> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the reportses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of reportses.
     *
     * @return the number of reportses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ReportsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ReportsPersistence, ReportsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ReportsPersistence.class);
        ServiceTracker<ReportsPersistence, ReportsPersistence> serviceTracker = new ServiceTracker<ReportsPersistence, ReportsPersistence>(
                bundle.getBundleContext(), ReportsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}