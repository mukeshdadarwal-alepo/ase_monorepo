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
package com.alepo.se.extension.service.persistence;

import com.alepo.se.extension.exception.NoSuchPortletFieldsTableException;
import com.alepo.se.extension.model.PortletFieldsTable;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the portlet fields table service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsTableUtil
 * @generated
 */
@ProviderType
public interface PortletFieldsTablePersistence extends BasePersistence<PortletFieldsTable>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PortletFieldsTableUtil} to access the portlet fields table persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the portlet fields tables where portletName = &#63; and companyId =
     * &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @return the matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByPortletName(String portletName, long companyId);


    /**
     * Returns a range of all the portlet fields tables where portletName = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @return the range of matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the portlet fields tables where portletName = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator);


    /**
     * Returns an ordered range of all the portlet fields tables where portletName = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    public PortletFieldsTable findByPortletName_First(String portletName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator) throws NoSuchPortletFieldsTableException;


    /**
     * Returns the first portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    public PortletFieldsTable fetchByPortletName_First(String portletName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator);


    /**
     * Returns the last portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    public PortletFieldsTable findByPortletName_Last(String portletName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator) throws NoSuchPortletFieldsTableException;


    /**
     * Returns the last portlet fields table in the ordered set where portletName = &#63;
     * and companyId = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    public PortletFieldsTable fetchByPortletName_Last(String portletName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator);


    /**
     * Returns the portlet fields tables before and after the current portlet fields table
     * in the ordered set where portletName = &#63; and companyId = &#63;.
     *
     * @param id the primary key of the current portlet fields table
     * @param portletName the portlet name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    public PortletFieldsTable[] findByPortletName_PrevAndNext(long id, String portletName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator) throws NoSuchPortletFieldsTableException;


    /**
     * Removes all the portlet fields tables where portletName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     */
    public void removeByPortletName(String portletName, long companyId);


    /**
     * Returns the number of portlet fields tables where portletName = &#63; and companyId
     * = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @return the number of matching portlet fields tables
     */
    public int countByPortletName(String portletName, long companyId);


    /**
     * Returns all the portlet fields tables where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByCompanyId(long companyId);


    /**
     * Returns a range of all the portlet fields tables where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @return the range of matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the portlet fields tables where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator);


    /**
     * Returns an ordered range of all the portlet fields tables where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    public PortletFieldsTable findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator) throws NoSuchPortletFieldsTableException;


    /**
     * Returns the first portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    public PortletFieldsTable fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator);


    /**
     * Returns the last portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table
     * @throws NoSuchPortletFieldsTableException if a matching portlet fields table could
     *             not be found
     */
    public PortletFieldsTable findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator) throws NoSuchPortletFieldsTableException;


    /**
     * Returns the last portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    public PortletFieldsTable fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator);


    /**
     * Returns the portlet fields tables before and after the current portlet fields table
     * in the ordered set where companyId = &#63;.
     *
     * @param id the primary key of the current portlet fields table
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    public PortletFieldsTable[] findByCompanyId_PrevAndNext(long id, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator) throws NoSuchPortletFieldsTableException;


    /**
     * Removes all the portlet fields tables where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of portlet fields tables where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching portlet fields tables
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the portlet fields table in the entity cache if it is enabled.
     *
     * @param portletFieldsTable the portlet fields table
     */
    public void cacheResult(PortletFieldsTable portletFieldsTable);


    /**
     * Caches the portlet fields tables in the entity cache if it is enabled.
     *
     * @param portletFieldsTables the portlet fields tables
     */
    public void cacheResult(java.util.List<PortletFieldsTable> portletFieldsTables);


    /**
     * Creates a new portlet fields table with the primary key. Does not add the portlet
     * fields table to the database.
     *
     * @param id the primary key for the new portlet fields table
     * @return the new portlet fields table
     */
    public PortletFieldsTable create(long id);


    /**
     * Removes the portlet fields table with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table that was removed
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    public PortletFieldsTable remove(long id) throws NoSuchPortletFieldsTableException;


    public PortletFieldsTable updateImpl(PortletFieldsTable portletFieldsTable);


    /**
     * Returns the portlet fields table with the primary key or throws a
     * <code>NoSuchPortletFieldsTableException</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    public PortletFieldsTable findByPrimaryKey(long id) throws NoSuchPortletFieldsTableException;


    /**
     * Returns the portlet fields table with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table, or <code>null</code> if a portlet fields table
     *         with the primary key could not be found
     */
    public PortletFieldsTable fetchByPrimaryKey(long id);


    /**
     * Returns all the portlet fields tables.
     *
     * @return the portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findAll();


    /**
     * Returns a range of all the portlet fields tables.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @return the range of portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findAll(int start, int end);


    /**
     * Returns an ordered range of all the portlet fields tables.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator);


    /**
     * Returns an ordered range of all the portlet fields tables.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortletFieldsTableModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of portlet fields tables
     * @param end the upper bound of the range of portlet fields tables (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of portlet fields tables
     */
    public java.util.List<PortletFieldsTable> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PortletFieldsTable> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the portlet fields tables from the database.
     */
    public void removeAll();


    /**
     * Returns the number of portlet fields tables.
     *
     * @return the number of portlet fields tables
     */
    public int countAll();
}