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

import com.alepo.se.crm.rc.exception.NoSuchZoneRatesException;
import com.alepo.se.crm.rc.model.ZoneRates;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the zone rates service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRatesUtil
 * @generated
 */
@ProviderType
public interface ZoneRatesPersistence extends BasePersistence<ZoneRates>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link ZoneRatesUtil}
     * to access the zone rates persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the zone rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching zone rateses
     */
    public java.util.List<ZoneRates> findByCompanyId(long companyId);


    /**
     * Returns a range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @return the range of matching zone rateses
     */
    public java.util.List<ZoneRates> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching zone rateses
     */
    public java.util.List<ZoneRates> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator);


    /**
     * Returns an ordered range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching zone rateses
     */
    public java.util.List<ZoneRates> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rates
     * @throws NoSuchZoneRatesException if a matching zone rates could not be found
     */
    public ZoneRates findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator)
            throws NoSuchZoneRatesException;


    /**
     * Returns the first zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rates, or <code>null</code> if a matching zone
     *         rates could not be found
     */
    public ZoneRates fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator);


    /**
     * Returns the last zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rates
     * @throws NoSuchZoneRatesException if a matching zone rates could not be found
     */
    public ZoneRates findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator)
            throws NoSuchZoneRatesException;


    /**
     * Returns the last zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rates, or <code>null</code> if a matching zone rates
     *         could not be found
     */
    public ZoneRates fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator);


    /**
     * Returns the zone rateses before and after the current zone rates in the ordered set
     * where companyId = &#63;.
     *
     * @param zoneRatesPK the primary key of the current zone rates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next zone rates
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    public ZoneRates[] findByCompanyId_PrevAndNext(ZoneRatesPK zoneRatesPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator) throws NoSuchZoneRatesException;


    /**
     * Removes all the zone rateses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of zone rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching zone rateses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the zone rates in the entity cache if it is enabled.
     *
     * @param zoneRates the zone rates
     */
    public void cacheResult(ZoneRates zoneRates);


    /**
     * Caches the zone rateses in the entity cache if it is enabled.
     *
     * @param zoneRateses the zone rateses
     */
    public void cacheResult(java.util.List<ZoneRates> zoneRateses);


    /**
     * Creates a new zone rates with the primary key. Does not add the zone rates to the
     * database.
     *
     * @param zoneRatesPK the primary key for the new zone rates
     * @return the new zone rates
     */
    public ZoneRates create(ZoneRatesPK zoneRatesPK);


    /**
     * Removes the zone rates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates that was removed
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    public ZoneRates remove(ZoneRatesPK zoneRatesPK) throws NoSuchZoneRatesException;


    public ZoneRates updateImpl(ZoneRates zoneRates);


    /**
     * Returns the zone rates with the primary key or throws a
     * <code>NoSuchZoneRatesException</code> if it could not be found.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    public ZoneRates findByPrimaryKey(ZoneRatesPK zoneRatesPK) throws NoSuchZoneRatesException;


    /**
     * Returns the zone rates with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates, or <code>null</code> if a zone rates with the primary key
     *         could not be found
     */
    public ZoneRates fetchByPrimaryKey(ZoneRatesPK zoneRatesPK);


    /**
     * Returns all the zone rateses.
     *
     * @return the zone rateses
     */
    public java.util.List<ZoneRates> findAll();


    /**
     * Returns a range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @return the range of zone rateses
     */
    public java.util.List<ZoneRates> findAll(int start, int end);


    /**
     * Returns an ordered range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of zone rateses
     */
    public java.util.List<ZoneRates> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator);


    /**
     * Returns an ordered range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of zone rateses
     */
    public java.util.List<ZoneRates> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<ZoneRates> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the zone rateses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of zone rateses.
     *
     * @return the number of zone rateses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}