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

import com.alepo.se.crm.pc.exception.NoSuchPackageAdvisorException;
import com.alepo.se.crm.pc.model.PackageAdvisor;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the package advisor service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorUtil
 * @generated
 */
@ProviderType
public interface PackageAdvisorPersistence extends BasePersistence<PackageAdvisor>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PackageAdvisorUtil} to access the package advisor persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the package advisors where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching package advisors
     */
    public java.util.List<PackageAdvisor> findByCompanyId(long companyId);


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
    public java.util.List<PackageAdvisor> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<PackageAdvisor> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator);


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
    public java.util.List<PackageAdvisor> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator, boolean useFinderCache);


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
    public PackageAdvisor findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator)
            throws NoSuchPackageAdvisorException;


    /**
     * Returns the first package advisor in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching package advisor, or <code>null</code> if a matching
     *         package advisor could not be found
     */
    public PackageAdvisor fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator);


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
    public PackageAdvisor findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator)
            throws NoSuchPackageAdvisorException;


    /**
     * Returns the last package advisor in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching package advisor, or <code>null</code> if a matching
     *         package advisor could not be found
     */
    public PackageAdvisor fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator);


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
    public PackageAdvisor[] findByCompanyId_PrevAndNext(long packageAdvisorID, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator) throws NoSuchPackageAdvisorException;


    /**
     * Removes all the package advisors where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of package advisors where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching package advisors
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the package advisor in the entity cache if it is enabled.
     *
     * @param packageAdvisor the package advisor
     */
    public void cacheResult(PackageAdvisor packageAdvisor);


    /**
     * Caches the package advisors in the entity cache if it is enabled.
     *
     * @param packageAdvisors the package advisors
     */
    public void cacheResult(java.util.List<PackageAdvisor> packageAdvisors);


    /**
     * Creates a new package advisor with the primary key. Does not add the package
     * advisor to the database.
     *
     * @param packageAdvisorID the primary key for the new package advisor
     * @return the new package advisor
     */
    public PackageAdvisor create(long packageAdvisorID);


    /**
     * Removes the package advisor with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor that was removed
     * @throws NoSuchPackageAdvisorException if a package advisor with the primary key
     *             could not be found
     */
    public PackageAdvisor remove(long packageAdvisorID) throws NoSuchPackageAdvisorException;


    public PackageAdvisor updateImpl(PackageAdvisor packageAdvisor);


    /**
     * Returns the package advisor with the primary key or throws a
     * <code>NoSuchPackageAdvisorException</code> if it could not be found.
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor
     * @throws NoSuchPackageAdvisorException if a package advisor with the primary key
     *             could not be found
     */
    public PackageAdvisor findByPrimaryKey(long packageAdvisorID) throws NoSuchPackageAdvisorException;


    /**
     * Returns the package advisor with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor, or <code>null</code> if a package advisor with the
     *         primary key could not be found
     */
    public PackageAdvisor fetchByPrimaryKey(long packageAdvisorID);


    /**
     * Returns all the package advisors.
     *
     * @return the package advisors
     */
    public java.util.List<PackageAdvisor> findAll();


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
    public java.util.List<PackageAdvisor> findAll(int start, int end);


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
    public java.util.List<PackageAdvisor> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator);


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
    public java.util.List<PackageAdvisor> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PackageAdvisor> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the package advisors from the database.
     */
    public void removeAll();


    /**
     * Returns the number of package advisors.
     *
     * @return the number of package advisors
     */
    public int countAll();
}