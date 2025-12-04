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

import com.alepo.report.birt.model.ReportRoleMapping;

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
 * The persistence utility for the report role mapping service. This utility wraps
 * <code>com.alepo.report.birt.service.persistence.impl.ReportRoleMappingPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ReportRoleMappingPersistence
 * @generated
 */
public class ReportRoleMappingUtil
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
    public static void clearCache(ReportRoleMapping reportRoleMapping)
    {
        getPersistence().clearCache(reportRoleMapping);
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
    public static Map<Serializable, ReportRoleMapping> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ReportRoleMapping> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ReportRoleMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ReportRoleMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ReportRoleMapping> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ReportRoleMapping update(ReportRoleMapping reportRoleMapping)
    {
        return getPersistence().update(reportRoleMapping);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ReportRoleMapping update(ReportRoleMapping reportRoleMapping, ServiceContext serviceContext)
    {
        return getPersistence().update(reportRoleMapping, serviceContext);
    }


    /**
     * Returns all the report role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching report role mappings
     */
    public static List<ReportRoleMapping> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the report role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @return the range of matching report role mappings
     */
    public static List<ReportRoleMapping> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the report role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching report role mappings
     */
    public static List<ReportRoleMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<ReportRoleMapping> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the report role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching report role mappings
     */
    public static List<ReportRoleMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<ReportRoleMapping> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first report role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching report role mapping
     * @throws NoSuchReportRoleMappingException if a matching report role mapping could
     *             not be found
     */
    public static ReportRoleMapping findByCompanyId_First(long companyId, OrderByComparator<ReportRoleMapping> orderByComparator)
            throws com.alepo.report.birt.exception.NoSuchReportRoleMappingException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first report role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching report role mapping, or <code>null</code> if a matching
     *         report role mapping could not be found
     */
    public static ReportRoleMapping fetchByCompanyId_First(long companyId, OrderByComparator<ReportRoleMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last report role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching report role mapping
     * @throws NoSuchReportRoleMappingException if a matching report role mapping could
     *             not be found
     */
    public static ReportRoleMapping findByCompanyId_Last(long companyId, OrderByComparator<ReportRoleMapping> orderByComparator)
            throws com.alepo.report.birt.exception.NoSuchReportRoleMappingException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last report role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching report role mapping, or <code>null</code> if a matching
     *         report role mapping could not be found
     */
    public static ReportRoleMapping fetchByCompanyId_Last(long companyId, OrderByComparator<ReportRoleMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the report role mappings before and after the current report role mapping
     * in the ordered set where companyId = &#63;.
     *
     * @param mappingIndex the primary key of the current report role mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next report role mapping
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    public static ReportRoleMapping[] findByCompanyId_PrevAndNext(long mappingIndex, long companyId,
            OrderByComparator<ReportRoleMapping> orderByComparator) throws com.alepo.report.birt.exception.NoSuchReportRoleMappingException
    {
        return getPersistence().findByCompanyId_PrevAndNext(mappingIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the report role mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of report role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching report role mappings
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the report role mapping in the entity cache if it is enabled.
     *
     * @param reportRoleMapping the report role mapping
     */
    public static void cacheResult(ReportRoleMapping reportRoleMapping)
    {
        getPersistence().cacheResult(reportRoleMapping);
    }


    /**
     * Caches the report role mappings in the entity cache if it is enabled.
     *
     * @param reportRoleMappings the report role mappings
     */
    public static void cacheResult(List<ReportRoleMapping> reportRoleMappings)
    {
        getPersistence().cacheResult(reportRoleMappings);
    }


    /**
     * Creates a new report role mapping with the primary key. Does not add the report
     * role mapping to the database.
     *
     * @param mappingIndex the primary key for the new report role mapping
     * @return the new report role mapping
     */
    public static ReportRoleMapping create(long mappingIndex)
    {
        return getPersistence().create(mappingIndex);
    }


    /**
     * Removes the report role mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping that was removed
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    public static ReportRoleMapping remove(long mappingIndex) throws com.alepo.report.birt.exception.NoSuchReportRoleMappingException
    {
        return getPersistence().remove(mappingIndex);
    }


    public static ReportRoleMapping updateImpl(ReportRoleMapping reportRoleMapping)
    {
        return getPersistence().updateImpl(reportRoleMapping);
    }


    /**
     * Returns the report role mapping with the primary key or throws a
     * <code>NoSuchReportRoleMappingException</code> if it could not be found.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    public static ReportRoleMapping findByPrimaryKey(long mappingIndex) throws com.alepo.report.birt.exception.NoSuchReportRoleMappingException
    {
        return getPersistence().findByPrimaryKey(mappingIndex);
    }


    /**
     * Returns the report role mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping, or <code>null</code> if a report role mapping with
     *         the primary key could not be found
     */
    public static ReportRoleMapping fetchByPrimaryKey(long mappingIndex)
    {
        return getPersistence().fetchByPrimaryKey(mappingIndex);
    }


    /**
     * Returns all the report role mappings.
     *
     * @return the report role mappings
     */
    public static List<ReportRoleMapping> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the report role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @return the range of report role mappings
     */
    public static List<ReportRoleMapping> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the report role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of report role mappings
     */
    public static List<ReportRoleMapping> findAll(int start, int end, OrderByComparator<ReportRoleMapping> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the report role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of report role mappings
     */
    public static List<ReportRoleMapping> findAll(int start, int end, OrderByComparator<ReportRoleMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the report role mappings from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of report role mappings.
     *
     * @return the number of report role mappings
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ReportRoleMappingPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ReportRoleMappingPersistence, ReportRoleMappingPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ReportRoleMappingPersistence.class);
        ServiceTracker<ReportRoleMappingPersistence, ReportRoleMappingPersistence> serviceTracker = new ServiceTracker<ReportRoleMappingPersistence, ReportRoleMappingPersistence>(
                bundle.getBundleContext(), ReportRoleMappingPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}