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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.model.ProvisioningLogs;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the provisioning logs service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.ProvisioningLogsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningLogsPersistence
 * @generated
 */
public class ProvisioningLogsUtil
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
    public static void clearCache(ProvisioningLogs provisioningLogs)
    {
        getPersistence().clearCache(provisioningLogs);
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
    public static Map<Serializable, ProvisioningLogs> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ProvisioningLogs> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ProvisioningLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ProvisioningLogs> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ProvisioningLogs update(ProvisioningLogs provisioningLogs)
    {
        return getPersistence().update(provisioningLogs);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ProvisioningLogs update(ProvisioningLogs provisioningLogs, ServiceContext serviceContext)
    {
        return getPersistence().update(provisioningLogs, serviceContext);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
    {
        return getPersistence().fetchByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId, useFinderCache);
    }


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public static ProvisioningLogs removeByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().removeByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId);
    }


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and userIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public static int countByProvisioningTransactionIdAndUserIndex(String provisioningTransactionId, long userIndex, long companyId)
    {
        return getPersistence().countByProvisioningTransactionIdAndUserIndex(provisioningTransactionId, userIndex, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning,
                companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId)
    {
        return getPersistence().fetchByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning,
                companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning,
                companyId, useFinderCache);
    }


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and userIndex
     * = &#63; and dateOfProvisioning = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public static ProvisioningLogs removeByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex,
            Date dateOfProvisioning, long companyId) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().removeByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning,
                companyId);
    }


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and userIndex = &#63; and dateOfProvisioning = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param userIndex the user index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public static int countByProvisioningTransactionIdAndUserIndexAndDate(String provisioningTransactionId, long userIndex, Date dateOfProvisioning,
            long companyId)
    {
        return getPersistence().countByProvisioningTransactionIdAndUserIndexAndDate(provisioningTransactionId, userIndex, dateOfProvisioning,
                companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or throws a <code>NoSuchProvisioningLogsException</code> if it could not be
     * found.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByProvisioningTransactionId(String provisioningTransactionId, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByProvisioningTransactionId(provisioningTransactionId, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningTransactionId(String provisioningTransactionId, long companyId)
    {
        return getPersistence().fetchByProvisioningTransactionId(provisioningTransactionId, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningTransactionId(String provisioningTransactionId, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByProvisioningTransactionId(provisioningTransactionId, companyId, useFinderCache);
    }


    /**
     * Removes the provisioning logs where provisioningTransactionId = &#63; and companyId
     * = &#63; from the database.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public static ProvisioningLogs removeByProvisioningTransactionId(String provisioningTransactionId, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().removeByProvisioningTransactionId(provisioningTransactionId, companyId);
    }


    /**
     * Returns the number of provisioning logses where provisioningTransactionId = &#63;
     * and companyId = &#63;.
     *
     * @param provisioningTransactionId the provisioning transaction ID
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public static int countByProvisioningTransactionId(String provisioningTransactionId, long companyId)
    {
        return getPersistence().countByProvisioningTransactionId(provisioningTransactionId, companyId);
    }


    /**
     * Returns all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching provisioning logses
     */
    public static List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        return getPersistence().findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns a range of all the provisioning logses where userIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of matching provisioning logses
     */
    public static List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId, int start,
            int end)
    {
        return getPersistence().findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning logses where userIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning logses
     */
    public static List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId, int start,
            int end, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning logses where userIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning logses
     */
    public static List<ProvisioningLogs> findByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId, int start,
            int end, OrderByComparator<ProvisioningLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByUserIndexAndTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByUserIndexAndTransactionIndex_First(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByUserIndexAndTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndTransactionIndex_First(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByUserIndexAndTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByUserIndexAndTransactionIndex_Last(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning logs in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByUserIndexAndTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().fetchByUserIndexAndTransactionIndex_Last(userIndex, serviceTransactionIndex, companyId, orderByComparator);
    }


    /**
     * Returns the provisioning logses before and after the current provisioning logs in
     * the ordered set where userIndex = &#63; and serviceTransactionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningLogIndex the primary key of the current provisioning logs
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public static ProvisioningLogs[] findByUserIndexAndTransactionIndex_PrevAndNext(long provisioningLogIndex, long userIndex,
            long serviceTransactionIndex, long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByUserIndexAndTransactionIndex_PrevAndNext(provisioningLogIndex, userIndex, serviceTransactionIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    public static void removeByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        getPersistence().removeByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the number of provisioning logses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public static int countByUserIndexAndTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId)
    {
        return getPersistence().countByUserIndexAndTransactionIndex(userIndex, serviceTransactionIndex, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
    {
        return getPersistence().fetchByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId, useFinderCache);
    }


    /**
     * Removes the provisioning logs where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63; from the database.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public static ProvisioningLogs removeByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().removeByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId);
    }


    /**
     * Returns the number of provisioning logses where provisioningLogIndex = &#63; and
     * dateOfProvisioning = &#63; and companyId = &#63;.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param dateOfProvisioning the date of provisioning
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public static int countByProvisioningIndexAndDate(long provisioningLogIndex, Date dateOfProvisioning, long companyId)
    {
        return getPersistence().countByProvisioningIndexAndDate(provisioningLogIndex, dateOfProvisioning, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchProvisioningLogsException</code> if it could not be
     * found.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId)
    {
        return getPersistence().fetchByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId);
    }


    /**
     * Returns the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId, useFinderCache);
    }


    /**
     * Removes the provisioning logs where provisioningLogIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the provisioning logs that was removed
     */
    public static ProvisioningLogs removeByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().removeByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId);
    }


    /**
     * Returns the number of provisioning logses where provisioningLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param provisioningLogIndex the provisioning log index
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public static int countByProvisioningIndexAndCompanyId(long provisioningLogIndex, long companyId)
    {
        return getPersistence().countByProvisioningIndexAndCompanyId(provisioningLogIndex, companyId);
    }


    /**
     * Returns all the provisioning logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning logses
     */
    public static List<ProvisioningLogs> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of matching provisioning logses
     */
    public static List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning logses
     */
    public static List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning logses
     */
    public static List<ProvisioningLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByCompanyId_First(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs
     * @throws NoSuchProvisioningLogsException if a matching provisioning logs could not
     *             be found
     */
    public static ProvisioningLogs findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning logs, or <code>null</code> if a matching
     *         provisioning logs could not be found
     */
    public static ProvisioningLogs fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the provisioning logses before and after the current provisioning logs in
     * the ordered set where companyId = &#63;.
     *
     * @param provisioningLogIndex the primary key of the current provisioning logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public static ProvisioningLogs[] findByCompanyId_PrevAndNext(long provisioningLogIndex, long companyId,
            OrderByComparator<ProvisioningLogs> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(provisioningLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of provisioning logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning logses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the provisioning logs in the entity cache if it is enabled.
     *
     * @param provisioningLogs the provisioning logs
     */
    public static void cacheResult(ProvisioningLogs provisioningLogs)
    {
        getPersistence().cacheResult(provisioningLogs);
    }


    /**
     * Caches the provisioning logses in the entity cache if it is enabled.
     *
     * @param provisioningLogses the provisioning logses
     */
    public static void cacheResult(List<ProvisioningLogs> provisioningLogses)
    {
        getPersistence().cacheResult(provisioningLogses);
    }


    /**
     * Creates a new provisioning logs with the primary key. Does not add the provisioning
     * logs to the database.
     *
     * @param provisioningLogIndex the primary key for the new provisioning logs
     * @return the new provisioning logs
     */
    public static ProvisioningLogs create(long provisioningLogIndex)
    {
        return getPersistence().create(provisioningLogIndex);
    }


    /**
     * Removes the provisioning logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs that was removed
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public static ProvisioningLogs remove(long provisioningLogIndex) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().remove(provisioningLogIndex);
    }


    public static ProvisioningLogs updateImpl(ProvisioningLogs provisioningLogs)
    {
        return getPersistence().updateImpl(provisioningLogs);
    }


    /**
     * Returns the provisioning logs with the primary key or throws a
     * <code>NoSuchProvisioningLogsException</code> if it could not be found.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs
     * @throws NoSuchProvisioningLogsException if a provisioning logs with the primary key
     *             could not be found
     */
    public static ProvisioningLogs findByPrimaryKey(long provisioningLogIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningLogsException
    {
        return getPersistence().findByPrimaryKey(provisioningLogIndex);
    }


    /**
     * Returns the provisioning logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param provisioningLogIndex the primary key of the provisioning logs
     * @return the provisioning logs, or <code>null</code> if a provisioning logs with the
     *         primary key could not be found
     */
    public static ProvisioningLogs fetchByPrimaryKey(long provisioningLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(provisioningLogIndex);
    }


    /**
     * Returns all the provisioning logses.
     *
     * @return the provisioning logses
     */
    public static List<ProvisioningLogs> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @return the range of provisioning logses
     */
    public static List<ProvisioningLogs> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning logses
     */
    public static List<ProvisioningLogs> findAll(int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning logses
     * @param end the upper bound of the range of provisioning logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning logses
     */
    public static List<ProvisioningLogs> findAll(int start, int end, OrderByComparator<ProvisioningLogs> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the provisioning logses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of provisioning logses.
     *
     * @return the number of provisioning logses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ProvisioningLogsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ProvisioningLogsPersistence, ProvisioningLogsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ProvisioningLogsPersistence.class);
        ServiceTracker<ProvisioningLogsPersistence, ProvisioningLogsPersistence> serviceTracker = new ServiceTracker<ProvisioningLogsPersistence, ProvisioningLogsPersistence>(
                bundle.getBundleContext(), ProvisioningLogsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}