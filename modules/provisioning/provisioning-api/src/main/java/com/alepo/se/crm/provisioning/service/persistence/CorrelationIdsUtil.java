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

import com.alepo.se.crm.provisioning.model.CorrelationIds;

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
 * The persistence utility for the correlation IDs service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.CorrelationIdsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CorrelationIdsPersistence
 * @generated
 */
public class CorrelationIdsUtil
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
    public static void clearCache(CorrelationIds correlationIds)
    {
        getPersistence().clearCache(correlationIds);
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
    public static Map<Serializable, CorrelationIds> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CorrelationIds> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CorrelationIds> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CorrelationIds> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CorrelationIds> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CorrelationIds update(CorrelationIds correlationIds)
    {
        return getPersistence().update(correlationIds);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CorrelationIds update(CorrelationIds correlationIds, ServiceContext serviceContext)
    {
        return getPersistence().update(correlationIds, serviceContext);
    }


    /**
     * Returns all the correlation IDses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching correlation IDses
     */
    public static List<CorrelationIds> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @return the range of matching correlation IDses
     */
    public static List<CorrelationIds> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching correlation IDses
     */
    public static List<CorrelationIds> findByCompanyId(long companyId, int start, int end, OrderByComparator<CorrelationIds> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching correlation IDses
     */
    public static List<CorrelationIds> findByCompanyId(long companyId, int start, int end, OrderByComparator<CorrelationIds> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching correlation IDs
     * @throws NoSuchCorrelationIdsException if a matching correlation IDs could not be
     *             found
     */
    public static CorrelationIds findByCompanyId_First(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchCorrelationIdsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching correlation IDs, or <code>null</code> if a matching
     *         correlation IDs could not be found
     */
    public static CorrelationIds fetchByCompanyId_First(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching correlation IDs
     * @throws NoSuchCorrelationIdsException if a matching correlation IDs could not be
     *             found
     */
    public static CorrelationIds findByCompanyId_Last(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchCorrelationIdsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching correlation IDs, or <code>null</code> if a matching
     *         correlation IDs could not be found
     */
    public static CorrelationIds fetchByCompanyId_Last(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the correlation IDses before and after the current correlation IDs in the
     * ordered set where companyId = &#63;.
     *
     * @param correlationIdsPK the primary key of the current correlation IDs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next correlation IDs
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    public static CorrelationIds[] findByCompanyId_PrevAndNext(CorrelationIdsPK correlationIdsPK, long companyId,
            OrderByComparator<CorrelationIds> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchCorrelationIdsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(correlationIdsPK, companyId, orderByComparator);
    }


    /**
     * Removes all the correlation IDses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of correlation IDses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching correlation IDses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the correlation IDs in the entity cache if it is enabled.
     *
     * @param correlationIds the correlation IDs
     */
    public static void cacheResult(CorrelationIds correlationIds)
    {
        getPersistence().cacheResult(correlationIds);
    }


    /**
     * Caches the correlation IDses in the entity cache if it is enabled.
     *
     * @param correlationIdses the correlation IDses
     */
    public static void cacheResult(List<CorrelationIds> correlationIdses)
    {
        getPersistence().cacheResult(correlationIdses);
    }


    /**
     * Creates a new correlation IDs with the primary key. Does not add the correlation
     * IDs to the database.
     *
     * @param correlationIdsPK the primary key for the new correlation IDs
     * @return the new correlation IDs
     */
    public static CorrelationIds create(CorrelationIdsPK correlationIdsPK)
    {
        return getPersistence().create(correlationIdsPK);
    }


    /**
     * Removes the correlation IDs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs that was removed
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    public static CorrelationIds remove(CorrelationIdsPK correlationIdsPK)
            throws com.alepo.se.crm.provisioning.exception.NoSuchCorrelationIdsException
    {
        return getPersistence().remove(correlationIdsPK);
    }


    public static CorrelationIds updateImpl(CorrelationIds correlationIds)
    {
        return getPersistence().updateImpl(correlationIds);
    }


    /**
     * Returns the correlation IDs with the primary key or throws a
     * <code>NoSuchCorrelationIdsException</code> if it could not be found.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    public static CorrelationIds findByPrimaryKey(CorrelationIdsPK correlationIdsPK)
            throws com.alepo.se.crm.provisioning.exception.NoSuchCorrelationIdsException
    {
        return getPersistence().findByPrimaryKey(correlationIdsPK);
    }


    /**
     * Returns the correlation IDs with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs, or <code>null</code> if a correlation IDs with the
     *         primary key could not be found
     */
    public static CorrelationIds fetchByPrimaryKey(CorrelationIdsPK correlationIdsPK)
    {
        return getPersistence().fetchByPrimaryKey(correlationIdsPK);
    }


    /**
     * Returns all the correlation IDses.
     *
     * @return the correlation IDses
     */
    public static List<CorrelationIds> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @return the range of correlation IDses
     */
    public static List<CorrelationIds> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of correlation IDses
     */
    public static List<CorrelationIds> findAll(int start, int end, OrderByComparator<CorrelationIds> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of correlation IDses
     */
    public static List<CorrelationIds> findAll(int start, int end, OrderByComparator<CorrelationIds> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the correlation IDses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of correlation IDses.
     *
     * @return the number of correlation IDses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static CorrelationIdsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CorrelationIdsPersistence, CorrelationIdsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CorrelationIdsPersistence.class);
        ServiceTracker<CorrelationIdsPersistence, CorrelationIdsPersistence> serviceTracker = new ServiceTracker<CorrelationIdsPersistence, CorrelationIdsPersistence>(
                bundle.getBundleContext(), CorrelationIdsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}