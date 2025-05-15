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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException;
import com.alepo.se.crm.billing.model.BillsSections;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the bills sections service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillsSectionsUtil
 * @generated
 */
@ProviderType
public interface BillsSectionsPersistence extends BasePersistence<BillsSections>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BillsSectionsUtil} to access the bills sections persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the bills sectionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bills sectionses
     */
    public java.util.List<BillsSections> findByCompanyId(long companyId);


    /**
     * Returns a range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of matching bills sectionses
     */
    public java.util.List<BillsSections> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bills sectionses
     */
    public java.util.List<BillsSections> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator);


    /**
     * Returns an ordered range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bills sectionses
     */
    public java.util.List<BillsSections> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills sections
     * @throws NoSuchBillsSectionsException if a matching bills sections could not be
     *             found
     */
    public BillsSections findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator)
            throws NoSuchBillsSectionsException;


    /**
     * Returns the first bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills sections, or <code>null</code> if a matching bills
     *         sections could not be found
     */
    public BillsSections fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator);


    /**
     * Returns the last bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills sections
     * @throws NoSuchBillsSectionsException if a matching bills sections could not be
     *             found
     */
    public BillsSections findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator)
            throws NoSuchBillsSectionsException;


    /**
     * Returns the last bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills sections, or <code>null</code> if a matching bills
     *         sections could not be found
     */
    public BillsSections fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator);


    /**
     * Returns the bills sectionses before and after the current bills sections in the
     * ordered set where companyId = &#63;.
     *
     * @param billsSectionsPK the primary key of the current bills sections
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    public BillsSections[] findByCompanyId_PrevAndNext(BillsSectionsPK billsSectionsPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator) throws NoSuchBillsSectionsException;


    /**
     * Removes all the bills sectionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of bills sectionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bills sectionses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the bills sections in the entity cache if it is enabled.
     *
     * @param billsSections the bills sections
     */
    public void cacheResult(BillsSections billsSections);


    /**
     * Caches the bills sectionses in the entity cache if it is enabled.
     *
     * @param billsSectionses the bills sectionses
     */
    public void cacheResult(java.util.List<BillsSections> billsSectionses);


    /**
     * Creates a new bills sections with the primary key. Does not add the bills sections
     * to the database.
     *
     * @param billsSectionsPK the primary key for the new bills sections
     * @return the new bills sections
     */
    public BillsSections create(BillsSectionsPK billsSectionsPK);


    /**
     * Removes the bills sections with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections that was removed
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    public BillsSections remove(BillsSectionsPK billsSectionsPK) throws NoSuchBillsSectionsException;


    public BillsSections updateImpl(BillsSections billsSections);


    /**
     * Returns the bills sections with the primary key or throws a
     * <code>NoSuchBillsSectionsException</code> if it could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    public BillsSections findByPrimaryKey(BillsSectionsPK billsSectionsPK) throws NoSuchBillsSectionsException;


    /**
     * Returns the bills sections with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections, or <code>null</code> if a bills sections with the
     *         primary key could not be found
     */
    public BillsSections fetchByPrimaryKey(BillsSectionsPK billsSectionsPK);


    /**
     * Returns all the bills sectionses.
     *
     * @return the bills sectionses
     */
    public java.util.List<BillsSections> findAll();


    /**
     * Returns a range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of bills sectionses
     */
    public java.util.List<BillsSections> findAll(int start, int end);


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bills sectionses
     */
    public java.util.List<BillsSections> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator);


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bills sectionses
     */
    public java.util.List<BillsSections> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BillsSections> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the bills sectionses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of bills sectionses.
     *
     * @return the number of bills sectionses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}