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

import com.alepo.se.crm.rc.exception.NoSuchPublicHolidaysException;
import com.alepo.se.crm.rc.model.PublicHolidays;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the public holidays service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PublicHolidaysUtil
 * @generated
 */
@ProviderType
public interface PublicHolidaysPersistence extends BasePersistence<PublicHolidays>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PublicHolidaysUtil} to access the public holidays persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the public holidayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching public holidayses
     */
    public java.util.List<PublicHolidays> findByCompanyId(long companyId);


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
    public java.util.List<PublicHolidays> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<PublicHolidays> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator);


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
    public java.util.List<PublicHolidays> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator, boolean useFinderCache);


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
    public PublicHolidays findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator)
            throws NoSuchPublicHolidaysException;


    /**
     * Returns the first public holidays in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching public holidays, or <code>null</code> if a matching
     *         public holidays could not be found
     */
    public PublicHolidays fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator);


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
    public PublicHolidays findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator)
            throws NoSuchPublicHolidaysException;


    /**
     * Returns the last public holidays in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching public holidays, or <code>null</code> if a matching
     *         public holidays could not be found
     */
    public PublicHolidays fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator);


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
    public PublicHolidays[] findByCompanyId_PrevAndNext(long publicHolidayIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator) throws NoSuchPublicHolidaysException;


    /**
     * Removes all the public holidayses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of public holidayses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching public holidayses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the public holidays in the entity cache if it is enabled.
     *
     * @param publicHolidays the public holidays
     */
    public void cacheResult(PublicHolidays publicHolidays);


    /**
     * Caches the public holidayses in the entity cache if it is enabled.
     *
     * @param publicHolidayses the public holidayses
     */
    public void cacheResult(java.util.List<PublicHolidays> publicHolidayses);


    /**
     * Creates a new public holidays with the primary key. Does not add the public
     * holidays to the database.
     *
     * @param publicHolidayIndex the primary key for the new public holidays
     * @return the new public holidays
     */
    public PublicHolidays create(long publicHolidayIndex);


    /**
     * Removes the public holidays with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays that was removed
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    public PublicHolidays remove(long publicHolidayIndex) throws NoSuchPublicHolidaysException;


    public PublicHolidays updateImpl(PublicHolidays publicHolidays);


    /**
     * Returns the public holidays with the primary key or throws a
     * <code>NoSuchPublicHolidaysException</code> if it could not be found.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays
     * @throws NoSuchPublicHolidaysException if a public holidays with the primary key
     *             could not be found
     */
    public PublicHolidays findByPrimaryKey(long publicHolidayIndex) throws NoSuchPublicHolidaysException;


    /**
     * Returns the public holidays with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays, or <code>null</code> if a public holidays with the
     *         primary key could not be found
     */
    public PublicHolidays fetchByPrimaryKey(long publicHolidayIndex);


    /**
     * Returns all the public holidayses.
     *
     * @return the public holidayses
     */
    public java.util.List<PublicHolidays> findAll();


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
    public java.util.List<PublicHolidays> findAll(int start, int end);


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
    public java.util.List<PublicHolidays> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator);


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
    public java.util.List<PublicHolidays> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PublicHolidays> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the public holidayses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of public holidayses.
     *
     * @return the number of public holidayses
     */
    public int countAll();
}