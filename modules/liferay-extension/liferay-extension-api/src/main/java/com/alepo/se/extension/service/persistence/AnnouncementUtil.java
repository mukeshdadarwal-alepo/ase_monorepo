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
package com.alepo.se.extension.service.persistence;

import com.alepo.se.extension.model.Announcement;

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
 * The persistence utility for the announcement service. This utility wraps
 * <code>com.alepo.se.extension.service.persistence.impl.AnnouncementPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AnnouncementPersistence
 * @generated
 */
public class AnnouncementUtil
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
    public static void clearCache(Announcement announcement)
    {
        getPersistence().clearCache(announcement);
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
    public static Map<Serializable, Announcement> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<Announcement> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<Announcement> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<Announcement> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<Announcement> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static Announcement update(Announcement announcement)
    {
        return getPersistence().update(announcement);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static Announcement update(Announcement announcement, ServiceContext serviceContext)
    {
        return getPersistence().update(announcement, serviceContext);
    }


    /**
     * Returns all the announcements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching announcements
     */
    public static List<Announcement> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the announcements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @return the range of matching announcements
     */
    public static List<Announcement> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the announcements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching announcements
     */
    public static List<Announcement> findByCompanyId(long companyId, int start, int end, OrderByComparator<Announcement> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the announcements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching announcements
     */
    public static List<Announcement> findByCompanyId(long companyId, int start, int end, OrderByComparator<Announcement> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching announcement
     * @throws NoSuchAnnouncementException if a matching announcement could not be found
     */
    public static Announcement findByCompanyId_First(long companyId, OrderByComparator<Announcement> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchAnnouncementException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching announcement, or <code>null</code> if a matching
     *         announcement could not be found
     */
    public static Announcement fetchByCompanyId_First(long companyId, OrderByComparator<Announcement> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching announcement
     * @throws NoSuchAnnouncementException if a matching announcement could not be found
     */
    public static Announcement findByCompanyId_Last(long companyId, OrderByComparator<Announcement> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchAnnouncementException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching announcement, or <code>null</code> if a matching
     *         announcement could not be found
     */
    public static Announcement fetchByCompanyId_Last(long companyId, OrderByComparator<Announcement> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the announcements before and after the current announcement in the ordered
     * set where companyId = &#63;.
     *
     * @param announcementId the primary key of the current announcement
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next announcement
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    public static Announcement[] findByCompanyId_PrevAndNext(long announcementId, long companyId, OrderByComparator<Announcement> orderByComparator)
            throws com.alepo.se.extension.exception.NoSuchAnnouncementException
    {
        return getPersistence().findByCompanyId_PrevAndNext(announcementId, companyId, orderByComparator);
    }


    /**
     * Removes all the announcements where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of announcements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching announcements
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the announcement in the entity cache if it is enabled.
     *
     * @param announcement the announcement
     */
    public static void cacheResult(Announcement announcement)
    {
        getPersistence().cacheResult(announcement);
    }


    /**
     * Caches the announcements in the entity cache if it is enabled.
     *
     * @param announcements the announcements
     */
    public static void cacheResult(List<Announcement> announcements)
    {
        getPersistence().cacheResult(announcements);
    }


    /**
     * Creates a new announcement with the primary key. Does not add the announcement to
     * the database.
     *
     * @param announcementId the primary key for the new announcement
     * @return the new announcement
     */
    public static Announcement create(long announcementId)
    {
        return getPersistence().create(announcementId);
    }


    /**
     * Removes the announcement with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement that was removed
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    public static Announcement remove(long announcementId) throws com.alepo.se.extension.exception.NoSuchAnnouncementException
    {
        return getPersistence().remove(announcementId);
    }


    public static Announcement updateImpl(Announcement announcement)
    {
        return getPersistence().updateImpl(announcement);
    }


    /**
     * Returns the announcement with the primary key or throws a
     * <code>NoSuchAnnouncementException</code> if it could not be found.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    public static Announcement findByPrimaryKey(long announcementId) throws com.alepo.se.extension.exception.NoSuchAnnouncementException
    {
        return getPersistence().findByPrimaryKey(announcementId);
    }


    /**
     * Returns the announcement with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement, or <code>null</code> if a announcement with the primary
     *         key could not be found
     */
    public static Announcement fetchByPrimaryKey(long announcementId)
    {
        return getPersistence().fetchByPrimaryKey(announcementId);
    }


    /**
     * Returns all the announcements.
     *
     * @return the announcements
     */
    public static List<Announcement> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the announcements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @return the range of announcements
     */
    public static List<Announcement> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the announcements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of announcements
     */
    public static List<Announcement> findAll(int start, int end, OrderByComparator<Announcement> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the announcements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AnnouncementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of announcements
     */
    public static List<Announcement> findAll(int start, int end, OrderByComparator<Announcement> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the announcements from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of announcements.
     *
     * @return the number of announcements
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AnnouncementPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AnnouncementPersistence, AnnouncementPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AnnouncementPersistence.class);
        ServiceTracker<AnnouncementPersistence, AnnouncementPersistence> serviceTracker = new ServiceTracker<AnnouncementPersistence, AnnouncementPersistence>(
                bundle.getBundleContext(), AnnouncementPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}