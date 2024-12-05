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

import com.alepo.se.administrator.exception.NoSuchDataTableViewPreferencesException;
import com.alepo.se.administrator.model.DataTableViewPreferences;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the data table view preferences service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DataTableViewPreferencesUtil
 * @generated
 */
@ProviderType
public interface DataTableViewPreferencesPersistence extends BasePersistence<DataTableViewPreferences>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * DataTableViewPreferencesUtil} to access the data table view preferences
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the data table view preferenceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching data table view preferenceses
     */
    public java.util.List<DataTableViewPreferences> findByCompanyId(long companyId);


    /**
     * Returns a range of all the data table view preferenceses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @return the range of matching data table view preferenceses
     */
    public java.util.List<DataTableViewPreferences> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the data table view preferenceses where companyId =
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching data table view preferenceses
     */
    public java.util.List<DataTableViewPreferences> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator);


    /**
     * Returns an ordered range of all the data table view preferenceses where companyId =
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
     * <code>DataTableViewPreferencesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of data table view preferenceses
     * @param end the upper bound of the range of data table view preferenceses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching data table view preferenceses
     */
    public java.util.List<DataTableViewPreferences> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a matching data table view
     *             preferences could not be found
     */
    public DataTableViewPreferences findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator)
            throws NoSuchDataTableViewPreferencesException;


    /**
     * Returns the first data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching data table view preferences, or <code>null</code> if a
     *         matching data table view preferences could not be found
     */
    public DataTableViewPreferences fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator);


    /**
     * Returns the last data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a matching data table view
     *             preferences could not be found
     */
    public DataTableViewPreferences findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator)
            throws NoSuchDataTableViewPreferencesException;


    /**
     * Returns the last data table view preferences in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching data table view preferences, or <code>null</code> if a
     *         matching data table view preferences could not be found
     */
    public DataTableViewPreferences fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator);


    /**
     * Returns the data table view preferenceses before and after the current data table
     * view preferences in the ordered set where companyId = &#63;.
     *
     * @param dataTableViewPreferencesPK the primary key of the current data table view
     *            preferences
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next data table view preferences
     * @throws NoSuchDataTableViewPreferencesException if a data table view preferences
     *             with the primary key could not be found
     */
    public DataTableViewPreferences[] findByCompanyId_PrevAndNext(DataTableViewPreferencesPK dataTableViewPreferencesPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator)
            throws NoSuchDataTableViewPreferencesException;


    /**
     * Removes all the data table view preferenceses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of data table view preferenceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching data table view preferenceses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the data table view preferences in the entity cache if it is enabled.
     *
     * @param dataTableViewPreferences the data table view preferences
     */
    public void cacheResult(DataTableViewPreferences dataTableViewPreferences);


    /**
     * Caches the data table view preferenceses in the entity cache if it is enabled.
     *
     * @param dataTableViewPreferenceses the data table view preferenceses
     */
    public void cacheResult(java.util.List<DataTableViewPreferences> dataTableViewPreferenceses);


    /**
     * Creates a new data table view preferences with the primary key. Does not add the
     * data table view preferences to the database.
     *
     * @param dataTableViewPreferencesPK the primary key for the new data table view
     *            preferences
     * @return the new data table view preferences
     */
    public DataTableViewPreferences create(DataTableViewPreferencesPK dataTableViewPreferencesPK);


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
    public DataTableViewPreferences remove(DataTableViewPreferencesPK dataTableViewPreferencesPK) throws NoSuchDataTableViewPreferencesException;


    public DataTableViewPreferences updateImpl(DataTableViewPreferences dataTableViewPreferences);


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
    public DataTableViewPreferences findByPrimaryKey(DataTableViewPreferencesPK dataTableViewPreferencesPK)
            throws NoSuchDataTableViewPreferencesException;


    /**
     * Returns the data table view preferences with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param dataTableViewPreferencesPK the primary key of the data table view
     *            preferences
     * @return the data table view preferences, or <code>null</code> if a data table view
     *         preferences with the primary key could not be found
     */
    public DataTableViewPreferences fetchByPrimaryKey(DataTableViewPreferencesPK dataTableViewPreferencesPK);


    /**
     * Returns all the data table view preferenceses.
     *
     * @return the data table view preferenceses
     */
    public java.util.List<DataTableViewPreferences> findAll();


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
    public java.util.List<DataTableViewPreferences> findAll(int start, int end);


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
    public java.util.List<DataTableViewPreferences> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator);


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
    public java.util.List<DataTableViewPreferences> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<DataTableViewPreferences> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the data table view preferenceses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of data table view preferenceses.
     *
     * @return the number of data table view preferenceses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}