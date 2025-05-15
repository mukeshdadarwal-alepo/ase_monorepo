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

import com.alepo.se.crm.pc.model.ServiceOptions;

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
 * The persistence utility for the service options service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ServiceOptionsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsPersistence
 * @generated
 */
public class ServiceOptionsUtil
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
    public static void clearCache(ServiceOptions serviceOptions)
    {
        getPersistence().clearCache(serviceOptions);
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
    public static Map<Serializable, ServiceOptions> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServiceOptions> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServiceOptions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServiceOptions> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServiceOptions update(ServiceOptions serviceOptions)
    {
        return getPersistence().update(serviceOptions);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServiceOptions update(ServiceOptions serviceOptions, ServiceContext serviceContext)
    {
        return getPersistence().update(serviceOptions, serviceContext);
    }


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
    public static ServiceOptions findByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName, companyId);
    }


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
    public static ServiceOptions fetchByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId)
    {
        return getPersistence().fetchByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName, companyId);
    }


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
    public static ServiceOptions fetchByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName, companyId, useFinderCache);
    }


    /**
     * Removes the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the service options that was removed
     */
    public static ServiceOptions removeByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().removeByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName, companyId);
    }


    /**
     * Returns the number of service optionses where serviceIndex = &#63; and
     * serviceOptionName = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public static int countByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, long companyId)
    {
        return getPersistence().countByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName, companyId);
    }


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
    public static ServiceOptions findByServiceOptionName(String serviceOptionName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByServiceOptionName(serviceOptionName, companyId);
    }


    /**
     * Returns the service options where serviceOptionName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    public static ServiceOptions fetchByServiceOptionName(String serviceOptionName, long companyId)
    {
        return getPersistence().fetchByServiceOptionName(serviceOptionName, companyId);
    }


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
    public static ServiceOptions fetchByServiceOptionName(String serviceOptionName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByServiceOptionName(serviceOptionName, companyId, useFinderCache);
    }


    /**
     * Removes the service options where serviceOptionName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the service options that was removed
     */
    public static ServiceOptions removeByServiceOptionName(String serviceOptionName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().removeByServiceOptionName(serviceOptionName, companyId);
    }


    /**
     * Returns the number of service optionses where serviceOptionName = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionName the service option name
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public static int countByServiceOptionName(String serviceOptionName, long companyId)
    {
        return getPersistence().countByServiceOptionName(serviceOptionName, companyId);
    }


    /**
     * Returns all the service optionses where serviceIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching service optionses
     */
    public static List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId)
    {
        return getPersistence().findByServiceOptionNames(serviceIndex, companyId);
    }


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
    public static List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId, int start, int end)
    {
        return getPersistence().findByServiceOptionNames(serviceIndex, companyId, start, end);
    }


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
    public static List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().findByServiceOptionNames(serviceIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<ServiceOptions> findByServiceOptionNames(int serviceIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceOptionNames(serviceIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static ServiceOptions findByServiceOptionNames_First(int serviceIndex, long companyId, OrderByComparator<ServiceOptions> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByServiceOptionNames_First(serviceIndex, companyId, orderByComparator);
    }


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
    public static ServiceOptions fetchByServiceOptionNames_First(int serviceIndex, long companyId,
            OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionNames_First(serviceIndex, companyId, orderByComparator);
    }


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
    public static ServiceOptions findByServiceOptionNames_Last(int serviceIndex, long companyId, OrderByComparator<ServiceOptions> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByServiceOptionNames_Last(serviceIndex, companyId, orderByComparator);
    }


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
    public static ServiceOptions fetchByServiceOptionNames_Last(int serviceIndex, long companyId, OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByServiceOptionNames_Last(serviceIndex, companyId, orderByComparator);
    }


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
    public static ServiceOptions[] findByServiceOptionNames_PrevAndNext(long serviceOptionIndex, int serviceIndex, long companyId,
            OrderByComparator<ServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByServiceOptionNames_PrevAndNext(serviceOptionIndex, serviceIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service optionses where serviceIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     */
    public static void removeByServiceOptionNames(int serviceIndex, long companyId)
    {
        getPersistence().removeByServiceOptionNames(serviceIndex, companyId);
    }


    /**
     * Returns the number of service optionses where serviceIndex = &#63; and companyId =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public static int countByServiceOptionNames(int serviceIndex, long companyId)
    {
        return getPersistence().countByServiceOptionNames(serviceIndex, companyId);
    }


    /**
     * Returns all the service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service optionses
     */
    public static List<ServiceOptions> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<ServiceOptions> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<ServiceOptions> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<ServiceOptions> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceOptions> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static ServiceOptions findByCompanyId_First(long companyId, OrderByComparator<ServiceOptions> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    public static ServiceOptions fetchByCompanyId_First(long companyId, OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static ServiceOptions findByCompanyId_Last(long companyId, OrderByComparator<ServiceOptions> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    public static ServiceOptions fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static ServiceOptions[] findByCompanyId_PrevAndNext(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptions> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service optionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service optionses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the service options in the entity cache if it is enabled.
     *
     * @param serviceOptions the service options
     */
    public static void cacheResult(ServiceOptions serviceOptions)
    {
        getPersistence().cacheResult(serviceOptions);
    }


    /**
     * Caches the service optionses in the entity cache if it is enabled.
     *
     * @param serviceOptionses the service optionses
     */
    public static void cacheResult(List<ServiceOptions> serviceOptionses)
    {
        getPersistence().cacheResult(serviceOptionses);
    }


    /**
     * Creates a new service options with the primary key. Does not add the service
     * options to the database.
     *
     * @param serviceOptionIndex the primary key for the new service options
     * @return the new service options
     */
    public static ServiceOptions create(long serviceOptionIndex)
    {
        return getPersistence().create(serviceOptionIndex);
    }


    /**
     * Removes the service options with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options that was removed
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    public static ServiceOptions remove(long serviceOptionIndex) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().remove(serviceOptionIndex);
    }


    public static ServiceOptions updateImpl(ServiceOptions serviceOptions)
    {
        return getPersistence().updateImpl(serviceOptions);
    }


    /**
     * Returns the service options with the primary key or throws a
     * <code>NoSuchServiceOptionsException</code> if it could not be found.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    public static ServiceOptions findByPrimaryKey(long serviceOptionIndex) throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException
    {
        return getPersistence().findByPrimaryKey(serviceOptionIndex);
    }


    /**
     * Returns the service options with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options, or <code>null</code> if a service options with the
     *         primary key could not be found
     */
    public static ServiceOptions fetchByPrimaryKey(long serviceOptionIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceOptionIndex);
    }


    /**
     * Returns all the service optionses.
     *
     * @return the service optionses
     */
    public static List<ServiceOptions> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<ServiceOptions> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<ServiceOptions> findAll(int start, int end, OrderByComparator<ServiceOptions> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<ServiceOptions> findAll(int start, int end, OrderByComparator<ServiceOptions> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the service optionses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of service optionses.
     *
     * @return the number of service optionses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServiceOptionsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServiceOptionsPersistence, ServiceOptionsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServiceOptionsPersistence.class);
        ServiceTracker<ServiceOptionsPersistence, ServiceOptionsPersistence> serviceTracker = new ServiceTracker<ServiceOptionsPersistence, ServiceOptionsPersistence>(
                bundle.getBundleContext(), ServiceOptionsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}