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

import com.alepo.se.crm.provisioning.model.ProvisioningTargets;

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
 * The persistence utility for the provisioning targets service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.ProvisioningTargetsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetsPersistence
 * @generated
 */
public class ProvisioningTargetsUtil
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
    public static void clearCache(ProvisioningTargets provisioningTargets)
    {
        getPersistence().clearCache(provisioningTargets);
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
    public static Map<Serializable, ProvisioningTargets> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ProvisioningTargets> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ProvisioningTargets> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ProvisioningTargets> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ProvisioningTargets update(ProvisioningTargets provisioningTargets)
    {
        return getPersistence().update(provisioningTargets);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ProvisioningTargets update(ProvisioningTargets provisioningTargets, ServiceContext serviceContext)
    {
        return getPersistence().update(provisioningTargets, serviceContext);
    }


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; or throws a <code>NoSuchProvisioningTargetsException</code> if it could not
     * be found.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public static ProvisioningTargets findByprovisioningTargetName(String provisioningTargetName, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByprovisioningTargetName(provisioningTargetName, companyId);
    }


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByprovisioningTargetName(String provisioningTargetName, long companyId)
    {
        return getPersistence().fetchByprovisioningTargetName(provisioningTargetName, companyId);
    }


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByprovisioningTargetName(String provisioningTargetName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByprovisioningTargetName(provisioningTargetName, companyId, useFinderCache);
    }


    /**
     * Removes the provisioning targets where provisioningTargetName = &#63; and companyId
     * = &#63; from the database.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the provisioning targets that was removed
     */
    public static ProvisioningTargets removeByprovisioningTargetName(String provisioningTargetName, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().removeByprovisioningTargetName(provisioningTargetName, companyId);
    }


    /**
     * Returns the number of provisioning targetses where provisioningTargetName = &#63;
     * and companyId = &#63;.
     *
     * @param provisioningTargetName the provisioning target name
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public static int countByprovisioningTargetName(String provisioningTargetName, long companyId)
    {
        return getPersistence().countByprovisioningTargetName(provisioningTargetName, companyId);
    }


    /**
     * Returns all the provisioning targetses where active = &#63; and companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByStatus(boolean active, long companyId)
    {
        return getPersistence().findByStatus(active, companyId);
    }


    /**
     * Returns a range of all the provisioning targetses where active = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByStatus(boolean active, long companyId, int start, int end)
    {
        return getPersistence().findByStatus(active, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where active = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByStatus(boolean active, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().findByStatus(active, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where active = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByStatus(boolean active, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByStatus(active, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public static ProvisioningTargets findByStatus_First(boolean active, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByStatus_First(active, companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByStatus_First(boolean active, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().fetchByStatus_First(active, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public static ProvisioningTargets findByStatus_Last(boolean active, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByStatus_Last(active, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning targets in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByStatus_Last(boolean active, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().fetchByStatus_Last(active, companyId, orderByComparator);
    }


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where active = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public static ProvisioningTargets[] findByStatus_PrevAndNext(long provisioningTargetIndex, boolean active, long companyId,
            OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByStatus_PrevAndNext(provisioningTargetIndex, active, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning targetses where active = &#63; and companyId = &#63;
     * from the database.
     *
     * @param active the active
     * @param companyId the company ID
     */
    public static void removeByStatus(boolean active, long companyId)
    {
        getPersistence().removeByStatus(active, companyId);
    }


    /**
     * Returns the number of provisioning targetses where active = &#63; and companyId =
     * &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public static int countByStatus(boolean active, long companyId)
    {
        return getPersistence().countByStatus(active, companyId);
    }


    /**
     * Returns all the provisioning targetses where async = &#63; and companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @return the matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByIsAsync(boolean async, long companyId)
    {
        return getPersistence().findByIsAsync(async, companyId);
    }


    /**
     * Returns a range of all the provisioning targetses where async = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByIsAsync(boolean async, long companyId, int start, int end)
    {
        return getPersistence().findByIsAsync(async, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where async = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByIsAsync(boolean async, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().findByIsAsync(async, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where async = &#63; and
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
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByIsAsync(boolean async, long companyId, int start, int end,
            OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByIsAsync(async, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public static ProvisioningTargets findByIsAsync_First(boolean async, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByIsAsync_First(async, companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByIsAsync_First(boolean async, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().fetchByIsAsync_First(async, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public static ProvisioningTargets findByIsAsync_Last(boolean async, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByIsAsync_Last(async, companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning targets in the ordered set where async = &#63; and
     * companyId = &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByIsAsync_Last(boolean async, long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().fetchByIsAsync_Last(async, companyId, orderByComparator);
    }


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where async = &#63; and companyId = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param async the async
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public static ProvisioningTargets[] findByIsAsync_PrevAndNext(long provisioningTargetIndex, boolean async, long companyId,
            OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByIsAsync_PrevAndNext(provisioningTargetIndex, async, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning targetses where async = &#63; and companyId = &#63;
     * from the database.
     *
     * @param async the async
     * @param companyId the company ID
     */
    public static void removeByIsAsync(boolean async, long companyId)
    {
        getPersistence().removeByIsAsync(async, companyId);
    }


    /**
     * Returns the number of provisioning targetses where async = &#63; and companyId =
     * &#63;.
     *
     * @param async the async
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public static int countByIsAsync(boolean async, long companyId)
    {
        return getPersistence().countByIsAsync(async, companyId);
    }


    /**
     * Returns all the provisioning targetses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the provisioning targetses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    public static List<ProvisioningTargets> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public static ProvisioningTargets findByCompanyId_First(long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    public static ProvisioningTargets findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning targets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    public static ProvisioningTargets fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where companyId = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public static ProvisioningTargets[] findByCompanyId_PrevAndNext(long provisioningTargetIndex, long companyId,
            OrderByComparator<ProvisioningTargets> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(provisioningTargetIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning targetses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of provisioning targetses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning targetses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the provisioning targets in the entity cache if it is enabled.
     *
     * @param provisioningTargets the provisioning targets
     */
    public static void cacheResult(ProvisioningTargets provisioningTargets)
    {
        getPersistence().cacheResult(provisioningTargets);
    }


    /**
     * Caches the provisioning targetses in the entity cache if it is enabled.
     *
     * @param provisioningTargetses the provisioning targetses
     */
    public static void cacheResult(List<ProvisioningTargets> provisioningTargetses)
    {
        getPersistence().cacheResult(provisioningTargetses);
    }


    /**
     * Creates a new provisioning targets with the primary key. Does not add the
     * provisioning targets to the database.
     *
     * @param provisioningTargetIndex the primary key for the new provisioning targets
     * @return the new provisioning targets
     */
    public static ProvisioningTargets create(long provisioningTargetIndex)
    {
        return getPersistence().create(provisioningTargetIndex);
    }


    /**
     * Removes the provisioning targets with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets that was removed
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public static ProvisioningTargets remove(long provisioningTargetIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().remove(provisioningTargetIndex);
    }


    public static ProvisioningTargets updateImpl(ProvisioningTargets provisioningTargets)
    {
        return getPersistence().updateImpl(provisioningTargets);
    }


    /**
     * Returns the provisioning targets with the primary key or throws a
     * <code>NoSuchProvisioningTargetsException</code> if it could not be found.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    public static ProvisioningTargets findByPrimaryKey(long provisioningTargetIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException
    {
        return getPersistence().findByPrimaryKey(provisioningTargetIndex);
    }


    /**
     * Returns the provisioning targets with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets, or <code>null</code> if a provisioning targets
     *         with the primary key could not be found
     */
    public static ProvisioningTargets fetchByPrimaryKey(long provisioningTargetIndex)
    {
        return getPersistence().fetchByPrimaryKey(provisioningTargetIndex);
    }


    /**
     * Returns all the provisioning targetses.
     *
     * @return the provisioning targetses
     */
    public static List<ProvisioningTargets> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of provisioning targetses
     */
    public static List<ProvisioningTargets> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning targetses
     */
    public static List<ProvisioningTargets> findAll(int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning targetses
     */
    public static List<ProvisioningTargets> findAll(int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the provisioning targetses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of provisioning targetses.
     *
     * @return the number of provisioning targetses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ProvisioningTargetsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ProvisioningTargetsPersistence, ProvisioningTargetsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ProvisioningTargetsPersistence.class);
        ServiceTracker<ProvisioningTargetsPersistence, ProvisioningTargetsPersistence> serviceTracker = new ServiceTracker<ProvisioningTargetsPersistence, ProvisioningTargetsPersistence>(
                bundle.getBundleContext(), ProvisioningTargetsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}