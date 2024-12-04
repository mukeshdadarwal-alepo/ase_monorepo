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

import com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException;
import com.alepo.se.crm.rc.model.ZoneRateNames;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the zone rate names service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ZoneRateNamesUtil
 * @generated
 */
@ProviderType
public interface ZoneRateNamesPersistence extends BasePersistence<ZoneRateNames>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ZoneRateNamesUtil} to access the zone rate names persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchZoneRateNamesException</code> if it could not be found.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    public ZoneRateNames findByZoneRateName(String zoneRateName, long companyId) throws NoSuchZoneRateNamesException;


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the matching zone rate names, or <code>null</code> if a matching zone rate
     *         names could not be found
     */
    public ZoneRateNames fetchByZoneRateName(String zoneRateName, long companyId);


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching zone rate names, or <code>null</code> if a matching zone rate
     *         names could not be found
     */
    public ZoneRateNames fetchByZoneRateName(String zoneRateName, long companyId, boolean useFinderCache);


    /**
     * Removes the zone rate names where zoneRateName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the zone rate names that was removed
     */
    public ZoneRateNames removeByZoneRateName(String zoneRateName, long companyId) throws NoSuchZoneRateNamesException;


    /**
     * Returns the number of zone rate nameses where zoneRateName = &#63; and companyId =
     * &#63;.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the number of matching zone rate nameses
     */
    public int countByZoneRateName(String zoneRateName, long companyId);


    /**
     * Returns all the zone rate nameses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching zone rate nameses
     */
    public java.util.List<ZoneRateNames> findByCompanyId(long companyId);


    /**
     * Returns a range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @return the range of matching zone rate nameses
     */
    public java.util.List<ZoneRateNames> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching zone rate nameses
     */
    public java.util.List<ZoneRateNames> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator);


    /**
     * Returns an ordered range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching zone rate nameses
     */
    public java.util.List<ZoneRateNames> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    public ZoneRateNames findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator)
            throws NoSuchZoneRateNamesException;


    /**
     * Returns the first zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rate names, or <code>null</code> if a matching zone
     *         rate names could not be found
     */
    public ZoneRateNames fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator);


    /**
     * Returns the last zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    public ZoneRateNames findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator)
            throws NoSuchZoneRateNamesException;


    /**
     * Returns the last zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rate names, or <code>null</code> if a matching zone
     *         rate names could not be found
     */
    public ZoneRateNames fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator);


    /**
     * Returns the zone rate nameses before and after the current zone rate names in the
     * ordered set where companyId = &#63;.
     *
     * @param zoneRateID the primary key of the current zone rate names
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next zone rate names
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    public ZoneRateNames[] findByCompanyId_PrevAndNext(long zoneRateID, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator) throws NoSuchZoneRateNamesException;


    /**
     * Removes all the zone rate nameses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of zone rate nameses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching zone rate nameses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the zone rate names in the entity cache if it is enabled.
     *
     * @param zoneRateNames the zone rate names
     */
    public void cacheResult(ZoneRateNames zoneRateNames);


    /**
     * Caches the zone rate nameses in the entity cache if it is enabled.
     *
     * @param zoneRateNameses the zone rate nameses
     */
    public void cacheResult(java.util.List<ZoneRateNames> zoneRateNameses);


    /**
     * Creates a new zone rate names with the primary key. Does not add the zone rate
     * names to the database.
     *
     * @param zoneRateID the primary key for the new zone rate names
     * @return the new zone rate names
     */
    public ZoneRateNames create(long zoneRateID);


    /**
     * Removes the zone rate names with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names that was removed
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    public ZoneRateNames remove(long zoneRateID) throws NoSuchZoneRateNamesException;


    public ZoneRateNames updateImpl(ZoneRateNames zoneRateNames);


    /**
     * Returns the zone rate names with the primary key or throws a
     * <code>NoSuchZoneRateNamesException</code> if it could not be found.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    public ZoneRateNames findByPrimaryKey(long zoneRateID) throws NoSuchZoneRateNamesException;


    /**
     * Returns the zone rate names with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names, or <code>null</code> if a zone rate names with the
     *         primary key could not be found
     */
    public ZoneRateNames fetchByPrimaryKey(long zoneRateID);


    /**
     * Returns all the zone rate nameses.
     *
     * @return the zone rate nameses
     */
    public java.util.List<ZoneRateNames> findAll();


    /**
     * Returns a range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @return the range of zone rate nameses
     */
    public java.util.List<ZoneRateNames> findAll(int start, int end);


    /**
     * Returns an ordered range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of zone rate nameses
     */
    public java.util.List<ZoneRateNames> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator);


    /**
     * Returns an ordered range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of zone rate nameses
     */
    public java.util.List<ZoneRateNames> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ZoneRateNames> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the zone rate nameses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of zone rate nameses.
     *
     * @return the number of zone rate nameses
     */
    public int countAll();
}