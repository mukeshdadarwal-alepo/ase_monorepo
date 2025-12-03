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

import com.alepo.se.extension.exception.NoSuchAnnouncementException;
import com.alepo.se.extension.model.Announcement;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the announcement service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AnnouncementUtil
 * @generated
 */
@ProviderType
public interface AnnouncementPersistence extends BasePersistence<Announcement>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AnnouncementUtil} to access the announcement persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the announcements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching announcements
     */
    public java.util.List<Announcement> findByCompanyId(long companyId);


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
    public java.util.List<Announcement> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<Announcement> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator);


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
    public java.util.List<Announcement> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching announcement
     * @throws NoSuchAnnouncementException if a matching announcement could not be found
     */
    public Announcement findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator)
            throws NoSuchAnnouncementException;


    /**
     * Returns the first announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching announcement, or <code>null</code> if a matching
     *         announcement could not be found
     */
    public Announcement fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator);


    /**
     * Returns the last announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching announcement
     * @throws NoSuchAnnouncementException if a matching announcement could not be found
     */
    public Announcement findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator)
            throws NoSuchAnnouncementException;


    /**
     * Returns the last announcement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching announcement, or <code>null</code> if a matching
     *         announcement could not be found
     */
    public Announcement fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator);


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
    public Announcement[] findByCompanyId_PrevAndNext(long announcementId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator) throws NoSuchAnnouncementException;


    /**
     * Removes all the announcements where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of announcements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching announcements
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the announcement in the entity cache if it is enabled.
     *
     * @param announcement the announcement
     */
    public void cacheResult(Announcement announcement);


    /**
     * Caches the announcements in the entity cache if it is enabled.
     *
     * @param announcements the announcements
     */
    public void cacheResult(java.util.List<Announcement> announcements);


    /**
     * Creates a new announcement with the primary key. Does not add the announcement to
     * the database.
     *
     * @param announcementId the primary key for the new announcement
     * @return the new announcement
     */
    public Announcement create(long announcementId);


    /**
     * Removes the announcement with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement that was removed
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    public Announcement remove(long announcementId) throws NoSuchAnnouncementException;


    public Announcement updateImpl(Announcement announcement);


    /**
     * Returns the announcement with the primary key or throws a
     * <code>NoSuchAnnouncementException</code> if it could not be found.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement
     * @throws NoSuchAnnouncementException if a announcement with the primary key could
     *             not be found
     */
    public Announcement findByPrimaryKey(long announcementId) throws NoSuchAnnouncementException;


    /**
     * Returns the announcement with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement, or <code>null</code> if a announcement with the primary
     *         key could not be found
     */
    public Announcement fetchByPrimaryKey(long announcementId);


    /**
     * Returns all the announcements.
     *
     * @return the announcements
     */
    public java.util.List<Announcement> findAll();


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
    public java.util.List<Announcement> findAll(int start, int end);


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
    public java.util.List<Announcement> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator);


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
    public java.util.List<Announcement> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Announcement> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the announcements from the database.
     */
    public void removeAll();


    /**
     * Returns the number of announcements.
     *
     * @return the number of announcements
     */
    public int countAll();
}