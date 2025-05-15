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

import com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorActivityLogException;
import com.alepo.se.crm.pc.model.PackageAdvisorActivityLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the package advisor activity log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorActivityLogUtil
 * @generated
 */
@ProviderType
public interface PackageAdvisorActivityLogPersistence extends BasePersistence<PackageAdvisorActivityLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PackageAdvisorActivityLogUtil} to access the package advisor activity log
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the package advisor activity logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the package advisor activity logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @return the range of matching package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the package advisor activity logs where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator);


    /**
     * Returns an ordered range of all the package advisor activity logs where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a matching package advisor
     *             activity log could not be found
     */
    public PackageAdvisorActivityLog findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
            throws NoSuchPackageAdvisorActivityLogException;


    /**
     * Returns the first package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor activity log, or <code>null</code> if a
     *         matching package advisor activity log could not be found
     */
    public PackageAdvisorActivityLog fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator);


    /**
     * Returns the last package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a matching package advisor
     *             activity log could not be found
     */
    public PackageAdvisorActivityLog findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
            throws NoSuchPackageAdvisorActivityLogException;


    /**
     * Returns the last package advisor activity log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor activity log, or <code>null</code> if a
     *         matching package advisor activity log could not be found
     */
    public PackageAdvisorActivityLog fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator);


    /**
     * Returns the package advisor activity logs before and after the current package
     * advisor activity log in the ordered set where companyId = &#63;.
     *
     * @param packageAdvisorActivityLogID the primary key of the current package advisor
     *            activity log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a package advisor activity log
     *             with the primary key could not be found
     */
    public PackageAdvisorActivityLog[] findByCompanyId_PrevAndNext(long packageAdvisorActivityLogID, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator)
            throws NoSuchPackageAdvisorActivityLogException;


    /**
     * Removes all the package advisor activity logs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of package advisor activity logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching package advisor activity logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the package advisor activity log in the entity cache if it is enabled.
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     */
    public void cacheResult(PackageAdvisorActivityLog packageAdvisorActivityLog);


    /**
     * Caches the package advisor activity logs in the entity cache if it is enabled.
     *
     * @param packageAdvisorActivityLogs the package advisor activity logs
     */
    public void cacheResult(java.util.List<PackageAdvisorActivityLog> packageAdvisorActivityLogs);


    /**
     * Creates a new package advisor activity log with the primary key. Does not add the
     * package advisor activity log to the database.
     *
     * @param packageAdvisorActivityLogID the primary key for the new package advisor
     *            activity log
     * @return the new package advisor activity log
     */
    public PackageAdvisorActivityLog create(long packageAdvisorActivityLogID);


    /**
     * Removes the package advisor activity log with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log that was removed
     * @throws NoSuchPackageAdvisorActivityLogException if a package advisor activity log
     *             with the primary key could not be found
     */
    public PackageAdvisorActivityLog remove(long packageAdvisorActivityLogID) throws NoSuchPackageAdvisorActivityLogException;


    public PackageAdvisorActivityLog updateImpl(PackageAdvisorActivityLog packageAdvisorActivityLog);


    /**
     * Returns the package advisor activity log with the primary key or throws a
     * <code>NoSuchPackageAdvisorActivityLogException</code> if it could not be found.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log
     * @throws NoSuchPackageAdvisorActivityLogException if a package advisor activity log
     *             with the primary key could not be found
     */
    public PackageAdvisorActivityLog findByPrimaryKey(long packageAdvisorActivityLogID) throws NoSuchPackageAdvisorActivityLogException;


    /**
     * Returns the package advisor activity log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log, or <code>null</code> if a package advisor
     *         activity log with the primary key could not be found
     */
    public PackageAdvisorActivityLog fetchByPrimaryKey(long packageAdvisorActivityLogID);


    /**
     * Returns all the package advisor activity logs.
     *
     * @return the package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findAll();


    /**
     * Returns a range of all the package advisor activity logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @return the range of package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the package advisor activity logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator);


    /**
     * Returns an ordered range of all the package advisor activity logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of package advisor activity logs
     */
    public java.util.List<PackageAdvisorActivityLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisorActivityLog> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the package advisor activity logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of package advisor activity logs.
     *
     * @return the number of package advisor activity logs
     */
    public int countAll();
}