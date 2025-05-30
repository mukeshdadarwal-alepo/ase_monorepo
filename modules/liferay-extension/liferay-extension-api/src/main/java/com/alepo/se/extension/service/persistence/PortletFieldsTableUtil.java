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

import com.alepo.se.extension.model.PortletFieldsTable;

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
 * The persistence utility for the portlet fields table service. This utility wraps
 * <code>com.alepo.se.extension.service.persistence.impl.PortletFieldsTablePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PortletFieldsTablePersistence
 * @generated
 */
public class PortletFieldsTableUtil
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
    public static void clearCache(PortletFieldsTable portletFieldsTable)
    {
        getPersistence().clearCache(portletFieldsTable);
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
    public static Map<Serializable, PortletFieldsTable> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PortletFieldsTable> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PortletFieldsTable> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PortletFieldsTable> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PortletFieldsTable update(PortletFieldsTable portletFieldsTable)
    {
        return getPersistence().update(portletFieldsTable);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PortletFieldsTable update(PortletFieldsTable portletFieldsTable, ServiceContext serviceContext)
    {
        return getPersistence().update(portletFieldsTable, serviceContext);
    }


    /**
     * Returns all the portlet fields tables where portletName = &#63; and companyId =
     * &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @return the matching portlet fields tables
     */
    public static List<PortletFieldsTable> findByPortletName(String portletName, long companyId)
    {
        return getPersistence().findByPortletName(portletName, companyId);
    }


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
    public static List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end)
    {
        return getPersistence().findByPortletName(portletName, companyId, start, end);
    }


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
    public static List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().findByPortletName(portletName, companyId, start, end, orderByComparator);
    }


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
    public static List<PortletFieldsTable> findByPortletName(String portletName, long companyId, int start, int end,
            OrderByComparator<PortletFieldsTable> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPortletName(portletName, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static PortletFieldsTable findByPortletName_First(String portletName, long companyId,
            OrderByComparator<PortletFieldsTable> orderByComparator) throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().findByPortletName_First(portletName, companyId, orderByComparator);
    }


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
    public static PortletFieldsTable fetchByPortletName_First(String portletName, long companyId,
            OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().fetchByPortletName_First(portletName, companyId, orderByComparator);
    }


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
    public static PortletFieldsTable findByPortletName_Last(String portletName, long companyId,
            OrderByComparator<PortletFieldsTable> orderByComparator) throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().findByPortletName_Last(portletName, companyId, orderByComparator);
    }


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
    public static PortletFieldsTable fetchByPortletName_Last(String portletName, long companyId,
            OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().fetchByPortletName_Last(portletName, companyId, orderByComparator);
    }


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
    public static PortletFieldsTable[] findByPortletName_PrevAndNext(long id, String portletName, long companyId,
            OrderByComparator<PortletFieldsTable> orderByComparator) throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().findByPortletName_PrevAndNext(id, portletName, companyId, orderByComparator);
    }


    /**
     * Removes all the portlet fields tables where portletName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     */
    public static void removeByPortletName(String portletName, long companyId)
    {
        getPersistence().removeByPortletName(portletName, companyId);
    }


    /**
     * Returns the number of portlet fields tables where portletName = &#63; and companyId
     * = &#63;.
     *
     * @param portletName the portlet name
     * @param companyId the company ID
     * @return the number of matching portlet fields tables
     */
    public static int countByPortletName(String portletName, long companyId)
    {
        return getPersistence().countByPortletName(portletName, companyId);
    }


    /**
     * Returns all the portlet fields tables where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching portlet fields tables
     */
    public static List<PortletFieldsTable> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<PortletFieldsTable> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PortletFieldsTable> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static PortletFieldsTable findByCompanyId_First(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    public static PortletFieldsTable fetchByCompanyId_First(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static PortletFieldsTable findByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last portlet fields table in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching portlet fields table, or <code>null</code> if a matching
     *         portlet fields table could not be found
     */
    public static PortletFieldsTable fetchByCompanyId_Last(long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static PortletFieldsTable[] findByCompanyId_PrevAndNext(long id, long companyId, OrderByComparator<PortletFieldsTable> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().findByCompanyId_PrevAndNext(id, companyId, orderByComparator);
    }


    /**
     * Removes all the portlet fields tables where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of portlet fields tables where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching portlet fields tables
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the portlet fields table in the entity cache if it is enabled.
     *
     * @param portletFieldsTable the portlet fields table
     */
    public static void cacheResult(PortletFieldsTable portletFieldsTable)
    {
        getPersistence().cacheResult(portletFieldsTable);
    }


    /**
     * Caches the portlet fields tables in the entity cache if it is enabled.
     *
     * @param portletFieldsTables the portlet fields tables
     */
    public static void cacheResult(List<PortletFieldsTable> portletFieldsTables)
    {
        getPersistence().cacheResult(portletFieldsTables);
    }


    /**
     * Creates a new portlet fields table with the primary key. Does not add the portlet
     * fields table to the database.
     *
     * @param id the primary key for the new portlet fields table
     * @return the new portlet fields table
     */
    public static PortletFieldsTable create(long id)
    {
        return getPersistence().create(id);
    }


    /**
     * Removes the portlet fields table with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table that was removed
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    public static PortletFieldsTable remove(long id) throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().remove(id);
    }


    public static PortletFieldsTable updateImpl(PortletFieldsTable portletFieldsTable)
    {
        return getPersistence().updateImpl(portletFieldsTable);
    }


    /**
     * Returns the portlet fields table with the primary key or throws a
     * <code>NoSuchPortletFieldsTableException</code> if it could not be found.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table
     * @throws NoSuchPortletFieldsTableException if a portlet fields table with the
     *             primary key could not be found
     */
    public static PortletFieldsTable findByPrimaryKey(long id) throws com.alepo.se.extension.exception.NoSuchPortletFieldsTableException
    {
        return getPersistence().findByPrimaryKey(id);
    }


    /**
     * Returns the portlet fields table with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param id the primary key of the portlet fields table
     * @return the portlet fields table, or <code>null</code> if a portlet fields table
     *         with the primary key could not be found
     */
    public static PortletFieldsTable fetchByPrimaryKey(long id)
    {
        return getPersistence().fetchByPrimaryKey(id);
    }


    /**
     * Returns all the portlet fields tables.
     *
     * @return the portlet fields tables
     */
    public static List<PortletFieldsTable> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<PortletFieldsTable> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<PortletFieldsTable> findAll(int start, int end, OrderByComparator<PortletFieldsTable> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<PortletFieldsTable> findAll(int start, int end, OrderByComparator<PortletFieldsTable> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the portlet fields tables from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of portlet fields tables.
     *
     * @return the number of portlet fields tables
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PortletFieldsTablePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PortletFieldsTablePersistence, PortletFieldsTablePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PortletFieldsTablePersistence.class);
        ServiceTracker<PortletFieldsTablePersistence, PortletFieldsTablePersistence> serviceTracker = new ServiceTracker<PortletFieldsTablePersistence, PortletFieldsTablePersistence>(
                bundle.getBundleContext(), PortletFieldsTablePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}