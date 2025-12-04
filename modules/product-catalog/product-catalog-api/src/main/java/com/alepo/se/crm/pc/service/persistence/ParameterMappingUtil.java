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

import com.alepo.se.crm.pc.model.ParameterMapping;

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
 * The persistence utility for the parameter mapping service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.ParameterMappingPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ParameterMappingPersistence
 * @generated
 */
public class ParameterMappingUtil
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
    public static void clearCache(ParameterMapping parameterMapping)
    {
        getPersistence().clearCache(parameterMapping);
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
    public static Map<Serializable, ParameterMapping> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ParameterMapping> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ParameterMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ParameterMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ParameterMapping update(ParameterMapping parameterMapping)
    {
        return getPersistence().update(parameterMapping);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ParameterMapping update(ParameterMapping parameterMapping, ServiceContext serviceContext)
    {
        return getPersistence().update(parameterMapping, serviceContext);
    }


    /**
     * Returns all the parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId)
    {
        return getPersistence().findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, companyId);
    }


    /**
     * Returns a range of all the parameter mappings where provisioningTargetIndex = &#63;
     * and serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, int start, int end)
    {
        return getPersistence().findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, int start, int end, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, int start, int end, OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
     * &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByProvisioningTargetAndServiceParameter_First(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, OrderByComparator<ParameterMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByProvisioningTargetAndServiceParameter_First(provisioningTargetIndex, serviceParameterIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63; and companyId =
     * &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByProvisioningTargetAndServiceParameter_First(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByProvisioningTargetAndServiceParameter_First(provisioningTargetIndex, serviceParameterIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByProvisioningTargetAndServiceParameter_Last(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, OrderByComparator<ParameterMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByProvisioningTargetAndServiceParameter_Last(provisioningTargetIndex, serviceParameterIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByProvisioningTargetAndServiceParameter_Last(long provisioningTargetIndex, long serviceParameterIndex,
            long companyId, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByProvisioningTargetAndServiceParameter_Last(provisioningTargetIndex, serviceParameterIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where provisioningTargetIndex = &#63; and serviceParameterIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public static ParameterMapping[] findByProvisioningTargetAndServiceParameter_PrevAndNext(long parameterMappingIndex, long provisioningTargetIndex,
            long serviceParameterIndex, long companyId, OrderByComparator<ParameterMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByProvisioningTargetAndServiceParameter_PrevAndNext(parameterMappingIndex, provisioningTargetIndex,
                serviceParameterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     */
    public static void removeByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex, long companyId)
    {
        getPersistence().removeByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, companyId);
    }


    /**
     * Returns the number of parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public static int countByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex, long companyId)
    {
        return getPersistence().countByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, companyId);
    }


    /**
     * Returns all the parameter mappings where serviceParameterIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public static List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId)
    {
        return getPersistence().findByServiceParameter(serviceParameterIndex, companyId);
    }


    /**
     * Returns a range of all the parameter mappings where serviceParameterIndex = &#63;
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public static List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId, int start, int end)
    {
        return getPersistence().findByServiceParameter(serviceParameterIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the parameter mappings where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().findByServiceParameter(serviceParameterIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the parameter mappings where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, long companyId, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceParameter(serviceParameterIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first parameter mapping in the ordered set where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByServiceParameter_First(long serviceParameterIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByServiceParameter_First(serviceParameterIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first parameter mapping in the ordered set where serviceParameterIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByServiceParameter_First(long serviceParameterIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByServiceParameter_First(serviceParameterIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where serviceParameterIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByServiceParameter_Last(long serviceParameterIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByServiceParameter_Last(serviceParameterIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where serviceParameterIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByServiceParameter_Last(long serviceParameterIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByServiceParameter_Last(serviceParameterIndex, companyId, orderByComparator);
    }


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where serviceParameterIndex = &#63; and companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public static ParameterMapping[] findByServiceParameter_PrevAndNext(long parameterMappingIndex, long serviceParameterIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByServiceParameter_PrevAndNext(parameterMappingIndex, serviceParameterIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the parameter mappings where serviceParameterIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     */
    public static void removeByServiceParameter(long serviceParameterIndex, long companyId)
    {
        getPersistence().removeByServiceParameter(serviceParameterIndex, companyId);
    }


    /**
     * Returns the number of parameter mappings where serviceParameterIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public static int countByServiceParameter(long serviceParameterIndex, long companyId)
    {
        return getPersistence().countByServiceParameter(serviceParameterIndex, companyId);
    }


    /**
     * Returns all the parameter mappings where provisioningTargetIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId);
    }


    /**
     * Returns a range of all the parameter mappings where provisioningTargetIndex = &#63;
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, long companyId, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByProvisioningTargetIndex(provisioningTargetIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByProvisioningTargetIndex_First(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByProvisioningTargetIndex_First(long provisioningTargetIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByProvisioningTargetIndex_First(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByProvisioningTargetIndex_Last(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByProvisioningTargetIndex_Last(long provisioningTargetIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByProvisioningTargetIndex_Last(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where provisioningTargetIndex = &#63; and companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public static ParameterMapping[] findByProvisioningTargetIndex_PrevAndNext(long parameterMappingIndex, long provisioningTargetIndex,
            long companyId, OrderByComparator<ParameterMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByProvisioningTargetIndex_PrevAndNext(parameterMappingIndex, provisioningTargetIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the parameter mappings where provisioningTargetIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     */
    public static void removeByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        getPersistence().removeByProvisioningTargetIndex(provisioningTargetIndex, companyId);
    }


    /**
     * Returns the number of parameter mappings where provisioningTargetIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public static int countByProvisioningTargetIndex(long provisioningTargetIndex, long companyId)
    {
        return getPersistence().countByProvisioningTargetIndex(provisioningTargetIndex, companyId);
    }


    /**
     * Returns all the parameter mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching parameter mappings
     */
    public static List<ParameterMapping> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the parameter mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    public static List<ParameterMapping> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the parameter mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the parameter mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    public static List<ParameterMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<ParameterMapping> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByCompanyId_First(long companyId, OrderByComparator<ParameterMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByCompanyId_First(long companyId, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    public static ParameterMapping findByCompanyId_Last(long companyId, OrderByComparator<ParameterMapping> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last parameter mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    public static ParameterMapping fetchByCompanyId_Last(long companyId, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where companyId = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public static ParameterMapping[] findByCompanyId_PrevAndNext(long parameterMappingIndex, long companyId,
            OrderByComparator<ParameterMapping> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByCompanyId_PrevAndNext(parameterMappingIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the parameter mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of parameter mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching parameter mappings
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the parameter mapping in the entity cache if it is enabled.
     *
     * @param parameterMapping the parameter mapping
     */
    public static void cacheResult(ParameterMapping parameterMapping)
    {
        getPersistence().cacheResult(parameterMapping);
    }


    /**
     * Caches the parameter mappings in the entity cache if it is enabled.
     *
     * @param parameterMappings the parameter mappings
     */
    public static void cacheResult(List<ParameterMapping> parameterMappings)
    {
        getPersistence().cacheResult(parameterMappings);
    }


    /**
     * Creates a new parameter mapping with the primary key. Does not add the parameter
     * mapping to the database.
     *
     * @param parameterMappingIndex the primary key for the new parameter mapping
     * @return the new parameter mapping
     */
    public static ParameterMapping create(long parameterMappingIndex)
    {
        return getPersistence().create(parameterMappingIndex);
    }


    /**
     * Removes the parameter mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping that was removed
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public static ParameterMapping remove(long parameterMappingIndex) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().remove(parameterMappingIndex);
    }


    public static ParameterMapping updateImpl(ParameterMapping parameterMapping)
    {
        return getPersistence().updateImpl(parameterMapping);
    }


    /**
     * Returns the parameter mapping with the primary key or throws a
     * <code>NoSuchParameterMappingException</code> if it could not be found.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    public static ParameterMapping findByPrimaryKey(long parameterMappingIndex) throws com.alepo.se.crm.pc.exception.NoSuchParameterMappingException
    {
        return getPersistence().findByPrimaryKey(parameterMappingIndex);
    }


    /**
     * Returns the parameter mapping with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping, or <code>null</code> if a parameter mapping with the
     *         primary key could not be found
     */
    public static ParameterMapping fetchByPrimaryKey(long parameterMappingIndex)
    {
        return getPersistence().fetchByPrimaryKey(parameterMappingIndex);
    }


    /**
     * Returns all the parameter mappings.
     *
     * @return the parameter mappings
     */
    public static List<ParameterMapping> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of parameter mappings
     */
    public static List<ParameterMapping> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of parameter mappings
     */
    public static List<ParameterMapping> findAll(int start, int end, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of parameter mappings
     */
    public static List<ParameterMapping> findAll(int start, int end, OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the parameter mappings from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of parameter mappings.
     *
     * @return the number of parameter mappings
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ParameterMappingPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ParameterMappingPersistence, ParameterMappingPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ParameterMappingPersistence.class);
        ServiceTracker<ParameterMappingPersistence, ParameterMappingPersistence> serviceTracker = new ServiceTracker<ParameterMappingPersistence, ParameterMappingPersistence>(
                bundle.getBundleContext(), ParameterMappingPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}