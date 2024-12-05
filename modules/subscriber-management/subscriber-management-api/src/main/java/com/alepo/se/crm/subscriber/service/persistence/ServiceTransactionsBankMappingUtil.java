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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;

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
 * The persistence utility for the service transactions bank mapping service. This utility
 * wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.ServiceTransactionsBankMappingPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceTransactionsBankMappingPersistence
 * @generated
 */
public class ServiceTransactionsBankMappingUtil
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
    public static void clearCache(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        getPersistence().clearCache(serviceTransactionsBankMapping);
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
    public static Map<Serializable, ServiceTransactionsBankMapping> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ServiceTransactionsBankMapping> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ServiceTransactionsBankMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ServiceTransactionsBankMapping> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ServiceTransactionsBankMapping update(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return getPersistence().update(serviceTransactionsBankMapping);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ServiceTransactionsBankMapping update(ServiceTransactionsBankMapping serviceTransactionsBankMapping, ServiceContext serviceContext)
    {
        return getPersistence().update(serviceTransactionsBankMapping, serviceContext);
    }


    /**
     * Returns all the service transactions bank mappings where serviceTransactionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId)
    {
        return getPersistence().findByServiceTransactionIndex(serviceTransactionIndex, companyId);
    }


    /**
     * Returns a range of all the service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start, int end)
    {
        return getPersistence().findByServiceTransactionIndex(serviceTransactionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().findByServiceTransactionIndex(serviceTransactionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceTransactionIndex(serviceTransactionIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping findByServiceTransactionIndex_First(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByServiceTransactionIndex_First(serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByServiceTransactionIndex_First(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionIndex_First(serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping findByServiceTransactionIndex_Last(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByServiceTransactionIndex_Last(serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByServiceTransactionIndex_Last(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionIndex_Last(serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the service transactions bank mappings before and after the current service
     * transactions bank mapping in the ordered set where serviceTransactionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param serviceTransactionBankIndex the primary key of the current service
     *            transactions bank mapping
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public static ServiceTransactionsBankMapping[] findByServiceTransactionIndex_PrevAndNext(long serviceTransactionBankIndex,
            Long serviceTransactionIndex, long companyId, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByServiceTransactionIndex_PrevAndNext(serviceTransactionBankIndex, serviceTransactionIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the service transactions bank mappings where serviceTransactionIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    public static void removeByServiceTransactionIndex(Long serviceTransactionIndex, long companyId)
    {
        getPersistence().removeByServiceTransactionIndex(serviceTransactionIndex, companyId);
    }


    /**
     * Returns the number of service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public static int countByServiceTransactionIndex(Long serviceTransactionIndex, long companyId)
    {
        return getPersistence().countByServiceTransactionIndex(serviceTransactionIndex, companyId);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping findByBankInstanceIndex(Long bankInstanceIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByBankInstanceIndex(bankInstanceIndex, companyId);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByBankInstanceIndex(Long bankInstanceIndex, long companyId)
    {
        return getPersistence().fetchByBankInstanceIndex(bankInstanceIndex, companyId);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByBankInstanceIndex(Long bankInstanceIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByBankInstanceIndex(bankInstanceIndex, companyId, useFinderCache);
    }


    /**
     * Removes the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the service transactions bank mapping that was removed
     */
    public static ServiceTransactionsBankMapping removeByBankInstanceIndex(Long bankInstanceIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().removeByBankInstanceIndex(bankInstanceIndex, companyId);
    }


    /**
     * Returns the number of service transactions bank mappings where bankInstanceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public static int countByBankInstanceIndex(Long bankInstanceIndex, long companyId)
    {
        return getPersistence().countByBankInstanceIndex(bankInstanceIndex, companyId);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping findByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
    {
        return getPersistence().fetchByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex, companyId, useFinderCache);
    }


    /**
     * Removes the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the service transactions bank mapping that was removed
     */
    public static ServiceTransactionsBankMapping removeByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().removeByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the number of service transactions bank mappings where bankInstanceIndex =
     * &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public static int countByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
    {
        return getPersistence().countByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns all the service transactions bank mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the service transactions bank mappings where companyId =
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping findByCompanyId_First(long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByCompanyId_First(long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping findByCompanyId_Last(long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    public static ServiceTransactionsBankMapping fetchByCompanyId_Last(long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the service transactions bank mappings before and after the current service
     * transactions bank mapping in the ordered set where companyId = &#63;.
     *
     * @param serviceTransactionBankIndex the primary key of the current service
     *            transactions bank mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public static ServiceTransactionsBankMapping[] findByCompanyId_PrevAndNext(long serviceTransactionBankIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByCompanyId_PrevAndNext(serviceTransactionBankIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the service transactions bank mappings where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of service transactions bank mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the service transactions bank mapping in the entity cache if it is enabled.
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     */
    public static void cacheResult(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        getPersistence().cacheResult(serviceTransactionsBankMapping);
    }


    /**
     * Caches the service transactions bank mappings in the entity cache if it is enabled.
     *
     * @param serviceTransactionsBankMappings the service transactions bank mappings
     */
    public static void cacheResult(List<ServiceTransactionsBankMapping> serviceTransactionsBankMappings)
    {
        getPersistence().cacheResult(serviceTransactionsBankMappings);
    }


    /**
     * Creates a new service transactions bank mapping with the primary key. Does not add
     * the service transactions bank mapping to the database.
     *
     * @param serviceTransactionBankIndex the primary key for the new service transactions
     *            bank mapping
     * @return the new service transactions bank mapping
     */
    public static ServiceTransactionsBankMapping create(long serviceTransactionBankIndex)
    {
        return getPersistence().create(serviceTransactionBankIndex);
    }


    /**
     * Removes the service transactions bank mapping with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping that was removed
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public static ServiceTransactionsBankMapping remove(long serviceTransactionBankIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().remove(serviceTransactionBankIndex);
    }


    public static ServiceTransactionsBankMapping updateImpl(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        return getPersistence().updateImpl(serviceTransactionsBankMapping);
    }


    /**
     * Returns the service transactions bank mapping with the primary key or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    public static ServiceTransactionsBankMapping findByPrimaryKey(long serviceTransactionBankIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException
    {
        return getPersistence().findByPrimaryKey(serviceTransactionBankIndex);
    }


    /**
     * Returns the service transactions bank mapping with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping, or <code>null</code> if a service
     *         transactions bank mapping with the primary key could not be found
     */
    public static ServiceTransactionsBankMapping fetchByPrimaryKey(long serviceTransactionBankIndex)
    {
        return getPersistence().fetchByPrimaryKey(serviceTransactionBankIndex);
    }


    /**
     * Returns all the service transactions bank mappings.
     *
     * @return the service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findAll(int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service transactions bank mappings
     */
    public static List<ServiceTransactionsBankMapping> findAll(int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the service transactions bank mappings from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of service transactions bank mappings.
     *
     * @return the number of service transactions bank mappings
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ServiceTransactionsBankMappingPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ServiceTransactionsBankMappingPersistence, ServiceTransactionsBankMappingPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ServiceTransactionsBankMappingPersistence.class);
        ServiceTracker<ServiceTransactionsBankMappingPersistence, ServiceTransactionsBankMappingPersistence> serviceTracker = new ServiceTracker<ServiceTransactionsBankMappingPersistence, ServiceTransactionsBankMappingPersistence>(
                bundle.getBundleContext(), ServiceTransactionsBankMappingPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}