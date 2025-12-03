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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the service options fees service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceOptionsFeesUtil
 * @generated
 */
@ProviderType
public interface ServiceOptionsFeesPersistence extends BasePersistence<ServiceOptionsFees>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ServiceOptionsFeesUtil} to access the service options fees persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the service options feeses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId);


    /**
     * Returns a range of all the service options feeses where serviceOptionIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public ServiceOptionsFees findByServiceOption_First(Long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByServiceOption_First(Long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public ServiceOptionsFees findByServiceOption_Last(Long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByServiceOption_Last(Long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public ServiceOptionsFees[] findByServiceOption_PrevAndNext(long serviceOptionFeeIndex, Long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Removes all the service options feeses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByServiceOption(Long serviceOptionIndex, long companyId);


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service options feeses
     */
    public int countByServiceOption(Long serviceOptionIndex, long companyId);


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceOptionsFeesException</code> if it could not be found.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public ServiceOptionsFees findByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId)
            throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId);


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the service options fees that was removed
     */
    public ServiceOptionsFees removeByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId)
            throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the number of matching service options feeses
     */
    public int countByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId);


    /**
     * Returns all the service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @return the matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId);


    /**
     * Returns a range of all the service options feeses where serviceOptionIndex = &#63;
     * and feeCategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public ServiceOptionsFees findByServiceOptionAndFeeCategory_First(Long serviceOptionIndex, int feeCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByServiceOptionAndFeeCategory_First(Long serviceOptionIndex, int feeCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public ServiceOptionsFees findByServiceOptionAndFeeCategory_Last(Long serviceOptionIndex, int feeCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByServiceOptionAndFeeCategory_Last(Long serviceOptionIndex, int feeCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where serviceOptionIndex = &#63; and feeCategory = &#63;
     * and companyId = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public ServiceOptionsFees[] findByServiceOptionAndFeeCategory_PrevAndNext(long serviceOptionFeeIndex, Long serviceOptionIndex, int feeCategory,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator)
            throws NoSuchServiceOptionsFeesException;


    /**
     * Removes all the service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63; and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     */
    public void removeByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId);


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @return the number of matching service options feeses
     */
    public int countByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId);


    /**
     * Returns all the service options feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByCompanyId(long companyId);


    /**
     * Returns a range of all the service options feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the service options feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns an ordered range of all the service options feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    public java.util.List<ServiceOptionsFees> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public ServiceOptionsFees findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the first service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns the last service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    public ServiceOptionsFees findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the last service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    public ServiceOptionsFees fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where companyId = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public ServiceOptionsFees[] findByCompanyId_PrevAndNext(long serviceOptionFeeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException;


    /**
     * Removes all the service options feeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of service options feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service options feeses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the service options fees in the entity cache if it is enabled.
     *
     * @param serviceOptionsFees the service options fees
     */
    public void cacheResult(ServiceOptionsFees serviceOptionsFees);


    /**
     * Caches the service options feeses in the entity cache if it is enabled.
     *
     * @param serviceOptionsFeeses the service options feeses
     */
    public void cacheResult(java.util.List<ServiceOptionsFees> serviceOptionsFeeses);


    /**
     * Creates a new service options fees with the primary key. Does not add the service
     * options fees to the database.
     *
     * @param serviceOptionFeeIndex the primary key for the new service options fees
     * @return the new service options fees
     */
    public ServiceOptionsFees create(long serviceOptionFeeIndex);


    /**
     * Removes the service options fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees that was removed
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public ServiceOptionsFees remove(long serviceOptionFeeIndex) throws NoSuchServiceOptionsFeesException;


    public ServiceOptionsFees updateImpl(ServiceOptionsFees serviceOptionsFees);


    /**
     * Returns the service options fees with the primary key or throws a
     * <code>NoSuchServiceOptionsFeesException</code> if it could not be found.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    public ServiceOptionsFees findByPrimaryKey(long serviceOptionFeeIndex) throws NoSuchServiceOptionsFeesException;


    /**
     * Returns the service options fees with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees, or <code>null</code> if a service options fees
     *         with the primary key could not be found
     */
    public ServiceOptionsFees fetchByPrimaryKey(long serviceOptionFeeIndex);


    /**
     * Returns all the service options feeses.
     *
     * @return the service options feeses
     */
    public java.util.List<ServiceOptionsFees> findAll();


    /**
     * Returns a range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of service options feeses
     */
    public java.util.List<ServiceOptionsFees> findAll(int start, int end);


    /**
     * Returns an ordered range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service options feeses
     */
    public java.util.List<ServiceOptionsFees> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator);


    /**
     * Returns an ordered range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service options feeses
     */
    public java.util.List<ServiceOptionsFees> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the service options feeses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of service options feeses.
     *
     * @return the number of service options feeses
     */
    public int countAll();
}