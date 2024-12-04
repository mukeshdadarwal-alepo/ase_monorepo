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

import com.alepo.se.crm.rc.model.ChargeableEvent;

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
 * The persistence utility for the chargeable event service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.ChargeableEventPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChargeableEventPersistence
 * @generated
 */
public class ChargeableEventUtil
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
    public static void clearCache(ChargeableEvent chargeableEvent)
    {
        getPersistence().clearCache(chargeableEvent);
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
    public static Map<Serializable, ChargeableEvent> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ChargeableEvent> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ChargeableEvent> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ChargeableEvent> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ChargeableEvent> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ChargeableEvent update(ChargeableEvent chargeableEvent)
    {
        return getPersistence().update(chargeableEvent);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ChargeableEvent update(ChargeableEvent chargeableEvent, ServiceContext serviceContext)
    {
        return getPersistence().update(chargeableEvent, serviceContext);
    }


    /**
     * Returns all the chargeable events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching chargeable events
     */
    public static List<ChargeableEvent> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the chargeable events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @return the range of matching chargeable events
     */
    public static List<ChargeableEvent> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the chargeable events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching chargeable events
     */
    public static List<ChargeableEvent> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChargeableEvent> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the chargeable events where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching chargeable events
     */
    public static List<ChargeableEvent> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChargeableEvent> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first chargeable event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chargeable event
     * @throws NoSuchChargeableEventException if a matching chargeable event could not be
     *             found
     */
    public static ChargeableEvent findByCompanyId_First(long companyId, OrderByComparator<ChargeableEvent> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchChargeableEventException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first chargeable event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching chargeable event, or <code>null</code> if a matching
     *         chargeable event could not be found
     */
    public static ChargeableEvent fetchByCompanyId_First(long companyId, OrderByComparator<ChargeableEvent> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last chargeable event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chargeable event
     * @throws NoSuchChargeableEventException if a matching chargeable event could not be
     *             found
     */
    public static ChargeableEvent findByCompanyId_Last(long companyId, OrderByComparator<ChargeableEvent> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchChargeableEventException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last chargeable event in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching chargeable event, or <code>null</code> if a matching
     *         chargeable event could not be found
     */
    public static ChargeableEvent fetchByCompanyId_Last(long companyId, OrderByComparator<ChargeableEvent> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the chargeable events before and after the current chargeable event in the
     * ordered set where companyId = &#63;.
     *
     * @param chargeableEventIndex the primary key of the current chargeable event
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next chargeable event
     * @throws NoSuchChargeableEventException if a chargeable event with the primary key
     *             could not be found
     */
    public static ChargeableEvent[] findByCompanyId_PrevAndNext(long chargeableEventIndex, long companyId,
            OrderByComparator<ChargeableEvent> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchChargeableEventException
    {
        return getPersistence().findByCompanyId_PrevAndNext(chargeableEventIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the chargeable events where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of chargeable events where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching chargeable events
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the chargeable event in the entity cache if it is enabled.
     *
     * @param chargeableEvent the chargeable event
     */
    public static void cacheResult(ChargeableEvent chargeableEvent)
    {
        getPersistence().cacheResult(chargeableEvent);
    }


    /**
     * Caches the chargeable events in the entity cache if it is enabled.
     *
     * @param chargeableEvents the chargeable events
     */
    public static void cacheResult(List<ChargeableEvent> chargeableEvents)
    {
        getPersistence().cacheResult(chargeableEvents);
    }


    /**
     * Creates a new chargeable event with the primary key. Does not add the chargeable
     * event to the database.
     *
     * @param chargeableEventIndex the primary key for the new chargeable event
     * @return the new chargeable event
     */
    public static ChargeableEvent create(long chargeableEventIndex)
    {
        return getPersistence().create(chargeableEventIndex);
    }


    /**
     * Removes the chargeable event with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event that was removed
     * @throws NoSuchChargeableEventException if a chargeable event with the primary key
     *             could not be found
     */
    public static ChargeableEvent remove(long chargeableEventIndex) throws com.alepo.se.crm.rc.exception.NoSuchChargeableEventException
    {
        return getPersistence().remove(chargeableEventIndex);
    }


    public static ChargeableEvent updateImpl(ChargeableEvent chargeableEvent)
    {
        return getPersistence().updateImpl(chargeableEvent);
    }


    /**
     * Returns the chargeable event with the primary key or throws a
     * <code>NoSuchChargeableEventException</code> if it could not be found.
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event
     * @throws NoSuchChargeableEventException if a chargeable event with the primary key
     *             could not be found
     */
    public static ChargeableEvent findByPrimaryKey(long chargeableEventIndex) throws com.alepo.se.crm.rc.exception.NoSuchChargeableEventException
    {
        return getPersistence().findByPrimaryKey(chargeableEventIndex);
    }


    /**
     * Returns the chargeable event with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param chargeableEventIndex the primary key of the chargeable event
     * @return the chargeable event, or <code>null</code> if a chargeable event with the
     *         primary key could not be found
     */
    public static ChargeableEvent fetchByPrimaryKey(long chargeableEventIndex)
    {
        return getPersistence().fetchByPrimaryKey(chargeableEventIndex);
    }


    /**
     * Returns all the chargeable events.
     *
     * @return the chargeable events
     */
    public static List<ChargeableEvent> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the chargeable events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @return the range of chargeable events
     */
    public static List<ChargeableEvent> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the chargeable events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of chargeable events
     */
    public static List<ChargeableEvent> findAll(int start, int end, OrderByComparator<ChargeableEvent> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the chargeable events.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargeableEventModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of chargeable events
     * @param end the upper bound of the range of chargeable events (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of chargeable events
     */
    public static List<ChargeableEvent> findAll(int start, int end, OrderByComparator<ChargeableEvent> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the chargeable events from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of chargeable events.
     *
     * @return the number of chargeable events
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ChargeableEventPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ChargeableEventPersistence, ChargeableEventPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ChargeableEventPersistence.class);
        ServiceTracker<ChargeableEventPersistence, ChargeableEventPersistence> serviceTracker = new ServiceTracker<ChargeableEventPersistence, ChargeableEventPersistence>(
                bundle.getBundleContext(), ChargeableEventPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}