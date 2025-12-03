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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the service options service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsUtil
 * @generated
 */
@ProviderType
public interface ServiceOptionsPersistence extends BasePersistence<ServiceOptions>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServiceOptionsUtil} to access the service options persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; and companyId = &#63; or throws a <code>NoSuchServiceOptionsException</code>
     * if it could not be found.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    public ServiceOptions findByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId)
            throws NoSuchServiceOptionsException;


    /**
     * Returns the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    public ServiceOptions fetchByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId);


    /**
     * Returns the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    public ServiceOptions fetchByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId, boolean useFinderCache);


    /**
     * Removes the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the service options that was removed
     */
    public ServiceOptions removeByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId)
            throws NoSuchServiceOptionsException;


    /**
     * Returns the number of service optionses where serviceIndex = &#63; and
     * serviceOptionName = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public int countByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId);


    /**
     * Returns the service options where serviceOptionName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchServiceOptionsException</code> if it could not be found.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    public ServiceOptions findByServiceOptionName(String serviceOptionName, long companyId) throws NoSuchServiceOptionsException;


    /**
     * Returns the service options where serviceOptionName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    public ServiceOptions fetchByServiceOptionName(String serviceOptionName, long companyId);


    /**
     * Returns the service options where serviceOptionName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    public ServiceOptions fetchByServiceOptionName(String serviceOptionName, long companyId, boolean useFinderCache);


    /**
     * Removes the service options where serviceOptionName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the service options that was removed
     */
    public ServiceOptions removeByServiceOptionName(String serviceOptionName, long companyId) throws NoSuchServiceOptionsException;


    /**
     * Returns the number of service optionses where serviceOptionName = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public int countByServiceOptionName(String serviceOptionName, long companyId);


    /**
     * Returns all the service optionses where serviceIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching service optionses
     */
    public java.util.List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId);


    /**
     * Returns a range of all the service optionses where serviceIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @return the range of matching service optionses
     */
    public java.util.List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service optionses where serviceIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service optionses
     */
    public java.util.List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator);


    /**
     * Returns an ordered range of all the service optionses where serviceIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service optionses
     */
    public java.util.List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service options in the ordered set where serviceIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    public ServiceOptions findByServiceOptionNames_First(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator) throws NoSuchServiceOptionsException;


    /**
     * Returns the first service options in the ordered set where serviceIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    public ServiceOptions fetchByServiceOptionNames_First(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator);


    /**
     * Returns the last service options in the ordered set where serviceIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    public ServiceOptions findByServiceOptionNames_Last(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator) throws NoSuchServiceOptionsException;


    /**
     * Returns the last service options in the ordered set where serviceIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    public ServiceOptions fetchByServiceOptionNames_Last(int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator);


    /**
     * Returns the service optionses before and after the current service options in the
     * ordered set where serviceIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the primary key of the current service options
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    public ServiceOptions[] findByServiceOptionNames_PrevAndNext(long serviceOptionIndex, int serviceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator) throws NoSuchServiceOptionsException;


    /**
     * Removes all the service optionses where serviceIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     */
    public void removeByServiceOptionNames(int serviceIndex, long companyId);


    /**
     * Returns the number of service optionses where serviceIndex = &#63; and companyId =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public int countByServiceOptionNames(int serviceIndex, long companyId);


    /**
     * Returns all the service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service optionses
     */
    public java.util.List<ServiceOptions> findByCompanyId(long companyId);


    /**
     * Returns a range of all the service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @return the range of matching service optionses
     */
    public java.util.List<ServiceOptions> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service optionses
     */
    public java.util.List<ServiceOptions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator);


    /**
     * Returns an ordered range of all the service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service optionses
     */
    public java.util.List<ServiceOptions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    public ServiceOptions findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator)
            throws NoSuchServiceOptionsException;


    /**
     * Returns the first service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    public ServiceOptions fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator);


    /**
     * Returns the last service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    public ServiceOptions findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator)
            throws NoSuchServiceOptionsException;


    /**
     * Returns the last service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    public ServiceOptions fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator);


    /**
     * Returns the service optionses before and after the current service options in the
     * ordered set where companyId = &#63;.
     *
     * @param serviceOptionIndex the primary key of the current service options
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    public ServiceOptions[] findByCompanyId_PrevAndNext(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator) throws NoSuchServiceOptionsException;


    /**
     * Removes all the service optionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the service options in the entity cache if it is enabled.
     *
     * @param serviceOptions the service options
     */
    public void cacheResult(ServiceOptions serviceOptions);


    /**
     * Caches the service optionses in the entity cache if it is enabled.
     *
     * @param serviceOptionses the service optionses
     */
    public void cacheResult(java.util.List<ServiceOptions> serviceOptionses);


    /**
     * Creates a new service options with the primary key. Does not add the service
     * options to the database.
     *
     * @param serviceOptionIndex the primary key for the new service options
     * @return the new service options
     */
    public ServiceOptions create(long serviceOptionIndex);


    /**
     * Removes the service options with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options that was removed
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    public ServiceOptions remove(long serviceOptionIndex) throws NoSuchServiceOptionsException;


    public ServiceOptions updateImpl(ServiceOptions serviceOptions);


    /**
     * Returns the service options with the primary key or throws a
     * <code>NoSuchServiceOptionsException</code> if it could not be found.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    public ServiceOptions findByPrimaryKey(long serviceOptionIndex) throws NoSuchServiceOptionsException;


    /**
     * Returns the service options with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options, or <code>null</code> if a service options with the
     *         primary key could not be found
     */
    public ServiceOptions fetchByPrimaryKey(long serviceOptionIndex);


    /**
     * Returns all the service optionses.
     *
     * @return the service optionses
     */
    public java.util.List<ServiceOptions> findAll();


    /**
     * Returns a range of all the service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @return the range of service optionses
     */
    public java.util.List<ServiceOptions> findAll(int start, int end);


    /**
     * Returns an ordered range of all the service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service optionses
     */
    public java.util.List<ServiceOptions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator);


    /**
     * Returns an ordered range of all the service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service optionses
     */
    public java.util.List<ServiceOptions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptions> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the service optionses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of service optionses.
     *
     * @return the number of service optionses
     */
    public int countAll();
}