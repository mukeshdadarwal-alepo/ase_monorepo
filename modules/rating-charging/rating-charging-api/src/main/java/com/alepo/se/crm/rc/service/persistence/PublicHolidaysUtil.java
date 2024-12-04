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

import com.alepo.se.crm.rc.model.PublicHolidays;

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
 * The persistence utility for the public holidays service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.PublicHolidaysPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PublicHolidaysPersistence
 * @generated
 */
public class PublicHolidaysUtil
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
    public static void clearCache(PublicHolidays publicHolidays)
    {
        getPersistence().clearCache(publicHolidays);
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
    public static Map<Serializable, PublicHolidays> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<PublicHolidays> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<PublicHolidays> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<PublicHolidays> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<PublicHolidays> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static PublicHolidays update(PublicHolidays publicHolidays)
    {
        return getPersistence().update(publicHolidays);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static PublicHolidays update(PublicHolidays publicHolidays, ServiceContext serviceContext)
    {
        return getPersistence().update(publicHolidays, serviceContext);
    }


    /**
     * Returns all the public holidayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching public holidayses
     */
    public static List<PublicHolidays> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the public holidayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @return the range of matching public holidayses
     */
    public static List<PublicHolidays> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the public holidayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching public holidayses
     */
    public static List<PublicHolidays> findByCompanyId(long companyId, int start, int end, OrderByComparator<PublicHolidays> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the public holidayses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching public holidayses
     */
    public static List<PublicHolidays> findByCompanyId(long companyId, int start, int end, OrderByComparator<PublicHolidays> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first public holidays in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching public holidays
     * @throws NoSuchPublicHolidaysException if a matching public holidays could not be
     *             found
     */
    public static PublicHolidays findByCompanyId_First(long companyId, OrderByComparator<PublicHolidays> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchPublicHolidaysException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first public holidays in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching public holidays, or <code>null</code> if a matching
     *         public holidays could not be found
     */
    public static PublicHolidays fetchByCompanyId_First(long companyId, OrderByComparator<PublicHolidays> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last public holidays in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching public holidays
     * @throws NoSuchPublicHolidaysException if a matching public holidays could not be
     *             found
     */
    public static PublicHolidays findByCompanyId_Last(long companyId, OrderByComparator<PublicHolidays> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchPublicHolidaysException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last public holidays in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching public holidays, or <code>null</code> if a matching
     *         public holidays could not be found
     */
    public static PublicHolidays fetchByCompanyId_Last(long companyId, OrderByComparator<PublicHolidays> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the public holidayses before and after the current public holidays in the
     * ordered set where companyId = &#63;.
     *
     * @param publicHolidayIndex the primary key of the current public holidays
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next public holidays
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    public static PublicHolidays[] findByCompanyId_PrevAndNext(long publicHolidayIndex, long companyId,
            OrderByComparator<PublicHolidays> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchPublicHolidaysException
    {
        return getPersistence().findByCompanyId_PrevAndNext(publicHolidayIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the public holidayses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of public holidayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching public holidayses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the public holidays in the entity cache if it is enabled.
     *
     * @param publicHolidays the public holidays
     */
    public static void cacheResult(PublicHolidays publicHolidays)
    {
        getPersistence().cacheResult(publicHolidays);
    }


    /**
     * Caches the public holidayses in the entity cache if it is enabled.
     *
     * @param publicHolidayses the public holidayses
     */
    public static void cacheResult(List<PublicHolidays> publicHolidayses)
    {
        getPersistence().cacheResult(publicHolidayses);
    }


    /**
     * Creates a new public holidays with the primary key. Does not add the public
     * holidays to the database.
     *
     * @param publicHolidayIndex the primary key for the new public holidays
     * @return the new public holidays
     */
    public static PublicHolidays create(long publicHolidayIndex)
    {
        return getPersistence().create(publicHolidayIndex);
    }


    /**
     * Removes the public holidays with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays that was removed
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    public static PublicHolidays remove(long publicHolidayIndex) throws com.alepo.se.crm.rc.exception.NoSuchPublicHolidaysException
    {
        return getPersistence().remove(publicHolidayIndex);
    }


    public static PublicHolidays updateImpl(PublicHolidays publicHolidays)
    {
        return getPersistence().updateImpl(publicHolidays);
    }


    /**
     * Returns the public holidays with the primary key or throws a
     * <code>NoSuchPublicHolidaysException</code> if it could not be found.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    public static PublicHolidays findByPrimaryKey(long publicHolidayIndex) throws com.alepo.se.crm.rc.exception.NoSuchPublicHolidaysException
    {
        return getPersistence().findByPrimaryKey(publicHolidayIndex);
    }


    /**
     * Returns the public holidays with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays, or <code>null</code> if a public holidays with the
     *         primary key could not be found
     */
    public static PublicHolidays fetchByPrimaryKey(long publicHolidayIndex)
    {
        return getPersistence().fetchByPrimaryKey(publicHolidayIndex);
    }


    /**
     * Returns all the public holidayses.
     *
     * @return the public holidayses
     */
    public static List<PublicHolidays> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the public holidayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @return the range of public holidayses
     */
    public static List<PublicHolidays> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the public holidayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of public holidayses
     */
    public static List<PublicHolidays> findAll(int start, int end, OrderByComparator<PublicHolidays> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the public holidayses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of public holidayses
     */
    public static List<PublicHolidays> findAll(int start, int end, OrderByComparator<PublicHolidays> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the public holidayses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of public holidayses.
     *
     * @return the number of public holidayses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static PublicHolidaysPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<PublicHolidaysPersistence, PublicHolidaysPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(PublicHolidaysPersistence.class);
        ServiceTracker<PublicHolidaysPersistence, PublicHolidaysPersistence> serviceTracker = new ServiceTracker<PublicHolidaysPersistence, PublicHolidaysPersistence>(
                bundle.getBundleContext(), PublicHolidaysPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}