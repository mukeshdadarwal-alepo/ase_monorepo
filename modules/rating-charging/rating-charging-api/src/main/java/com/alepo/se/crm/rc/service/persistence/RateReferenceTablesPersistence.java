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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.exception.NoSuchRateReferenceTablesException;
import com.alepo.se.crm.rc.model.RateReferenceTables;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the rate reference tables service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RateReferenceTablesUtil
 * @generated
 */
@ProviderType
public interface RateReferenceTablesPersistence extends BasePersistence<RateReferenceTables>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RateReferenceTablesUtil} to access the rate reference tables persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the rate reference tableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rate reference tableses
     */
    public java.util.List<RateReferenceTables> findByCompanyId(long companyId);


    /**
     * Returns a range of all the rate reference tableses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @return the range of matching rate reference tableses
     */
    public java.util.List<RateReferenceTables> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the rate reference tableses where companyId =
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
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate reference tableses
     */
    public java.util.List<RateReferenceTables> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator);


    /**
     * Returns an ordered range of all the rate reference tableses where companyId =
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
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate reference tableses
     */
    public java.util.List<RateReferenceTables> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first rate reference tables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate reference tables
     * @throws NoSuchRateReferenceTablesException if a matching rate reference tables
     *             could not be found
     */
    public RateReferenceTables findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator) throws NoSuchRateReferenceTablesException;


    /**
     * Returns the first rate reference tables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate reference tables, or <code>null</code> if a
     *         matching rate reference tables could not be found
     */
    public RateReferenceTables fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator);


    /**
     * Returns the last rate reference tables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate reference tables
     * @throws NoSuchRateReferenceTablesException if a matching rate reference tables
     *             could not be found
     */
    public RateReferenceTables findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator) throws NoSuchRateReferenceTablesException;


    /**
     * Returns the last rate reference tables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate reference tables, or <code>null</code> if a matching
     *         rate reference tables could not be found
     */
    public RateReferenceTables fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator);


    /**
     * Returns the rate reference tableses before and after the current rate reference
     * tables in the ordered set where companyId = &#63;.
     *
     * @param rateReferenceTableIndex the primary key of the current rate reference tables
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate reference tables
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    public RateReferenceTables[] findByCompanyId_PrevAndNext(long rateReferenceTableIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator) throws NoSuchRateReferenceTablesException;


    /**
     * Removes all the rate reference tableses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of rate reference tableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rate reference tableses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the rate reference tables in the entity cache if it is enabled.
     *
     * @param rateReferenceTables the rate reference tables
     */
    public void cacheResult(RateReferenceTables rateReferenceTables);


    /**
     * Caches the rate reference tableses in the entity cache if it is enabled.
     *
     * @param rateReferenceTableses the rate reference tableses
     */
    public void cacheResult(java.util.List<RateReferenceTables> rateReferenceTableses);


    /**
     * Creates a new rate reference tables with the primary key. Does not add the rate
     * reference tables to the database.
     *
     * @param rateReferenceTableIndex the primary key for the new rate reference tables
     * @return the new rate reference tables
     */
    public RateReferenceTables create(long rateReferenceTableIndex);


    /**
     * Removes the rate reference tables with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables that was removed
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    public RateReferenceTables remove(long rateReferenceTableIndex) throws NoSuchRateReferenceTablesException;


    public RateReferenceTables updateImpl(RateReferenceTables rateReferenceTables);


    /**
     * Returns the rate reference tables with the primary key or throws a
     * <code>NoSuchRateReferenceTablesException</code> if it could not be found.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables
     * @throws NoSuchRateReferenceTablesException if a rate reference tables with the
     *             primary key could not be found
     */
    public RateReferenceTables findByPrimaryKey(long rateReferenceTableIndex) throws NoSuchRateReferenceTablesException;


    /**
     * Returns the rate reference tables with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param rateReferenceTableIndex the primary key of the rate reference tables
     * @return the rate reference tables, or <code>null</code> if a rate reference tables
     *         with the primary key could not be found
     */
    public RateReferenceTables fetchByPrimaryKey(long rateReferenceTableIndex);


    /**
     * Returns all the rate reference tableses.
     *
     * @return the rate reference tableses
     */
    public java.util.List<RateReferenceTables> findAll();


    /**
     * Returns a range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @return the range of rate reference tableses
     */
    public java.util.List<RateReferenceTables> findAll(int start, int end);


    /**
     * Returns an ordered range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate reference tableses
     */
    public java.util.List<RateReferenceTables> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator);


    /**
     * Returns an ordered range of all the rate reference tableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RateReferenceTablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate reference tableses
     * @param end the upper bound of the range of rate reference tableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate reference tableses
     */
    public java.util.List<RateReferenceTables> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RateReferenceTables> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the rate reference tableses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of rate reference tableses.
     *
     * @return the number of rate reference tableses
     */
    public int countAll();
}