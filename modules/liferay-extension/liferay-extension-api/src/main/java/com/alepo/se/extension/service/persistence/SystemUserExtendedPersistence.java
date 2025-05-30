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

import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the system user extended service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SystemUserExtendedUtil
 * @generated
 */
@ProviderType
public interface SystemUserExtendedPersistence extends BasePersistence<SystemUserExtended>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SystemUserExtendedUtil} to access the system user extended persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the system user extended where deviceToken = &#63; and companyId = &#63; or
     * throws a <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public SystemUserExtended findByDeviceToken(String deviceToken, long companyId) throws NoSuchSystemUserExtendedException;


    /**
     * Returns the system user extended where deviceToken = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public SystemUserExtended fetchByDeviceToken(String deviceToken, long companyId);


    /**
     * Returns the system user extended where deviceToken = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public SystemUserExtended fetchByDeviceToken(String deviceToken, long companyId, boolean useFinderCache);


    /**
     * Removes the system user extended where deviceToken = &#63; and companyId = &#63;
     * from the database.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the system user extended that was removed
     */
    public SystemUserExtended removeByDeviceToken(String deviceToken, long companyId) throws NoSuchSystemUserExtendedException;


    /**
     * Returns the number of system user extendeds where deviceToken = &#63; and companyId
     * = &#63;.
     *
     * @param deviceToken the device token
     * @param companyId the company ID
     * @return the number of matching system user extendeds
     */
    public int countByDeviceToken(String deviceToken, long companyId);


    /**
     * Returns the system user extended where mobile = &#63; and companyId = &#63; or
     * throws a <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public SystemUserExtended findByMobileNumber(Long mobile, long companyId) throws NoSuchSystemUserExtendedException;


    /**
     * Returns the system user extended where mobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public SystemUserExtended fetchByMobileNumber(Long mobile, long companyId);


    /**
     * Returns the system user extended where mobile = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public SystemUserExtended fetchByMobileNumber(Long mobile, long companyId, boolean useFinderCache);


    /**
     * Removes the system user extended where mobile = &#63; and companyId = &#63; from
     * the database.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the system user extended that was removed
     */
    public SystemUserExtended removeByMobileNumber(Long mobile, long companyId) throws NoSuchSystemUserExtendedException;


    /**
     * Returns the number of system user extendeds where mobile = &#63; and companyId =
     * &#63;.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the number of matching system user extendeds
     */
    public int countByMobileNumber(Long mobile, long companyId);


    /**
     * Returns all the system user extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching system user extendeds
     */
    public java.util.List<SystemUserExtended> findByCompanyId(long companyId);


    /**
     * Returns a range of all the system user extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @return the range of matching system user extendeds
     */
    public java.util.List<SystemUserExtended> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the system user extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching system user extendeds
     */
    public java.util.List<SystemUserExtended> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator);


    /**
     * Returns an ordered range of all the system user extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching system user extendeds
     */
    public java.util.List<SystemUserExtended> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public SystemUserExtended findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator) throws NoSuchSystemUserExtendedException;


    /**
     * Returns the first system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public SystemUserExtended fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator);


    /**
     * Returns the last system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    public SystemUserExtended findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator) throws NoSuchSystemUserExtendedException;


    /**
     * Returns the last system user extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    public SystemUserExtended fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator);


    /**
     * Returns the system user extendeds before and after the current system user extended
     * in the ordered set where companyId = &#63;.
     *
     * @param userId the primary key of the current system user extended
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next system user extended
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    public SystemUserExtended[] findByCompanyId_PrevAndNext(long userId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator) throws NoSuchSystemUserExtendedException;


    /**
     * Removes all the system user extendeds where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of system user extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching system user extendeds
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the system user extended in the entity cache if it is enabled.
     *
     * @param systemUserExtended the system user extended
     */
    public void cacheResult(SystemUserExtended systemUserExtended);


    /**
     * Caches the system user extendeds in the entity cache if it is enabled.
     *
     * @param systemUserExtendeds the system user extendeds
     */
    public void cacheResult(java.util.List<SystemUserExtended> systemUserExtendeds);


    /**
     * Creates a new system user extended with the primary key. Does not add the system
     * user extended to the database.
     *
     * @param userId the primary key for the new system user extended
     * @return the new system user extended
     */
    public SystemUserExtended create(long userId);


    /**
     * Removes the system user extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended that was removed
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    public SystemUserExtended remove(long userId) throws NoSuchSystemUserExtendedException;


    public SystemUserExtended updateImpl(SystemUserExtended systemUserExtended);


    /**
     * Returns the system user extended with the primary key or throws a
     * <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    public SystemUserExtended findByPrimaryKey(long userId) throws NoSuchSystemUserExtendedException;


    /**
     * Returns the system user extended with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended, or <code>null</code> if a system user extended
     *         with the primary key could not be found
     */
    public SystemUserExtended fetchByPrimaryKey(long userId);


    /**
     * Returns all the system user extendeds.
     *
     * @return the system user extendeds
     */
    public java.util.List<SystemUserExtended> findAll();


    /**
     * Returns a range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @return the range of system user extendeds
     */
    public java.util.List<SystemUserExtended> findAll(int start, int end);


    /**
     * Returns an ordered range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of system user extendeds
     */
    public java.util.List<SystemUserExtended> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator);


    /**
     * Returns an ordered range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of system user extendeds
     */
    public java.util.List<SystemUserExtended> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SystemUserExtended> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the system user extendeds from the database.
     */
    public void removeAll();


    /**
     * Returns the number of system user extendeds.
     *
     * @return the number of system user extendeds
     */
    public int countAll();
}