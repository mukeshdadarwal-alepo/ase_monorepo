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

import com.alepo.se.crm.billing.exception.NoSuchManualBillingException;
import com.alepo.se.crm.billing.model.ManualBilling;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the manual billing service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ManualBillingUtil
 * @generated
 */
@ProviderType
public interface ManualBillingPersistence extends BasePersistence<ManualBilling>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ManualBillingUtil} to access the manual billing persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the manual billings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching manual billings
     */
    public java.util.List<ManualBilling> findByCompanyId(long companyId);


    /**
     * Returns a range of all the manual billings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualBillingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @return the range of matching manual billings
     */
    public java.util.List<ManualBilling> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the manual billings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualBillingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching manual billings
     */
    public java.util.List<ManualBilling> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator);


    /**
     * Returns an ordered range of all the manual billings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualBillingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching manual billings
     */
    public java.util.List<ManualBilling> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first manual billing in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching manual billing
     * @throws NoSuchManualBillingException if a matching manual billing could not be
     *             found
     */
    public ManualBilling findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator)
            throws NoSuchManualBillingException;


    /**
     * Returns the first manual billing in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching manual billing, or <code>null</code> if a matching
     *         manual billing could not be found
     */
    public ManualBilling fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator);


    /**
     * Returns the last manual billing in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching manual billing
     * @throws NoSuchManualBillingException if a matching manual billing could not be
     *             found
     */
    public ManualBilling findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator)
            throws NoSuchManualBillingException;


    /**
     * Returns the last manual billing in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching manual billing, or <code>null</code> if a matching manual
     *         billing could not be found
     */
    public ManualBilling fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator);


    /**
     * Returns the manual billings before and after the current manual billing in the
     * ordered set where companyId = &#63;.
     *
     * @param manualBillingIndex the primary key of the current manual billing
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next manual billing
     * @throws NoSuchManualBillingException if a manual billing with the primary key could
     *             not be found
     */
    public ManualBilling[] findByCompanyId_PrevAndNext(long manualBillingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator) throws NoSuchManualBillingException;


    /**
     * Removes all the manual billings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of manual billings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching manual billings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the manual billing in the entity cache if it is enabled.
     *
     * @param manualBilling the manual billing
     */
    public void cacheResult(ManualBilling manualBilling);


    /**
     * Caches the manual billings in the entity cache if it is enabled.
     *
     * @param manualBillings the manual billings
     */
    public void cacheResult(java.util.List<ManualBilling> manualBillings);


    /**
     * Creates a new manual billing with the primary key. Does not add the manual billing
     * to the database.
     *
     * @param manualBillingIndex the primary key for the new manual billing
     * @return the new manual billing
     */
    public ManualBilling create(long manualBillingIndex);


    /**
     * Removes the manual billing with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param manualBillingIndex the primary key of the manual billing
     * @return the manual billing that was removed
     * @throws NoSuchManualBillingException if a manual billing with the primary key could
     *             not be found
     */
    public ManualBilling remove(long manualBillingIndex) throws NoSuchManualBillingException;


    public ManualBilling updateImpl(ManualBilling manualBilling);


    /**
     * Returns the manual billing with the primary key or throws a
     * <code>NoSuchManualBillingException</code> if it could not be found.
     *
     * @param manualBillingIndex the primary key of the manual billing
     * @return the manual billing
     * @throws NoSuchManualBillingException if a manual billing with the primary key could
     *             not be found
     */
    public ManualBilling findByPrimaryKey(long manualBillingIndex) throws NoSuchManualBillingException;


    /**
     * Returns the manual billing with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param manualBillingIndex the primary key of the manual billing
     * @return the manual billing, or <code>null</code> if a manual billing with the
     *         primary key could not be found
     */
    public ManualBilling fetchByPrimaryKey(long manualBillingIndex);


    /**
     * Returns all the manual billings.
     *
     * @return the manual billings
     */
    public java.util.List<ManualBilling> findAll();


    /**
     * Returns a range of all the manual billings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualBillingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @return the range of manual billings
     */
    public java.util.List<ManualBilling> findAll(int start, int end);


    /**
     * Returns an ordered range of all the manual billings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualBillingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of manual billings
     */
    public java.util.List<ManualBilling> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator);


    /**
     * Returns an ordered range of all the manual billings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualBillingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual billings
     * @param end the upper bound of the range of manual billings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of manual billings
     */
    public java.util.List<ManualBilling> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ManualBilling> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the manual billings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of manual billings.
     *
     * @return the number of manual billings
     */
    public int countAll();
}