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

import com.alepo.se.crm.pc.model.ServiceParameters;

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
 * The persistence utility for the service parameters service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ServiceParametersPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceParametersPersistence
 * @generated
 */
public class ServiceParametersUtil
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
    public static void clearCache(ServiceParameters serviceParameters)
    {
        getPersistence().clearCache(serviceParameters);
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
    public static Map<Serializable, ServiceParameters> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServiceParameters> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServiceParameters> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServiceParameters> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServiceParameters update(ServiceParameters serviceParameters)
    {
        return getPersistence().update(serviceParameters);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServiceParameters update(ServiceParameters serviceParameters, ServiceContext serviceContext)
    {
        return getPersistence().update(serviceParameters, serviceContext);
    }


    /**
     * Returns all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public static List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return getPersistence().findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns a range of all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public static List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end)
    {
        return getPersistence().findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByOverridenAllParameter_First(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByOverridenAllParameter_First(serviceIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByOverridenAllParameter_First(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByOverridenAllParameter_First(serviceIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByOverridenAllParameter_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByOverridenAllParameter_Last(serviceIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByOverridenAllParameter_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByOverridenAllParameter_Last(serviceIndex, serviceOptionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIndex = &#63; and serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public static ServiceParameters[] findByOverridenAllParameter_PrevAndNext(long serviceParameterIndex, int serviceIndex, int serviceOptionIndex,
            long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByOverridenAllParameter_PrevAndNext(serviceParameterIndex, serviceIndex, serviceOptionIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public static void removeByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        getPersistence().removeByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public static int countByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return getPersistence().countByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public static ServiceParameters fetchByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return getPersistence().fetchByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public static ServiceParameters fetchByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId, useFinderCache);
    }


    /**
     * Removes the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the service parameters that was removed
     */
    public static ServiceParameters removeByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().removeByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the number of service parameterses where parameterName = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public static int countByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return getPersistence().countByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId);
    }


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn,
            long companyId) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId);
    }


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public static ServiceParameters fetchByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn,
            long companyId)
    {
        return getPersistence().fetchByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId);
    }


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    public static ServiceParameters fetchByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn,
            long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId, useFinderCache);
    }


    /**
     * Removes the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the service parameters that was removed
     */
    public static ServiceParameters removeByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn,
            long companyId) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().removeByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId);
    }


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and serviceTransactionColumn = &#63; and companyId =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public static int countByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId)
    {
        return getPersistence().countByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId);
    }


    /**
     * Returns all the service parameterses where inventoryTypeIndex = &#63; and companyId
     * = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public static List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId);
    }


    /**
     * Returns a range of all the service parameterses where inventoryTypeIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public static List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service parameterses where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service parameterses where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByInventoryType(inventoryTypeIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByInventoryType_First(int inventoryTypeIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByInventoryType_First(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByInventoryType_First(int inventoryTypeIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByInventoryType_First(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByInventoryType_Last(int inventoryTypeIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByInventoryType_Last(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByInventoryType_Last(int inventoryTypeIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByInventoryType_Last(inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public static ServiceParameters[] findByInventoryType_PrevAndNext(long serviceParameterIndex, int inventoryTypeIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByInventoryType_PrevAndNext(serviceParameterIndex, inventoryTypeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service parameterses where inventoryTypeIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     */
    public static void removeByInventoryType(int inventoryTypeIndex, long companyId)
    {
        getPersistence().removeByInventoryType(inventoryTypeIndex, companyId);
    }


    /**
     * Returns the number of service parameterses where inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public static int countByInventoryType(int inventoryTypeIndex, long companyId)
    {
        return getPersistence().countByInventoryType(inventoryTypeIndex, companyId);
    }


    /**
     * Returns all the service parameterses where serviceIdentifier = &#63; and companyId
     * = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public static List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId)
    {
        return getPersistence().findBySubscriptionIdentifierParameter(serviceIdentifier, companyId);
    }


    /**
     * Returns a range of all the service parameterses where serviceIdentifier = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public static List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findBySubscriptionIdentifierParameter_First(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findBySubscriptionIdentifierParameter_First(serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchBySubscriptionIdentifierParameter_First(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierParameter_First(serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findBySubscriptionIdentifierParameter_Last(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findBySubscriptionIdentifierParameter_Last(serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchBySubscriptionIdentifierParameter_Last(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierParameter_Last(serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public static ServiceParameters[] findBySubscriptionIdentifierParameter_PrevAndNext(long serviceParameterIndex, boolean serviceIdentifier,
            long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findBySubscriptionIdentifierParameter_PrevAndNext(serviceParameterIndex, serviceIdentifier, companyId,
                orderByComparator);
    }


    /**
     * Removes all the service parameterses where serviceIdentifier = &#63; and companyId
     * = &#63; from the database.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     */
    public static void removeBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId)
    {
        getPersistence().removeBySubscriptionIdentifierParameter(serviceIdentifier, companyId);
    }


    /**
     * Returns the number of service parameterses where serviceIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public static int countBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId)
    {
        return getPersistence().countBySubscriptionIdentifierParameter(serviceIdentifier, companyId);
    }


    /**
     * Returns all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public static List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId)
    {
        return getPersistence().findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId);
    }


    /**
     * Returns a range of all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public static List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId,
            int start, int end)
    {
        return getPersistence().findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId,
            int start, int end, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId,
            int start, int end, OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByServiceAndSubscriptionIdentifierParameter_First(int serviceIndex, boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByServiceAndSubscriptionIdentifierParameter_First(serviceIndex, serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByServiceAndSubscriptionIdentifierParameter_First(int serviceIndex, boolean serviceIdentifier,
            long companyId, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByServiceAndSubscriptionIdentifierParameter_First(serviceIndex, serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByServiceAndSubscriptionIdentifierParameter_Last(int serviceIndex, boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByServiceAndSubscriptionIdentifierParameter_Last(serviceIndex, serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByServiceAndSubscriptionIdentifierParameter_Last(int serviceIndex, boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByServiceAndSubscriptionIdentifierParameter_Last(serviceIndex, serviceIdentifier, companyId, orderByComparator);
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIndex = &#63; and serviceIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public static ServiceParameters[] findByServiceAndSubscriptionIdentifierParameter_PrevAndNext(long serviceParameterIndex, int serviceIndex,
            boolean serviceIdentifier, long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByServiceAndSubscriptionIdentifierParameter_PrevAndNext(serviceParameterIndex, serviceIndex, serviceIdentifier,
                companyId, orderByComparator);
    }


    /**
     * Removes all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     */
    public static void removeByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId)
    {
        getPersistence().removeByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId);
    }


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public static int countByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId)
    {
        return getPersistence().countByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId);
    }


    /**
     * Returns all the service parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    public static List<ServiceParameters> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    public static List<ServiceParameters> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    public static List<ServiceParameters> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceParameters> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByCompanyId_First(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByCompanyId_First(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    public static ServiceParameters findByCompanyId_Last(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    public static ServiceParameters fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public static ServiceParameters[] findByCompanyId_PrevAndNext(long serviceParameterIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByCompanyId_PrevAndNext(serviceParameterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service parameterses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of service parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the service parameters in the entity cache if it is enabled.
     *
     * @param serviceParameters the service parameters
     */
    public static void cacheResult(ServiceParameters serviceParameters)
    {
        getPersistence().cacheResult(serviceParameters);
    }


    /**
     * Caches the service parameterses in the entity cache if it is enabled.
     *
     * @param serviceParameterses the service parameterses
     */
    public static void cacheResult(List<ServiceParameters> serviceParameterses)
    {
        getPersistence().cacheResult(serviceParameterses);
    }


    /**
     * Creates a new service parameters with the primary key. Does not add the service
     * parameters to the database.
     *
     * @param serviceParameterIndex the primary key for the new service parameters
     * @return the new service parameters
     */
    public static ServiceParameters create(long serviceParameterIndex)
    {
        return getPersistence().create(serviceParameterIndex);
    }


    /**
     * Removes the service parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters that was removed
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public static ServiceParameters remove(long serviceParameterIndex) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().remove(serviceParameterIndex);
    }


    public static ServiceParameters updateImpl(ServiceParameters serviceParameters)
    {
        return getPersistence().updateImpl(serviceParameters);
    }


    /**
     * Returns the service parameters with the primary key or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    public static ServiceParameters findByPrimaryKey(long serviceParameterIndex) throws com.alepo.se.crm.pc.exception.NoSuchServiceParametersException
    {
        return getPersistence().findByPrimaryKey(serviceParameterIndex);
    }


    /**
     * Returns the service parameters with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters, or <code>null</code> if a service parameters with
     *         the primary key could not be found
     */
    public static ServiceParameters fetchByPrimaryKey(long serviceParameterIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceParameterIndex);
    }


    /**
     * Returns all the service parameterses.
     *
     * @return the service parameterses
     */
    public static List<ServiceParameters> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of service parameterses
     */
    public static List<ServiceParameters> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service parameterses
     */
    public static List<ServiceParameters> findAll(int start, int end, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service parameterses
     */
    public static List<ServiceParameters> findAll(int start, int end, OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the service parameterses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of service parameterses.
     *
     * @return the number of service parameterses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServiceParametersPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServiceParametersPersistence, ServiceParametersPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServiceParametersPersistence.class);
        ServiceTracker<ServiceParametersPersistence, ServiceParametersPersistence> serviceTracker = new ServiceTracker<ServiceParametersPersistence, ServiceParametersPersistence>(
                bundle.getBundleContext(), ServiceParametersPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}