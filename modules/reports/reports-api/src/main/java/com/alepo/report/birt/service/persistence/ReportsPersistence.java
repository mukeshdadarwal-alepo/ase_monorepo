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

import com.alepo.report.birt.exception.NoSuchReportsException;
import com.alepo.report.birt.model.Reports;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the reports service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ReportsUtil
 * @generated
 */
@ProviderType
public interface ReportsPersistence extends BasePersistence<Reports>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link ReportsUtil}
     * to access the reports persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the reportses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching reportses
     */
    public java.util.List<Reports> findByCompanyId(long companyId);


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
    public java.util.List<Reports> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<Reports> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator);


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
    public java.util.List<Reports> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reports
     * @throws NoSuchReportsException if a matching reports could not be found
     */
    public Reports findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator)
            throws NoSuchReportsException;


    /**
     * Returns the first reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reports, or <code>null</code> if a matching reports
     *         could not be found
     */
    public Reports fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator);


    /**
     * Returns the last reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reports
     * @throws NoSuchReportsException if a matching reports could not be found
     */
    public Reports findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator)
            throws NoSuchReportsException;


    /**
     * Returns the last reports in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reports, or <code>null</code> if a matching reports could
     *         not be found
     */
    public Reports fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator);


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
    public Reports[] findByCompanyId_PrevAndNext(long reportIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator) throws NoSuchReportsException;


    /**
     * Removes all the reportses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of reportses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching reportses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the reports in the entity cache if it is enabled.
     *
     * @param reports the reports
     */
    public void cacheResult(Reports reports);


    /**
     * Caches the reportses in the entity cache if it is enabled.
     *
     * @param reportses the reportses
     */
    public void cacheResult(java.util.List<Reports> reportses);


    /**
     * Creates a new reports with the primary key. Does not add the reports to the
     * database.
     *
     * @param reportIndex the primary key for the new reports
     * @return the new reports
     */
    public Reports create(long reportIndex);


    /**
     * Removes the reports with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param reportIndex the primary key of the reports
     * @return the reports that was removed
     * @throws NoSuchReportsException if a reports with the primary key could not be found
     */
    public Reports remove(long reportIndex) throws NoSuchReportsException;


    public Reports updateImpl(Reports reports);


    /**
     * Returns the reports with the primary key or throws a
     * <code>NoSuchReportsException</code> if it could not be found.
     *
     * @param reportIndex the primary key of the reports
     * @return the reports
     * @throws NoSuchReportsException if a reports with the primary key could not be found
     */
    public Reports findByPrimaryKey(long reportIndex) throws NoSuchReportsException;


    /**
     * Returns the reports with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param reportIndex the primary key of the reports
     * @return the reports, or <code>null</code> if a reports with the primary key could
     *         not be found
     */
    public Reports fetchByPrimaryKey(long reportIndex);


    /**
     * Returns all the reportses.
     *
     * @return the reportses
     */
    public java.util.List<Reports> findAll();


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
    public java.util.List<Reports> findAll(int start, int end);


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
    public java.util.List<Reports> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator);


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
    public java.util.List<Reports> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Reports> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the reportses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of reportses.
     *
     * @return the number of reportses
     */
    public int countAll();
}