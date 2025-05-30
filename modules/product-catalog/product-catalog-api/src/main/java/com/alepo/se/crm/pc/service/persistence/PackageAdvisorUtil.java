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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.PackageAdvisor;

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
 * The persistence utility for the package advisor service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.PackageAdvisorPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorPersistence
 * @generated
 */
public class PackageAdvisorUtil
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
    public static void clearCache(PackageAdvisor packageAdvisor)
    {
        getPersistence().clearCache(packageAdvisor);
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
    public static Map<Serializable, PackageAdvisor> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PackageAdvisor> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PackageAdvisor> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PackageAdvisor> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PackageAdvisor> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PackageAdvisor update(PackageAdvisor packageAdvisor)
    {
        return getPersistence().update(packageAdvisor);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PackageAdvisor update(PackageAdvisor packageAdvisor, ServiceContext serviceContext)
    {
        return getPersistence().update(packageAdvisor, serviceContext);
    }


    /**
     * Returns all the package advisors where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching package advisors
     */
    public static List<PackageAdvisor> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the package advisors where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisors
     * @param end the upper bound of the range of package advisors (not inclusive)
     * @return the range of matching package advisors
     */
    public static List<PackageAdvisor> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the package advisors where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisors
     * @param end the upper bound of the range of package advisors (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching package advisors
     */
    public static List<PackageAdvisor> findByCompanyId(long companyId, int start, int end, OrderByComparator<PackageAdvisor> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the package advisors where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisors
     * @param end the upper bound of the range of package advisors (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching package advisors
     */
    public static List<PackageAdvisor> findByCompanyId(long companyId, int start, int end, OrderByComparator<PackageAdvisor> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first package advisor in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor
     * @throws NoSuchPackageAdvisorException if a matching package advisor could not be
     *             found
     */
    public static PackageAdvisor findByCompanyId_First(long companyId, OrderByComparator<PackageAdvisor> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first package advisor in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor, or <code>null</code> if a matching
     *         package advisor could not be found
     */
    public static PackageAdvisor fetchByCompanyId_First(long companyId, OrderByComparator<PackageAdvisor> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last package advisor in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor
     * @throws NoSuchPackageAdvisorException if a matching package advisor could not be
     *             found
     */
    public static PackageAdvisor findByCompanyId_Last(long companyId, OrderByComparator<PackageAdvisor> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last package advisor in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor, or <code>null</code> if a matching
     *         package advisor could not be found
     */
    public static PackageAdvisor fetchByCompanyId_Last(long companyId, OrderByComparator<PackageAdvisor> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the package advisors before and after the current package advisor in the
     * ordered set where companyId = &#63;.
     *
     * @param packageAdvisorID the primary key of the current package advisor
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next package advisor
     * @throws NoSuchPackageAdvisorException if a package advisor with the primary key
     *             could not be found
     */
    public static PackageAdvisor[] findByCompanyId_PrevAndNext(long packageAdvisorID, long companyId,
            OrderByComparator<PackageAdvisor> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorException
    {
        return getPersistence().findByCompanyId_PrevAndNext(packageAdvisorID, companyId, orderByComparator);
    }


    /**
     * Removes all the package advisors where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of package advisors where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching package advisors
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the package advisor in the entity cache if it is enabled.
     *
     * @param packageAdvisor the package advisor
     */
    public static void cacheResult(PackageAdvisor packageAdvisor)
    {
        getPersistence().cacheResult(packageAdvisor);
    }


    /**
     * Caches the package advisors in the entity cache if it is enabled.
     *
     * @param packageAdvisors the package advisors
     */
    public static void cacheResult(List<PackageAdvisor> packageAdvisors)
    {
        getPersistence().cacheResult(packageAdvisors);
    }


    /**
     * Creates a new package advisor with the primary key. Does not add the package
     * advisor to the database.
     *
     * @param packageAdvisorID the primary key for the new package advisor
     * @return the new package advisor
     */
    public static PackageAdvisor create(long packageAdvisorID)
    {
        return getPersistence().create(packageAdvisorID);
    }


    /**
     * Removes the package advisor with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor that was removed
     * @throws NoSuchPackageAdvisorException if a package advisor with the primary key
     *             could not be found
     */
    public static PackageAdvisor remove(long packageAdvisorID) throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorException
    {
        return getPersistence().remove(packageAdvisorID);
    }


    public static PackageAdvisor updateImpl(PackageAdvisor packageAdvisor)
    {
        return getPersistence().updateImpl(packageAdvisor);
    }


    /**
     * Returns the package advisor with the primary key or throws a
     * <code>NoSuchPackageAdvisorException</code> if it could not be found.
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor
     * @throws NoSuchPackageAdvisorException if a package advisor with the primary key
     *             could not be found
     */
    public static PackageAdvisor findByPrimaryKey(long packageAdvisorID) throws com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorException
    {
        return getPersistence().findByPrimaryKey(packageAdvisorID);
    }


    /**
     * Returns the package advisor with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor, or <code>null</code> if a package advisor with the
     *         primary key could not be found
     */
    public static PackageAdvisor fetchByPrimaryKey(long packageAdvisorID)
    {
        return getPersistence().fetchByPrimaryKey(packageAdvisorID);
    }


    /**
     * Returns all the package advisors.
     *
     * @return the package advisors
     */
    public static List<PackageAdvisor> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the package advisors.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisors
     * @param end the upper bound of the range of package advisors (not inclusive)
     * @return the range of package advisors
     */
    public static List<PackageAdvisor> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the package advisors.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisors
     * @param end the upper bound of the range of package advisors (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of package advisors
     */
    public static List<PackageAdvisor> findAll(int start, int end, OrderByComparator<PackageAdvisor> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the package advisors.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PackageAdvisorModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisors
     * @param end the upper bound of the range of package advisors (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of package advisors
     */
    public static List<PackageAdvisor> findAll(int start, int end, OrderByComparator<PackageAdvisor> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the package advisors from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of package advisors.
     *
     * @return the number of package advisors
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PackageAdvisorPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PackageAdvisorPersistence, PackageAdvisorPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PackageAdvisorPersistence.class);
        ServiceTracker<PackageAdvisorPersistence, PackageAdvisorPersistence> serviceTracker = new ServiceTracker<PackageAdvisorPersistence, PackageAdvisorPersistence>(
                bundle.getBundleContext(), PackageAdvisorPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}