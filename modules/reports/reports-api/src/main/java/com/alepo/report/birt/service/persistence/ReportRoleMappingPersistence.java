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

import com.alepo.report.birt.exception.NoSuchReportRoleMappingException;
import com.alepo.report.birt.model.ReportRoleMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the report role mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ReportRoleMappingUtil
 * @generated
 */
@ProviderType
public interface ReportRoleMappingPersistence extends BasePersistence<ReportRoleMapping>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ReportRoleMappingUtil} to access the report role mapping persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the report role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching report role mappings
     */
    public java.util.List<ReportRoleMapping> findByCompanyId(long companyId);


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
    public java.util.List<ReportRoleMapping> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<ReportRoleMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator);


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
    public java.util.List<ReportRoleMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator, boolean useFinderCache);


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
    public ReportRoleMapping findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator) throws NoSuchReportRoleMappingException;


    /**
     * Returns the first report role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching report role mapping, or <code>null</code> if a matching
     *         report role mapping could not be found
     */
    public ReportRoleMapping fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator);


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
    public ReportRoleMapping findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator) throws NoSuchReportRoleMappingException;


    /**
     * Returns the last report role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching report role mapping, or <code>null</code> if a matching
     *         report role mapping could not be found
     */
    public ReportRoleMapping fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator);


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
    public ReportRoleMapping[] findByCompanyId_PrevAndNext(long mappingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator) throws NoSuchReportRoleMappingException;


    /**
     * Removes all the report role mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of report role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching report role mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the report role mapping in the entity cache if it is enabled.
     *
     * @param reportRoleMapping the report role mapping
     */
    public void cacheResult(ReportRoleMapping reportRoleMapping);


    /**
     * Caches the report role mappings in the entity cache if it is enabled.
     *
     * @param reportRoleMappings the report role mappings
     */
    public void cacheResult(java.util.List<ReportRoleMapping> reportRoleMappings);


    /**
     * Creates a new report role mapping with the primary key. Does not add the report
     * role mapping to the database.
     *
     * @param mappingIndex the primary key for the new report role mapping
     * @return the new report role mapping
     */
    public ReportRoleMapping create(long mappingIndex);


    /**
     * Removes the report role mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping that was removed
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    public ReportRoleMapping remove(long mappingIndex) throws NoSuchReportRoleMappingException;


    public ReportRoleMapping updateImpl(ReportRoleMapping reportRoleMapping);


    /**
     * Returns the report role mapping with the primary key or throws a
     * <code>NoSuchReportRoleMappingException</code> if it could not be found.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    public ReportRoleMapping findByPrimaryKey(long mappingIndex) throws NoSuchReportRoleMappingException;


    /**
     * Returns the report role mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping, or <code>null</code> if a report role mapping with
     *         the primary key could not be found
     */
    public ReportRoleMapping fetchByPrimaryKey(long mappingIndex);


    /**
     * Returns all the report role mappings.
     *
     * @return the report role mappings
     */
    public java.util.List<ReportRoleMapping> findAll();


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
    public java.util.List<ReportRoleMapping> findAll(int start, int end);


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
    public java.util.List<ReportRoleMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator);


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
    public java.util.List<ReportRoleMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ReportRoleMapping> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the report role mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of report role mappings.
     *
     * @return the number of report role mappings
     */
    public int countAll();
}