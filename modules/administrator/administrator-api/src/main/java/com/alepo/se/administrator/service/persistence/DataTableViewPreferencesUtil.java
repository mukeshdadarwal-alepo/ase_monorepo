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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.model.DataTableViewPreferences;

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
 * The persistence utility for the data table view preferences service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.DataTableViewPreferencesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DataTableViewPreferencesPersistence
 * @generated
 */
public class DataTableViewPreferencesUtil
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
    public static void clearCache(DataTableViewPreferences dataTableViewPreferences)
    {
        getPersistence().clearCache(dataTableViewPreferences);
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
    public static Map<Serializable, DataTableViewPreferences> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<DataTableViewPreferences> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<DataTableViewPreferences> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<DataTableViewPreferences> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<DataTableViewPreferences> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static DataTableViewPreferences update(DataTableViewPreferences dataTableViewPreferences)
    {
        return getPersistence().update(dataTableViewPreferences);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static DataTableViewPreferences update(DataTableViewPreferences dataTableViewPreferences, ServiceContext serviceContext)
    {
        return getPersistence().update(dataTableViewPreferences, serviceContext);
    }


    /**
     * Caches the data table view preferences in the entity cache if it is enabled.
     *
     * @param dataTableViewPreferences the data table view preferences
     */
    public static void cacheResult(DataTableViewPreferences dataTableViewPreferences)
    {
        getPersistence().cacheResult(dataTableViewPreferences);
    }


    /**
     * Caches the data table view preferenceses in the entity cache if it is enabled.
     *
     * @param dataTableViewPreferenceses the data table view preferenceses
     */
    public static void cacheResult(List<DataTableViewPreferences> dataTableViewPreferenceses)
    {
        getPersistence().cacheResult(dataTableViewPreferenceses);
    }


    /**
     * Creates a new data table view preferences with the primary key. Does not add the
     * data table view preferences to the database.
     *
     * @param dataTableViewPreferencesPK the primary key for the new data table view
     *            preferences
     * @return the new data table view preferences
     */
    public static DataTableViewPreferences create(DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        return getPersistence().create(dataTableViewPreferencesPK);
    }


    /**
     * Removes the data table view preferences with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences that was removed
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    public static DataTableViewPreferences remove(DataTableViewPreferencesPK dataTableViewPreferencesPK)
            throws com.alepo.se.administrator.exception.NoSuchDataTableViewPreferencesException
    {
        return getPersistence().remove(dataTableViewPreferencesPK);
    }


    public static DataTableViewPreferences updateImpl(DataTableViewPreferences dataTableViewPreferences)
    {
        return getPersistence().updateImpl(dataTableViewPreferences);
    }


    /**
     * Returns the data table view preferences with the primary key or throws a
     * <code>NoSuchDataTableViewPreferencesException</code> if it could not be found.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    public static DataTableViewPreferences findByPrimaryKey(DataTableViewPreferencesPK dataTableViewPreferencesPK)
            throws com.alepo.se.administrator.exception.NoSuchDataTableViewPreferencesException
    {
        return getPersistence().findByPrimaryKey(dataTableViewPreferencesPK);
    }


    /**
     * Returns the data table view preferences with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences, or <code>null</code> if a data table view
     *         preferences with the primary key could not be found
     */
    public static DataTableViewPreferences fetchByPrimaryKey(DataTableViewPreferencesPK dataTableViewPreferencesPK)
    {
        return getPersistence().fetchByPrimaryKey(dataTableViewPreferencesPK);
    }


    /**
     * Returns all the data table view preferenceses.
     *
     * @return the data table view preferenceses
     */
    public static List<DataTableViewPreferences> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the data table view preferenceses.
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @return the range of data table view preferenceses
     */
    public static List<DataTableViewPreferences> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the data table view preferenceses.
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of data table view preferenceses
     */
    public static List<DataTableViewPreferences> findAll(int start, int end, OrderByComparator<DataTableViewPreferences> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the data table view preferenceses.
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of data table view preferenceses
     */
    public static List<DataTableViewPreferences> findAll(int start, int end, OrderByComparator<DataTableViewPreferences> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the data table view preferenceses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of data table view preferenceses.
     *
     * @return the number of data table view preferenceses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static DataTableViewPreferencesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<DataTableViewPreferencesPersistence, DataTableViewPreferencesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(DataTableViewPreferencesPersistence.class);
        ServiceTracker<DataTableViewPreferencesPersistence, DataTableViewPreferencesPersistence> serviceTracker = new ServiceTracker<DataTableViewPreferencesPersistence, DataTableViewPreferencesPersistence>(
                bundle.getBundleContext(), DataTableViewPreferencesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}